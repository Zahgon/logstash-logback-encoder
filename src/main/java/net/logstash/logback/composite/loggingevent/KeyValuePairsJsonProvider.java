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

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.logstash.logback.composite.AbstractFieldJsonProvider;
import net.logstash.logback.composite.FieldNamesAware;
import net.logstash.logback.fieldnames.LogstashFieldNames;
import ch.qos.logback.classic.spi.ILoggingEvent;
import org.slf4j.event.KeyValuePair;
import tools.jackson.core.JsonGenerator;

/**
 * Includes key value pairs added from slf4j's fluent api in the output according to
 * {@link #includeKeyNames} and {@link #excludeKeyNames}.
 *
 * <p>There are three valid combinations of {@link #includeKeyNames}
 * and {@link #excludeKeyNames}:</p>
 *
 * <ol>
 * <li>When {@link #includeKeyNames} and {@link #excludeKeyNames}
 *     are both empty, then all entries will be included.</li>
 * <li>When {@link #includeKeyNames} is not empty and
 *     {@link #excludeKeyNames} is empty, then only those entries
 *     with key names in {@link #includeKeyNames} will be included.</li>
 * <li>When {@link #includeKeyNames} is empty and
 *     {@link #excludeKeyNames} is not empty, then all entries except those
 *     with key names in {@link #excludeKeyNames} will be included.</li>
 * </ol>
 *
 * <p>It is a configuration error for both {@link #includeKeyNames}
 * and {@link #excludeKeyNames} to be not empty.</p>
 *
 * <p>By default, for each key value pair, the key is output as the field name.
 * This can be changed by specifying an explicit field name to use for a ke
 * via {@link #addKeyFieldName(String)}</p>
 *
 * <p>If the fieldName is set, then the pairs will be written
 * to that field as a subobject.
 * Otherwise, the pairs are written inline.</p>
 */
public class KeyValuePairsJsonProvider extends AbstractFieldJsonProvider<ILoggingEvent> implements FieldNamesAware<LogstashFieldNames> {

    /**
     * See {@link KeyValuePairsJsonProvider}.
     */
    private List<String> includeKeyNames = new ArrayList<>();

    /**
     * See {@link KeyValuePairsJsonProvider}.
     */
    private List<String> excludeKeyNames = new ArrayList<>();

    private final Map<String, String> keyFieldNames = new HashMap<>();

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTo(JsonGenerator generator, ILoggingEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFieldNames(LogstashFieldNames fieldNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getIncludeKeyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIncludeKeyName(String includedKeyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeKeyNames(List<String> includeKeyNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExcludeKeyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addExcludeKeyName(String excludedKeyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExcludeKeyNames(List<String> excludeKeyNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getKeyFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addKeyFieldName(String keyFieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
