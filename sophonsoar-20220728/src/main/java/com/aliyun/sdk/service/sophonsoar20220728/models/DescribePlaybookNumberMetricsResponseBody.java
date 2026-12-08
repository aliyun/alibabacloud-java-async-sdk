// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sophonsoar20220728.models;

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
 * {@link DescribePlaybookNumberMetricsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribePlaybookNumberMetricsResponseBody</p>
 */
public class DescribePlaybookNumberMetricsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Metrics")
    private Metrics metrics;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribePlaybookNumberMetricsResponseBody(Builder builder) {
        this.metrics = builder.metrics;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribePlaybookNumberMetricsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return metrics
     */
    public Metrics getMetrics() {
        return this.metrics;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Metrics metrics; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribePlaybookNumberMetricsResponseBody model) {
            this.metrics = model.metrics;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The statistics.</p>
         */
        public Builder metrics(Metrics metrics) {
            this.metrics = metrics;
            return this;
        }

        /**
         * <p>The unique ID of the request. If you have an issue with a request, provide this ID for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>D4CC979E-3D5B-5A6A-BC87-C93C9E861C7B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribePlaybookNumberMetricsResponseBody build() {
            return new DescribePlaybookNumberMetricsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribePlaybookNumberMetricsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePlaybookNumberMetricsResponseBody</p>
     */
    public static class Metrics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("StartUpNum")
        private Integer startUpNum;

        @com.aliyun.core.annotation.NameInMap("TotalNum")
        private Integer totalNum;

        private Metrics(Builder builder) {
            this.startUpNum = builder.startUpNum;
            this.totalNum = builder.totalNum;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Metrics create() {
            return builder().build();
        }

        /**
         * @return startUpNum
         */
        public Integer getStartUpNum() {
            return this.startUpNum;
        }

        /**
         * @return totalNum
         */
        public Integer getTotalNum() {
            return this.totalNum;
        }

        public static final class Builder {
            private Integer startUpNum; 
            private Integer totalNum; 

            private Builder() {
            } 

            private Builder(Metrics model) {
                this.startUpNum = model.startUpNum;
                this.totalNum = model.totalNum;
            } 

            /**
             * <p>The number of enabled playbooks.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder startUpNum(Integer startUpNum) {
                this.startUpNum = startUpNum;
                return this;
            }

            /**
             * <p>The total number of playbooks.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalNum(Integer totalNum) {
                this.totalNum = totalNum;
                return this;
            }

            public Metrics build() {
                return new Metrics(this);
            } 

        } 

    }
}
