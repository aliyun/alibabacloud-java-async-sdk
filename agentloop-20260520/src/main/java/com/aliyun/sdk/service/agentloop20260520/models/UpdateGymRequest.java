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
 * {@link UpdateGymRequest} extends {@link RequestModel}
 *
 * <p>UpdateGymRequest</p>
 */
public class UpdateGymRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentSpace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gymId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gymId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, ?> config;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    @com.aliyun.core.annotation.Validation(maxLength = 512)
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("desiredState")
    private String desiredState;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    @com.aliyun.core.annotation.Validation(maxLength = 128, minLength = 1)
    private String displayName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String clientToken;

    private UpdateGymRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.gymId = builder.gymId;
        this.config = builder.config;
        this.description = builder.description;
        this.desiredState = builder.desiredState;
        this.displayName = builder.displayName;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateGymRequest create() {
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
     * @return config
     */
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return desiredState
     */
    public String getDesiredState() {
        return this.desiredState;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<UpdateGymRequest, Builder> {
        private String agentSpace; 
        private String gymId; 
        private java.util.Map<String, ?> config; 
        private String description; 
        private String desiredState; 
        private String displayName; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(UpdateGymRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.gymId = request.gymId;
            this.config = request.config;
            this.description = request.description;
            this.desiredState = request.desiredState;
            this.displayName = request.displayName;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The name of the AgentSpace to which the gym belongs.</p>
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
         * <p>The ID of the gym. The ID is a canonical lowercase UUIDv4 and is immutable after creation.</p>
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
         * <p>The type-specific extended configuration. The configuration is merged by explicit subfields.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder config(java.util.Map<String, ?> config) {
            this.putBodyParameter("config", config);
            this.config = config;
            return this;
        }

        /**
         * <p>The description of the gym. The description can be up to 512 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Linux gym for the Q&amp;A bot</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The desired O&amp;M state. Valid values: active, draining, and disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>draining</p>
         */
        public Builder desiredState(String desiredState) {
            this.putBodyParameter("desiredState", desiredState);
            this.desiredState = desiredState;
            return this;
        }

        /**
         * <p>The display name of the gym. The name must be 1 to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Q&amp;A bot gym</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The optional idempotency token. The token can contain up to 64 ASCII characters.</p>
         * 
         * <strong>example:</strong>
         * <p>gym-request-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public UpdateGymRequest build() {
            return new UpdateGymRequest(this);
        } 

    } 

}
