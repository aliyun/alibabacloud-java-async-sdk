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
 * {@link StartNisTrafficRankingRequest} extends {@link RequestModel}
 *
 * <p>StartNisTrafficRankingRequest</p>
 */
public class StartNisTrafficRankingRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BeginTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long beginTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Direction")
    @com.aliyun.core.annotation.Validation(required = true)
    private String direction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filter")
    private java.util.List<Filter> filter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupBy")
    private java.util.List<String> groupBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Language")
    private String language;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    @com.aliyun.core.annotation.Validation(required = true)
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionNo")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Sort")
    private String sort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StorageInterval")
    private Integer storageInterval;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TopN")
    private Integer topN;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrafficAnalyzerId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String trafficAnalyzerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrafficScenario")
    @com.aliyun.core.annotation.Validation(required = true)
    private String trafficScenario;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TupleDimension")
    private String tupleDimension;

    private StartNisTrafficRankingRequest(Builder builder) {
        super(builder);
        this.beginTime = builder.beginTime;
        this.direction = builder.direction;
        this.endTime = builder.endTime;
        this.filter = builder.filter;
        this.groupBy = builder.groupBy;
        this.language = builder.language;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.orderBy = builder.orderBy;
        this.regionNo = builder.regionNo;
        this.sort = builder.sort;
        this.storageInterval = builder.storageInterval;
        this.topN = builder.topN;
        this.trafficAnalyzerId = builder.trafficAnalyzerId;
        this.trafficScenario = builder.trafficScenario;
        this.tupleDimension = builder.tupleDimension;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StartNisTrafficRankingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return beginTime
     */
    public Long getBeginTime() {
        return this.beginTime;
    }

    /**
     * @return direction
     */
    public String getDirection() {
        return this.direction;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return filter
     */
    public java.util.List<Filter> getFilter() {
        return this.filter;
    }

    /**
     * @return groupBy
     */
    public java.util.List<String> getGroupBy() {
        return this.groupBy;
    }

    /**
     * @return language
     */
    public String getLanguage() {
        return this.language;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return orderBy
     */
    public String getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return regionNo
     */
    public String getRegionNo() {
        return this.regionNo;
    }

    /**
     * @return sort
     */
    public String getSort() {
        return this.sort;
    }

    /**
     * @return storageInterval
     */
    public Integer getStorageInterval() {
        return this.storageInterval;
    }

    /**
     * @return topN
     */
    public Integer getTopN() {
        return this.topN;
    }

    /**
     * @return trafficAnalyzerId
     */
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

    /**
     * @return trafficScenario
     */
    public String getTrafficScenario() {
        return this.trafficScenario;
    }

    /**
     * @return tupleDimension
     */
    public String getTupleDimension() {
        return this.tupleDimension;
    }

    public static final class Builder extends Request.Builder<StartNisTrafficRankingRequest, Builder> {
        private Long beginTime; 
        private String direction; 
        private Long endTime; 
        private java.util.List<Filter> filter; 
        private java.util.List<String> groupBy; 
        private String language; 
        private Integer maxResults; 
        private String nextToken; 
        private String orderBy; 
        private String regionNo; 
        private String sort; 
        private Integer storageInterval; 
        private Integer topN; 
        private String trafficAnalyzerId; 
        private String trafficScenario; 
        private String tupleDimension; 

        private Builder() {
            super();
        } 

        private Builder(StartNisTrafficRankingRequest request) {
            super(request);
            this.beginTime = request.beginTime;
            this.direction = request.direction;
            this.endTime = request.endTime;
            this.filter = request.filter;
            this.groupBy = request.groupBy;
            this.language = request.language;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.orderBy = request.orderBy;
            this.regionNo = request.regionNo;
            this.sort = request.sort;
            this.storageInterval = request.storageInterval;
            this.topN = request.topN;
            this.trafficAnalyzerId = request.trafficAnalyzerId;
            this.trafficScenario = request.trafficScenario;
            this.tupleDimension = request.tupleDimension;
        } 

        /**
         * <p>The start timestamp of the query, in milliseconds.</p>
         * <p>This parameter is required.</p>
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
         * <p>The network traffic direction based on Alibaba Cloud resources.</p>
         * <p>In: inbound traffic to the destination resource.
         * Out: outbound traffic from the destination resource.</p>
         * <ul>
         * <li><p>VPC flow log scenario (TrafficScenario = VpcFlowLogAll or VpcFlowLogInternet):</p>
         * <ul>
         * <li>In: inbound traffic to the ENI.</li>
         * <li>Out: outbound traffic from the ENI.</li>
         * </ul>
         * </li>
         * <li><p>TR flow log scenario (TrafficScenario = TRFlowLog):</p>
         * <ul>
         * <li>In: inbound traffic to the transit router.</li>
         * <li>Out: outbound traffic from the transit router.</li>
         * </ul>
         * </li>
         * <li><p>Internet Shared Bandwidth metric analysis scenario (TrafficScenario = CbwpMetric):</p>
         * <ul>
         * <li>In: inbound traffic to the EIP.</li>
         * <li>Out: outbound traffic from the EIP.</li>
         * </ul>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Out</p>
         */
        public Builder direction(String direction) {
            this.putQueryParameter("Direction", direction);
            this.direction = direction;
            return this;
        }

        /**
         * <p>The end timestamp of the query, in milliseconds.</p>
         * <p>This parameter is required.</p>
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
         * <p>The filter conditions used to perform focused network traffic analysis.</p>
         */
        public Builder filter(java.util.List<Filter> filter) {
            String filterShrink = shrink(filter, "Filter", "json");
            this.putQueryParameter("Filter", filterShrink);
            this.filter = filter;
            return this;
        }

        /**
         * <p>The dimensions based on which traffic is aggregated and sorted.</p>
         */
        public Builder groupBy(java.util.List<String> groupBy) {
            String groupByShrink = shrink(groupBy, "GroupBy", "json");
            this.putQueryParameter("GroupBy", groupByShrink);
            this.groupBy = groupBy;
            return this;
        }

        /**
         * <p>The language. Valid values: zh-CN and en-US.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        public Builder language(String language) {
            this.putQueryParameter("Language", language);
            this.language = language;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next query. If this is the first query or no subsequent query is required, you do not need to specify this parameter. If a subsequent query is required, set this parameter to the NextToken value returned by the previous API call.</p>
         * 
         * <strong>example:</strong>
         * <p>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>You can rank traffic by the following metrics based on the TrafficScenario parameter:</p>
         * <ul>
         * <li><p>TrafficScenario = VpcFlowLogAll or VpcFlowLogInternet (VPC flow log scenario):</p>
         * <ul>
         * <li>Bytes: bandwidth.</li>
         * <li>Packets: number of packets.</li>
         * <li>RoundTripTime: TCP RTT.</li>
         * </ul>
         * </li>
         * <li><p>TrafficScenario = TRFlowLog (TR flow log scenario):</p>
         * <ul>
         * <li>Bytes: bandwidth.</li>
         * <li>Packets: number of packets.</li>
         * <li>PacketsLostNoRoute: packet loss due to missing routing.</li>
         * <li>PacketsLostBlackhole: packet loss due to blackhole routing.</li>
         * <li>PacketsLostTTLExpired: packet loss due to TTL timeout.</li>
         * <li>BytesIncrease: bandwidth increase.</li>
         * <li>BytesIncreaseRatio: bandwidth increase ratio.</li>
         * </ul>
         * </li>
         * <li><p>TrafficScenario = CbwpMetric (Internet Shared Bandwidth metric analysis scenario):</p>
         * <ul>
         * <li>Bytes: bandwidth.</li>
         * <li>Packets: number of packets.</li>
         * </ul>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Bytes</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("OrderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The region where the resource is deployed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder regionNo(String regionNo) {
            this.putQueryParameter("RegionNo", regionNo);
            this.regionNo = regionNo;
            return this;
        }

        /**
         * <p>The sorting order for network traffic analysis. Valid values:</p>
         * <ul>
         * <li>ASC: Ascending order.</li>
         * <li>DESC: Descending order.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Desc</p>
         */
        public Builder sort(String sort) {
            this.putQueryParameter("Sort", sort);
            this.sort = sort;
            return this;
        }

        /**
         * <p>The storage bucket precision property.</p>
         * <p>The storage bucket precision is used to query the specified storage aggregation epoch. It supports high precision (such as 1 minute) or long epoch (such as 1 day). The specific precision is determined by the network traffic analysis sampling interval of high-precision traffic statistics or long-epoch traffic statistics when creating or editing a network traffic analysis analyzer.</p>
         * <ul>
         * <li><p>The storage precisions supported by the tuples corresponding to the network traffic analysis analyzer are:</p>
         * <ul>
         * <li><code>1</code>: Minutes (1 minute).</li>
         * <li><code>10</code>: Minutes (10 minutes).</li>
         * <li><code>60</code>: Minutes (60 minutes, or 1 hour).</li>
         * <li><code>1440</code>: Minutes (1440 minutes, or 1 day).</li>
         * </ul>
         * </li>
         * <li><p>The storage bucket precision is active for two typical purposes:</p>
         * <ul>
         * <li>High-precision traffic statistics: such as 1-minute, 10-minute, or 60-minute aggregation.</li>
         * <li>Long-epoch traffic statistics: such as 1440-minute (1-day) aggregation.</li>
         * </ul>
         * </li>
         * <li><p>When querying, pass a value to this field to specify the storage aggregation epoch to query. Examples:</p>
         * <ul>
         * <li>Pass <code>10</code>: Query short-epoch data with a 10-minute aggregation granularity.</li>
         * <li>Pass <code>1440</code>: Query long-epoch data with a 1-day aggregation granularity.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder storageInterval(Integer storageInterval) {
            this.putQueryParameter("StorageInterval", storageInterval);
            this.storageInterval = storageInterval;
            return this;
        }

        /**
         * <p>The number of entries to return for the traffic sorting query. You can specify a custom number. If this parameter is not specified, all traffic data that meets the specified conditions is sorted and analyzed within the performance support range of network traffic analysis data.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder topN(Integer topN) {
            this.putQueryParameter("TopN", topN);
            this.topN = topN;
            return this;
        }

        /**
         * <p>The ID of the network traffic analysis analyzer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>nta-262****ca07f</p>
         */
        public Builder trafficAnalyzerId(String trafficAnalyzerId) {
            this.putQueryParameter("TrafficAnalyzerId", trafficAnalyzerId);
            this.trafficAnalyzerId = trafficAnalyzerId;
            return this;
        }

        /**
         * <p>The supported analysis scenarios: </p>
         * <ul>
         * <li>All VPC flow log analysis</li>
         * <li>Public network VPC flow log analysis</li>
         * <li>All transit router (TR) flow log analysis</li>
         * <li>Internet Shared Bandwidth metric analysis</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>VpcFlowLogAll</p>
         */
        public Builder trafficScenario(String trafficScenario) {
            this.putQueryParameter("TrafficScenario", trafficScenario);
            this.trafficScenario = trafficScenario;
            return this;
        }

        /**
         * <p>The traffic storage aggregation dimension.</p>
         * <p>Based on the TrafficScenario parameter:</p>
         * <ul>
         * <li><p>VpcFlowLogAll or VpcFlowLog: required. This parameter is used to specify a specific storage aggregation view, which corresponds to the storage aggregation property configured in the network traffic analysis analyzer.</p>
         * </li>
         * <li><p>TRFlowLog or CbwpMetric: optional. The dimension is automatically adapted based on the storage aggregation property of the network traffic analysis analyzer.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Tuple1</p>
         */
        public Builder tupleDimension(String tupleDimension) {
            this.putQueryParameter("TupleDimension", tupleDimension);
            this.tupleDimension = tupleDimension;
            return this;
        }

        @Override
        public StartNisTrafficRankingRequest build() {
            return new StartNisTrafficRankingRequest(this);
        } 

    } 

    /**
     * 
     * {@link StartNisTrafficRankingRequest} extends {@link TeaModel}
     *
     * <p>StartNisTrafficRankingRequest</p>
     */
    public static class Filter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Value")
        private java.util.List<String> value;

        private Filter(Builder builder) {
            this.key = builder.key;
            this.operator = builder.operator;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filter create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return value
         */
        public java.util.List<String> getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String operator; 
            private java.util.List<String> value; 

            private Builder() {
            } 

            private Builder(Filter model) {
                this.key = model.key;
                this.operator = model.operator;
                this.value = model.value;
            } 

            /**
             * <p>The supported filter condition label keys based on the TupleDimension and TrafficScenario fields:</p>
             * <ul>
             * <li><p><code>TrafficScenario = VpcFlowLogAll</code> / <code>VpcFlowLogInternet</code> (VPC flow log scenario):</p>
             * <ul>
             * <li><p>When <code>TupleDimension</code> is 1-tuple, the following keys are supported:</p>
             * <ul>
             * <li><code>FlowAction</code>: The action type executed on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
             * <li><code>VpcId</code>: The VPC ID. Supports multiple values.</li>
             * <li><code>VSwitchId</code>: The vSwitch ID. Supports multiple values.</li>
             * <li><code>NetworkInterfaceId</code>: The elastic network interfaces (ENIs) and network interface controller (NIC) ID. Supports multiple values.</li>
             * <li><code>EcsId</code>: The cloud server ECS ID. Supports multiple values.</li>
             * <li><code>CloudIp</code>: The cloud IP address. Supports multiple values.</li>
             * </ul>
             * </li>
             * <li><p>When <code>TupleDimension</code> is 2-tuple, the following keys are supported:</p>
             * <ul>
             * <li><code>FlowAction</code>: The action type executed on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
             * <li><code>VpcId</code>: The VPC ID. Supports multiple values.</li>
             * <li><code>VSwitchId</code>: The vSwitch ID. Supports multiple values.</li>
             * <li><code>NetworkInterfaceId</code>: The elastic network interfaces (ENIs) and network interface controller (NIC) ID. Supports multiple values.</li>
             * <li><code>EcsId</code>: The cloud server ECS ID. Supports multiple values.</li>
             * <li><code>SourceIp</code>: The source IP address. Supports multiple values.</li>
             * <li><code>DestinationIp</code>: The destination IP address. Supports multiple values.</li>
             * <li><code>TrafficPath</code>: The traffic path. Supports multiple values.</li>
             * </ul>
             * </li>
             * <li><p>When <code>TupleDimension</code> is 5-tuple, the following keys are supported:</p>
             * <ul>
             * <li><code>FlowAction</code>: The action type executed on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
             * <li><code>VpcId</code>: The VPC ID. Supports multiple values.</li>
             * <li><code>VSwitchId</code>: The vSwitch ID. Supports multiple values.</li>
             * <li><code>NetworkInterfaceId</code>: The elastic network interfaces (ENIs) and network interface controller (NIC) ID. Supports multiple values.</li>
             * <li><code>EcsId</code>: The cloud server ECS ID. Supports multiple values.</li>
             * <li><code>SourceIp</code>: The source IP address.</li>
             * <li><code>DestinationIp</code>: The destination IP address.</li>
             * <li><code>TrafficPath</code>: The traffic path. Supports multiple values.</li>
             * <li><code>SourcePort</code>: The source port. Supports multiple values.</li>
             * <li><code>DestinationPort</code>: The destination port. Supports multiple values.</li>
             * <li><code>Protocol</code>: The network protocol. Supports multiple values.</li>
             * </ul>
             * </li>
             * <li><p>In the VPC public network scenario (<code>TrafficScenario = VpcFlowLogInternet</code>), when filtering by the Internet location, the following keys are additionally supported:</p>
             * <ul>
             * <li><code>ClientCountry</code>: Filters network traffic analysis scope by country. Supports multiple values.</li>
             * <li><code>ClientCity</code>: Filters network traffic analysis scope by city. Supports multiple values.</li>
             * <li><code>ClientAsn</code>: Filters network traffic analysis scope by ASN. Supports multiple values.</li>
             * <li><code>ClientIsp</code>: Filters network traffic analysis scope by client ISP. Supports multiple values.</li>
             * </ul>
             * </li>
             * <li><p>In VPC scenarios, filtering by traffic metrics is supported for all:</p>
             * <ul>
             * <li><code>MinBytes</code>: The minimum traffic volume for sorting, in bytes. Does not support multiple values.</li>
             * <li><code>MaxBytes</code>: The maximum traffic volume for sorting, in bytes. Does not support multiple values.</li>
             * <li><code>MinRoundTripTime</code>: The minimum RTT for sorting, in milliseconds. Does not support multiple values.</li>
             * <li><code>MaxRoundTripTime</code>: The maximum RTT for sorting, in milliseconds. Does not support multiple values.</li>
             * <li><code>MinPackages</code>: The minimum number of packets for sorting. Does not support multiple values.</li>
             * <li><code>MaxPackages</code>: The maximum number of packets for sorting. Does not support multiple values.</li>
             * </ul>
             * </li>
             * </ul>
             * </li>
             * </ul>
             * <hr>
             * <ul>
             * <li><p><code>TrafficScenario = TRFlowlog</code> (TR flow log scenario):</p>
             * <ul>
             * <li><p>When querying 2-tuple or adaptively using 2-tuple, the following keys are supported:</p>
             * <ul>
             * <li><code>TransitRouterAttachmentId</code>: The forward routing router attachment ID. This parameter is required and does not support multiple values.</li>
             * <li><code>TransitRouterPairAttachmentId</code>: The peer forward routing router attachment ID. Supports multiple values.</li>
             * <li><code>TransitRouterId</code>: The forward routing router instance ID. Supports multiple values.</li>
             * <li><code>SourceIp</code>: The source IP address. Does not support multiple values when Operator is set to like, and supports multiple values when Operator is not set to like.</li>
             * <li><code>DestinationIp</code>: The destination IP address. Does not support multiple values when Operator is set to like, and supports multiple values when Operator is not set to like.</li>
             * <li><code>Dscp</code>: The differentiated services code point (DSCP). Supports multiple values.</li>
             * </ul>
             * </li>
             * <li><p>When querying 5-tuple or adaptively using 5-tuple, the following keys are additionally supported based on 2-tuple:</p>
             * <ul>
             * <li><code>Protocol</code>: The network protocol. Supports multiple values.</li>
             * <li><code>SourcePort</code>: The source port. Supports multiple values.</li>
             * <li><code>DestinationPort</code>: The destination port. Supports multiple values.</li>
             * </ul>
             * </li>
             * <li><p>In <code>non-cross-region TR scenarios</code>, the following keys are additionally supported:</p>
             * <ul>
             * <li><code>TransitRouterSourceResourceId</code>: The source network instance ID. Supports multiple values.</li>
             * <li><code>TransitRouterDestinationResourceId</code>: The destination network instance ID. Supports multiple values.</li>
             * </ul>
             * </li>
             * <li><p>In <code>VPC connection traffic scenarios</code>, the following keys are additionally supported:</p>
             * <ul>
             * <li><code>TransitRouterSourceNetworkInterface</code>: The source forward routing router elastic network interfaces (ENIs) and network interface controller (NIC). Supports multiple values.</li>
             * <li><code>TransitRouterDestinationNetworkInterface</code>: The destination forward routing router elastic network interfaces (ENIs) and network interface controller (NIC). Supports multiple values.</li>
             * </ul>
             * </li>
             * <li><p>In TR scenarios, filtering by traffic metrics is supported for all:</p>
             * <ul>
             * <li><code>MinBytes</code>: The minimum traffic volume for sorting, in bytes. Does not support multiple values.</li>
             * <li><code>MaxBytes</code>: The maximum traffic volume for sorting, in bytes. Does not support multiple values.</li>
             * <li><code>MinPackages</code>: The minimum number of packets for sorting. Does not support multiple values.</li>
             * <li><code>MaxPackages</code>: The maximum number of packets for sorting. Does not support multiple values.</li>
             * <li><code>MinPacketsLostNoRoute</code>: The minimum number of packets dropped due to no route. Does not support multiple values.</li>
             * <li><code>MinPacketsLostBlackhole</code>: The minimum number of packets dropped due to blackhole routing. Does not support multiple values.</li>
             * <li><code>MinPacketsLostTTLExpired</code>: The minimum number of packets dropped due to TTL timeout. Does not support multiple values.</li>
             * <li><code>MaxPacketsLostNoRoute</code>: The maximum number of packets dropped due to no route. Does not support multiple values.</li>
             * <li><code>MaxPacketsLostBlackhole</code>: The maximum number of packets dropped due to blackhole routing. Does not support multiple values.</li>
             * <li><code>MaxPacketsLostTTLExpired</code>: The maximum number of packets dropped due to TTL timeout. Does not support multiple values.</li>
             * </ul>
             * </li>
             * </ul>
             * </li>
             * </ul>
             * <hr>
             * <ul>
             * <li><p><code>TrafficScenario = CbwpMetric</code> (Internet Shared Bandwidth metric analysis scenario):</p>
             * <ul>
             * <li><p>Filter by conditions, the following keys are supported:</p>
             * <ul>
             * <li><code>PublicIpAddress</code>: The public IP address of the associated EIP. Does not support multiple values when Operator is set to like, and supports multiple values when Operator is not set to like.</li>
             * <li><code>BindingResourceType</code>: The resource type of the instance associated with the EIP. Supports multiple values.</li>
             * <li><code>BindingResourceId</code>: The resource ID of the instance associated with the EIP. Supports multiple values.</li>
             * <li><code>CbwpId</code>: The Internet Shared Bandwidth plan ID. This parameter is required and does not support multiple values.</li>
             * <li><code>InstanceId</code>: The EIP ID associated with the Internet Shared Bandwidth plan. Supports multiple values.</li>
             * </ul>
             * </li>
             * <li><p>In CBWP scenarios, filtering by traffic metrics is supported for all:</p>
             * <ul>
             * <li><code>MinBytes</code>: The minimum traffic volume for sorting, in bytes. Does not support multiple values.</li>
             * <li><code>MaxBytes</code>: The maximum traffic volume for sorting, in bytes. Does not support multiple values.</li>
             * <li><code>MinPackages</code>: The minimum number of packets for sorting. Does not support multiple values.</li>
             * <li><code>MaxPackages</code>: The maximum number of packets for sorting. Does not support multiple values.</li>
             * </ul>
             * </li>
             * </ul>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>FlowAction</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The operator used for character string matching on the specified value based on the key type. Some keys support operators for each branch. Valid values (default value: <code>in</code>):</p>
             * <ul>
             * <li><code>in</code>: Equal to.</li>
             * <li><code>not in</code>: Not equal to.</li>
             * <li><code>like</code>: Contains.</li>
             * </ul>
             * <p>Based on the TupleDimension and TrafficScenario fields, the support for <code>like</code> is as follows:</p>
             * <ul>
             * <li><p><code>TrafficScenario = VpcFlowLogAll</code> / <code>VpcFlowLogInternet</code> (VPC flow log scenario):</p>
             * <ul>
             * <li>When the key is one of the following fields, <code>like</code> is supported:<ul>
             * <li><code>CloudIp</code></li>
             * <li><code>SourceIp</code></li>
             * <li><code>DestinationIp</code></li>
             * </ul>
             * </li>
             * </ul>
             * </li>
             * <li><p><code>TrafficScenario = TRFlowlog</code> (TR flow log scenario):</p>
             * <ul>
             * <li>When the key is one of the following fields, <code>like</code> is supported:<ul>
             * <li><code>SourceIp</code></li>
             * <li><code>DestinationIp</code></li>
             * </ul>
             * </li>
             * </ul>
             * </li>
             * <li><p><code>TrafficScenario = CbwpMetric</code> (Internet Shared Bandwidth metric analysis scenario):</p>
             * <ul>
             * <li>When the key is one of the following fields, <code>like</code> is supported:<ul>
             * <li><code>PublicIpAddress</code></li>
             * </ul>
             * </li>
             * </ul>
             * </li>
             * </ul>
             * <p>Except for the preceding fields, other fields only support the <code>in</code> and <code>not in</code> operators.</p>
             * 
             * <strong>example:</strong>
             * <p>in</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The value of the filter condition.</p>
             */
            public Builder value(java.util.List<String> value) {
                this.value = value;
                return this;
            }

            public Filter build() {
                return new Filter(this);
            } 

        } 

    }
}
