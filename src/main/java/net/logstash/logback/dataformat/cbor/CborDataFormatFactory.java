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
package net.logstash.logback.dataformat.cbor;

import net.logstash.logback.dataformat.DataFormatFactory;
import net.logstash.logback.decorate.TokenStreamFactoryFeatureDecorator;
import net.logstash.logback.decorate.cbor.CborWriteFeatureDecorator;
import tools.jackson.core.StreamWriteFeature;
import tools.jackson.core.TokenStreamFactory;
import tools.jackson.dataformat.cbor.CBORFactory;
import tools.jackson.dataformat.cbor.CBORFactoryBuilder;
import tools.jackson.dataformat.cbor.CBORMapper;
import tools.jackson.dataformat.cbor.CBORWriteFeature;

/**
 * A {@link DataFormatFactory} for the CBOR data format.
 *
 * <p>See also {@link CborWriteFeatureDecorator} for configuring {@link CBORWriteFeature}s,
 * and {@link TokenStreamFactoryFeatureDecorator} for configuring {@link TokenStreamFactory.Feature}s</p>
 */
public class CborDataFormatFactory implements DataFormatFactory<CBORFactory, CBORFactoryBuilder, CBORMapper, CBORMapper.Builder> {

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CBORFactoryBuilder createTokenStreamFactoryBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CBORMapper.Builder createMapperBuilder(CBORFactory factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
