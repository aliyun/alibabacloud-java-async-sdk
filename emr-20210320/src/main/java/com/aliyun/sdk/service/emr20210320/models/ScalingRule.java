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
 * {@link ScalingRule} extends {@link TeaModel}
 *
 * <p>ScalingRule</p>
 */
public class ScalingRule extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ActivityType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String activityType;

    @com.aliyun.core.annotation.NameInMap("AdjustmentValue")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer adjustmentValue;

    @com.aliyun.core.annotation.NameInMap("MetricsTrigger")
    private MetricsTrigger metricsTrigger;

    @com.aliyun.core.annotation.NameInMap("MinAdjustmentValue")
    private Integer minAdjustmentValue;

    @com.aliyun.core.annotation.NameInMap("RuleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ruleName;

    @com.aliyun.core.annotation.NameInMap("TimeTrigger")
    private TimeTrigger timeTrigger;

    @com.aliyun.core.annotation.NameInMap("TriggerType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String triggerType;

    private ScalingRule(Builder builder) {
        this.activityType = builder.activityType;
        this.adjustmentValue = builder.adjustmentValue;
        this.metricsTrigger = builder.metricsTrigger;
        this.minAdjustmentValue = builder.minAdjustmentValue;
        this.ruleName = builder.ruleName;
        this.timeTrigger = builder.timeTrigger;
        this.triggerType = builder.triggerType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ScalingRule create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return activityType
     */
    public String getActivityType() {
        return this.activityType;
    }

    /**
     * @return adjustmentValue
     */
    public Integer getAdjustmentValue() {
        return this.adjustmentValue;
    }

    /**
     * @return metricsTrigger
     */
    public MetricsTrigger getMetricsTrigger() {
        return this.metricsTrigger;
    }

    /**
     * @return minAdjustmentValue
     */
    public Integer getMinAdjustmentValue() {
        return this.minAdjustmentValue;
    }

    /**
     * @return ruleName
     */
    public String getRuleName() {
        return this.ruleName;
    }

    /**
     * @return timeTrigger
     */
    public TimeTrigger getTimeTrigger() {
        return this.timeTrigger;
    }

    /**
     * @return triggerType
     */
    public String getTriggerType() {
        return this.triggerType;
    }

    public static final class Builder {
        private String activityType; 
        private Integer adjustmentValue; 
        private MetricsTrigger metricsTrigger; 
        private Integer minAdjustmentValue; 
        private String ruleName; 
        private TimeTrigger timeTrigger; 
        private String triggerType; 

        private Builder() {
        } 

        private Builder(ScalingRule model) {
            this.activityType = model.activityType;
            this.adjustmentValue = model.adjustmentValue;
            this.metricsTrigger = model.metricsTrigger;
            this.minAdjustmentValue = model.minAdjustmentValue;
            this.ruleName = model.ruleName;
            this.timeTrigger = model.timeTrigger;
            this.triggerType = model.triggerType;
        } 

        /**
         * <p>The scaling activity type. This parameter is required. Valid values:</p>
         * <ul>
         * <li>SCALE_OUT: scale-out.</li>
         * <li>SCALE_IN: scale-in.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SCALE_IN</p>
         */
        public Builder activityType(String activityType) {
            this.activityType = activityType;
            return this;
        }

        /**
         * <p>The adjustment value. This parameter is required and must be a positive number that represents the number of instances to scale out or scale in.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder adjustmentValue(Integer adjustmentValue) {
            this.adjustmentValue = adjustmentValue;
            return this;
        }

        /**
         * <p>The load-based scaling description.</p>
         * <p>
         */
        public Builder metricsTrigger(MetricsTrigger metricsTrigger) {
            this.metricsTrigger = metricsTrigger;
            return this;
        }

        /**
         * <p>The minimum delivery quantity for scale-out.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder minAdjustmentValue(Integer minAdjustmentValue) {
            this.minAdjustmentValue = minAdjustmentValue;
            return this;
        }

        /**
         * <p>The rule name. This parameter is required and cannot be an empty string.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>scalingByYarnMemory</p>
         */
        public Builder ruleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }

        /**
         * <p>The time-based scaling description.</p>
         * <p>
         */
        public Builder timeTrigger(TimeTrigger timeTrigger) {
            this.timeTrigger = timeTrigger;
            return this;
        }

        /**
         * <p>The scaling rule type. This parameter is required. Valid values:</p>
         * <ul>
         * <li>TIME_TRIGGER: time-based scaling.</li>
         * <li>METRICS_TRIGGER: load-based scaling.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TIME_TRIGGER</p>
         */
        public Builder triggerType(String triggerType) {
            this.triggerType = triggerType;
            return this;
        }

        public ScalingRule build() {
            return new ScalingRule(this);
        } 

    } 

}
