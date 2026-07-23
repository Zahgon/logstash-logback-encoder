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
package net.logstash.logback.argument;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Supplier;
import net.logstash.logback.marker.MapEntriesAppendingMarker;
import net.logstash.logback.marker.ObjectAppendingMarker;
import net.logstash.logback.marker.ObjectFieldsAppendingMarker;
import net.logstash.logback.marker.RawJsonAppendingMarker;
import ch.qos.logback.core.Context;
import ch.qos.logback.core.status.StatusManager;
import ch.qos.logback.core.status.WarnStatus;
import org.slf4j.ILoggerFactory;
import org.slf4j.LoggerFactory;

/**
 * Factory for creating {@link StructuredArgument}s.
 */
public class StructuredArguments {

    /**
     * The default message format used when writing key value pairs to the log message.
     */
    public static final String DEFAULT_KEY_VALUE_MESSAGE_FORMAT_PATTERN = "{0}={1}";

    /**
     * A message format pattern that will only write
     * the argument value to a log message (i.e. it won't write the key).
     */
    public static final String VALUE_ONLY_MESSAGE_FORMAT_PATTERN = "{1}";

    private StructuredArguments() {
    }

    public static StructuredArgument keyValue(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument kv(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument keyValue(String key, Object value, String messageFormatPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument kv(String key, Object value, String messageFormatPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument value(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument v(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument entries(Map<?, ?> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument e(Map<?, ?> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument fields(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument f(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument array(String fieldName, Object... objects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument a(String fieldName, Object... objects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument raw(String fieldName, String rawJsonValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument r(String fieldName, String rawJsonValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StructuredArgument defer(Supplier<? extends StructuredArgument> structuredArgumentSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
