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

import ch.qos.logback.core.status.OnPrintStreamStatusListenerBase;
import ch.qos.logback.core.status.Status;
import ch.qos.logback.core.status.StatusListener;

/**
 * A {@link DelegatingStatusListener} that filters {@link Status} events based on their level
 * (e.g. {@link Status#INFO}, {@link Status#WARN}, {@link Status#ERROR})
 * before forwarding the status event to the delegate.
 *
 * <p>Only those {@link Status} events whose level is greater than or equal to
 * the configured level will be forwarded to the delegate {@link StatusListener}.
 * For example if level is {@link Status#WARN}, then status' whose level is
 * {@link Status#WARN} or {@link Status#ERROR} will be forwarded.</p>
 */
public class LevelFilteringStatusListener extends DelegatingStatusListener {

    private int statusLevel = Status.INFO;

    @Override
    public void addStatusEvent(Status status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLevel(String level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLevelValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLevelValue(int levelValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDelegate(StatusListener delegate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
