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

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/**
 * A speedy alternative to {@link java.io.ByteArrayOutputStream}.
 *
 * <p>Unlike {@link java.io.ByteArrayOutputStream}, this implementation is backed by an {@link ArrayList}
 * of {@code byte[]} instead of 1 constantly resizing {@code byte[]} array. It does not copy buffers when
 * it gets expanded.
 *
 * <p>The initial buffer is only created when the stream is first written.
 * There is also no copying of the internal buffer if its contents is extracted with the
 * {@link #writeTo(OutputStream)} method.
 *
 * <p>The {@link #reset()} method clears the content and resets the buffer to its initial state.
 * Buffers are disposed except the initial buffer which is reused by subsequent usage.
 *
 * <p>This class is *not* thread-safe!
 *
 * <p>Note: This class is for internal use only and subject to backward incompatible change
 * at any time.
 *
 * @author brenuart
 */
public class ReusableByteBuffer extends OutputStream {

    /**
     * The default size of the initial buffer
     */
    static final int DEFAULT_INITIAL_CAPACITY = 1024;

    /**
     * Constant with an empty byte array
     */
    private static final byte[] EMPTY_BYTES = new byte[0];

    /**
     * The buffers used to store the content bytes
     */
    private final List<byte[]> buffers = new ArrayList<>();

    /**
     * The number of bytes already written in previous buffers (other than tail).
     */
    private int alreadyBufferedSize = 0;

    /**
     * The write index in the tail buffer
     */
    private int tailWriteIndex = 0;

    /**
     * Is the stream closed?
     */
    private boolean closed = false;

    /**
     * Create a new {@link ReusableByteBuffer} with the default initial capacity of 1024 bytes.
     */
    public ReusableByteBuffer() {
        this(DEFAULT_INITIAL_CAPACITY);
    }

    /**
     * Create a new {@link ReusableByteBuffer} with the specified initial capacity.
     *
     * @param initialCapacity the initial buffer size in bytes
     */
    public ReusableByteBuffer(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("initialCapacity must be greater than 0");
        }
        this.buffers.add(new byte[initialCapacity]);
    }

    @Override
    public void write(int datum) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(byte[] data, int offset, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(OutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] toByteArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Allocate a new chunk if needed
     */
    private void growIfNeeded() {
        if (getTailBuffer().length == this.tailWriteIndex) {
            this.alreadyBufferedSize += this.tailWriteIndex;
            // block size doubles each time
            this.buffers.add(new byte[this.tailWriteIndex * 2]);
            this.tailWriteIndex = 0;
        }
    }

    /**
     * Convenience method to get the tail buffer (the one to write into)
     *
     * @return the tail buffer
     */
    private byte[] getTailBuffer() {
        return this.buffers.get(this.buffers.size() - 1);
    }
}
