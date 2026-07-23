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
package net.logstash.logback.fieldnames;

import ch.qos.logback.access.common.spi.AccessEvent;

/**
 * These are the default JSON field names that were used to output {@link AccessEvent} details
 * in logstash-logback-encoder versions prior to 5.0.
 * This class exists mainly to provide an easy way to revert to the pre-5.0 defaults.
 *
 * After logstash-logback-encoder 5.0, the defaults are specified in {@link LogstashAccessFieldNames}.
 */
public class Pre50LogstashAccessFieldNames extends LogstashAccessFieldNames {

    public Pre50LogstashAccessFieldNames() {
        setMessage("@message");
        setFieldsMethod("@fields.method");
        setFieldsProtocol("@fields.protocol");
        setFieldsStatusCode("@fields.status_code");
        setFieldsRequestedUrl("@fields.requested_url");
        setFieldsRequestedUri("@fields.requested_uri");
        setFieldsRemoteHost("@fields.remote_host");
        setFieldsRemoteUser("@fields.remote_user");
        setFieldsContentLength("@fields.content_length");
        setFieldsElapsedTime("@fields.elapsed_time");
    }

    public String getFieldsMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsMethod(String fieldsMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldsProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsProtocol(String fieldsProtocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldsStatusCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsStatusCode(String fieldsStatusCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldsRequestedUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsRequestedUrl(String fieldsRequestedUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldsRequestedUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsRequestedUri(String fieldsRequestedUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldsRemoteHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsRemoteHost(String fieldsRemoteHost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldsRemoteUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsRemoteUser(String fieldsRemoteUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldsContentLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsContentLength(String fieldsContentLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldsElapsedTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsElapsedTime(String fieldsElapsedTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldsRequestHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsRequestHeaders(String fieldsRequestHeaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldsResponseHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldsResponseHeaders(String fieldsResponseHeaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
