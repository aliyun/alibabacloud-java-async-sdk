// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link SearchAtiAgentRegisterInfoMarketRequest} extends {@link RequestModel}
 *
 * <p>SearchAtiAgentRegisterInfoMarketRequest</p>
 */
public class SearchAtiAgentRegisterInfoMarketRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Keyword")
    private String keyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Protocol")
    private String protocol;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrustLevel")
    private String trustLevel;

    private SearchAtiAgentRegisterInfoMarketRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.keyword = builder.keyword;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.protocol = builder.protocol;
        this.status = builder.status;
        this.trustLevel = builder.trustLevel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SearchAtiAgentRegisterInfoMarketRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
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
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return protocol
     */
    public String getProtocol() {
        return this.protocol;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return trustLevel
     */
    public String getTrustLevel() {
        return this.trustLevel;
    }

    public static final class Builder extends Request.Builder<SearchAtiAgentRegisterInfoMarketRequest, Builder> {
        private String clientToken; 
        private String keyword; 
        private Integer maxResults; 
        private String nextToken; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String protocol; 
        private String status; 
        private String trustLevel; 

        private Builder() {
            super();
        } 

        private Builder(SearchAtiAgentRegisterInfoMarketRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.keyword = request.keyword;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.protocol = request.protocol;
            this.status = request.status;
            this.trustLevel = request.trustLevel;
        } 

        /**
         * <p>Ensures the idempotence of the request. You can generate a value for this parameter on your client to ensure that the value is unique across different requests. The ClientToken parameter supports only ASCII characters and cannot exceed 64 characters in length. If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId of each API request may be different.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOiJIUzI1NiIsInR5cC.....</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The keyword used for search. The keyword matches the agent name, domain name, and description.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("Keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>The number of entries to return per query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token used to start the next query.</p>
         * 
         * <strong>example:</strong>
         * <p>4698691</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The page number. Pages start from page <strong>1</strong>. Default value: <strong>1</strong>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The paging Settings for the number of entries to return on each page in a paged query. Maximum value: 100. Default value: 20.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The communication protocol standard followed by the agent endpoint, which determines how callers invoke and interact with the agent. Protocols and descriptions: MCP: Model Context Protocol, an agent tool calling protocol introduced by Anthropic. A2A: Agent-to-Agent Protocol, a cross-agent communication protocol introduced by Google. OpenAPI: standard RESTful API specification (Swagger/OpenAPI). Purpose: this protocol identity tells other agents or clients how to communicate with the agent. For example, the MCP protocol uses the MCP SDK, A2A uses the A2A SDK, and OpenAPI uses standard HTTP requests.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp</p>
         */
        public Builder protocol(String protocol) {
            this.putQueryParameter("Protocol", protocol);
            this.protocol = protocol;
            return this;
        }

        /**
         * <p>The agent status used to query agents.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The trust level used to query agents.</p>
         * 
         * <strong>example:</strong>
         * <p>Basic authentication</p>
         */
        public Builder trustLevel(String trustLevel) {
            this.putQueryParameter("TrustLevel", trustLevel);
            this.trustLevel = trustLevel;
            return this;
        }

        @Override
        public SearchAtiAgentRegisterInfoMarketRequest build() {
            return new SearchAtiAgentRegisterInfoMarketRequest(this);
        } 

    } 

}
