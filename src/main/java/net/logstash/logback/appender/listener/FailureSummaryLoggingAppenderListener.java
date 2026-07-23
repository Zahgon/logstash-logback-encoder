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

import java.time.Duration;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.TimeZone;
import net.logstash.logback.argument.StructuredArguments;
import ch.qos.logback.core.spi.DeferredProcessingAware;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A {@link TcpAppenderListener} that logs a warning message on the first
 * append/send/connect success after a series of consecutive failures.
 * The warning message includes the number of consecutive failures,
 * the timestamp of the first failure,
 * and the duration between the first and last failures.
 *
 * <p>The default logger to which the event is sent is the fully qualified name of {@link FailureSummaryLoggingAppenderListener},
 * and can be changed by calling {@link #setLoggerName(String)}.</p>
 */
public class FailureSummaryLoggingAppenderListener<Event extends DeferredProcessingAware> extends FailureSummaryAppenderListener<Event> {

    private volatile Logger logger = LoggerFactory.getLogger(FailureSummaryLoggingAppenderListener.class);

    @Override
    protected void handleFailureSummary(FailureSummary failureSummary, CallbackType callbackType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLoggerName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLoggerName(String loggerName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
