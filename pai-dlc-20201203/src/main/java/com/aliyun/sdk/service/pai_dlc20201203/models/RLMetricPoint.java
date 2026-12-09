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
 * {@link RLMetricPoint} extends {@link TeaModel}
 *
 * <p>RLMetricPoint</p>
 */
public class RLMetricPoint extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("GmtTime")
    private String gmtTime;

    @com.aliyun.core.annotation.NameInMap("SampleCount")
    private Long sampleCount;

    @com.aliyun.core.annotation.NameInMap("StartStep")
    private Long startStep;

    @com.aliyun.core.annotation.NameInMap("Step")
    private Long step;

    @com.aliyun.core.annotation.NameInMap("Value")
    private Double value;

    private RLMetricPoint(Builder builder) {
        this.gmtTime = builder.gmtTime;
        this.sampleCount = builder.sampleCount;
        this.startStep = builder.startStep;
        this.step = builder.step;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RLMetricPoint create() {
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
     * @return sampleCount
     */
    public Long getSampleCount() {
        return this.sampleCount;
    }

    /**
     * @return startStep
     */
    public Long getStartStep() {
        return this.startStep;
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
        private Long sampleCount; 
        private Long startStep; 
        private Long step; 
        private Double value; 

        private Builder() {
        } 

        private Builder(RLMetricPoint model) {
            this.gmtTime = model.gmtTime;
            this.sampleCount = model.sampleCount;
            this.startStep = model.startStep;
            this.step = model.step;
            this.value = model.value;
        } 

        /**
         * <p>The source event time in UTC RFC3339 format with second precision. Aggregation buckets use the time of the last valid source point, which does not indicate when the extreme value occurred.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-10T06:00:00Z</p>
         */
        public Builder gmtTime(String gmtTime) {
            this.gmtTime = gmtTime;
            return this;
        }

        /**
         * <p>The number of valid source points after deduplication and the exclusion of non-finite values. The value is a positive integer. This field is returned only for aggregation buckets.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder sampleCount(Long sampleCount) {
            this.sampleCount = sampleCount;
            return this;
        }

        /**
         * <p>The minimum step of valid points within the bucket, inclusive. This field is returned only for aggregation buckets.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder startStep(Long startStep) {
            this.startStep = startStep;
            return this;
        }

        /**
         * <p>The non-negative framework step, where 0 is valid. Aggregation buckets use the step of the last valid source point.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder step(Long step) {
            this.step = step;
            return this;
        }

        /**
         * <p>The raw finite value or bucket aggregation result. Non-finite points are omitted, and missing intervals are not padded with points or filled with zeros.</p>
         * 
         * <strong>example:</strong>
         * <p>0.012</p>
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        public RLMetricPoint build() {
            return new RLMetricPoint(this);
        } 

    } 

}
