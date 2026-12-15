// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link ListContextModelsRequest} extends {@link RequestModel}
 *
 * <p>ListContextModelsRequest</p>
 */
public class ListContextModelsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("keyword")
    private String keyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("page")
    private Long page;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("projectName")
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("size")
    @com.aliyun.core.annotation.Validation(maximum = 1000, minimum = 1)
    private Long size;

    private ListContextModelsRequest(Builder builder) {
        super(builder);
        this.keyword = builder.keyword;
        this.name = builder.name;
        this.page = builder.page;
        this.projectName = builder.projectName;
        this.size = builder.size;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListContextModelsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return keyword
     */
    public String getKeyword() {
        return this.keyword;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return page
     */
    public Long getPage() {
        return this.page;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return size
     */
    public Long getSize() {
        return this.size;
    }

    public static final class Builder extends Request.Builder<ListContextModelsRequest, Builder> {
        private String keyword; 
        private String name; 
        private Long page; 
        private String projectName; 
        private Long size; 

        private Builder() {
            super();
        } 

        private Builder(ListContextModelsRequest request) {
            super(request);
            this.keyword = request.keyword;
            this.name = request.name;
            this.page = request.page;
            this.projectName = request.projectName;
            this.size = request.size;
        } 

        /**
         * <p>The keyword used for fuzzy filtering. This parameter matches the name, display name, and description.</p>
         * 
         * <strong>example:</strong>
         * <p>order</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>The keyword used for fuzzy filtering by name. This parameter matches only the name and does not match the description. It can be combined with the keyword parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>order</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The page number. The value starts from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder page(Long page) {
            this.putQueryParameter("page", page);
            this.page = page;
            return this;
        }

        /**
         * <p>Queries by reference relationship. Only ContextModel resources that reference the specified project in <code>sources</code> are returned. This parameter is used to check which ContextModel resources reference a specific project. <strong>The value must be the full project name and is processed by exact match without fuzzy matching.</strong> For example, if you specify <code>order-prod</code>, models that only reference <code>order-prod-canary</code> are not returned. The value must be a valid project name. Otherwise, a 400 error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-app-logs</p>
         */
        public Builder projectName(String projectName) {
            this.putQueryParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The number of ContextModel resources to return on each page. Valid values: 1 to 1000.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder size(Long size) {
            this.putQueryParameter("size", size);
            this.size = size;
            return this;
        }

        @Override
        public ListContextModelsRequest build() {
            return new ListContextModelsRequest(this);
        } 

    } 

}
