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
 * {@link DescribeSchedulingPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSchedulingPolicyResponseBody</p>
 */
public class DescribeSchedulingPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AllocationPolicy")
    private String allocationPolicy;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SchedulingPolicyId")
    private String schedulingPolicyId;

    @com.aliyun.core.annotation.NameInMap("TimeOut")
    private Integer timeOut;

    private DescribeSchedulingPolicyResponseBody(Builder builder) {
        this.allocationPolicy = builder.allocationPolicy;
        this.createTime = builder.createTime;
        this.name = builder.name;
        this.requestId = builder.requestId;
        this.schedulingPolicyId = builder.schedulingPolicyId;
        this.timeOut = builder.timeOut;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSchedulingPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allocationPolicy
     */
    public String getAllocationPolicy() {
        return this.allocationPolicy;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return schedulingPolicyId
     */
    public String getSchedulingPolicyId() {
        return this.schedulingPolicyId;
    }

    /**
     * @return timeOut
     */
    public Integer getTimeOut() {
        return this.timeOut;
    }

    public static final class Builder {
        private String allocationPolicy; 
        private String createTime; 
        private String name; 
        private String requestId; 
        private String schedulingPolicyId; 
        private Integer timeOut; 

        private Builder() {
        } 

        private Builder(DescribeSchedulingPolicyResponseBody model) {
            this.allocationPolicy = model.allocationPolicy;
            this.createTime = model.createTime;
            this.name = model.name;
            this.requestId = model.requestId;
            this.schedulingPolicyId = model.schedulingPolicyId;
            this.timeOut = model.timeOut;
        } 

        /**
         * <p>The inventory allocation policy.</p>
         * 
         * <strong>example:</strong>
         * <p>sequential</p>
         */
        public Builder allocationPolicy(String allocationPolicy) {
            this.allocationPolicy = allocationPolicy;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-17 13:38:37</p>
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
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>04F0F334-1335-436C-A1D7-6C044FE73368</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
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

        /**
         * <p>The job queue timeout period, in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder timeOut(Integer timeOut) {
            this.timeOut = timeOut;
            return this;
        }

        public DescribeSchedulingPolicyResponseBody build() {
            return new DescribeSchedulingPolicyResponseBody(this);
        } 

    } 

}
