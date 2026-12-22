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
 * {@link DescribeInternetDnsLogsRequest} extends {@link RequestModel}
 *
 * <p>DescribeInternetDnsLogsRequest</p>
 */
public class DescribeInternetDnsLogsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountId")
    private Long accountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainName")
    private String domainName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTimestamp")
    private Long endTimestamp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Module")
    private String module;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PreciseSort")
    private Boolean preciseSort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QueryCondition")
    private String queryCondition;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecursionProtocolType")
    private String recursionProtocolType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTimestamp")
    private Long startTimestamp;

    private DescribeInternetDnsLogsRequest(Builder builder) {
        super(builder);
        this.accountId = builder.accountId;
        this.domainName = builder.domainName;
        this.endTimestamp = builder.endTimestamp;
        this.lang = builder.lang;
        this.module = builder.module;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.preciseSort = builder.preciseSort;
        this.queryCondition = builder.queryCondition;
        this.recursionProtocolType = builder.recursionProtocolType;
        this.startTimestamp = builder.startTimestamp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeInternetDnsLogsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountId
     */
    public Long getAccountId() {
        return this.accountId;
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
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return module
     */
    public String getModule() {
        return this.module;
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
     * @return preciseSort
     */
    public Boolean getPreciseSort() {
        return this.preciseSort;
    }

    /**
     * @return queryCondition
     */
    public String getQueryCondition() {
        return this.queryCondition;
    }

    /**
     * @return recursionProtocolType
     */
    public String getRecursionProtocolType() {
        return this.recursionProtocolType;
    }

    /**
     * @return startTimestamp
     */
    public Long getStartTimestamp() {
        return this.startTimestamp;
    }

    public static final class Builder extends Request.Builder<DescribeInternetDnsLogsRequest, Builder> {
        private Long accountId; 
        private String domainName; 
        private Long endTimestamp; 
        private String lang; 
        private String module; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private Boolean preciseSort; 
        private String queryCondition; 
        private String recursionProtocolType; 
        private Long startTimestamp; 

        private Builder() {
            super();
        } 

        private Builder(DescribeInternetDnsLogsRequest request) {
            super(request);
            this.accountId = request.accountId;
            this.domainName = request.domainName;
            this.endTimestamp = request.endTimestamp;
            this.lang = request.lang;
            this.module = request.module;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.preciseSort = request.preciseSort;
            this.queryCondition = request.queryCondition;
            this.recursionProtocolType = request.recursionProtocolType;
            this.startTimestamp = request.startTimestamp;
        } 

        /**
         * <p>The ID of the dedicated configuration for Public DNS.</p>
         * 
         * <strong>example:</strong>
         * <p>51**4</p>
         */
        public Builder accountId(Long accountId) {
            this.putQueryParameter("AccountId", accountId);
            this.accountId = accountId;
            return this;
        }

        /**
         * <p>The domain name.</p>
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
         * <p>The language of the returned value. Valid values:</p>
         * <ul>
         * <li>zh: Chinese</li>
         * <li>en: English</li>
         * </ul>
         * <p>Default value: en.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The module type. Valid values:</p>
         * <ul>
         * <li>AUTHORITY: Internet authoritative DNS (default).</li>
         * <li>RECURSION: Internet recursive DNS.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AUTHORITY</p>
         */
        public Builder module(String module) {
            this.putQueryParameter("Module", module);
            this.module = module;
            return this;
        }

        /**
         * <p>The page number. Default value: 1.</p>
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
         * <p>The page size for paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Specifies whether to enable precise sorting. The performance of imprecise sorting is higher than that of precise sorting. Default value: FALSE. Valid values:</p>
         * <ul>
         * <li>FALSE: Imprecise sorting.</li>
         * <li>TRUE: Precise sorting.</li>
         * </ul>
         */
        public Builder preciseSort(Boolean preciseSort) {
            this.putQueryParameter("PreciseSort", preciseSort);
            this.preciseSort = preciseSort;
            return this;
        }

        /**
         * <p>The query parameters. Valid values:</p>
         * <ul>
         * <li>sourceIp: The source IP address.</li>
         * <li>queryNameFuzzy: The domain name (fuzzy match).</li>
         * <li>queryType: The record type.</li>
         * <li>value: The DNS resolution result.</li>
         * <li>status: The status.</li>
         * <li>serverIp: The IP address of the DNS server.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;sourceIp&quot;:&quot;59.82.XX.XX&quot;,&quot;queryType&quot;:&quot;A&quot;}</p>
         */
        public Builder queryCondition(String queryCondition) {
            this.putQueryParameter("QueryCondition", queryCondition);
            this.queryCondition = queryCondition;
            return this;
        }

        /**
         * <p>The access protocol type for Internet recursive DNS resolution. Valid values: HTTPDNS and UDP.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTPDNS</p>
         */
        public Builder recursionProtocolType(String recursionProtocolType) {
            this.putQueryParameter("RecursionProtocolType", recursionProtocolType);
            this.recursionProtocolType = recursionProtocolType;
            return this;
        }

        /**
         * <p>The start time of the query. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1738848000000</p>
         */
        public Builder startTimestamp(Long startTimestamp) {
            this.putQueryParameter("StartTimestamp", startTimestamp);
            this.startTimestamp = startTimestamp;
            return this;
        }

        @Override
        public DescribeInternetDnsLogsRequest build() {
            return new DescribeInternetDnsLogsRequest(this);
        } 

    } 

}
