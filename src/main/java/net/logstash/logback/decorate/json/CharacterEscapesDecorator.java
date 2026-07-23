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
package net.logstash.logback.decorate.json;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.logstash.logback.decorate.TokenStreamFactoryBuilderDecorator;
import tools.jackson.core.SerializableString;
import tools.jackson.core.io.CharacterEscapes;
import tools.jackson.core.io.SerializedString;
import tools.jackson.core.json.JsonFactory;
import tools.jackson.core.json.JsonFactoryBuilder;

/**
 * A {@link TokenStreamFactoryBuilderDecorator} that can be used to customize the {@link JsonFactoryBuilder#characterEscapes(CharacterEscapes)}.
 *
 * For example, you could change the escape sequence used for newline characters from '\n' to '\u2028'
 */
public class CharacterEscapesDecorator implements TokenStreamFactoryBuilderDecorator<JsonFactory, JsonFactoryBuilder> {

    /**
     * A {@link CharacterEscapes} implementation that has been created from the registered {@link CharacterEscapesDecorator#escapes}
     */
    private static class CustomizedCharacterEscapes extends CharacterEscapes {

        /**
         * See {@link CharacterEscapes#getEscapeCodesForAscii()}
         */
        private final int[] escapeCodesForAscii;

        /**
         * The characterCodes whose escapeSequences have been customized.
         * Parallel with escapeSequences.
         */
        private final int[] targetCharacterCodes;

        /**
         * The customized escape sequences for specific characters.
         * Parallel with targetCharacterCodes.
         */
        private final SerializedString[] escapeSequences;

        private CustomizedCharacterEscapes(boolean includeStandardAsciiEscapesForJSON, List<Escape> escapes) {
            if (includeStandardAsciiEscapesForJSON) {
                escapeCodesForAscii = standardAsciiEscapesForJSON();
            } else {
                escapeCodesForAscii = new int[128];
                Arrays.fill(escapeCodesForAscii, ESCAPE_NONE);
            }
            /*
             * Sort the escapes, so that binarySearch can be used by getEscapeSequence
             */
            List<Escape> sortedEscapes = new ArrayList<>(escapes);
            Collections.sort(sortedEscapes);
            targetCharacterCodes = new int[sortedEscapes.size()];
            escapeSequences = new SerializedString[sortedEscapes.size()];
            for (int i = 0; i < sortedEscapes.size(); i++) {
                Escape escape = sortedEscapes.get(i);
                if (escape.getTargetCharacterCode() < 128) {
                    escapeCodesForAscii[escape.getTargetCharacterCode()] = ESCAPE_CUSTOM;
                }
                /*
                 * Keep parallel arrays of these, so that a binary search can be performed against targetCharacterCodes
                 * in order to determine the escapeSequence to return from getEscapeSequence
                 */
                targetCharacterCodes[i] = escape.getTargetCharacterCode();
                escapeSequences[i] = escape.getEscapeSequence();
            }
        }

        @Override
        public SerializableString getEscapeSequence(int ch) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int[] getEscapeCodesForAscii() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Defines how a character will be escaped whenever that character is attempted to be written by a JsonGenerator.
     */
    public static class Escape implements Comparable<Escape> {

        private static final SerializedString EMPTY_ESCAPE_SEQUENCE = new SerializedString("");

        /**
         * The character code of the character that will be replaced with the {@link #escapeSequence} when written.
         */
        private int targetCharacterCode = -1;

        /**
         * The string with which the {@link #targetCharacterCode} will be replaced.
         */
        private SerializedString escapeSequence = EMPTY_ESCAPE_SEQUENCE;

        public Escape() {
        }

        public Escape(String target, String escapeSequence) {
            setTarget(target);
            setEscapeSequence(escapeSequence);
        }

        public Escape(int targetCharacterCode, String escapeSequence) {
            setTargetCharacterCode(targetCharacterCode);
            setEscapeSequence(escapeSequence);
        }

        public Escape(char targetCharacter, String escapeSequence) {
            setTargetCharacter(targetCharacter);
            setEscapeSequence(escapeSequence);
        }

        public void setTarget(String target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTargetCharacter(char targetCharacter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getTargetCharacterCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTargetCharacterCode(int targetCharacterCode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SerializedString getEscapeSequence() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEscapeSequence(String escapeSequence) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void assertValid() {
            if (targetCharacterCode < 0) {
                throw new IllegalArgumentException("targetCharacterCode must be 0 or greater");
            }
        }

        @Override
        public int compareTo(Escape that) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * When true (the default), the standard ASCII escape codes for JSON will be included by default.
     * Any additional escapes configured for ASCII characters will override these.
     *
     * When false, no escaping for ASCII will be provided by default.
     * Only the escapes configured for ASCII characters will be used.
     */
    private boolean includeStandardAsciiEscapesForJSON = true;

    /**
     * The custom escapes that have been registered so far.
     */
    private final List<Escape> escapes = new ArrayList<>();

    /**
     * Indicates when the {@link CharacterEscapesDecorator#characterEscapes} field needs to be re-initialized.
     */
    private boolean needsInitialization = true;

    /**
     * A {@link CharacterEscapes} implementation that has been created from the registered {@link CharacterEscapesDecorator#escapes}
     */
    private CustomizedCharacterEscapes characterEscapes;

    @Override
    public JsonFactoryBuilder decorate(JsonFactoryBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeStandardAsciiEscapesForJSON() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludeStandardAsciiEscapesForJSON(boolean includeStandardAsciiEscapesForJSON) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEscape(Escape escape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeEscape(Escape escape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
