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

import net.logstash.logback.composite.accessevent.AccessMessageJsonProvider;
import net.logstash.logback.composite.accessevent.ContentLengthJsonProvider;
import net.logstash.logback.composite.accessevent.ElapsedTimeJsonProvider;
import net.logstash.logback.composite.accessevent.MethodJsonProvider;
import net.logstash.logback.composite.accessevent.ProtocolJsonProvider;
import net.logstash.logback.composite.accessevent.RemoteHostJsonProvider;
import net.logstash.logback.composite.accessevent.RemoteUserJsonProvider;
import net.logstash.logback.composite.accessevent.RequestedUriJsonProvider;
import net.logstash.logback.composite.accessevent.RequestedUrlJsonProvider;
import net.logstash.logback.composite.accessevent.StatusCodeJsonProvider;

public class LogstashAccessFieldNames extends LogstashCommonFieldNames {

    private String method = MethodJsonProvider.FIELD_METHOD;

    private String protocol = ProtocolJsonProvider.FIELD_PROTOCOL;

    private String statusCode = StatusCodeJsonProvider.FIELD_STATUS_CODE;

    private String requestedUrl = RequestedUrlJsonProvider.FIELD_REQUESTED_URL;

    private String requestedUri = RequestedUriJsonProvider.FIELD_REQUESTED_URI;

    private String remoteHost = RemoteHostJsonProvider.FIELD_REMOTE_HOST;

    private String remoteUser = RemoteUserJsonProvider.FIELD_REMOTE_USER;

    private String contentLength = ContentLengthJsonProvider.FIELD_CONTENT_LENGTH;

    private String elapsedTime = ElapsedTimeJsonProvider.FIELD_ELAPSED_TIME;

    /*
     * By default:
     * requestHeaders and responseHeaders are ignored
     * because those fields can be quite big.
     */
    private String requestHeaders;

    private String responseHeaders;

    public LogstashAccessFieldNames() {
        setMessage(AccessMessageJsonProvider.FIELD_MESSAGE);
    }

    public String getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMethod(String method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProtocol(String protocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStatusCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatusCode(String statusCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRequestedUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestedUrl(String requestedUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRequestedUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestedUri(String requestedUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRemoteHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRemoteHost(String remoteHost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRemoteUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRemoteUser(String remoteUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getContentLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContentLength(String contentLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getElapsedTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setElapsedTime(String elapsedTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRequestHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestHeaders(String requestHeaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResponseHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResponseHeaders(String responseHeaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
