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
 * {@link ListPeriodicTasksRequest} extends {@link RequestModel}
 *
 * <p>ListPeriodicTasksRequest</p>
 */
public class ListPeriodicTasksRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("marker")
    private String marker;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxItem")
    private Integer maxItem;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("order")
    private Boolean order;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schema")
    private String schema;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sortField")
    private String sortField;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("taskNamePrefix")
    private String taskNamePrefix;

    private ListPeriodicTasksRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.marker = builder.marker;
        this.maxItem = builder.maxItem;
        this.order = builder.order;
        this.schema = builder.schema;
        this.sortField = builder.sortField;
        this.status = builder.status;
        this.taskNamePrefix = builder.taskNamePrefix;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPeriodicTasksRequest create() {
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
     * @return marker
     */
    public String getMarker() {
        return this.marker;
    }

    /**
     * @return maxItem
     */
    public Integer getMaxItem() {
        return this.maxItem;
    }

    /**
     * @return order
     */
    public Boolean getOrder() {
        return this.order;
    }

    /**
     * @return schema
     */
    public String getSchema() {
        return this.schema;
    }

    /**
     * @return sortField
     */
    public String getSortField() {
        return this.sortField;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return taskNamePrefix
     */
    public String getTaskNamePrefix() {
        return this.taskNamePrefix;
    }

    public static final class Builder extends Request.Builder<ListPeriodicTasksRequest, Builder> {
        private String project; 
        private String marker; 
        private Integer maxItem; 
        private Boolean order; 
        private String schema; 
        private String sortField; 
        private String status; 
        private String taskNamePrefix; 

        private Builder() {
            super();
        } 

        private Builder(ListPeriodicTasksRequest request) {
            super(request);
            this.project = request.project;
            this.marker = request.marker;
            this.maxItem = request.maxItem;
            this.order = request.order;
            this.schema = request.schema;
            this.sortField = request.sortField;
            this.status = request.status;
            this.taskNamePrefix = request.taskNamePrefix;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * marker.
         */
        public Builder marker(String marker) {
            this.putQueryParameter("marker", marker);
            this.marker = marker;
            return this;
        }

        /**
         * maxItem.
         */
        public Builder maxItem(Integer maxItem) {
            this.putQueryParameter("maxItem", maxItem);
            this.maxItem = maxItem;
            return this;
        }

        /**
         * order.
         */
        public Builder order(Boolean order) {
            this.putQueryParameter("order", order);
            this.order = order;
            return this;
        }

        /**
         * schema.
         */
        public Builder schema(String schema) {
            this.putQueryParameter("schema", schema);
            this.schema = schema;
            return this;
        }

        /**
         * sortField.
         */
        public Builder sortField(String sortField) {
            this.putQueryParameter("sortField", sortField);
            this.sortField = sortField;
            return this;
        }

        /**
         * status.
         */
        public Builder status(String status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * taskNamePrefix.
         */
        public Builder taskNamePrefix(String taskNamePrefix) {
            this.putQueryParameter("taskNamePrefix", taskNamePrefix);
            this.taskNamePrefix = taskNamePrefix;
            return this;
        }

        @Override
        public ListPeriodicTasksRequest build() {
            return new ListPeriodicTasksRequest(this);
        } 

    } 

}
