// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeAssetListRequest} extends {@link RequestModel}
 *
 * <p>DescribeAssetListRequest</p>
 */
public class DescribeAssetListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FilterConditions")
    private String filterConditions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    private DescribeAssetListRequest(Builder builder) {
        super(builder);
        this.currentPage = builder.currentPage;
        this.filterConditions = builder.filterConditions;
        this.lang = builder.lang;
        this.pageSize = builder.pageSize;
        this.sourceIp = builder.sourceIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAssetListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return filterConditions
     */
    public String getFilterConditions() {
        return this.filterConditions;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    public static final class Builder extends Request.Builder<DescribeAssetListRequest, Builder> {
        private Integer currentPage; 
        private String filterConditions; 
        private String lang; 
        private Integer pageSize; 
        private String sourceIp; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAssetListRequest request) {
            super(request);
            this.currentPage = request.currentPage;
            this.filterConditions = request.filterConditions;
            this.lang = request.lang;
            this.pageSize = request.pageSize;
            this.sourceIp = request.sourceIp;
        } 

        /**
         * <p>The page number of the current page. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The advanced filter conditions. The value is a JSON string. Supported keys: <strong>assetType</strong> (the machine_type encoding of the asset type, multiple values separated by commas), <strong>tag</strong> (the tag ID, multiple values separated by commas), <strong>safeStatus</strong> (healthCheck for baseline risks, vul for vulnerabilities, or suspicious for alerts, used to filter risky assets), <strong>region</strong> (the region, multiple values separated by commas), <strong>clientStatus</strong> (online, offline, or pause, multiple values separated by commas), <strong>groupId</strong> (the group ID, multiple values separated by commas), <strong>os</strong> (linux or windows, multiple values separated by commas), <strong>remark</strong> (fuzzy match for public or private IP addresses or instance names), <strong>status</strong> (the running status of the instance, such as Running), and <strong>importentAssetName</strong> (the enumeration constant name for importance: IMPORTANTASSETCODE, GENERALASSETCODE, or TESTASSETCODE).</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;assetType&quot;:&quot;0&quot;,&quot;clientStatus&quot;:&quot;online&quot;}</p>
         */
        public Builder filterConditions(String filterConditions) {
            this.putQueryParameter("FilterConditions", filterConditions);
            this.filterConditions = filterConditions;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese</li>
         * <li><strong>en</strong>: English</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The number of entries to return on each page. Default value: 10.</p>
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
         * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically obtains the value.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.XXX.XXX</p>
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        @Override
        public DescribeAssetListRequest build() {
            return new DescribeAssetListRequest(this);
        } 

    } 

}
