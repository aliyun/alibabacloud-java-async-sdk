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
 * {@link DescribeAuditStoragePriceRequest} extends {@link RequestModel}
 *
 * <p>DescribeAuditStoragePriceRequest</p>
 */
public class DescribeAuditStoragePriceRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssumedStorageGB")
    @com.aliyun.core.annotation.Validation(maximum = 1000000000)
    private Float assumedStorageGB;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CommodityCode")
    private String commodityCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EstimateHours")
    @com.aliyun.core.annotation.Validation(maximum = 8760, minimum = 1)
    private Integer estimateHours;

    private DescribeAuditStoragePriceRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.assumedStorageGB = builder.assumedStorageGB;
        this.commodityCode = builder.commodityCode;
        this.DBInstanceId = builder.DBInstanceId;
        this.estimateHours = builder.estimateHours;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAuditStoragePriceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return assumedStorageGB
     */
    public Float getAssumedStorageGB() {
        return this.assumedStorageGB;
    }

    /**
     * @return commodityCode
     */
    public String getCommodityCode() {
        return this.commodityCode;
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

    public static final class Builder extends Request.Builder<DescribeAuditStoragePriceRequest, Builder> {
        private String regionId; 
        private Float assumedStorageGB; 
        private String commodityCode; 
        private String DBInstanceId; 
        private Integer estimateHours; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAuditStoragePriceRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.assumedStorageGB = request.assumedStorageGB;
            this.commodityCode = request.commodityCode;
            this.DBInstanceId = request.DBInstanceId;
            this.estimateHours = request.estimateHours;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The assumed storage capacity used for estimation, in GB. 1 GB equals 2^30 bytes. Valid values: 0 to 1000000000, with up to 9 decimal places. If this parameter is not specified, the latest billable usage sample is used. If no sample is available, no estimated amount is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        public Builder assumedStorageGB(Float assumedStorageGB) {
            this.putQueryParameter("AssumedStorageGB", assumedStorageGB);
            this.assumedStorageGB = assumedStorageGB;
            return this;
        }

        /**
         * <p>The commodity code of the ApsaraDB RDS instance to be purchased. This parameter and DBInstanceId are mutually exclusive. For the China site, supported values include rds, bards, rords, rds_rordspre_public_cn, and rds_serverless_public_cn. For the international site, the corresponding _intl commodities are supported. Use the actual commodity from the buy page. The account site is determined by the gateway identity.</p>
         * 
         * <strong>example:</strong>
         * <p>bards</p>
         */
        public Builder commodityCode(String commodityCode) {
            this.putQueryParameter("CommodityCode", commodityCode);
            this.commodityCode = commodityCode;
            return this;
        }

        /**
         * <p>The ID of the instance. The instance must be an ApsaraDB RDS for MySQL instance that is owned by or authorized for the current caller. The region is determined by the access domain name. Example: rm-example.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-example</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>The estimation duration, in hours. Valid values: 1 to 8760. Default value: 24. This parameter specifies the estimation interval assuming constant capacity, not the actual billing cycle.</p>
         * 
         * <strong>example:</strong>
         * <p>720</p>
         */
        public Builder estimateHours(Integer estimateHours) {
            this.putQueryParameter("EstimateHours", estimateHours);
            this.estimateHours = estimateHours;
            return this;
        }

        @Override
        public DescribeAuditStoragePriceRequest build() {
            return new DescribeAuditStoragePriceRequest(this);
        } 

    } 

}
