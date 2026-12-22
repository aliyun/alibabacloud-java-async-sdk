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
 * {@link AutoScalingConstraints} extends {@link TeaModel}
 *
 * <p>AutoScalingConstraints</p>
 */
public class AutoScalingConstraints extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AutoScalingMetricUnits")
    private java.util.List<MetricUnitValue> autoScalingMetricUnits;

    @com.aliyun.core.annotation.NameInMap("DefaultMetricTriggeredRules")
    private java.util.List<ScalingRule> defaultMetricTriggeredRules;

    @com.aliyun.core.annotation.NameInMap("MaxAdjustmentValue")
    private Integer maxAdjustmentValue;

    @com.aliyun.core.annotation.NameInMap("MaxByLoadRuleCount")
    private Integer maxByLoadRuleCount;

    @com.aliyun.core.annotation.NameInMap("MaxByTimeRuleCount")
    private Integer maxByTimeRuleCount;

    @com.aliyun.core.annotation.NameInMap("SupportMetricTags")
    private java.util.List<SupportMetricTags> supportMetricTags;

    @com.aliyun.core.annotation.NameInMap("SupportMetrics")
    private java.util.List<String> supportMetrics;

    @com.aliyun.core.annotation.NameInMap("SupportRuleTypes")
    private java.util.List<String> supportRuleTypes;

    private AutoScalingConstraints(Builder builder) {
        this.autoScalingMetricUnits = builder.autoScalingMetricUnits;
        this.defaultMetricTriggeredRules = builder.defaultMetricTriggeredRules;
        this.maxAdjustmentValue = builder.maxAdjustmentValue;
        this.maxByLoadRuleCount = builder.maxByLoadRuleCount;
        this.maxByTimeRuleCount = builder.maxByTimeRuleCount;
        this.supportMetricTags = builder.supportMetricTags;
        this.supportMetrics = builder.supportMetrics;
        this.supportRuleTypes = builder.supportRuleTypes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AutoScalingConstraints create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoScalingMetricUnits
     */
    public java.util.List<MetricUnitValue> getAutoScalingMetricUnits() {
        return this.autoScalingMetricUnits;
    }

    /**
     * @return defaultMetricTriggeredRules
     */
    public java.util.List<ScalingRule> getDefaultMetricTriggeredRules() {
        return this.defaultMetricTriggeredRules;
    }

    /**
     * @return maxAdjustmentValue
     */
    public Integer getMaxAdjustmentValue() {
        return this.maxAdjustmentValue;
    }

    /**
     * @return maxByLoadRuleCount
     */
    public Integer getMaxByLoadRuleCount() {
        return this.maxByLoadRuleCount;
    }

    /**
     * @return maxByTimeRuleCount
     */
    public Integer getMaxByTimeRuleCount() {
        return this.maxByTimeRuleCount;
    }

    /**
     * @return supportMetricTags
     */
    public java.util.List<SupportMetricTags> getSupportMetricTags() {
        return this.supportMetricTags;
    }

    /**
     * @return supportMetrics
     */
    public java.util.List<String> getSupportMetrics() {
        return this.supportMetrics;
    }

    /**
     * @return supportRuleTypes
     */
    public java.util.List<String> getSupportRuleTypes() {
        return this.supportRuleTypes;
    }

    public static final class Builder {
        private java.util.List<MetricUnitValue> autoScalingMetricUnits; 
        private java.util.List<ScalingRule> defaultMetricTriggeredRules; 
        private Integer maxAdjustmentValue; 
        private Integer maxByLoadRuleCount; 
        private Integer maxByTimeRuleCount; 
        private java.util.List<SupportMetricTags> supportMetricTags; 
        private java.util.List<String> supportMetrics; 
        private java.util.List<String> supportRuleTypes; 

        private Builder() {
        } 

        private Builder(AutoScalingConstraints model) {
            this.autoScalingMetricUnits = model.autoScalingMetricUnits;
            this.defaultMetricTriggeredRules = model.defaultMetricTriggeredRules;
            this.maxAdjustmentValue = model.maxAdjustmentValue;
            this.maxByLoadRuleCount = model.maxByLoadRuleCount;
            this.maxByTimeRuleCount = model.maxByTimeRuleCount;
            this.supportMetricTags = model.supportMetricTags;
            this.supportMetrics = model.supportMetrics;
            this.supportRuleTypes = model.supportRuleTypes;
        } 

        /**
         * <p>The load-based scaling metric unit descriptions.</p>
         */
        public Builder autoScalingMetricUnits(java.util.List<MetricUnitValue> autoScalingMetricUnits) {
            this.autoScalingMetricUnits = autoScalingMetricUnits;
            return this;
        }

        /**
         * <p>The list of default load-based elastic scaling rules.</p>
         */
        public Builder defaultMetricTriggeredRules(java.util.List<ScalingRule> defaultMetricTriggeredRules) {
            this.defaultMetricTriggeredRules = defaultMetricTriggeredRules;
            return this;
        }

        /**
         * <p>The maximum number of nodes adjusted per scaling activity.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder maxAdjustmentValue(Integer maxAdjustmentValue) {
            this.maxAdjustmentValue = maxAdjustmentValue;
            return this;
        }

        /**
         * <p>The maximum number of load-based rules.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxByLoadRuleCount(Integer maxByLoadRuleCount) {
            this.maxByLoadRuleCount = maxByLoadRuleCount;
            return this;
        }

        /**
         * <p>The maximum number of time-based rules.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxByTimeRuleCount(Integer maxByTimeRuleCount) {
            this.maxByTimeRuleCount = maxByTimeRuleCount;
            return this;
        }

        /**
         * <p>The list of supported load-based elastic scaling metric tags.</p>
         */
        public Builder supportMetricTags(java.util.List<SupportMetricTags> supportMetricTags) {
            this.supportMetricTags = supportMetricTags;
            return this;
        }

        /**
         * <p>The list of supported load-based elastic scaling metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;YarnRootAvailableMemoryUsage&quot;,&quot;YarnRootAvailableVcores&quot;]</p>
         */
        public Builder supportMetrics(java.util.List<String> supportMetrics) {
            this.supportMetrics = supportMetrics;
            return this;
        }

        /**
         * <p>The supported elastic scaling rule types.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;TIME_TRIGGER&quot;,&quot;METRICS_TRIGGER&quot;]</p>
         */
        public Builder supportRuleTypes(java.util.List<String> supportRuleTypes) {
            this.supportRuleTypes = supportRuleTypes;
            return this;
        }

        public AutoScalingConstraints build() {
            return new AutoScalingConstraints(this);
        } 

    } 

    /**
     * 
     * {@link AutoScalingConstraints} extends {@link TeaModel}
     *
     * <p>AutoScalingConstraints</p>
     */
    public static class SupportMetricTags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MetricName")
        private String metricName;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<Tag> tags;

        private SupportMetricTags(Builder builder) {
            this.metricName = builder.metricName;
            this.tags = builder.tags;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SupportMetricTags create() {
            return builder().build();
        }

        /**
         * @return metricName
         */
        public String getMetricName() {
            return this.metricName;
        }

        /**
         * @return tags
         */
        public java.util.List<Tag> getTags() {
            return this.tags;
        }

        public static final class Builder {
            private String metricName; 
            private java.util.List<Tag> tags; 

            private Builder() {
            } 

            private Builder(SupportMetricTags model) {
                this.metricName = model.metricName;
                this.tags = model.tags;
            } 

            /**
             * <p>The metric name.</p>
             * 
             * <strong>example:</strong>
             * <p>YarnRootAvailableMemoryUsage</p>
             */
            public Builder metricName(String metricName) {
                this.metricName = metricName;
                return this;
            }

            /**
             * <p>The metric tag.</p>
             */
            public Builder tags(java.util.List<Tag> tags) {
                this.tags = tags;
                return this;
            }

            public SupportMetricTags build() {
                return new SupportMetricTags(this);
            } 

        } 

    }
}
