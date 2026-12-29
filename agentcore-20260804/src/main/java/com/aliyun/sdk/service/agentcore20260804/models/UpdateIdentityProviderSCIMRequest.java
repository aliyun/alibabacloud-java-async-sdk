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
 * {@link UpdateIdentityProviderSCIMRequest} extends {@link RequestModel}
 *
 * <p>UpdateIdentityProviderSCIMRequest</p>
 */
public class UpdateIdentityProviderSCIMRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private UpdateIdentityProviderSCIMRequestBody body;

    private UpdateIdentityProviderSCIMRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateIdentityProviderSCIMRequest create() {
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
    public UpdateIdentityProviderSCIMRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<UpdateIdentityProviderSCIMRequest, Builder> {
        private String workspaceId; 
        private UpdateIdentityProviderSCIMRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(UpdateIdentityProviderSCIMRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.body = request.body;
        } 

        /**
         * <p>Required. The ID of the target workspace. The region of the request must be the same as the region of the target workspace.</p>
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
         * <p>Submit business parameters as described in this operation. The body parameters of public APIs are mapped to backend wrappers by the gateway. Do not mix them with direct backend body wrappers.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(UpdateIdentityProviderSCIMRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public UpdateIdentityProviderSCIMRequest build() {
            return new UpdateIdentityProviderSCIMRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateIdentityProviderSCIMRequest} extends {@link TeaModel}
     *
     * <p>UpdateIdentityProviderSCIMRequest</p>
     */
    public static class UpdateIdentityProviderSCIMRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("clearSource")
        private String clearSource;

        @com.aliyun.core.annotation.NameInMap("confirmation")
        private String confirmation;

        @com.aliyun.core.annotation.NameInMap("syncEnabled")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean syncEnabled;

        private UpdateIdentityProviderSCIMRequestBody(Builder builder) {
            this.clearSource = builder.clearSource;
            this.confirmation = builder.confirmation;
            this.syncEnabled = builder.syncEnabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpdateIdentityProviderSCIMRequestBody create() {
            return builder().build();
        }

        /**
         * @return clearSource
         */
        public String getClearSource() {
            return this.clearSource;
        }

        /**
         * @return confirmation
         */
        public String getConfirmation() {
            return this.confirmation;
        }

        /**
         * @return syncEnabled
         */
        public Boolean getSyncEnabled() {
            return this.syncEnabled;
        }

        public static final class Builder {
            private String clearSource; 
            private String confirmation; 
            private Boolean syncEnabled; 

            private Builder() {
            } 

            private Builder(UpdateIdentityProviderSCIMRequestBody model) {
                this.clearSource = model.clearSource;
                this.confirmation = model.confirmation;
                this.syncEnabled = model.syncEnabled;
            } 

            /**
             * <p>When switching methods, set this parameter to JIT or SCIM based on the conflict prompt. You must also pass syncEnabled=false and confirmation. Omit this parameter for normal disabling to retain existing users.</p>
             * 
             * <strong>example:</strong>
             * <p>SCIM</p>
             */
            public Builder clearSource(String clearSource) {
                this.clearSource = clearSource;
                return this;
            }

            /**
             * <p>Pass the summary from the conflict prompt only after confirming deletion. If the user set changes, you must confirm again. Submit the target configuration only after the cleanup task succeeds.</p>
             * 
             * <strong>example:</strong>
             * <p>0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
             */
            public Builder confirmation(String confirmation) {
                this.confirmation = confirmation;
                return this;
            }

            /**
             * <p>Do not set this parameter to true during CustomSSO initialization. You can only update this parameter later by calling UpdateIdentityProviderSCIM. Determine the result based on operationStatus.</p>
             * <p>This parameter is required.</p>
             */
            public Builder syncEnabled(Boolean syncEnabled) {
                this.syncEnabled = syncEnabled;
                return this;
            }

            public UpdateIdentityProviderSCIMRequestBody build() {
                return new UpdateIdentityProviderSCIMRequestBody(this);
            } 

        } 

    }
}
