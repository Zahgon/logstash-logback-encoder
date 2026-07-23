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
package net.logstash.logback.mask;

import static net.logstash.logback.util.StringUtils.commaDelimitedListToStringArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.logstash.logback.decorate.JsonGeneratorDecorator;
import ch.qos.logback.core.spi.LifeCycle;
import tools.jackson.core.JsonGenerator;

/**
 * A {@link JsonGeneratorDecorator} that wraps a {@link JsonGenerator} with a {@link MaskingJsonGenerator},
 * so that sensitive field values can be masked.
 */
public class MaskingJsonGeneratorDecorator implements JsonGeneratorDecorator, LifeCycle {

    /**
     * Paths to mask with the default mask
     */
    private final PathMask pathsWithDefaultMask = new PathMask();

    /**
     * Suppliers of {@link PathMask}s.
     */
    private final List<PathMaskSupplier> pathMaskSuppliers = new ArrayList<>();

    /**
     * Custom {@link FieldMasker}s.
     */
    private final List<FieldMasker> fieldMaskers = new ArrayList<>();

    /**
     * Values to mask with the default mask
     */
    private final ValueMask valuesWithDefaultMask = new ValueMask();

    /**
     * Values to mask with specific masks.
     */
    private final List<ValueMaskSupplier> valueMaskSuppliers = new ArrayList<>();

    /**
     * Custom {@link ValueMasker}s.
     */
    private final List<ValueMasker> valueMaskers = new ArrayList<>();

    /**
     * The decorator to be used to decorate the {@link JsonGenerator}.
     * Will be updated during {@link #start()}.
     */
    private JsonGeneratorDecorator delegate;

    /**
     * True if this decorator is currently started.
     */
    private boolean started;

    /**
     * Supplies a {@link PathMask} dynamically at runtime.
     *
     * <p>Use this if the list of paths to mask should be determined
     * from somewhere other than the logback configuration.
     * E.g. by dynamically loading them from classes on the classpath.</p>
     */
    public interface PathMaskSupplier extends Supplier<PathMask> {
    }

    /**
     * Paths to mask, and the value to write as the mask.
     */
    public static class PathMask {

        /**
         * The absolute or partial field paths to mask (see {@link PathBasedFieldMasker} for format)
         */
        private final List<String> paths = new ArrayList<>();

        /**
         * The value to write as a mask for the {@link #paths}.
         */
        private String mask = MaskingJsonGenerator.MASK;

        public PathMask() {
        }

        public PathMask(String path) {
            this(path, MaskingJsonGenerator.MASK);
        }

        public PathMask(String path, String mask) {
            this(Collections.singletonList(path), mask);
        }

        public PathMask(List<String> paths) {
            this(paths, MaskingJsonGenerator.MASK);
        }

        public PathMask(List<String> paths, String mask) {
            paths.forEach(this::addPath);
            setMask(mask);
        }

        public void addPath(String path) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void addPaths(String paths) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setMask(String mask) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Supplies a {@link ValueMask} dynamically at runtime.
     *
     * <p>Use this if the list of values to mask should be determined
     * from somewhere other than the logback configuration.
     * E.g. by dynamically loading them from classes on the classpath.</p>
     */
    public interface ValueMaskSupplier extends Supplier<ValueMask> {
    }

    /**
     * Values to mask, and the value to write as the mask.
     */
    public static class ValueMask {

        /**
         * The regexes used to identify values to mask.
         */
        private final List<String> values = new ArrayList<>();

        /**
         * The value to write as a mask for values that match the regex (can contain back references to capture groups in the regex).
         */
        private String mask = MaskingJsonGenerator.MASK;

        public ValueMask() {
        }

        public ValueMask(String values) {
            this(values, MaskingJsonGenerator.MASK);
        }

        public ValueMask(String value, String mask) {
            this(Collections.singletonList(value), mask);
        }

        public ValueMask(List<String> values) {
            this(values, MaskingJsonGenerator.MASK);
        }

        public ValueMask(List<String> values, String mask) {
            values.forEach(this::addValue);
            setMask(mask);
        }

        public void addValue(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void addValues(String values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setMask(String mask) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public synchronized boolean isStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<FieldMasker> getEffectiveFieldMaskers() {
        Map<String, Set<String>> fieldNamesByMask = new HashMap<>();
        List<FieldMasker> pathFieldMaskers = new ArrayList<>();
        Stream.concat(Stream.of(pathsWithDefaultMask), pathMaskSuppliers.stream().map(Supplier::get)).forEach(pathMask -> pathMask.paths.forEach(path -> {
            String mask = pathMask.mask;
            if (PathBasedFieldMasker.isSingleFieldName(path)) {
                /*
                             * Optimize single field name matching by grouping all single field names
                             * in a Set, to be checked by a FieldNameMatcher
                             *
                             * The FieldNameMatcher is much more efficient than a JsonPathMatcher.
                             */
                fieldNamesByMask.computeIfAbsent(mask, r -> new HashSet<>()).add(PathBasedFieldMasker.unescapeJsonPointerToken(path));
            } else {
                pathFieldMaskers.add(new PathBasedFieldMasker(path, mask));
            }
        }));
        return Stream.concat(fieldNamesByMask.entrySet().stream().map(entry -> new FieldNameBasedFieldMasker(entry.getValue(), entry.getKey())), Stream.concat(pathFieldMaskers.stream(), fieldMaskers.stream())).collect(Collectors.toUnmodifiableList());
    }

    private List<ValueMasker> getEffectiveValueMaskers() {
        return Stream.concat(Stream.concat(Stream.of(valuesWithDefaultMask), valueMaskSuppliers.stream().map(Supplier::get)).flatMap(valueMask -> valueMask.values.stream().map(value -> new RegexValueMasker(value, valueMask.mask))), valueMaskers.stream()).collect(Collectors.toUnmodifiableList());
    }

    @Override
    public JsonGenerator decorate(JsonGenerator generator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultMask(String defaultMask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPath(String pathToMask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPaths(String pathsToMask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPathMask(PathMask pathMask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPathMaskSupplier(PathMaskSupplier pathMaskSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addFieldMasker(FieldMasker fieldMasker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addValue(String valueToMask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addValues(String valuesToMask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addValueMask(ValueMask valueMask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addValueMaskSupplier(ValueMaskSupplier valueMaskSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addValueMasker(ValueMasker valueMasker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
