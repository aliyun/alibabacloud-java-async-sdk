// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribeInterAuthStatisticsSummaryRequest} extends {@link RequestModel}
 *
 * <p>DescribeInterAuthStatisticsSummaryRequest</p>
 */
public class DescribeInterAuthStatisticsSummaryRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Direction")
    private String direction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainName")
    private String domainName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTimestamp")
    private Long endTimestamp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GrowType")
    private String growType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Period")
    private String period;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Rcode")
    private String rcode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerRegion")
    private String serverRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceType")
    private String sourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTimestamp")
    private Long startTimestamp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StatisticalType")
    private String statisticalType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneName")
    private String zoneName;

    private DescribeInterAuthStatisticsSummaryRequest(Builder builder) {
        super(builder);
        this.direction = builder.direction;
        this.domainName = builder.domainName;
        this.endTimestamp = builder.endTimestamp;
        this.growType = builder.growType;
        this.orderBy = builder.orderBy;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.period = builder.period;
        this.rcode = builder.rcode;
        this.serverRegion = builder.serverRegion;
        this.sourceType = builder.sourceType;
        this.startTimestamp = builder.startTimestamp;
        this.statisticalType = builder.statisticalType;
        this.zoneName = builder.zoneName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeInterAuthStatisticsSummaryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return direction
     */
    public String getDirection() {
        return this.direction;
    }

    /**
     * @return domainName
     */
    public String getDomainName() {
        return this.domainName;
    }

    /**
     * @return endTimestamp
     */
    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    /**
     * @return growType
     */
    public String getGrowType() {
        return this.growType;
    }

    /**
     * @return orderBy
     */
    public String getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return period
     */
    public String getPeriod() {
        return this.period;
    }

    /**
     * @return rcode
     */
    public String getRcode() {
        return this.rcode;
    }

    /**
     * @return serverRegion
     */
    public String getServerRegion() {
        return this.serverRegion;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    /**
     * @return startTimestamp
     */
    public Long getStartTimestamp() {
        return this.startTimestamp;
    }

    /**
     * @return statisticalType
     */
    public String getStatisticalType() {
        return this.statisticalType;
    }

    /**
     * @return zoneName
     */
    public String getZoneName() {
        return this.zoneName;
    }

    public static final class Builder extends Request.Builder<DescribeInterAuthStatisticsSummaryRequest, Builder> {
        private String direction; 
        private String domainName; 
        private Long endTimestamp; 
        private String growType; 
        private String orderBy; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String period; 
        private String rcode; 
        private String serverRegion; 
        private String sourceType; 
        private Long startTimestamp; 
        private String statisticalType; 
        private String zoneName; 

        private Builder() {
            super();
        } 

        private Builder(DescribeInterAuthStatisticsSummaryRequest request) {
            super(request);
            this.direction = request.direction;
            this.domainName = request.domainName;
            this.endTimestamp = request.endTimestamp;
            this.growType = request.growType;
            this.orderBy = request.orderBy;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.period = request.period;
            this.rcode = request.rcode;
            this.serverRegion = request.serverRegion;
            this.sourceType = request.sourceType;
            this.startTimestamp = request.startTimestamp;
            this.statisticalType = request.statisticalType;
            this.zoneName = request.zoneName;
        } 

        /**
         * <p>The sort direction. Valid values:</p>
         * <ul>
         * <li><p>DESC: descending order. This is the default value.</p>
         * </li>
         * <li><p>ASC: ascending order.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DESC</p>
         */
        public Builder direction(String direction) {
            this.putQueryParameter("Direction", direction);
            this.direction = direction;
            return this;
        }

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder domainName(String domainName) {
            this.putQueryParameter("DomainName", domainName);
            this.domainName = domainName;
            return this;
        }

        /**
         * <p>The end time of the query (timestamp, in milliseconds).</p>
         * <blockquote>
         * <p>Warning: If the query time span is too large and the volume of resolution logs for the queried domain name is too high, the query may time out or return inaccurate results.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1741526400000</p>
         */
        public Builder endTimestamp(Long endTimestamp) {
            this.putQueryParameter("EndTimestamp", endTimestamp);
            this.endTimestamp = endTimestamp;
            return this;
        }

        /**
         * <p>The growth type used in the report for subdomains with sudden spikes or drops in request volume.</p>
         * 
         * <strong>example:</strong>
         * <p>up
         * down</p>
         */
        public Builder growType(String growType) {
            this.putQueryParameter("GrowType", growType);
            this.growType = growType;
            return this;
        }

        /**
         * <p>The sort parameter. Valid values:</p>
         * <ul>
         * <li>createDate: sorts by creation time. If this parameter is empty, the results are sorted by creation time by default.</li>
         * <li>expireDate: sorts by expiration time.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("OrderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The current page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page in a paged query. Maximum value: 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The sampling period. Valid values:</p>
         * <ul>
         * <li><p>DAY: day.</p>
         * </li>
         * <li><p>WEEK: week.</p>
         * </li>
         * <li><p>MONTH: month.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        public Builder period(String period) {
            this.putQueryParameter("Period", period);
            this.period = period;
            return this;
        }

        /**
         * <p>The DNS response code.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder rcode(String rcode) {
            this.putQueryParameter("Rcode", rcode);
            this.rcode = rcode;
            return this;
        }

        /**
         * <p>The region of the resolution cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-southeast-3</p>
         */
        public Builder serverRegion(String serverRegion) {
            this.putQueryParameter("ServerRegion", serverRegion);
            this.serverRegion = serverRegion;
            return this;
        }

        /**
         * <p>The route type. Valid values:</p>
         * <ul>
         * <li>cloud: cloud routes.</li>
         * <li>local: on-premises routes.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>File</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        /**
         * <p>The start time of the query (timestamp, in milliseconds).</p>
         * 
         * <strong>example:</strong>
         * <p>1516779348000</p>
         */
        public Builder startTimestamp(Long startTimestamp) {
            this.putQueryParameter("StartTimestamp", startTimestamp);
            this.startTimestamp = startTimestamp;
            return this;
        }

        /**
         * <p>The type of the statistical metric.</p>
         * 
         * <strong>example:</strong>
         * <p>QTYPE_RATIO
         * Valid values:</p>
         * <ul>
         * <li>QTYPE_RATIO: the proportion of DNS request record types</li>
         * <li>RCODE_DOMAIN: the top domain names with negative responses</li>
         * <li>RCODE_SOURCE_IP: the top source IP addresses for a specific domain name with negative responses</li>
         * <li>REQUEST_ZONE: the ranking of domain name request volumes at the zone level</li>
         * <li>REQUEST_DOMAIN: the ranking of subdomain request volumes at the domain name level</li>
         * <li>SOURCE_REGION: the geographical distribution of request sources</li>
         * <li>SOURCE_ISP: the Internet Service Provider (ISP) distribution of request sources</li>
         * <li>SOURCE_IP: the details of source IP addresses, including region, ISP, and proportion</li>
         * <li>LINE_HIT: the details of resolution line hits</li>
         * <li>LINE_RATIO: the traffic proportion of resolution lines</li>
         * </ul>
         */
        public Builder statisticalType(String statisticalType) {
            this.putQueryParameter("StatisticalType", statisticalType);
            this.statisticalType = statisticalType;
            return this;
        }

        /**
         * <p>The zone name.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder zoneName(String zoneName) {
            this.putQueryParameter("ZoneName", zoneName);
            this.zoneName = zoneName;
            return this;
        }

        @Override
        public DescribeInterAuthStatisticsSummaryRequest build() {
            return new DescribeInterAuthStatisticsSummaryRequest(this);
        } 

    } 

}
