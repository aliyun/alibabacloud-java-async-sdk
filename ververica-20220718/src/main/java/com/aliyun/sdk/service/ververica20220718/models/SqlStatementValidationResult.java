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
 * {@link SqlStatementValidationResult} extends {@link TeaModel}
 *
 * <p>SqlStatementValidationResult</p>
 */
public class SqlStatementValidationResult extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("errorDetails")
    private ErrorDetails errorDetails;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("validationResult")
    private String validationResult;

    private SqlStatementValidationResult(Builder builder) {
        this.errorDetails = builder.errorDetails;
        this.message = builder.message;
        this.success = builder.success;
        this.validationResult = builder.validationResult;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SqlStatementValidationResult create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return errorDetails
     */
    public ErrorDetails getErrorDetails() {
        return this.errorDetails;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return validationResult
     */
    public String getValidationResult() {
        return this.validationResult;
    }

    public static final class Builder {
        private ErrorDetails errorDetails; 
        private String message; 
        private Boolean success; 
        private String validationResult; 

        private Builder() {
        } 

        private Builder(SqlStatementValidationResult model) {
            this.errorDetails = model.errorDetails;
            this.message = model.message;
            this.success = model.success;
            this.validationResult = model.validationResult;
        } 

        /**
         * <p>The error message of the verification result.</p>
         */
        public Builder errorDetails(ErrorDetails errorDetails) {
            this.errorDetails = errorDetails;
            return this;
        }

        /**
         * <p>The verification information.</p>
         * 
         * <strong>example:</strong>
         * <p>“”</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The verification result.</p>
         * 
         * <strong>example:</strong>
         * <p>VALIDATION_RESULT_INVALID</p>
         */
        public Builder validationResult(String validationResult) {
            this.validationResult = validationResult;
            return this;
        }

        public SqlStatementValidationResult build() {
            return new SqlStatementValidationResult(this);
        } 

    } 

}
