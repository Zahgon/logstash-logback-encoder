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
package net.logstash.logback.appender;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import net.logstash.logback.appender.destination.DelegateDestinationConnectionStrategy;
import net.logstash.logback.appender.destination.DestinationConnectionStrategy;
import net.logstash.logback.appender.destination.DestinationParser;
import net.logstash.logback.appender.destination.PreferPrimaryDestinationConnectionStrategy;
import net.logstash.logback.appender.listener.TcpAppenderListener;
import net.logstash.logback.encoder.CompositeJsonEncoder;
import net.logstash.logback.encoder.SeparatorParser;
import net.logstash.logback.encoder.StreamingEncoder;
import net.logstash.logback.util.ReusableByteBuffer;
import ch.qos.logback.core.encoder.Encoder;
import ch.qos.logback.core.joran.spi.DefaultClass;
import ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory;
import ch.qos.logback.core.net.ssl.SSLConfigurableSocket;
import ch.qos.logback.core.net.ssl.SSLConfiguration;
import ch.qos.logback.core.net.ssl.SSLParametersConfiguration;
import ch.qos.logback.core.spi.DeferredProcessingAware;
import ch.qos.logback.core.util.CloseUtil;
import ch.qos.logback.core.util.Duration;
import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.RingBuffer;

/**
 * An {@link AsyncDisruptorAppender} appender that writes
 * events to a TCP {@link Socket} outputStream.
 * <p>
 *
 * The behavior is similar to a {@link ch.qos.logback.classic.net.SocketAppender}, except that:
 * <ul>
 * <li>it uses a {@link RingBuffer} instead of a {@link BlockingQueue}</li>
 * <li>it writes using an {@link Encoder} instead of serialization</li>
 * </ul>
 * <p>
 *
 * In addition, SSL can be enabled by setting the SSL configuration via {@link #setSsl(SSLConfiguration)}.
 * See <a href="http://logback.qos.ch/manual/usingSSL.html">the logback manual</a>
 * for details on how to configure client-side SSL.
 *
 * @author <a href="mailto:mirko.bernardoni@gmail.com">Mirko Bernardoni</a> (original, which did not use disruptor)
 * @since 11 Jun 2014 (creation date)
 */
public abstract class AbstractLogstashTcpSocketAppender<Event extends DeferredProcessingAware, Listener extends TcpAppenderListener<Event>> extends AsyncDisruptorAppender<Event, Listener> {

    protected static final String HOST_NAME_FORMAT = "%3$s";

    protected static final String PORT_FORMAT = "%4$d";

    public static final String DEFAULT_THREAD_NAME_FORMAT = "logback-appender-" + APPENDER_NAME_FORMAT + "-" + HOST_NAME_FORMAT + ":" + PORT_FORMAT + "-" + THREAD_INDEX_FORMAT;

    /**
     * The default port number of remote logging server (4560).
     */
    public static final int DEFAULT_PORT = 4560;

    /**
     * The default reconnection delay (30000 milliseconds or 30 seconds).
     */
    public static final int DEFAULT_RECONNECTION_DELAY = 30000;

    /**
     * The default write timeout in milliseconds (0 means no write timeout).
     */
    public static final int DEFAULT_WRITE_TIMEOUT = 0;

    /**
     * The default delay before sending data into a newly established connection
     */
    public static final int DEFAULT_INITIALSEND_DELAY = 0;

    /**
     * Default size of the queue used to hold logging events that are destined
     * for the remote peer.
     * Assuming an average log entry to take 1k, this would result in the application
     * using about 10MB additional memory if the queue is full
     * @deprecated Use {@link #DEFAULT_RING_BUFFER_SIZE} instead
     */
    @Deprecated
    public static final int DEFAULT_QUEUE_SIZE = DEFAULT_RING_BUFFER_SIZE;

    /**
     * Default timeout when waiting for the remote server to accept our
     * connection. The same timeout is used as a read timeout during SSL
     * handshake.
     */
    public static final int DEFAULT_CONNECTION_TIMEOUT = 5000;

    public static final int DEFAULT_WRITE_BUFFER_SIZE = 8192;

    private static final NotConnectedException NOT_CONNECTED_EXCEPTION = new NotConnectedException();

    private static final ShutdownInProgressException SHUTDOWN_IN_PROGRESS_EXCEPTION = new ShutdownInProgressException();

