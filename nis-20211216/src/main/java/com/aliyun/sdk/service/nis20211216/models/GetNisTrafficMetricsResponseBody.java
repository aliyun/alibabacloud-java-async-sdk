// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nis20211216.models;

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
 * {@link GetNisTrafficMetricsResponseBody} extends {@link TeaModel}
 *
 * <p>GetNisTrafficMetricsResponseBody</p>
 */
public class GetNisTrafficMetricsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("MetricStatics")
    private java.util.List<MetricStatics> metricStatics;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    @com.aliyun.core.annotation.NameInMap("Unit")
    private String unit;

    private GetNisTrafficMetricsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.metricStatics = builder.metricStatics;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
        this.unit = builder.unit;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetNisTrafficMetricsResponseBody create() {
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
     * @return metricStatics
     */
    public java.util.List<MetricStatics> getMetricStatics() {
        return this.metricStatics;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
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

    /**
     * @return unit
     */
    public String getUnit() {
        return this.unit;
    }

    public static final class Builder {
        private Integer maxResults; 
        private java.util.List<MetricStatics> metricStatics; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 
        private String unit; 

        private Builder() {
        } 

        private Builder(GetNisTrafficMetricsResponseBody model) {
            this.maxResults = model.maxResults;
            this.metricStatics = model.metricStatics;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
            this.unit = model.unit;
        } 

        /**
         * <p>The maximum number of results returned per paging or per query. In VPC scenarios, this indicates the paging size. In transit router and Internet Shared Bandwidth scenarios, this indicates the SQL query limit.</p>
         * 
         * <strong>example:</strong>
         * <p>1440</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The list of time series metric data points. Each element represents an aggregated time point and its corresponding metric value.</p>
         */
        public Builder metricStatics(java.util.List<MetricStatics> metricStatics) {
            this.metricStatics = metricStatics;
            return this;
        }

        /**
         * <p>The token for the next paging query. Paging is supported only in VPC scenarios. An empty value indicates that there is no next paging. This field is usually not returned in transit router and Internet Shared Bandwidth scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>qqt9NJ3/AWeMXCntK4Kyhrt0QclAmfbtYB4899hEUzVNEo/F148UPCh2itDku111</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019FA764-BA47-56F8-88E1-7AB503A62112</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The number of data points in the query result.</p>
         * 
         * <strong>example:</strong>
         * <p>1440</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * <p><strong>Mapping between Unit and MetricName</strong></p>
         * <ul>
         * <li><p>Bandwidth  </p>
         * <ul>
         * <li>Unit: Bits/Second  </li>
         * <li>Description: Bits per second.</li>
         * </ul>
         * </li>
         * <li><p>PacketsRate  </p>
         * <ul>
         * <li>Unit: Packets/Second  </li>
         * <li>Description: Packets per second.</li>
         * </ul>
         * </li>
         * <li><p>RoundTripTime  </p>
         * <ul>
         * <li>Unit: MicroSecond  </li>
         * <li>Description: TCP round-trip time.</li>
         * </ul>
         * </li>
         * <li><p>BandwidthUtilization  </p>
         * <ul>
         * <li>Unit: Percent  </li>
         * <li>Description: Bandwidth utilization.</li>
         * </ul>
         * </li>
         * <li><p>PacketsLostNoRouteRate  </p>
         * <ul>
         * <li>Unit: PacketsLostNoRouteRate  </li>
         * <li>Description: Rate of packets dropped due to no route.</li>
         * </ul>
         * </li>
         * <li><p>PacketsLostBlackholeRate  </p>
         * <ul>
         * <li>Unit: PacketsLostBlackholeRate  </li>
         * <li>Description: Rate of packets dropped due to blackhole routing.</li>
         * </ul>
         * </li>
         * <li><p>PacketsLostTTLExpiredRate  </p>
         * <ul>
         * <li>Unit: PacketsLostTTLExpiredRate  </li>
         * <li>Description: Rate of packets dropped due to TTL expiration.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Bits/Second</p>
         */
        public Builder unit(String unit) {
            this.unit = unit;
            return this;
        }

        public GetNisTrafficMetricsResponseBody build() {
            return new GetNisTrafficMetricsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetNisTrafficMetricsResponseBody} extends {@link TeaModel}
     *
     * <p>GetNisTrafficMetricsResponseBody</p>
     */
    public static class MetricStatics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TimeStamp")
        private Long timeStamp;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Double value;

        private MetricStatics(Builder builder) {
            this.timeStamp = builder.timeStamp;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MetricStatics create() {
            return builder().build();
        }

        /**
         * @return timeStamp
         */
        public Long getTimeStamp() {
            return this.timeStamp;
        }

        /**
         * @return value
         */
        public Double getValue() {
            return this.value;
        }

        public static final class Builder {
            private Long timeStamp; 
            private Double value; 

            private Builder() {
            } 

            private Builder(MetricStatics model) {
                this.timeStamp = model.timeStamp;
                this.value = model.value;
            } 

            /**
             * <p>The millisecond timestamp of the data.</p>
             * 
             * <strong>example:</strong>
             * <p>1785219000000</p>
             */
            public Builder timeStamp(Long timeStamp) {
                this.timeStamp = timeStamp;
                return this;
            }

            /**
             * <p>The metric value at the current time point. The specific meaning and unit are determined by the MetricName in the request.</p>
             * 
             * <strong>example:</strong>
             * <p>102400.25</p>
             */
            public Builder value(Double value) {
                this.value = value;
                return this;
            }

            public MetricStatics build() {
                return new MetricStatics(this);
            } 

        } 

    }
}
