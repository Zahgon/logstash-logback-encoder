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
package net.logstash.logback.pattern;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.logstash.logback.util.StringUtils;
import ch.qos.logback.core.Context;
import ch.qos.logback.core.pattern.Converter;
import ch.qos.logback.core.pattern.LiteralConverter;
import ch.qos.logback.core.pattern.PatternLayoutBase;
import ch.qos.logback.core.pattern.PostCompileProcessor;

/**
 * Adapter around a {@link PatternLayoutBase} to allow writing the pattern into a supplied {@link StringBuilder}
 * instead of returning a String.
 *
 * The adapter also throws an {@link IllegalArgumentException} upon start when the configured pattern is not a
 * valid pattern layout instead of simply emitting an ERROR status.
 *
 * @author brenuart
 */
public class PatternLayoutAdapter<E> {

    /**
     * Regex pattern matching error place holders inserted by PatternLayout when it
     * fails to parse the pattern
     */
    private static final Pattern ERROR_PATTERN = Pattern.compile("%PARSER_ERROR\\[(.*)\\]");

    /**
     * The wrapped pattern layout instance
     */
    private final PatternLayoutBase<E> layout;

    /**
     * The "head" converter of the pattern.
     * Initialized when the pattern is started.
     * Can stay null after the PatternLayout is started when the pattern is empty
     * or a parse error occurred.
     */
    private Converter<E> head;

    private boolean headCaptured;

    public PatternLayoutAdapter(PatternLayoutBase<E> layout) {
        this.layout = Objects.requireNonNull(layout);
    }

    public void setContext(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPattern(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start() throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(StringBuilder strBuilder, E event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isConstant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getConstantValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isConstantConverter(Converter<E> converter) {
        return converter instanceof LiteralConverter;
    }

    private class HeadConverterCapture implements PostCompileProcessor<E> {

        @Override
        public void process(Context context, Converter<E> head) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
