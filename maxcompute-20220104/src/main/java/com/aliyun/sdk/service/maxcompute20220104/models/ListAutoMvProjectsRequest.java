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
 * {@link ListAutoMvProjectsRequest} extends {@link RequestModel}
 *
 * <p>ListAutoMvProjectsRequest</p>
 */
public class ListAutoMvProjectsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("marker")
    private String marker;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxItem")
    private Integer maxItem;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("prefix")
    private String prefix;

    private ListAutoMvProjectsRequest(Builder builder) {
        super(builder);
        this.marker = builder.marker;
        this.maxItem = builder.maxItem;
        this.prefix = builder.prefix;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAutoMvProjectsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return prefix
     */
    public String getPrefix() {
        return this.prefix;
    }

    public static final class Builder extends Request.Builder<ListAutoMvProjectsRequest, Builder> {
        private String marker; 
        private Integer maxItem; 
        private String prefix; 

        private Builder() {
            super();
        } 

        private Builder(ListAutoMvProjectsRequest request) {
            super(request);
            this.marker = request.marker;
            this.maxItem = request.maxItem;
            this.prefix = request.prefix;
        } 

        /**
         * <p>The pagination cursor. Use the marker returned from the previous page. You can omit this parameter for the first query.</p>
         * 
         * <strong>example:</strong>
         * <p>example_next_marker</p>
         */
        public Builder marker(String marker) {
            this.putQueryParameter("marker", marker);
            this.marker = marker;
            return this;
        }

        /**
         * <p>The maximum number of projects to return on a single page. The value must be a positive integer. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxItem(Integer maxItem) {
            this.putQueryParameter("maxItem", maxItem);
            this.maxItem = maxItem;
            return this;
        }

        /**
         * <p>The project name prefix.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder prefix(String prefix) {
            this.putQueryParameter("prefix", prefix);
            this.prefix = prefix;
            return this;
        }

        @Override
        public ListAutoMvProjectsRequest build() {
            return new ListAutoMvProjectsRequest(this);
        } 

    } 

}
