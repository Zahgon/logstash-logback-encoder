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

import net.logstash.logback.LogstashAccessFormatter;
import net.logstash.logback.composite.AbstractCompositeJsonFormatter;
import net.logstash.logback.composite.JsonProvider;
import net.logstash.logback.composite.JsonProviders;
import net.logstash.logback.composite.accessevent.HeaderFilter;
import net.logstash.logback.composite.accessevent.IncludeExcludeHeaderFilter;
import net.logstash.logback.fieldnames.LogstashAccessFieldNames;
import ch.qos.logback.access.common.spi.IAccessEvent;
import ch.qos.logback.core.joran.spi.DefaultClass;

public class LogstashAccessEncoder extends AccessEventCompositeJsonEncoder {

    @Override
    protected AbstractCompositeJsonFormatter<IAccessEvent> createFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LogstashAccessFormatter getFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addProvider(JsonProvider<IAccessEvent> provider) {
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

    public void setCustomFields(String customFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCustomFields() {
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

    public String getMessagePattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessagePattern(String messagePattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeContext(boolean includeContext) {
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
}
