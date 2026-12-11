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
 * {@link DescribeAuditStoragePriceResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAuditStoragePriceResponseBody</p>
 */
public class DescribeAuditStoragePriceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Billable")
    private Boolean billable;

    @com.aliyun.core.annotation.NameInMap("BillableStorageBytes")
    private Long billableStorageBytes;

    @com.aliyun.core.annotation.NameInMap("Currency")
    private String currency;

    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    private String DBInstanceId;

    @com.aliyun.core.annotation.NameInMap("EstimateHours")
    private Integer estimateHours;

    @com.aliyun.core.annotation.NameInMap("EstimateSource")
    private String estimateSource;

    @com.aliyun.core.annotation.NameInMap("EstimatedCost")
    private String estimatedCost;

    @com.aliyun.core.annotation.NameInMap("EstimatedStorageGB")
    private String estimatedStorageGB;

    @com.aliyun.core.annotation.NameInMap("HourEndUtc")
    private Long hourEndUtc;

    @com.aliyun.core.annotation.NameInMap("HourStartUtc")
    private Long hourStartUtc;

    @com.aliyun.core.annotation.NameInMap("PriceStatus")
    private String priceStatus;

    @com.aliyun.core.annotation.NameInMap("PriceUnit")
    private String priceUnit;

    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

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

    @com.aliyun.core.annotation.NameInMap("UnitPrice")
    private String unitPrice;

    @com.aliyun.core.annotation.NameInMap("UsageStatus")
    private String usageStatus;

    private DescribeAuditStoragePriceResponseBody(Builder builder) {
        this.billable = builder.billable;
        this.billableStorageBytes = builder.billableStorageBytes;
        this.currency = builder.currency;
        this.DBInstanceId = builder.DBInstanceId;
        this.estimateHours = builder.estimateHours;
        this.estimateSource = builder.estimateSource;
        this.estimatedCost = builder.estimatedCost;
        this.estimatedStorageGB = builder.estimatedStorageGB;
        this.hourEndUtc = builder.hourEndUtc;
        this.hourStartUtc = builder.hourStartUtc;
        this.priceStatus = builder.priceStatus;
        this.priceUnit = builder.priceUnit;
        this.regionId = builder.regionId;
        this.requestId = builder.requestId;
        this.sampleFinishedAtUtc = builder.sampleFinishedAtUtc;
        this.sampleStartedAtUtc = builder.sampleStartedAtUtc;
        this.sealedAtUtc = builder.sealedAtUtc;
        this.storageBytes = builder.storageBytes;
        this.unitPrice = builder.unitPrice;
        this.usageStatus = builder.usageStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAuditStoragePriceResponseBody create() {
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
     * @return currency
     */
    public String getCurrency() {
        return this.currency;
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return estimateHours
     */
    public Integer getEstimateHours() {
        return this.estimateHours;
    }

    /**
     * @return estimateSource
     */
    public String getEstimateSource() {
        return this.estimateSource;
    }

    /**
     * @return estimatedCost
     */
    public String getEstimatedCost() {
        return this.estimatedCost;
    }

    /**
     * @return estimatedStorageGB
     */
    public String getEstimatedStorageGB() {
        return this.estimatedStorageGB;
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
     * @return priceStatus
     */
    public String getPriceStatus() {
        return this.priceStatus;
    }

    /**
     * @return priceUnit
     */
    public String getPriceUnit() {
        return this.priceUnit;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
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
     * @return unitPrice
     */
    public String getUnitPrice() {
        return this.unitPrice;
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
        private String currency; 
        private String DBInstanceId; 
        private Integer estimateHours; 
        private String estimateSource; 
        private String estimatedCost; 
        private String estimatedStorageGB; 
        private Long hourEndUtc; 
        private Long hourStartUtc; 
        private String priceStatus; 
        private String priceUnit; 
        private String regionId; 
        private String requestId; 
        private Long sampleFinishedAtUtc; 
        private Long sampleStartedAtUtc; 
        private Long sealedAtUtc; 
        private Long storageBytes; 
        private String unitPrice; 
        private String usageStatus; 

        private Builder() {
        } 

        private Builder(DescribeAuditStoragePriceResponseBody model) {
            this.billable = model.billable;
            this.billableStorageBytes = model.billableStorageBytes;
            this.currency = model.currency;
            this.DBInstanceId = model.DBInstanceId;
            this.estimateHours = model.estimateHours;
            this.estimateSource = model.estimateSource;
            this.estimatedCost = model.estimatedCost;
            this.estimatedStorageGB = model.estimatedStorageGB;
            this.hourEndUtc = model.hourEndUtc;
            this.hourStartUtc = model.hourStartUtc;
            this.priceStatus = model.priceStatus;
            this.priceUnit = model.priceUnit;
            this.regionId = model.regionId;
            this.requestId = model.requestId;
            this.sampleFinishedAtUtc = model.sampleFinishedAtUtc;
            this.sampleStartedAtUtc = model.sampleStartedAtUtc;
            this.sealedAtUtc = model.sealedAtUtc;
            this.storageBytes = model.storageBytes;
            this.unitPrice = model.unitPrice;
            this.usageStatus = model.usageStatus;
        } 

        /**
         * <p>The billing eligibility frozen for the hour to which the sample belongs. This field is returned only when a usage sample exists and does not indicate the current activation status.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder billable(Boolean billable) {
            this.billable = billable;
            return this;
        }

        /**
         * <p>The billable storage bytes in the latest sample. If AssumedStorageGB is not specified, this value is divided by 2^30 to serve as the estimated capacity. This is not a billing amount.</p>
         * 
         * <strong>example:</strong>
         * <p>1073741824</p>
         */
        public Builder billableStorageBytes(Long billableStorageBytes) {
            this.billableStorageBytes = billableStorageBytes;
            return this;
        }

        /**
         * <p>The currency of the catalog price. Valid values: CNY for the Chinese site and USD for the international site. The currency is determined by the site of the calling account and the actual quote, and is not converted based on the browser language.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * <p>The ID of the queried instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-example</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>The estimation duration for this request, in hours. Default value: 24. Valid values: 1 to 8760.</p>
         * 
         * <strong>example:</strong>
         * <p>720</p>
         */
        public Builder estimateHours(Integer estimateHours) {
            this.estimateHours = estimateHours;
            return this;
        }

        /**
         * <p>The source of the estimated capacity. Valid values:</p>
         * <ul>
         * <li>ASSUMED: Uses the AssumedStorageGB value from the request.</li>
         * <li>LATEST_SAMPLE: Uses the latest billable usage sample.</li>
         * <li>NONE: No estimated capacity is available, and the cost is not returned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ASSUMED</p>
         */
        public Builder estimateSource(String estimateSource) {
            this.estimateSource = estimateSource;
            return this;
        }

        /**
         * <p>The linear estimated cost when the capacity remains constant, represented as a decimal string. The value is calculated as EstimatedStorageGB × UnitPrice × EstimateHours, and the currency is specified by Currency. This is not a billed or discounted price. This field is omitted if the price is unavailable or no capacity is available.</p>
         * 
         * <strong>example:</strong>
         * <p>0.27</p>
         */
        public Builder estimatedCost(String estimatedCost) {
            this.estimatedCost = estimatedCost;
            return this;
        }

        /**
         * <p>The capacity used for this estimation, represented as a decimal string, in GB. If EstimateSource is ASSUMED, this is the requested value. If EstimateSource is LATEST_SAMPLE, this is BillableStorageBytes divided by 2^30. This field is omitted if no capacity is available.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        public Builder estimatedStorageGB(String estimatedStorageGB) {
            this.estimatedStorageGB = estimatedStorageGB;
            return this;
        }

        /**
         * <p>The end time of the hour to which the usage belongs. The value is a UTC UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796914800</p>
         */
        public Builder hourEndUtc(Long hourEndUtc) {
            this.hourEndUtc = hourEndUtc;
            return this;
        }

        /**
         * <p>The start time of the hour to which the usage belongs. The value is a UTC UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796911200</p>
         */
        public Builder hourStartUtc(Long hourStartUtc) {
            this.hourStartUtc = hourStartUtc;
            return this;
        }

        /**
         * <p>The price availability status. Valid values:</p>
         * <ul>
         * <li>AVAILABLE: The catalog unit price is retrieved.</li>
         * <li>UNAVAILABLE: The price is temporarily unavailable. When the value is UNAVAILABLE, the Currency, UnitPrice, PriceUnit, and EstimatedCost fields are omitted, and a zero price is not returned. The retrieved usage fields are still retained.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        public Builder priceStatus(String priceStatus) {
            this.priceStatus = priceStatus;
            return this;
        }

        /**
         * <p>The unit of the catalog unit price. Valid values: CNY/(GB<em>hour) and USD/(GB</em>hour). 1 GB = 2^30 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY/(GB*hour)</p>
         */
        public Builder priceUnit(String priceUnit) {
            this.priceUnit = priceUnit;
            return this;
        }

        /**
         * <p>The region where the instance resides. This region is consistent with the RDS endpoint used for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000000</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The actual completion time of the sampling. The value is a UTC UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796915894</p>
         */
        public Builder sampleFinishedAtUtc(Long sampleFinishedAtUtc) {
            this.sampleFinishedAtUtc = sampleFinishedAtUtc;
            return this;
        }

        /**
         * <p>The actual start time of the sampling. The value is a UTC UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796915892</p>
         */
        public Builder sampleStartedAtUtc(Long sampleStartedAtUtc) {
            this.sampleStartedAtUtc = sampleStartedAtUtc;
            return this;
        }

        /**
         * <p>The time when the billing settlement for the hour to which the usage belongs is completed. The value is a UTC UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796915903</p>
         */
        public Builder sealedAtUtc(Long sealedAtUtc) {
            this.sealedAtUtc = sealedAtUtc;
            return this;
        }

        /**
         * <p>The total physical storage bytes of all data files in the latest sample. This field is not returned if no sample is available. This is not a cost value.</p>
         * 
         * <strong>example:</strong>
         * <p>1073741824</p>
         */
        public Builder storageBytes(Long storageBytes) {
            this.storageBytes = storageBytes;
            return this;
        }

        /**
         * <p>The catalog unit price for SQL asset storage, represented as a decimal string. For the unit, see PriceUnit. This is not the discounted transaction price.</p>
         * 
         * <strong>example:</strong>
         * <p>0.00025</p>
         */
        public Builder unitPrice(String unitPrice) {
            this.unitPrice = unitPrice;
            return this;
        }

        /**
         * <p>The usage sample status. Valid values:</p>
         * <ul>
         * <li>PENDING: No sample has been collected. This does not indicate zero usage.</li>
         * <li>CURRENT: The latest sample.</li>
         * <li>STALE: The latest sample has expired.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CURRENT</p>
         */
        public Builder usageStatus(String usageStatus) {
            this.usageStatus = usageStatus;
            return this;
        }

        public DescribeAuditStoragePriceResponseBody build() {
            return new DescribeAuditStoragePriceResponseBody(this);
        } 

    } 

}
