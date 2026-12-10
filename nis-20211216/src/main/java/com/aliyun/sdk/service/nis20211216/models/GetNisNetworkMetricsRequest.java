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
 * {@link GetNisNetworkMetricsRequest} extends {@link RequestModel}
 *
 * <p>GetNisNetworkMetricsRequest</p>
 */
public class GetNisNetworkMetricsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountIds")
    private java.util.List<String> accountIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BeginTime")
    @com.aliyun.core.annotation.Validation(maximum = 253402271999000D)
    private Long beginTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Dimensions")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Dimensions> dimensions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    @com.aliyun.core.annotation.Validation(maximum = 253402271999000D)
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MetricName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String metricName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionNo")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScanBy")
    private String scanBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StepMinutes")
    private Integer stepMinutes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UseCrossAccount")
    private Boolean useCrossAccount;

    private GetNisNetworkMetricsRequest(Builder builder) {
        super(builder);
        this.accountIds = builder.accountIds;
        this.beginTime = builder.beginTime;
        this.dimensions = builder.dimensions;
        this.endTime = builder.endTime;
        this.metricName = builder.metricName;
        this.regionNo = builder.regionNo;
        this.resourceType = builder.resourceType;
        this.scanBy = builder.scanBy;
        this.stepMinutes = builder.stepMinutes;
        this.useCrossAccount = builder.useCrossAccount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetNisNetworkMetricsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountIds
     */
    public java.util.List<String> getAccountIds() {
        return this.accountIds;
    }

    /**
     * @return beginTime
     */
    public Long getBeginTime() {
        return this.beginTime;
    }

    /**
     * @return dimensions
     */
    public java.util.List<Dimensions> getDimensions() {
        return this.dimensions;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return metricName
     */
    public String getMetricName() {
        return this.metricName;
    }

    /**
     * @return regionNo
     */
    public String getRegionNo() {
        return this.regionNo;
    }

    /**
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    /**
     * @return scanBy
     */
    public String getScanBy() {
        return this.scanBy;
    }

    /**
     * @return stepMinutes
     */
    public Integer getStepMinutes() {
        return this.stepMinutes;
    }

    /**
     * @return useCrossAccount
     */
    public Boolean getUseCrossAccount() {
        return this.useCrossAccount;
    }

    public static final class Builder extends Request.Builder<GetNisNetworkMetricsRequest, Builder> {
        private java.util.List<String> accountIds; 
        private Long beginTime; 
        private java.util.List<Dimensions> dimensions; 
        private Long endTime; 
        private String metricName; 
        private String regionNo; 
        private String resourceType; 
        private String scanBy; 
        private Integer stepMinutes; 
        private Boolean useCrossAccount; 

        private Builder() {
            super();
        } 

        private Builder(GetNisNetworkMetricsRequest request) {
            super(request);
            this.accountIds = request.accountIds;
            this.beginTime = request.beginTime;
            this.dimensions = request.dimensions;
            this.endTime = request.endTime;
            this.metricName = request.metricName;
            this.regionNo = request.regionNo;
            this.resourceType = request.resourceType;
            this.scanBy = request.scanBy;
            this.stepMinutes = request.stepMinutes;
            this.useCrossAccount = request.useCrossAccount;
        } 

        /**
         * <p>Explicitly passes the member account IDs.</p>
         */
        public Builder accountIds(java.util.List<String> accountIds) {
            this.putQueryParameter("AccountIds", accountIds);
            this.accountIds = accountIds;
            return this;
        }

        /**
         * <p>The start time in <strong>ms</strong>, in the <strong>UNIX</strong> timestamp format. If not specified, the last 1 hour is queried by default. The earliest start time can be 7 days ago.</p>
         * 
         * <strong>example:</strong>
         * <p>1638239092000</p>
         */
        public Builder beginTime(Long beginTime) {
            this.putQueryParameter("BeginTime", beginTime);
            this.beginTime = beginTime;
            return this;
        }

        /**
         * <p>The metric query parameter set for specific services. For metric descriptions in each scenario, see <a href="https://help.aliyun.com/document_detail/2833348.html">GetNisNetworkMetrics</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;name&quot;:&quot;ResourceId&quot;,&quot;value&quot;:&quot;vbr-uf6axy35jnyxbzenr6ai0&quot;},{&quot;name&quot;:&quot;Direction&quot;,&quot;value&quot;:&quot;out&quot;}]</p>
         */
        public Builder dimensions(java.util.List<Dimensions> dimensions) {
            String dimensionsShrink = shrink(dimensions, "Dimensions", "json");
            this.putQueryParameter("Dimensions", dimensionsShrink);
            this.dimensions = dimensions;
            return this;
        }

        /**
         * <p>The end time in <strong>ms</strong>, in the <strong>UNIX</strong> timestamp format. If not specified, the last 1 hour is queried by default. If only BeginTime is specified, the 1 hour after BeginTime is queried. The end time can be at most 24 hours after the start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1684373700099</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The metric name. Valid values:</p>
         * <ul>
         * <li>bps: bits per second.</li>
         * <li>pps: packets per second.</li>
         * <li>rtt: the round-trip time (RTT) when a TCP connection is established.</li>
         * <li>RetransmitRate: the retransmission rate.</li>
         * <li>RatelimitDropPps: the rate of packets dropped due to throttling.</li>
         * <li>ActiveSessionCount: the number of concurrent sessions.</li>
         * <li>NewSessionPerSecond: the number of new sessions per second.</li>
         * <li>BandwidthUtilization: the bandwidth utilization.</li>
         * <li>passRate: the inspection pass rate.<blockquote>
         * <p>If no RTT data is available within the selected time range, it is because the connection is a persistent connection and the initial connection establishment was not triggered during this period.</p>
         * </blockquote>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>bps</p>
         */
        public Builder metricName(String metricName) {
            this.putQueryParameter("MetricName", metricName);
            this.metricName = metricName;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shenzhen</p>
         */
        public Builder regionNo(String regionNo) {
            this.putQueryParameter("RegionNo", regionNo);
            this.regionNo = regionNo;
            return this;
        }

        /**
         * <p>The type of Alibaba Cloud network resource used for traffic forwarding. Valid values:</p>
         * <ul>
         * <li>AccessInternetIpV4: all Alibaba Cloud public IPv4 addresses.</li>
         * <li>AccessInternetIpV4Limited: all Alibaba Cloud public IPv4 addresses subject to region-based throttling.</li>
         * <li>ElasticIP: Elastic IP addresses (EIPs) (IPv4).</li>
         * <li>PublicIpEcs: static public IP addresses assigned to ECS instances (IPv4).</li>
         * <li>PublicIpClb: static public IP addresses assigned to CLB instances (IPv4).</li>
         * <li>NAT: Internet access traffic through SNAT.</li>
         * <li>TR: traffic flowing through Cloud Enterprise Network (CEN) transit routers.</li>
         * <li>TRAttachment: traffic flowing through CEN network instances, including intra-region and inter-region connections. Intra-region connections have both inbound and outbound directions, while inter-region connections have only the outbound direction.</li>
         * <li>VBR: traffic flowing through virtual border routers (VBRs).</li>
         * <li>GA: traffic flowing through Global Accelerator (GA).</li>
         * <li>IntranetProbing: internal network quality probing data.</li>
         * <li>NisInspectionHistoryReportScore: inspection history scores.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>IntranetProbing</p>
         */
        public Builder resourceType(String resourceType) {
            this.putQueryParameter("ResourceType", resourceType);
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <p>The sorting method. Default value: TimestampAscending. Valid values:</p>
         * <ul>
         * <li>TimestampAscending: sorts in ascending order of time.</li>
         * <li>TimestampDescending: sorts in descending order of time.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>TimestampAscending</p>
         */
        public Builder scanBy(String scanBy) {
            this.putQueryParameter("ScanBy", scanBy);
            this.scanBy = scanBy;
            return this;
        }

        /**
         * <p>The data aggregation granularity in minutes. If not specified, it is automatically selected based on the query time span: 5 minutes for a query time span of less than 1 hour, 1 hour for a query time span of 1 hour to 5 days, and 1 day for a query time span of more than 5 days.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder stepMinutes(Integer stepMinutes) {
            this.putQueryParameter("StepMinutes", stepMinutes);
            this.stepMinutes = stepMinutes;
            return this;
        }

        /**
         * <p>Specifies whether to use the multi-account access mode. This parameter is reserved and not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder useCrossAccount(Boolean useCrossAccount) {
            this.putQueryParameter("UseCrossAccount", useCrossAccount);
            this.useCrossAccount = useCrossAccount;
            return this;
        }

        @Override
        public GetNisNetworkMetricsRequest build() {
            return new GetNisNetworkMetricsRequest(this);
        } 

    } 

    /**
     * 
     * {@link GetNisNetworkMetricsRequest} extends {@link TeaModel}
     *
     * <p>GetNisNetworkMetricsRequest</p>
     */
    public static class Dimensions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Dimensions(Builder builder) {
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Dimensions create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String name; 
            private String value; 

            private Builder() {
            } 

            private Builder(Dimensions model) {
                this.name = model.name;
                this.value = model.value;
            } 

            /**
             * <p>The name of the filter condition.</p>
             * 
             * <strong>example:</strong>
             * <p>instanceId</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The value of the filter condition.</p>
             * 
             * <strong>example:</strong>
             * <p>eip-sample*</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Dimensions build() {
                return new Dimensions(this);
            } 

        } 

    }
}
