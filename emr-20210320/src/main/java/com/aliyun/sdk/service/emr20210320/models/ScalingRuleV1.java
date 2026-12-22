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
 * {@link ScalingRuleV1} extends {@link TeaModel}
 *
 * <p>ScalingRuleV1</p>
 */
public class ScalingRuleV1 extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AdjustmentType")
    private String adjustmentType;

    @com.aliyun.core.annotation.NameInMap("AdjustmentValue")
    private Integer adjustmentValue;

    @com.aliyun.core.annotation.NameInMap("CoolDownTime")
    private Integer coolDownTime;

    @com.aliyun.core.annotation.NameInMap("RuleName")
    private String ruleName;

    @com.aliyun.core.annotation.NameInMap("RuleParam")
    private RuleParam ruleParam;

    @com.aliyun.core.annotation.NameInMap("RuleType")
    private String ruleType;

    @com.aliyun.core.annotation.NameInMap("ScalingConfigBizId")
    private String scalingConfigBizId;

    private ScalingRuleV1(Builder builder) {
        this.adjustmentType = builder.adjustmentType;
        this.adjustmentValue = builder.adjustmentValue;
        this.coolDownTime = builder.coolDownTime;
        this.ruleName = builder.ruleName;
        this.ruleParam = builder.ruleParam;
        this.ruleType = builder.ruleType;
        this.scalingConfigBizId = builder.scalingConfigBizId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ScalingRuleV1 create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return adjustmentType
     */
    public String getAdjustmentType() {
        return this.adjustmentType;
    }

    /**
     * @return adjustmentValue
     */
    public Integer getAdjustmentValue() {
        return this.adjustmentValue;
    }

    /**
     * @return coolDownTime
     */
    public Integer getCoolDownTime() {
        return this.coolDownTime;
    }

    /**
     * @return ruleName
     */
    public String getRuleName() {
        return this.ruleName;
    }

    /**
     * @return ruleParam
     */
    public RuleParam getRuleParam() {
        return this.ruleParam;
    }

    /**
     * @return ruleType
     */
    public String getRuleType() {
        return this.ruleType;
    }

    /**
     * @return scalingConfigBizId
     */
    public String getScalingConfigBizId() {
        return this.scalingConfigBizId;
    }

    public static final class Builder {
        private String adjustmentType; 
        private Integer adjustmentValue; 
        private Integer coolDownTime; 
        private String ruleName; 
        private RuleParam ruleParam; 
        private String ruleType; 
        private String scalingConfigBizId; 

        private Builder() {
        } 

        private Builder(ScalingRuleV1 model) {
            this.adjustmentType = model.adjustmentType;
            this.adjustmentValue = model.adjustmentValue;
            this.coolDownTime = model.coolDownTime;
            this.ruleName = model.ruleName;
            this.ruleParam = model.ruleParam;
            this.ruleType = model.ruleType;
            this.scalingConfigBizId = model.scalingConfigBizId;
        } 

        /**
         * <p>The adjustment type.</p>
         * 
         * <strong>example:</strong>
         * <p>QUANTITY_CHANGE_IN_CAPACITY</p>
         */
        public Builder adjustmentType(String adjustmentType) {
            this.adjustmentType = adjustmentType;
            return this;
        }

        /**
         * <p>The adjustment value. A positive value indicates scale-out, and a negative value indicates scale-in.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder adjustmentValue(Integer adjustmentValue) {
            this.adjustmentValue = adjustmentValue;
            return this;
        }

        /**
         * <p>The cooldown time in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder coolDownTime(Integer coolDownTime) {
            this.coolDownTime = coolDownTime;
            return this;
        }

        /**
         * <p>The rule name.</p>
         * 
         * <strong>example:</strong>
         * <p>tule1</p>
         */
        public Builder ruleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }

        /**
         * <p>The rule parameters.</p>
         */
        public Builder ruleParam(RuleParam ruleParam) {
            this.ruleParam = ruleParam;
            return this;
        }

        /**
         * <p>The rule type.</p>
         * 
         * <strong>example:</strong>
         * <p>BY_LOAD</p>
         */
        public Builder ruleType(String ruleType) {
            this.ruleType = ruleType;
            return this;
        }

        /**
         * <p>The ID of the elastic scaling rule configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>SCB-DCD96BCCFED1****</p>
         */
        public Builder scalingConfigBizId(String scalingConfigBizId) {
            this.scalingConfigBizId = scalingConfigBizId;
            return this;
        }

        public ScalingRuleV1 build() {
            return new ScalingRuleV1(this);
        } 

    } 

    /**
     * 
     * {@link ScalingRuleV1} extends {@link TeaModel}
     *
     * <p>ScalingRuleV1</p>
     */
    public static class RuleParam extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ComparisonOperator")
        private String comparisonOperator;

        @com.aliyun.core.annotation.NameInMap("EvaluationCount")
        private Integer evaluationCount;

        @com.aliyun.core.annotation.NameInMap("LaunchExpirationTime")
        private Integer launchExpirationTime;

        @com.aliyun.core.annotation.NameInMap("LaunchTime")
        private String launchTime;

        @com.aliyun.core.annotation.NameInMap("MetricName")
        private String metricName;

        @com.aliyun.core.annotation.NameInMap("Period")
        private Integer period;

        @com.aliyun.core.annotation.NameInMap("RecurrenceEndTime")
        private String recurrenceEndTime;

        @com.aliyun.core.annotation.NameInMap("RecurrenceType")
        private String recurrenceType;

        @com.aliyun.core.annotation.NameInMap("RecurrenceValue")
        private String recurrenceValue;

        @com.aliyun.core.annotation.NameInMap("Statistics")
        private String statistics;

        @com.aliyun.core.annotation.NameInMap("Threshold")
        private Integer threshold;

        private RuleParam(Builder builder) {
            this.comparisonOperator = builder.comparisonOperator;
            this.evaluationCount = builder.evaluationCount;
            this.launchExpirationTime = builder.launchExpirationTime;
            this.launchTime = builder.launchTime;
            this.metricName = builder.metricName;
            this.period = builder.period;
            this.recurrenceEndTime = builder.recurrenceEndTime;
            this.recurrenceType = builder.recurrenceType;
            this.recurrenceValue = builder.recurrenceValue;
            this.statistics = builder.statistics;
            this.threshold = builder.threshold;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RuleParam create() {
            return builder().build();
        }

        /**
         * @return comparisonOperator
         */
        public String getComparisonOperator() {
            return this.comparisonOperator;
        }

        /**
         * @return evaluationCount
         */
        public Integer getEvaluationCount() {
            return this.evaluationCount;
        }

        /**
         * @return launchExpirationTime
         */
        public Integer getLaunchExpirationTime() {
            return this.launchExpirationTime;
        }

        /**
         * @return launchTime
         */
        public String getLaunchTime() {
            return this.launchTime;
        }

        /**
         * @return metricName
         */
        public String getMetricName() {
            return this.metricName;
        }

        /**
         * @return period
         */
        public Integer getPeriod() {
            return this.period;
        }

        /**
         * @return recurrenceEndTime
         */
        public String getRecurrenceEndTime() {
            return this.recurrenceEndTime;
        }

        /**
         * @return recurrenceType
         */
        public String getRecurrenceType() {
            return this.recurrenceType;
        }

        /**
         * @return recurrenceValue
         */
        public String getRecurrenceValue() {
            return this.recurrenceValue;
        }

        /**
         * @return statistics
         */
        public String getStatistics() {
            return this.statistics;
        }

        /**
         * @return threshold
         */
        public Integer getThreshold() {
            return this.threshold;
        }

        public static final class Builder {
            private String comparisonOperator; 
            private Integer evaluationCount; 
            private Integer launchExpirationTime; 
            private String launchTime; 
            private String metricName; 
            private Integer period; 
            private String recurrenceEndTime; 
            private String recurrenceType; 
            private String recurrenceValue; 
            private String statistics; 
            private Integer threshold; 

            private Builder() {
            } 

            private Builder(RuleParam model) {
                this.comparisonOperator = model.comparisonOperator;
                this.evaluationCount = model.evaluationCount;
                this.launchExpirationTime = model.launchExpirationTime;
                this.launchTime = model.launchTime;
                this.metricName = model.metricName;
                this.period = model.period;
                this.recurrenceEndTime = model.recurrenceEndTime;
                this.recurrenceType = model.recurrenceType;
                this.recurrenceValue = model.recurrenceValue;
                this.statistics = model.statistics;
                this.threshold = model.threshold;
            } 

            /**
             * <p>[Load trigger parameter] The comparison operator.</p>
             * 
             * <strong>example:</strong>
             * <blockquote>
             * </blockquote>
             */
            public Builder comparisonOperator(String comparisonOperator) {
                this.comparisonOperator = comparisonOperator;
                return this;
            }

            /**
             * <p>[Load trigger parameter] The evaluation count.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder evaluationCount(Integer evaluationCount) {
                this.evaluationCount = evaluationCount;
                return this;
            }

            /**
             * <p>[Time scheduling parameter] The recurrence expiration time.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder launchExpirationTime(Integer launchExpirationTime) {
                this.launchExpirationTime = launchExpirationTime;
                return this;
            }

            /**
             * <p>[Time scheduling parameter] The start time of the period.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-09-15T04:02Z</p>
             */
            public Builder launchTime(String launchTime) {
                this.launchTime = launchTime;
                return this;
            }

            /**
             * <p>[Load trigger parameter] The metric name.</p>
             * 
             * <strong>example:</strong>
             * <p>YarnRootAvailableVCores</p>
             */
            public Builder metricName(String metricName) {
                this.metricName = metricName;
                return this;
            }

            /**
             * <p>[Load trigger parameter] The statistical period in minutes.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder period(Integer period) {
                this.period = period;
                return this;
            }

            /**
             * <p>[Time scheduling parameter] The end time of the recurrence.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-09-16T05:02Z</p>
             */
            public Builder recurrenceEndTime(String recurrenceEndTime) {
                this.recurrenceEndTime = recurrenceEndTime;
                return this;
            }

            /**
             * <p>[Time scheduling parameter] The recurrence type.</p>
             * 
             * <strong>example:</strong>
             * <p>Daily</p>
             */
            public Builder recurrenceType(String recurrenceType) {
                this.recurrenceType = recurrenceType;
                return this;
            }

            /**
             * <p>[Time scheduling parameter] The recurrence value.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder recurrenceValue(String recurrenceValue) {
                this.recurrenceValue = recurrenceValue;
                return this;
            }

            /**
             * <p>[Load trigger parameter] The statistical method.</p>
             * 
             * <strong>example:</strong>
             * <p>Average</p>
             */
            public Builder statistics(String statistics) {
                this.statistics = statistics;
                return this;
            }

            /**
             * <p>[Load trigger parameter] The threshold.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder threshold(Integer threshold) {
                this.threshold = threshold;
                return this;
            }

            public RuleParam build() {
                return new RuleParam(this);
            } 

        } 

    }
}
