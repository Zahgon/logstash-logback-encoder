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
package net.logstash.logback.status;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.spi.ContextAware;
import ch.qos.logback.core.spi.ContextAwareBase;
import ch.qos.logback.core.spi.LifeCycle;
import ch.qos.logback.core.status.Status;
import ch.qos.logback.core.status.StatusListener;

/**
 * A {@link StatusListener} that delegates to another {@link StatusListener}
 */
public class DelegatingStatusListener extends ContextAwareBase implements StatusListener, LifeCycle {

    private StatusListener delegate;

    private volatile boolean started;

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addStatusEvent(Status status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setContext(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StatusListener getDelegate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDelegate(StatusListener delegate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
