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
package net.logstash.logback.composite.loggingevent;

import net.logstash.logback.composite.JsonProviders;
import ch.qos.logback.classic.spi.ILoggingEvent;

/**
 * Used to make it make it more convenient to create well-known
 * {@link JsonProviders} via xml configuration.
 * <p>
 * For example, instead of:
 * {@code
 *     <provider class="net.logstash.logback.composite.loggingevent.LoggingEventFormattedTimestampJsonProvider"/>
 * }
 * you can just use:
 * {@code
 *     <timestamp/>
 * }
 */
public class LoggingEventJsonProviders extends JsonProviders<ILoggingEvent> {

    public void addTimestamp(LoggingEventFormattedTimestampJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMessage(MessageJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addRawMessage(RawMessageJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addLoggerName(LoggerNameJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addThreadName(LoggingEventThreadNameJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addLogLevel(LogLevelJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addLogLevelValue(LogLevelValueJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCallerData(CallerDataJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addStackTrace(StackTraceJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addRootStackTraceElement(RootStackTraceElementJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addStackHash(StackHashJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addContextName(ContextNameJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMdc(MdcJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addKeyValuePairs(KeyValuePairsJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTags(TagsJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addLogstashMarkers(LogstashMarkersJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPattern(LoggingEventPatternJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addArguments(ArgumentsJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addNestedField(LoggingEventNestedJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addThrowableClassName(ThrowableClassNameJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addThrowableMessage(ThrowableMessageJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addThrowableRootCauseClassName(ThrowableRootCauseClassNameJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addThrowableRootCauseMessage(ThrowableRootCauseMessageJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSequence(SequenceJsonProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
