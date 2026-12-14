// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dds20151201.models;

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
 * {@link TransformDBInstanceToEcsRequest} extends {@link RequestModel}
 *
 * <p>TransformDBInstanceToEcsRequest</p>
 */
public class TransformDBInstanceToEcsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoPay")
    private Boolean autoPay;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CouponNo")
    private String couponNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceStorageType")
    private String DBInstanceStorageType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EffectiveTime")
    private String effectiveTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderType")
    private String orderType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Storage")
    private Integer storage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetClass")
    @com.aliyun.core.annotation.Validation(required = true)
    private String targetClass;

    private TransformDBInstanceToEcsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.autoPay = builder.autoPay;
        this.couponNo = builder.couponNo;
        this.DBInstanceId = builder.DBInstanceId;
        this.DBInstanceStorageType = builder.DBInstanceStorageType;
        this.effectiveTime = builder.effectiveTime;
        this.orderType = builder.orderType;
        this.storage = builder.storage;
        this.targetClass = builder.targetClass;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TransformDBInstanceToEcsRequest create() {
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
     * @return autoPay
     */
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    /**
     * @return couponNo
     */
    public String getCouponNo() {
        return this.couponNo;
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return DBInstanceStorageType
     */
    public String getDBInstanceStorageType() {
        return this.DBInstanceStorageType;
    }

    /**
     * @return effectiveTime
     */
    public String getEffectiveTime() {
        return this.effectiveTime;
    }

    /**
     * @return orderType
     */
    public String getOrderType() {
        return this.orderType;
    }

    /**
     * @return storage
     */
    public Integer getStorage() {
        return this.storage;
    }

    /**
     * @return targetClass
     */
    public String getTargetClass() {
        return this.targetClass;
    }

    public static final class Builder extends Request.Builder<TransformDBInstanceToEcsRequest, Builder> {
        private String regionId; 
        private Boolean autoPay; 
        private String couponNo; 
        private String DBInstanceId; 
        private String DBInstanceStorageType; 
        private String effectiveTime; 
        private String orderType; 
        private Integer storage; 
        private String targetClass; 

        private Builder() {
            super();
        } 

        private Builder(TransformDBInstanceToEcsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.autoPay = request.autoPay;
            this.couponNo = request.couponNo;
            this.DBInstanceId = request.DBInstanceId;
            this.DBInstanceStorageType = request.DBInstanceStorageType;
            this.effectiveTime = request.effectiveTime;
            this.orderType = request.orderType;
            this.storage = request.storage;
            this.targetClass = request.targetClass;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic payment for the order. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Enables automatic payment for the order.</li>
         * <li><strong>false</strong>: Requires manual payment for the order.</li>
         * </ul>
         * <blockquote>
         * <p>Default value: <strong>true</strong>.</p>
         * </blockquote>
         * <blockquote>
         * <p>The migration order for a pay-as-you-go instance is a zero-amount order and automatic payment is always applied. This parameter does not take effect.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoPay(Boolean autoPay) {
            this.putQueryParameter("AutoPay", autoPay);
            this.autoPay = autoPay;
            return this;
        }

        /**
         * <p>Specifies whether to use a coupon. Valid values:</p>
         * <ul>
         * <li><strong>default</strong>: The default coupon.</li>
         * <li><strong>youhuiquan_promotion_option_id_for_blank</strong>: No coupon is used.</li>
         * <li>Other values: A custom coupon.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>youhuiquan_promotion_option_id_for_blank</p>
         */
        public Builder couponNo(String couponNo) {
            this.putQueryParameter("CouponNo", couponNo);
            this.couponNo = couponNo;
            return this;
        }

        /**
         * <p>The ID of the local disk instance to be migrated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dds-2zeb2d64cb46xxxx</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>The target cloud disk storage type after migration. Valid values: <strong>cloud_essd1</strong> and <strong>cloud_auto</strong>.</p>
         * <blockquote>
         * <p>If this parameter is not specified, the system automatically selects a value. If instance storage capacity of the original instance is less than 40 GB, the default value is <strong>cloud_essd1</strong>. Otherwise, the default value is <strong>cloud_auto</strong>. If <strong>cloud_auto</strong> is selected, instance storage capacity must be at least 40 GB.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cloud_auto</p>
         */
        public Builder DBInstanceStorageType(String DBInstanceStorageType) {
            this.putQueryParameter("DBInstanceStorageType", DBInstanceStorageType);
            this.DBInstanceStorageType = DBInstanceStorageType;
            return this;
        }

        /**
         * <p>The effective period of the configuration change. Valid values:</p>
         * <ul>
         * <li><strong>Immediately</strong>: Default value. Takes effect immediately.</li>
         * <li><strong>MaintainTime</strong>: Takes effect during the maintenance window of the instance.</li>
         * <li><strong>TimePoint</strong>: Takes effect at a specified point in time.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Immediately</p>
         */
        public Builder effectiveTime(String effectiveTime) {
            this.putQueryParameter("EffectiveTime", effectiveTime);
            this.effectiveTime = effectiveTime;
            return this;
        }

        /**
         * <p>The type of the configuration change. Valid values:</p>
         * <ul>
         * <li><strong>UPGRADE</strong>: Upgrades the configuration.</li>
         * <li><strong>DOWNGRADE</strong>: Downgrades the configuration.</li>
         * </ul>
         * <blockquote>
         * <p>Only pay-as-you-go instances are supported.</p>
         * </blockquote>
         * <blockquote>
         * <p>Default value: <strong>UPGRADE</strong>. Cross-architecture migration is processed as an upgrade. Set this parameter to UPGRADE.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>UPGRADE</p>
         */
        public Builder orderType(String orderType) {
            this.putQueryParameter("OrderType", orderType);
            this.orderType = orderType;
            return this;
        }

        /**
         * <p>Instance storage capacity of the replica set. Unit: GB.</p>
         * <blockquote>
         * <p>If this parameter is not specified, instance storage capacity of the original instance remains unchanged. The specified value cannot be less than instance storage capacity of the original instance because downgrades are not supported. If the target storage type is <strong>cloud_auto</strong>, instance storage capacity must be at least 40 GB.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder storage(Integer storage) {
            this.putQueryParameter("Storage", storage);
            this.storage = storage;
            return this;
        }

        /**
         * <p>The target instance type for the cloud disk instance after migration. This parameter is required. The value must be a replica set instance type supported by the cloud disk architecture.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mdb.shard.2x.2xlarge.d</p>
         */
        public Builder targetClass(String targetClass) {
            this.putQueryParameter("TargetClass", targetClass);
            this.targetClass = targetClass;
            return this;
        }

        @Override
        public TransformDBInstanceToEcsRequest build() {
            return new TransformDBInstanceToEcsRequest(this);
        } 

    } 

}
