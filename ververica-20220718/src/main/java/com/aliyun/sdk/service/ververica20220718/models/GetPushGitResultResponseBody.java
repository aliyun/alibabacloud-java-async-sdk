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
 * {@link GetPushGitResultResponseBody} extends {@link TeaModel}
 *
 * <p>GetPushGitResultResponseBody</p>
 */
public class GetPushGitResultResponseBody extends TeaModel {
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

    private GetPushGitResultResponseBody(Builder builder) {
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

    public static GetPushGitResultResponseBody create() {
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

        private Builder(GetPushGitResultResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result of the asynchronous Git push operation.</p>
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
         * <p>The business status code, which is uniformly set to 200. The success field indicates whether the business request is successful.</p>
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

        public GetPushGitResultResponseBody build() {
            return new GetPushGitResultResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetPushGitResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetPushGitResultResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("latestCommitId")
        private String latestCommitId;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("pushSuccess")
        private Boolean pushSuccess;

        @com.aliyun.core.annotation.NameInMap("ticketStatus")
        private String ticketStatus;

        private Data(Builder builder) {
            this.latestCommitId = builder.latestCommitId;
            this.message = builder.message;
            this.pushSuccess = builder.pushSuccess;
            this.ticketStatus = builder.ticketStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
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
         * @return pushSuccess
         */
        public Boolean getPushSuccess() {
            return this.pushSuccess;
        }

        /**
         * @return ticketStatus
         */
        public String getTicketStatus() {
            return this.ticketStatus;
        }

        public static final class Builder {
            private String latestCommitId; 
            private String message; 
            private Boolean pushSuccess; 
            private String ticketStatus; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.latestCommitId = model.latestCommitId;
                this.message = model.message;
                this.pushSuccess = model.pushSuccess;
                this.ticketStatus = model.ticketStatus;
            } 

            /**
             * <p>The latest commit ID after the push operation is completed.</p>
             * 
             * <strong>example:</strong>
             * <p>a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6e7f8****</p>
             */
            public Builder latestCommitId(String latestCommitId) {
                this.latestCommitId = latestCommitId;
                return this;
            }

            /**
             * <p>The push operation information.</p>
             * 
             * <strong>example:</strong>
             * <p>Current ticket status is EXECUTING, please wait</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>Indicates whether the push operation is successful.</p>
             */
            public Builder pushSuccess(Boolean pushSuccess) {
                this.pushSuccess = pushSuccess;
                return this;
            }

            /**
             * <p>The ticket status. Valid values: EXECUTING (executing), FINISHED (finished), and FAILED (failed).</p>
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
