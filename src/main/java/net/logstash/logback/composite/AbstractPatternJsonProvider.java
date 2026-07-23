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
package net.logstash.logback.composite;

import java.util.Objects;
import net.logstash.logback.pattern.AbstractJsonPatternParser;
import net.logstash.logback.pattern.AbstractJsonPatternParser.JsonPatternException;
import net.logstash.logback.pattern.NodeWriter;
import ch.qos.logback.access.common.spi.IAccessEvent;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.spi.DeferredProcessingAware;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.ObjectMapper;

/**
 * Transforms an string containing patterns understood by PatternLayouts into JSON output.
 * Delegates most of the work to the {@link AbstractJsonPatternParser} that is to
 * parse the pattern specified.
 * Subclasses must implement {@link #createParser()} method so it returns parser valid for a specified event class.
 *
 * @param <Event> type of event ({@link ILoggingEvent} or {@link IAccessEvent}).
 *
 * @author <a href="mailto:dimas@dataart.com">Dmitry Andrianov</a>
 */
public abstract class AbstractPatternJsonProvider<Event extends DeferredProcessingAware> extends AbstractJsonProvider<Event> implements ObjectMapperAware {

    private NodeWriter<Event> nodeWriter;

    private String pattern;

    protected ObjectMapper objectMapper;

    /**
     * When {@code true}, fields whose values are considered empty
     * will be omitted from JSON output.
     */
    private boolean omitEmptyFields;

    @Override
    public void writeTo(JsonGenerator generator, Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract AbstractJsonPatternParser<Event> createParser();

    public String getPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPattern(final String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setObjectMapper(ObjectMapper objectMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the pattern into a {@link NodeWriter}.
     *
     * @return a {@link NodeWriter}
     * @throws JsonPatternException thrown in case of invalid pattern
     */
    private NodeWriter<Event> initializeNodeWriter() throws JsonPatternException {
        AbstractJsonPatternParser<Event> parser = createParser();
        parser.setOmitEmptyFields(omitEmptyFields);
        return parser.parse(pattern);
    }

    public boolean isOmitEmptyFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOmitEmptyFields(boolean omitEmptyFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
