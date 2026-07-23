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
package net.logstash.logback.stacktrace;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Utility class that generates a hash from any Java {@link Throwable error}
 *
 * @author Pierre Smeyers
 */
public class StackHasher {

    private final StackElementFilter filter;

    /**
     * Constructs a {@link StackHasher} with the given filter.
     *
     * @param filter filter
     */
    public StackHasher(StackElementFilter filter) {
        this.filter = filter;
    }

    /**
     * Constructs a {@link StackHasher} using {@link StackElementFilter#withSourceInfo()} filter
     */
    public StackHasher() {
        this(StackElementFilter.withSourceInfo());
    }

    public String hexHash(Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Deque<String> hexHashes(Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int hash(Throwable error, Deque<String> hexHashes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String toHex(int hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int hash(StackTraceElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