    static {
        NOT_CONNECTED_EXCEPTION.setStackTrace(new StackTraceElement[] { new StackTraceElement(AbstractLogstashTcpSocketAppender.TcpSendingEventHandler.class.getName(), "onEvent(..)", null, -1) });
        SHUTDOWN_IN_PROGRESS_EXCEPTION.setStackTrace(new StackTraceElement[] { new StackTraceElement(AbstractLogstashTcpSocketAppender.TcpSendingEventHandler.class.getName(), "onEvent(..)", null, -1) });
    }

    /**
     * Destinations to which to attempt to send logs, in order of preference.
     * <p>
     *
     * Logs are only sent to one destination at a time.
     * <p>
     *
     * The interpretation of this list is up to the current {@link #connectionStrategy}.
     */
    private final List<InetSocketAddress> destinations = new ArrayList<>(2);

    /**
     * When connected, this is the index into {@link #destinations}
     * to the currently connected destination.
     * <p>
     *
     * When a connection has never been established, the value is 0.
     * <p>
     *
     * When a connection has been established, but lost, the value is the
     * previously connected index.
     */
    private volatile int connectedDestinationIndex = 0;

    /**
     * When connected, this is the connected destination address.
     * When not connected, this is null.
     */
    private volatile InetSocketAddress connectedDestination;

    /**
     * Strategy used to determine to which destination to connect, and when to reconnect.
     * Default is {@link PreferPrimaryDestinationConnectionStrategy}.
     */
    private DestinationConnectionStrategy connectionStrategy = new PreferPrimaryDestinationConnectionStrategy();

    /**
     * Time period for which to wait after a connection fails to a specific destination
     * before attempting to reconnect to that destination.
     * Default is {@value #DEFAULT_RECONNECTION_DELAY} milliseconds.
     */
    private Duration reconnectionDelay = new Duration(DEFAULT_RECONNECTION_DELAY);

    /**
     * Socket connection timeout in milliseconds.
     * Must be positive. A value of zero is interpreted as an infinite timeout.
     */
    private Duration connectionTimeout = new Duration(DEFAULT_CONNECTION_TIMEOUT);

    /**
     * The amount of time to wait before sending data into a newly established connection.
     */
    private Duration initialSendDelay = new Duration(DEFAULT_INITIALSEND_DELAY);

    /**
     * Human readable identifier of the client (used for logback status messages)
     */
    private String peerId;

    /**
     * The encoder which is ultimately responsible for writing the event
     * to the socket's {@link java.io.OutputStream}.
     */
    private Encoder<Event> encoder;

    /**
     * The number of bytes available in the write buffer.
     * Defaults to {@value #DEFAULT_WRITE_BUFFER_SIZE}
     *
     * If less than or equal to zero, buffering the output stream will be disabled.
     * If buffering is disabled, the writer thread can slow down, but
     * it will also can prevent dropping events in the buffer on flaky connections.
     */
    private int writeBufferSize = DEFAULT_WRITE_BUFFER_SIZE;

    /**
     * Used to create client {@link Socket}s to which to communicate.
     * <p>
     *
     * If set prior to startup, it will be used.
     * <p>
     *
     * If not set prior to startup, and {@link #sslConfiguration} is null,
     * then the default socket factory ({@link SocketFactory#getDefault()}) will be used.
     * <p>
     *
     * If not set prior to startup, and {@link #sslConfiguration} is not null,
     * then a socket factory created from the
     * {@link SSLConfiguration#createContext(ch.qos.logback.core.spi.ContextAware)} will be used.
     */
    private SocketFactory socketFactory;

    /**
     * Set this to non-null to use SSL.
     * See <a href="http://logback.qos.ch/manual/usingSSL.html"> the logback manual</a>
     * for details on how to configure SSL for a client.
     */
    private SSLConfiguration sslConfiguration;

    /**
     * If this duration elapses without an event being sent,
     * then the {@link #keepAliveMessage} will be sent to the socket in
     * order to keep the connection alive.
     *
     * <p>When null (the default), no keepAlive messages will be sent.</p>
     */
    private Duration keepAliveDuration;

    /**
     * Message to send for keeping the connection alive
     * if {@link #keepAliveDuration} is non-null.
     */
    private String keepAliveMessage = SeparatorParser.parseSeparator("UNIX");

    /**
     * The charset to use when writing the {@link #keepAliveMessage}.
     * Defaults to UTF-8.
     */
    private Charset keepAliveCharset = StandardCharsets.UTF_8;

