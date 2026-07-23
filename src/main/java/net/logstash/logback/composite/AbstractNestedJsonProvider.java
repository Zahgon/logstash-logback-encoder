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
import ch.qos.logback.access.common.spi.IAccessEvent;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.spi.DeferredProcessingAware;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.ObjectMapper;

/**
 * A {@link JsonProvider} that nests other providers within a subobject.
 *
 * @param <Event> type of event ({@link ILoggingEvent} or {@link IAccessEvent}).
 */
public abstract class AbstractNestedJsonProvider<Event extends DeferredProcessingAware> extends AbstractFieldJsonProvider<Event> implements ObjectMapperAware {

    public static final String FIELD_NESTED = "nested";

    /**
     * The providers that are used to populate the output nested JSON object.
     */
    private JsonProviders<Event> jsonProviders = new JsonProviders<>();

    public AbstractNestedJsonProvider() {
        setFieldName(FIELD_NESTED);
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTo(JsonGenerator generator, Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonProviders<Event> getProviders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProviders(JsonProviders<Event> jsonProviders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setObjectMapper(ObjectMapper objectMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepareForDeferredProcessing(Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
