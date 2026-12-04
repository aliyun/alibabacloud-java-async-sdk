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
 * {@link ListUsersInfoByProjectRequest} extends {@link RequestModel}
 *
 * <p>ListUsersInfoByProjectRequest</p>
 */
public class ListUsersInfoByProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("marker")
    private String marker;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxItem")
    private Integer maxItem;

    private ListUsersInfoByProjectRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.marker = builder.marker;
        this.maxItem = builder.maxItem;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListUsersInfoByProjectRequest create() {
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

    public static final class Builder extends Request.Builder<ListUsersInfoByProjectRequest, Builder> {
        private String projectName; 
        private String marker; 
        private Integer maxItem; 

        private Builder() {
            super();
        } 

        private Builder(ListUsersInfoByProjectRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.marker = request.marker;
            this.maxItem = request.maxItem;
        } 

        /**
         * <p>The name of the MaxCompute project to query.</p>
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
         * <p>The pagination cursor reserved for compatibility with existing calls. The current implementation does not split results based on this value.</p>
         * 
         * <strong>example:</strong>
         * <p>example_marker</p>
         */
        public Builder marker(String marker) {
            this.putQueryParameter("marker", marker);
            this.marker = marker;
            return this;
        }

        /**
         * <p>The page size parameter reserved for compatibility with existing calls. Default value: 10. The value must be greater than 0 when specified. The current implementation does not truncate the list based on this value.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxItem(Integer maxItem) {
            this.putQueryParameter("maxItem", maxItem);
            this.maxItem = maxItem;
            return this;
        }

        @Override
        public ListUsersInfoByProjectRequest build() {
            return new ListUsersInfoByProjectRequest(this);
        } 

    } 

}
