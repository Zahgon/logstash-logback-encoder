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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.logstash.logback.composite.JsonReadingUtils;
import net.logstash.logback.util.StringUtils;
import ch.qos.logback.core.Context;
import ch.qos.logback.core.pattern.PatternLayoutBase;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonPointer;
import tools.jackson.core.exc.StreamReadException;
import tools.jackson.core.filter.FilteringGeneratorDelegate;
import tools.jackson.core.filter.TokenFilter;
import tools.jackson.core.filter.TokenFilter.Inclusion;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

/**
 * Parser that takes a JSON pattern, resolves all the conversion specifiers and returns an instance
 * of NodeWriter that, when its write() method is invoked, produces JSON defined by the parsed pattern.
 *
 * @param <Event> - type of the event (ILoggingEvent, IAccessEvent)
 *
 * @author <a href="mailto:dimas@dataart.com">Dmitry Andrianov</a>
 */
public abstract class AbstractJsonPatternParser<Event> {

    /**
     * Pattern used to parse and detect {@link AbstractJsonPatternParser.Operation} in a string.
     * An operation starts with a #, followed by a name and a pair of {} with possible arguments in between.
     */
    public static final Pattern OPERATION_PATTERN = Pattern.compile("\\# (\\w+) (?: \\{ (.*) \\} )", Pattern.COMMENTS);

    private final Context context;

    private final ObjectMapper objectMapper;

    private final Map<String, Operation<?>> operations = new HashMap<>();

    /**
     * When true, fields whose values are considered empty
     * will be omitted from JSON output.
     */
    private boolean omitEmptyFields;

    AbstractJsonPatternParser(final Context context, ObjectMapper objectMapper) {
        this.context = Objects.requireNonNull(context);
        this.objectMapper = Objects.requireNonNull(objectMapper);
        addOperation("asLong", new AsLongOperation());
        addOperation("asDouble", new AsDoubleOperation());
        addOperation("asBoolean", new AsBooleanOperation());
        addOperation("asJson", new AsJsonOperation());
        addOperation("tryJson", new TryJsonOperation());
        addOperation("asNullIfEmpty", new AsNullIfEmptyOperation());
    }

