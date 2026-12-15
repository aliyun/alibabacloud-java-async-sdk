// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dtsai20260401.models;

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
 * {@link WebSearchRequest} extends {@link RequestModel}
 *
 * <p>WebSearchRequest</p>
 */
public class WebSearchRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentName")
    private String agentName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeOriginalUrl")
    private Boolean includeOriginalUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeScreenshot")
    private Boolean includeScreenshot;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Query")
    @com.aliyun.core.annotation.Validation(required = true)
    private String query;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Reserved")
    private java.util.Map<String, ?> reserved;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SearchEngine")
    private String searchEngine;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UrlScopeDomains")
    private String urlScopeDomains;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UrlScopeMode")
    private String urlScopeMode;

    private WebSearchRequest(Builder builder) {
        super(builder);
        this.agentName = builder.agentName;
        this.includeOriginalUrl = builder.includeOriginalUrl;
        this.includeScreenshot = builder.includeScreenshot;
        this.maxResults = builder.maxResults;
        this.query = builder.query;
        this.regionId = builder.regionId;
        this.reserved = builder.reserved;
        this.searchEngine = builder.searchEngine;
        this.urlScopeDomains = builder.urlScopeDomains;
        this.urlScopeMode = builder.urlScopeMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static WebSearchRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentName
     */
    public String getAgentName() {
        return this.agentName;
    }

    /**
     * @return includeOriginalUrl
     */
    public Boolean getIncludeOriginalUrl() {
        return this.includeOriginalUrl;
    }

    /**
     * @return includeScreenshot
     */
    public Boolean getIncludeScreenshot() {
        return this.includeScreenshot;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return reserved
     */
    public java.util.Map<String, ?> getReserved() {
        return this.reserved;
    }

    /**
     * @return searchEngine
     */
    public String getSearchEngine() {
        return this.searchEngine;
    }

    /**
     * @return urlScopeDomains
     */
    public String getUrlScopeDomains() {
        return this.urlScopeDomains;
    }

    /**
     * @return urlScopeMode
     */
    public String getUrlScopeMode() {
        return this.urlScopeMode;
    }

    public static final class Builder extends Request.Builder<WebSearchRequest, Builder> {
        private String agentName; 
        private Boolean includeOriginalUrl; 
        private Boolean includeScreenshot; 
        private Integer maxResults; 
        private String query; 
        private String regionId; 
        private java.util.Map<String, ?> reserved; 
        private String searchEngine; 
        private String urlScopeDomains; 
        private String urlScopeMode; 

        private Builder() {
            super();
        } 

        private Builder(WebSearchRequest request) {
            super(request);
            this.agentName = request.agentName;
            this.includeOriginalUrl = request.includeOriginalUrl;
            this.includeScreenshot = request.includeScreenshot;
            this.maxResults = request.maxResults;
            this.query = request.query;
            this.regionId = request.regionId;
            this.reserved = request.reserved;
            this.searchEngine = request.searchEngine;
            this.urlScopeDomains = request.urlScopeDomains;
            this.urlScopeMode = request.urlScopeMode;
        } 

        /**
         * <p>The name of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>codex</p>
         */
        public Builder agentName(String agentName) {
            this.putQueryParameter("AgentName", agentName);
            this.agentName = agentName;
            return this;
        }

        /**
         * <p>Specifies whether to return the original URLs of the search results on the search page. Default value: false. Currently, only Baidu search is supported. When set to true, the original URLs are returned in OriginalUrl if provided by the search engine.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeOriginalUrl(Boolean includeOriginalUrl) {
            this.putQueryParameter("IncludeOriginalUrl", includeOriginalUrl);
            this.includeOriginalUrl = includeOriginalUrl;
            return this;
        }

        /**
         * <p>Specifies whether to return screenshots of the search engine result pages. Default value: false. When set to true, you must use an engine that is available in the current region and supports screenshots. If the search is successful, the screenshots are returned in SearchPageScreenshots.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeScreenshot(Boolean includeScreenshot) {
            this.putQueryParameter("IncludeScreenshot", includeScreenshot);
            this.includeScreenshot = includeScreenshot;
            return this;
        }

        /**
         * <p>The maximum number of results to return. Default value: 10. Valid values: 1 to 50.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The search query statement.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Spring Boot</p>
         */
        public Builder query(String query) {
            this.putQueryParameter("Query", query);
            this.query = query;
            return this;
        }

        /**
         * <p>The region ID. Supported regions include China North 2 (Beijing, <code>cn-beijing</code>) and Hong Kong (China) (<code>cn-hongkong</code>).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>This parameter is reserved. You do not need to specify it.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder reserved(java.util.Map<String, ?> reserved) {
            String reservedShrink = shrink(reserved, "Reserved", "json");
            this.putQueryParameter("Reserved", reservedShrink);
            this.reserved = reserved;
            return this;
        }

        /**
         * <p>Specifies the search engine. Valid values vary by region. If this parameter is omitted, the default search policy of the current region is used.</p>
         * 
         * <strong>example:</strong>
         * <p>baidu</p>
         */
        public Builder searchEngine(String searchEngine) {
            this.putQueryParameter("SearchEngine", searchEngine);
            this.searchEngine = searchEngine;
            return this;
        }

        /**
         * <p>A comma-separated list of domain names. The list can contain up to 100 domain names and up to 20,480 characters in total. Subdomains are included by default.</p>
         * 
         * <strong>example:</strong>
         * <p>spring.io,docs.spring.io</p>
         */
        public Builder urlScopeDomains(String urlScopeDomains) {
            this.putQueryParameter("UrlScopeDomains", urlScopeDomains);
            this.urlScopeDomains = urlScopeDomains;
            return this;
        }

        /**
         * <p>The domain name scope mode. Valid values: allowOnly and deny. This parameter and UrlScopeDomains must be both omitted or both specified.</p>
         * 
         * <strong>example:</strong>
         * <p>allowOnly</p>
         */
        public Builder urlScopeMode(String urlScopeMode) {
            this.putQueryParameter("UrlScopeMode", urlScopeMode);
            this.urlScopeMode = urlScopeMode;
            return this;
        }

        @Override
        public WebSearchRequest build() {
            return new WebSearchRequest(this);
        } 

    } 

}
