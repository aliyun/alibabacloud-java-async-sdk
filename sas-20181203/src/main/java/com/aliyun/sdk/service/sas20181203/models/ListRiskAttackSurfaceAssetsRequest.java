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
 * {@link ListRiskAttackSurfaceAssetsRequest} extends {@link RequestModel}
 *
 * <p>ListRiskAttackSurfaceAssetsRequest</p>
 */
public class ListRiskAttackSurfaceAssetsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Criteria")
    private String criteria;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Order")
    private String order;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 200)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    private ListRiskAttackSurfaceAssetsRequest(Builder builder) {
        super(builder);
        this.criteria = builder.criteria;
        this.currentPage = builder.currentPage;
        this.endTime = builder.endTime;
        this.order = builder.order;
        this.orderBy = builder.orderBy;
        this.pageSize = builder.pageSize;
        this.startTime = builder.startTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListRiskAttackSurfaceAssetsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return order
     */
    public String getOrder() {
        return this.order;
    }

    /**
     * @return orderBy
     */
    public String getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    public static final class Builder extends Request.Builder<ListRiskAttackSurfaceAssetsRequest, Builder> {
        private String criteria; 
        private Integer currentPage; 
        private Long endTime; 
        private String order; 
        private String orderBy; 
        private Integer pageSize; 
        private Long startTime; 

        private Builder() {
            super();
        } 

        private Builder(ListRiskAttackSurfaceAssetsRequest request) {
            super(request);
            this.criteria = request.criteria;
            this.currentPage = request.currentPage;
            this.endTime = request.endTime;
            this.order = request.order;
            this.orderBy = request.orderBy;
            this.pageSize = request.pageSize;
            this.startTime = request.startTime;
        } 

        /**
         * <p>The advanced filter conditions in JSON string format. The structure is {&quot;combinator&quot;:&quot;AND or OR&quot;,&quot;rules&quot;:[{&quot;name&quot;:&quot;filter key&quot;,&quot;value&quot;:&quot;filter value&quot;}]}. Rules can be nested. Supported filter keys:</p>
         * <ul>
         * <li><strong>publicIpConnection</strong>: The public IP address connection.</li>
         * <li><strong>vendor</strong>: The vendor code.</li>
         * <li><strong>instanceName</strong>: The instance name. Fuzzy match is supported.</li>
         * <li><strong>instanceId</strong>: The instance ID. Fuzzy match is supported.</li>
         * <li><strong>AssetTypeKey</strong>: The asset type key in the format of vendor_@_assetType.</li>
         * <li><strong>regionId</strong>: The region ID.</li>
         * <li><strong>Tags</strong>: The risk tag names. Separate multiple tags with commas (,).</li>
         * <li><strong>id</strong>: The ID of the risky asset record.</li>
         * <li><strong>vertexPkey</strong>: The primary key of the graph vertex.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;combinator&quot;:&quot;AND&quot;,&quot;rules&quot;:[{&quot;name&quot;:&quot;vendor&quot;,&quot;value&quot;:&quot;0&quot;}]}</p>
         */
        public Builder criteria(String criteria) {
            this.putQueryParameter("Criteria", criteria);
            this.criteria = criteria;
            return this;
        }

        /**
         * <p>The number of the page to return. Default value: 1.</p>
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
         * <p>The reserved parameter. The server does not use this parameter in the current version. Specifying this parameter does not take effect or affect the filtering results.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The sort order. This parameter is used together with OrderBy. Valid values:</p>
         * <ul>
         * <li><strong>ASC</strong>: Ascending order.</li>
         * <li><strong>DESC</strong>: Descending order.
         * Values are case-insensitive. If OrderBy or Order is empty or invalid, the default sort order applies. The default sort order sorts results by asset score in descending order and then by record ID in ascending order.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DESC</p>
         */
        public Builder order(String order) {
            this.putQueryParameter("Order", order);
            this.order = order;
            return this;
        }

        /**
         * <p>The sort field. Only <strong>PathCnt</strong> is supported. This value sorts results by the number of reachable attack paths. Other values fall back to the default sort order, which sorts results by asset score in descending order and then by record ID in ascending order.</p>
         * 
         * <strong>example:</strong>
         * <p>PathCnt</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("OrderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The maximum number of entries to return per page in a paging query. Default value: <strong>10</strong>. Maximum value: 200.</p>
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
         * <p>The reserved parameter. The server does not use this parameter in the current version. Specifying this parameter does not take effect or affect the filtering results.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        @Override
        public ListRiskAttackSurfaceAssetsRequest build() {
            return new ListRiskAttackSurfaceAssetsRequest(this);
        } 

    } 

}
