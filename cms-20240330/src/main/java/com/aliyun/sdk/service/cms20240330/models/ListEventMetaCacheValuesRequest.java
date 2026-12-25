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
 * {@link ListEventMetaCacheValuesRequest} extends {@link RequestModel}
 *
 * <p>ListEventMetaCacheValuesRequest</p>
 */
public class ListEventMetaCacheValuesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("fieldType")
    private String fieldType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("key")
    private String key;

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

    private ListEventMetaCacheValuesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.fieldType = builder.fieldType;
        this.key = builder.key;
        this.keyword = builder.keyword;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEventMetaCacheValuesRequest create() {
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
     * @return key
     */
    public String getKey() {
        return this.key;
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

    public static final class Builder extends Request.Builder<ListEventMetaCacheValuesRequest, Builder> {
        private String regionId; 
        private String fieldType; 
        private String key; 
        private String keyword; 
        private Integer maxResults; 
        private String nextToken; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListEventMetaCacheValuesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.fieldType = request.fieldType;
            this.key = request.key;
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
         * <p>The metadata field type to query. Valid values: <code>label</code>, <code>annotation</code>, and <code>resource.tag</code>. Default value: <code>label</code>.</p>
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
         * <p>The metadata key name for which to query the value list.</p>
         * 
         * <strong>example:</strong>
         * <p>_cms_rule_id</p>
         */
        public Builder key(String key) {
            this.putQueryParameter("key", key);
            this.key = key;
            return this;
        }

        /**
         * <p>The keyword used for fuzzy matching of metadata values.</p>
         * 
         * <strong>example:</strong>
         * <p>rule-abc</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>The maximum number of entries to return for a single request. Valid values: 1 to 200. Default value: 100.</p>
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
         * <p>The pagination cursor. Do not specify this parameter for the first request. To query subsequent pages, specify the nextToken value returned in the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJ0eXBlIjoiZ3JvdXBieSIsImN1cnNvciI6InJ1bGUteHl6LTQ1NiJ9</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The workspace ID. If this parameter is not specified, the query is performed across workspaces.</p>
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
        public ListEventMetaCacheValuesRequest build() {
            return new ListEventMetaCacheValuesRequest(this);
        } 

    } 

}
