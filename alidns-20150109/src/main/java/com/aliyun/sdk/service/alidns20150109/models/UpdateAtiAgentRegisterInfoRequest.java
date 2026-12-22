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
 * {@link UpdateAtiAgentRegisterInfoRequest} extends {@link RequestModel}
 *
 * <p>UpdateAtiAgentRegisterInfoRequest</p>
 */
public class UpdateAtiAgentRegisterInfoRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentDescription")
    private String agentDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentDisplayName")
    private String agentDisplayName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentHost")
    private String agentHost;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentRegisterInfoId")
    private String agentRegisterInfoId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentSubHost")
    private String agentSubHost;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentVersion")
    private String agentVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainMode")
    private String domainMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Endpoints")
    private java.util.List<Endpoints> endpoints;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegistrantId")
    private String registrantId;

    private UpdateAtiAgentRegisterInfoRequest(Builder builder) {
        super(builder);
        this.agentDescription = builder.agentDescription;
        this.agentDisplayName = builder.agentDisplayName;
        this.agentHost = builder.agentHost;
        this.agentRegisterInfoId = builder.agentRegisterInfoId;
        this.agentSubHost = builder.agentSubHost;
        this.agentVersion = builder.agentVersion;
        this.clientToken = builder.clientToken;
        this.domainMode = builder.domainMode;
        this.endpoints = builder.endpoints;
        this.registrantId = builder.registrantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAtiAgentRegisterInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentDescription
     */
    public String getAgentDescription() {
        return this.agentDescription;
    }

    /**
     * @return agentDisplayName
     */
    public String getAgentDisplayName() {
        return this.agentDisplayName;
    }

    /**
     * @return agentHost
     */
    public String getAgentHost() {
        return this.agentHost;
    }

    /**
     * @return agentRegisterInfoId
     */
    public String getAgentRegisterInfoId() {
        return this.agentRegisterInfoId;
    }

    /**
     * @return agentSubHost
     */
    public String getAgentSubHost() {
        return this.agentSubHost;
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
     * @return domainMode
     */
    public String getDomainMode() {
        return this.domainMode;
    }

    /**
     * @return endpoints
     */
    public java.util.List<Endpoints> getEndpoints() {
        return this.endpoints;
    }

    /**
     * @return registrantId
     */
    public String getRegistrantId() {
        return this.registrantId;
    }

    public static final class Builder extends Request.Builder<UpdateAtiAgentRegisterInfoRequest, Builder> {
        private String agentDescription; 
        private String agentDisplayName; 
        private String agentHost; 
        private String agentRegisterInfoId; 
        private String agentSubHost; 
        private String agentVersion; 
        private String clientToken; 
        private String domainMode; 
        private java.util.List<Endpoints> endpoints; 
        private String registrantId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAtiAgentRegisterInfoRequest request) {
            super(request);
            this.agentDescription = request.agentDescription;
            this.agentDisplayName = request.agentDisplayName;
            this.agentHost = request.agentHost;
            this.agentRegisterInfoId = request.agentRegisterInfoId;
            this.agentSubHost = request.agentSubHost;
            this.agentVersion = request.agentVersion;
            this.clientToken = request.clientToken;
            this.domainMode = request.domainMode;
            this.endpoints = request.endpoints;
            this.registrantId = request.registrantId;
        } 

        /**
         * <p>The capability description of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment service</p>
         */
        public Builder agentDescription(String agentDescription) {
            this.putQueryParameter("AgentDescription", agentDescription);
            this.agentDescription = agentDescription;
            return this;
        }

        /**
         * <p>The display name of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Test Agent</p>
         */
        public Builder agentDisplayName(String agentDisplayName) {
            this.putQueryParameter("AgentDisplayName", agentDisplayName);
            this.agentDisplayName = agentDisplayName;
            return this;
        }

        /**
         * <p>The host address of the agent.</p>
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
         * <p>The agent registration ID. This ID is automatically generated by the Alibaba Cloud ATS platform and is globally unique within the platform. It is generated during the agent registration process. You must include this ID in all API registration and query operations. To obtain the AgentRegisterInfoId, call the ListAtiAgentRegisterInfos operation to query the target agent and retrieve the ID from the response.</p>
         * 
         * <strong>example:</strong>
         * <p>2074753647748672512</p>
         */
        public Builder agentRegisterInfoId(String agentRegisterInfoId) {
            this.putQueryParameter("AgentRegisterInfoId", agentRegisterInfoId);
            this.agentRegisterInfoId = agentRegisterInfoId;
            return this;
        }

        /**
         * <p>The subdomain of the agent endpoint. This parameter is required only in shared domain name mode and is used to uniquely identify the agent under the shared parent domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>agent.example.com</p>
         */
        public Builder agentSubHost(String agentSubHost) {
            this.putQueryParameter("AgentSubHost", agentSubHost);
            this.agentSubHost = agentSubHost;
            return this;
        }

        /**
         * <p>The version of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        public Builder agentVersion(String agentVersion) {
            this.putQueryParameter("AgentVersion", agentVersion);
            this.agentVersion = agentVersion;
            return this;
        }

        /**
         * <p>Ensures the idempotence of the request. You can generate a client token on your client to ensure that the value is unique across different requests. The ClientToken parameter supports only ASCII characters and can be up to 64 characters in length. If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId may be different for each API request.</p>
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
         * <p>The domain name mode of the agent, which is used to determine the relationship between the access hostname and the identity hostname. In independent domain name mode, the two are the same. In shared domain name mode, an additional subdomain must be used as the identity hostname.</p>
         * 
         * <strong>example:</strong>
         * <p>INDEPENDENT</p>
         */
        public Builder domainMode(String domainMode) {
            this.putQueryParameter("DomainMode", domainMode);
            this.domainMode = domainMode;
            return this;
        }

        /**
         * <p>The endpoints for various protocols.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;AgentUrl&quot;:&quot;<a href="https://my-agent.example.com/mcp%22,%22Protocol%22:%22MCP%22,%22Transports%22:%5B%22STREAMABLE-HTTP%22%5D%7D%5D">https://my-agent.example.com/mcp&quot;,&quot;Protocol&quot;:&quot;MCP&quot;,&quot;Transports&quot;:[&quot;STREAMABLE-HTTP&quot;]}]</a></p>
         */
        public Builder endpoints(java.util.List<Endpoints> endpoints) {
            String endpointsShrink = shrink(endpoints, "Endpoints", "json");
            this.putQueryParameter("Endpoints", endpointsShrink);
            this.endpoints = endpoints;
            return this;
        }

        /**
         * <p>The ID of the real-name verified registrant.</p>
         * 
         * <strong>example:</strong>
         * <p>2072277378616354816</p>
         */
        public Builder registrantId(String registrantId) {
            this.putQueryParameter("RegistrantId", registrantId);
            this.registrantId = registrantId;
            return this;
        }

        @Override
        public UpdateAtiAgentRegisterInfoRequest build() {
            return new UpdateAtiAgentRegisterInfoRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateAtiAgentRegisterInfoRequest} extends {@link TeaModel}
     *
     * <p>UpdateAtiAgentRegisterInfoRequest</p>
     */
    public static class Endpoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AgentUrl")
        private String agentUrl;

        @com.aliyun.core.annotation.NameInMap("MetadataUrl")
        private String metadataUrl;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("Transports")
        private java.util.List<String> transports;

        private Endpoints(Builder builder) {
            this.agentUrl = builder.agentUrl;
            this.metadataUrl = builder.metadataUrl;
            this.protocol = builder.protocol;
            this.transports = builder.transports;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Endpoints create() {
            return builder().build();
        }

        /**
         * @return agentUrl
         */
        public String getAgentUrl() {
            return this.agentUrl;
        }

        /**
         * @return metadataUrl
         */
        public String getMetadataUrl() {
            return this.metadataUrl;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return transports
         */
        public java.util.List<String> getTransports() {
            return this.transports;
        }

        public static final class Builder {
            private String agentUrl; 
            private String metadataUrl; 
            private String protocol; 
            private java.util.List<String> transports; 

            private Builder() {
            } 

            private Builder(Endpoints model) {
                this.agentUrl = model.agentUrl;
                this.metadataUrl = model.metadataUrl;
                this.protocol = model.protocol;
                this.transports = model.transports;
            } 

            /**
             * <p>The actual service address of the agent endpoint, which is the HTTPS entry point where the agent runs online. This parameter is required and can be up to 500 characters in length. Example: <a href="https://my-agent.example.com/mcp">https://my-agent.example.com/mcp</a>. Purpose: After a caller discovers the agent through DNS, the caller can use this URL to directly initiate a connection. This is the actual online address of the agent.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://my-agent.example.com/mcp">https://my-agent.example.com/mcp</a></p>
             */
            public Builder agentUrl(String agentUrl) {
                this.agentUrl = agentUrl;
                return this;
            }

            /**
             * <p>An optional URL that points to the metadata description file of the agent, which is usually in JSON format. Purpose: This URL allows other agents or clients to automatically discover the capability descriptions of the agent before connecting, including the features supported by the agent, input/output formats, version information, and other capability declarations.</p>
             * 
             * <strong>example:</strong>
             * <p>// <a href="https://my-agent.example.com/.well-known/agent.json">https://my-agent.example.com/.well-known/agent.json</a>
             * {
             *   &quot;name&quot;: &quot;Intelligent Customer Service Assistant&quot;,
             *   &quot;version&quot;: &quot;1.2.0&quot;,
             *   &quot;protocol&quot;: &quot;MCP&quot;,
             *   &quot;description&quot;: &quot;An intelligent customer service agent that provides product consultation, order inquiry, and after-sales services&quot;,
             *   &quot;capabilities&quot;: {
             *     &quot;tools&quot;: [
             *       { &quot;name&quot;: &quot;order_query&quot;, &quot;description&quot;: &quot;Query order status&quot; },
             *       { &quot;name&quot;: &quot;product_search&quot;, &quot;description&quot;: &quot;Search product information&quot; },
             *       { &quot;name&quot;: &quot;refund_request&quot;, &quot;description&quot;: &quot;Initiate a refund request&quot; }
             *     ],
             *     &quot;resources&quot;: [
             *       { &quot;uri&quot;: &quot;faq://knowledge-base&quot;, &quot;description&quot;: &quot;FAQ knowledge base&quot; }
             *     ]
             *   },
             *   &quot;endpoint&quot;: {
             *     &quot;url&quot;: &quot;<a href="https://my-agent.example.com/mcp">https://my-agent.example.com/mcp</a>&quot;,
             *     &quot;transport&quot;: [&quot;STREAMABLE-HTTP&quot;, &quot;SSE&quot;]
             *   },
             *   &quot;policy&quot;: {
             *     &quot;authentication&quot;: &quot;mTLS&quot;,
             *     &quot;rateLimit&quot;: &quot;100/min&quot;
             *   }
             * }</p>
             */
            public Builder metadataUrl(String metadataUrl) {
                this.metadataUrl = metadataUrl;
                return this;
            }

            /**
             * <p>The communication protocol standard followed by the agent endpoint, which determines how callers interact with the agent. Protocol descriptions:</p>
             * <ul>
             * <li>MCP: Model Context Protocol, an agent tool calling protocol introduced by Anthropic.</li>
             * <li>A2A: Agent-to-Agent Protocol, a cross-agent communication protocol introduced by Google.</li>
             * <li>OpenAPI: Standard RESTful API specification (Swagger/OpenAPI).
             * Purpose: After other agents or clients see this protocol identifier, they know how to communicate with the agent. For example, the MCP protocol uses the MCP SDK, A2A uses the A2A SDK, and OpenAPI uses standard HTTP requests.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>mcp</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The transport methods.</p>
             */
            public Builder transports(java.util.List<String> transports) {
                this.transports = transports;
                return this;
            }

            public Endpoints build() {
                return new Endpoints(this);
            } 

        } 

    }
}
