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
 * {@link ListCheckPoliciesRequest} extends {@link RequestModel}
 *
 * <p>ListCheckPoliciesRequest</p>
 */
public class ListCheckPoliciesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckTypes")
    private java.util.List<String> checkTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DependentPolicyId")
    private Long dependentPolicyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyId")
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

    private ListCheckPoliciesRequest(Builder builder) {
        super(builder);
        this.checkTypes = builder.checkTypes;
        this.currentPage = builder.currentPage;
        this.dependentPolicyId = builder.dependentPolicyId;
        this.lang = builder.lang;
        this.pageSize = builder.pageSize;
        this.policyId = builder.policyId;
        this.policyShowName = builder.policyShowName;
        this.policyType = builder.policyType;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCheckPoliciesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return checkTypes
     */
    public java.util.List<String> getCheckTypes() {
        return this.checkTypes;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return dependentPolicyId
     */
    public Long getDependentPolicyId() {
        return this.dependentPolicyId;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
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

    public static final class Builder extends Request.Builder<ListCheckPoliciesRequest, Builder> {
        private java.util.List<String> checkTypes; 
        private Integer currentPage; 
        private Long dependentPolicyId; 
        private String lang; 
        private Integer pageSize; 
        private Long policyId; 
        private String policyShowName; 
        private String policyType; 
        private Long resourceDirectoryAccountId; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(ListCheckPoliciesRequest request) {
            super(request);
            this.checkTypes = request.checkTypes;
            this.currentPage = request.currentPage;
            this.dependentPolicyId = request.dependentPolicyId;
            this.lang = request.lang;
            this.pageSize = request.pageSize;
            this.policyId = request.policyId;
            this.policyShowName = request.policyShowName;
            this.policyType = request.policyType;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.type = request.type;
        } 

        /**
         * <p>The types of policies to query. By default, both custom and system predefined policies are queried.</p>
         */
        public Builder checkTypes(java.util.List<String> checkTypes) {
            this.putQueryParameter("CheckTypes", checkTypes);
            this.checkTypes = checkTypes;
            return this;
        }

        /**
         * <p>The page number of the page to return. Pages start from page <strong>1</strong>. Default value: <strong>1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The ID of the associated parent policy.
         * The dependency hierarchy from lowest to highest is section &gt; requirement &gt; standard.</p>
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
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The number of check item entries displayed per page during paging in a paged query. Default value: <strong>50</strong>, which indicates that 50 check item entries are displayed per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the added classification setting.</p>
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
         * <p>The name of the added classification setting.</p>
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
         * <p>The policy type of the custom check item rule. Valid values:</p>
         * <ul>
         * <li><strong>STANDARD</strong>: standard.</li>
         * <li><strong>REQUIREMENT</strong>: requirement.</li>
         * <li><strong>SECTION</strong>: section.</li>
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
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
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
         * <li><strong>AISPM</strong>: AI security posture management (AI-SPM).</li>
         * <li><strong>IDENTITY_PERMISSION</strong>: identity and permission management (CIEM).</li>
         * <li><strong>RISK</strong>: security risk.</li>
         * <li><strong>COMPLIANCE</strong>: compliance risk.</li>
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
        public ListCheckPoliciesRequest build() {
            return new ListCheckPoliciesRequest(this);
        } 

    } 

}
