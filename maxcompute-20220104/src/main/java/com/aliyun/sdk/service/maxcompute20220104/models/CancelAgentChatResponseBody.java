// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link CancelAgentChatResponseBody} extends {@link TeaModel}
 *
 * <p>CancelAgentChatResponseBody</p>
 */
public class CancelAgentChatResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private CancelAgentChatResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CancelAgentChatResponseBody create() {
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
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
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

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CancelAgentChatResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The cancellation result.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This field is not returned if the call is successful. If the call fails, a specific error code is returned to help identify the cause of the error.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParameter</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message. This field is not returned if the call is successful. If the call fails, a human-readable error description is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The business status code. This field is not returned if the call is successful. If the call fails, the corresponding HTTP error code is returned, such as 400, 403, 404, or 500.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID, which uniquely identifies the request and can be used for troubleshooting and log correlation.</p>
         * 
         * <strong>example:</strong>
         * <p>A3F5B7C9-1D2E-4F6A-8B9C-0D1E2F3A4B5C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CancelAgentChatResponseBody build() {
            return new CancelAgentChatResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CancelAgentChatResponseBody} extends {@link TeaModel}
     *
     * <p>CancelAgentChatResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("conversationId")
        private String conversationId;

        @com.aliyun.core.annotation.NameInMap("openclawCancelled")
        private String openclawCancelled;

        @com.aliyun.core.annotation.NameInMap("reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("runId")
        private String runId;

        @com.aliyun.core.annotation.NameInMap("success")
        private Boolean success;

        private Data(Builder builder) {
            this.conversationId = builder.conversationId;
            this.openclawCancelled = builder.openclawCancelled;
            this.reason = builder.reason;
            this.runId = builder.runId;
            this.success = builder.success;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return conversationId
         */
        public String getConversationId() {
            return this.conversationId;
        }

        /**
         * @return openclawCancelled
         */
        public String getOpenclawCancelled() {
            return this.openclawCancelled;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return runId
         */
        public String getRunId() {
            return this.runId;
        }

        /**
         * @return success
         */
        public Boolean getSuccess() {
            return this.success;
        }

        public static final class Builder {
            private String conversationId; 
            private String openclawCancelled; 
            private String reason; 
            private String runId; 
            private Boolean success; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.conversationId = model.conversationId;
                this.openclawCancelled = model.openclawCancelled;
                this.reason = model.reason;
                this.runId = model.runId;
                this.success = model.success;
            } 

            /**
             * <p>The conversation ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
             */
            public Builder conversationId(String conversationId) {
                this.conversationId = conversationId;
                return this;
            }

            /**
             * <p>Indicates whether the cancellation request is successfully propagated to the agent runtime.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder openclawCancelled(String openclawCancelled) {
                this.openclawCancelled = openclawCancelled;
                return this;
            }

            /**
             * <p>The reason for the cancellation failure or why no cancellation occurred. An empty string is returned if the cancellation is successful. If expectedTurnId is specified and the turn has already ended, TURN_ENDED is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>TURN_ENDED</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The ID of the canceled agent run. An empty string is returned if no active run is canceled.</p>
             * 
             * <strong>example:</strong>
             * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
             */
            public Builder runId(String runId) {
                this.runId = runId;
                return this;
            }

            /**
             * <p>Indicates whether the generation is successfully stopped.</p>
             */
            public Builder success(Boolean success) {
                this.success = success;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