    protected void addOperation(String name, Operation<?> operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected interface Operation<T> extends Function<String, T> {
    }

    protected static class AsLongOperation implements Operation<Long> {

        @Override
        public Long apply(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static class AsDoubleOperation implements Operation<Double> {

        @Override
        public Double apply(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static class AsBooleanOperation implements Operation<Boolean> {

        @Override
        public Boolean apply(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected class AsJsonOperation implements Operation<JsonNode> {

        @Override
        public JsonNode apply(final String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected class TryJsonOperation implements Operation<Object> {

        @Override
        public Object apply(final String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected class AsNullIfEmptyOperation implements Operation<Object> {

        @Override
        public Object apply(String t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private ValueGetter<Event, ?> makeComputableValueGetter(String pattern) {
        Matcher matcher = OPERATION_PATTERN.matcher(pattern);
        if (matcher.matches()) {
            String operationName = matcher.group(1);
            String operationData = matcher.groupCount() > 1 ? matcher.group(2) : null;
            Operation<?> operation = this.operations.get(operationName);
            if (operation == null) {
                throw new IllegalArgumentException("Unknown operation '#" + operationName + "{}'");
            }
            final ValueGetter<Event, String> layoutValueGetter = makeLayoutValueGetter(operationData);
            return event -> operation.apply(layoutValueGetter.getValue(event));
        } else {
            // Unescape pattern if needed
            if (pattern != null && pattern.startsWith("\\#")) {
                pattern = pattern.substring(1);
            }
            return makeLayoutValueGetter(pattern);
        }
    }

    protected ValueGetter<Event, String> makeLayoutValueGetter(final String data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected PatternLayoutAdapter<Event> buildLayout(String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a PatternLayout instance of the appropriate type. The returned instance
     * will be further configured with the context and appropriate pattern then started.
     *
     * @return an unstarted {@link PatternLayoutBase} instance
     */
    protected abstract PatternLayoutBase<Event> createLayout();

    protected static class LayoutValueGetter<Event> implements ValueGetter<Event, String> {

        /**
         * The PatternLayout from which the value is generated
         */
        private final PatternLayoutAdapter<Event> layout;

        /**
         * ThreadLocal reusable StringBuilder instances
         */
        private static final ThreadLocal<StringBuilder> STRING_BUILDERS = ThreadLocal.withInitial(StringBuilder::new);

        /**
         * StringBuilder whose length after use exceeds the maxRecylableSize will be
         * discarded instead of recycled.
         */
        private static final int MAX_RECYCLABLE_SIZE = 1024;

        LayoutValueGetter(final PatternLayoutAdapter<Event> layout) {
            this.layout = layout;
        }

        @Override
        public String getValue(final Event event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public NodeWriter<Event> parse(String pattern) throws JsonPatternException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse a {@link JsonNode} and produce the corresponding {@link NodeWriter}.
     *
     * @param node the {@link JsonNode} to parse.
     * @return a {@link NodeWriter} corresponding to the given JSON node
     * @throws JsonPatternException denotes an invalid pattern
     */
    private NodeWriter<Event> parseNode(JsonPointer location, JsonNode node) throws JsonPatternException {
        if (node.isString()) {
            try {
                ValueGetter<Event, ?> getter = makeComputableValueGetter(node.asString());
                return new ValueWriter<>(getter);
            } catch (RuntimeException e) {
                String msg = "Invalid JSON property '" + location + "' (was '" + node.asString() + "'): " + e.getMessage();
                throw new JsonPatternException(msg, e);
            }
        }
        if (node.isArray()) {
            return parseArray(location, (ArrayNode) node);
        }
        if (node.isObject()) {
            return parseObject(location, (ObjectNode) node);
        }
        // Anything else, we will be just writing as is (nulls, numbers, booleans and whatnot)
        return new ValueWriter<>(g -> node);
    }

    /**
     * Parse a JSON array.
     *
     * @param node the {@link ArrayNode} to parse
     * @return a {@link ArrayWriter}
     * @throws JsonPatternException denotes an invalid pattern
     */
    private ArrayWriter<Event> parseArray(JsonPointer location, ArrayNode node) throws JsonPatternException {
        List<NodeWriter<Event>> children = new ArrayList<>();
        int index = 0;
        for (JsonNode item : node) {
            children.add(parseNode(appendPath(location, Integer.toString(index++)), item));
        }
        return new ArrayWriter<>(children);
    }

    /**
     * Parse an JSON object node
     *
     * @param node the {@link ObjectNode} to parse
     * @return a {@link ObjectWriter}
     * @throws JsonPatternException denotes an invalid pattern
     */
    private ObjectWriter<Event> parseObject(JsonPointer location, ObjectNode node) throws JsonPatternException {
        ObjectWriter<Event> writer = new ObjectWriter<>();
        for (Map.Entry<String, JsonNode> property : node.properties()) {
            String propertyName = property.getKey();
            JsonNode propertyValue = property.getValue();
            NodeWriter<Event> fieldWriter = parseNode(appendPath(location, propertyName), propertyValue);
            writer.addField(propertyName, fieldWriter);
        }
        return writer;
    }

    /**
     * Append a path to an existing {@link JsonPointer}
     *
     * @param ptr the pointer to add the path
     * @param path the path to add
     * @return a new {@link JsonPointer}
     */
    private static JsonPointer appendPath(JsonPointer ptr, String path) {
        return ptr.append(JsonPointer.compile("/" + path));
    }

    //
    // -- NodeWriters -----------------------------------------------------------------------------
    //
    protected static class ObjectWriter<Event> implements NodeWriter<Event> {

        private final List<Field<Event>> fields = new ArrayList<>();

        public void addField(String fieldName, NodeWriter<Event> fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void write(JsonGenerator generator, Event event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void writeFields(JsonGenerator generator, Event event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static class Field<E> {

            private final String name;

            private final NodeWriter<E> writer;

            Field(String name, NodeWriter<E> writer) {
                this.name = name;
                this.writer = writer;
            }

            public void write(JsonGenerator generator, E event) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }

    protected static class ArrayWriter<Event> implements NodeWriter<Event> {

        private final List<NodeWriter<Event>> items;

        ArrayWriter(final List<NodeWriter<Event>> items) {
            this.items = items;
        }

        public void write(JsonGenerator generator, Event event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static class ValueWriter<Event> implements NodeWriter<Event> {

        private final ValueGetter<Event, ?> getter;

        ValueWriter(final ValueGetter<Event, ?> getter) {
            this.getter = getter;
        }

        public void write(JsonGenerator generator, Event event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Object getValue(Event event) {
            try {
                return this.getter.getValue(event);
            } catch (RuntimeException e) {
                return null;
            }
        }
    }

    private static class RootWriter<Event> implements NodeWriter<Event> {

        private final ObjectWriter<Event> delegate;

        RootWriter(ObjectWriter<Event> delegate) {
            this.delegate = Objects.requireNonNull(delegate);
        }

        @Override
        public void write(JsonGenerator generator, Event event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class OmitEmptyFieldWriter<Event> implements NodeWriter<Event> {

        private static final ThreadLocal<ReusableFilteringGenerator> filteringGenerators = ThreadLocal.withInitial(ReusableFilteringGenerator::new);

        private final NodeWriter<Event> delegate;

        OmitEmptyFieldWriter(NodeWriter<Event> delegate) {
            this.delegate = Objects.requireNonNull(delegate);
        }

        @Override
        public void write(JsonGenerator generator, Event event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class ReusableFilteringGenerator extends FilteringGeneratorDelegate {

        ReusableFilteringGenerator() {
            super(null, NullExcludingTokenFilter.INSTANCE, Inclusion.INCLUDE_ALL_AND_PATH, true);
        }

        public void connect(JsonGenerator generator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void disconnect() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class NullExcludingTokenFilter extends TokenFilter {

        private static final NullExcludingTokenFilter INSTANCE = new NullExcludingTokenFilter();

        @Override
        public boolean includeNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean includeString(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    //
    // -- Public API ------------------------------------------------------------------------------
    //
    public boolean isOmitEmptyFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOmitEmptyFields(boolean omitEmptyFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class JsonPatternException extends Exception {

        public JsonPatternException(String message, Throwable cause) {
            super(message, cause);
        }

        public JsonPatternException(String message) {
            super(message);
        }
    }
}
