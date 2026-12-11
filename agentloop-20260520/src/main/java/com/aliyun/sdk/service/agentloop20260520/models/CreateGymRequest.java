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
 * {@link CreateGymRequest} extends {@link RequestModel}
 *
 * <p>CreateGymRequest</p>
 */
public class CreateGymRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentSpace;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, ?> config;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    @com.aliyun.core.annotation.Validation(maxLength = 512)
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("gymId")
    private String gymId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String clientToken;

    private CreateGymRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.config = builder.config;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.gymId = builder.gymId;
        this.type = builder.type;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateGymRequest create() {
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
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return gymId
     */
    public String getGymId() {
        return this.gymId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateGymRequest, Builder> {
        private String agentSpace; 
        private java.util.Map<String, ?> config; 
        private String description; 
        private String displayName; 
        private String gymId; 
        private String type; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateGymRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.config = request.config;
            this.description = request.description;
            this.displayName = request.displayName;
            this.gymId = request.gymId;
            this.type = request.type;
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
         * <p>The extended configuration related to the gym type. The configuration is merged based on explicit sub-fields.</p>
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
         * <p>The display name of the gym. The name must be 1 to 128 characters in length.</p>
         * <p>This parameter is required.</p>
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
         * <p>The canonical lowercase UUIDv4 of the gym. This ID is immutable after creation and is generated by the server if omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440001</p>
         */
        public Builder gymId(String gymId) {
            this.putBodyParameter("gymId", gymId);
            this.gymId = gymId;
            return this;
        }

        /**
         * <p>The type of the gym. This parameter is required and immutable after creation. Currently, only local_gym is supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>local_gym</p>
         */
        public Builder type(String type) {
            this.putBodyParameter("type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The optional idempotency token, which can be up to 64 ASCII characters in length.</p>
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
        public CreateGymRequest build() {
            return new CreateGymRequest(this);
        } 

    } 

}
