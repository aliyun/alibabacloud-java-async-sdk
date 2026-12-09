// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link RLMetricScalar} extends {@link TeaModel}
 *
 * <p>RLMetricScalar</p>
 */
public class RLMetricScalar extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("GmtTime")
    private String gmtTime;

    @com.aliyun.core.annotation.NameInMap("MetricName")
    private String metricName;

    @com.aliyun.core.annotation.NameInMap("Step")
    private Long step;

    @com.aliyun.core.annotation.NameInMap("Value")
    private Double value;

    private RLMetricScalar(Builder builder) {
        this.gmtTime = builder.gmtTime;
        this.metricName = builder.metricName;
        this.step = builder.step;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RLMetricScalar create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return gmtTime
     */
    public String getGmtTime() {
        return this.gmtTime;
    }

    /**
     * @return metricName
     */
    public String getMetricName() {
        return this.metricName;
    }

    /**
     * @return step
     */
    public Long getStep() {
        return this.step;
    }

    /**
     * @return value
     */
    public Double getValue() {
        return this.value;
    }

    public static final class Builder {
        private String gmtTime; 
        private String metricName; 
        private Long step; 
        private Double value; 

        private Builder() {
        } 

        private Builder(RLMetricScalar model) {
            this.gmtTime = model.gmtTime;
            this.metricName = model.metricName;
            this.step = model.step;
            this.value = model.value;
        } 

        /**
         * <p>The source event time of this scalar in UTC RFC3339 format with second precision.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-10T06:00:00Z</p>
         */
        public Builder gmtTime(String gmtTime) {
            this.gmtTime = gmtTime;
            return this;
        }

        /**
         * <p>The exact and case-sensitive native metric key.</p>
         * 
         * <strong>example:</strong>
         * <p>actor/ppo_kl</p>
         */
        public Builder metricName(String metricName) {
            this.metricName = metricName;
            return this;
        }

        /**
         * <p>The highest observed step for this metric within the effective log window, where 0 is valid. Steps for sparse metrics may vary.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder step(Long step) {
            this.step = step;
            return this;
        }

        /**
         * <p>The latest observed value. Null or non-finite values are null, without falling back to earlier finite values or defaulting to 0. The status is Available for complete reads, and a null value itself does not generate a reason code. The status remains Partial when the query is restricted or the record is corrupted.</p>
         * 
         * <strong>example:</strong>
         * <p>0.012</p>
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        public RLMetricScalar build() {
            return new RLMetricScalar(this);
        } 

    } 

}
