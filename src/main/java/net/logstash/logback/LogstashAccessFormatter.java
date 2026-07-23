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

import net.logstash.logback.composite.ContextJsonProvider;
import net.logstash.logback.composite.FieldNamesAware;
import net.logstash.logback.composite.GlobalCustomFieldsJsonProvider;
import net.logstash.logback.composite.JsonProvider;
import net.logstash.logback.composite.JsonProviders;
import net.logstash.logback.composite.LogstashVersionJsonProvider;
import net.logstash.logback.composite.accessevent.AccessEventCompositeJsonFormatter;
import net.logstash.logback.composite.accessevent.AccessEventFormattedTimestampJsonProvider;
import net.logstash.logback.composite.accessevent.AccessEventJsonProviders;
import net.logstash.logback.composite.accessevent.AccessEventPatternJsonProvider;
import net.logstash.logback.composite.accessevent.AccessMessageJsonProvider;
import net.logstash.logback.composite.accessevent.ContentLengthJsonProvider;
import net.logstash.logback.composite.accessevent.ElapsedTimeJsonProvider;
import net.logstash.logback.composite.accessevent.HeaderFilter;
import net.logstash.logback.composite.accessevent.IncludeExcludeHeaderFilter;
import net.logstash.logback.composite.accessevent.MethodJsonProvider;
import net.logstash.logback.composite.accessevent.ProtocolJsonProvider;
import net.logstash.logback.composite.accessevent.RemoteHostJsonProvider;
import net.logstash.logback.composite.accessevent.RemoteUserJsonProvider;
import net.logstash.logback.composite.accessevent.RequestHeadersJsonProvider;
import net.logstash.logback.composite.accessevent.RequestedUriJsonProvider;
import net.logstash.logback.composite.accessevent.RequestedUrlJsonProvider;
import net.logstash.logback.composite.accessevent.ResponseHeadersJsonProvider;
import net.logstash.logback.composite.accessevent.StatusCodeJsonProvider;
import net.logstash.logback.fieldnames.LogstashAccessFieldNames;
import ch.qos.logback.access.common.spi.IAccessEvent;
import ch.qos.logback.core.joran.spi.DefaultClass;
import ch.qos.logback.core.spi.ContextAware;
import tools.jackson.databind.JsonNode;

/**
 * A {@link AccessEventCompositeJsonFormatter} that contains a common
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
 * should instead use {@link AccessEventCompositeJsonFormatter} directly.
 */
public class LogstashAccessFormatter extends AccessEventCompositeJsonFormatter {

    /**
     * The field names to use when writing the access event fields
     */
    protected LogstashAccessFieldNames fieldNames = new LogstashAccessFieldNames();

    private final AccessEventFormattedTimestampJsonProvider timestampProvider = new AccessEventFormattedTimestampJsonProvider();

    private final LogstashVersionJsonProvider<IAccessEvent> versionProvider = new LogstashVersionJsonProvider<>();

    private final MethodJsonProvider methodProvider = new MethodJsonProvider();

    private final ProtocolJsonProvider protocolProvider = new ProtocolJsonProvider();

    private final StatusCodeJsonProvider statusCodeProvider = new StatusCodeJsonProvider();

    private final RequestedUrlJsonProvider requestedUrlProvider = new RequestedUrlJsonProvider();

    private final RequestedUriJsonProvider requestedUriProvider = new RequestedUriJsonProvider();

    private final RemoteHostJsonProvider remoteHostProvider = new RemoteHostJsonProvider();

    private final RemoteUserJsonProvider remoteUserProvider = new RemoteUserJsonProvider();

    private final ContentLengthJsonProvider contentLengthProvider = new ContentLengthJsonProvider();

    private final ElapsedTimeJsonProvider elapsedTimeProvider = new ElapsedTimeJsonProvider();

    private final RequestHeadersJsonProvider requestHeadersProvider = new RequestHeadersJsonProvider();

    private final ResponseHeadersJsonProvider responseHeadersProvider = new ResponseHeadersJsonProvider();

    private JsonProvider<IAccessEvent> messageProvider;

    private ContextJsonProvider<IAccessEvent> contextProvider = new ContextJsonProvider<>();

    private GlobalCustomFieldsJsonProvider<IAccessEvent> globalCustomFieldsProvider;

    private String messagePattern;

    public LogstashAccessFormatter(ContextAware declaredOrigin) {
        super(declaredOrigin);
        getProviders().addTimestamp(this.timestampProvider);
        getProviders().addVersion(this.versionProvider);
        getProviders().addMethod(this.methodProvider);
        getProviders().addProtocol(this.protocolProvider);
        getProviders().addStatusCode(this.statusCodeProvider);
        getProviders().addRequestedUrl(this.requestedUrlProvider);
        getProviders().addRequestedUri(this.requestedUriProvider);
        getProviders().addRemoteHost(this.remoteHostProvider);
        getProviders().addRemoteUser(this.remoteUserProvider);
        getProviders().addContentLength(this.contentLengthProvider);
        getProviders().addElapsedTime(this.elapsedTimeProvider);
        getProviders().addRequestHeaders(this.requestHeadersProvider);
        getProviders().addResponseHeaders(this.responseHeadersProvider);
        getProviders().addContext(this.contextProvider);
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateMessageProvider() {
        getProviders().removeProvider(this.messageProvider);
        if (this.messagePattern != null) {
            // Build JSON object of the form:
            //
            //    { "fieldName": "messagePattern" }
            //
            String accessEventPattern = "{\"" + this.fieldNames.getMessage() + "\": \"" + escapeJson(this.messagePattern) + "\"}";
            AccessEventPatternJsonProvider messagePatternProvider = new AccessEventPatternJsonProvider();
            messagePatternProvider.setPattern(accessEventPattern);
            this.messageProvider = messagePatternProvider;
        } else {
            AccessMessageJsonProvider accessMessageJsonProvider = new AccessMessageJsonProvider();
            accessMessageJsonProvider.setTimeZone(this.timestampProvider.getTimeZone());
            this.messageProvider = accessMessageJsonProvider;
        }
        getProviders().addProvider(this.messageProvider);
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    protected void configureProviderFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addProvider(JsonProvider<IAccessEvent> provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AccessEventJsonProviders getProviders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogstashAccessFieldNames getFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldNames(LogstashAccessFieldNames fieldNames) {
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

    public boolean getLowerCaseHeaderNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLowerCaseHeaderNames(boolean lowerCaseHeaderNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HeaderFilter getRequestHeaderFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @DefaultClass(IncludeExcludeHeaderFilter.class)
    public void setRequestHeaderFilter(HeaderFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HeaderFilter getResponseHeaderFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @DefaultClass(IncludeExcludeHeaderFilter.class)
    public void setResponseHeaderFilter(HeaderFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeContext(boolean includeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMessagePattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessagePattern(String messagePattern) {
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

    @Override
    public void setProviders(JsonProviders<IAccessEvent> jsonProviders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String escapeJson(String str) {
        return str.replace("\"", "\\\"");
    }
}
