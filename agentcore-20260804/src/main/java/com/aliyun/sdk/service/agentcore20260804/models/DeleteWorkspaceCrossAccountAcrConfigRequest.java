// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link DeleteWorkspaceCrossAccountAcrConfigRequest} extends {@link RequestModel}
 *
 * <p>DeleteWorkspaceCrossAccountAcrConfigRequest</p>
 */
public class DeleteWorkspaceCrossAccountAcrConfigRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("instanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    private DeleteWorkspaceCrossAccountAcrConfigRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.instanceId = builder.instanceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteWorkspaceCrossAccountAcrConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    public static final class Builder extends Request.Builder<DeleteWorkspaceCrossAccountAcrConfigRequest, Builder> {
        private String workspaceId; 
        private String instanceId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteWorkspaceCrossAccountAcrConfigRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.instanceId = request.instanceId;
        } 

        /**
         * <p>The workspace ID of the deployment account.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-example</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The ACR Enterprise Edition instance ID of the account to which the image belongs. Enterprise instance must be in the same region as the current workspace. Enterprise instance ID starts with cri- followed by one or more letters, digits, or hyphens.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-example</p>
         */
        public Builder instanceId(String instanceId) {
            this.putPathParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        @Override
        public DeleteWorkspaceCrossAccountAcrConfigRequest build() {
            return new DeleteWorkspaceCrossAccountAcrConfigRequest(this);
        } 

    } 

}
