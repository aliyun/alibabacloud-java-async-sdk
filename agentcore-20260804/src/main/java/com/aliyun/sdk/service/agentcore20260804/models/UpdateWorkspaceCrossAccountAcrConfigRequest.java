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
 * {@link UpdateWorkspaceCrossAccountAcrConfigRequest} extends {@link RequestModel}
 *
 * <p>UpdateWorkspaceCrossAccountAcrConfigRequest</p>
 */
public class UpdateWorkspaceCrossAccountAcrConfigRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("instanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private UpdateWorkspaceCrossAccountAcrConfigRequestBody body;

    private UpdateWorkspaceCrossAccountAcrConfigRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.instanceId = builder.instanceId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateWorkspaceCrossAccountAcrConfigRequest create() {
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

    /**
     * @return body
     */
    public UpdateWorkspaceCrossAccountAcrConfigRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<UpdateWorkspaceCrossAccountAcrConfigRequest, Builder> {
        private String workspaceId; 
        private String instanceId; 
        private UpdateWorkspaceCrossAccountAcrConfigRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(UpdateWorkspaceCrossAccountAcrConfigRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.instanceId = request.instanceId;
            this.body = request.body;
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
         * <p>The ACR Enterprise Edition instance ID of the account that owns the image. Enterprise instance must be in the same region as the current workspace. Enterprise instance ID starts with cri- followed by one or more letters, digits, or hyphens.</p>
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

        /**
         * <p>Specify the new RAM pull role ARN and pass the impactToken obtained when the user confirms the list of associated agents. This credential must be provided even if the list is empty.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(UpdateWorkspaceCrossAccountAcrConfigRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public UpdateWorkspaceCrossAccountAcrConfigRequest build() {
            return new UpdateWorkspaceCrossAccountAcrConfigRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateWorkspaceCrossAccountAcrConfigRequest} extends {@link TeaModel}
     *
     * <p>UpdateWorkspaceCrossAccountAcrConfigRequest</p>
     */
    public static class UpdateWorkspaceCrossAccountAcrConfigRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("impactToken")
        @com.aliyun.core.annotation.Validation(required = true)
        private String impactToken;

        @com.aliyun.core.annotation.NameInMap("pullRoleArn")
        @com.aliyun.core.annotation.Validation(required = true)
        private String pullRoleArn;

        private UpdateWorkspaceCrossAccountAcrConfigRequestBody(Builder builder) {
            this.impactToken = builder.impactToken;
            this.pullRoleArn = builder.pullRoleArn;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpdateWorkspaceCrossAccountAcrConfigRequestBody create() {
            return builder().build();
        }

        /**
         * @return impactToken
         */
        public String getImpactToken() {
            return this.impactToken;
        }

        /**
         * @return pullRoleArn
         */
        public String getPullRoleArn() {
            return this.pullRoleArn;
        }

        public static final class Builder {
            private String impactToken; 
            private String pullRoleArn; 

            private Builder() {
            } 

            private Builder(UpdateWorkspaceCrossAccountAcrConfigRequestBody model) {
                this.impactToken = model.impactToken;
                this.pullRoleArn = model.pullRoleArn;
            } 

            /**
             * <p>The original credential obtained from the associated agent list during user confirmation. This parameter is required even if the number of associated agents is zero.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>opaque-confirmation</p>
             */
            public Builder impactToken(String impactToken) {
                this.impactToken = impactToken;
                return this;
            }

            /**
             * <p>The RAM pull role ARN of the account that owns the image. The role must trust agentcore.aliyuncs.com and have permissions to query the instance.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::1234567890123456:role/acr-pull</p>
             */
            public Builder pullRoleArn(String pullRoleArn) {
                this.pullRoleArn = pullRoleArn;
                return this;
            }

            public UpdateWorkspaceCrossAccountAcrConfigRequestBody build() {
                return new UpdateWorkspaceCrossAccountAcrConfigRequestBody(this);
            } 

        } 

    }
}
