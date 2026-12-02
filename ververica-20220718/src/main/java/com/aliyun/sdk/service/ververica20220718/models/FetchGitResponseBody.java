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
 * {@link FetchGitResponseBody} extends {@link TeaModel}
 *
 * <p>FetchGitResponseBody</p>
 */
public class FetchGitResponseBody extends TeaModel {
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

    private FetchGitResponseBody(Builder builder) {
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

    public static FetchGitResponseBody create() {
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

        private Builder(FetchGitResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result of the fetch operation.</p>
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

        public FetchGitResponseBody build() {
            return new FetchGitResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link FetchGitResponseBody} extends {@link TeaModel}
     *
     * <p>FetchGitResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fetchSuccess")
        private Boolean fetchSuccess;

        @com.aliyun.core.annotation.NameInMap("latestCommitId")
        private String latestCommitId;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("remoteHasUpdated")
        private Boolean remoteHasUpdated;

        private Data(Builder builder) {
            this.fetchSuccess = builder.fetchSuccess;
            this.latestCommitId = builder.latestCommitId;
            this.message = builder.message;
            this.remoteHasUpdated = builder.remoteHasUpdated;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return fetchSuccess
         */
        public Boolean getFetchSuccess() {
            return this.fetchSuccess;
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
         * @return remoteHasUpdated
         */
        public Boolean getRemoteHasUpdated() {
            return this.remoteHasUpdated;
        }

        public static final class Builder {
            private Boolean fetchSuccess; 
            private String latestCommitId; 
            private String message; 
            private Boolean remoteHasUpdated; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.fetchSuccess = model.fetchSuccess;
                this.latestCommitId = model.latestCommitId;
                this.message = model.message;
                this.remoteHasUpdated = model.remoteHasUpdated;
            } 

            /**
             * <p>Indicates whether the fetch operation is successful.</p>
             */
            public Builder fetchSuccess(Boolean fetchSuccess) {
                this.fetchSuccess = fetchSuccess;
                return this;
            }

            /**
             * <p>The latest commit ID of the remote repository.</p>
             * 
             * <strong>example:</strong>
             * <p>a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6e7f8****</p>
             */
            public Builder latestCommitId(String latestCommitId) {
                this.latestCommitId = latestCommitId;
                return this;
            }

            /**
             * <p>The message of the fetch operation.</p>
             * 
             * <strong>example:</strong>
             * <p>Current ticket status is EXECUTING, please wait</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>Indicates whether the remote repository has updates.</p>
             */
            public Builder remoteHasUpdated(Boolean remoteHasUpdated) {
                this.remoteHasUpdated = remoteHasUpdated;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
