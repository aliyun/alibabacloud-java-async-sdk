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
 * {@link GetResolveGitConflictResultResponseBody} extends {@link TeaModel}
 *
 * <p>GetResolveGitConflictResultResponseBody</p>
 */
public class GetResolveGitConflictResultResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private GetResolveGitConflictResultResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetResolveGitConflictResultResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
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
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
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
        private Data data; 
        private String errorCode; 
        private String errorMessage; 
        private Integer httpCode; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetResolveGitConflictResultResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result of the asynchronous Git conflict resolution operation.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The business error code. This parameter is not empty when success is false, and is empty when success is true.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The business error message. This parameter is not empty when success is false, and is empty when success is true.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The business status code, which is always 200. The success field indicates whether the business request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>CBC799F0-AS7S-1D30-8A4F-882ED4DD****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the business request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetResolveGitConflictResultResponseBody build() {
            return new GetResolveGitConflictResultResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetResolveGitConflictResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetResolveGitConflictResultResponseBody</p>
     */
    public static class ApplyChangeDataErrors extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        private ApplyChangeDataErrors(Builder builder) {
            this.message = builder.message;
            this.path = builder.path;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ApplyChangeDataErrors create() {
            return builder().build();
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        public static final class Builder {
            private String message; 
            private String path; 

            private Builder() {
            } 

            private Builder(ApplyChangeDataErrors model) {
                this.message = model.message;
                this.path = model.path;
            } 

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>Failed to update the draft file</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The path of the file where the error occurred.</p>
             * 
             * <strong>example:</strong>
             * <p>sql/my_job.sql</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            public ApplyChangeDataErrors build() {
                return new ApplyChangeDataErrors(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResolveGitConflictResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetResolveGitConflictResultResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("applyChangeDataErrors")
        private java.util.List<ApplyChangeDataErrors> applyChangeDataErrors;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("resolveConflictSuccess")
        private Boolean resolveConflictSuccess;

        @com.aliyun.core.annotation.NameInMap("ticketStatus")
        private String ticketStatus;

        private Data(Builder builder) {
            this.applyChangeDataErrors = builder.applyChangeDataErrors;
            this.message = builder.message;
            this.resolveConflictSuccess = builder.resolveConflictSuccess;
            this.ticketStatus = builder.ticketStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return applyChangeDataErrors
         */
        public java.util.List<ApplyChangeDataErrors> getApplyChangeDataErrors() {
            return this.applyChangeDataErrors;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return resolveConflictSuccess
         */
        public Boolean getResolveConflictSuccess() {
            return this.resolveConflictSuccess;
        }

        /**
         * @return ticketStatus
         */
        public String getTicketStatus() {
            return this.ticketStatus;
        }

        public static final class Builder {
            private java.util.List<ApplyChangeDataErrors> applyChangeDataErrors; 
            private String message; 
            private Boolean resolveConflictSuccess; 
            private String ticketStatus; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.applyChangeDataErrors = model.applyChangeDataErrors;
                this.message = model.message;
                this.resolveConflictSuccess = model.resolveConflictSuccess;
                this.ticketStatus = model.ticketStatus;
            } 

            /**
             * <p>The list of errors that occur when applying changes to the draft after conflict resolution.</p>
             */
            public Builder applyChangeDataErrors(java.util.List<ApplyChangeDataErrors> applyChangeDataErrors) {
                this.applyChangeDataErrors = applyChangeDataErrors;
                return this;
            }

            /**
             * <p>The message about the conflict resolution operation.</p>
             * 
             * <strong>example:</strong>
             * <p>Current ticket status is EXECUTING, please wait</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>Indicates whether the conflict resolution operation is successful.</p>
             */
            public Builder resolveConflictSuccess(Boolean resolveConflictSuccess) {
                this.resolveConflictSuccess = resolveConflictSuccess;
                return this;
            }

            /**
             * <p>The ticket status. Valid values:</p>
             * <ul>
             * <li>EXECUTING: The execution is in progress.</li>
             * <li>FINISHED: The execution is completed.</li>
             * <li>FAILED: The execution failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>EXECUTING</p>
             */
            public Builder ticketStatus(String ticketStatus) {
                this.ticketStatus = ticketStatus;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
