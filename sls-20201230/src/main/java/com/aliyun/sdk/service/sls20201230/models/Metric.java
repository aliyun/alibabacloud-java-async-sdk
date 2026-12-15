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
 * {@link Metric} extends {@link TeaModel}
 *
 * <p>Metric</p>
 */
public class Metric extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("aggregator")
    private String aggregator;

    @com.aliyun.core.annotation.NameInMap("data_format")
    private String dataFormat;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("display_name")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("generator")
    private String generator;

    @com.aliyun.core.annotation.NameInMap("golden_metric")
    private Boolean goldenMetric;

    @com.aliyun.core.annotation.NameInMap("interval_us")
    private java.util.List<Long> intervalUs;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("query_mode")
    private String queryMode;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("unit")
    private String unit;

    private Metric(Builder builder) {
        this.aggregator = builder.aggregator;
        this.dataFormat = builder.dataFormat;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.generator = builder.generator;
        this.goldenMetric = builder.goldenMetric;
        this.intervalUs = builder.intervalUs;
        this.name = builder.name;
        this.queryMode = builder.queryMode;
        this.type = builder.type;
        this.unit = builder.unit;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Metric create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aggregator
     */
    public String getAggregator() {
        return this.aggregator;
    }

    /**
     * @return dataFormat
     */
    public String getDataFormat() {
        return this.dataFormat;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return generator
     */
    public String getGenerator() {
        return this.generator;
    }

    /**
     * @return goldenMetric
     */
    public Boolean getGoldenMetric() {
        return this.goldenMetric;
    }

    /**
     * @return intervalUs
     */
    public java.util.List<Long> getIntervalUs() {
        return this.intervalUs;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return queryMode
     */
    public String getQueryMode() {
        return this.queryMode;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return unit
     */
    public String getUnit() {
        return this.unit;
    }

    public static final class Builder {
        private String aggregator; 
        private String dataFormat; 
        private String description; 
        private String displayName; 
        private String generator; 
        private Boolean goldenMetric; 
        private java.util.List<Long> intervalUs; 
        private String name; 
        private String queryMode; 
        private String type; 
        private String unit; 

        private Builder() {
        } 

        private Builder(Metric model) {
            this.aggregator = model.aggregator;
            this.dataFormat = model.dataFormat;
            this.description = model.description;
            this.displayName = model.displayName;
            this.generator = model.generator;
            this.goldenMetric = model.goldenMetric;
            this.intervalUs = model.intervalUs;
            this.name = model.name;
            this.queryMode = model.queryMode;
            this.type = model.type;
            this.unit = model.unit;
        } 

        /**
         * <p>The aggregation method of the metric (such as avg or sum). If the metric is already aggregated by the same dimensions (such as avg(rate(cpu_core_usage_seconds_total{}[1m]))), configuration is not required. Metrics based on log aggregation generally do not require configuration either.</p>
         * 
         * <strong>example:</strong>
         * <p>avg</p>
         */
        public Builder aggregator(String aggregator) {
            this.aggregator = aggregator;
            return this;
        }

        /**
         * <p>The numeric or display formatting method, such as KMB (thousand/million/billion), percent, ms, or dthms (hours:minutes:seconds).</p>
         * 
         * <strong>example:</strong>
         * <p>KMB</p>
         */
        public Builder dataFormat(String dataFormat) {
            this.dataFormat = dataFormat;
            return this;
        }

        /**
         * <p>The business description of the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>The number of requests processed by the service per second</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The display name for UI presentation, which can contain Chinese characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Request Count</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The generation method of the metric. In PromQL mode, this is a PromQL expression (such as rate(request_count{}[1m]), which can be combined with aggregator to compute sum(...) by (label1, label2)). In SQL/SPL mode, this is an aggregation expression (such as count(1)) that is incorporated into the generated query statement.</p>
         * 
         * <strong>example:</strong>
         * <p>rate(request_count{}[1m])</p>
         */
        public Builder generator(String generator) {
            this.generator = generator;
            return this;
        }

        /**
         * <p>Indicates whether the metric is a golden metric (core metrics such as latency, traffic, error count, and saturation).</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder goldenMetric(Boolean goldenMetric) {
            this.goldenMetric = goldenMetric;
            return this;
        }

        /**
         * <p>The collection interval of the metric in microseconds. Multiple values indicate that multiple collection interval precisions are supported.</p>
         */
        public Builder intervalUs(java.util.List<Long> intervalUs) {
            this.intervalUs = intervalUs;
            return this;
        }

        /**
         * <p>The metric name, which is unique within the MetricSet.</p>
         * 
         * <strong>example:</strong>
         * <p>request_count</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The expected query mode of the metric: range (range query), instant (instant query), or both.</p>
         * 
         * <strong>example:</strong>
         * <p>instant</p>
         */
        public Builder queryMode(String queryMode) {
            this.queryMode = queryMode;
            return this;
        }

        /**
         * <p>The metric type. Metrics that do not require secondary processing are fixed as gauge.</p>
         * 
         * <strong>example:</strong>
         * <p>gauge</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The metric unit, which is used for display only without automatic conversion. For example, ms is not automatically converted to s.</p>
         * 
         * <strong>example:</strong>
         * <p>ms</p>
         */
        public Builder unit(String unit) {
            this.unit = unit;
            return this;
        }

        public Metric build() {
            return new Metric(this);
        } 

    } 

}
