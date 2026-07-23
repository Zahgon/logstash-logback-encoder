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
package net.logstash.logback.decorate;

import ch.qos.logback.core.CoreConstants;
import tools.jackson.core.PrettyPrinter;
import tools.jackson.core.util.DefaultIndenter;
import tools.jackson.core.util.DefaultPrettyPrinter;
import tools.jackson.core.util.Separators;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.cfg.MapperBuilder;

/**
 * Enables pretty printing on a {@link MapperBuilder}.
 */
public class PrettyPrintingDecorator<M extends ObjectMapper, B extends MapperBuilder<M, B>> implements MapperBuilderDecorator<M, B> {

    private static final DefaultPrettyPrinter.FixedSpaceIndenter DEFAULT_ARRAY_INDENTER = DefaultPrettyPrinter.FixedSpaceIndenter.instance();

    private Separators separators = PrettyPrinter.DEFAULT_SEPARATORS.withRootSeparator(CoreConstants.EMPTY_STRING);

    private DefaultPrettyPrinter prettyPrinter = new DefaultPrettyPrinter(separators).withArrayIndenter(DEFAULT_ARRAY_INDENTER);

    @Override
    public B decorate(B mapperBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRootSeparator(String rootSeparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSpacesInObjectEntries(boolean spacesInObjectEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIndentArraysWithNewLine(boolean indentArraysWithNewLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
