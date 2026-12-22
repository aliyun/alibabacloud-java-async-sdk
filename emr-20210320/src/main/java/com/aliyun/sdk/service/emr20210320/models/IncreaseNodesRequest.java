// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link IncreaseNodesRequest} extends {@link RequestModel}
 *
 * <p>IncreaseNodesRequest</p>
 */
public class IncreaseNodesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplicationConfigs")
    private java.util.List<ApplicationConfig> applicationConfigs;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoPayOrder")
    private Boolean autoPayOrder;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoRenew")
    private Boolean autoRenew;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncreaseNodeCount")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer increaseNodeCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MinIncreaseNodeCount")
    private Integer minIncreaseNodeCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String nodeGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PaymentDuration")
    private Integer paymentDuration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PaymentDurationUnit")
    private String paymentDurationUnit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Promotions")
    private java.util.List<Promotion> promotions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private IncreaseNodesRequest(Builder builder) {
        super(builder);
        this.applicationConfigs = builder.applicationConfigs;
        this.autoPayOrder = builder.autoPayOrder;
        this.autoRenew = builder.autoRenew;
        this.clusterId = builder.clusterId;
        this.increaseNodeCount = builder.increaseNodeCount;
        this.minIncreaseNodeCount = builder.minIncreaseNodeCount;
        this.nodeGroupId = builder.nodeGroupId;
        this.paymentDuration = builder.paymentDuration;
        this.paymentDurationUnit = builder.paymentDurationUnit;
        this.promotions = builder.promotions;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static IncreaseNodesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return applicationConfigs
     */
    public java.util.List<ApplicationConfig> getApplicationConfigs() {
        return this.applicationConfigs;
    }

    /**
     * @return autoPayOrder
     */
    public Boolean getAutoPayOrder() {
        return this.autoPayOrder;
    }

    /**
     * @return autoRenew
     */
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return increaseNodeCount
     */
    public Integer getIncreaseNodeCount() {
        return this.increaseNodeCount;
    }

    /**
     * @return minIncreaseNodeCount
     */
    public Integer getMinIncreaseNodeCount() {
        return this.minIncreaseNodeCount;
    }

    /**
     * @return nodeGroupId
     */
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    /**
     * @return paymentDuration
     */
    public Integer getPaymentDuration() {
        return this.paymentDuration;
    }

    /**
     * @return paymentDurationUnit
     */
    public String getPaymentDurationUnit() {
        return this.paymentDurationUnit;
    }

    /**
     * @return promotions
     */
    public java.util.List<Promotion> getPromotions() {
        return this.promotions;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<IncreaseNodesRequest, Builder> {
        private java.util.List<ApplicationConfig> applicationConfigs; 
        private Boolean autoPayOrder; 
        private Boolean autoRenew; 
        private String clusterId; 
        private Integer increaseNodeCount; 
        private Integer minIncreaseNodeCount; 
        private String nodeGroupId; 
        private Integer paymentDuration; 
        private String paymentDurationUnit; 
        private java.util.List<Promotion> promotions; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(IncreaseNodesRequest request) {
            super(request);
            this.applicationConfigs = request.applicationConfigs;
            this.autoPayOrder = request.autoPayOrder;
            this.autoRenew = request.autoRenew;
            this.clusterId = request.clusterId;
            this.increaseNodeCount = request.increaseNodeCount;
            this.minIncreaseNodeCount = request.minIncreaseNodeCount;
            this.nodeGroupId = request.nodeGroupId;
            this.paymentDuration = request.paymentDuration;
            this.paymentDurationUnit = request.paymentDurationUnit;
            this.promotions = request.promotions;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The application configurations. The value of N (the number of array elements) ranges from 1 to 1000.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;ApplicationName&quot;:&quot;HDFS&quot;,&quot;ConfigFileName&quot;:&quot;hdfs-site.xml&quot;,&quot;ConfigItemKey&quot;:&quot;dfs.namenode.checkpoint.period&quot;,&quot;ConfigItemValue&quot;:&quot;3600s&quot;}]</p>
         */
        public Builder applicationConfigs(java.util.List<ApplicationConfig> applicationConfigs) {
            this.putQueryParameter("ApplicationConfigs", applicationConfigs);
            this.applicationConfigs = applicationConfigs;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic payment for the order involved in this scale-out operation. This parameter takes effect only when the PaymentType parameter of the node group is set to Subscription. Valid values:</p>
         * <ul>
         * <li>true: Enables automatic payment for the order involved in this operation.</li>
         * <li>false: Disables automatic payment for the order involved in this operation.</li>
         * </ul>
         * <p>Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoPayOrder(Boolean autoPayOrder) {
            this.putQueryParameter("AutoPayOrder", autoPayOrder);
            this.autoPayOrder = autoPayOrder;
            return this;
        }

        /**
         * <p>Specifies whether to enable auto-renewal for the nodes added in this scale-out operation. Default value: false. Valid values:</p>
         * <ul>
         * <li>true: Enables auto-renewal.</li>
         * <li>false: Disables auto-renewal.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoRenew(Boolean autoRenew) {
            this.putQueryParameter("AutoRenew", autoRenew);
            this.autoRenew = autoRenew;
            return this;
        }

        /**
         * <p>The cluster ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c-b933c5aac8fe****</p>
         */
        public Builder clusterId(String clusterId) {
            this.putQueryParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The number of nodes. The number of incremental nodes for this scale-out operation. Valid values: 1 to 500.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder increaseNodeCount(Integer increaseNodeCount) {
            this.putQueryParameter("IncreaseNodeCount", increaseNodeCount);
            this.increaseNodeCount = increaseNodeCount;
            return this;
        }

        /**
         * <p>The minimum number of nodes accepted for this scale-out operation. Valid values: 1 to 500.</p>
         * <ul>
         * <li>If this parameter is specified and the ECS inventory is less than the value of IncreaseNodeCount, the scale-out process attempts to create the number of nodes specified by MinIncreaseNodeCount, and the process status is displayed as partially successful PARTIAL_COMPLETED.</li>
         * <li>If this parameter is not specified and the ECS inventory is less than the value of IncreaseNodeCount, the scale-out process fails and the status is displayed as failed FAILED.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder minIncreaseNodeCount(Integer minIncreaseNodeCount) {
            this.putQueryParameter("MinIncreaseNodeCount", minIncreaseNodeCount);
            this.minIncreaseNodeCount = minIncreaseNodeCount;
            return this;
        }

        /**
         * <p>The node group ID. The target node group to scale out.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ng-869471354ecd****</p>
         */
        public Builder nodeGroupId(String nodeGroupId) {
            this.putQueryParameter("NodeGroupId", nodeGroupId);
            this.nodeGroupId = nodeGroupId;
            return this;
        }

        /**
         * <p>The payment duration. When the PaymentDurationUnit parameter is set to Month, valid values are 1, 2, 3, 4, 5, 6, 7, 8, 9, 12, 24, 36, 48, and 60.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder paymentDuration(Integer paymentDuration) {
            this.putQueryParameter("PaymentDuration", paymentDuration);
            this.paymentDuration = paymentDuration;
            return this;
        }

        /**
         * <p>The unit of the payment duration. Valid values:</p>
         * <ul>
         * <li>Month: Month.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Month</p>
         */
        public Builder paymentDurationUnit(String paymentDurationUnit) {
            this.putQueryParameter("PaymentDurationUnit", paymentDurationUnit);
            this.paymentDurationUnit = paymentDurationUnit;
            return this;
        }

        /**
         * <p>The list of coupons.</p>
         */
        public Builder promotions(java.util.List<Promotion> promotions) {
            this.putQueryParameter("Promotions", promotions);
            this.promotions = promotions;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public IncreaseNodesRequest build() {
            return new IncreaseNodesRequest(this);
        } 

    } 

}
