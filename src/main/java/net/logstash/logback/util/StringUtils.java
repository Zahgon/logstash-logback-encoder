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

import static ch.qos.logback.core.CoreConstants.EMPTY_STRING;
import static ch.qos.logback.core.CoreConstants.EMPTY_STRING_ARRAY;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Operations on {@link java.lang.String} that are
 * {@code null} safe.
 *
 * <p>Largely inspired by Apache Commons Lang3.
 *
 * <p>Note: This class is for internal use only and subject to backward incompatible change
 * at any time.
 *
 * @author brenuart
 */
public class StringUtils {

    private StringUtils() {
        // utility class - no instantiation
    }

    public static String trim(final String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String trimToEmpty(final String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String trimToNull(final String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEmpty(final CharSequence cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isBlank(final CharSequence cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int length(final CharSequence cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] commaDelimitedListToStringArray(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] delimitedListToStringArray(String str, String delimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a string to the collection after unescaping the delimiter and trimming the result.
     * The resulting string is actually added to the collection only if not blank.
     *
     * @param result the collection to add the string to
     * @param str the string to eventually add to the collection
     * @param unescape indicate whether delimiter should be "un-escaped" ({@code true}) or not ({@code false}).
     * @param delimiter the delimiter
     */
    private static void addToResult(Collection<String> result, String str, boolean unescape, String delimiter) {
        if (unescape) {
            str = str.replace("\\" + delimiter, delimiter);
        }
        str = trim(str);
        if (!isBlank(str)) {
            result.add(str);
        }
    }
}
