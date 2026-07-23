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

import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.function.Supplier;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.pattern.DynamicConverter;
import ch.qos.logback.core.pattern.PatternLayoutBase;

/**
 * Utilities for working around backwards incompatibilities introduced in logback's
 * PatternLayout related classes to maintain support for multiple logback versions.
 *
 * <p>This can be removed in a major version of logstash-logback-encoder,
 * which bumps the minimum logback version to >= 1.5.13.</p>
 */
class PatternLayoutCompatibilityUtil {

    static <E, C extends DynamicConverter<E>> void registerConverter(PatternLayoutBase<ILoggingEvent> layout, String converterName, Class<C> converterClass, Supplier<C> converterSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    private static void putUnchecked(Map map, String key, Object value) {
        map.put(key, value);
    }
}
