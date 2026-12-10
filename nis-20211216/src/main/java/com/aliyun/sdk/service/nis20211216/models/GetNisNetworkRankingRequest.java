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
 * {@link GetNisNetworkRankingRequest} extends {@link RequestModel}
 *
 * <p>GetNisNetworkRankingRequest</p>
 */
public class GetNisNetworkRankingRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountIds")
    private java.util.List<String> accountIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BeginTime")
    @com.aliyun.core.annotation.Validation(maximum = 253402271999000D)
    private Long beginTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Direction")
    @com.aliyun.core.annotation.Validation(required = true)
    private String direction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    @com.aliyun.core.annotation.Validation(maximum = 253402271999000D)
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filter")
    private java.util.List<Filter> filter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupBy")
    @com.aliyun.core.annotation.Validation(required = true)
    private String groupBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    @com.aliyun.core.annotation.Validation(required = true)
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionNo")
    private String regionNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Sort")
    private String sort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TopN")
    private Integer topN;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UseCrossAccount")
    private Boolean useCrossAccount;

    private GetNisNetworkRankingRequest(Builder builder) {
        super(builder);
        this.accountIds = builder.accountIds;
        this.beginTime = builder.beginTime;
        this.direction = builder.direction;
        this.endTime = builder.endTime;
        this.filter = builder.filter;
        this.groupBy = builder.groupBy;
        this.orderBy = builder.orderBy;
        this.regionNo = builder.regionNo;
        this.resourceType = builder.resourceType;
        this.sort = builder.sort;
        this.topN = builder.topN;
        this.useCrossAccount = builder.useCrossAccount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetNisNetworkRankingRequest create() {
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
    public String getGroupBy() {
        return this.groupBy;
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
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    /**
     * @return sort
     */
    public String getSort() {
        return this.sort;
    }

    /**
     * @return topN
     */
    public Integer getTopN() {
        return this.topN;
    }

    /**
     * @return useCrossAccount
     */
    public Boolean getUseCrossAccount() {
        return this.useCrossAccount;
    }

    public static final class Builder extends Request.Builder<GetNisNetworkRankingRequest, Builder> {
        private java.util.List<String> accountIds; 
        private Long beginTime; 
        private String direction; 
        private Long endTime; 
        private java.util.List<Filter> filter; 
        private String groupBy; 
        private String orderBy; 
        private String regionNo; 
        private String resourceType; 
        private String sort; 
        private Integer topN; 
        private Boolean useCrossAccount; 

        private Builder() {
            super();
        } 

        private Builder(GetNisNetworkRankingRequest request) {
            super(request);
            this.accountIds = request.accountIds;
            this.beginTime = request.beginTime;
            this.direction = request.direction;
            this.endTime = request.endTime;
            this.filter = request.filter;
            this.groupBy = request.groupBy;
            this.orderBy = request.orderBy;
            this.regionNo = request.regionNo;
            this.resourceType = request.resourceType;
            this.sort = request.sort;
            this.topN = request.topN;
            this.useCrossAccount = request.useCrossAccount;
        } 

        /**
         * <p>The explicitly passed RAM user IDs.</p>
         */
        public Builder accountIds(java.util.List<String> accountIds) {
            this.putQueryParameter("AccountIds", accountIds);
            this.accountIds = accountIds;
            return this;
        }

        /**
         * <p>The start timestamp. Unit: <strong>ms</strong>. If this parameter is not specified, the data of the last 1 hour is queried by default.</p>
         * 
         * <strong>example:</strong>
         * <p>1684373600099</p>
         */
        public Builder beginTime(Long beginTime) {
            this.putQueryParameter("BeginTime", beginTime);
            this.beginTime = beginTime;
            return this;
        }

        /**
         * <p>The traffic direction based on Alibaba Cloud resources. Valid values:</p>
         * <ul>
         * <li>in: inbound traffic to the resource.</li>
         * <li>out: outbound traffic from the resource.</li>
         * </ul>
         * <blockquote>
         * <p>Notice: For cross-region network traffic analysis, only outbound traffic is collected. Therefore, if you specify in, it is processed as out.
         * For intra-region and inter-region performance observability, the source or destination must be specified in the Filter parameter. Therefore, specifying Direction has no effect.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>in</p>
         */
        public Builder direction(String direction) {
            this.putQueryParameter("Direction", direction);
            this.direction = direction;
            return this;
        }

        /**
         * <p>The end timestamp. Unit: <strong>ms</strong>. If this parameter is not specified, the data of the last 1 hour is queried by default. If only BeginTime is specified, the data of 1 hour after BeginTime is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>1684379093000</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The filter conditions for focused network traffic analysis.</p>
         */
        public Builder filter(java.util.List<Filter> filter) {
            String filterShrink = shrink(filter, "Filter", "json");
            this.putQueryParameter("Filter", filterShrink);
            this.filter = filter;
            return this;
        }

        /**
         * <p>The dimension for metric ranking. Valid values in different scenarios:
         *  <br>Full flow data ranking analysis:</p>
         * <ul>
         * <li>Tuple1: 1-tuple. Provides full flow data ranking analysis at the cloud IP address granularity. </li>
         * <li>Tuple2: 2-tuple. Provides full flow data ranking analysis at the source and destination IP address granularity. </li>
         * <li>Tuple5: 5-tuple. Provides full flow data ranking analysis at the source and destination IP address, port, and protocol granularity.</li>
         * </ul>
         * <p> Traffic statistics ranking analysis: </p>
         * <ul>
         * <li>Protocol: aggregates traffic by protocol type.</li>
         * <li>SourcePort: aggregates traffic by source port.</li>
         * <li>DestinationPort: aggregates traffic by destination port.</li>
         * <li>InstanceId: aggregates traffic by cloud resource ID.</li>
         * <li>IpPair: aggregates traffic by source and destination IP address pair.</li>
         * <li>Country: aggregates traffic by client country.</li>
         * <li>Province: aggregates traffic by client province.</li>
         * <li>City: aggregates traffic by client city.</li>
         * <li>ISP: aggregates traffic by client ISP.</li>
         * <li>ASN: aggregates traffic by client ISP ASN.</li>
         * <li>CityASN: aggregates traffic by client city and ISP ASN.</li>
         * <li>RegionPair: aggregates traffic by CEN cross-region access.</li>
         * </ul>
         * <p>Network access performance ranking analysis: </p>
         * <ul>
         * <li>CountryIsp: ranks the performance of accessing the Internet from a specified region by country and ISP. </li>
         * <li>Province: ranks the performance of accessing domestic provinces from a specified region.</li>
         * <li>ProvinceIsp: ranks the performance of accessing domestic provinces and ISPs from a specified region.</li>
         * <li>RegionPair: ranks the cross-region mutual access performance in Alibaba Cloud. </li>
         * <li>ZonePair: ranks the mutual access performance between zones in a specified region.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Protocol</p>
         */
        public Builder groupBy(String groupBy) {
            this.putQueryParameter("GroupBy", groupBy);
            this.groupBy = groupBy;
            return this;
        }

        /**
         * <p>The metric for ranking Internet traffic. The value is case-sensitive. Valid values:</p>
         * <ul>
         * <li>bps: bits per second.</li>
         * <li>pps: packets per second.</li>
         * <li>ByteCount: total number of bytes.</li>
         * <li>PacketCount: total number of packets.</li>
         * <li>rtt: the RTT when a TCP connection is established.</li>
         * <li>RetransmitRate: the retransmission rate.</li>
         * <li>RatelimitDropPps: the packet drop rate due to throttling.</li>
         * <li>ActiveSessionCount: the number of concurrent sessions.</li>
         * <li>NewSessionPerSecond: the number of new sessions per second.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>bps</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("OrderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The region of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionNo(String regionNo) {
            this.putQueryParameter("RegionNo", regionNo);
            this.regionNo = regionNo;
            return this;
        }

        /**
         * <p>The type of Alibaba Cloud network resource used for traffic forwarding analysis. Valid values:</p>
         * <ul>
         * <li>AccessInternetIpV4: all Alibaba Cloud public IPv4 addresses.</li>
         * <li>AccessInternetIpV4Limited: all Alibaba Cloud public IPv4 addresses subject to region-based throttling.</li>
         * <li>ElasticIP: elastic IP addresses (EIPs) (IPv4).</li>
         * <li>PublicIpEcs: static public IP addresses assigned to ECS instances (IPv4).</li>
         * <li>PublicIpClb: static public IP addresses assigned to CLB instances (IPv4).</li>
         * <li>NAT: outbound Internet traffic through SNAT.</li>
         * <li>TR: traffic flowing through Cloud Enterprise Network (CEN) transit routers.</li>
         * <li>TRAttachment: traffic flowing through CEN network instances, including intra-region and inter-region connections.</li>
         * <li>VBR: traffic flowing through virtual border routers (VBRs).</li>
         * <li>GA: traffic flowing through Global Accelerator (GA).</li>
         * <li>InternetProbing: Internet probing quality data.</li>
         * <li>IntranetProbing: internal network probing quality data.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AccessInternetIpV4</p>
         */
        public Builder resourceType(String resourceType) {
            this.putQueryParameter("ResourceType", resourceType);
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <p>The sort order. Default value: desc. Valid values:</p>
         * <ul>
         * <li>asc: ascending order.</li>
         * <li>desc: descending order.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>desc</p>
         */
        public Builder sort(String sort) {
            this.putQueryParameter("Sort", sort);
            this.sort = sort;
            return this;
        }

        /**
         * <p>The number of top-ranked results to display. Default value: <strong>10</strong>, which indicates that the top 10 results are displayed by default. Maximum value: <strong>100</strong>.</p>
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
         * <p>Specifies whether to use the multi-account access mode. This parameter is reserved and currently not supported.</p>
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
        public GetNisNetworkRankingRequest build() {
            return new GetNisNetworkRankingRequest(this);
        } 

    } 

    /**
     * 
     * {@link GetNisNetworkRankingRequest} extends {@link TeaModel}
     *
     * <p>GetNisNetworkRankingRequest</p>
     */
    public static class Filter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Filter(Builder builder) {
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filter create() {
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

            private Builder(Filter model) {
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
             * <p>lb-2zxxxxz1d</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Filter build() {
                return new Filter(this);
            } 

        } 

    }
}
