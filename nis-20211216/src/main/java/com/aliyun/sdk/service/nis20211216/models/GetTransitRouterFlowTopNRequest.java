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
 * {@link GetTransitRouterFlowTopNRequest} extends {@link RequestModel}
 *
 * <p>GetTransitRouterFlowTopNRequest</p>
 */
public class GetTransitRouterFlowTopNRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountIds")
    private java.util.List<Long> accountIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BandwithPackageId")
    private String bandwithPackageId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BeginTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long beginTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CenId")
    private String cenId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Direction")
    @com.aliyun.core.annotation.Validation(required = true)
    private String direction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupBy")
    @com.aliyun.core.annotation.Validation(required = true)
    private String groupBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OtherIp")
    private String otherIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OtherPort")
    private String otherPort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OtherRegion")
    private String otherRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Protocol")
    private String protocol;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Sort")
    private String sort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ThisIp")
    private String thisIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ThisPort")
    private String thisPort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ThisRegion")
    private String thisRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TopN")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer topN;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UseMultiAccount")
    private Boolean useMultiAccount;

    private GetTransitRouterFlowTopNRequest(Builder builder) {
        super(builder);
        this.accountIds = builder.accountIds;
        this.bandwithPackageId = builder.bandwithPackageId;
        this.beginTime = builder.beginTime;
        this.cenId = builder.cenId;
        this.direction = builder.direction;
        this.endTime = builder.endTime;
        this.groupBy = builder.groupBy;
        this.orderBy = builder.orderBy;
        this.otherIp = builder.otherIp;
        this.otherPort = builder.otherPort;
        this.otherRegion = builder.otherRegion;
        this.protocol = builder.protocol;
        this.sort = builder.sort;
        this.thisIp = builder.thisIp;
        this.thisPort = builder.thisPort;
        this.thisRegion = builder.thisRegion;
        this.topN = builder.topN;
        this.useMultiAccount = builder.useMultiAccount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTransitRouterFlowTopNRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountIds
     */
    public java.util.List<Long> getAccountIds() {
        return this.accountIds;
    }

    /**
     * @return bandwithPackageId
     */
    public String getBandwithPackageId() {
        return this.bandwithPackageId;
    }

    /**
     * @return beginTime
     */
    public Long getBeginTime() {
        return this.beginTime;
    }

    /**
     * @return cenId
     */
    public String getCenId() {
        return this.cenId;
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
     * @return otherIp
     */
    public String getOtherIp() {
        return this.otherIp;
    }

    /**
     * @return otherPort
     */
    public String getOtherPort() {
        return this.otherPort;
    }

    /**
     * @return otherRegion
     */
    public String getOtherRegion() {
        return this.otherRegion;
    }

    /**
     * @return protocol
     */
    public String getProtocol() {
        return this.protocol;
    }

    /**
     * @return sort
     */
    public String getSort() {
        return this.sort;
    }

    /**
     * @return thisIp
     */
    public String getThisIp() {
        return this.thisIp;
    }

    /**
     * @return thisPort
     */
    public String getThisPort() {
        return this.thisPort;
    }

    /**
     * @return thisRegion
     */
    public String getThisRegion() {
        return this.thisRegion;
    }

    /**
     * @return topN
     */
    public Integer getTopN() {
        return this.topN;
    }

    /**
     * @return useMultiAccount
     */
    public Boolean getUseMultiAccount() {
        return this.useMultiAccount;
    }

    public static final class Builder extends Request.Builder<GetTransitRouterFlowTopNRequest, Builder> {
        private java.util.List<Long> accountIds; 
        private String bandwithPackageId; 
        private Long beginTime; 
        private String cenId; 
        private String direction; 
        private Long endTime; 
        private String groupBy; 
        private String orderBy; 
        private String otherIp; 
        private String otherPort; 
        private String otherRegion; 
        private String protocol; 
        private String sort; 
        private String thisIp; 
        private String thisPort; 
        private String thisRegion; 
        private Integer topN; 
        private Boolean useMultiAccount; 

        private Builder() {
            super();
        } 

        private Builder(GetTransitRouterFlowTopNRequest request) {
            super(request);
            this.accountIds = request.accountIds;
            this.bandwithPackageId = request.bandwithPackageId;
            this.beginTime = request.beginTime;
            this.cenId = request.cenId;
            this.direction = request.direction;
            this.endTime = request.endTime;
            this.groupBy = request.groupBy;
            this.orderBy = request.orderBy;
            this.otherIp = request.otherIp;
            this.otherPort = request.otherPort;
            this.otherRegion = request.otherRegion;
            this.protocol = request.protocol;
            this.sort = request.sort;
            this.thisIp = request.thisIp;
            this.thisPort = request.thisPort;
            this.thisRegion = request.thisRegion;
            this.topN = request.topN;
            this.useMultiAccount = request.useMultiAccount;
        } 

        /**
         * <p>The IDs of the member accounts.</p>
         */
        public Builder accountIds(java.util.List<Long> accountIds) {
            String accountIdsShrink = shrink(accountIds, "AccountIds", "json");
            this.putQueryParameter("AccountIds", accountIdsShrink);
            this.accountIds = accountIds;
            return this;
        }

        /**
         * <p>The ID of the CEN bandwidth plan.</p>
         * 
         * <strong>example:</strong>
         * <p>cenbwp-ia8kw1zjv4hyal****</p>
         */
        public Builder bandwithPackageId(String bandwithPackageId) {
            this.putQueryParameter("BandwithPackageId", bandwithPackageId);
            this.bandwithPackageId = bandwithPackageId;
            return this;
        }

        /**
         * <p>The start time of the query. The value is a UNIX timestamp in milliseconds. The maximum time span for a single query is 24 hours.</p>
         * <p>This parameter is required.</p>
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
         * <p>The CEN instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cen-ia8kw1zjv4hyal****</p>
         */
        public Builder cenId(String cenId) {
            this.putQueryParameter("CenId", cenId);
            this.cenId = cenId;
            return this;
        }

        /**
         * <p>The traffic direction relative to the current region or IP address. Valid values:</p>
         * <ul>
         * <li><strong>in</strong>: inbound traffic.</li>
         * <li><strong>out</strong>: outbound traffic.</li>
         * </ul>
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
         * <p>The end time of the query. The value is a UNIX timestamp in milliseconds. The maximum time span for a single query is 24 hours.</p>
         * <p>This parameter is required.</p>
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
         * <p>The dimension by which to rank cross-region traffic. The value is case-sensitive. Valid values:</p>
         * <ul>
         * <li><strong>1Tuple</strong>: ranks cross-region traffic by current region, Cloud Enterprise Network (CEN), and IP address.</li>
         * <li><strong>2Tuple</strong>: ranks cross-region traffic by source and destination regions, and source and destination IP addresses.</li>
         * <li><strong>5Tuple</strong>: ranks cross-region traffic by source and destination IP addresses, source and destination ports, and protocol.</li>
         * <li><strong>Cen</strong>: ranks cross-region traffic by CEN instance.</li>
         * <li><strong>RegionPair</strong>: ranks cross-region traffic by source and destination regions.</li>
         * <li><strong>Port</strong>: ranks cross-region traffic by port.</li>
         * <li><strong>Protocol</strong>: ranks cross-region traffic by protocol.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1Tuple</p>
         */
        public Builder groupBy(String groupBy) {
            this.putQueryParameter("GroupBy", groupBy);
            this.groupBy = groupBy;
            return this;
        }

        /**
         * <p>The metric by which to sort data. Default value: Bytes, which indicates sorting by traffic volume.</p>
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
         * <p>The peer IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>122.112.XX.XX</p>
         */
        public Builder otherIp(String otherIp) {
            this.putQueryParameter("OtherIp", otherIp);
            this.otherIp = otherIp;
            return this;
        }

        /**
         * <p>The peer port.</p>
         * 
         * <strong>example:</strong>
         * <p>10869</p>
         */
        public Builder otherPort(String otherPort) {
            this.putQueryParameter("OtherPort", otherPort);
            this.otherPort = otherPort;
            return this;
        }

        /**
         * <p>The peer region.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-southeast-1</p>
         */
        public Builder otherRegion(String otherRegion) {
            this.putQueryParameter("OtherRegion", otherRegion);
            this.otherRegion = otherRegion;
            return this;
        }

        /**
         * <p>The protocol number. All protocols are supported. You only need to configure this parameter when <strong>GroupBy</strong> is set to <strong>5Tuple</strong> or <strong>Protocol</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        public Builder protocol(String protocol) {
            this.putQueryParameter("Protocol", protocol);
            this.protocol = protocol;
            return this;
        }

        /**
         * <p>The sorting order for traffic data. Valid values:</p>
         * <ul>
         * <li><strong>desc</strong>: descending order.</li>
         * <li><strong>asc</strong>: ascending order.</li>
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
         * <p>The local IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>1.8.XX.XX</p>
         */
        public Builder thisIp(String thisIp) {
            this.putQueryParameter("ThisIp", thisIp);
            this.thisIp = thisIp;
            return this;
        }

        /**
         * <p>The local port.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder thisPort(String thisPort) {
            this.putQueryParameter("ThisPort", thisPort);
            this.thisPort = thisPort;
            return this;
        }

        /**
         * <p>The current region, which is the region where <strong>ThisIp</strong> is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder thisRegion(String thisRegion) {
            this.putQueryParameter("ThisRegion", thisRegion);
            this.thisRegion = thisRegion;
            return this;
        }

        /**
         * <p>The maximum number of entries to return. Default value: <strong>10</strong>. Maximum value: <strong>100</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder topN(Integer topN) {
            this.putQueryParameter("TopN", topN);
            this.topN = topN;
            return this;
        }

        /**
         * <p>Specifies whether to use the multi-account management feature. Default value: <strong>false</strong>, which indicates that the feature is not used. </p>
         * <blockquote>
         * <p>The multi-account management feature is disabled by default. To use this feature, contact your account manager to apply for permissions.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder useMultiAccount(Boolean useMultiAccount) {
            this.putQueryParameter("UseMultiAccount", useMultiAccount);
            this.useMultiAccount = useMultiAccount;
            return this;
        }

        @Override
        public GetTransitRouterFlowTopNRequest build() {
            return new GetTransitRouterFlowTopNRequest(this);
        } 

    } 

}
