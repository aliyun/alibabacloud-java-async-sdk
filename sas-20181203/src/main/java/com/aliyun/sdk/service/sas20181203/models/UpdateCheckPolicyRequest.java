// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link UpdateCheckPolicyRequest} extends {@link RequestModel}
 *
 * <p>UpdateCheckPolicyRequest</p>
 */
public class UpdateCheckPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DependentPolicyId")
    private Long dependentPolicyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long policyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyShowName")
    private String policyShowName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String policyType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private UpdateCheckPolicyRequest(Builder builder) {
        super(builder);
        this.dependentPolicyId = builder.dependentPolicyId;
        this.policyId = builder.policyId;
        this.policyShowName = builder.policyShowName;
        this.policyType = builder.policyType;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCheckPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dependentPolicyId
     */
    public Long getDependentPolicyId() {
        return this.dependentPolicyId;
    }

    /**
     * @return policyId
     */
    public Long getPolicyId() {
        return this.policyId;
    }

    /**
     * @return policyShowName
     */
    public String getPolicyShowName() {
        return this.policyShowName;
    }

    /**
     * @return policyType
     */
    public String getPolicyType() {
        return this.policyType;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<UpdateCheckPolicyRequest, Builder> {
        private Long dependentPolicyId; 
        private Long policyId; 
        private String policyShowName; 
        private String policyType; 
        private Long resourceDirectoryAccountId; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(UpdateCheckPolicyRequest request) {
            super(request);
            this.dependentPolicyId = request.dependentPolicyId;
            this.policyId = request.policyId;
            this.policyShowName = request.policyShowName;
            this.policyType = request.policyType;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.type = request.type;
        } 

        /**
         * <p>The ID of the associated parent policy.</p>
         * <p>(The dependency hierarchy from lowest to highest is section, requirement, and standard.)</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000002</p>
         */
        public Builder dependentPolicyId(Long dependentPolicyId) {
            this.putQueryParameter("DependentPolicyId", dependentPolicyId);
            this.dependentPolicyId = dependentPolicyId;
            return this;
        }

        /**
         * <p>The ID of the custom policy.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCheckPolicies~~">ListCheckPolicies</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000001</p>
         */
        public Builder policyId(Long policyId) {
            this.putQueryParameter("PolicyId", policyId);
            this.policyId = policyId;
            return this;
        }

        /**
         * <p>The name of the custom classification.</p>
         * 
         * <strong>example:</strong>
         * <p>testPolicyName</p>
         */
        public Builder policyShowName(String policyShowName) {
            this.putQueryParameter("PolicyShowName", policyShowName);
            this.policyShowName = policyShowName;
            return this;
        }

        /**
         * <p>The policy classification type of the custom check item rule. Valid values:</p>
         * <ul>
         * <li><strong>STANDARD</strong>: Standard.</li>
         * <li><strong>REQUIREMENT</strong>: Requirement.</li>
         * <li><strong>SECTION</strong>: Section.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        public Builder policyType(String policyType) {
            this.putQueryParameter("PolicyType", policyType);
            this.policyType = policyType;
            return this;
        }

        /**
         * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The name of the associated policy category. This parameter is required when PolicyType is set to STANDARD. Valid values:</p>
         * <ul>
         * <li><strong>AISPM</strong>: AI configuration management (AISPM).</li>
         * <li><strong>RISK</strong>: Security risk.</li>
         * <li><strong>COMPLIANCE</strong>: Compliance risk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AISPM</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public UpdateCheckPolicyRequest build() {
            return new UpdateCheckPolicyRequest(this);
        } 

    } 

}
