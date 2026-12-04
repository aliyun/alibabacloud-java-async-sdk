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
 * {@link ListAutoMvByProjectRequest} extends {@link RequestModel}
 *
 * <p>ListAutoMvByProjectRequest</p>
 */
public class ListAutoMvByProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("from")
    @com.aliyun.core.annotation.Validation(required = true)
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
    @com.aliyun.core.annotation.NameInMap("to")
    @com.aliyun.core.annotation.Validation(required = true)
    private String to;

    private ListAutoMvByProjectRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.from = builder.from;
        this.order = builder.order;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.sortField = builder.sortField;
        this.to = builder.to;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAutoMvByProjectRequest create() {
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
     * @return to
     */
    public String getTo() {
        return this.to;
    }

    public static final class Builder extends Request.Builder<ListAutoMvByProjectRequest, Builder> {
        private String project; 
        private String from; 
        private String order; 
        private Long pageNumber; 
        private Long pageSize; 
        private String sortField; 
        private String to; 

        private Builder() {
            super();
        } 

        private Builder(ListAutoMvByProjectRequest request) {
            super(request);
            this.project = request.project;
            this.from = request.from;
            this.order = request.order;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.sortField = request.sortField;
            this.to = request.to;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The start date for the statistics. The format is yyyyMMdd, and this date is included.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20260101</p>
         */
        public Builder from(String from) {
            this.putQueryParameter("from", from);
            this.from = from;
            return this;
        }

        /**
         * <p>The sort order. Valid values: asc for ascending order and desc for descending order. Default value: desc.</p>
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
         * <p>The sort field. Valid values: count, savedCu, savedCalculation, savedTime, createTime, and costStorage. Default value: count.</p>
         * 
         * <strong>example:</strong>
         * <p>count</p>
         */
        public Builder sortField(String sortField) {
            this.putQueryParameter("sortField", sortField);
            this.sortField = sortField;
            return this;
        }

        /**
         * <p>The end date for the statistics. The format is yyyyMMdd, and this date is included. The value cannot be earlier than the value of the from parameter.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20260107</p>
         */
        public Builder to(String to) {
            this.putQueryParameter("to", to);
            this.to = to;
            return this;
        }

        @Override
        public ListAutoMvByProjectRequest build() {
            return new ListAutoMvByProjectRequest(this);
        } 

    } 

}
