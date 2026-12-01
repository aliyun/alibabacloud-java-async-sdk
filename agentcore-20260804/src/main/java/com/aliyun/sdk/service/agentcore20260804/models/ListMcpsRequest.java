// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link ListMcpsRequest} extends {@link RequestModel}
 *
 * <p>ListMcpsRequest</p>
 */
public class ListMcpsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("customTag")
    private String customTag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeVirtualConfig")
    private Boolean includeVirtualConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("officialTag")
    private String officialTag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("searchType")
    private String searchType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("usageActive")
    private Boolean usageActive;

    private ListMcpsRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.regionId = builder.regionId;
        this.customTag = builder.customTag;
        this.includeVirtualConfig = builder.includeVirtualConfig;
        this.maxResults = builder.maxResults;
        this.name = builder.name;
        this.nextToken = builder.nextToken;
        this.officialTag = builder.officialTag;
        this.searchType = builder.searchType;
        this.type = builder.type;
        this.usageActive = builder.usageActive;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListMcpsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return customTag
     */
    public String getCustomTag() {
        return this.customTag;
    }

    /**
     * @return includeVirtualConfig
     */
    public Boolean getIncludeVirtualConfig() {
        return this.includeVirtualConfig;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return officialTag
     */
    public String getOfficialTag() {
        return this.officialTag;
    }

    /**
     * @return searchType
     */
    public String getSearchType() {
        return this.searchType;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return usageActive
     */
    public Boolean getUsageActive() {
        return this.usageActive;
    }

    public static final class Builder extends Request.Builder<ListMcpsRequest, Builder> {
        private String workspaceId; 
        private String regionId; 
        private String customTag; 
        private Boolean includeVirtualConfig; 
        private Integer maxResults; 
        private String name; 
        private String nextToken; 
        private String officialTag; 
        private String searchType; 
        private String type; 
        private Boolean usageActive; 

        private Builder() {
            super();
        } 

        private Builder(ListMcpsRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.regionId = request.regionId;
            this.customTag = request.customTag;
            this.includeVirtualConfig = request.includeVirtualConfig;
            this.maxResults = request.maxResults;
            this.name = request.name;
            this.nextToken = request.nextToken;
            this.officialTag = request.officialTag;
            this.searchType = request.searchType;
            this.type = request.type;
            this.usageActive = request.usageActive;
        } 

        /**
         * <p>The AgentCore workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace-id</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Filters the results by custom tag. The value must exactly match the tag.</p>
         * 
         * <strong>example:</strong>
         * <p>Knowledge base</p>
         */
        public Builder customTag(String customTag) {
            this.putQueryParameter("customTag", customTag);
            this.customTag = customTag;
            return this;
        }

        /**
         * <p>Specifies whether to return the full configuration of the virtual MCP. Default value: false. If this parameter is set to false, only the revision number, status, source, and number of tools are returned. To obtain the full configuration, call GetMcp or explicitly set this parameter to true.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeVirtualConfig(Boolean includeVirtualConfig) {
            this.putQueryParameter("includeVirtualConfig", includeVirtualConfig);
            this.includeVirtualConfig = includeVirtualConfig;
            return this;
        }

        /**
         * <p>The maximum number of entries to return per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The MCP service name or service ID. This parameter is used in conjunction with SearchType.</p>
         * 
         * <strong>example:</strong>
         * <p>my-mcp-server</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The pagination token for the next page.</p>
         * 
         * <strong>example:</strong>
         * <p>next-page-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Filters the results by official usage tag.</p>
         * 
         * <strong>example:</strong>
         * <p>KNOWLEDGE_BASE</p>
         */
        public Builder officialTag(String officialTag) {
            this.putQueryParameter("officialTag", officialTag);
            this.officialTag = officialTag;
            return this;
        }

        /**
         * <p>The name matching mode. This parameter takes effect only when Name is specified. Valid values: accurate (exact match) and blur (fuzzy match). Default value: blur.</p>
         * 
         * <strong>example:</strong>
         * <p>blur</p>
         */
        public Builder searchType(String searchType) {
            this.putQueryParameter("searchType", searchType);
            this.searchType = searchType;
            return this;
        }

        /**
         * <p>Filters the results by MCP type. If this parameter is not specified, all types are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>VIRTUAL</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>Specifies whether the service is still subject to the official template usage constraints.</p>
         */
        public Builder usageActive(Boolean usageActive) {
            this.putQueryParameter("usageActive", usageActive);
            this.usageActive = usageActive;
            return this;
        }

        @Override
        public ListMcpsRequest build() {
            return new ListMcpsRequest(this);
        } 

    } 

}
