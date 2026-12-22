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
 * {@link DescribeAtiAgentRegisterInfoMarketRequest} extends {@link RequestModel}
 *
 * <p>DescribeAtiAgentRegisterInfoMarketRequest</p>
 */
public class DescribeAtiAgentRegisterInfoMarketRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentHost")
    private String agentHost;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentVersion")
    private String agentVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrustLevel")
    private String trustLevel;

    private DescribeAtiAgentRegisterInfoMarketRequest(Builder builder) {
        super(builder);
        this.agentHost = builder.agentHost;
        this.agentVersion = builder.agentVersion;
        this.clientToken = builder.clientToken;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.trustLevel = builder.trustLevel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAtiAgentRegisterInfoMarketRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentHost
     */
    public String getAgentHost() {
        return this.agentHost;
    }

    /**
     * @return agentVersion
     */
    public String getAgentVersion() {
        return this.agentVersion;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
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
     * @return trustLevel
     */
    public String getTrustLevel() {
        return this.trustLevel;
    }

    public static final class Builder extends Request.Builder<DescribeAtiAgentRegisterInfoMarketRequest, Builder> {
        private String agentHost; 
        private String agentVersion; 
        private String clientToken; 
        private Integer maxResults; 
        private String nextToken; 
        private String trustLevel; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAtiAgentRegisterInfoMarketRequest request) {
            super(request);
            this.agentHost = request.agentHost;
            this.agentVersion = request.agentVersion;
            this.clientToken = request.clientToken;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.trustLevel = request.trustLevel;
        } 

        /**
         * <p>The domain name of the endpoint that the agent uses to provide external services.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder agentHost(String agentHost) {
            this.putQueryParameter("AgentHost", agentHost);
            this.agentHost = agentHost;
            return this;
        }

        /**
         * <p>The agent version.</p>
         * 
         * <strong>example:</strong>
         * <p>5.0.1</p>
         */
        public Builder agentVersion(String agentVersion) {
            this.putQueryParameter("AgentVersion", agentVersion);
            this.agentVersion = agentVersion;
            return this;
        }

        /**
         * <p>Ensures the idempotence of the request. You can generate a value on your client to ensure that the value is unique across different requests. The ClientToken parameter supports only ASCII characters and can be up to 64 characters in length.</p>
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
         * <p>The maximum number of entries to return for this request.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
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
         * <p>The trust and authentication level of the agent. Valid values:</p>
         * <ul>
         * <li>BASIC: Basic authentication.</li>
         * <li>ENHANCED: Enhanced authentication.</li>
         * <li>HIGHEST: Highest authentication.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BASIC</p>
         */
        public Builder trustLevel(String trustLevel) {
            this.putQueryParameter("TrustLevel", trustLevel);
            this.trustLevel = trustLevel;
            return this;
        }

        @Override
        public DescribeAtiAgentRegisterInfoMarketRequest build() {
            return new DescribeAtiAgentRegisterInfoMarketRequest(this);
        } 

    } 

}
