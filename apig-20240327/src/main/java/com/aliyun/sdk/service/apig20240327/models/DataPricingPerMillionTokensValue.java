// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link DataPricingPerMillionTokensValue} extends {@link TeaModel}
 *
 * <p>DataPricingPerMillionTokensValue</p>
 */
public class DataPricingPerMillionTokensValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("input")
    private Double input;

    @com.aliyun.core.annotation.NameInMap("output")
    private Double output;

    @com.aliyun.core.annotation.NameInMap("cachedInput")
    private Double cachedInput;

    private DataPricingPerMillionTokensValue(Builder builder) {
        this.input = builder.input;
        this.output = builder.output;
        this.cachedInput = builder.cachedInput;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataPricingPerMillionTokensValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return input
     */
    public Double getInput() {
        return this.input;
    }

    /**
     * @return output
     */
    public Double getOutput() {
        return this.output;
    }

    /**
     * @return cachedInput
     */
    public Double getCachedInput() {
        return this.cachedInput;
    }

    public static final class Builder {
        private Double input; 
        private Double output; 
        private Double cachedInput; 

        private Builder() {
        } 

        private Builder(DataPricingPerMillionTokensValue model) {
            this.input = model.input;
            this.output = model.output;
            this.cachedInput = model.cachedInput;
        } 

        /**
         * <p>The input (cache miss).</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder input(Double input) {
            this.input = input;
            return this;
        }

        /**
         * <p>The credits unit price per million output tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder output(Double output) {
            this.output = output;
            return this;
        }

        /**
         * <p>The input (cache hit).</p>
         * 
         * <strong>example:</strong>
         * <p>0.5</p>
         */
        public Builder cachedInput(Double cachedInput) {
            this.cachedInput = cachedInput;
            return this;
        }

        public DataPricingPerMillionTokensValue build() {
            return new DataPricingPerMillionTokensValue(this);
        } 

    } 

}
