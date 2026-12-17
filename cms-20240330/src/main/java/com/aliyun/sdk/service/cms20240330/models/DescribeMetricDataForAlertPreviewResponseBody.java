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
 * {@link DescribeMetricDataForAlertPreviewResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeMetricDataForAlertPreviewResponseBody</p>
 */
public class DescribeMetricDataForAlertPreviewResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("metricList")
    private java.util.List<MetricList> metricList;

    @com.aliyun.core.annotation.NameInMap("previewResult")
    private Object previewResult;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("warnings")
    private java.util.List<String> warnings;

    private DescribeMetricDataForAlertPreviewResponseBody(Builder builder) {
        this.metricList = builder.metricList;
        this.previewResult = builder.previewResult;
        this.requestId = builder.requestId;
        this.warnings = builder.warnings;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeMetricDataForAlertPreviewResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return metricList
     */
    public java.util.List<MetricList> getMetricList() {
        return this.metricList;
    }

    /**
     * @return previewResult
     */
    public Object getPreviewResult() {
        return this.previewResult;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return warnings
     */
    public java.util.List<String> getWarnings() {
        return this.warnings;
    }

    public static final class Builder {
        private java.util.List<MetricList> metricList; 
        private Object previewResult; 
        private String requestId; 
        private java.util.List<String> warnings; 

        private Builder() {
        } 

        private Builder(DescribeMetricDataForAlertPreviewResponseBody model) {
            this.metricList = model.metricList;
            this.previewResult = model.previewResult;
            this.requestId = model.requestId;
            this.warnings = model.warnings;
        } 

        /**
         * <p>The list of metric data, where each element represents a time series.</p>
         */
        public Builder metricList(java.util.List<MetricList> metricList) {
            this.metricList = metricList;
            return this;
        }

        /**
         * <p>The response body of the preview action.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;seriesCount&quot;:0,&quot;series&quot;:[],&quot;totalSeriesCount&quot;:0,&quot;truncated&quot;:false,&quot;meta&quot;:{&quot;aggregateMode&quot;:&quot;none&quot;}}</p>
         */
        public Builder previewResult(Object previewResult) {
            this.previewResult = previewResult;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0B9377D9-C56B-5C2E-A8A4-************</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of warnings returned by the preview query.</p>
         */
        public Builder warnings(java.util.List<String> warnings) {
            this.warnings = warnings;
            return this;
        }

        public DescribeMetricDataForAlertPreviewResponseBody build() {
            return new DescribeMetricDataForAlertPreviewResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeMetricDataForAlertPreviewResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMetricDataForAlertPreviewResponseBody</p>
     */
    public static class Points extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("t")
        private String t;

        @com.aliyun.core.annotation.NameInMap("v")
        private String v;

        private Points(Builder builder) {
            this.t = builder.t;
            this.v = builder.v;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Points create() {
            return builder().build();
        }

        /**
         * @return t
         */
        public String getT() {
            return this.t;
        }

        /**
         * @return v
         */
        public String getV() {
            return this.v;
        }

        public static final class Builder {
            private String t; 
            private String v; 

            private Builder() {
            } 

            private Builder(Points model) {
                this.t = model.t;
                this.v = model.v;
            } 

            /**
             * <p>The timestamp of the data point in seconds, returned as a string.</p>
             * 
             * <strong>example:</strong>
             * <p>1790000007</p>
             */
            public Builder t(String t) {
                this.t = t;
                return this;
            }

            /**
             * <p>The value in string format.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;0.8&quot;</p>
             */
            public Builder v(String v) {
                this.v = v;
                return this;
            }

            public Points build() {
                return new Points(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMetricDataForAlertPreviewResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMetricDataForAlertPreviewResponseBody</p>
     */
    public static class MetricList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.Map<String, ?> labels;

        @com.aliyun.core.annotation.NameInMap("points")
        private java.util.List<Points> points;

        private MetricList(Builder builder) {
            this.labels = builder.labels;
            this.points = builder.points;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MetricList create() {
            return builder().build();
        }

        /**
         * @return labels
         */
        public java.util.Map<String, ?> getLabels() {
            return this.labels;
        }

        /**
         * @return points
         */
        public java.util.List<Points> getPoints() {
            return this.points;
        }

        public static final class Builder {
            private java.util.Map<String, ?> labels; 
            private java.util.List<Points> points; 

            private Builder() {
            } 

            private Builder(MetricList model) {
                this.labels = model.labels;
                this.points = model.points;
            } 

            /**
             * <p>The set of labels.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;gitUID&quot;:&quot;25f8bb79a3a90eb06a9ac7fad0c7d380&quot;,&quot;platform&quot;:&quot;github&quot;}</p>
             */
            public Builder labels(java.util.Map<String, ?> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The list of data points.</p>
             */
            public Builder points(java.util.List<Points> points) {
                this.points = points;
                return this;
            }

            public MetricList build() {
                return new MetricList(this);
            } 

        } 

    }
}
