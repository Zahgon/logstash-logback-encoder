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
package net.logstash.logback.encoder;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Objects;
import net.logstash.logback.composite.AbstractCompositeJsonFormatter;
import net.logstash.logback.composite.JsonProviders;
import net.logstash.logback.dataformat.DataFormatFactory;
import net.logstash.logback.decorate.CompositeJsonGeneratorDecorator;
import net.logstash.logback.decorate.CompositeMapperBuilderDecorator;
import net.logstash.logback.decorate.CompositeTokenStreamFactoryBuilderDecorator;
import net.logstash.logback.decorate.Decorator;
import net.logstash.logback.util.ReusableByteBuffer;
import net.logstash.logback.util.ThreadLocalReusableByteBuffer;
import ch.qos.logback.core.encoder.Encoder;
import ch.qos.logback.core.encoder.EncoderBase;
import ch.qos.logback.core.encoder.LayoutWrappingEncoder;
import ch.qos.logback.core.pattern.PatternLayoutBase;
import ch.qos.logback.core.spi.DeferredProcessingAware;

public abstract class CompositeJsonEncoder<Event extends DeferredProcessingAware> extends EncoderBase<Event> implements StreamingEncoder<Event> {

    private static final byte[] EMPTY_BYTES = new byte[0];

    /**
     * The minimum size of the byte buffer used when encoding events using {@link #encode(DeferredProcessingAware)}.
     *
     * <p>The buffer automatically grows above the {@code #minBufferSize} when needed to
     * accommodate with larger events. However, only the first {@code minBufferSize} bytes
     * will be reused by subsequent invocations. It is therefore strongly advised to set
     * the minimum size at least equal to the average size of the encoded events to reduce
     * unnecessary memory allocations and reduce pressure on the garbage collector.
     */
    private int minBufferSize = 1024;

    /**
     * Per-thread {@link ReusableByteBuffer} instance used when calling {@link #encode(DeferredProcessingAware)}
     */
    private ThreadLocalReusableByteBuffer threadLocalBuffer;

    private Encoder<Event> prefix;

    private Encoder<Event> suffix;

    private final AbstractCompositeJsonFormatter<Event> formatter;

    private String lineSeparator = System.lineSeparator();

    private byte[] lineSeparatorBytes;

    private Charset charset;

    public CompositeJsonEncoder() {
        super();
        this.formatter = Objects.requireNonNull(createFormatter());
    }

    protected abstract AbstractCompositeJsonFormatter<Event> createFormatter();

    @Override
    public void encode(Event event, OutputStream outputStream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] encode(Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void encode(OutputStream outputStream, Event event) throws IOException {
        encode(prefix, event, outputStream);
        formatter.writeEvent(event, outputStream);
        encode(suffix, event, outputStream);
        outputStream.write(lineSeparatorBytes);
    }

    private void encode(Encoder<Event> encoder, Event event, OutputStream outputStream) throws IOException {
        if (encoder != null) {
            byte[] data = encoder.encode(event);
            if (data != null) {
                outputStream.write(data);
            }
        }
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    private void startWrapped(Encoder<Event> wrapped) {
        if (wrapped instanceof LayoutWrappingEncoder<Event> layoutWrappedEncoder) {
            /*
             * Convenience hack to ensure the same charset is used in most cases.
             *
             * The charset for other encoders must be configured
             * on the wrapped encoder configuration.
             */
            layoutWrappedEncoder.setCharset(charset);
            if (layoutWrappedEncoder.getLayout() instanceof PatternLayoutBase layout) {
                /*
                 * Don't ensure exception output (for ILoggingEvents)
                 * or line separation (for IAccessEvents)
                 */
                layout.setPostCompileProcessor(null);
                /*
                 * The pattern will be re-parsed during start.
                 * Needed so that the pattern is re-parsed without
                 * the postCompileProcessor.
                 */
                layout.start();
            }
        }
        if (wrapped != null && !wrapped.isStarted()) {
            wrapped.start();
        }
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void stopWrapped(Encoder<Event> wrapped) {
        if (wrapped != null && wrapped.isStarted()) {
            wrapped.stop();
        }
    }

    @Override
    public byte[] headerBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] footerBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonProviders<Event> getProviders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProviders(JsonProviders<Event> jsonProviders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDataFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataFormat(String dataFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataFormatFactory getDataFormatFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataFormatFactory(DataFormatFactory dataFormatFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDecorator(Decorator<?> decorator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompositeTokenStreamFactoryBuilderDecorator getTokenStreamFactoryBuilderDecorator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompositeMapperBuilderDecorator getMapperBuilderDecorator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompositeJsonGeneratorDecorator getJsonGeneratorDecorator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEncoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEncoding(String encodingName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFindAndRegisterJacksonModules(boolean findAndRegisterJacksonModules) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLineSeparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLineSeparator(String lineSeparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinBufferSize(int minBufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AbstractCompositeJsonFormatter<Event> getFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoder<Event> getPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrefix(Encoder<Event> prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoder<Event> getSuffix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuffix(Encoder<Event> suffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
