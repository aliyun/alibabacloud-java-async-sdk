// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link ErrorDetails} extends {@link TeaModel}
 *
 * <p>ErrorDetails</p>
 */
public class ErrorDetails extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("columnNumber")
    private String columnNumber;

    @com.aliyun.core.annotation.NameInMap("endColumnNumber")
    private String endColumnNumber;

    @com.aliyun.core.annotation.NameInMap("endLineNumber")
    private String endLineNumber;

    @com.aliyun.core.annotation.NameInMap("invalidflinkConf")
    private java.util.List<String> invalidflinkConf;

    @com.aliyun.core.annotation.NameInMap("lineNumber")
    private String lineNumber;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    private ErrorDetails(Builder builder) {
        this.columnNumber = builder.columnNumber;
        this.endColumnNumber = builder.endColumnNumber;
        this.endLineNumber = builder.endLineNumber;
        this.invalidflinkConf = builder.invalidflinkConf;
        this.lineNumber = builder.lineNumber;
        this.message = builder.message;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ErrorDetails create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return columnNumber
     */
    public String getColumnNumber() {
        return this.columnNumber;
    }

    /**
     * @return endColumnNumber
     */
    public String getEndColumnNumber() {
        return this.endColumnNumber;
    }

    /**
     * @return endLineNumber
     */
    public String getEndLineNumber() {
        return this.endLineNumber;
    }

    /**
     * @return invalidflinkConf
     */
    public java.util.List<String> getInvalidflinkConf() {
        return this.invalidflinkConf;
    }

    /**
     * @return lineNumber
     */
    public String getLineNumber() {
        return this.lineNumber;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    public static final class Builder {
        private String columnNumber; 
        private String endColumnNumber; 
        private String endLineNumber; 
        private java.util.List<String> invalidflinkConf; 
        private String lineNumber; 
        private String message; 

        private Builder() {
        } 

        private Builder(ErrorDetails model) {
            this.columnNumber = model.columnNumber;
            this.endColumnNumber = model.endColumnNumber;
            this.endLineNumber = model.endLineNumber;
            this.invalidflinkConf = model.invalidflinkConf;
            this.lineNumber = model.lineNumber;
            this.message = model.message;
        } 

        /**
         * <p>The number of the column at which the error starts.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder columnNumber(String columnNumber) {
            this.columnNumber = columnNumber;
            return this;
        }

        /**
         * <p>The number of the column at which the error ends.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        public Builder endColumnNumber(String endColumnNumber) {
            this.endColumnNumber = endColumnNumber;
            return this;
        }

        /**
         * <p>The number of the row at which the error ends.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder endLineNumber(String endLineNumber) {
            this.endLineNumber = endLineNumber;
            return this;
        }

        /**
         * <p>The list of invalid configurations of Realtime Compute for Apache Flink.</p>
         */
        public Builder invalidflinkConf(java.util.List<String> invalidflinkConf) {
            this.invalidflinkConf = invalidflinkConf;
            return this;
        }

        /**
         * <p>The number the row at which the error starts.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder lineNumber(String lineNumber) {
            this.lineNumber = lineNumber;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public ErrorDetails build() {
            return new ErrorDetails(this);
        } 

    } 

}
