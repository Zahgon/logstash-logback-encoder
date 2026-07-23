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

import ch.qos.logback.core.Appender;
import ch.qos.logback.core.spi.DeferredProcessingAware;

/**
 * Listens to an appender.
 *
 * For example, a listener implementation could be created for metrics or dynamic error handling.
 */
public interface AppenderListener<Event extends DeferredProcessingAware> {

    default void appenderStarted(Appender<Event> appender) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void appenderStopped(Appender<Event> appender) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void eventAppended(Appender<Event> appender, Event event, long durationInNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void eventAppendFailed(Appender<Event> appender, Event event, Throwable reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
