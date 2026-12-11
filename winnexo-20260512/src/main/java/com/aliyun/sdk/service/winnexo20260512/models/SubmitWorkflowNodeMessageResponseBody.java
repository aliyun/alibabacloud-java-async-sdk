// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link SubmitWorkflowNodeMessageResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitWorkflowNodeMessageResponseBody</p>
 */
public class SubmitWorkflowNodeMessageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("conversationId")
    private String conversationId;

    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("nodeId")
    private String nodeId;

    @com.aliyun.core.annotation.NameInMap("queued")
    private Boolean queued;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("userMessageId")
    private String userMessageId;

    private SubmitWorkflowNodeMessageResponseBody(Builder builder) {
        this.code = builder.code;
        this.conversationId = builder.conversationId;
        this.instanceId = builder.instanceId;
        this.message = builder.message;
        this.nodeId = builder.nodeId;
        this.queued = builder.queued;
        this.requestId = builder.requestId;
        this.userMessageId = builder.userMessageId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitWorkflowNodeMessageResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return conversationId
     */
    public String getConversationId() {
        return this.conversationId;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return nodeId
     */
    public String getNodeId() {
        return this.nodeId;
    }

    /**
     * @return queued
     */
    public Boolean getQueued() {
        return this.queued;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return userMessageId
     */
    public String getUserMessageId() {
        return this.userMessageId;
    }

    public static final class Builder {
        private String code; 
        private String conversationId; 
        private String instanceId; 
        private String message; 
        private String nodeId; 
        private Boolean queued; 
        private String requestId; 
        private String userMessageId; 

        private Builder() {
        } 

        private Builder(SubmitWorkflowNodeMessageResponseBody model) {
            this.code = model.code;
            this.conversationId = model.conversationId;
            this.instanceId = model.instanceId;
            this.message = model.message;
            this.nodeId = model.nodeId;
            this.queued = model.queued;
            this.requestId = model.requestId;
            this.userMessageId = model.userMessageId;
        } 

        /**
         * <p>The business status code. A value of 200 indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The existing session ID of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>conv_123</p>
         */
        public Builder conversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        /**
         * <p>The current physical plan ID.</p>
         * 
         * <strong>example:</strong>
         * <p>plan_v3</p>
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The business status description.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The workflow node key.</p>
         * 
         * <strong>example:</strong>
         * <p>generate_report</p>
         */
        public Builder nodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }

        /**
         * <p>Indicates whether the message is queued. You can continue to query the node details.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder queued(Boolean queued) {
            this.queued = queued;
            return this;
        }

        /**
         * <p>The request tracking ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019fe406-1b10-0065-a97d-2d1920c2a03d</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the persisted user message.</p>
         * 
         * <strong>example:</strong>
         * <p>msg_123</p>
         */
        public Builder userMessageId(String userMessageId) {
            this.userMessageId = userMessageId;
            return this;
        }

        public SubmitWorkflowNodeMessageResponseBody build() {
            return new SubmitWorkflowNodeMessageResponseBody(this);
        } 

    } 

}
