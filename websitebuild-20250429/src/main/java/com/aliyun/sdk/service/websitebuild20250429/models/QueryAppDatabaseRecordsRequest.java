// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link QueryAppDatabaseRecordsRequest} extends {@link RequestModel}
 *
 * <p>QueryAppDatabaseRecordsRequest</p>
 */
public class QueryAppDatabaseRecordsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Cursor")
    private java.util.Map<String, ?> cursor;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filters")
    private java.util.List<java.util.Map<String, ?>> filters;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Include")
    private java.util.List<String> include;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeDeleted")
    private Boolean includeDeleted;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeDeletedChildren")
    private Boolean includeDeletedChildren;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NeedTotal")
    private Boolean needTotal;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private java.util.List<java.util.Map<String, ?>> orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Page")
    private Integer page;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PaginationMode")
    private String paginationMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Select")
    private java.util.List<String> select;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Table")
    private String table;

    private QueryAppDatabaseRecordsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.cursor = builder.cursor;
        this.filters = builder.filters;
        this.include = builder.include;
        this.includeDeleted = builder.includeDeleted;
        this.includeDeletedChildren = builder.includeDeletedChildren;
        this.needTotal = builder.needTotal;
        this.orderBy = builder.orderBy;
        this.page = builder.page;
        this.pageSize = builder.pageSize;
        this.paginationMode = builder.paginationMode;
        this.select = builder.select;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryAppDatabaseRecordsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return cursor
     */
    public java.util.Map<String, ?> getCursor() {
        return this.cursor;
    }

    /**
     * @return filters
     */
    public java.util.List<java.util.Map<String, ?>> getFilters() {
        return this.filters;
    }

    /**
     * @return include
     */
    public java.util.List<String> getInclude() {
        return this.include;
    }

    /**
     * @return includeDeleted
     */
    public Boolean getIncludeDeleted() {
        return this.includeDeleted;
    }

    /**
     * @return includeDeletedChildren
     */
    public Boolean getIncludeDeletedChildren() {
        return this.includeDeletedChildren;
    }

    /**
     * @return needTotal
     */
    public Boolean getNeedTotal() {
        return this.needTotal;
    }

    /**
     * @return orderBy
     */
    public java.util.List<java.util.Map<String, ?>> getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return page
     */
    public Integer getPage() {
        return this.page;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return paginationMode
     */
    public String getPaginationMode() {
        return this.paginationMode;
    }

    /**
     * @return select
     */
    public java.util.List<String> getSelect() {
        return this.select;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    public static final class Builder extends Request.Builder<QueryAppDatabaseRecordsRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private java.util.Map<String, ?> cursor; 
        private java.util.List<java.util.Map<String, ?>> filters; 
        private java.util.List<String> include; 
        private Boolean includeDeleted; 
        private Boolean includeDeletedChildren; 
        private Boolean needTotal; 
        private java.util.List<java.util.Map<String, ?>> orderBy; 
        private Integer page; 
        private Integer pageSize; 
        private String paginationMode; 
        private java.util.List<String> select; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(QueryAppDatabaseRecordsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.cursor = request.cursor;
            this.filters = request.filters;
            this.include = request.include;
            this.includeDeleted = request.includeDeleted;
            this.includeDeletedChildren = request.includeDeletedChildren;
            this.needTotal = request.needTotal;
            this.orderBy = request.orderBy;
            this.page = request.page;
            this.pageSize = request.pageSize;
            this.paginationMode = request.paginationMode;
            this.select = request.select;
            this.table = request.table;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The business ID of the target site. Use a site that the current account has permissions to manage and that has initialized the standard CMS.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261215090000000001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>The starting point for cursor-based pagination. Do not pass this parameter for the first query. For subsequent queries, pass the NextCursor value from the previous page as is, retaining six decimal places for the UTC time.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;UpdatedAt&quot;:&quot;2026-12-15T08:30:20.123456Z&quot;,&quot;Id&quot;:&quot;c45ac3e8-e885-4b8f-91c9-b5b9a3103c21&quot;}</p>
         */
        public Builder cursor(java.util.Map<String, ?> cursor) {
            String cursorShrink = shrink(cursor, "Cursor", "json");
            this.putQueryParameter("Cursor", cursorShrink);
            this.cursor = cursor;
            return this;
        }

        /**
         * <p>The list of filter conditions. Each condition specifies a field (Field), an operator (Op), and a comparison value (Value).</p>
         */
        public Builder filters(java.util.List<java.util.Map<String, ?>> filters) {
            String filtersShrink = shrink(filters, "Filters", "json");
            this.putQueryParameter("Filters", filtersShrink);
            this.filters = filters;
            return this;
        }

        /**
         * <p>The associated data to return simultaneously. For products, you can expand product_skus and product_category_links.</p>
         */
        public Builder include(java.util.List<String> include) {
            String includeShrink = shrink(include, "Include", "json");
            this.putQueryParameter("Include", includeShrink);
            this.include = include;
            return this;
        }

        /**
         * <p>Specifies whether to include soft-deleted primary records. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeDeleted(Boolean includeDeleted) {
            this.putQueryParameter("IncludeDeleted", includeDeleted);
            this.includeDeleted = includeDeleted;
            return this;
        }

        /**
         * <p>Specifies whether to include soft-deleted child records when expanding associated data. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeDeletedChildren(Boolean includeDeletedChildren) {
            this.putQueryParameter("IncludeDeletedChildren", includeDeletedChildren);
            this.includeDeletedChildren = includeDeletedChildren;
            return this;
        }

        /**
         * <p>Specifies whether to count the total number of records that meet the conditions. Standard pagination counts the total by default, while cursor-based pagination does not.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder needTotal(Boolean needTotal) {
            this.putQueryParameter("NeedTotal", needTotal);
            this.needTotal = needTotal;
            return this;
        }

        /**
         * <p>The sorting rules for standard paging. The Direction parameter can be set to asc or desc. Cursor-based paging is fixed in ascending order by update time and primary key.</p>
         */
        public Builder orderBy(java.util.List<java.util.Map<String, ?>> orderBy) {
            String orderByShrink = shrink(orderBy, "OrderBy", "json");
            this.putQueryParameter("OrderBy", orderByShrink);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The page number for standard pagination. Pages start from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder page(Integer page) {
            this.putQueryParameter("Page", page);
            this.page = page;
            return this;
        }

        /**
         * <p>The number of records per page. Default value: 20. Standard pagination supports up to 200 records per page, and cursor-based pagination supports up to 500 records per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The pagination mode. offset queries by page number, and cursor queries by cursor. Default value: offset.</p>
         * 
         * <strong>example:</strong>
         * <p>offset</p>
         */
        public Builder paginationMode(String paginationMode) {
            this.putQueryParameter("PaginationMode", paginationMode);
            this.paginationMode = paginationMode;
            return this;
        }

        /**
         * <p>The list of field names to return. When synchronizing records with versions, we recommend including id, revision, and updated_at.</p>
         */
        public Builder select(java.util.List<String> select) {
            String selectShrink = shrink(select, "Select", "json");
            this.putQueryParameter("Select", selectShrink);
            this.select = select;
            return this;
        }

        /**
         * <p>The name of the site content table. Use lowercase table names. The available options depend on the operation. For example, products represents commodities.</p>
         * 
         * <strong>example:</strong>
         * <p>products</p>
         */
        public Builder table(String table) {
            this.putQueryParameter("Table", table);
            this.table = table;
            return this;
        }

        @Override
        public QueryAppDatabaseRecordsRequest build() {
            return new QueryAppDatabaseRecordsRequest(this);
        } 

    } 

}
