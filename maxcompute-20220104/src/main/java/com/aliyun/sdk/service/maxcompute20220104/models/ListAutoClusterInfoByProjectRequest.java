// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListAutoClusterInfoByProjectRequest} extends {@link RequestModel}
 *
 * <p>ListAutoClusterInfoByProjectRequest</p>
 */
public class ListAutoClusterInfoByProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("order")
    private Boolean order;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schema")
    private String schema;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sinceCreated")
    private Boolean sinceCreated;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sortField")
    private String sortField;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("table")
    private String table;

    private ListAutoClusterInfoByProjectRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.order = builder.order;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.schema = builder.schema;
        this.sinceCreated = builder.sinceCreated;
        this.sortField = builder.sortField;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAutoClusterInfoByProjectRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return order
     */
    public Boolean getOrder() {
        return this.order;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return schema
     */
    public String getSchema() {
        return this.schema;
    }

    /**
     * @return sinceCreated
     */
    public Boolean getSinceCreated() {
        return this.sinceCreated;
    }

    /**
     * @return sortField
     */
    public String getSortField() {
        return this.sortField;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    public static final class Builder extends Request.Builder<ListAutoClusterInfoByProjectRequest, Builder> {
        private String project; 
        private Boolean order; 
        private Long pageNumber; 
        private Long pageSize; 
        private String schema; 
        private Boolean sinceCreated; 
        private String sortField; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(ListAutoClusterInfoByProjectRequest request) {
            super(request);
            this.project = request.project;
            this.order = request.order;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.schema = request.schema;
            this.sinceCreated = request.sinceCreated;
            this.sortField = request.sortField;
            this.table = request.table;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_prod</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>Specifies the sort order. A value of true indicates ascending order. A value of false indicates descending order. Default value: false.</p>
         */
        public Builder order(Boolean order) {
            this.putQueryParameter("order", order);
            this.order = order;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.putQueryParameter("pageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("pageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The name of the schema to which the table belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        public Builder schema(String schema) {
            this.putQueryParameter("schema", schema);
            this.schema = schema;
            return this;
        }

        /**
         * <p>Specifies the scope of benefit statistics. A value of false indicates that the daily benefits in the latest batch of data are retrieved. A value of true indicates that the cumulative benefits after clustering is applied are calculated. Default value: false.</p>
         */
        public Builder sinceCreated(Boolean sinceCreated) {
            this.putQueryParameter("sinceCreated", sinceCreated);
            this.sinceCreated = sinceCreated;
            return this;
        }

        /**
         * <p>The sort field. Valid values: savedTime, savedCu, savedShuffle, benefitJobCount, and date. Default value: savedCu.</p>
         * 
         * <strong>example:</strong>
         * <p>savedCu</p>
         */
        public Builder sortField(String sortField) {
            this.putQueryParameter("sortField", sortField);
            this.sortField = sortField;
            return this;
        }

        /**
         * <p>The name of the MaxCompute table.</p>
         * 
         * <strong>example:</strong>
         * <p>order_detail</p>
         */
        public Builder table(String table) {
            this.putQueryParameter("table", table);
            this.table = table;
            return this;
        }

        @Override
        public ListAutoClusterInfoByProjectRequest build() {
            return new ListAutoClusterInfoByProjectRequest(this);
        } 

    } 

}
