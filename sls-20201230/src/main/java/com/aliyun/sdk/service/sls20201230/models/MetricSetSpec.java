// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link MetricSetSpec} extends {@link TeaModel}
 *
 * <p>MetricSetSpec</p>
 */
public class MetricSetSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("labels")
    private Labels labels;

    @com.aliyun.core.annotation.NameInMap("metrics")
    private java.util.List<Metric> metrics;

    @com.aliyun.core.annotation.NameInMap("needs_processing")
    private Boolean needsProcessing;

    @com.aliyun.core.annotation.NameInMap("query_type")
    private String queryType;

    private MetricSetSpec(Builder builder) {
        this.labels = builder.labels;
        this.metrics = builder.metrics;
        this.needsProcessing = builder.needsProcessing;
        this.queryType = builder.queryType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MetricSetSpec create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return labels
     */
    public Labels getLabels() {
        return this.labels;
    }

    /**
     * @return metrics
     */
    public java.util.List<Metric> getMetrics() {
        return this.metrics;
    }

    /**
     * @return needsProcessing
     */
    public Boolean getNeedsProcessing() {
        return this.needsProcessing;
    }

    /**
     * @return queryType
     */
    public String getQueryType() {
        return this.queryType;
    }

    public static final class Builder {
        private Labels labels; 
        private java.util.List<Metric> metrics; 
        private Boolean needsProcessing; 
        private String queryType; 

        private Builder() {
        } 

        private Builder(MetricSetSpec model) {
            this.labels = model.labels;
            this.metrics = model.metrics;
            this.needsProcessing = model.needsProcessing;
            this.queryType = model.queryType;
        } 

        /**
         * <p>The label definitions for the metric set. Labels are recommended to be automatically generated using the dynamic method. MetricSet defines only common labels. Defining additional labels under individual Metrics is not recommended.</p>
         */
        public Builder labels(Labels labels) {
            this.labels = labels;
            return this;
        }

        /**
         * <p>The list of metrics included in the metric set.</p>
         */
        public Builder metrics(java.util.List<Metric> metrics) {
            this.metrics = metrics;
            return this;
        }

        /**
         * <p>Specifies whether the metric requires secondary processing before use. For example, Prometheus counter/summary/histogram metrics require calculations such as rate before they can be used directly.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder needsProcessing(Boolean needsProcessing) {
            this.needsProcessing = needsProcessing;
            return this;
        }

        /**
         * <p>The query syntax for the metrics. Valid values: prom (PromQL), spl, and cms (CloudMonitor).</p>
         * 
         * <strong>example:</strong>
         * <p>prom</p>
         */
        public Builder queryType(String queryType) {
            this.queryType = queryType;
            return this;
        }

        public MetricSetSpec build() {
            return new MetricSetSpec(this);
        } 

    } 

    /**
     * 
     * {@link MetricSetSpec} extends {@link TeaModel}
     *
     * <p>MetricSetSpec</p>
     */
    public static class Labels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dynamic")
        private Boolean dynamic;

        @com.aliyun.core.annotation.NameInMap("keys")
        private java.util.List<String> keys;

        private Labels(Builder builder) {
            this.dynamic = builder.dynamic;
            this.keys = builder.keys;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Labels create() {
            return builder().build();
        }

        /**
         * @return dynamic
         */
        public Boolean getDynamic() {
            return this.dynamic;
        }

        /**
         * @return keys
         */
        public java.util.List<String> getKeys() {
            return this.keys;
        }

        public static final class Builder {
            private Boolean dynamic; 
            private java.util.List<String> keys; 

            private Builder() {
            } 

            private Builder(Labels model) {
                this.dynamic = model.dynamic;
                this.keys = model.keys;
            } 

            /**
             * <p>Specifies whether to automatically extract (dynamically generate) labels based on data. Set this parameter to true in most cases.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder dynamic(Boolean dynamic) {
                this.dynamic = dynamic;
                return this;
            }

            /**
             * <p>The static label key list. This parameter takes effect when dynamic is set to false.</p>
             */
            public Builder keys(java.util.List<String> keys) {
                this.keys = keys;
                return this;
            }

            public Labels build() {
                return new Labels(this);
            } 

        } 

    }
}
