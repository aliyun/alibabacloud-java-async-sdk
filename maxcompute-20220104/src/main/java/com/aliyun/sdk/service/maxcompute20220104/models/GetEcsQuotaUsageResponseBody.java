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
 * {@link GetEcsQuotaUsageResponseBody} extends {@link TeaModel}
 *
 * <p>GetEcsQuotaUsageResponseBody</p>
 */
public class GetEcsQuotaUsageResponseBody extends TeaModel {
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

    private GetEcsQuotaUsageResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEcsQuotaUsageResponseBody create() {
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

        private Builder(GetEcsQuotaUsageResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The metric data and chart configurations for ECS quota usage.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParameter</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID. You can use this ID to locate server call logs.</p>
         * 
         * <strong>example:</strong>
         * <p>EFAB5AA9-394A-5B28-81FB-A32F03C4DD13</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetEcsQuotaUsageResponseBody build() {
            return new GetEcsQuotaUsageResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetEcsQuotaUsageResponseBody} extends {@link TeaModel}
     *
     * <p>GetEcsQuotaUsageResponseBody</p>
     */
    public static class Plot extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("yAxis")
        private java.util.List<String> yAxis;

        private Plot(Builder builder) {
            this.title = builder.title;
            this.type = builder.type;
            this.yAxis = builder.yAxis;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Plot create() {
            return builder().build();
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return yAxis
         */
        public java.util.List<String> getYAxis() {
            return this.yAxis;
        }

        public static final class Builder {
            private String title; 
            private String type; 
            private java.util.List<String> yAxis; 

            private Builder() {
            } 

            private Builder(Plot model) {
                this.title = model.title;
                this.type = model.type;
                this.yAxis = model.yAxis;
            } 

            /**
             * <p>The title of the chart.</p>
             * 
             * <strong>example:</strong>
             * <p>CPU resources</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The resource type of the chart. Valid values: cpu (CPU) and memory (memory).</p>
             * 
             * <strong>example:</strong>
             * <p>cpu</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The name of the metric displayed in the chart.</p>
             */
            public Builder yAxis(java.util.List<String> yAxis) {
                this.yAxis = yAxis;
                return this;
            }

            public Plot build() {
                return new Plot(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEcsQuotaUsageResponseBody} extends {@link TeaModel}
     *
     * <p>GetEcsQuotaUsageResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("metrics")
        private java.util.Map<String, ?> metrics;

        @com.aliyun.core.annotation.NameInMap("plot")
        private java.util.List<Plot> plot;

        private Data(Builder builder) {
            this.metrics = builder.metrics;
            this.plot = builder.plot;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return metrics
         */
        public java.util.Map<String, ?> getMetrics() {
            return this.metrics;
        }

        /**
         * @return plot
         */
        public java.util.List<Plot> getPlot() {
            return this.plot;
        }

        public static final class Builder {
            private java.util.Map<String, ?> metrics; 
            private java.util.List<Plot> plot; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.metrics = model.metrics;
                this.plot = model.plot;
            } 

            /**
             * <p>The time series of ECS quota usage, including the sampling time and the corresponding planned and actual resource usage.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;timestamps&quot;:[1726790400000],&quot;planCount&quot;:[16],&quot;runningCount&quot;:[12],&quot;planCountMem&quot;:[64],&quot;runningCountMem&quot;:[48]}</p>
             */
            public Builder metrics(java.util.Map<String, ?> metrics) {
                this.metrics = metrics;
                return this;
            }

            /**
             * <p>The chart configurations used to display CPU and memory usage.</p>
             */
            public Builder plot(java.util.List<Plot> plot) {
                this.plot = plot;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
