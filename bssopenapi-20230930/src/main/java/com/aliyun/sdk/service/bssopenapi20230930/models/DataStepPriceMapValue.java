// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bssopenapi20230930.models;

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
 * {@link DataStepPriceMapValue} extends {@link TeaModel}
 *
 * <p>DataStepPriceMapValue</p>
 */
public class DataStepPriceMapValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Currency")
    private String currency;

    @com.aliyun.core.annotation.NameInMap("DeductCycleType")
    private String deductCycleType;

    @com.aliyun.core.annotation.NameInMap("LeftClose")
    private Boolean leftClose;

    @com.aliyun.core.annotation.NameInMap("Max")
    private String max;

    @com.aliyun.core.annotation.NameInMap("Min")
    private String min;

    @com.aliyun.core.annotation.NameInMap("PriceValue")
    private String priceValue;

    @com.aliyun.core.annotation.NameInMap("PriceValueType")
    private String priceValueType;

    @com.aliyun.core.annotation.NameInMap("RightClose")
    private Boolean rightClose;

    @com.aliyun.core.annotation.NameInMap("StepPriceValue")
    private String stepPriceValue;

    private DataStepPriceMapValue(Builder builder) {
        this.currency = builder.currency;
        this.deductCycleType = builder.deductCycleType;
        this.leftClose = builder.leftClose;
        this.max = builder.max;
        this.min = builder.min;
        this.priceValue = builder.priceValue;
        this.priceValueType = builder.priceValueType;
        this.rightClose = builder.rightClose;
        this.stepPriceValue = builder.stepPriceValue;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataStepPriceMapValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currency
     */
    public String getCurrency() {
        return this.currency;
    }

    /**
     * @return deductCycleType
     */
    public String getDeductCycleType() {
        return this.deductCycleType;
    }

    /**
     * @return leftClose
     */
    public Boolean getLeftClose() {
        return this.leftClose;
    }

    /**
     * @return max
     */
    public String getMax() {
        return this.max;
    }

    /**
     * @return min
     */
    public String getMin() {
        return this.min;
    }

    /**
     * @return priceValue
     */
    public String getPriceValue() {
        return this.priceValue;
    }

    /**
     * @return priceValueType
     */
    public String getPriceValueType() {
        return this.priceValueType;
    }

    /**
     * @return rightClose
     */
    public Boolean getRightClose() {
        return this.rightClose;
    }

    /**
     * @return stepPriceValue
     */
    public String getStepPriceValue() {
        return this.stepPriceValue;
    }

    public static final class Builder {
        private String currency; 
        private String deductCycleType; 
        private Boolean leftClose; 
        private String max; 
        private String min; 
        private String priceValue; 
        private String priceValueType; 
        private Boolean rightClose; 
        private String stepPriceValue; 

        private Builder() {
        } 

        private Builder(DataStepPriceMapValue model) {
            this.currency = model.currency;
            this.deductCycleType = model.deductCycleType;
            this.leftClose = model.leftClose;
            this.max = model.max;
            this.min = model.min;
            this.priceValue = model.priceValue;
            this.priceValueType = model.priceValueType;
            this.rightClose = model.rightClose;
            this.stepPriceValue = model.stepPriceValue;
        } 

        /**
         * Currency.
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * DeductCycleType.
         */
        public Builder deductCycleType(String deductCycleType) {
            this.deductCycleType = deductCycleType;
            return this;
        }

        /**
         * LeftClose.
         */
        public Builder leftClose(Boolean leftClose) {
            this.leftClose = leftClose;
            return this;
        }

        /**
         * Max.
         */
        public Builder max(String max) {
            this.max = max;
            return this;
        }

        /**
         * Min.
         */
        public Builder min(String min) {
            this.min = min;
            return this;
        }

        /**
         * PriceValue.
         */
        public Builder priceValue(String priceValue) {
            this.priceValue = priceValue;
            return this;
        }

        /**
         * PriceValueType.
         */
        public Builder priceValueType(String priceValueType) {
            this.priceValueType = priceValueType;
            return this;
        }

        /**
         * RightClose.
         */
        public Builder rightClose(Boolean rightClose) {
            this.rightClose = rightClose;
            return this;
        }

        /**
         * StepPriceValue.
         */
        public Builder stepPriceValue(String stepPriceValue) {
            this.stepPriceValue = stepPriceValue;
            return this;
        }

        public DataStepPriceMapValue build() {
            return new DataStepPriceMapValue(this);
        } 

    } 

}
