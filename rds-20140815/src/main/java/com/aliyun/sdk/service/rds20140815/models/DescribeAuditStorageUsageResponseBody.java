// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link DescribeAuditStorageUsageResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAuditStorageUsageResponseBody</p>
 */
public class DescribeAuditStorageUsageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Billable")
    private Boolean billable;

    @com.aliyun.core.annotation.NameInMap("BillableStorageBytes")
    private Long billableStorageBytes;

    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    private String DBInstanceId;

    @com.aliyun.core.annotation.NameInMap("HourEndUtc")
    private Long hourEndUtc;

    @com.aliyun.core.annotation.NameInMap("HourStartUtc")
    private Long hourStartUtc;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SampleFinishedAtUtc")
    private Long sampleFinishedAtUtc;

    @com.aliyun.core.annotation.NameInMap("SampleStartedAtUtc")
    private Long sampleStartedAtUtc;

    @com.aliyun.core.annotation.NameInMap("SealedAtUtc")
    private Long sealedAtUtc;

    @com.aliyun.core.annotation.NameInMap("StorageBytes")
    private Long storageBytes;

    @com.aliyun.core.annotation.NameInMap("UsageStatus")
    private String usageStatus;

    private DescribeAuditStorageUsageResponseBody(Builder builder) {
        this.billable = builder.billable;
        this.billableStorageBytes = builder.billableStorageBytes;
        this.DBInstanceId = builder.DBInstanceId;
        this.hourEndUtc = builder.hourEndUtc;
        this.hourStartUtc = builder.hourStartUtc;
        this.requestId = builder.requestId;
        this.sampleFinishedAtUtc = builder.sampleFinishedAtUtc;
        this.sampleStartedAtUtc = builder.sampleStartedAtUtc;
        this.sealedAtUtc = builder.sealedAtUtc;
        this.storageBytes = builder.storageBytes;
        this.usageStatus = builder.usageStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAuditStorageUsageResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return billable
     */
    public Boolean getBillable() {
        return this.billable;
    }

    /**
     * @return billableStorageBytes
     */
    public Long getBillableStorageBytes() {
        return this.billableStorageBytes;
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return hourEndUtc
     */
    public Long getHourEndUtc() {
        return this.hourEndUtc;
    }

    /**
     * @return hourStartUtc
     */
    public Long getHourStartUtc() {
        return this.hourStartUtc;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return sampleFinishedAtUtc
     */
    public Long getSampleFinishedAtUtc() {
        return this.sampleFinishedAtUtc;
    }

    /**
     * @return sampleStartedAtUtc
     */
    public Long getSampleStartedAtUtc() {
        return this.sampleStartedAtUtc;
    }

    /**
     * @return sealedAtUtc
     */
    public Long getSealedAtUtc() {
        return this.sealedAtUtc;
    }

    /**
     * @return storageBytes
     */
    public Long getStorageBytes() {
        return this.storageBytes;
    }

    /**
     * @return usageStatus
     */
    public String getUsageStatus() {
        return this.usageStatus;
    }

    public static final class Builder {
        private Boolean billable; 
        private Long billableStorageBytes; 
        private String DBInstanceId; 
        private Long hourEndUtc; 
        private Long hourStartUtc; 
        private String requestId; 
        private Long sampleFinishedAtUtc; 
        private Long sampleStartedAtUtc; 
        private Long sealedAtUtc; 
        private Long storageBytes; 
        private String usageStatus; 

        private Builder() {
        } 

        private Builder(DescribeAuditStorageUsageResponseBody model) {
            this.billable = model.billable;
            this.billableStorageBytes = model.billableStorageBytes;
            this.DBInstanceId = model.DBInstanceId;
            this.hourEndUtc = model.hourEndUtc;
            this.hourStartUtc = model.hourStartUtc;
            this.requestId = model.requestId;
            this.sampleFinishedAtUtc = model.sampleFinishedAtUtc;
            this.sampleStartedAtUtc = model.sampleStartedAtUtc;
            this.sealedAtUtc = model.sealedAtUtc;
            this.storageBytes = model.storageBytes;
            this.usageStatus = model.usageStatus;
        } 

        /**
         * <p>The billing eligibility frozen for the hour.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder billable(Boolean billable) {
            this.billable = billable;
            return this;
        }

        /**
         * <p>The most recently sampled billable bytes. This value is not the billed amount.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder billableStorageBytes(Long billableStorageBytes) {
            this.billableStorageBytes = billableStorageBytes;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-example</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>The end time of the attributed hour in UNIX seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder hourEndUtc(Long hourEndUtc) {
            this.hourEndUtc = hourEndUtc;
            return this;
        }

        /**
         * <p>The start time of the attributed hour in UNIX seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder hourStartUtc(Long hourStartUtc) {
            this.hourStartUtc = hourStartUtc;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000000</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The actual end time of the sampling in UNIX seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sampleFinishedAtUtc(Long sampleFinishedAtUtc) {
            this.sampleFinishedAtUtc = sampleFinishedAtUtc;
            return this;
        }

        /**
         * <p>The actual start time of the sampling in UNIX seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sampleStartedAtUtc(Long sampleStartedAtUtc) {
            this.sampleStartedAtUtc = sampleStartedAtUtc;
            return this;
        }

        /**
         * <p>The account sealing time in UNIX seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sealedAtUtc(Long sealedAtUtc) {
            this.sealedAtUtc = sealedAtUtc;
            return this;
        }

        /**
         * <p>The total physical bytes of data. This field is empty when data collection is pending.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder storageBytes(Long storageBytes) {
            this.storageBytes = storageBytes;
            return this;
        }

        /**
         * <p>PENDING/CURRENT/STALE</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder usageStatus(String usageStatus) {
            this.usageStatus = usageStatus;
            return this;
        }

        public DescribeAuditStorageUsageResponseBody build() {
            return new DescribeAuditStorageUsageResponseBody(this);
        } 

    } 

}
