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
package net.logstash.logback.fieldnames;

import net.logstash.logback.composite.loggingevent.CallerDataJsonProvider;
import net.logstash.logback.composite.loggingevent.LogLevelJsonProvider;
import net.logstash.logback.composite.loggingevent.LogLevelValueJsonProvider;
import net.logstash.logback.composite.loggingevent.LoggerNameJsonProvider;
import net.logstash.logback.composite.loggingevent.RootStackTraceElementJsonProvider;
import net.logstash.logback.composite.loggingevent.StackTraceJsonProvider;
import net.logstash.logback.composite.loggingevent.TagsJsonProvider;

/**
 * Names of standard fields that appear in the JSON output.
 */
public class LogstashFieldNames extends LogstashCommonFieldNames {

    private String logger = LoggerNameJsonProvider.FIELD_LOGGER_NAME;

    private String level = LogLevelJsonProvider.FIELD_LEVEL;

    private String levelValue = LogLevelValueJsonProvider.FIELD_LEVEL_VALUE;

    private String caller;

    private String callerClass = CallerDataJsonProvider.FIELD_CALLER_CLASS_NAME;

    private String callerMethod = CallerDataJsonProvider.FIELD_CALLER_METHOD_NAME;

    private String callerFile = CallerDataJsonProvider.FIELD_CALLER_FILE_NAME;

    private String callerLine = CallerDataJsonProvider.FIELD_CALLER_LINE_NUMBER;

    private String stackTrace = StackTraceJsonProvider.FIELD_STACK_TRACE;

    private String rootStackTraceElement = RootStackTraceElementJsonProvider.FIELD_STACKTRACE_ELEMENT;

    private String rootStackTraceElementClass = RootStackTraceElementJsonProvider.FIELD_CLASS_NAME;

    private String rootStackTraceElementMethod = RootStackTraceElementJsonProvider.FIELD_METHOD_NAME;

    private String tags = TagsJsonProvider.FIELD_TAGS;

    private String mdc;

    private String keyValuePair;

    private String arguments;

    public String getLogger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLogger(String logger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLevel(String level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLevelValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLevelValue(String levelValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCaller() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCaller(String caller) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCallerClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCallerClass(String callerClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCallerMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCallerMethod(String callerMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCallerFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCallerFile(String callerFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCallerLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCallerLine(String callerLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStackTrace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStackTrace(String stackTrace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTags(String tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMdc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMdc(String mdc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKeyValuePair() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKeyValuePair(String keyValuePair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArguments(String arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRootStackTraceElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRootStackTraceElement(String rootStackTraceElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRootStackTraceElementMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRootStackTraceElementMethod(String rootStackTraceElementMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRootStackTraceElementClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRootStackTraceElementClass(String rootStackTraceElementClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
