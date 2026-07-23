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
package net.logstash.logback.encoder;

import java.util.List;
import net.logstash.logback.LogstashFormatter;
import net.logstash.logback.composite.AbstractCompositeJsonFormatter;
import net.logstash.logback.composite.JsonProvider;
import net.logstash.logback.composite.JsonProviders;
import net.logstash.logback.composite.loggingevent.mdc.MdcEntryWriter;
import net.logstash.logback.fieldnames.LogstashFieldNames;
import ch.qos.logback.classic.pattern.ThrowableHandlingConverter;
import ch.qos.logback.classic.spi.ILoggingEvent;

public class LogstashEncoder extends LoggingEventCompositeJsonEncoder {

    @Override
    protected AbstractCompositeJsonFormatter<ILoggingEvent> createFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LogstashFormatter getFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addProvider(JsonProvider<ILoggingEvent> provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeCallerData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeCallerData(boolean includeCallerData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomFields(String customFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCustomFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogstashFieldNames getFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldNames(LogstashFieldNames fieldNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getShortenedLoggerNameLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShortenedLoggerNameLength(int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeMdc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeMdc(boolean includeMdc) {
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

    public void addMdcKeyFieldName(String mdcKeyFieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<MdcEntryWriter> getMdcEntryWriters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMdcEntryWriter(MdcEntryWriter mdcEntryWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeKeyValuePairs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeKeyValuePairs(boolean includeKeyValuePairs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIncludeKeyValueKeyName(String includedKeyValueKeyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getIncludeKeyValueKeyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeKeyValueKeyNames(List<String> includeKeyValueKeyNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addExcludeKeyValueKeyName(String excludedKeyValueKeyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExcludeKeyValueKeyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExcludeKeyValueKeyNames(List<String> excludedKeyValueKeyNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addKeyValueKeyFieldName(String keyValueKeyFieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeTags(boolean includeTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeContext(boolean includeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeStructuredArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeStructuredArguments(boolean includeStructuredArguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeNonStructuredArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeNonStructuredArguments(boolean includeNonStructuredArguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNonStructuredArgumentsFieldPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNonStructuredArgumentsFieldPrefix(String nonStructuredArgumentsFieldPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThrowableHandlingConverter getThrowableConverter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setThrowableConverter(ThrowableHandlingConverter throwableConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWriteStackTraceAsArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWriteStackTraceAsArray(boolean writeStackTraceAsArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimeZone(String timeZoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTimestampPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimestampPattern(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWriteVersionAsInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWriteVersionAsInteger(boolean writeVersionAsInteger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMessageSplitRegex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessageSplitRegex(String messageSplitRegex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setProviders(JsonProviders<ILoggingEvent> jsonProviders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
