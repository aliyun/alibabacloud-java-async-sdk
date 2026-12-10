// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link QueryParentTunnelMetricResponseBody} extends {@link TeaModel}
 *
 * <p>QueryParentTunnelMetricResponseBody</p>
 */
public class QueryParentTunnelMetricResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private QueryParentTunnelMetricResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryParentTunnelMetricResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(QueryParentTunnelMetricResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The level-1 Tunnel slot metrics and their time series data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidArgument</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the API request. You can provide this identifier when troubleshooting call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public QueryParentTunnelMetricResponseBody build() {
            return new QueryParentTunnelMetricResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryParentTunnelMetricResponseBody} extends {@link TeaModel}
     *
     * <p>QueryParentTunnelMetricResponseBody</p>
     */
    public static class Metrics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("metric")
        private java.util.Map<String, String> metric;

        @com.aliyun.core.annotation.NameInMap("values")
        private java.util.List<java.util.List<Double>> values;

        private Metrics(Builder builder) {
            this.metric = builder.metric;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Metrics create() {
            return builder().build();
        }

        /**
         * @return metric
         */
        public java.util.Map<String, String> getMetric() {
            return this.metric;
        }

        /**
         * @return values
         */
        public java.util.List<java.util.List<Double>> getValues() {
            return this.values;
        }

        public static final class Builder {
            private java.util.Map<String, String> metric; 
            private java.util.List<java.util.List<Double>> values; 

            private Builder() {
            } 

            private Builder(Metrics model) {
                this.metric = model.metric;
                this.values = model.values;
            } 

            /**
             * <p>The dimension label of the time series. The actual key name varies depending on the grouping method.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;quota&quot;:&quot;default&quot;}</p>
             */
            public Builder metric(java.util.Map<String, String> metric) {
                this.metric = metric;
                return this;
            }

            /**
             * <p>The list of time series data points. Each point contains a timestamp and a slot metric value in sequence.</p>
             */
            public Builder values(java.util.List<java.util.List<Double>> values) {
                this.values = values;
                return this;
            }

            public Metrics build() {
                return new Metrics(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryParentTunnelMetricResponseBody} extends {@link TeaModel}
     *
     * <p>QueryParentTunnelMetricResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("category")
        @Deprecated
        private String category;

        @com.aliyun.core.annotation.NameInMap("metrics")
        private java.util.List<Metrics> metrics;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("period")
        private Long period;

        private Data(Builder builder) {
            this.category = builder.category;
            this.metrics = builder.metrics;
            this.name = builder.name;
            this.period = builder.period;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return metrics
         */
        public java.util.List<Metrics> getMetrics() {
            return this.metrics;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return period
         */
        public Long getPeriod() {
            return this.period;
        }

        public static final class Builder {
            private String category; 
            private java.util.List<Metrics> metrics; 
            private String name; 
            private Long period; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.category = model.category;
                this.metrics = model.metrics;
                this.name = model.name;
                this.period = model.period;
            } 

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This field is not populated by this operation.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The metric time series grouped by dimension. An empty array is returned if no data is found.</p>
             */
            public Builder metrics(java.util.List<Metrics> metrics) {
                this.metrics = metrics;
                return this;
            }

            /**
             * <p>The name of the requested metric.</p>
             * 
             * <strong>example:</strong>
             * <p>slot_usage</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The actual sampling interval used, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder period(Long period) {
                this.period = period;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
