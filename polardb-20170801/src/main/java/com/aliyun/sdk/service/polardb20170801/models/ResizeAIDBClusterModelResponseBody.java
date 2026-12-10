// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link ResizeAIDBClusterModelResponseBody} extends {@link TeaModel}
 *
 * <p>ResizeAIDBClusterModelResponseBody</p>
 */
public class ResizeAIDBClusterModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CurrentCapacity")
    private Long currentCapacity;

    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    private String DBClusterId;

    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.NameInMap("PlannedCapacity")
    private Long plannedCapacity;

    @com.aliyun.core.annotation.NameInMap("PoolHitCapacity")
    private Long poolHitCapacity;

    @com.aliyun.core.annotation.NameInMap("PoolHitRatio")
    private Double poolHitRatio;

    @com.aliyun.core.annotation.NameInMap("PricingPreview")
    private PricingPreview pricingPreview;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RequiredDelta")
    private Long requiredDelta;

    @com.aliyun.core.annotation.NameInMap("TargetCapacity")
    private Long targetCapacity;

    private ResizeAIDBClusterModelResponseBody(Builder builder) {
        this.currentCapacity = builder.currentCapacity;
        this.DBClusterId = builder.DBClusterId;
        this.dryRun = builder.dryRun;
        this.plannedCapacity = builder.plannedCapacity;
        this.poolHitCapacity = builder.poolHitCapacity;
        this.poolHitRatio = builder.poolHitRatio;
        this.pricingPreview = builder.pricingPreview;
        this.requestId = builder.requestId;
        this.requiredDelta = builder.requiredDelta;
        this.targetCapacity = builder.targetCapacity;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ResizeAIDBClusterModelResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currentCapacity
     */
    public Long getCurrentCapacity() {
        return this.currentCapacity;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return plannedCapacity
     */
    public Long getPlannedCapacity() {
        return this.plannedCapacity;
    }

    /**
     * @return poolHitCapacity
     */
    public Long getPoolHitCapacity() {
        return this.poolHitCapacity;
    }

    /**
     * @return poolHitRatio
     */
    public Double getPoolHitRatio() {
        return this.poolHitRatio;
    }

    /**
     * @return pricingPreview
     */
    public PricingPreview getPricingPreview() {
        return this.pricingPreview;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return requiredDelta
     */
    public Long getRequiredDelta() {
        return this.requiredDelta;
    }

    /**
     * @return targetCapacity
     */
    public Long getTargetCapacity() {
        return this.targetCapacity;
    }

    public static final class Builder {
        private Long currentCapacity; 
        private String DBClusterId; 
        private Boolean dryRun; 
        private Long plannedCapacity; 
        private Long poolHitCapacity; 
        private Double poolHitRatio; 
        private PricingPreview pricingPreview; 
        private String requestId; 
        private Long requiredDelta; 
        private Long targetCapacity; 

        private Builder() {
        } 

        private Builder(ResizeAIDBClusterModelResponseBody model) {
            this.currentCapacity = model.currentCapacity;
            this.DBClusterId = model.DBClusterId;
            this.dryRun = model.dryRun;
            this.plannedCapacity = model.plannedCapacity;
            this.poolHitCapacity = model.poolHitCapacity;
            this.poolHitRatio = model.poolHitRatio;
            this.pricingPreview = model.pricingPreview;
            this.requestId = model.requestId;
            this.requiredDelta = model.requiredDelta;
            this.targetCapacity = model.targetCapacity;
        } 

        /**
         * <p>The current measured capacity of the instance. This parameter is returned only when DryRun is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>8000</p>
         */
        public Builder currentCapacity(Long currentCapacity) {
            this.currentCapacity = currentCapacity;
            return this;
        }

        /**
         * <p>The ID of the PolarDB AI 3.0 logical instance.</p>
         * 
         * <strong>example:</strong>
         * <p>pm-2ze4x2mwo81knj08a</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>Indicates whether the current request performs a capacity trial run only.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The total planned capacity. This parameter may be returned for both trial runs and formal submissions. A null value indicates that planning is unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>12500</p>
         */
        public Builder plannedCapacity(Long plannedCapacity) {
            this.plannedCapacity = plannedCapacity;
            return this;
        }

        /**
         * <p>The capacity that can be directly borrowed from the resource pool without reshaping. This parameter is returned only when DryRun is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>3000</p>
         */
        public Builder poolHitCapacity(Long poolHitCapacity) {
            this.poolHitCapacity = poolHitCapacity;
            return this;
        }

        /**
         * <p>The direct hit ratio of the resource pool. Valid values: 0 to 1. This parameter is returned only when DryRun is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>0.75</p>
         */
        public Builder poolHitRatio(Double poolHitRatio) {
            this.poolHitRatio = poolHitRatio;
            return this;
        }

        /**
         * <p>The monthly pricing preview for the current and planned capacities. This parameter is returned only when DryRun is set to true and a reliable quote is available.</p>
         */
        public Builder pricingPreview(PricingPreview pricingPreview) {
            this.pricingPreview = pricingPreview;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3AA6E0E4-1234-5678-90AB-1234567890AB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The positive difference between the target capacity and the current capacity. This parameter is returned only when DryRun is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>4000</p>
         */
        public Builder requiredDelta(Long requiredDelta) {
            this.requiredDelta = requiredDelta;
            return this;
        }

        /**
         * <p>The target total capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>12000</p>
         */
        public Builder targetCapacity(Long targetCapacity) {
            this.targetCapacity = targetCapacity;
            return this;
        }

        public ResizeAIDBClusterModelResponseBody build() {
            return new ResizeAIDBClusterModelResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ResizeAIDBClusterModelResponseBody} extends {@link TeaModel}
     *
     * <p>ResizeAIDBClusterModelResponseBody</p>
     */
    public static class PricingPreview extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("CurrentPrice")
        private String currentPrice;

        @com.aliyun.core.annotation.NameInMap("PlannedPrice")
        private String plannedPrice;

        @com.aliyun.core.annotation.NameInMap("PricingCycle")
        private String pricingCycle;

        private PricingPreview(Builder builder) {
            this.currency = builder.currency;
            this.currentPrice = builder.currentPrice;
            this.plannedPrice = builder.plannedPrice;
            this.pricingCycle = builder.pricingCycle;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PricingPreview create() {
            return builder().build();
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return currentPrice
         */
        public String getCurrentPrice() {
            return this.currentPrice;
        }

        /**
         * @return plannedPrice
         */
        public String getPlannedPrice() {
            return this.plannedPrice;
        }

        /**
         * @return pricingCycle
         */
        public String getPricingCycle() {
            return this.pricingCycle;
        }

        public static final class Builder {
            private String currency; 
            private String currentPrice; 
            private String plannedPrice; 
            private String pricingCycle; 

            private Builder() {
            } 

            private Builder(PricingPreview model) {
                this.currency = model.currency;
                this.currentPrice = model.currentPrice;
                this.plannedPrice = model.plannedPrice;
                this.pricingCycle = model.pricingCycle;
            } 

            /**
             * <p>The currency of the quote.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY</p>
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * <p>The discounted monthly price for the current capacity, in CNY.</p>
             * 
             * <strong>example:</strong>
             * <p>20700.00</p>
             */
            public Builder currentPrice(String currentPrice) {
                this.currentPrice = currentPrice;
                return this;
            }

            /**
             * <p>The discounted monthly price for the planned capacity, in CNY.</p>
             * 
             * <strong>example:</strong>
             * <p>20700.00</p>
             */
            public Builder plannedPrice(String plannedPrice) {
                this.plannedPrice = plannedPrice;
                return this;
            }

            /**
             * <p>The pricing cycle.</p>
             * 
             * <strong>example:</strong>
             * <p>month</p>
             */
            public Builder pricingCycle(String pricingCycle) {
                this.pricingCycle = pricingCycle;
                return this;
            }

            public PricingPreview build() {
                return new PricingPreview(this);
            } 

        } 

    }
}
