// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribeCloudGtmSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCloudGtmSummaryResponseBody</p>
 */
public class DescribeCloudGtmSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("InstanceTotalCount")
    private Integer instanceTotalCount;

    @com.aliyun.core.annotation.NameInMap("MonitorTaskTotalCount")
    private Integer monitorTaskTotalCount;

    @com.aliyun.core.annotation.NameInMap("MonitorTaskTotalQuota")
    private Integer monitorTaskTotalQuota;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeCloudGtmSummaryResponseBody(Builder builder) {
        this.instanceTotalCount = builder.instanceTotalCount;
        this.monitorTaskTotalCount = builder.monitorTaskTotalCount;
        this.monitorTaskTotalQuota = builder.monitorTaskTotalQuota;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCloudGtmSummaryResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceTotalCount
     */
    public Integer getInstanceTotalCount() {
        return this.instanceTotalCount;
    }

    /**
     * @return monitorTaskTotalCount
     */
    public Integer getMonitorTaskTotalCount() {
        return this.monitorTaskTotalCount;
    }

    /**
     * @return monitorTaskTotalQuota
     */
    public Integer getMonitorTaskTotalQuota() {
        return this.monitorTaskTotalQuota;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Integer instanceTotalCount; 
        private Integer monitorTaskTotalCount; 
        private Integer monitorTaskTotalQuota; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeCloudGtmSummaryResponseBody model) {
            this.instanceTotalCount = model.instanceTotalCount;
            this.monitorTaskTotalCount = model.monitorTaskTotalCount;
            this.monitorTaskTotalQuota = model.monitorTaskTotalQuota;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The total number of instances under the current account.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder instanceTotalCount(Integer instanceTotalCount) {
            this.instanceTotalCount = instanceTotalCount;
            return this;
        }

        /**
         * <p>The total number of monitoring tasks configured by the user.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder monitorTaskTotalCount(Integer monitorTaskTotalCount) {
            this.monitorTaskTotalCount = monitorTaskTotalCount;
            return this;
        }

        /**
         * <p>The quota for the number of monitoring tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        public Builder monitorTaskTotalQuota(Integer monitorTaskTotalQuota) {
            this.monitorTaskTotalQuota = monitorTaskTotalQuota;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>199C3699-9A7B-41A1-BB5A-F1E862D3CB38</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeCloudGtmSummaryResponseBody build() {
            return new DescribeCloudGtmSummaryResponseBody(this);
        } 

    } 

}
