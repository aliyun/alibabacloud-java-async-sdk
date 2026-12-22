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
 * {@link CreateAtiAgentRegisterInfoRequest} extends {@link RequestModel}
 *
 * <p>CreateAtiAgentRegisterInfoRequest</p>
 */
public class CreateAtiAgentRegisterInfoRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentDescription")
    private String agentDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentDisplayName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentDisplayName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentHost")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentHost;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentSubHost")
    private String agentSubHost;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainMode")
    private String domainMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Endpoints")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Endpoints> endpoints;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegistrantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String registrantId;

    private CreateAtiAgentRegisterInfoRequest(Builder builder) {
        super(builder);
        this.agentDescription = builder.agentDescription;
        this.agentDisplayName = builder.agentDisplayName;
        this.agentHost = builder.agentHost;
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

    public static CreateAtiAgentRegisterInfoRequest create() {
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

    public static final class Builder extends Request.Builder<CreateAtiAgentRegisterInfoRequest, Builder> {
        private String agentDescription; 
        private String agentDisplayName; 
        private String agentHost; 
        private String agentSubHost; 
        private String agentVersion; 
        private String clientToken; 
        private String domainMode; 
        private java.util.List<Endpoints> endpoints; 
        private String registrantId; 

        private Builder() {
            super();
        } 

        private Builder(CreateAtiAgentRegisterInfoRequest request) {
            super(request);
            this.agentDescription = request.agentDescription;
            this.agentDisplayName = request.agentDisplayName;
            this.agentHost = request.agentHost;
            this.agentSubHost = request.agentSubHost;
            this.agentVersion = request.agentVersion;
            this.clientToken = request.clientToken;
            this.domainMode = request.domainMode;
            this.endpoints = request.endpoints;
            this.registrantId = request.registrantId;
        } 

        /**
         * <p>The description of the agent capabilities.</p>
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
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TestAgent</p>
         */
        public Builder agentDisplayName(String agentDisplayName) {
            this.putQueryParameter("AgentDisplayName", agentDisplayName);
            this.agentDisplayName = agentDisplayName;
            return this;
        }

        /**
         * <p>The domain name of the endpoint that the agent uses to provide external services.</p>
         * <p>This parameter is required.</p>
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
         * <p>The subdomain of the agent endpoint. This is required only in shared domain name mode and is used to uniquely identify the agent under the shared parent domain name.</p>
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
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.1</p>
         */
        public Builder agentVersion(String agentVersion) {
            this.putQueryParameter("AgentVersion", agentVersion);
            this.agentVersion = agentVersion;
            return this;
        }

        /**
         * <p>Ensures idempotency. The same value takes effect only once within 3 minutes.</p>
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
         * <p>The endpoint information of the agent.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;AgentUrl&quot;:&quot;<a href="https://www.example.com/mcp%22,%22Protocol%22:%22A2A%22,%22Transports%22:%5B%22STREAMABLE-HTTP%22%5D%7D%5D">https://www.example.com/mcp&quot;,&quot;Protocol&quot;:&quot;A2A&quot;,&quot;Transports&quot;:[&quot;STREAMABLE-HTTP&quot;]}]</a></p>
         */
        public Builder endpoints(java.util.List<Endpoints> endpoints) {
            String endpointsShrink = shrink(endpoints, "Endpoints", "json");
            this.putQueryParameter("Endpoints", endpointsShrink);
            this.endpoints = endpoints;
            return this;
        }

        /**
         * <p>The ID of the real-name verified registrant. Obtain this ID by calling the real-name verification API operation or from the ATS console.</p>
         * <p>This parameter is required.</p>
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
        public CreateAtiAgentRegisterInfoRequest build() {
            return new CreateAtiAgentRegisterInfoRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAtiAgentRegisterInfoRequest} extends {@link TeaModel}
     *
     * <p>CreateAtiAgentRegisterInfoRequest</p>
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
             * <p>The actual service address of the agent endpoint, which is the HTTPS entry point for the online agent. This field is required and can be up to 500 characters in length.</p>
             * <ul>
             * <li>Example: <a href="https://my-agent.example.com/mcp">https://my-agent.example.com/mcp</a></li>
             * </ul>
             * <p>Purpose: After a caller discovers the agent through DNS, the caller can use this URL to initiate a connection directly. This is the actual online address of the agent.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.example.com/mcp">https://www.example.com/mcp</a></p>
             */
            public Builder agentUrl(String agentUrl) {
                this.agentUrl = agentUrl;
                return this;
            }

            /**
             * <p>An optional URL that points to the metadata description file of the agent, which is typically in JSON format. Purpose: This URL allows other agents or clients to automatically discover the capability descriptions of the agent before connecting, including:</p>
             * <ul>
             * <li>Features supported by the agent</li>
             * <li>Input/output formats</li>
             * <li>Version information</li>
             * <li>Other capability declarations</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>// <a href="https://my-agent.example.com/.well-known/agent.json">https://my-agent.example.com/.well-known/agent.json</a>
             * {
             *   &quot;name&quot;: &quot;Smart Customer Service Assistant&quot;,
             *   &quot;version&quot;: &quot;1.2.0&quot;,
             *   &quot;protocol&quot;: &quot;MCP&quot;,
             *   &quot;description&quot;: &quot;An intelligent customer service agent that provides product consultation, order inquiry, and after-sales services.&quot;,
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
             * <p>Specifies the communication protocol standard that the agent endpoint follows, which determines how callers interact with the agent:
             * Protocol | Description</p>
             * <ul>
             * <li>MCP: Model Context Protocol, an agent tool calling protocol introduced by Anthropic.</li>
             * <li>A2A: Agent-to-Agent Protocol, a cross-agent communication protocol introduced by Google.</li>
             * <li>OpenAPI: Standard RESTful API specification (Swagger/OpenAPI).</li>
             * </ul>
             * <p>Purpose: Other agents or clients use this protocol identifier to determine how to communicate with the agent. For example, the MCP protocol uses the MCP SDK, A2A uses the A2A SDK, and OpenAPI uses standard HTTP requests.</p>
             * 
             * <strong>example:</strong>
             * <p>A2A</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The transport method.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;STREAMABLE-HTTP&quot;]</p>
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
