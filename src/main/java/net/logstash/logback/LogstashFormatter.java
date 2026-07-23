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
package net.logstash.logback;

import java.util.Collections;
import java.util.List;
import net.logstash.logback.composite.ContextJsonProvider;
import net.logstash.logback.composite.FieldNamesAware;
import net.logstash.logback.composite.GlobalCustomFieldsJsonProvider;
import net.logstash.logback.composite.JsonProvider;
import net.logstash.logback.composite.JsonProviders;
import net.logstash.logback.composite.LogstashVersionJsonProvider;
import net.logstash.logback.composite.loggingevent.ArgumentsJsonProvider;
import net.logstash.logback.composite.loggingevent.CallerDataJsonProvider;
import net.logstash.logback.composite.loggingevent.KeyValuePairsJsonProvider;
import net.logstash.logback.composite.loggingevent.LogLevelJsonProvider;
import net.logstash.logback.composite.loggingevent.LogLevelValueJsonProvider;
import net.logstash.logback.composite.loggingevent.LoggerNameJsonProvider;
import net.logstash.logback.composite.loggingevent.LoggingEventCompositeJsonFormatter;
import net.logstash.logback.composite.loggingevent.LoggingEventFormattedTimestampJsonProvider;
import net.logstash.logback.composite.loggingevent.LoggingEventJsonProviders;
import net.logstash.logback.composite.loggingevent.LoggingEventThreadNameJsonProvider;
import net.logstash.logback.composite.loggingevent.LogstashMarkersJsonProvider;
import net.logstash.logback.composite.loggingevent.MdcJsonProvider;
import net.logstash.logback.composite.loggingevent.MessageJsonProvider;
import net.logstash.logback.composite.loggingevent.StackTraceJsonProvider;
import net.logstash.logback.composite.loggingevent.TagsJsonProvider;
import net.logstash.logback.composite.loggingevent.mdc.MdcEntryWriter;
import net.logstash.logback.fieldnames.LogstashFieldNames;
import ch.qos.logback.classic.pattern.ThrowableHandlingConverter;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.spi.ContextAware;
import org.slf4j.MDC;
import org.slf4j.event.KeyValuePair;
import tools.jackson.databind.JsonNode;

/**
 * A {@link LoggingEventCompositeJsonFormatter} that contains a common
 * pre-defined set of {@link JsonProvider}s.
 *
 * The included providers are configured via properties on this
 * formatter, rather than configuring the providers directly.
 * This leads to a somewhat simpler configuration definitions.
 *
 * You cannot remove any of the pre-defined providers, but
 * you can add additional providers via {@link #addProvider(JsonProvider)}.
 *
 * If you would like full control over the providers, you
 * should instead use {@link LoggingEventCompositeJsonFormatter} directly.
 */
public class LogstashFormatter extends LoggingEventCompositeJsonFormatter {

    /**
     * The field names to use when writing the standard event fields
     */
    protected LogstashFieldNames fieldNames;

    private final LoggingEventFormattedTimestampJsonProvider timestampProvider = new LoggingEventFormattedTimestampJsonProvider();

    private final LogstashVersionJsonProvider<ILoggingEvent> versionProvider = new LogstashVersionJsonProvider<>();

    private final MessageJsonProvider messageProvider = new MessageJsonProvider();

    private final LoggerNameJsonProvider loggerNameProvider = new LoggerNameJsonProvider();

    private final LoggingEventThreadNameJsonProvider threadNameProvider = new LoggingEventThreadNameJsonProvider();

    private final LogLevelJsonProvider logLevelProvider = new LogLevelJsonProvider();

    private final LogLevelValueJsonProvider logLevelValueProvider = new LogLevelValueJsonProvider();

    /**
     * When not null, the caller information is included in the logged data.
     * Note: calculating the caller data is an expensive operation.
     */
    private CallerDataJsonProvider callerDataProvider;

    private final StackTraceJsonProvider stackTraceProvider = new StackTraceJsonProvider();

    private ContextJsonProvider<ILoggingEvent> contextProvider = new ContextJsonProvider<>();

    /**
     * When not null, {@link MDC} properties will be included according
     * to the logic in {@link MdcJsonProvider}.
     */
    private MdcJsonProvider mdcProvider = new MdcJsonProvider();

    /**
     * When not null, {@link KeyValuePair} properties will be included according
     * to the logic in {@link KeyValuePairsJsonProvider}.
     */
    private KeyValuePairsJsonProvider keyValuePairsProvider = new KeyValuePairsJsonProvider();

    private GlobalCustomFieldsJsonProvider<ILoggingEvent> globalCustomFieldsProvider;

    /**
     * When not null, markers will be included according
     * to the logic in {@link TagsJsonProvider}
     */
    private TagsJsonProvider tagsProvider = new TagsJsonProvider();

    private final LogstashMarkersJsonProvider logstashMarkersProvider = new LogstashMarkersJsonProvider();

    private ArgumentsJsonProvider argumentsProvider = new ArgumentsJsonProvider();

    public LogstashFormatter(ContextAware declaredOrigin) {
        this(declaredOrigin, false);
    }

    public LogstashFormatter(ContextAware declaredOrigin, boolean includeCallerData) {
        this(declaredOrigin, includeCallerData, null);
    }

    public LogstashFormatter(ContextAware declaredOrigin, boolean includeCallerData, JsonNode customFields) {
        super(declaredOrigin);
        this.fieldNames = new LogstashFieldNames();
        setIncludeCallerData(includeCallerData);
        setCustomFields(customFields);
        getProviders().addTimestamp(this.timestampProvider);
        getProviders().addVersion(this.versionProvider);
        getProviders().addMessage(this.messageProvider);
        getProviders().addLoggerName(this.loggerNameProvider);
        getProviders().addThreadName(this.threadNameProvider);
        getProviders().addLogLevel(this.logLevelProvider);
        getProviders().addLogLevelValue(this.logLevelValueProvider);
        getProviders().addCallerData(this.callerDataProvider);
        getProviders().addStackTrace(this.stackTraceProvider);
        getProviders().addContext(this.contextProvider);
        getProviders().addMdc(this.mdcProvider);
        getProviders().addKeyValuePairs(this.keyValuePairsProvider);
        getProviders().addGlobalCustomFields(this.globalCustomFieldsProvider);
        getProviders().addTags(this.tagsProvider);
        getProviders().addLogstashMarkers(this.logstashMarkersProvider);
        getProviders().addArguments(this.argumentsProvider);
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    protected void configureProviderFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeCallerData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeCallerData(boolean includeCallerData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCustomFieldsAsString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomFieldsFromString(String customFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomFields(JsonNode customFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonNode getCustomFields() {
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

    public boolean isIncludeKeyValuePairs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeKeyValuePairs(boolean includeKeyValuePairs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeTags(boolean includeTags) {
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

    public List<String> getIncludeKeyValueKeyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIncludeKeyValueKeyName(String includedKeyValueKeyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeKeyValueKeyNames(List<String> includeKeyValueKeyNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExcludeKeyValueKeyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addExcludeKeyValueKeyName(String excludedKeyValueKeyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExcludeKeyValueKeyNames(List<String> excludeKeyValueKeyNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addKeyValueKeyFieldName(String keyValueKeyFieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeContext(boolean includeContext) {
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

    public void addProvider(JsonProvider<ILoggingEvent> provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LoggingEventJsonProviders getProviders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogstashFieldNames getFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldNames(LogstashFieldNames fieldNames) {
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

    @Override
    public void setProviders(JsonProviders<ILoggingEvent> jsonProviders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
