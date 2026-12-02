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
 * {@link GetPullGitResultResponseBody} extends {@link TeaModel}
 *
 * <p>GetPullGitResultResponseBody</p>
 */
public class GetPullGitResultResponseBody extends TeaModel {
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

    private GetPullGitResultResponseBody(Builder builder) {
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

    public static GetPullGitResultResponseBody create() {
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

        private Builder(GetPullGitResultResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result of the asynchronous Git pull operation.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The business error code. This field is not empty when success is false, and is empty when success is true.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The business error message. This field is not empty when success is false, and is empty when success is true.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The business status code. The value is always 200. Use the success field to determine whether the request was successful.</p>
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
         * <p>Indicates whether the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetPullGitResultResponseBody build() {
            return new GetPullGitResultResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetPullGitResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetPullGitResultResponseBody</p>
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
             * <p>The file path where the error occurred.</p>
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
     * {@link GetPullGitResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetPullGitResultResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("applyChangeDataErrors")
        private java.util.List<ApplyChangeDataErrors> applyChangeDataErrors;

        @com.aliyun.core.annotation.NameInMap("conflicts")
        private java.util.List<Conflict> conflicts;

        @com.aliyun.core.annotation.NameInMap("latestCommitId")
        private String latestCommitId;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("pullSuccess")
        private Boolean pullSuccess;

        @com.aliyun.core.annotation.NameInMap("ticketStatus")
        private String ticketStatus;

        private Data(Builder builder) {
            this.applyChangeDataErrors = builder.applyChangeDataErrors;
            this.conflicts = builder.conflicts;
            this.latestCommitId = builder.latestCommitId;
            this.message = builder.message;
            this.pullSuccess = builder.pullSuccess;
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
         * @return conflicts
         */
        public java.util.List<Conflict> getConflicts() {
            return this.conflicts;
        }

        /**
         * @return latestCommitId
         */
        public String getLatestCommitId() {
            return this.latestCommitId;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return pullSuccess
         */
        public Boolean getPullSuccess() {
            return this.pullSuccess;
        }

        /**
         * @return ticketStatus
         */
        public String getTicketStatus() {
            return this.ticketStatus;
        }

        public static final class Builder {
            private java.util.List<ApplyChangeDataErrors> applyChangeDataErrors; 
            private java.util.List<Conflict> conflicts; 
            private String latestCommitId; 
            private String message; 
            private Boolean pullSuccess; 
            private String ticketStatus; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.applyChangeDataErrors = model.applyChangeDataErrors;
                this.conflicts = model.conflicts;
                this.latestCommitId = model.latestCommitId;
                this.message = model.message;
                this.pullSuccess = model.pullSuccess;
                this.ticketStatus = model.ticketStatus;
            } 

            /**
             * <p>The list of errors that occurred when applying changes to the draft after the pull operation.</p>
             */
            public Builder applyChangeDataErrors(java.util.List<ApplyChangeDataErrors> applyChangeDataErrors) {
                this.applyChangeDataErrors = applyChangeDataErrors;
                return this;
            }

            /**
             * <p>The list of conflicting files generated by the pull operation.</p>
             */
            public Builder conflicts(java.util.List<Conflict> conflicts) {
                this.conflicts = conflicts;
                return this;
            }

            /**
             * <p>The latest commit ID of the repository. If a conflict occurs, this is the base commit ID of the conflict, which is used to resolve the conflict.</p>
             * 
             * <strong>example:</strong>
             * <p>a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6e7f8****</p>
             */
            public Builder latestCommitId(String latestCommitId) {
                this.latestCommitId = latestCommitId;
                return this;
            }

            /**
             * <p>The message about the pull operation.</p>
             * 
             * <strong>example:</strong>
             * <p>Current ticket status is EXECUTING, please wait</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>Indicates whether the pull operation was successful.</p>
             */
            public Builder pullSuccess(Boolean pullSuccess) {
                this.pullSuccess = pullSuccess;
                return this;
            }

            /**
             * <p>The ticket status. Valid values: EXECUTING, FINISHED, and FAILED.</p>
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
