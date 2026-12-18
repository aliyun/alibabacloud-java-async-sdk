// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link UpdateHttpApiRouteRequest} extends {@link RequestModel}
 *
 * <p>UpdateHttpApiRouteRequest</p>
 */
public class UpdateHttpApiRouteRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("httpApiId")
    private String httpApiId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("routeId")
    private String routeId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("backendConfig")
    private BackendConfig backendConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dfpConfig")
    private DfpConfig dfpConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("domainIds")
    private java.util.List<String> domainIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("environmentId")
    @Deprecated
    private String environmentId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("expectedPolicyRevision")
    private String expectedPolicyRevision;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("match")
    private HttpRouteMatch match;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("mcpRouteConfig")
    private McpRouteConfig mcpRouteConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("policyConfigs")
    private java.util.List<HttpApiPolicyConfigs> policyConfigs;

    private UpdateHttpApiRouteRequest(Builder builder) {
        super(builder);
        this.httpApiId = builder.httpApiId;
        this.routeId = builder.routeId;
        this.backendConfig = builder.backendConfig;
        this.description = builder.description;
        this.dfpConfig = builder.dfpConfig;
        this.domainIds = builder.domainIds;
        this.environmentId = builder.environmentId;
        this.expectedPolicyRevision = builder.expectedPolicyRevision;
        this.gatewayId = builder.gatewayId;
        this.match = builder.match;
        this.mcpRouteConfig = builder.mcpRouteConfig;
        this.policyConfigs = builder.policyConfigs;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateHttpApiRouteRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return httpApiId
     */
    public String getHttpApiId() {
        return this.httpApiId;
    }

    /**
     * @return routeId
     */
    public String getRouteId() {
        return this.routeId;
    }

    /**
     * @return backendConfig
     */
    public BackendConfig getBackendConfig() {
        return this.backendConfig;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return dfpConfig
     */
    public DfpConfig getDfpConfig() {
        return this.dfpConfig;
    }

    /**
     * @return domainIds
     */
    public java.util.List<String> getDomainIds() {
        return this.domainIds;
    }

    /**
     * @return environmentId
     */
    public String getEnvironmentId() {
        return this.environmentId;
    }

    /**
     * @return expectedPolicyRevision
     */
    public String getExpectedPolicyRevision() {
        return this.expectedPolicyRevision;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return match
     */
    public HttpRouteMatch getMatch() {
        return this.match;
    }

    /**
     * @return mcpRouteConfig
     */
    public McpRouteConfig getMcpRouteConfig() {
        return this.mcpRouteConfig;
    }

    /**
     * @return policyConfigs
     */
    public java.util.List<HttpApiPolicyConfigs> getPolicyConfigs() {
        return this.policyConfigs;
    }

    public static final class Builder extends Request.Builder<UpdateHttpApiRouteRequest, Builder> {
        private String httpApiId; 
        private String routeId; 
        private BackendConfig backendConfig; 
        private String description; 
        private DfpConfig dfpConfig; 
        private java.util.List<String> domainIds; 
        private String environmentId; 
        private String expectedPolicyRevision; 
        private String gatewayId; 
        private HttpRouteMatch match; 
        private McpRouteConfig mcpRouteConfig; 
        private java.util.List<HttpApiPolicyConfigs> policyConfigs; 

        private Builder() {
            super();
        } 

        private Builder(UpdateHttpApiRouteRequest request) {
            super(request);
            this.httpApiId = request.httpApiId;
            this.routeId = request.routeId;
            this.backendConfig = request.backendConfig;
            this.description = request.description;
            this.dfpConfig = request.dfpConfig;
            this.domainIds = request.domainIds;
            this.environmentId = request.environmentId;
            this.expectedPolicyRevision = request.expectedPolicyRevision;
            this.gatewayId = request.gatewayId;
            this.match = request.match;
            this.mcpRouteConfig = request.mcpRouteConfig;
            this.policyConfigs = request.policyConfigs;
        } 

        /**
         * <p>The ID of the HTTP API to which the route belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>api-cqoub6tlhtgvof7***</p>
         */
        public Builder httpApiId(String httpApiId) {
            this.putPathParameter("httpApiId", httpApiId);
            this.httpApiId = httpApiId;
            return this;
        }

        /**
         * <p>The ID of the route to be updated.</p>
         * 
         * <strong>example:</strong>
         * <p>hr-cr82undlhtgrl***</p>
         */
        public Builder routeId(String routeId) {
            this.putPathParameter("routeId", routeId);
            this.routeId = routeId;
            return this;
        }

        /**
         * <p>The backend service configurations of the route.</p>
         */
        public Builder backendConfig(BackendConfig backendConfig) {
            this.putBodyParameter("backendConfig", backendConfig);
            this.backendConfig = backendConfig;
            return this;
        }

        /**
         * <p>The description of the route.</p>
         * 
         * <strong>example:</strong>
         * <p>Product center service route</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The current ExtProc service selection for fixed DFP routes. Only mounted routes can be edited. This parameter cannot be submitted together with backendConfig, mcpRouteConfig, or policyConfigs.</p>
         */
        public Builder dfpConfig(DfpConfig dfpConfig) {
            this.putBodyParameter("dfpConfig", dfpConfig);
            this.dfpConfig = dfpConfig;
            return this;
        }

        /**
         * <p>The list of domain name IDs bound to the route.</p>
         */
        public Builder domainIds(java.util.List<String> domainIds) {
            this.putBodyParameter("domainIds", domainIds);
            this.domainIds = domainIds;
            return this;
        }

        /**
         * <p>The deprecated ID of the release environment. Use gatewayId to verify or maintain route ownership. This parameter is retained for compatibility with legacy calls. If only the environment ID is specified and it belongs to another gateway, the historical explicit rebinding semantics are still applied.</p>
         * 
         * <strong>example:</strong>
         * <p>env-cquqsollhtgid***</p>
         */
        public Builder environmentId(String environmentId) {
            this.putBodyParameter("environmentId", environmentId);
            this.environmentId = environmentId;
            return this;
        }

        /**
         * <p>The conditional update version of the route policy. This parameter is optional. If it is not specified, compatibility with legacy calls is maintained. If you specify the policyRevision returned by GetHttpApiRoute and the policy has changed, Conflict.RoutePolicyChanged is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>4f53cda18c2baa0c0354bb5f9a3ecbe5ed12ab4d8e11ba873c2f11161202b945</p>
         */
        public Builder expectedPolicyRevision(String expectedPolicyRevision) {
            this.putBodyParameter("expectedPolicyRevision", expectedPolicyRevision);
            this.expectedPolicyRevision = expectedPolicyRevision;
            return this;
        }

        /**
         * <p>The ID of the gateway. This parameter replaces the deprecated environment ID to verify the gateway to which the route belongs. If the gateway ID does not match the gateway to which the route record belongs, the request is rejected. If the environment ID is omitted, the route ownership remains unchanged.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-xxx</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putBodyParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The match rules of the route.</p>
         */
        public Builder match(HttpRouteMatch match) {
            this.putBodyParameter("match", match);
            this.match = match;
            return this;
        }

        /**
         * <p>The MCP route configuration.</p>
         */
        public Builder mcpRouteConfig(McpRouteConfig mcpRouteConfig) {
            this.putBodyParameter("mcpRouteConfig", mcpRouteConfig);
            this.mcpRouteConfig = mcpRouteConfig;
            return this;
        }

        /**
         * <p>The route-level policy configurations.</p>
         */
        public Builder policyConfigs(java.util.List<HttpApiPolicyConfigs> policyConfigs) {
            this.putBodyParameter("policyConfigs", policyConfigs);
            this.policyConfigs = policyConfigs;
            return this;
        }

        @Override
        public UpdateHttpApiRouteRequest build() {
            return new UpdateHttpApiRouteRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateHttpApiRouteRequest} extends {@link TeaModel}
     *
     * <p>UpdateHttpApiRouteRequest</p>
     */
    public static class Services extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("groupName")
        private String groupName;

        @com.aliyun.core.annotation.NameInMap("httpDubboTranscoder")
        private HttpDubboTranscoder httpDubboTranscoder;

        @com.aliyun.core.annotation.NameInMap("modelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("namespace")
        private String namespace;

        @com.aliyun.core.annotation.NameInMap("port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("serviceId")
        private String serviceId;

        @com.aliyun.core.annotation.NameInMap("sourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("weight")
        private Integer weight;

        private Services(Builder builder) {
            this.groupName = builder.groupName;
            this.httpDubboTranscoder = builder.httpDubboTranscoder;
            this.modelName = builder.modelName;
            this.namespace = builder.namespace;
            this.port = builder.port;
            this.protocol = builder.protocol;
            this.serviceId = builder.serviceId;
            this.sourceType = builder.sourceType;
            this.version = builder.version;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Services create() {
            return builder().build();
        }

        /**
         * @return groupName
         */
        public String getGroupName() {
            return this.groupName;
        }

        /**
         * @return httpDubboTranscoder
         */
        public HttpDubboTranscoder getHttpDubboTranscoder() {
            return this.httpDubboTranscoder;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return namespace
         */
        public String getNamespace() {
            return this.namespace;
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return serviceId
         */
        public String getServiceId() {
            return this.serviceId;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return weight
         */
        public Integer getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private String groupName; 
            private HttpDubboTranscoder httpDubboTranscoder; 
            private String modelName; 
            private String namespace; 
            private Integer port; 
            private String protocol; 
            private String serviceId; 
            private String sourceType; 
            private String version; 
            private Integer weight; 

            private Builder() {
            } 

            private Builder(Services model) {
                this.groupName = model.groupName;
                this.httpDubboTranscoder = model.httpDubboTranscoder;
                this.modelName = model.modelName;
                this.namespace = model.namespace;
                this.port = model.port;
                this.protocol = model.protocol;
                this.serviceId = model.serviceId;
                this.sourceType = model.sourceType;
                this.version = model.version;
                this.weight = model.weight;
            } 

            /**
             * <p>The group of the service. This is used for HTTP-to-Dubbo conversion scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>DEFAULT_GROUP</p>
             */
            public Builder groupName(String groupName) {
                this.groupName = groupName;
                return this;
            }

            /**
             * <p>The HTTP-to-Dubbo protocol conversion configuration. This is only supported for SingleService MSE_NACOS DUBBO backends of HTTP APIs.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;dubboServiceName&quot;:&quot;com.alibaba.nacos.example.dubbo.service.DemoService&quot;,&quot;dubboServiceVersion&quot;:&quot;1.0.0&quot;,&quot;dubboServiceGroup&quot;:&quot;DEV&quot;,&quot;methodMapList&quot;:[{&quot;dubboMethodName&quot;:&quot;sayName&quot;,&quot;httpMethod&quot;:&quot;ALL_GET&quot;,&quot;methodPath&quot;:&quot;/dubbo/sayName&quot;,&quot;passThroughAllHeaders&quot;:&quot;PASS_ALL&quot;}]}</p>
             */
            public Builder httpDubboTranscoder(HttpDubboTranscoder httpDubboTranscoder) {
                this.httpDubboTranscoder = httpDubboTranscoder;
                return this;
            }

            /**
             * <p>The name of the target model. This field is shared by multiple existing model backend scenarios. The specific routing or model rewriting semantics are determined by backendConfig.scene. This field is required for the SemanticRouter scenario. If this field is not specified for the AiAutoRouter scenario, the default model of the AI service is used.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-plus</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The namespace of the service. This is used for HTTP-to-Dubbo conversion scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>public</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            /**
             * <p>The service port. Do not specify this parameter for dynamic ports.</p>
             * 
             * <strong>example:</strong>
             * <p>8080</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The service protocol:</p>
             * <ul>
             * <li>HTTP.</li>
             * <li>HTTPS.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The ID of the backend service.</p>
             * 
             * <strong>example:</strong>
             * <p>svc-cr6pk4tlhtgm58e***</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            /**
             * <p>The source type of the service. MSE_NACOS is used for HTTP-to-Dubbo conversion scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>MSE_NACOS</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The version of the backend service, such as v1.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The percentage value of the traffic ratio.</p>
             * 
             * <strong>example:</strong>
             * <p>49</p>
             */
            public Builder weight(Integer weight) {
                this.weight = weight;
                return this;
            }

            public Services build() {
                return new Services(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateHttpApiRouteRequest} extends {@link TeaModel}
     *
     * <p>UpdateHttpApiRouteRequest</p>
     */
    public static class BackendConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("scene")
        private String scene;

        @com.aliyun.core.annotation.NameInMap("services")
        private java.util.List<Services> services;

        private BackendConfig(Builder builder) {
            this.scene = builder.scene;
            this.services = builder.services;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BackendConfig create() {
            return builder().build();
        }

        /**
         * @return scene
         */
        public String getScene() {
            return this.scene;
        }

        /**
         * @return services
         */
        public java.util.List<Services> getServices() {
            return this.services;
        }

        public static final class Builder {
            private String scene; 
            private java.util.List<Services> services; 

            private Builder() {
            } 

            private Builder(BackendConfig model) {
                this.scene = model.scene;
                this.services = model.services;
            } 

            /**
             * <p>The backend service scenario, such as SingleService.</p>
             * 
             * <strong>example:</strong>
             * <p>SingleService</p>
             */
            public Builder scene(String scene) {
                this.scene = scene;
                return this;
            }

            /**
             * <p>The list of backend services for the route.</p>
             */
            public Builder services(java.util.List<Services> services) {
                this.services = services;
                return this;
            }

            public BackendConfig build() {
                return new BackendConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateHttpApiRouteRequest} extends {@link TeaModel}
     *
     * <p>UpdateHttpApiRouteRequest</p>
     */
    public static class DfpConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("serviceId")
        private String serviceId;

        private DfpConfig(Builder builder) {
            this.serviceId = builder.serviceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DfpConfig create() {
            return builder().build();
        }

        /**
         * @return serviceId
         */
        public String getServiceId() {
            return this.serviceId;
        }

        public static final class Builder {
            private String serviceId; 

            private Builder() {
            } 

            private Builder(DfpConfig model) {
                this.serviceId = model.serviceId;
            } 

            /**
             * <p>The ID of the ExtProc service mounted to the current route. When you update a fixed DFP route, this value must be consistent with the existing service. Service switching is not supported.</p>
             * 
             * <strong>example:</strong>
             * <p>svc-cr8k0udlhtgt80sh7png</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            public DfpConfig build() {
                return new DfpConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateHttpApiRouteRequest} extends {@link TeaModel}
     *
     * <p>UpdateHttpApiRouteRequest</p>
     */
    public static class McpRouteConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("exposedUriPath")
        private String exposedUriPath;

        @com.aliyun.core.annotation.NameInMap("mcpStatisticsEnable")
        private Boolean mcpStatisticsEnable;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        private McpRouteConfig(Builder builder) {
            this.exposedUriPath = builder.exposedUriPath;
            this.mcpStatisticsEnable = builder.mcpStatisticsEnable;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static McpRouteConfig create() {
            return builder().build();
        }

        /**
         * @return exposedUriPath
         */
        public String getExposedUriPath() {
            return this.exposedUriPath;
        }

        /**
         * @return mcpStatisticsEnable
         */
        public Boolean getMcpStatisticsEnable() {
            return this.mcpStatisticsEnable;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private String exposedUriPath; 
            private Boolean mcpStatisticsEnable; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(McpRouteConfig model) {
                this.exposedUriPath = model.exposedUriPath;
                this.mcpStatisticsEnable = model.mcpStatisticsEnable;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The exposed URI path.</p>
             * 
             * <strong>example:</strong>
             * <p>/mcp/chat</p>
             */
            public Builder exposedUriPath(String exposedUriPath) {
                this.exposedUriPath = exposedUriPath;
                return this;
            }

            /**
             * <p>Specifies whether to enable MCP statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder mcpStatisticsEnable(Boolean mcpStatisticsEnable) {
                this.mcpStatisticsEnable = mcpStatisticsEnable;
                return this;
            }

            /**
             * <p>The MCP routing protocol, such as SSE.</p>
             * 
             * <strong>example:</strong>
             * <p>SSE</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public McpRouteConfig build() {
                return new McpRouteConfig(this);
            } 

        } 

    }
}
