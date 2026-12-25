// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link TestInstanceConnectionResponseBody} extends {@link TeaModel}
 *
 * <p>TestInstanceConnectionResponseBody</p>
 */
public class TestInstanceConnectionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("PingResult")
    private PingResult pingResult;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private TestInstanceConnectionResponseBody(Builder builder) {
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.pingResult = builder.pingResult;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TestInstanceConnectionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return pingResult
     */
    public PingResult getPingResult() {
        return this.pingResult;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String errorCode; 
        private String errorMessage; 
        private PingResult pingResult; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(TestInstanceConnectionResponseBody model) {
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.pingResult = model.pingResult;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code returned if an exception occurs during the request.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Specified parameter PageSize is not valid.</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The returned result.</p>
         */
        public Builder pingResult(PingResult pingResult) {
            this.pingResult = pingResult;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>31853A2B-DC9D-5B39-8492-D2AC8BCF550E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public TestInstanceConnectionResponseBody build() {
            return new TestInstanceConnectionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TestInstanceConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>TestInstanceConnectionResponseBody</p>
     */
    public static class PingResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ErrorType")
        private String errorType;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("Success")
        private Boolean success;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private PingResult(Builder builder) {
            this.errorType = builder.errorType;
            this.message = builder.message;
            this.success = builder.success;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PingResult create() {
            return builder().build();
        }

        /**
         * @return errorType
         */
        public String getErrorType() {
            return this.errorType;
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
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String errorType; 
            private String message; 
            private Boolean success; 
            private String title; 

            private Builder() {
            } 

            private Builder(PingResult model) {
                this.errorType = model.errorType;
                this.message = model.message;
                this.success = model.success;
                this.title = model.title;
            } 

            /**
             * <p>The error type.</p>
             * 
             * <strong>example:</strong>
             * <p>ACCESS_DENIED</p>
             */
            public Builder errorType(String errorType) {
                this.errorType = errorType;
                return this;
            }

            /**
             * <p>The error message returned if the execution fails.</p>
             * 
             * <strong>example:</strong>
             * <p>successful!</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>Indicates whether the request is successful. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: The request is successful.</li>
             * <li><strong>false</strong>: The request fails.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>True</p>
             */
            public Builder success(Boolean success) {
                this.success = success;
                return this;
            }

            /**
             * <p>The title.</p>
             * 
             * <strong>example:</strong>
             * <p>Access denied</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public PingResult build() {
                return new PingResult(this);
            } 

        } 

    }
}
