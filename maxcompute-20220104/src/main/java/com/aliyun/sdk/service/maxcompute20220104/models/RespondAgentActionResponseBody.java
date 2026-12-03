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
 * {@link RespondAgentActionResponseBody} extends {@link TeaModel}
 *
 * <p>RespondAgentActionResponseBody</p>
 */
public class RespondAgentActionResponseBody extends TeaModel {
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

    private RespondAgentActionResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RespondAgentActionResponseBody create() {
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

        private Builder(RespondAgentActionResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response result.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This field is not returned if the call is successful. If the call fails, a specific error code is returned to help locate the cause of the error.</p>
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

        public RespondAgentActionResponseBody build() {
            return new RespondAgentActionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link RespondAgentActionResponseBody} extends {@link TeaModel}
     *
     * <p>RespondAgentActionResponseBody</p>
     */
    public static class DataResponse extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private DataResponse(Builder builder) {
            this.id = builder.id;
            this.reason = builder.reason;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataResponse create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String id; 
            private String reason; 
            private String status; 

            private Builder() {
            } 

            private Builder(DataResponse model) {
                this.id = model.id;
                this.reason = model.reason;
                this.status = model.status;
            } 

            /**
             * <p>The action ID.</p>
             * 
             * <strong>example:</strong>
             * <p>exec:01J5ZKQ8M7N2P4R6T8V0W2X4Y6</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The failure reason. For example, empty_answer indicates that no option or text answer was provided for a question action, and unsupported_decision indicates that the approval decision is not within the accepted range.</p>
             * 
             * <strong>example:</strong>
             * <p>empty_answer</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The action processing status, such as resolved.</p>
             * 
             * <strong>example:</strong>
             * <p>resolved</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public DataResponse build() {
                return new DataResponse(this);
            } 

        } 

    }
    /**
     * 
     * {@link RespondAgentActionResponseBody} extends {@link TeaModel}
     *
     * <p>RespondAgentActionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("actionId")
        private String actionId;

        @com.aliyun.core.annotation.NameInMap("approvalKind")
        private String approvalKind;

        @com.aliyun.core.annotation.NameInMap("conversationId")
        private String conversationId;

        @com.aliyun.core.annotation.NameInMap("decision")
        private String decision;

        @com.aliyun.core.annotation.NameInMap("response")
        private DataResponse response;

        @com.aliyun.core.annotation.NameInMap("runId")
        private String runId;

        @com.aliyun.core.annotation.NameInMap("success")
        private Boolean success;

        private Data(Builder builder) {
            this.actionId = builder.actionId;
            this.approvalKind = builder.approvalKind;
            this.conversationId = builder.conversationId;
            this.decision = builder.decision;
            this.response = builder.response;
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
         * @return actionId
         */
        public String getActionId() {
            return this.actionId;
        }

        /**
         * @return approvalKind
         */
        public String getApprovalKind() {
            return this.approvalKind;
        }

        /**
         * @return conversationId
         */
        public String getConversationId() {
            return this.conversationId;
        }

        /**
         * @return decision
         */
        public String getDecision() {
            return this.decision;
        }

        /**
         * @return response
         */
        public DataResponse getResponse() {
            return this.response;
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
            private String actionId; 
            private String approvalKind; 
            private String conversationId; 
            private String decision; 
            private DataResponse response; 
            private String runId; 
            private Boolean success; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.actionId = model.actionId;
                this.approvalKind = model.approvalKind;
                this.conversationId = model.conversationId;
                this.decision = model.decision;
                this.response = model.response;
                this.runId = model.runId;
                this.success = model.success;
            } 

            /**
             * <p>The ID of the responded action.</p>
             * 
             * <strong>example:</strong>
             * <p>exec:01J5ZKQ8M7N2P4R6T8V0W2X4Y6</p>
             */
            public Builder actionId(String actionId) {
                this.actionId = actionId;
                return this;
            }

            /**
             * <p>The action category. Valid values: exec, plugin, and question.</p>
             * 
             * <strong>example:</strong>
             * <p>exec</p>
             */
            public Builder approvalKind(String approvalKind) {
                this.approvalKind = approvalKind;
                return this;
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
             * <p>The effective decision. For approval actions, the value is allow-once or deny. For question actions, the value is resolved.</p>
             * 
             * <strong>example:</strong>
             * <p>allow-once</p>
             */
            public Builder decision(String decision) {
                this.decision = decision;
                return this;
            }

            /**
             * <p>The detailed result of the action processing. If the response fails, this field contains the failure reason. Examples include empty_answer (no answer is provided for a question action) and unsupported_decision (the approval decision is not accepted, and allowedDecisions is returned to list the valid values).</p>
             */
            public Builder response(DataResponse response) {
                this.response = response;
                return this;
            }

            /**
             * <p>The agent run ID to which the action belongs. If no run is associated, an empty string is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
             */
            public Builder runId(String runId) {
                this.runId = runId;
                return this;
            }

            /**
             * <p>Indicates whether the action was successfully responded to.</p>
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
