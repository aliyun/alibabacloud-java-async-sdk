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
    @com.aliyun.core.annotation.NameInMap("UrlScopeDomains")
    private String urlScopeDomains;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UrlScopeMode")
    private String urlScopeMode;

    private WebSearchRequest(Builder builder) {
        super(builder);
        this.agentName = builder.agentName;
        this.maxResults = builder.maxResults;
        this.query = builder.query;
        this.regionId = builder.regionId;
        this.reserved = builder.reserved;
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
        private Integer maxResults; 
        private String query; 
        private String regionId; 
        private java.util.Map<String, ?> reserved; 
        private String urlScopeDomains; 
        private String urlScopeMode; 

        private Builder() {
            super();
        } 

        private Builder(WebSearchRequest request) {
            super(request);
            this.agentName = request.agentName;
            this.maxResults = request.maxResults;
            this.query = request.query;
            this.regionId = request.regionId;
            this.reserved = request.reserved;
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
         * <p>The region ID.</p>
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
         * <p>This parameter is reserved and does not need to be specified.</p>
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
         * <p>A comma-separated list of domain names. The list can contain up to 100 domain names and be up to 20,480 characters in length. Subdomains are included by default.</p>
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
         * <p>The domain name scope mode. Valid values: allowOnly and deny. You must specify both this parameter and UrlScopeDomains or omit both.</p>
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
