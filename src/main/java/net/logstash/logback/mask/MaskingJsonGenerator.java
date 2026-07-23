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

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Collections;
import tools.jackson.core.Base64Variant;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.SerializableString;
import tools.jackson.core.TokenStreamContext;
import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.core.util.JsonGeneratorDelegate;

/**
 * A {@link JsonGenerator} that can mask sensitive field values before delegating to a delegate {@link JsonGenerator}.
 *
 * <h2>Identifying field values to mask by <em>path</em></h2>
 *
 * The {@code MaskingJsonGenerator} uses a collection of {@link FieldMasker}s
 * to identify fields to mask by <em>JSON path</em>.
 *
 * <p>These field maskers are invoked after a new field name is written
 * to determine if the field's value should be masked.
 * If any masker returns a non-null value, then the returned value will
 * be written as the field's value (instead of the original field value).
 * Note that the masked value's type might differ from the fields original type.
 *
 * <p>Example {@link FieldMasker}s:
 *
 * <ul>
 *     <li>{@link FieldNameBasedFieldMasker}</li>
 *     <li>{@link PathBasedFieldMasker}</li>
 * </ul>
 *
 * <h2>Identifying field values to mask by <em>value</em></h2>
 *
 * The {@code MaskingJsonGenerator} uses a collection of {@link ValueMasker}s
 * to mask field values by <em>JSON path and field value</em>.
 *
 * <p>These value maskers are invoked each time a new number or string scalar value
 * is written to determine if the value should be masked.
 * If all maskers return null, then the value is written as-is (i.e. not masked).
 * If any masker returns non-null, then the returned value
 * will be written as the field value.
 *
 * <p>Raw values are NOT masked.
 *
 * <p>It is much more efficient to mask field values by <em>path</em>, rather than by <em>field value</em>.
 * Therefore, prefer using {@link FieldMasker}s instead of {@link ValueMasker}s whenever possible.
 *
 * <p>Example value maskers:
 *
 * <ul>
 *     <li>{@link RegexValueMasker}</li>
 * </ul>
 */
public class MaskingJsonGenerator extends JsonGeneratorDelegate {

    public static final String MASK = "****";

    private final Collection<FieldMasker> fieldMaskers;

    private final Collection<ValueMasker> valueMaskers;

    /**
     * Keeps track of the current masking state.
     * A positive value indicates the generator is within a masked field.
     */
    private int maskDepth = 0;

    /**
     * @param delegate the generator to which to write potentially masked JSON
     * @param fieldMaskers {@link FieldMasker}s to mask fields
     * @param valueMaskers {@link ValueMasker}s to mask values
     */
    public MaskingJsonGenerator(JsonGenerator delegate, Collection<FieldMasker> fieldMaskers, Collection<ValueMasker> valueMaskers) {
        super(delegate, false);
        this.fieldMaskers = fieldMaskers == null ? Collections.emptyList() : fieldMaskers;
        this.valueMaskers = valueMaskers == null ? Collections.emptyList() : valueMaskers;
    }

    @Override
    public JsonGenerator writeArray(int[] array, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeArray(long[] array, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeArray(double[] array, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeName(SerializableString name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writePropertyId(long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JsonGenerator writeName(Runnable doWriteFieldName) {
        if (maskingInProgress()) {
            /*
             * This allows writing unmasked fields after masked fields in the same object.
             */
            decrementMaskDepth();
        }
        if (maskingInProgress()) {
            /*
             * If we're in a subobject of a masked field, then increment the mask stack.
             * This ensures that no fields are written in the subobject.
             */
            incrementMaskDepth();
        } else {
            /*
             * We're not currently masking, so go ahead and write the field name.
             *
             * This must be called before shouldMaskCurrentPath(),
             * so that the current path is updated.
             */
            doWriteFieldName.run();
            Object maskedValue = getMaskedValueForCurrentPath();
            if (maskedValue != null) {
                /*
                 * Write the masked value.
                 * No other values will be written when masking is in progress.
                 */
                delegate.writePOJO(maskedValue);
                incrementMaskDepth();
            }
        }
        return this;
    }

    @Override
    public JsonGenerator writeBinary(Base64Variant b64variant, byte[] data, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeBinary(byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeBinary(byte[] data, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int writeBinary(Base64Variant b64variant, InputStream data, int dataLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int writeBinary(InputStream data, int dataLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int readAndDiscard(InputStream data) {
        try {
            int bytesRead = 0;
            while (data.read() != -1) {
                bytesRead++;
            }
            return bytesRead;
        } catch (IOException e) {
            throw JacksonIOException.construct(e, this);
        }
    }

    @Override
    public JsonGenerator writeBoolean(boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeEmbeddedObject(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeNumber(BigDecimal v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeNumber(BigInteger v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeNumber(double v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeNumber(float v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeNumber(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeNumber(short v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeNumber(long v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeNumber(String encodedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeObjectId(Object id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeObjectRef(Object id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeOmittedProperty(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeRaw(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeRaw(char[] text, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeRaw(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeRaw(String text, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeRaw(SerializableString raw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeRawValue(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeRawValue(String text, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeRawValue(char[] text, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeRawUTF8String(byte[] text, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeStartArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeStartArray(Object forValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeStartArray(Object forValue, int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeStartObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeStartObject(Object forValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeStartObject(Object forValue, int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeString(char[] text, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeString(SerializableString text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeString(Reader reader, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeUTF8String(byte[] text, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeTypeId(Object id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeEndArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonGenerator writeEndObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the masked value for the current path if the current path should be masked.
     *         otherwise returns null.
     */
    private Object getMaskedValueForCurrentPath() {
        TokenStreamContext context = streamWriteContext();
        for (FieldMasker fieldMasker : fieldMaskers) {
            Object maskedValue = fieldMasker.mask(context);
            if (maskedValue != null) {
                return maskedValue;
            }
        }
        return null;
    }

    /**
     * @param originalValue the value to potentially mask
     * @return the masked value for the current path and value if the value should be masked.
     *         otherwise returns null.
     */
    private Object getMaskedValueForCurrentPathAndValue(Object originalValue) {
        TokenStreamContext context = streamWriteContext();
        Object localValue = originalValue;
        for (ValueMasker valueMasker : valueMaskers) {
            Object maskedValue = valueMasker.mask(context, localValue);
            if (maskedValue != null) {
                localValue = maskedValue;
            }
        }
        if (localValue != originalValue) {
            return localValue;
        }
        return null;
    }

    private JsonGenerator writePotentiallyMaskedValue(Object value, Runnable doWriteUnmaskedValue) {
        if (!maskingInProgress()) {
            Object maskedValue = getMaskedValueForCurrentPathAndValue(value);
            if (maskedValue != null) {
                delegate.writePOJO(maskedValue);
            } else {
                doWriteUnmaskedValue.run();
            }
        }
        return this;
    }

    private void incrementMaskDepth() {
        maskDepth++;
    }

    private void decrementMaskDepth() {
        maskDepth--;
    }

    boolean maskingInProgress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
