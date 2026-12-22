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
 * {@link CostOptimizedConfig} extends {@link TeaModel}
 *
 * <p>CostOptimizedConfig</p>
 */
public class CostOptimizedConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("OnDemandBaseCapacity")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer onDemandBaseCapacity;

    @com.aliyun.core.annotation.NameInMap("OnDemandPercentageAboveBaseCapacity")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer onDemandPercentageAboveBaseCapacity;

    @com.aliyun.core.annotation.NameInMap("SpotInstancePools")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer spotInstancePools;

    private CostOptimizedConfig(Builder builder) {
        this.onDemandBaseCapacity = builder.onDemandBaseCapacity;
        this.onDemandPercentageAboveBaseCapacity = builder.onDemandPercentageAboveBaseCapacity;
        this.spotInstancePools = builder.spotInstancePools;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CostOptimizedConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return onDemandBaseCapacity
     */
    public Integer getOnDemandBaseCapacity() {
        return this.onDemandBaseCapacity;
    }

    /**
     * @return onDemandPercentageAboveBaseCapacity
     */
    public Integer getOnDemandPercentageAboveBaseCapacity() {
        return this.onDemandPercentageAboveBaseCapacity;
    }

    /**
     * @return spotInstancePools
     */
    public Integer getSpotInstancePools() {
        return this.spotInstancePools;
    }

    public static final class Builder {
        private Integer onDemandBaseCapacity; 
        private Integer onDemandPercentageAboveBaseCapacity; 
        private Integer spotInstancePools; 

        private Builder() {
        } 

        private Builder(CostOptimizedConfig model) {
            this.onDemandBaseCapacity = model.onDemandBaseCapacity;
            this.onDemandPercentageAboveBaseCapacity = model.onDemandPercentageAboveBaseCapacity;
            this.spotInstancePools = model.spotInstancePools;
        } 

        /**
         * <p>The minimum number of pay-as-you-go instances required by the node group. Valid values: 0 to 1000. When the number of pay-as-you-go instances is less than this value, pay-as-you-go instances are prioritized.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder onDemandBaseCapacity(Integer onDemandBaseCapacity) {
            this.onDemandBaseCapacity = onDemandBaseCapacity;
            return this;
        }

        /**
         * <p>The percentage of pay-as-you-go instances among the excess instances after the node group meets the minimum pay-as-you-go instance requirement specified by OnDemandBaseCapacity. Valid values: 0 to 100.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder onDemandPercentageAboveBaseCapacity(Integer onDemandPercentageAboveBaseCapacity) {
            this.onDemandPercentageAboveBaseCapacity = onDemandPercentageAboveBaseCapacity;
            return this;
        }

        /**
         * <p>The number of available instance types. The scaling group evenly creates spot instances across multiple instance types with the lowest cost. Valid values: 0 to 10.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder spotInstancePools(Integer spotInstancePools) {
            this.spotInstancePools = spotInstancePools;
            return this;
        }

        public CostOptimizedConfig build() {
            return new CostOptimizedConfig(this);
        } 

    } 

}
