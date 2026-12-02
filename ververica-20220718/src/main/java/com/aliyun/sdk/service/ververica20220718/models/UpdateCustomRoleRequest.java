// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link UpdateCustomRoleRequest} extends {@link RequestModel}
 *
 * <p>UpdateCustomRoleRequest</p>
 */
public class UpdateCustomRoleRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("roleId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("deniedPolicyIds")
    private java.util.List<String> deniedPolicyIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("policyIds")
    private java.util.List<String> policyIds;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private UpdateCustomRoleRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.roleId = builder.roleId;
        this.deniedPolicyIds = builder.deniedPolicyIds;
        this.description = builder.description;
        this.policyIds = builder.policyIds;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCustomRoleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return roleId
     */
    public String getRoleId() {
        return this.roleId;
    }

    /**
     * @return deniedPolicyIds
     */
    public java.util.List<String> getDeniedPolicyIds() {
        return this.deniedPolicyIds;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return policyIds
     */
    public java.util.List<String> getPolicyIds() {
        return this.policyIds;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<UpdateCustomRoleRequest, Builder> {
        private String namespace; 
        private String roleId; 
        private java.util.List<String> deniedPolicyIds; 
        private String description; 
        private java.util.List<String> policyIds; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(UpdateCustomRoleRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.roleId = request.roleId;
            this.deniedPolicyIds = request.deniedPolicyIds;
            this.description = request.description;
            this.policyIds = request.policyIds;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The namespace name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        public Builder namespace(String namespace) {
            this.putPathParameter("namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The role ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5f2d9a8c-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        public Builder roleId(String roleId) {
            this.putPathParameter("roleId", roleId);
            this.roleId = roleId;
            return this;
        }

        /**
         * <p>The list of policy IDs denied to the role.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder deniedPolicyIds(java.util.List<String> deniedPolicyIds) {
            this.putBodyParameter("deniedPolicyIds", deniedPolicyIds);
            this.deniedPolicyIds = deniedPolicyIds;
            return this;
        }

        /**
         * <p>The role description.</p>
         * 
         * <strong>example:</strong>
         * <p>Custom development role</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The list of policy IDs granted to the role.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;06d81ae2-xxxx-xxxx-xxxx-xxxxxxxxxxxx&quot;]</p>
         */
        public Builder policyIds(java.util.List<String> policyIds) {
            this.putBodyParameter("policyIds", policyIds);
            this.policyIds = policyIds;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>a14bd5d90a****</p>
         */
        public Builder workspace(String workspace) {
            this.putHeaderParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public UpdateCustomRoleRequest build() {
            return new UpdateCustomRoleRequest(this);
        } 

    } 

}
