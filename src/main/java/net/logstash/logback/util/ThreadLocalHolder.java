/*
 * Copyright 2013-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.logstash.logback.util;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

/**
 * Maintains a per-thread value created by the {@link Supplier} given to the constructor.
 *
 * <p>A thread obtains the value by calling {@link #acquire()} and must release it after
 * use by calling {@link #release()}. If the value is not released, subsequent calls to
 * {@link #acquire()} will throw an {@link IllegalStateException}.
 *
 * <p>Instances value may also implement the optional {@link ThreadLocalHolder.Lifecycle}
 * interface if they wish to be notified when they are recycled or disposed.
 *
 * <p>The holder keeps track of each requesting thread and takes care of disposing the
 * allocated value when it dies.
 *
 * All allocated values are automatically disposed when {@link ThreadLocalHolder#close()}
 * is called.
 *
 * <p>Note: This class is for internal use only and subject to backward incompatible change
 * at any time.
 *
 * @param <T> type of instances returned by this {@link ThreadLocalHolder}.
 *
 * @author brenuart
 */
public class ThreadLocalHolder<T> {

    /**
     * The factory used to create new instances
     */
    private final Supplier<T> factory;

    /**
     * ThreadLocal holding per-thread instances
     */
    private final ThreadLocal<Holder<T>> threadLocal = ThreadLocal.withInitial(this::initializeThread);

    /**
     * Collection of values assigned to each thread
     */
    protected final Map<Long, HolderRef> threadValues = new ConcurrentHashMap<>();

    /* visible for testing */
    /**
     * Reference to dead threads
     */
    private final ReferenceQueue<Thread> deadThreads = new ReferenceQueue<>();

    /**
     * {@code true} when the {@link ThreadLocalHolder} is closed.
     * When closed, values released by threads will be immediately disposed and the reference cleared.
     */
    private volatile boolean closed = false;

    /**
     * Create a new instance of the pool.
     *
     * @param factory the factory used to create new instances.
     */
    public ThreadLocalHolder(Supplier<T> factory) {
        this.factory = Objects.requireNonNull(factory);
    }

    public final T acquire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void release() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new {@link Holder} and keep track of the asking thread for clearing when the thread
     * is gone.
     *
     * @return a {@link Holder} assigned to the current thread.
     */
    private Holder<T> initializeThread() {
        final Thread currentThread = Thread.currentThread();
        final long threadId = currentThread.getId();
        /* Since java 16+ we can't guarantee that `initializeThread` will be called only once per thread as pools
         * like the `ForkJoinPool.commonPool()` will create innocuous workers which clean their thread locals before
         * executing tasks submitted to it.
         *
         * Because of it, we changed the strategy of `threadValues` to become also a fallback for the values that
         * we expect to be associated to the Thread, i.e., it relates the value to the thread id to what we expect
         * to be in the `ThreadLocal` throughout its life.
         *
         * See https://github.com/logfellow/logstash-logback-encoder/issues/722#issuecomment-1107836944 for more
         * information.
         */
        return threadValues.computeIfAbsent(threadId, ignore -> new HolderRef(currentThread, new Holder<>(), deadThreads)).holder;
    }

    /**
     * Dispose values of dead threads
     */
    @SuppressWarnings("unchecked")
    private void processDeadThreads() {
        // Note:
        //   ReferenceQueue#poll is thread safe and doesn't block when empty.
        HolderRef ref = (HolderRef) deadThreads.poll();
        while (ref != null) {
            Holder<T> holder = ref.getHolder();
            disposeHolder(holder);
            threadValues.remove(ref.getThreadId());
            ref = (HolderRef) deadThreads.poll();
        }
    }

    private void disposeHolder(Holder<T> holder) {
        safelyDisposeInstance(holder.value);
        holder.value = null;
    }

    protected T createInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void disposeInstance(T instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Safely dispose the given instance, ignoring any exception that may be thrown.
     *
     * @param instance the instance to dispose
     */
    private void safelyDisposeInstance(T instance) {
        try {
            disposeInstance(instance);
        } catch (Exception e) {
            // ignore
        }
    }

    protected boolean recycleInstance(T instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Safely call {@link ThreadLocalHolder#recycleInstance(Object)}, ignoring exceptions but returning
     * {@code false} to prevent reuse if any is thrown.
     *
     * @param instance the instance to recycle
     * @return {@code true} if the instance can be recycled, {@code false} otherwise.
     */
    private boolean safelyRecycleInstance(T instance) {
        try {
            return recycleInstance(instance);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Optional interface that pooled instances may implement if they wish to be notified of
     * life cycle events.
     */
    public interface Lifecycle {

        default boolean recycle() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void dispose() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Holds the value assigned to a thread together with its "inuse" state.
     *
     * This class is static as to not have a reference to the outer {@link ThreadLocalHolder}
     * and prevent it from being garbage collected.
     */
    private static class Holder<T> {

        /**
         * Reference to the thread local instance.
         * May be null if none is already assigned or when the previous is disposed.
         */
        private T value;

        /**
         * Indicate whether the instance is in use (acquired).
         * Maintaining this flag helps to avoid recreating a new SoftReference every time
         * the instance is released.
         */
        private boolean leased;
    }

    /**
     * A {@link WeakReference} to a thread with the {@link Holder} assigned to it.
     * Used to detect the death of a thread and dispose the associated value.
     */
    /* visible for testing */
    protected class HolderRef extends WeakReference<Thread> {

        private final Holder<T> holder;

        private final long threadId;

        HolderRef(Thread owningThread, Holder<T> holder, ReferenceQueue<Thread> referenceQueue) {
            super(owningThread, referenceQueue);
            this.threadId = owningThread.getId();
            this.holder = holder;
        }

        public Holder<T> getHolder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getThreadId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
