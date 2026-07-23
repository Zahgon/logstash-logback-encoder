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
package net.logstash.logback.dataformat.json;

import net.logstash.logback.dataformat.DataFormatFactory;
import net.logstash.logback.decorate.TokenStreamFactoryFeatureDecorator;
import net.logstash.logback.decorate.json.JsonWriteFeatureDecorator;
import ch.qos.logback.core.CoreConstants;
import tools.jackson.core.StreamWriteFeature;
import tools.jackson.core.TokenStreamFactory;
import tools.jackson.core.io.SerializedString;
import tools.jackson.core.json.JsonFactory;
import tools.jackson.core.json.JsonFactoryBuilder;
import tools.jackson.core.json.JsonWriteFeature;
import tools.jackson.databind.json.JsonMapper;

/**
 * A {@link DataFormatFactory} for the JSON data format.
 *
 * <p>See also {@link JsonWriteFeatureDecorator} for configuring {@link JsonWriteFeature}s,
 * and {@link TokenStreamFactoryFeatureDecorator} for configuring {@link TokenStreamFactory.Feature}s</p>
 */
public class JsonDataFormatFactory implements DataFormatFactory<JsonFactory, JsonFactoryBuilder, JsonMapper, JsonMapper.Builder> {

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonFactoryBuilder createTokenStreamFactoryBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonMapper.Builder createMapperBuilder(JsonFactory factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
