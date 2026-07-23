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
package net.logstash.logback.util;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.spi.ContextAware;
import ch.qos.logback.core.spi.LifeCycle;

public abstract class LogbackUtils {

    private LogbackUtils() {
        // utility class
    }

    public static void start(Object component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void stop(Object component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setContext(Context context, Object component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void start(Context context, Object component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
