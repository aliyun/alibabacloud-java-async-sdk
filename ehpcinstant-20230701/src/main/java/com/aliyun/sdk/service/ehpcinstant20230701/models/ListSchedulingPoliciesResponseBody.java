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
 * {@link ListSchedulingPoliciesResponseBody} extends {@link TeaModel}
 *
 * <p>ListSchedulingPoliciesResponseBody</p>
 */
public class ListSchedulingPoliciesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SchedulingPolicies")
    private java.util.List<SchedulingPolicies> schedulingPolicies;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListSchedulingPoliciesResponseBody(Builder builder) {
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.schedulingPolicies = builder.schedulingPolicies;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSchedulingPoliciesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return schedulingPolicies
     */
    public java.util.List<SchedulingPolicies> getSchedulingPolicies() {
        return this.schedulingPolicies;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private java.util.List<SchedulingPolicies> schedulingPolicies; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListSchedulingPoliciesResponseBody model) {
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.schedulingPolicies = model.schedulingPolicies;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The page size.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>04F0F334-1335-436C-A1D7-6C044FE7****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of scheduling policies.</p>
         */
        public Builder schedulingPolicies(java.util.List<SchedulingPolicies> schedulingPolicies) {
            this.schedulingPolicies = schedulingPolicies;
            return this;
        }

        /**
         * <p>The total number of entries that meet the request conditions. This parameter is optional and is not returned by default.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListSchedulingPoliciesResponseBody build() {
            return new ListSchedulingPoliciesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSchedulingPoliciesResponseBody} extends {@link TeaModel}
     *
     * <p>ListSchedulingPoliciesResponseBody</p>
     */
    public static class SchedulingPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("SchedulingPolicyId")
        private String schedulingPolicyId;

        private SchedulingPolicies(Builder builder) {
            this.createTime = builder.createTime;
            this.name = builder.name;
            this.schedulingPolicyId = builder.schedulingPolicyId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SchedulingPolicies create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return schedulingPolicyId
         */
        public String getSchedulingPolicyId() {
            return this.schedulingPolicyId;
        }

        public static final class Builder {
            private String createTime; 
            private String name; 
            private String schedulingPolicyId; 

            private Builder() {
            } 

            private Builder(SchedulingPolicies model) {
                this.createTime = model.createTime;
                this.name = model.name;
                this.schedulingPolicyId = model.schedulingPolicyId;
            } 

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-06-03 18:27:16</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The name of the scheduling policy.</p>
             * 
             * <strong>example:</strong>
             * <p>policy1</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the scheduling policy.</p>
             * 
             * <strong>example:</strong>
             * <p>policy-xxxx</p>
             */
            public Builder schedulingPolicyId(String schedulingPolicyId) {
                this.schedulingPolicyId = schedulingPolicyId;
                return this;
            }

            public SchedulingPolicies build() {
                return new SchedulingPolicies(this);
            } 

        } 

    }
}
