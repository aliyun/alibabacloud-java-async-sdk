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
 * {@link ListCheckPoliciesResponseBody} extends {@link TeaModel}
 *
 * <p>ListCheckPoliciesResponseBody</p>
 */
public class ListCheckPoliciesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("Policies")
    private java.util.List<Policies> policies;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListCheckPoliciesResponseBody(Builder builder) {
        this.pageInfo = builder.pageInfo;
        this.policies = builder.policies;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCheckPoliciesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    /**
     * @return policies
     */
    public java.util.List<Policies> getPolicies() {
        return this.policies;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private PageInfo pageInfo; 
        private java.util.List<Policies> policies; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListCheckPoliciesResponseBody model) {
            this.pageInfo = model.pageInfo;
            this.policies = model.policies;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The pagination information of the query result.</p>
         */
        public Builder pageInfo(PageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }

        /**
         * <p>The list of policies.</p>
         */
        public Builder policies(java.util.List<Policies> policies) {
            this.policies = policies;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>ADE57832-9666-511C-9A80-B87DE2E8****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListCheckPoliciesResponseBody build() {
            return new ListCheckPoliciesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListCheckPoliciesResponseBody} extends {@link TeaModel}
     *
     * <p>ListCheckPoliciesResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private String count;

        @com.aliyun.core.annotation.NameInMap("CurrentPage")
        private Integer currentPage;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageInfo(Builder builder) {
            this.count = builder.count;
            this.currentPage = builder.currentPage;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public String getCount() {
            return this.count;
        }

        /**
         * @return currentPage
         */
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private String count; 
            private Integer currentPage; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.count = model.count;
                this.currentPage = model.currentPage;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of data entries displayed on the current page during paging in a paged query.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder count(String count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The maximum number of data entries displayed per page during paging in a paged query.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of policies returned.</p>
             * 
             * <strong>example:</strong>
             * <p>69</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCheckPoliciesResponseBody} extends {@link TeaModel}
     *
     * <p>ListCheckPoliciesResponseBody</p>
     */
    public static class Policies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CheckType")
        private String checkType;

        @com.aliyun.core.annotation.NameInMap("DependentPolicyId")
        private Long dependentPolicyId;

        @com.aliyun.core.annotation.NameInMap("PolicyId")
        private Long policyId;

        @com.aliyun.core.annotation.NameInMap("PolicyShowName")
        private String policyShowName;

        @com.aliyun.core.annotation.NameInMap("PolicyType")
        private String policyType;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Policies(Builder builder) {
            this.checkType = builder.checkType;
            this.dependentPolicyId = builder.dependentPolicyId;
            this.policyId = builder.policyId;
            this.policyShowName = builder.policyShowName;
            this.policyType = builder.policyType;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Policies create() {
            return builder().build();
        }

        /**
         * @return checkType
         */
        public String getCheckType() {
            return this.checkType;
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
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String checkType; 
            private Long dependentPolicyId; 
            private Long policyId; 
            private String policyShowName; 
            private String policyType; 
            private String type; 

            private Builder() {
            } 

            private Builder(Policies model) {
                this.checkType = model.checkType;
                this.dependentPolicyId = model.dependentPolicyId;
                this.policyId = model.policyId;
                this.policyShowName = model.policyShowName;
                this.policyType = model.policyType;
                this.type = model.type;
            } 

            /**
             * <p>The source type of the Threat Detection Service check item. Valid values:</p>
             * <ul>
             * <li><strong>CUSTOM</strong>: user-defined.</li>
             * <li><strong>SYSTEM</strong>: predefined by Threat Detection Service.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CUSTOM</p>
             */
            public Builder checkType(String checkType) {
                this.checkType = checkType;
                return this;
            }

            /**
             * <p>The ID of the associated parent policy.
             * The dependency hierarchy from lowest to highest is section &gt; requirement &gt; standard.</p>
             * 
             * <strong>example:</strong>
             * <p>100000000002</p>
             */
            public Builder dependentPolicyId(Long dependentPolicyId) {
                this.dependentPolicyId = dependentPolicyId;
                return this;
            }

            /**
             * <p>The ID of the policy.</p>
             * 
             * <strong>example:</strong>
             * <p>100000000001</p>
             */
            public Builder policyId(Long policyId) {
                this.policyId = policyId;
                return this;
            }

            /**
             * <p>The name of the custom policy.</p>
             * 
             * <strong>example:</strong>
             * <p>testPolicyName</p>
             */
            public Builder policyShowName(String policyShowName) {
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
             * 
             * <strong>example:</strong>
             * <p>STANDARD</p>
             */
            public Builder policyType(String policyType) {
                this.policyType = policyType;
                return this;
            }

            /**
             * <p>The name of the associated policy category. This parameter is required when PolicyType is set to STANDARD. Valid values:</p>
             * <ul>
             * <li><strong>AISPM</strong>: AI security posture management (AI-SPM).</li>
             * <li><strong>KISPM</strong>: Kubernetes security posture management (KSPM).</li>
             * <li><strong>IDENTITY_PERMISSION</strong>: identity and permission management (CIEM).</li>
             * <li><strong>RISK</strong>: security risk.</li>
             * <li><strong>COMPLIANCE</strong>: compliance risk.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AISPM</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Policies build() {
                return new Policies(this);
            } 

        } 

    }
}
