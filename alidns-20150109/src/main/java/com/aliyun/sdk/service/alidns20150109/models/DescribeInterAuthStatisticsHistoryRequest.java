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
 * {@link DescribeInterAuthStatisticsHistoryRequest} extends {@link RequestModel}
 *
 * <p>DescribeInterAuthStatisticsHistoryRequest</p>
 */
public class DescribeInterAuthStatisticsHistoryRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainName")
    private String domainName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTimestamp")
    private Long endTimestamp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Rcode")
    private String rcode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerRegion")
    private String serverRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTimestamp")
    private Long startTimestamp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StatisticalType")
    private String statisticalType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneName")
    private String zoneName;

    private DescribeInterAuthStatisticsHistoryRequest(Builder builder) {
        super(builder);
        this.domainName = builder.domainName;
        this.endTimestamp = builder.endTimestamp;
        this.rcode = builder.rcode;
        this.serverRegion = builder.serverRegion;
        this.startTimestamp = builder.startTimestamp;
        this.statisticalType = builder.statisticalType;
        this.zoneName = builder.zoneName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeInterAuthStatisticsHistoryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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

    public static final class Builder extends Request.Builder<DescribeInterAuthStatisticsHistoryRequest, Builder> {
        private String domainName; 
        private Long endTimestamp; 
        private String rcode; 
        private String serverRegion; 
        private Long startTimestamp; 
        private String statisticalType; 
        private String zoneName; 

        private Builder() {
            super();
        } 

        private Builder(DescribeInterAuthStatisticsHistoryRequest request) {
            super(request);
            this.domainName = request.domainName;
            this.endTimestamp = request.endTimestamp;
            this.rcode = request.rcode;
            this.serverRegion = request.serverRegion;
            this.startTimestamp = request.startTimestamp;
            this.statisticalType = request.statisticalType;
            this.zoneName = request.zoneName;
        } 

        /**
         * <p>The domain name. Subdomain resolution statistics are supported. &lt;props=&quot;china&quot;&gt;You can call the <a href="https://www.alibabacloud.com/help/en/dns/api-alidns-2015-01-09-describedomains">DescribeDomains</a> operation to obtain the domain name.
         * &lt;props=&quot;intl&quot;&gt;You can call the <a href="https://www.alibabacloud.com/help/zh/dns/api-alidns-2015-01-09-describedomains?spm=a2c63.p38356.help-menu-search-29697.d_0">DescribeDomains</a> operation to obtain the domain name.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        public Builder domainName(String domainName) {
            this.putQueryParameter("DomainName", domainName);
            this.domainName = domainName;
            return this;
        }

        /**
         * <p>The end time of the query. The value is a timestamp in milliseconds.</p>
         * <blockquote>
         * <p>Warning: If the query time span is large and the volume of DNS resolution logs for the queried domain name is excessive, the query may time out or return inaccurate results.</p>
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
         * <p>The region of the DNS resolution cluster.</p>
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
         * <p>The start time of the query. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1474335170000</p>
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
         * <p>PROTOCOL
         * Others:
         * PROTOCOL: statistics on DNS requests by UDP and TCP protocols (only for global domain name statistics)
         * QTYPE: distribution of DNS request record types, such as A, AAAA, CNAME, and MX
         * RCODE: statistics on DNS negative responses
         * SUCCESS_RATIO: average DNS resolution success rate (Resolution success rate = Number of valid responses matching the requested record type (QTYPE) / Total number of resolutions)
         * REQUEST: statistics on DNS request volume, showing the QPS trend</p>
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
        public DescribeInterAuthStatisticsHistoryRequest build() {
            return new DescribeInterAuthStatisticsHistoryRequest(this);
        } 

    } 

}
