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
 * {@link CreateWorkspaceCrossAccountAcrConfigRequest} extends {@link RequestModel}
 *
 * <p>CreateWorkspaceCrossAccountAcrConfigRequest</p>
 */
public class CreateWorkspaceCrossAccountAcrConfigRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private CreateWorkspaceCrossAccountAcrConfigRequestBody body;

    private CreateWorkspaceCrossAccountAcrConfigRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateWorkspaceCrossAccountAcrConfigRequest create() {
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
     * @return body
     */
    public CreateWorkspaceCrossAccountAcrConfigRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<CreateWorkspaceCrossAccountAcrConfigRequest, Builder> {
        private String workspaceId; 
        private CreateWorkspaceCrossAccountAcrConfigRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(CreateWorkspaceCrossAccountAcrConfigRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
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
         * <p>Specifies the ACR Enterprise instance ID and RAM pull role ARN of the account that owns the image for shared use in the current workspace.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(CreateWorkspaceCrossAccountAcrConfigRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public CreateWorkspaceCrossAccountAcrConfigRequest build() {
            return new CreateWorkspaceCrossAccountAcrConfigRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateWorkspaceCrossAccountAcrConfigRequest} extends {@link TeaModel}
     *
     * <p>CreateWorkspaceCrossAccountAcrConfigRequest</p>
     */
    public static class CreateWorkspaceCrossAccountAcrConfigRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("instanceId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("pullRoleArn")
        @com.aliyun.core.annotation.Validation(required = true)
        private String pullRoleArn;

        private CreateWorkspaceCrossAccountAcrConfigRequestBody(Builder builder) {
            this.instanceId = builder.instanceId;
            this.pullRoleArn = builder.pullRoleArn;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateWorkspaceCrossAccountAcrConfigRequestBody create() {
            return builder().build();
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return pullRoleArn
         */
        public String getPullRoleArn() {
            return this.pullRoleArn;
        }

        public static final class Builder {
            private String instanceId; 
            private String pullRoleArn; 

            private Builder() {
            } 

            private Builder(CreateWorkspaceCrossAccountAcrConfigRequestBody model) {
                this.instanceId = model.instanceId;
                this.pullRoleArn = model.pullRoleArn;
            } 

            /**
             * <p>The ACR Enterprise instance ID of the account that owns the image. The instance must be in the same region as the current workspace.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cri-example</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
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

            public CreateWorkspaceCrossAccountAcrConfigRequestBody build() {
                return new CreateWorkspaceCrossAccountAcrConfigRequestBody(this);
            } 

        } 

    }
}
