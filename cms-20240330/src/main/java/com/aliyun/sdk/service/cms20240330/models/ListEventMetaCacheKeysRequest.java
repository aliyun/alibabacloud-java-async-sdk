// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListEventMetaCacheKeysRequest} extends {@link RequestModel}
 *
 * <p>ListEventMetaCacheKeysRequest</p>
 */
public class ListEventMetaCacheKeysRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("fieldType")
    private String fieldType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("keyword")
    private String keyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private ListEventMetaCacheKeysRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.fieldType = builder.fieldType;
        this.keyword = builder.keyword;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEventMetaCacheKeysRequest create() {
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
     * @return fieldType
     */
    public String getFieldType() {
        return this.fieldType;
    }

    /**
     * @return keyword
     */
    public String getKeyword() {
        return this.keyword;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ListEventMetaCacheKeysRequest, Builder> {
        private String regionId; 
        private String fieldType; 
        private String keyword; 
        private Integer maxResults; 
        private String nextToken; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListEventMetaCacheKeysRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.fieldType = request.fieldType;
            this.keyword = request.keyword;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.workspace = request.workspace;
        } 

        /**
         * <p>地域ID</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The type of the event metadata field to query. Valid values: <code>label</code> (label, default), <code>annotation</code> (annotation), and <code>resource.tag</code> (resource tag).</p>
         * 
         * <strong>example:</strong>
         * <p>label</p>
         */
        public Builder fieldType(String fieldType) {
            this.putQueryParameter("fieldType", fieldType);
            this.fieldType = fieldType;
            return this;
        }

        /**
         * <p>The keyword used for fuzzy matching of key names. If omitted, key names that meet other filter conditions are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>_cms_rule</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>The maximum number of key names to return per page. Valid values: 1 to 200. Default value: 100. If a value greater than 200 is specified, it is treated as 200.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination cursor. Omit this parameter for the first query. To query the next page, keep the filter conditions consistent and pass the nextToken value from the previous response exactly as it was returned.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJ0eXBlIjoiZ3JvdXBieSIsImN1cnNvciI6Il9jbXNfcnVsZV9uYW1lIn0</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the workspace to query. If omitted, the query spans across workspaces within the current query scope.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-cn-hangzhou-278432</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ListEventMetaCacheKeysRequest build() {
            return new ListEventMetaCacheKeysRequest(this);
        } 

    } 

}
