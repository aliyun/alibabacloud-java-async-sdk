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
 * {@link SpotBidPrice} extends {@link TeaModel}
 *
 * <p>SpotBidPrice</p>
 */
public class SpotBidPrice extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BidPrice")
    private Double bidPrice;

    @com.aliyun.core.annotation.NameInMap("InstanceType")
    private String instanceType;

    private SpotBidPrice(Builder builder) {
        this.bidPrice = builder.bidPrice;
        this.instanceType = builder.instanceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SpotBidPrice create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bidPrice
     */
    public Double getBidPrice() {
        return this.bidPrice;
    }

    /**
     * @return instanceType
     */
    public String getInstanceType() {
        return this.instanceType;
    }

    public static final class Builder {
        private Double bidPrice; 
        private String instanceType; 

        private Builder() {
        } 

        private Builder(SpotBidPrice model) {
            this.bidPrice = model.bidPrice;
            this.instanceType = model.instanceType;
        } 

        /**
         * <p>The maximum hourly bid price for the instance. The value supports up to three decimal places. This parameter takes effect only when the SpotStrategy parameter is set to SpotWithPriceLimit.</p>
         * 
         * <strong>example:</strong>
         * <p>1000.0</p>
         */
        public Builder bidPrice(Double bidPrice) {
            this.bidPrice = bidPrice;
            return this;
        }

        /**
         * <p>The ECS instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.g7.2xlarge</p>
         */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        public SpotBidPrice build() {
            return new SpotBidPrice(this);
        } 

    } 

}
