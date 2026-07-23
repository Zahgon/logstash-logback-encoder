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
package net.logstash.logback.marker;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Marker;

/**
 * A simple implementation of the SLF4J {@link Marker} interface.
 */
@SuppressWarnings("serial")
class LogstashBasicMarker implements Marker {

    /**
     * The marker name
     */
    private final String name;

    /**
     * Referenced markers - initialized the first time a marker is added
     */
    private volatile List<Marker> referenceList;

    LogstashBasicMarker(String name) {
        this.name = Objects.requireNonNull(name);
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(Marker reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasReferences() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Deprecated
    @Override
    public boolean hasChildren() {
        return hasReferences();
    }

    @Override
    public Iterator<Marker> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(Marker referenceToRemove) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(Marker other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
