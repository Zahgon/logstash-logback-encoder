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
package net.logstash.logback.composite.loggingevent;

import net.logstash.logback.composite.AbstractFieldJsonProvider;
import net.logstash.logback.composite.FieldNamesAware;
import net.logstash.logback.composite.JsonWritingUtils;
import net.logstash.logback.fieldnames.LogstashFieldNames;
import ch.qos.logback.classic.spi.ILoggingEvent;
import tools.jackson.core.JsonGenerator;

public class CallerDataJsonProvider extends AbstractFieldJsonProvider<ILoggingEvent> implements FieldNamesAware<LogstashFieldNames> {

    public static final String FIELD_CALLER_CLASS_NAME = "caller_class_name";

    public static final String FIELD_CALLER_METHOD_NAME = "caller_method_name";

    public static final String FIELD_CALLER_FILE_NAME = "caller_file_name";

    public static final String FIELD_CALLER_LINE_NUMBER = "caller_line_number";

    private String classFieldName = FIELD_CALLER_CLASS_NAME;

    private String methodFieldName = FIELD_CALLER_METHOD_NAME;

    private String fileFieldName = FIELD_CALLER_FILE_NAME;

    private String lineFieldName = FIELD_CALLER_LINE_NUMBER;

    @Override
    public void writeTo(JsonGenerator generator, ILoggingEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepareForDeferredProcessing(ILoggingEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private StackTraceElement extractCallerData(final ILoggingEvent event) {
        final StackTraceElement[] ste = event.getCallerData();
        if (ste == null || ste.length == 0) {
            return null;
        }
        return ste[0];
    }

    @Override
    public void setFieldNames(LogstashFieldNames fieldNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClassFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClassFieldName(String callerClassFieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMethodFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMethodFieldName(String callerMethodFieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFileFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFileFieldName(String callerFileFieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLineFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLineFieldName(String callerLineFieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
