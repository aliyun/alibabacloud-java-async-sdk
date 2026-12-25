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
 * {@link ListPrometheusMetricsResponseBody} extends {@link TeaModel}
 *
 * <p>ListPrometheusMetricsResponseBody</p>
 */
public class ListPrometheusMetricsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    @com.aliyun.core.annotation.Validation(maximum = 100)
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("prometheusMetrics")
    private java.util.List<PrometheusMetrics> prometheusMetrics;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private ListPrometheusMetricsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.prometheusMetrics = builder.prometheusMetrics;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPrometheusMetricsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return prometheusMetrics
     */
    public java.util.List<PrometheusMetrics> getPrometheusMetrics() {
        return this.prometheusMetrics;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private java.util.List<PrometheusMetrics> prometheusMetrics; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListPrometheusMetricsResponseBody model) {
            this.maxResults = model.maxResults;
            this.prometheusMetrics = model.prometheusMetrics;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The maximum number of records returned.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The list of metrics.</p>
         */
        public Builder prometheusMetrics(java.util.List<PrometheusMetrics> prometheusMetrics) {
            this.prometheusMetrics = prometheusMetrics;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>8FDE2569-626B-5176-9844-28877A*****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListPrometheusMetricsResponseBody build() {
            return new ListPrometheusMetricsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListPrometheusMetricsResponseBody} extends {@link TeaModel}
     *
     * <p>ListPrometheusMetricsResponseBody</p>
     */
    public static class PrometheusMetrics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("count")
        private String count;

        @com.aliyun.core.annotation.NameInMap("feeType")
        private String feeType;

        @com.aliyun.core.annotation.NameInMap("job")
        private String job;

        @com.aliyun.core.annotation.NameInMap("metric")
        private String metric;

        @com.aliyun.core.annotation.NameInMap("percent")
        private String percent;

        private PrometheusMetrics(Builder builder) {
            this.count = builder.count;
            this.feeType = builder.feeType;
            this.job = builder.job;
            this.metric = builder.metric;
            this.percent = builder.percent;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrometheusMetrics create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public String getCount() {
            return this.count;
        }

        /**
         * @return feeType
         */
        public String getFeeType() {
            return this.feeType;
        }

        /**
         * @return job
         */
        public String getJob() {
            return this.job;
        }

        /**
         * @return metric
         */
        public String getMetric() {
            return this.metric;
        }

        /**
         * @return percent
         */
        public String getPercent() {
            return this.percent;
        }

        public static final class Builder {
            private String count; 
            private String feeType; 
            private String job; 
            private String metric; 
            private String percent; 

            private Builder() {
            } 

            private Builder(PrometheusMetrics model) {
                this.count = model.count;
                this.feeType = model.feeType;
                this.job = model.job;
                this.metric = model.metric;
                this.percent = model.percent;
            } 

            /**
             * <p>The number of metrics.</p>
             * 
             * <strong>example:</strong>
             * <p>14</p>
             */
            public Builder count(String count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The billing type. Valid values: Basic, Custom.</p>
             * 
             * <strong>example:</strong>
             * <p>Basic</p>
             */
            public Builder feeType(String feeType) {
                this.feeType = feeType;
                return this;
            }

            /**
             * <p>The job to which the metric belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder job(String job) {
                this.job = job;
                return this;
            }

            /**
             * <p>The metric name.</p>
             * 
             * <strong>example:</strong>
             * <p>pg_ms_memusage_mem_usage</p>
             */
            public Builder metric(String metric) {
                this.metric = metric;
                return this;
            }

            /**
             * <p>The percentage of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>10%</p>
             */
            public Builder percent(String percent) {
                this.percent = percent;
                return this;
            }

            public PrometheusMetrics build() {
                return new PrometheusMetrics(this);
            } 

        } 

    }
}
