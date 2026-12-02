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
 * {@link RbacPolicy} extends {@link TeaModel}
 *
 * <p>RbacPolicy</p>
 */
public class RbacPolicy extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("policyId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String policyId;

    @com.aliyun.core.annotation.NameInMap("policyName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String policyName;

    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    @com.aliyun.core.annotation.NameInMap("subPolicies")
    private java.util.List<String> subPolicies;

    private RbacPolicy(Builder builder) {
        this.description = builder.description;
        this.policyId = builder.policyId;
        this.policyName = builder.policyName;
        this.state = builder.state;
        this.subPolicies = builder.subPolicies;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RbacPolicy create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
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

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return subPolicies
     */
    public java.util.List<String> getSubPolicies() {
        return this.subPolicies;
    }

    public static final class Builder {
        private String description; 
        private String policyId; 
        private String policyName; 
        private String state; 
        private java.util.List<String> subPolicies; 

        private Builder() {
        } 

        private Builder(RbacPolicy model) {
            this.description = model.description;
            this.policyId = model.policyId;
            this.policyName = model.policyName;
            this.state = model.state;
            this.subPolicies = model.subPolicies;
        } 

        /**
         * <p>The policy description.</p>
         * 
         * <strong>example:</strong>
         * <p>Allows viewing the list of custom roles</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The policy ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>06d81ae2-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        public Builder policyId(String policyId) {
            this.policyId = policyId;
            return this;
        }

        /**
         * <p>The policy name, which is a globally unique identifier, such as SECURITY__LIST_CUSTOM_ROLES.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SECURITY__LIST_CUSTOM_ROLES</p>
         */
        public Builder policyName(String policyName) {
            this.policyName = policyName;
            return this;
        }

        /**
         * <p>The policy status. Valid values: ENABLE: Enabled. DISABLE: Disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>ENABLE</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * <p>The set of sub-policy names contained in this policy. Having this policy implicitly grants these sub-policies.</p>
         */
        public Builder subPolicies(java.util.List<String> subPolicies) {
            this.subPolicies = subPolicies;
            return this;
        }

        public RbacPolicy build() {
            return new RbacPolicy(this);
        } 

    } 

}
