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
package net.logstash.logback.appender;

import java.io.IOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.logstash.logback.appender.listener.AppenderListener;
import ch.qos.logback.core.Layout;
import ch.qos.logback.core.net.SyslogAppenderBase;
import ch.qos.logback.core.net.SyslogOutputStream;
import ch.qos.logback.core.spi.DeferredProcessingAware;

/**
 * An appender that sends events over UDP using a custom {@link Layout}.
 */
public class AbstractLogstashUdpSocketAppender<Event extends DeferredProcessingAware> extends SyslogAppenderBase<Event> {

    private Layout<Event> layout;

    /**
     * These listeners will be notified when certain events occur on this appender.
     */
    private final List<AppenderListener<Event>> listeners = new ArrayList<>();

    private SyslogOutputStream syslogOutputStream;

    public AbstractLogstashUdpSocketAppender() {
        // NOTE: this value is never used
        setFacility("NEWS");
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
    public Layout<Event> buildLayout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void append(Event eventObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireAppenderStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireAppenderStopped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireEventAppended(Event event, long durationInNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fireEventAppendFailed(Event event, Throwable reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSeverityForEvent(Object eventObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHost(String host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Layout<Event> getLayout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLayout(Layout<Event> layout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addListener(AppenderListener<Event> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeListener(AppenderListener<Event> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SyslogOutputStream createOutputStream() throws UnknownHostException, SocketException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
