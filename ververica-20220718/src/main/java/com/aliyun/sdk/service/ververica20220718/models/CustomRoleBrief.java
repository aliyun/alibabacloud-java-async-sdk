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
 * {@link CustomRoleBrief} extends {@link TeaModel}
 *
 * <p>CustomRoleBrief</p>
 */
public class CustomRoleBrief extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("modifiedAt")
    private Long modifiedAt;

    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("preDefined")
    private Boolean preDefined;

    @com.aliyun.core.annotation.NameInMap("roleId")
    private String roleId;

    @com.aliyun.core.annotation.NameInMap("roleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleName;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private CustomRoleBrief(Builder builder) {
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.modifiedAt = builder.modifiedAt;
        this.namespace = builder.namespace;
        this.preDefined = builder.preDefined;
        this.roleId = builder.roleId;
        this.roleName = builder.roleName;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CustomRoleBrief create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return modifiedAt
     */
    public Long getModifiedAt() {
        return this.modifiedAt;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return preDefined
     */
    public Boolean getPreDefined() {
        return this.preDefined;
    }

    /**
     * @return roleId
     */
    public String getRoleId() {
        return this.roleId;
    }

    /**
     * @return roleName
     */
    public String getRoleName() {
        return this.roleName;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private Long createdAt; 
        private String description; 
        private Long modifiedAt; 
        private String namespace; 
        private Boolean preDefined; 
        private String roleId; 
        private String roleName; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(CustomRoleBrief model) {
            this.createdAt = model.createdAt;
            this.description = model.description;
            this.modifiedAt = model.modifiedAt;
            this.namespace = model.namespace;
            this.preDefined = model.preDefined;
            this.roleId = model.roleId;
            this.roleName = model.roleName;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The creation time. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1714058507</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The role description.</p>
         * 
         * <strong>example:</strong>
         * <p>Custom development role</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The last modification time. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1714058843</p>
         */
        public Builder modifiedAt(Long modifiedAt) {
            this.modifiedAt = modifiedAt;
            return this;
        }

        /**
         * <p>The project namespace name.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>Indicates whether the role is predefined.</p>
         */
        public Builder preDefined(Boolean preDefined) {
            this.preDefined = preDefined;
            return this;
        }

        /**
         * <p>The role ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5f2d9a8c-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        public Builder roleId(String roleId) {
            this.roleId = roleId;
            return this;
        }

        /**
         * <p>The role name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>developer-role</p>
         */
        public Builder roleName(String roleName) {
            this.roleName = roleName;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>a14bd5d90a****</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public CustomRoleBrief build() {
            return new CustomRoleBrief(this);
        } 

    } 

}
