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
import net.logstash.logback.composite.loggingevent.mdc.MdcEntryWriter;
import net.logstash.logback.fieldnames.LogstashFieldNames;
import ch.qos.logback.classic.spi.ILoggingEvent;
import org.slf4j.MDC;
import tools.jackson.core.JsonGenerator;

/**
 * Includes {@link MDC} properties in the JSON output according to
 * {@link #includeMdcKeyNames} and {@link #excludeMdcKeyNames}.
 *
 * <p>There are three valid combinations of {@link #includeMdcKeyNames}
 * and {@link #excludeMdcKeyNames}:</p>
 *
 * <ol>
 * <li>When {@link #includeMdcKeyNames} and {@link #excludeMdcKeyNames}
 *     are both empty, then all entries will be included.</li>
 * <li>When {@link #includeMdcKeyNames} is not empty and
 *     {@link #excludeMdcKeyNames} is empty, then only those entries
 *     with key names in {@link #includeMdcKeyNames} will be included.</li>
 * <li>When {@link #includeMdcKeyNames} is empty and
 *     {@link #excludeMdcKeyNames} is not empty, then all entries except those
 *     with key names in {@link #excludeMdcKeyNames} will be included.</li>
 * </ol>
 *
 * <p>It is a configuration error for both {@link #includeMdcKeyNames}
 * and {@link #excludeMdcKeyNames} to be not empty.</p>
 *
 * <p>By default, for each entry in the MDC, the MDC key is output as the field name.
 * This can be changed by specifying an explicit field name to use for an MDC key
 * via {@link #addMdcKeyFieldName(String)}</p>
 *
 * <p>If the fieldName is set, then the properties will be written
 * to that field as a subobject.
 * Otherwise, the properties are written inline.</p>
 *
 * <p>The output of the MDC entry values can be manipulated by the provided
 * {@link #mdcEntryWriters}. By default, all MDC entry values are written as texts.
 */
public class MdcJsonProvider extends AbstractFieldJsonProvider<ILoggingEvent> implements FieldNamesAware<LogstashFieldNames> {

    /**
     * See {@link MdcJsonProvider}.
     */
    protected List<String> includeMdcKeyNames = new ArrayList<>();

    /**
     * See {@link MdcJsonProvider}.
     */
    protected List<String> excludeMdcKeyNames = new ArrayList<>();

    protected final Map<String, String> mdcKeyFieldNames = new HashMap<>();

    /**
     * See {@link MdcJsonProvider}.
     */
    protected final List<MdcEntryWriter> mdcEntryWriters = new ArrayList<>();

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

    public List<String> getIncludeMdcKeyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIncludeMdcKeyName(String includedMdcKeyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeMdcKeyNames(List<String> includeMdcKeyNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExcludeMdcKeyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addExcludeMdcKeyName(String excludedMdcKeyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExcludeMdcKeyNames(List<String> excludeMdcKeyNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getMdcKeyFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<MdcEntryWriter> getMdcEntryWriters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMdcEntryWriter(MdcEntryWriter mdcEntryWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMdcKeyFieldName(String mdcKeyFieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes the MDC entry with the given generator by iterating over the chain of {@link #mdcEntryWriters}
     * in the given order till the first {@link MdcEntryWriter} returns true.
     * <p>
     * If none of the {@link #mdcEntryWriters} returned true, the MDC field is written as String value by default.
     *
     * @param generator the generator to write the entry to.
     * @param fieldName the field name to use when writing the entry.
     * @param mdcKey    the key of the MDC map entry.
     * @param mdcValue  the value of the MDC map entry.
     */
    private void writeMdcEntry(JsonGenerator generator, String fieldName, String mdcKey, String mdcValue) {
        for (MdcEntryWriter mdcEntryWriter : this.mdcEntryWriters) {
            if (mdcEntryWriter.writeMdcEntry(generator, fieldName, mdcKey, mdcValue)) {
                return;
            }
        }
        generator.writePOJOProperty(fieldName, mdcValue);
    }
}
