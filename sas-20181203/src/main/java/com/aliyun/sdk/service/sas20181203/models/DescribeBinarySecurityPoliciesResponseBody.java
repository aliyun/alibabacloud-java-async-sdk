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
 * {@link DescribeBinarySecurityPoliciesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeBinarySecurityPoliciesResponseBody</p>
 */
public class DescribeBinarySecurityPoliciesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BinarySecurityPolicies")
    private java.util.List<BinarySecurityPolicies> binarySecurityPolicies;

    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeBinarySecurityPoliciesResponseBody(Builder builder) {
        this.binarySecurityPolicies = builder.binarySecurityPolicies;
        this.pageInfo = builder.pageInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeBinarySecurityPoliciesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return binarySecurityPolicies
     */
    public java.util.List<BinarySecurityPolicies> getBinarySecurityPolicies() {
        return this.binarySecurityPolicies;
    }

    /**
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<BinarySecurityPolicies> binarySecurityPolicies; 
        private PageInfo pageInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeBinarySecurityPoliciesResponseBody model) {
            this.binarySecurityPolicies = model.binarySecurityPolicies;
            this.pageInfo = model.pageInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The security policy information.</p>
         */
        public Builder binarySecurityPolicies(java.util.List<BinarySecurityPolicies> binarySecurityPolicies) {
            this.binarySecurityPolicies = binarySecurityPolicies;
            return this;
        }

        /**
         * <p>The pagination information.</p>
         */
        public Builder pageInfo(PageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }

        /**
         * <p>The unique request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1EE7B150-D67E-53FD-A52D-3E8E669A****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeBinarySecurityPoliciesResponseBody build() {
            return new DescribeBinarySecurityPoliciesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeBinarySecurityPoliciesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeBinarySecurityPoliciesResponseBody</p>
     */
    public static class Clusters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClusterId")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("Namespaces")
        private java.util.List<String> namespaces;

        private Clusters(Builder builder) {
            this.clusterId = builder.clusterId;
            this.namespaces = builder.namespaces;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Clusters create() {
            return builder().build();
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        /**
         * @return namespaces
         */
        public java.util.List<String> getNamespaces() {
            return this.namespaces;
        }

        public static final class Builder {
            private String clusterId; 
            private java.util.List<String> namespaces; 

            private Builder() {
            } 

            private Builder(Clusters model) {
                this.clusterId = model.clusterId;
                this.namespaces = model.namespaces;
            } 

            /**
             * <p>The cluster ID.</p>
             * 
             * <strong>example:</strong>
             * <p>c316702acdf5f45e1a9dc7fc52f21****</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * <p>The namespaces.</p>
             */
            public Builder namespaces(java.util.List<String> namespaces) {
                this.namespaces = namespaces;
                return this;
            }

            public Clusters build() {
                return new Clusters(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeBinarySecurityPoliciesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeBinarySecurityPoliciesResponseBody</p>
     */
    public static class BinarySecurityPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Clusters")
        private java.util.List<Clusters> clusters;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Policy")
        private java.util.Map<String, ?> policy;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private BinarySecurityPolicies(Builder builder) {
            this.clusters = builder.clusters;
            this.name = builder.name;
            this.policy = builder.policy;
            this.remark = builder.remark;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BinarySecurityPolicies create() {
            return builder().build();
        }

        /**
         * @return clusters
         */
        public java.util.List<Clusters> getClusters() {
            return this.clusters;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return policy
         */
        public java.util.Map<String, ?> getPolicy() {
            return this.policy;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private java.util.List<Clusters> clusters; 
            private String name; 
            private java.util.Map<String, ?> policy; 
            private String remark; 
            private String status; 

            private Builder() {
            } 

            private Builder(BinarySecurityPolicies model) {
                this.clusters = model.clusters;
                this.name = model.name;
                this.policy = model.policy;
                this.remark = model.remark;
                this.status = model.status;
            } 

            /**
             * <p>The cluster information.</p>
             */
            public Builder clusters(java.util.List<Clusters> clusters) {
                this.clusters = clusters;
                return this;
            }

            /**
             * <p>The policy name.</p>
             * 
             * <strong>example:</strong>
             * <p>logtail</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The policy content in JSON format. Valid keys:</p>
             * <ul>
             * <li><strong>policyMode</strong>: the policy type. Default value: requireAttestor.</li>
             * <li><strong>requiredAttestors</strong>: the required attestors.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>{&quot;PolicyMode&quot;:&quot;requireAttestor&quot;,&quot;RequiredAttestors&quot;:[&quot;test-xcs-04-11-hhht&quot;]}</p>
             */
            public Builder policy(java.util.Map<String, ?> policy) {
                this.policy = policy;
                return this;
            }

            /**
             * <p>The remark.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The policy status. Valid values:</p>
             * <ul>
             * <li><strong>enabled</strong>: Enabled.</li>
             * <li><strong>disabled</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public BinarySecurityPolicies build() {
                return new BinarySecurityPolicies(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeBinarySecurityPoliciesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeBinarySecurityPoliciesResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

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
        public Integer getCount() {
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
            private Integer count; 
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
             * <p>The total number of entries returned in a paging query.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The page number of the current page returned in a paging query.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The maximum number of entries per page returned in a paging query.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries returned in a paging query.</p>
             * 
             * <strong>example:</strong>
             * <p>218</p>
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
}
