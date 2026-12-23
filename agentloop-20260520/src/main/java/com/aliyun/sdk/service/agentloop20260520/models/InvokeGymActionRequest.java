// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link InvokeGymActionRequest} extends {@link RequestModel}
 *
 * <p>InvokeGymActionRequest</p>
 */
public class InvokeGymActionRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentSpace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gymId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gymId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("action")
    @com.aliyun.core.annotation.Validation(required = true)
    private String action;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("params")
    private java.util.Map<String, ?> params;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("triggerId")
    @com.aliyun.core.annotation.Validation(maxLength = 64, minLength = 1)
    private String triggerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String clientToken;

    private InvokeGymActionRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.gymId = builder.gymId;
        this.action = builder.action;
        this.params = builder.params;
        this.triggerId = builder.triggerId;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InvokeGymActionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentSpace
     */
    public String getAgentSpace() {
        return this.agentSpace;
    }

    /**
     * @return gymId
     */
    public String getGymId() {
        return this.gymId;
    }

    /**
     * @return action
     */
    public String getAction() {
        return this.action;
    }

    /**
     * @return params
     */
    public java.util.Map<String, ?> getParams() {
        return this.params;
    }

    /**
     * @return triggerId
     */
    public String getTriggerId() {
        return this.triggerId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<InvokeGymActionRequest, Builder> {
        private String agentSpace; 
        private String gymId; 
        private String action; 
        private java.util.Map<String, ?> params; 
        private String triggerId; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(InvokeGymActionRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.gymId = request.gymId;
            this.action = request.action;
            this.params = request.params;
            this.triggerId = request.triggerId;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>Name of the AgentSpace that the gym belongs to</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-space</p>
         */
        public Builder agentSpace(String agentSpace) {
            this.putPathParameter("agentSpace", agentSpace);
            this.agentSpace = agentSpace;
            return this;
        }

        /**
         * <p>Gym ID, an immutable canonical lowercase UUIDv4 assigned at creation</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440001</p>
         */
        public Builder gymId(String gymId) {
            this.putPathParameter("gymId", gymId);
            this.gymId = gymId;
            return this;
        }

        /**
         * <p>Gym action name. Supported values: smoke (asynchronously triggers cloud smoke verification) and release (forcibly releases occupancy or asynchronously issues baseline restoration)</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>smoke</p>
         */
        public Builder action(String action) {
            this.putBodyParameter("action", action);
            this.action = action;
            return this;
        }

        /**
         * <p>Extended parameters for the action. When action is smoke, supports sampleInput (JSON object or string) and force (boolean, default false); when action is release, supports optional reason (string, up to 256 characters)</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;sampleInput&quot;:{&quot;query&quot;:&quot;Return the connectivity self-check response&quot;},&quot;force&quot;:false}</p>
         */
        public Builder params(java.util.Map<String, ?> params) {
            this.putBodyParameter("params", params);
            this.params = params;
            return this;
        }

        /**
         * <p>Optional action trigger ID, 1 to 64 characters, deduplicated within 24 hours; generated by the server if omitted</p>
         * 
         * <strong>example:</strong>
         * <p>smoke-001</p>
         */
        public Builder triggerId(String triggerId) {
            this.putBodyParameter("triggerId", triggerId);
            this.triggerId = triggerId;
            return this;
        }

        /**
         * <p>Optional idempotency token, up to 64 ASCII characters</p>
         * 
         * <strong>example:</strong>
         * <p>gym-action-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public InvokeGymActionRequest build() {
            return new InvokeGymActionRequest(this);
        } 

    } 

}
