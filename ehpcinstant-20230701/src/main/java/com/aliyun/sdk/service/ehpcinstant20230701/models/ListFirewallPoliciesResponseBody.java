// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ehpcinstant20230701.models;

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
 * {@link ListFirewallPoliciesResponseBody} extends {@link TeaModel}
 *
 * <p>ListFirewallPoliciesResponseBody</p>
 */
public class ListFirewallPoliciesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FirewallPolicies")
    private java.util.List<FirewallPolicies> firewallPolicies;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListFirewallPoliciesResponseBody(Builder builder) {
        this.firewallPolicies = builder.firewallPolicies;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListFirewallPoliciesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return firewallPolicies
     */
    public java.util.List<FirewallPolicies> getFirewallPolicies() {
        return this.firewallPolicies;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<FirewallPolicies> firewallPolicies; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListFirewallPoliciesResponseBody model) {
            this.firewallPolicies = model.firewallPolicies;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The firewall policy array.</p>
         */
        public Builder firewallPolicies(java.util.List<FirewallPolicies> firewallPolicies) {
            this.firewallPolicies = firewallPolicies;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries that meet the query conditions. This parameter is optional and is not returned by default.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListFirewallPoliciesResponseBody build() {
            return new ListFirewallPoliciesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListFirewallPoliciesResponseBody} extends {@link TeaModel}
     *
     * <p>ListFirewallPoliciesResponseBody</p>
     */
    public static class FirewallPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("FirewallPolicyId")
        private String firewallPolicyId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        private FirewallPolicies(Builder builder) {
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.firewallPolicyId = builder.firewallPolicyId;
            this.name = builder.name;
            this.status = builder.status;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FirewallPolicies create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return firewallPolicyId
         */
        public String getFirewallPolicyId() {
            return this.firewallPolicyId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String createTime; 
            private String description; 
            private String firewallPolicyId; 
            private String name; 
            private String status; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(FirewallPolicies model) {
                this.createTime = model.createTime;
                this.description = model.description;
                this.firewallPolicyId = model.firewallPolicyId;
                this.name = model.name;
                this.status = model.status;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The time when the firewall policy was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-25 16:25:31</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the firewall policy.</p>
             * 
             * <strong>example:</strong>
             * <p>firewall1</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the firewall policy.</p>
             * 
             * <strong>example:</strong>
             * <p>fw-xxx</p>
             */
            public Builder firewallPolicyId(String firewallPolicyId) {
                this.firewallPolicyId = firewallPolicyId;
                return this;
            }

            /**
             * <p>The firewall policy name.</p>
             * 
             * <strong>example:</strong>
             * <p>firewall1</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The status of the firewall policy.</p>
             * 
             * <strong>example:</strong>
             * <p>Available</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The time when the firewall policy was updated.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-25 16:25:31</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public FirewallPolicies build() {
                return new FirewallPolicies(this);
            } 

        } 

    }
}
