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
 * {@link GetNatTopNRequest} extends {@link RequestModel}
 *
 * <p>GetNatTopNRequest</p>
 */
public class GetNatTopNRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BeginTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long beginTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ip")
    private String ip;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NatGatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String natGatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TopN")
    private Integer topN;

    private GetNatTopNRequest(Builder builder) {
        super(builder);
        this.beginTime = builder.beginTime;
        this.endTime = builder.endTime;
        this.ip = builder.ip;
        this.natGatewayId = builder.natGatewayId;
        this.orderBy = builder.orderBy;
        this.regionId = builder.regionId;
        this.topN = builder.topN;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetNatTopNRequest create() {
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
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return ip
     */
    public String getIp() {
        return this.ip;
    }

    /**
     * @return natGatewayId
     */
    public String getNatGatewayId() {
        return this.natGatewayId;
    }

    /**
     * @return orderBy
     */
    public String getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return topN
     */
    public Integer getTopN() {
        return this.topN;
    }

    public static final class Builder extends Request.Builder<GetNatTopNRequest, Builder> {
        private Long beginTime; 
        private Long endTime; 
        private String ip; 
        private String natGatewayId; 
        private String orderBy; 
        private String regionId; 
        private Integer topN; 

        private Builder() {
            super();
        } 

        private Builder(GetNatTopNRequest request) {
            super(request);
            this.beginTime = request.beginTime;
            this.endTime = request.endTime;
            this.ip = request.ip;
            this.natGatewayId = request.natGatewayId;
            this.orderBy = request.orderBy;
            this.regionId = request.regionId;
            this.topN = request.topN;
        } 

        /**
         * <p>The start timestamp in milliseconds for the metric query. If <strong>EndTime</strong> is not specified, the query returns data at the point in time specified by <strong>BeginTime</strong>.</p>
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
         * <p>The end timestamp in milliseconds for the metric query. The maximum difference between <strong>BeginTime</strong> and <strong>EndTime</strong> cannot exceed 24 hours, which is <strong>86400000</strong> milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1638239093000</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The IP address for which to query monitoring metrics. If the Ip parameter is specified, you do not need to specify <strong>TopN</strong> or <strong>OrderBy</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.156.101</p>
         */
        public Builder ip(String ip) {
            this.putQueryParameter("Ip", ip);
            this.ip = ip;
            return this;
        }

        /**
         * <p>The instance ID of the NAT gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ngw-sample***</p>
         */
        public Builder natGatewayId(String natGatewayId) {
            this.putQueryParameter("NatGatewayId", natGatewayId);
            this.natGatewayId = natGatewayId;
            return this;
        }

        /**
         * <p>The metric used to rank the real-time SNAT forwarding data of the NAT gateway. Valid values:</p>
         * <ul>
         * <li><strong>InBps</strong>: inbound traffic. Unit: bit/s.</li>
         * <li><strong>OutBps</strong>: outbound traffic. Unit: bit/s.</li>
         * <li><strong>InPps</strong>: inbound packet rate. Unit: packets per second.</li>
         * <li><strong>OutPps</strong>: outbound packet rate. Unit: packets per second.</li>
         * <li><strong>NewSessionPerSecond</strong>: New Connections. Unit: connections per second.</li>
         * <li><strong>ActiveSessionCount</strong>: Concurrent Connections. Unit: connections.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>InBps</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("OrderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The region ID of the NAT gateway instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The number of entries to return for the real-time SNAT forwarding data rankings of the NAT gateway. Valid values: <strong>1 to 100</strong>. Default value: <strong>10</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder topN(Integer topN) {
            this.putQueryParameter("TopN", topN);
            this.topN = topN;
            return this;
        }

        @Override
        public GetNatTopNRequest build() {
            return new GetNatTopNRequest(this);
        } 

    } 

}
