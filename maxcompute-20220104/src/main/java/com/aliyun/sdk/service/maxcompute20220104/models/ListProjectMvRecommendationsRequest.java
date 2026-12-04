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
 * {@link ListProjectMvRecommendationsRequest} extends {@link RequestModel}
 *
 * <p>ListProjectMvRecommendationsRequest</p>
 */
public class ListProjectMvRecommendationsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("from")
    private String from;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("order")
    private String order;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sortField")
    private String sortField;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tableName")
    private String tableName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("to")
    private String to;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private ListProjectMvRecommendationsRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.from = builder.from;
        this.order = builder.order;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.sortField = builder.sortField;
        this.tableName = builder.tableName;
        this.to = builder.to;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListProjectMvRecommendationsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return from
     */
    public String getFrom() {
        return this.from;
    }

    /**
     * @return order
     */
    public String getOrder() {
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
     * @return sortField
     */
    public String getSortField() {
        return this.sortField;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * @return to
     */
    public String getTo() {
        return this.to;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<ListProjectMvRecommendationsRequest, Builder> {
        private String projectName; 
        private String from; 
        private String order; 
        private Long pageNumber; 
        private Long pageSize; 
        private String sortField; 
        private String tableName; 
        private String to; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(ListProjectMvRecommendationsRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.from = request.from;
            this.order = request.order;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.sortField = request.sortField;
            this.tableName = request.tableName;
            this.to = request.to;
            this.type = request.type;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The start date for the recommendation analysis. The format is yyyyMMdd.</p>
         * 
         * <strong>example:</strong>
         * <p>20261120</p>
         */
        public Builder from(String from) {
            this.putQueryParameter("from", from);
            this.from = from;
            return this;
        }

        /**
         * <p>The sort order. Valid values: asc for ascending order, and desc for descending order. Default value: desc.</p>
         * 
         * <strong>example:</strong>
         * <p>desc</p>
         */
        public Builder order(String order) {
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
         * <p>The number of entries per page. The value must be a positive integer. Default value: 10.</p>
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
         * <p>The field used for sorting. Valid values: score, level, inputSize, complexity, calculation, affectInstanceCount, and ds. Default value: score.</p>
         * 
         * <strong>example:</strong>
         * <p>score</p>
         */
        public Builder sortField(String sortField) {
            this.putQueryParameter("sortField", sortField);
            this.sortField = sortField;
            return this;
        }

        /**
         * <p>The filter condition for source tables. Separate multiple table names with commas.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project.default.sales</p>
         */
        public Builder tableName(String tableName) {
            this.putQueryParameter("tableName", tableName);
            this.tableName = tableName;
            return this;
        }

        /**
         * <p>The end date for the recommendation analysis. The format is yyyyMMdd.</p>
         * 
         * <strong>example:</strong>
         * <p>20261124</p>
         */
        public Builder to(String to) {
            this.putQueryParameter("to", to);
            this.to = to;
            return this;
        }

        /**
         * <p>The operation types of the recommended SQL statements. A value of join indicates a join operation, and a value of aggregate indicates an aggregation operation. Separate multiple types with commas.</p>
         * 
         * <strong>example:</strong>
         * <p>aggregate</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("type", type);
            this.type = type;
            return this;
        }

        @Override
        public ListProjectMvRecommendationsRequest build() {
            return new ListProjectMvRecommendationsRequest(this);
        } 

    } 

}