    /**
     * The {@link #keepAliveMessage} translated to bytes using the {@link #keepAliveCharset}.
     * Populated at startup time.
     */
    private byte[] keepAliveBytes;

    /**
     * Time period for which to wait for a write to complete before timing out
     * and attempting to reconnect to that destination.
     */
    private Duration writeTimeout = new Duration(DEFAULT_WRITE_TIMEOUT);

    /**
     * Used to signal the socket reconnect thread that the shutdown has occurred.
     * The latch will be non-zero when started, and zero when shutdown.
     */
    private volatile CountDownLatch shutdownLatch;

    /**
     * The {@link ScheduledExecutorService} used to execute house keeping tasks.
     */
    private ScheduledThreadPoolExecutor executorService;

    /**
     * Event handler responsible for performing the TCP transmission.
     */
    private class TcpSendingEventHandler implements EventHandler<LogEvent<Event>> {

        /**
         * Max number of consecutive failed connection attempts for which
         * logback status messages will be logged.
         *
         * <p>After this many failed attempts, reconnection will still
         * be attempted, but failures will not be logged again
         * (until after the connection is successful, and then fails again.)</p>
         */
        private static final int MAX_REPEAT_CONNECTION_ERROR_LOG = 5;

        /**
         * The destination socket to which to send events.
         */
        private volatile Socket socket;

        /**
         * The destination output stream to which to send events.
         * If {@link AbstractLogstashTcpSocketAppender#writeBufferSize} is greater than zero, this will be a buffered wrapper of the socket output stream.
         * Otherwise, it will be the socket output stream.
         */
        private volatile OutputStream outputStream;

        /**
         * Time at which the last event send was started (e.g. before write/flush).
         * Used to detect write timeouts.
         */
        private volatile long lastSendStartNanoTime;

        /**
         * Time at which the last event send was completed (e.g. after write/flush).
         * Used to calculate if a keep alive message
         * needs to be scheduled/sent.
         */
        private volatile long lastSendEndNanoTime;

        /**
         * The most recent time that a connection to each destination was attempted.
         */
        private long[] destinationAttemptStartTimes;

        /**
         * Future for the currently scheduled {@link #keepAliveRunnable}.
         */
        private ScheduledFuture<?> keepAliveFuture;

        /**
         * See {@link KeepAliveRunnable}.
         * Initialized on startup if keep alive is enabled.
         */
        private KeepAliveRunnable keepAliveRunnable;

        /**
         * Future for the currently scheduled {@link #writeTimeoutRunnable}.
         */
        private ScheduledFuture<?> writeTimeoutFuture;

        /**
         * See {@link WriteTimeoutRunnable}.
         * Initialized on startup if write timeout is enabled.
         */
        private WriteTimeoutRunnable writeTimeoutRunnable;

        /**
         * See {@link ReaderCallable}.
         * Initialized when a socket is opened.
         */
        private Future<?> readerFuture;

        /**
         * Intermediate ByteBuffer used to store content generated by {@link StreamingEncoder}.
         * Set when {@link #onStart()} but stays uninitialized if encoder is a "raw" {@link Encoder}.
         */
        private ReusableByteBuffer buffer;

        /**
         * When run, if the {@link AbstractLogstashTcpSocketAppender#keepAliveDuration}
         * has elapsed since the last event was sent,
         * then this runnable will publish a keepAlive event to the ringBuffer.
         * <p>
         * The runnable will reschedule itself to execute in the future
         * after the calculated {@link AbstractLogstashTcpSocketAppender#keepAliveDuration}
         * from the last sent event using {@link TcpSendingEventHandler#scheduleKeepAlive(long)}.
         *
         * <p>When the keepAlive event is processed by the event handler,
         * if the {@link AbstractLogstashTcpSocketAppender#keepAliveDuration}
         * has elapsed since the last event was sent,
         * then the event handler will send the {@link AbstractLogstashTcpSocketAppender#keepAliveMessage}
         * to the socket OutputStream.</p>
         */
        private class KeepAliveRunnable implements Runnable {

            private int previousDestinationIndex = connectedDestinationIndex;

            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        /**
         * Keeps reading the {@link ReaderCallable#inputStream} until the
         * end of the stream is reached.
         *
         * <p>This helps proactively detect server-side socket disconnections,
         * specifically in the case of Amazon's Elastic Load Balancers (ELB).</p>
         */
        private class ReaderCallable implements Callable<Void> {

