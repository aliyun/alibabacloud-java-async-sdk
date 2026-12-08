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
 * {@link DeleteGymRequest} extends {@link RequestModel}
 *
 * <p>DeleteGymRequest</p>
 */
public class DeleteGymRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentSpace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gymId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gymId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("force")
    private Boolean force;

    private DeleteGymRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.gymId = builder.gymId;
        this.force = builder.force;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteGymRequest create() {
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
     * @return force
     */
    public Boolean getForce() {
        return this.force;
    }

    public static final class Builder extends Request.Builder<DeleteGymRequest, Builder> {
        private String agentSpace; 
        private String gymId; 
        private Boolean force; 

        private Builder() {
            super();
        } 

        private Builder(DeleteGymRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.gymId = request.gymId;
            this.force = request.force;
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
         * <p>The ID of the gym. It is a canonical lowercase UUIDv4 and is immutable after creation.</p>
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
         * <p>Specifies whether to skip the occupation check before deletion. Default value: false. If there are in-flight tasks or unrestored baselines, a 409 GymInUse error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder force(Boolean force) {
            this.putQueryParameter("force", force);
            this.force = force;
            return this;
        }

        @Override
        public DeleteGymRequest build() {
            return new DeleteGymRequest(this);
        } 

    } 

}
