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
 * {@link GetGymRequest} extends {@link RequestModel}
 *
 * <p>GetGymRequest</p>
 */
public class GetGymRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentSpace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gymId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gymId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeAssets")
    private Boolean includeAssets;

    private GetGymRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.gymId = builder.gymId;
        this.includeAssets = builder.includeAssets;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetGymRequest create() {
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
     * @return includeAssets
     */
    public Boolean getIncludeAssets() {
        return this.includeAssets;
    }

    public static final class Builder extends Request.Builder<GetGymRequest, Builder> {
        private String agentSpace; 
        private String gymId; 
        private Boolean includeAssets; 

        private Builder() {
            super();
        } 

        private Builder(GetGymRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.gymId = request.gymId;
            this.includeAssets = request.includeAssets;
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
         * <p>The gym ID. It is a canonical lowercase UUIDv4 that is immutable after creation.</p>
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
         * <p>Specifies whether to read the OSS snapshot and return gym.assets. Default value: false, which indicates that only metadata is read.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeAssets(Boolean includeAssets) {
            this.putQueryParameter("includeAssets", includeAssets);
            this.includeAssets = includeAssets;
            return this;
        }

        @Override
        public GetGymRequest build() {
            return new GetGymRequest(this);
        } 

    } 

}
