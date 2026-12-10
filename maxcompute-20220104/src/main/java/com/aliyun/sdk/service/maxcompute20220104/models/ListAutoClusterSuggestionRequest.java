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
 * {@link ListAutoClusterSuggestionRequest} extends {@link RequestModel}
 *
 * <p>ListAutoClusterSuggestionRequest</p>
 */
public class ListAutoClusterSuggestionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("date")
    private String date;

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
    @com.aliyun.core.annotation.NameInMap("sortField")
    private String sortField;

    private ListAutoClusterSuggestionRequest(Builder builder) {
        super(builder);
        this.date = builder.date;
        this.order = builder.order;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.sortField = builder.sortField;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAutoClusterSuggestionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return date
     */
    public String getDate() {
        return this.date;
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
     * @return sortField
     */
    public String getSortField() {
        return this.sortField;
    }

    public static final class Builder extends Request.Builder<ListAutoClusterSuggestionRequest, Builder> {
        private String date; 
        private Boolean order; 
        private Long pageNumber; 
        private Long pageSize; 
        private String sortField; 

        private Builder() {
            super();
        } 

        private Builder(ListAutoClusterSuggestionRequest request) {
            super(request);
            this.date = request.date;
            this.order = request.order;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.sortField = request.sortField;
        } 

        /**
         * <p>The date of the analysis batch, in the yyyyMMdd format. If this parameter is not specified, the latest batch of the corresponding dataset is used.</p>
         * 
         * <strong>example:</strong>
         * <p>20251123</p>
         */
        public Builder date(String date) {
            this.putQueryParameter("date", date);
            this.date = date;
            return this;
        }

        /**
         * <p>The sort order. Valid values:</p>
         * <ul>
         * <li>true: Ascending order.</li>
         * <li>false: Descending order.
         * Default value: false.</li>
         * </ul>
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
         * <p>The sort field. Valid values: <code>score</code>, <code>savedShuffle</code>, and <code>bucketNum</code>. Default value: <code>score</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>score</p>
         */
        public Builder sortField(String sortField) {
            this.putQueryParameter("sortField", sortField);
            this.sortField = sortField;
            return this;
        }

        @Override
        public ListAutoClusterSuggestionRequest build() {
            return new ListAutoClusterSuggestionRequest(this);
        } 

    } 

}
