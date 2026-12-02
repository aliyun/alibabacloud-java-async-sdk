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
 * {@link CustomRole} extends {@link TeaModel}
 *
 * <p>CustomRole</p>
 */
public class CustomRole extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("deniedPolicies")
    private java.util.List<DeniedPolicies> deniedPolicies;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("modifiedAt")
    private Long modifiedAt;

    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("policies")
    private java.util.List<Policies> policies;

    @com.aliyun.core.annotation.NameInMap("preDefined")
    private Boolean preDefined;

    @com.aliyun.core.annotation.NameInMap("roleId")
    private String roleId;

    @com.aliyun.core.annotation.NameInMap("roleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleName;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private CustomRole(Builder builder) {
        this.createdAt = builder.createdAt;
        this.deniedPolicies = builder.deniedPolicies;
        this.description = builder.description;
        this.modifiedAt = builder.modifiedAt;
        this.namespace = builder.namespace;
        this.policies = builder.policies;
        this.preDefined = builder.preDefined;
        this.roleId = builder.roleId;
        this.roleName = builder.roleName;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CustomRole create() {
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
     * @return deniedPolicies
     */
    public java.util.List<DeniedPolicies> getDeniedPolicies() {
        return this.deniedPolicies;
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
     * @return policies
     */
    public java.util.List<Policies> getPolicies() {
        return this.policies;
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
        private java.util.List<DeniedPolicies> deniedPolicies; 
        private String description; 
        private Long modifiedAt; 
        private String namespace; 
        private java.util.List<Policies> policies; 
        private Boolean preDefined; 
        private String roleId; 
        private String roleName; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(CustomRole model) {
            this.createdAt = model.createdAt;
            this.deniedPolicies = model.deniedPolicies;
            this.description = model.description;
            this.modifiedAt = model.modifiedAt;
            this.namespace = model.namespace;
            this.policies = model.policies;
            this.preDefined = model.preDefined;
            this.roleId = model.roleId;
            this.roleName = model.roleName;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The creation time, represented as a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1714058507</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The directly assigned denied permissions, excluding expanded sub-policies.</p>
         */
        public Builder deniedPolicies(java.util.List<DeniedPolicies> deniedPolicies) {
            this.deniedPolicies = deniedPolicies;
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
         * <p>The last modified time, represented as a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1714058843</p>
         */
        public Builder modifiedAt(Long modifiedAt) {
            this.modifiedAt = modifiedAt;
            return this;
        }

        /**
         * <p>The project name.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The directly assigned accepted permissions, excluding expanded sub-policies.</p>
         */
        public Builder policies(java.util.List<Policies> policies) {
            this.policies = policies;
            return this;
        }

        /**
         * <p>Specifies whether the role is predefined.</p>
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

        public CustomRole build() {
            return new CustomRole(this);
        } 

    } 

    /**
     * 
     * {@link CustomRole} extends {@link TeaModel}
     *
     * <p>CustomRole</p>
     */
    public static class DeniedPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("policyId")
        private String policyId;

        @com.aliyun.core.annotation.NameInMap("policyName")
        private String policyName;

        private DeniedPolicies(Builder builder) {
            this.policyId = builder.policyId;
            this.policyName = builder.policyName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DeniedPolicies create() {
            return builder().build();
        }

        /**
         * @return policyId
         */
        public String getPolicyId() {
            return this.policyId;
        }

        /**
         * @return policyName
         */
        public String getPolicyName() {
            return this.policyName;
        }

        public static final class Builder {
            private String policyId; 
            private String policyName; 

            private Builder() {
            } 

            private Builder(DeniedPolicies model) {
                this.policyId = model.policyId;
                this.policyName = model.policyName;
            } 

            /**
             * <p>The policy ID.</p>
             * 
             * <strong>example:</strong>
             * <p>06d81ae2-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
             */
            public Builder policyId(String policyId) {
                this.policyId = policyId;
                return this;
            }

            /**
             * <p>The policy name.</p>
             * 
             * <strong>example:</strong>
             * <p>SECURITY__LIST_CUSTOM_ROLES</p>
             */
            public Builder policyName(String policyName) {
                this.policyName = policyName;
                return this;
            }

            public DeniedPolicies build() {
                return new DeniedPolicies(this);
            } 

        } 

    }
    /**
     * 
     * {@link CustomRole} extends {@link TeaModel}
     *
     * <p>CustomRole</p>
     */
    public static class Policies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("policyId")
        private String policyId;

        @com.aliyun.core.annotation.NameInMap("policyName")
        private String policyName;

        private Policies(Builder builder) {
            this.policyId = builder.policyId;
            this.policyName = builder.policyName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Policies create() {
            return builder().build();
        }

        /**
         * @return policyId
         */
        public String getPolicyId() {
            return this.policyId;
        }

        /**
         * @return policyName
         */
        public String getPolicyName() {
            return this.policyName;
        }

        public static final class Builder {
            private String policyId; 
            private String policyName; 

            private Builder() {
            } 

            private Builder(Policies model) {
                this.policyId = model.policyId;
                this.policyName = model.policyName;
            } 

            /**
             * <p>The policy ID.</p>
             * 
             * <strong>example:</strong>
             * <p>06d81ae2-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
             */
            public Builder policyId(String policyId) {
                this.policyId = policyId;
                return this;
            }

            /**
             * <p>The policy name.</p>
             * 
             * <strong>example:</strong>
             * <p>SECURITY__LIST_CUSTOM_ROLES</p>
             */
            public Builder policyName(String policyName) {
                this.policyName = policyName;
                return this;
            }

            public Policies build() {
                return new Policies(this);
            } 

        } 

    }
}
