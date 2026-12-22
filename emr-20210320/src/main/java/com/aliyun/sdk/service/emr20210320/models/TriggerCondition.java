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
 * {@link TriggerCondition} extends {@link TeaModel}
 *
 * <p>TriggerCondition</p>
 */
public class TriggerCondition extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ComparisonOperator")
    @com.aliyun.core.annotation.Validation(required = true)
    private String comparisonOperator;

    @com.aliyun.core.annotation.NameInMap("MetricName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String metricName;

    @com.aliyun.core.annotation.NameInMap("Statistics")
    @com.aliyun.core.annotation.Validation(required = true)
    private String statistics;

    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.List<Tag> tags;

    @com.aliyun.core.annotation.NameInMap("Threshold")
    @com.aliyun.core.annotation.Validation(required = true)
    private Double threshold;

    private TriggerCondition(Builder builder) {
        this.comparisonOperator = builder.comparisonOperator;
        this.metricName = builder.metricName;
        this.statistics = builder.statistics;
        this.tags = builder.tags;
        this.threshold = builder.threshold;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TriggerCondition create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return comparisonOperator
     */
    public String getComparisonOperator() {
        return this.comparisonOperator;
    }

    /**
     * @return metricName
     */
    public String getMetricName() {
        return this.metricName;
    }

    /**
     * @return statistics
     */
    public String getStatistics() {
        return this.statistics;
    }

    /**
     * @return tags
     */
    public java.util.List<Tag> getTags() {
        return this.tags;
    }

    /**
     * @return threshold
     */
    public Double getThreshold() {
        return this.threshold;
    }

    public static final class Builder {
        private String comparisonOperator; 
        private String metricName; 
        private String statistics; 
        private java.util.List<Tag> tags; 
        private Double threshold; 

        private Builder() {
        } 

        private Builder(TriggerCondition model) {
            this.comparisonOperator = model.comparisonOperator;
            this.metricName = model.metricName;
            this.statistics = model.statistics;
            this.tags = model.tags;
            this.threshold = model.threshold;
        } 

        /**
         * <p>The comparison operator. This parameter is required. Valid values:</p>
         * <ul>
         * <li>EQ: equal to.</li>
         * <li>NE: not equal to.</li>
         * <li>GT: greater than.</li>
         * <li>LT: less than.</li>
         * <li>GE: greater than or equal to.</li>
         * <li>LE: less than or equal to.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>LT</p>
         */
        public Builder comparisonOperator(String comparisonOperator) {
            this.comparisonOperator = comparisonOperator;
            return this;
        }

        /**
         * <p>The metric name. This parameter is required and cannot be an empty character string. You can view metric names in <a href="https://help.aliyun.com/document_detail/445658.html">Add elastic scaling rules</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>yarn_resourcemanager_queue_PendingVCores</p>
         */
        public Builder metricName(String metricName) {
            this.metricName = metricName;
            return this;
        }

        /**
         * <p>The statistic name. This parameter is required. Valid values:</p>
         * <ul>
         * <li>MAX: maximum value.</li>
         * <li>MIN: minimum value.</li>
         * <li>AVG: average value.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AVG</p>
         */
        public Builder statistics(String statistics) {
            this.statistics = statistics;
            return this;
        }

        /**
         * <p>The list of metric partition tags.</p>
         * <h3>For metrics with queue</h3>
         * <p>Default value:</p>
         * <p>Tag key: queue_name. Value: root.</p>
         * <p>When you use metrics with a queue, you can set the queue_name tag to specify the queue. Ensure that you enter the full queue hierarchy name.</p>
         * <p>Example</p>
         * <p>Metric name: yarn_resourcemanager_queue_AvailableVCoresPercentage</p>
         * <p>Tag:
         * <code>queue_name: root.default.a</code></p>
         * <h3>For metrics with partition</h3>
         * <p>Default value:
         * Tag key: none. Value: none.</p>
         * <blockquote>
         * <p>For metrics with a partition, you must set the partition_name tag and explicitly specify the partition name.</p>
         * </blockquote>
         * <p>Example</p>
         * <p>Metric name: yarn_cluster_availMemoryMBByPartition</p>
         * <p>Tag: <code>partition_name: DEFAULT_PARTITION</code></p>
         */
        public Builder tags(java.util.List<Tag> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * <p>The trigger threshold. This parameter is required.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12.5</p>
         */
        public Builder threshold(Double threshold) {
            this.threshold = threshold;
            return this;
        }

        public TriggerCondition build() {
            return new TriggerCondition(this);
        } 

    } 

}
