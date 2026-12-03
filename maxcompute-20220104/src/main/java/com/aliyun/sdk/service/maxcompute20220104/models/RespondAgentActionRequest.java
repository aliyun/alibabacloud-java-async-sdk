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
 * {@link RespondAgentActionRequest} extends {@link RequestModel}
 *
 * <p>RespondAgentActionRequest</p>
 */
public class RespondAgentActionRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("actionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String actionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("actionKind")
    private String actionKind;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("agentType")
    private String agentType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("conversationId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String conversationId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("decision")
    @com.aliyun.core.annotation.Validation(required = true)
    private String decision;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("freeText")
    private String freeText;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("optionIds")
    private java.util.List<String> optionIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("responseText")
    private String responseText;

    private RespondAgentActionRequest(Builder builder) {
        super(builder);
        this.actionId = builder.actionId;
        this.actionKind = builder.actionKind;
        this.agentType = builder.agentType;
        this.conversationId = builder.conversationId;
        this.decision = builder.decision;
        this.freeText = builder.freeText;
        this.optionIds = builder.optionIds;
        this.responseText = builder.responseText;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RespondAgentActionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return actionId
     */
    public String getActionId() {
        return this.actionId;
    }

    /**
     * @return actionKind
     */
    public String getActionKind() {
        return this.actionKind;
    }

    /**
     * @return agentType
     */
    public String getAgentType() {
        return this.agentType;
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
     * @return freeText
     */
    public String getFreeText() {
        return this.freeText;
    }

    /**
     * @return optionIds
     */
    public java.util.List<String> getOptionIds() {
        return this.optionIds;
    }

    /**
     * @return responseText
     */
    public String getResponseText() {
        return this.responseText;
    }

    public static final class Builder extends Request.Builder<RespondAgentActionRequest, Builder> {
        private String actionId; 
        private String actionKind; 
        private String agentType; 
        private String conversationId; 
        private String decision; 
        private String freeText; 
        private java.util.List<String> optionIds; 
        private String responseText; 

        private Builder() {
            super();
        } 

        private Builder(RespondAgentActionRequest request) {
            super(request);
            this.actionId = request.actionId;
            this.actionKind = request.actionKind;
            this.agentType = request.agentType;
            this.conversationId = request.conversationId;
            this.decision = request.decision;
            this.freeText = request.freeText;
            this.optionIds = request.optionIds;
            this.responseText = request.responseText;
        } 

        /**
         * <p>The ID of the action to respond to. This value is obtained from the action_id field of the action event in the ChatSse event stream.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>exec:01J5ZKQ8M7N2P4R6T8V0W2X4Y6</p>
         */
        public Builder actionId(String actionId) {
            this.putBodyParameter("actionId", actionId);
            this.actionId = actionId;
            return this;
        }

        /**
         * <p>The action type. Valid values: exec (command execution approval), plugin (plugin operation approval), and question (clarification question). If this parameter is not specified, the type is inferred from the prefix of the actionId.</p>
         * 
         * <strong>example:</strong>
         * <p>exec</p>
         */
        public Builder actionKind(String actionKind) {
            this.putBodyParameter("actionKind", actionKind);
            this.actionKind = actionKind;
            return this;
        }

        /**
         * <p>The agent type. Valid values: MaxAgent (default, MaxCompute intelligent assistant) and DataAgent (data analytics agent).</p>
         * 
         * <strong>example:</strong>
         * <p>DataAgent</p>
         */
        public Builder agentType(String agentType) {
            this.putBodyParameter("agentType", agentType);
            this.agentType = agentType;
            return this;
        }

        /**
         * <p>The conversation ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
         */
        public Builder conversationId(String conversationId) {
            this.putBodyParameter("conversationId", conversationId);
            this.conversationId = conversationId;
            return this;
        }

        /**
         * <p>The approval decision. This parameter is required for approval actions. Valid values: allow-once (allows the action this time) and deny (rejects the action). The value allow-always is not accepted. This field is ignored for question actions. Use optionIds and freeText to answer questions instead.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>allow-once</p>
         */
        public Builder decision(String decision) {
            this.putBodyParameter("decision", decision);
            this.decision = decision;
            return this;
        }

        /**
         * <p>The free-text answer for question actions. The maximum length is 2,048 characters. This parameter is accepted only when the question allows free-text answers.</p>
         * 
         * <strong>example:</strong>
         * <p>Analyze the data for the last 30 days</p>
         */
        public Builder freeText(String freeText) {
            this.putBodyParameter("freeText", freeText);
            this.freeText = freeText;
            return this;
        }

        /**
         * <p>The list of option IDs for question actions. A maximum of six options are allowed. For single-choice questions, a maximum of one option is allowed. You can specify zero options, but you must provide a non-empty freeText value in this case.</p>
         */
        public Builder optionIds(java.util.List<String> optionIds) {
            this.putBodyParameter("optionIds", optionIds);
            this.optionIds = optionIds;
            return this;
        }

        /**
         * <p>A reserved field. The server does not consume this field.</p>
         * 
         * <strong>example:</strong>
         * <p>Supplementary description</p>
         */
        public Builder responseText(String responseText) {
            this.putBodyParameter("responseText", responseText);
            this.responseText = responseText;
            return this;
        }

        @Override
        public RespondAgentActionRequest build() {
            return new RespondAgentActionRequest(this);
        } 

    } 

}
