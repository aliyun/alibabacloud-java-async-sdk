// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DescribeSiteMonitorExecutionPackageRequest} extends {@link RequestModel}
 *
 * <p>DescribeSiteMonitorExecutionPackageRequest</p>
 */
public class DescribeSiteMonitorExecutionPackageRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProbeIp")
    private String probeIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TransactionId")
    private String transactionId;

    private DescribeSiteMonitorExecutionPackageRequest(Builder builder) {
        super(builder);
        this.endTime = builder.endTime;
        this.probeIp = builder.probeIp;
        this.startTime = builder.startTime;
        this.taskId = builder.taskId;
        this.transactionId = builder.transactionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSiteMonitorExecutionPackageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return probeIp
     */
    public String getProbeIp() {
        return this.probeIp;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return transactionId
     */
    public String getTransactionId() {
        return this.transactionId;
    }

    public static final class Builder extends Request.Builder<DescribeSiteMonitorExecutionPackageRequest, Builder> {
        private Long endTime; 
        private String probeIp; 
        private Long startTime; 
        private String taskId; 
        private String transactionId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSiteMonitorExecutionPackageRequest request) {
            super(request);
            this.endTime = request.endTime;
            this.probeIp = request.probeIp;
            this.startTime = request.startTime;
            this.taskId = request.taskId;
            this.transactionId = request.transactionId;
        } 

        /**
         * <p>The end time of the query interval, specified as a UNIX timestamp in milliseconds. If either StartTime or EndTime is not specified, the data from the last 10 minutes is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>1798011060000</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The source IP address of the detection point used for the task execution.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.24</p>
         */
        public Builder probeIp(String probeIp) {
            this.putQueryParameter("ProbeIp", probeIp);
            this.probeIp = probeIp;
            return this;
        }

        /**
         * <p>The start time of the query interval, specified as a UNIX timestamp in milliseconds. If either StartTime or EndTime is not specified, the data from the last 10 minutes is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>1798011000000</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The ID of the site monitoring task to query.</p>
         * 
         * <strong>example:</strong>
         * <p>6f79d2a1-4b5c-48e2-9d13-0ac57f6b802e</p>
         */
        public Builder taskId(String taskId) {
            this.putQueryParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The transaction ID of a single execution of the site monitoring task.</p>
         * 
         * <strong>example:</strong>
         * <p>b2464c8e-91de-4a20-8f37-6c28e0a5791b</p>
         */
        public Builder transactionId(String transactionId) {
            this.putQueryParameter("TransactionId", transactionId);
            this.transactionId = transactionId;
            return this;
        }

        @Override
        public DescribeSiteMonitorExecutionPackageRequest build() {
            return new DescribeSiteMonitorExecutionPackageRequest(this);
        } 

    } 

}
