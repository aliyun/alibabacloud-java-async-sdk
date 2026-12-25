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
 * {@link ObserveGroupGoldenMetricInstanceSeries} extends {@link TeaModel}
 *
 * <p>ObserveGroupGoldenMetricInstanceSeries</p>
 */
public class ObserveGroupGoldenMetricInstanceSeries extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("key")
    private String key;

    @com.aliyun.core.annotation.NameInMap("points")
    private java.util.List<ObserveGroupGoldenMetricInstancePoint> points;

    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    private ObserveGroupGoldenMetricInstanceSeries(Builder builder) {
        this.key = builder.key;
        this.points = builder.points;
        this.region = builder.region;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ObserveGroupGoldenMetricInstanceSeries create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return key
     */
    public String getKey() {
        return this.key;
    }

    /**
     * @return points
     */
    public java.util.List<ObserveGroupGoldenMetricInstancePoint> getPoints() {
        return this.points;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    public static final class Builder {
        private String key; 
        private java.util.List<ObserveGroupGoldenMetricInstancePoint> points; 
        private String region; 

        private Builder() {
        } 

        private Builder(ObserveGroupGoldenMetricInstanceSeries model) {
            this.key = model.key;
            this.points = model.points;
            this.region = model.region;
        } 

        /**
         * <p>实体键。</p>
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * <p>实例指标样本。</p>
         */
        public Builder points(java.util.List<ObserveGroupGoldenMetricInstancePoint> points) {
            this.points = points;
            return this;
        }

        /**
         * <p>资源地域。</p>
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public ObserveGroupGoldenMetricInstanceSeries build() {
            return new ObserveGroupGoldenMetricInstanceSeries(this);
        } 

    } 

}
