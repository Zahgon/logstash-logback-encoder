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

import java.util.List;
import java.util.regex.Pattern;

/**
 * Component in charge of accepting or rejecting {@link StackTraceElement elements} when computing a stack trace hash
 */
public abstract class StackElementFilter {

    /**
     * Tests whether or not the specified {@link StackTraceElement} should be
     * accepted when computing a stack hash.
     *
     * @param element The {@link StackTraceElement} to be tested
     * @return {@code true} if and only if {@code element} should be accepted
     */
    public abstract boolean accept(StackTraceElement element);

    public static final StackElementFilter any() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final StackElementFilter withSourceInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final StackElementFilter byPattern(final List<Pattern> excludes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
