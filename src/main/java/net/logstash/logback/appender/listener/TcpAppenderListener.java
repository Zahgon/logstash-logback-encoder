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
package net.logstash.logback.appender.listener;

import java.net.InetSocketAddress;
import java.net.Socket;
import ch.qos.logback.core.Appender;
import ch.qos.logback.core.spi.DeferredProcessingAware;

/**
 * Listens to a TCP appender.
 *
 * Methods will be invoked in the thread that is sending the events over the TCP connection.
 * Therefore, ensure that the methods complete quickly, so that future events are not delayed.
 */
public interface TcpAppenderListener<Event extends DeferredProcessingAware> extends AppenderListener<Event> {

    default void eventSent(Appender<Event> appender, Socket socket, Event event, long durationInNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void eventSendFailure(Appender<Event> appender, Event event, Throwable reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void connectionOpened(Appender<Event> appender, Socket socket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void connectionFailed(Appender<Event> appender, InetSocketAddress address, Throwable reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void connectionClosed(Appender<Event> appender, Socket socket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
