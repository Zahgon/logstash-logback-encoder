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
package net.logstash.logback.composite;

import java.util.Map;
import net.logstash.logback.fieldnames.LogstashCommonFieldNames;
import tools.jackson.core.JsonGenerator;

/**
 * Utilities for writing JSON
 *
 * <p>Note: This class is for internal use only and subject to backward incompatible change
 * at any time.
 */
public class JsonWritingUtils {

    public static void writeMapEntries(JsonGenerator generator, Map<?, ?> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeMapStringFields(JsonGenerator generator, String fieldName, Map<String, String> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeMapStringFields(JsonGenerator generator, String fieldName, Map<String, String> map, boolean lowerCaseKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeStringArrayField(JsonGenerator generator, String fieldName, String[] fieldValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeStringField(JsonGenerator generator, String fieldName, String fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeNumberField(JsonGenerator generator, String fieldName, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeNumberField(JsonGenerator generator, String fieldName, long fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean shouldWriteField(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