            private final InputStream inputStream;

            ReaderCallable(InputStream inputStream) {
                super();
                this.inputStream = inputStream;
            }

            @Override
            public Void call() throws Exception {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        /**
         * Detects write timeouts by inspecting {@link #lastSendStartNanoTime} and {@link #lastSendEndNanoTime}
         */
        private class WriteTimeoutRunnable implements Runnable {

            /**
             * The lastSendStartNanoTime of the last detected timeout.
             * Used to ensure we only detect a write timeout for a single write once
             * (especially if the log rate is very low).
             */
            private volatile long lastDetectedStartNanoTime;

            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        @Override
        public void onEvent(LogEvent<Event> logEvent, long sequence, boolean endOfBatch) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void writeEvent(Socket socket, OutputStream outputStream, LogEvent<Event> logEvent, boolean endOfBatch) throws IOException, EncoderException {
            long startWallTime = System.currentTimeMillis();
            long startNanoTime = System.nanoTime();
            lastSendStartNanoTime = startNanoTime;
            /*
             * A null event indicates that this is a keep alive message,
             * or an event sent from the ReaderCallable.
             */
            if (logEvent.event != null) {
                /*
                 * This is a standard (non-keepAlive) event.
                 * Therefore, we need to send the event.
                 */
                encode(logEvent.event, outputStream);
            } else if (hasKeepAliveDurationElapsed(lastSendEndNanoTime, startNanoTime)) {
                /*
                 * This is a keep alive event, and the keepAliveDuration has passed,
                 * Therefore, we need to send the keepAliveMessage.
                 */
                outputStream.write(keepAliveBytes);
            }
            if (endOfBatch) {
                outputStream.flush();
            }
            long endNanoTime = System.nanoTime();
            lastSendEndNanoTime = endNanoTime;
            if (logEvent.event != null) {
                fireEventSent(socket, logEvent.event, endNanoTime - startNanoTime);
            }
            /*
             * Should we close the current connection, and attempt to reconnect to another destination?
             */
            if (connectionStrategy.shouldReconnect(startWallTime, connectedDestinationIndex, destinations.size())) {
                addInfo(peerId + "reestablishing connection.");
                outputStream.flush();
                reopenSocket();
            }
        }

        @SuppressWarnings("unchecked")
        private void encode(Event event, OutputStream outputStream) throws IOException, EncoderException {
            if (encoder instanceof StreamingEncoder) {
                /*
                 * Use a temporary buffer to avoid writing "partial" content in the output
                 * stream if the Encoder throws an exception.
                 */
                try {
                    try {
                        ((StreamingEncoder<Event>) encoder).encode(event, buffer);
                    } catch (Exception e) {
                        throw new EncoderException(e);
                    }
                    buffer.writeTo(outputStream);
                } finally {
                    buffer.reset();
                }
            } else {
                byte[] data;
                try {
                    data = encoder.encode(event);
                } catch (Exception e) {
                    throw new EncoderException(e);
                }
                if (data != null) {
                    outputStream.write(data);
                }
            }
        }

        private boolean hasKeepAliveDurationElapsed(long lastSentNanoTime, long currentNanoTime) {
            return isKeepAliveEnabled() && lastSentNanoTime + TimeUnit.MILLISECONDS.toNanos(keepAliveDuration.getMilliseconds()) < currentNanoTime;
        }

        @Override
        public void onStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onShutdown() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private synchronized void reopenSocket() {
            closeSocket();
            openSocket();
        }

        /**
         * Repeatedly tries to open a socket until it is successful,
         * or the hander is stopped, or the handler thread is interrupted.
         *
         * <p>If the socket is non-null when this method returns,
         * then it should be able to be used to send.</p>
         */
        private synchronized void openSocket() {
            int errorCount = 0;
            int destinationIndex = connectedDestinationIndex;
            while (isStarted() && !Thread.currentThread().isInterrupted()) {
                destinationIndex = connectionStrategy.selectNextDestinationIndex(destinationIndex, destinations.size());
                long startWallTime = System.currentTimeMillis();
                Socket tempSocket = null;
                OutputStream tempOutputStream = null;
                /*
                 * Choose next server
                 */
                InetSocketAddress currentDestination = destinations.get(destinationIndex);
                try {
                    /*
                     * Update peerId (for status message)
                     */
                    peerId = "Log destination " + currentDestination + ": ";
                    /*
                     * Delay the connection attempt if the last attempt to the selected destination
                     * was less than the reconnectionDelay.
                     */
                    final long millisSinceLastAttempt = startWallTime - destinationAttemptStartTimes[destinationIndex];
                    if (millisSinceLastAttempt < reconnectionDelay.getMilliseconds()) {
                        final long sleepTime = reconnectionDelay.getMilliseconds() - millisSinceLastAttempt;
                        if (errorCount < MAX_REPEAT_CONNECTION_ERROR_LOG * destinations.size()) {
                            addWarn(peerId + "Waiting " + sleepTime + "ms before attempting reconnection.");
                        }
                        sleepUnlessStopped(sleepTime);
                        // reset the start time to be after the wait period.
                        startWallTime = System.currentTimeMillis();
                    }
                    destinationAttemptStartTimes[destinationIndex] = startWallTime;
                    /*
                     * Set the SO_TIMEOUT so that SSL handshakes will timeout if they take too long.
                     *
                     * Note that SO_TIMEOUT only applies to reads (which occur during the handshake process).
                     */
                    tempSocket = socketFactory.createSocket();
                    tempSocket.setSoTimeout((int) connectionTimeout.getMilliseconds());
                    /*
                     * currentDestination is unresolved, so a new InetSocketAddress
                     * must be created to resolve the hostname.
                     */
                    tempSocket.connect(new InetSocketAddress(getHostString(currentDestination), currentDestination.getPort()), (int) connectionTimeout.getMilliseconds());
                    /*
                     * Trigger SSL handshake immediately and declare the socket unconnected if it fails
                     */
                    if (tempSocket instanceof SSLSocket) {
                        ((SSLSocket) tempSocket).startHandshake();
                    }
                    /*
                     * Issue #218, make buffering the output stream optional.
                     */
                    tempOutputStream = writeBufferSize > 0 ? new BufferedOutputStream(tempSocket.getOutputStream(), writeBufferSize) : tempSocket.getOutputStream();
                    addInfo(peerId + "connection established.");
                    this.socket = tempSocket;
                    this.outputStream = tempOutputStream;
                    boolean shouldUpdateThreadName = (destinationIndex != connectedDestinationIndex);
                    connectedDestinationIndex = destinationIndex;
                    connectedDestination = currentDestination;
                    connectionStrategy.connectSuccess(startWallTime, destinationIndex, destinations.size());
                    if (shouldUpdateThreadName) {
                        /*
                         * destination has changed, so update the thread name
                         */
                        updateCurrentThreadName();
                    }
                    this.readerFuture = scheduleReaderCallable(new ReaderCallable(tempSocket.getInputStream()));
                    fireConnectionOpened(this.socket);
                    /*
                     * wait for initialSendDelay before returning and start sending data in the newly
                     * established connection
                     */
                    sleepUnlessStopped(initialSendDelay.getMilliseconds());
                    return;
                }/*
                 * We have been interrupted (appender stopped) while waiting between connection attempts
                 * or during initialSendDelay
                 */
                 catch (InterruptedException ie) {
                    CloseUtil.closeQuietly(tempOutputStream);
                    CloseUtil.closeQuietly(tempSocket);
                    Thread.currentThread().interrupt();
                } catch (Exception e) {
                    CloseUtil.closeQuietly(tempOutputStream);
                    CloseUtil.closeQuietly(tempSocket);
                    connectionStrategy.connectFailed(startWallTime, destinationIndex, destinations.size());
                    fireConnectionFailed(currentDestination, e);
                    /*
                     * Avoid spamming status messages by checking the MAX_REPEAT_CONNECTION_ERROR_LOG.
                     */
                    if (errorCount++ < MAX_REPEAT_CONNECTION_ERROR_LOG * destinations.size()) {
                        addWarn(peerId + "connection failed.", e);
                    }
                }
            }
        }

        /**
         * Sleep for the given amount of time and throws an {@link InterruptedException} if appender
         * is stopped while waiting.
         *
         * @param millis the amount of time to wait
         * @throws InterruptedException thrown if the appender is stopped while waiting
         */
        private void sleepUnlessStopped(long millis) throws InterruptedException {
            if (shutdownLatch.await(millis, TimeUnit.MILLISECONDS) || !isStarted()) {
                throw new InterruptedException();
            }
        }

        private synchronized void closeSocket() {
            connectedDestination = null;
            CloseUtil.closeQuietly(outputStream);
            outputStream = null;
            CloseUtil.closeQuietly(socket);
            fireConnectionClosed(socket);
            socket = null;
            if (this.readerFuture != null) {
                /*
                 * This shouldn't be necessary, since closing the socket
                 * should cause the read() call to throw an exception.
                 *
                 * But cancel it anyway to be extra-safe.
                 */
                this.readerFuture.cancel(true);
            }
        }

        private void closeEncoder() {
            encoder.stop();
            buffer = null;
        }

        private synchronized void scheduleKeepAlive(long basedOnNanoTime) {
            if (isKeepAliveEnabled() && !Thread.currentThread().isInterrupted()) {
                if (keepAliveRunnable == null) {
                    keepAliveRunnable = new KeepAliveRunnable();
                }
                long delay = TimeUnit.MILLISECONDS.toNanos(keepAliveDuration.getMilliseconds()) - (System.nanoTime() - basedOnNanoTime);
                try {
                    keepAliveFuture = executorService.schedule(keepAliveRunnable, delay, TimeUnit.NANOSECONDS);
                } catch (RejectedExecutionException e) {
                    /*
                     * if scheduling failed, it means that the appender is shutting down.
                     */
                    keepAliveFuture = null;
                }
            }
        }

        private synchronized void unscheduleKeepAlive() {
            if (keepAliveFuture != null) {
                keepAliveFuture.cancel(true);
                try {
                    keepAliveFuture.get();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    // ignore
                } catch (Exception e) {
                    // ignore
                }
            }
        }

        private synchronized void scheduleWriteTimeout() {
            if (isWriteTimeoutEnabled() && !Thread.currentThread().isInterrupted()) {
                if (writeTimeoutRunnable == null) {
                    writeTimeoutRunnable = new WriteTimeoutRunnable();
                }
                long delay = writeTimeout.getMilliseconds();
                try {
                    writeTimeoutFuture = executorService.scheduleWithFixedDelay(writeTimeoutRunnable, delay, delay, TimeUnit.MILLISECONDS);
                } catch (RejectedExecutionException e) {
                    /*
                     * if scheduling failed, it means that the appender is shutting down.
                     */
                    writeTimeoutFuture = null;
                }
            }
        }

        private synchronized void unscheduleWriteTimeout() {
            if (writeTimeoutFuture != null) {
                writeTimeoutFuture.cancel(true);
                try {
                    writeTimeoutFuture.get();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    // ignore
                } catch (Exception e) {
                    // ignore
                }
            }
        }
    }

    /**
     * Wrap exceptions thrown by {@link Encoder}
     */
    private static class EncoderException extends Exception {

        EncoderException(Throwable cause) {
            super(cause);
        }
    }

    /**
     * An extension of logback's {@link ConfigurableSSLSocketFactory}
     * that supports creating unconnected sockets
     * (via {@link UnconnectedConfigurableSSLSocketFactory#createSocket()})
     * so that a custom connection timeout can be used when connecting.
     */
    private static class UnconnectedConfigurableSSLSocketFactory extends ConfigurableSSLSocketFactory {

        private final SSLParametersConfiguration parameters;

        private final SSLSocketFactory delegate;

        UnconnectedConfigurableSSLSocketFactory(SSLParametersConfiguration parameters, SSLSocketFactory delegate) {
            super(parameters, delegate);
            this.parameters = parameters;
            this.delegate = delegate;
        }

        @Override
        public Socket createSocket() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public AbstractLogstashTcpSocketAppender() {
        super();
        setThreadNameFormat(DEFAULT_THREAD_NAME_FORMAT);
    }

    @Override
    protected EventHandler<LogEvent<Event>> createEventHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Future<?> scheduleReaderCallable(Callable<Void> readerCallable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireEventSent(Socket socket, Event event, long durationInNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireEventSendFailure(Event event, Throwable reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireConnectionOpened(Socket socket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireConnectionClosed(Socket socket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireConnectionFailed(InetSocketAddress address, Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoder<Event> getEncoder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEncoder(Encoder<Event> encoder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SocketFactory getSocketFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSocketFactory(SocketFactory socketFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDestination(final String destination) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDestinations(InetSocketAddress... destinations) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getHostString(InetSocketAddress destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateCurrentThreadName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<Object> getThreadNameFormatParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<InetSocketAddress> getDestinations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReconnectionDelay(Duration delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getReconnectionDelay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInitialSendDelay(Duration delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getInitialSendDelay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convenience method for setting {@link PreferPrimaryDestinationConnectionStrategy#setSecondaryConnectionTTL(Duration)}.
     *
     * <p>When the {@link #connectionStrategy} is a {@link PreferPrimaryDestinationConnectionStrategy},
     * this will set its {@link PreferPrimaryDestinationConnectionStrategy#setSecondaryConnectionTTL(Duration)}.</p>
     *
     * @see PreferPrimaryDestinationConnectionStrategy#setSecondaryConnectionTTL(Duration)
     * @param secondaryConnectionTTL the TTL of a connection when connected to a secondary destination
     * @throws IllegalStateException if the {@link #connectionStrategy} is not a {@link PreferPrimaryDestinationConnectionStrategy}
     *
     * @deprecated use {@link PreferPrimaryDestinationConnectionStrategy#setSecondaryConnectionTTL(Duration)} instead.
     */
    @Deprecated
    public void setSecondaryConnectionTTL(Duration secondaryConnectionTTL) {
        addWarn("Setting <secondaryConnectionTTL> directly on the appender is deprecated. " + "Instead you should explicitly set the connection strategy to <preferPrimary> and set its <secondaryConnectionTTL> property to the desired value.");
        if (connectionStrategy instanceof PreferPrimaryDestinationConnectionStrategy) {
            ((PreferPrimaryDestinationConnectionStrategy) connectionStrategy).setSecondaryConnectionTTL(secondaryConnectionTTL);
        } else {
            throw new IllegalStateException(String.format("When setting the secondaryConnectionTTL, the strategy must be a %s. It is currently a %s", PreferPrimaryDestinationConnectionStrategy.class, connectionStrategy));
        }
    }

    /**
     * Convenience method for accessing {@link PreferPrimaryDestinationConnectionStrategy#getSecondaryConnectionTTL()}.
     *
     * @return the secondary connection TTL or {@code null} if the connection strategy is not a {@link PreferPrimaryDestinationConnectionStrategy}.
     * @deprecated use {@link PreferPrimaryDestinationConnectionStrategy#getSecondaryConnectionTTL()} instead.
     *
     * @see #getConnectionStrategy()
     * @see PreferPrimaryDestinationConnectionStrategy#getSecondaryConnectionTTL()
     */
    @Deprecated
    public Duration getSecondaryConnectionTTL() {
        if (connectionStrategy instanceof PreferPrimaryDestinationConnectionStrategy) {
            return ((PreferPrimaryDestinationConnectionStrategy) connectionStrategy).getSecondaryConnectionTTL();
        }
        return null;
    }

    public void setConnectionTimeout(Duration connectionTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getConnectionTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getWriteBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWriteBufferSize(int writeBufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the maximum number of events in the queue.
     * Alias for {@link #getRingBufferSize()}.
     *
     * @return the size of the ring buffer
     * @deprecated use {@link #getRingBufferSize()} instead.
     */
    @Deprecated
    public int getQueueSize() {
        return getRingBufferSize();
    }

    /**
     * Sets the maximum number of events in the queue.
     *
     * @param queueSize the maximum number of entries in the queue.
     * @deprecated use {@link #setRingBufferSize(int)} instead.
     */
    @Deprecated
    public void setQueueSize(int queueSize) {
        addWarn("<queueSize> is deprecated, use <ringBufferSize> instead");
        setRingBufferSize(queueSize);
    }

    public SSLConfiguration getSsl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSsl(SSLConfiguration sslConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getKeepAliveDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKeepAliveDuration(Duration keepAliveDuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKeepAliveMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKeepAliveMessage(String keepAliveMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isKeepAliveEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWriteTimeoutEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Charset getKeepAliveCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKeepAliveCharset(Charset keepAliveCharset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setThreadNameFormat(String threadNameFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DestinationConnectionStrategy getConnectionStrategy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @DefaultClass(DelegateDestinationConnectionStrategy.class)
    public void setConnectionStrategy(DestinationConnectionStrategy destinationConnectionStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<InetSocketAddress> getConnectedDestination() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getWriteTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWriteTimeout(Duration writeTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
