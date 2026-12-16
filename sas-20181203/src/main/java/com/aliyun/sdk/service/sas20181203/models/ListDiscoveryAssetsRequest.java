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
 * {@link ListDiscoveryAssetsRequest} extends {@link RequestModel}
 *
 * <p>ListDiscoveryAssetsRequest</p>
 */
public class ListDiscoveryAssetsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Category")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer category;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Criteria")
    private String criteria;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupByRoot")
    private Boolean groupByRoot;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 200)
    private Integer pageSize;

    private ListDiscoveryAssetsRequest(Builder builder) {
        super(builder);
        this.category = builder.category;
        this.criteria = builder.criteria;
        this.currentPage = builder.currentPage;
        this.groupByRoot = builder.groupByRoot;
        this.lang = builder.lang;
        this.pageSize = builder.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDiscoveryAssetsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return category
     */
    public Integer getCategory() {
        return this.category;
    }

    /**
     * @return criteria
     */
    public String getCriteria() {
        return this.criteria;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return groupByRoot
     */
    public Boolean getGroupByRoot() {
        return this.groupByRoot;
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

    public static final class Builder extends Request.Builder<ListDiscoveryAssetsRequest, Builder> {
        private Integer category; 
        private String criteria; 
        private Integer currentPage; 
        private Boolean groupByRoot; 
        private String lang; 
        private Integer pageSize; 

        private Builder() {
            super();
        } 

        private Builder(ListDiscoveryAssetsRequest request) {
            super(request);
            this.category = request.category;
            this.criteria = request.criteria;
            this.currentPage = request.currentPage;
            this.groupByRoot = request.groupByRoot;
            this.lang = request.lang;
            this.pageSize = request.pageSize;
        } 

        /**
         * <p>The asset category. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Subdomain.</li>
         * <li><strong>1</strong>: IP address.</li>
         * <li><strong>2</strong>: Certificate.</li>
         * <li><strong>3</strong>: Domain name details.</li>
         * <li><strong>4</strong>: IP address details.</li>
         * <li><strong>5</strong>: Cloud resource.</li>
         * <li><strong>6</strong>: Cloud asset associated with an IP address.</li>
         * <li><strong>7</strong>: Website. For domain name resources with values from 20 to 24, use the GetDiscoveryAsset operation.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder category(Integer category) {
            this.putQueryParameter("Category", category);
            this.category = category;
            return this;
        }

        /**
         * <p>The filter conditions. This parameter is a JSON array string. Each element contains name, value, and logicalExp (AND or OR, default is AND). The supported name values vary based on the Category. In the subdomain scenario, supported names include Scope, Source, Status, SubDomain, RootDomain, RelatedIp, Reg, CreateTime, ExpireTime, Grouped, OrderBy, Order, TagIdList, and IdList. In other scenarios, supported names include RootDomain, SubDomain, RelatedIp, IP, Port, ISP, Status, LicenseStatus, CreateTime, ExpireTime, OrderBy, Order, InstanceId, TagIdList, WebUrl, and WebName. The value for CreateTime and ExpireTime is a binary array of start and end millisecond timestamps.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;name&quot;:&quot;SubDomain&quot;,&quot;value&quot;:&quot;<a href="http://www.example.test%22%7D%5D">www.example.test&quot;}]</a></p>
         */
        public Builder criteria(String criteria) {
            this.putQueryParameter("Criteria", criteria);
            this.criteria = criteria;
            return this;
        }

        /**
         * <p>The current page number for pagination. Default value: 1.</p>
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
         * <p>Specifies whether to group assets by root domain name. The server in the current version does not consume this parameter. The actual grouping is controlled by the Grouped condition in Criteria.</p>
         */
        public Builder groupByRoot(Boolean groupByRoot) {
            this.putQueryParameter("GroupByRoot", groupByRoot);
            this.groupByRoot = groupByRoot;
            return this;
        }

        /**
         * <p>The language type for the request and response messages. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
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
         * <p>The number of entries to return on each page for pagination. Valid values: 1 to 200. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        @Override
        public ListDiscoveryAssetsRequest build() {
            return new ListDiscoveryAssetsRequest(this);
        } 

    } 

}
