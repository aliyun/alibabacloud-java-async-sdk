// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ObserveGroupGoldenMetricInstancePoint} extends {@link TeaModel}
 *
 * <p>ObserveGroupGoldenMetricInstancePoint</p>
 */
public class ObserveGroupGoldenMetricInstancePoint extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("time")
    private Long time;

    @com.aliyun.core.annotation.NameInMap("value")
    private Double value;

    private ObserveGroupGoldenMetricInstancePoint(Builder builder) {
        this.time = builder.time;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ObserveGroupGoldenMetricInstancePoint create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return time
     */
    public Long getTime() {
        return this.time;
    }

    /**
     * @return value
     */
    public Double getValue() {
        return this.value;
    }

    public static final class Builder {
        private Long time; 
        private Double value; 

        private Builder() {
        } 

        private Builder(ObserveGroupGoldenMetricInstancePoint model) {
            this.time = model.time;
            this.value = model.value;
        } 

        /**
         * <p>样本 Unix 时间戳，单位为秒。</p>
         */
        public Builder time(Long time) {
            this.time = time;
            return this;
        }

        /**
         * <p>指标样本值。</p>
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        public ObserveGroupGoldenMetricInstancePoint build() {
            return new ObserveGroupGoldenMetricInstancePoint(this);
        } 

    } 

}
