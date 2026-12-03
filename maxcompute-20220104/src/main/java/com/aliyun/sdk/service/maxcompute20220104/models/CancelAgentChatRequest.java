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
 * {@link CancelAgentChatRequest} extends {@link RequestModel}
 *
 * <p>CancelAgentChatRequest</p>
 */
public class CancelAgentChatRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("agentType")
    private String agentType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("conversationId")
    private String conversationId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("expectedTurnId")
    private String expectedTurnId;

    private CancelAgentChatRequest(Builder builder) {
        super(builder);
        this.agentType = builder.agentType;
        this.conversationId = builder.conversationId;
        this.expectedTurnId = builder.expectedTurnId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CancelAgentChatRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return expectedTurnId
     */
    public String getExpectedTurnId() {
        return this.expectedTurnId;
    }

    public static final class Builder extends Request.Builder<CancelAgentChatRequest, Builder> {
        private String agentType; 
        private String conversationId; 
        private String expectedTurnId; 

        private Builder() {
            super();
        } 

        private Builder(CancelAgentChatRequest request) {
            super(request);
            this.agentType = request.agentType;
            this.conversationId = request.conversationId;
            this.expectedTurnId = request.expectedTurnId;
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
         * <p>The ID of the conversation to stop.</p>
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
         * <p>The ID of the turn to cancel, which can be up to 128 characters in length. If you specify this parameter, only the run corresponding to this turn is canceled. This prevents accidental cancellation of newly initiated turns in the same conversation. If you do not specify this parameter, the current active run is canceled.</p>
         * 
         * <strong>example:</strong>
         * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
         */
        public Builder expectedTurnId(String expectedTurnId) {
            this.putBodyParameter("expectedTurnId", expectedTurnId);
            this.expectedTurnId = expectedTurnId;
            return this;
        }

        @Override
        public CancelAgentChatRequest build() {
            return new CancelAgentChatRequest(this);
        } 

    } 

}
