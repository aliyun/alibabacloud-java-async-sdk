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
 * {@link HttpApiDeployConfig} extends {@link TeaModel}
 *
 * <p>HttpApiDeployConfig</p>
 */
public class HttpApiDeployConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("aiAutoRouterSubtype")
    private String aiAutoRouterSubtype;

    @com.aliyun.core.annotation.NameInMap("autoDeploy")
    private Boolean autoDeploy;

    @com.aliyun.core.annotation.NameInMap("backendScene")
    private String backendScene;

    @com.aliyun.core.annotation.NameInMap("builtinRouteNames")
    private java.util.List<String> builtinRouteNames;

    @com.aliyun.core.annotation.NameInMap("customDomainIds")
    private java.util.List<String> customDomainIds;

    @com.aliyun.core.annotation.NameInMap("customDomainInfos")
    private java.util.List<CustomDomainInfos> customDomainInfos;

    @com.aliyun.core.annotation.NameInMap("dfpConfig")
    private DfpConfig dfpConfig;

    @com.aliyun.core.annotation.NameInMap("enableSystemModels")
    private Boolean enableSystemModels;

    @com.aliyun.core.annotation.NameInMap("envDomainIds")
    private java.util.List<String> envDomainIds;

    @com.aliyun.core.annotation.NameInMap("envDomainInfos")
    private java.util.List<EnvDomainInfos> envDomainInfos;

    @com.aliyun.core.annotation.NameInMap("environmentId")
    @Deprecated
    private String environmentId;

    @com.aliyun.core.annotation.NameInMap("gatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.NameInMap("gatewayInfo")
    private GatewayInfo gatewayInfo;

    @com.aliyun.core.annotation.NameInMap("gatewayType")
    private String gatewayType;

    @com.aliyun.core.annotation.NameInMap("mock")
    private HttpApiMockContract mock;

    @com.aliyun.core.annotation.NameInMap("policyConfigs")
    private java.util.List<HttpApiPolicyConfigs> policyConfigs;

    @com.aliyun.core.annotation.NameInMap("restApiRouteMode")
    private String restApiRouteMode;

    @com.aliyun.core.annotation.NameInMap("routeBackend")
    private Backend routeBackend;

    @com.aliyun.core.annotation.NameInMap("serviceConfigs")
    private java.util.List<ServiceConfigs> serviceConfigs;

    @com.aliyun.core.annotation.NameInMap("subDomains")
    private java.util.List<SubDomains> subDomains;

    @com.aliyun.core.annotation.NameInMap("systemModelTiers")
    private java.util.List<String> systemModelTiers;

    @com.aliyun.core.annotation.NameInMap("taskDifficultyRouting")
    private TaskDifficultyRouting taskDifficultyRouting;

    @com.aliyun.core.annotation.NameInMap("taskScenarioRouting")
    private TaskScenarioRouting taskScenarioRouting;

    private HttpApiDeployConfig(Builder builder) {
        this.aiAutoRouterSubtype = builder.aiAutoRouterSubtype;
        this.autoDeploy = builder.autoDeploy;
        this.backendScene = builder.backendScene;
        this.builtinRouteNames = builder.builtinRouteNames;
        this.customDomainIds = builder.customDomainIds;
        this.customDomainInfos = builder.customDomainInfos;
        this.dfpConfig = builder.dfpConfig;
        this.enableSystemModels = builder.enableSystemModels;
        this.envDomainIds = builder.envDomainIds;
        this.envDomainInfos = builder.envDomainInfos;
        this.environmentId = builder.environmentId;
        this.gatewayId = builder.gatewayId;
        this.gatewayInfo = builder.gatewayInfo;
        this.gatewayType = builder.gatewayType;
        this.mock = builder.mock;
        this.policyConfigs = builder.policyConfigs;
        this.restApiRouteMode = builder.restApiRouteMode;
        this.routeBackend = builder.routeBackend;
        this.serviceConfigs = builder.serviceConfigs;
        this.subDomains = builder.subDomains;
        this.systemModelTiers = builder.systemModelTiers;
        this.taskDifficultyRouting = builder.taskDifficultyRouting;
        this.taskScenarioRouting = builder.taskScenarioRouting;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static HttpApiDeployConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aiAutoRouterSubtype
     */
    public String getAiAutoRouterSubtype() {
        return this.aiAutoRouterSubtype;
    }

    /**
     * @return autoDeploy
     */
    public Boolean getAutoDeploy() {
        return this.autoDeploy;
    }

    /**
     * @return backendScene
     */
    public String getBackendScene() {
        return this.backendScene;
    }

    /**
     * @return builtinRouteNames
     */
    public java.util.List<String> getBuiltinRouteNames() {
        return this.builtinRouteNames;
    }

    /**
     * @return customDomainIds
     */
    public java.util.List<String> getCustomDomainIds() {
        return this.customDomainIds;
    }

    /**
     * @return customDomainInfos
     */
    public java.util.List<CustomDomainInfos> getCustomDomainInfos() {
        return this.customDomainInfos;
    }

    /**
     * @return dfpConfig
     */
    public DfpConfig getDfpConfig() {
        return this.dfpConfig;
    }

    /**
     * @return enableSystemModels
     */
    public Boolean getEnableSystemModels() {
        return this.enableSystemModels;
    }

    /**
     * @return envDomainIds
     */
    public java.util.List<String> getEnvDomainIds() {
        return this.envDomainIds;
    }

    /**
     * @return envDomainInfos
     */
    public java.util.List<EnvDomainInfos> getEnvDomainInfos() {
        return this.envDomainInfos;
    }

    /**
     * @return environmentId
     */
    public String getEnvironmentId() {
        return this.environmentId;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return gatewayInfo
     */
    public GatewayInfo getGatewayInfo() {
        return this.gatewayInfo;
    }

    /**
     * @return gatewayType
     */
    public String getGatewayType() {
        return this.gatewayType;
    }

    /**
     * @return mock
     */
    public HttpApiMockContract getMock() {
        return this.mock;
    }

    /**
     * @return policyConfigs
     */
    public java.util.List<HttpApiPolicyConfigs> getPolicyConfigs() {
        return this.policyConfigs;
    }

    /**
     * @return restApiRouteMode
     */
    public String getRestApiRouteMode() {
        return this.restApiRouteMode;
    }

    /**
     * @return routeBackend
     */
    public Backend getRouteBackend() {
        return this.routeBackend;
    }

    /**
     * @return serviceConfigs
     */
    public java.util.List<ServiceConfigs> getServiceConfigs() {
        return this.serviceConfigs;
    }

    /**
     * @return subDomains
     */
    public java.util.List<SubDomains> getSubDomains() {
        return this.subDomains;
    }

    /**
     * @return systemModelTiers
     */
    public java.util.List<String> getSystemModelTiers() {
        return this.systemModelTiers;
    }

    /**
     * @return taskDifficultyRouting
     */
    public TaskDifficultyRouting getTaskDifficultyRouting() {
        return this.taskDifficultyRouting;
    }

    /**
     * @return taskScenarioRouting
     */
    public TaskScenarioRouting getTaskScenarioRouting() {
        return this.taskScenarioRouting;
    }

    public static final class Builder {
        private String aiAutoRouterSubtype; 
        private Boolean autoDeploy; 
        private String backendScene; 
        private java.util.List<String> builtinRouteNames; 
        private java.util.List<String> customDomainIds; 
        private java.util.List<CustomDomainInfos> customDomainInfos; 
        private DfpConfig dfpConfig; 
        private Boolean enableSystemModels; 
        private java.util.List<String> envDomainIds; 
        private java.util.List<EnvDomainInfos> envDomainInfos; 
        private String environmentId; 
        private String gatewayId; 
        private GatewayInfo gatewayInfo; 
        private String gatewayType; 
        private HttpApiMockContract mock; 
        private java.util.List<HttpApiPolicyConfigs> policyConfigs; 
        private String restApiRouteMode; 
        private Backend routeBackend; 
        private java.util.List<ServiceConfigs> serviceConfigs; 
        private java.util.List<SubDomains> subDomains; 
        private java.util.List<String> systemModelTiers; 
        private TaskDifficultyRouting taskDifficultyRouting; 
        private TaskScenarioRouting taskScenarioRouting; 

        private Builder() {
        } 

        private Builder(HttpApiDeployConfig model) {
            this.aiAutoRouterSubtype = model.aiAutoRouterSubtype;
            this.autoDeploy = model.autoDeploy;
            this.backendScene = model.backendScene;
            this.builtinRouteNames = model.builtinRouteNames;
            this.customDomainIds = model.customDomainIds;
            this.customDomainInfos = model.customDomainInfos;
            this.dfpConfig = model.dfpConfig;
            this.enableSystemModels = model.enableSystemModels;
            this.envDomainIds = model.envDomainIds;
            this.envDomainInfos = model.envDomainInfos;
            this.environmentId = model.environmentId;
            this.gatewayId = model.gatewayId;
            this.gatewayInfo = model.gatewayInfo;
            this.gatewayType = model.gatewayType;
            this.mock = model.mock;
            this.policyConfigs = model.policyConfigs;
            this.restApiRouteMode = model.restApiRouteMode;
            this.routeBackend = model.routeBackend;
            this.serviceConfigs = model.serviceConfigs;
            this.subDomains = model.subDomains;
            this.systemModelTiers = model.systemModelTiers;
            this.taskDifficultyRouting = model.taskDifficultyRouting;
            this.taskScenarioRouting = model.taskScenarioRouting;
        } 

        /**
         * <p>The intelligent routing subtype. TaskDifficulty routes by task difficulty, and TaskScenario routes by task scenario. If this field is omitted during creation, task difficulty is used. If omitted during an update to an existing API, the saved value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>TaskScenario</p>
         */
        public Builder aiAutoRouterSubtype(String aiAutoRouterSubtype) {
            this.aiAutoRouterSubtype = aiAutoRouterSubtype;
            return this;
        }

        /**
         * <p>Specifies whether to deploy automatically.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoDeploy(Boolean autoDeploy) {
            this.autoDeploy = autoDeploy;
            return this;
        }

        /**
         * <p>The publish scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>SingleService</p>
         */
        public Builder backendScene(String backendScene) {
            this.backendScene = backendScene;
            return this;
        }

        /**
         * <p>The list of built-in route names.</p>
         */
        public Builder builtinRouteNames(java.util.List<String> builtinRouteNames) {
            this.builtinRouteNames = builtinRouteNames;
            return this;
        }

        /**
         * <p>The list of custom domain IDs.</p>
         */
        public Builder customDomainIds(java.util.List<String> customDomainIds) {
            this.customDomainIds = customDomainIds;
            return this;
        }

        /**
         * <p>The list of custom domain content.</p>
         */
        public Builder customDomainInfos(java.util.List<CustomDomainInfos> customDomainInfos) {
            this.customDomainInfos = customDomainInfos;
            return this;
        }

        /**
         * <p>The combination of fixed dynamic forwarding and ExtProc. For REST APIs, this is submitted in the deployConfigs of the operation. For ModelAPIs, this is submitted in the deployConfigs of the API. When creating either, both gatewayId and dfpConfig.serviceId must be submitted in the same configuration item. The server verifies that the gateway and service belong to the same entity and determines the default environment and backend. GetHttpApiOperation, ListHttpApiOperations, GetHttpApi, and ListHttpApis return the entire object only when the corresponding resource is precisely mounted with the plugin bound to the current gateway. API-level configurations for standard HTTP APIs do not support this field.</p>
         */
        public Builder dfpConfig(DfpConfig dfpConfig) {
            this.dfpConfig = dfpConfig;
            return this;
        }

        /**
         * <p>Specifies whether to enable gateway system models. This takes effect only when the publish scenario is AiAutoRouter. Default value: false. This field is used for backward compatibility with older clients. If systemModelTiers is not submitted, true indicates that all three tiers of system models are enabled, and false indicates that none are enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableSystemModels(Boolean enableSystemModels) {
            this.enableSystemModels = enableSystemModels;
            return this;
        }

        /**
         * <p>The list of environment domain IDs. If not provided, all environment domains are bound. An empty array indicates that no environment domains are bound.</p>
         */
        public Builder envDomainIds(java.util.List<String> envDomainIds) {
            this.envDomainIds = envDomainIds;
            return this;
        }

        /**
         * <p>The list of environment domain names.</p>
         */
        public Builder envDomainInfos(java.util.List<EnvDomainInfos> envDomainInfos) {
            this.envDomainInfos = envDomainInfos;
            return this;
        }

        /**
         * <p>The environment ID.</p>
         * 
         * <strong>example:</strong>
         * <p>env-xxx</p>
         */
        public Builder environmentId(String environmentId) {
            this.environmentId = environmentId;
            return this;
        }

        /**
         * <p>The gateway instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-xx</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The gateway information.</p>
         */
        public Builder gatewayInfo(GatewayInfo gatewayInfo) {
            this.gatewayInfo = gatewayInfo;
            return this;
        }

        /**
         * <p>The gateway type.</p>
         * 
         * <strong>example:</strong>
         * <p>API</p>
         */
        public Builder gatewayType(String gatewayType) {
            this.gatewayType = gatewayType;
            return this;
        }

        /**
         * <p>The mock configuration.</p>
         */
        public Builder mock(HttpApiMockContract mock) {
            this.mock = mock;
            return this;
        }

        /**
         * <p>The list of policy configurations.</p>
         */
        public Builder policyConfigs(java.util.List<HttpApiPolicyConfigs> policyConfigs) {
            this.policyConfigs = policyConfigs;
            return this;
        }

        /**
         * <p>The current online routing mode for REST APIs. ordinary indicates operation-by-operation routing, and compressed indicates single-prefix routing for the API. This field is not returned for non-REST APIs.</p>
         * 
         * <strong>example:</strong>
         * <p>ordinary</p>
         */
        public Builder restApiRouteMode(String restApiRouteMode) {
            this.restApiRouteMode = restApiRouteMode;
            return this;
        }

        /**
         * <p>The backend service information.</p>
         */
        public Builder routeBackend(Backend routeBackend) {
            this.routeBackend = routeBackend;
            return this;
        }

        /**
         * <p>The list of service configurations.</p>
         */
        public Builder serviceConfigs(java.util.List<ServiceConfigs> serviceConfigs) {
            this.serviceConfigs = serviceConfigs;
            return this;
        }

        /**
         * <p>The list of subdomains.</p>
         */
        public Builder subDomains(java.util.List<SubDomains> subDomains) {
            this.subDomains = subDomains;
            return this;
        }

        /**
         * <p>The collection of explicitly enabled gateway system model capability tiers. This takes effect only when the publish scenario is AiAutoRouter. Valid values: economy, standard, and premium. An explicitly empty array indicates that no system models are enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;economy&quot;,&quot;standard&quot;,&quot;premium&quot;]</p>
         */
        public Builder systemModelTiers(java.util.List<String> systemModelTiers) {
            this.systemModelTiers = systemModelTiers;
            return this;
        }

        /**
         * <p>The three-tier target configuration by task difficulty. This applies only to dedicated instances that support this capability and have only Chat enabled. If the entire item is omitted during an update, the original configuration is retained.</p>
         */
        public Builder taskDifficultyRouting(TaskDifficultyRouting taskDifficultyRouting) {
            this.taskDifficultyRouting = taskDifficultyRouting;
            return this;
        }

        /**
         * <p>The routing configuration by task scenario. This includes up to 10 customer categories and one required fallback model.</p>
         */
        public Builder taskScenarioRouting(TaskScenarioRouting taskScenarioRouting) {
            this.taskScenarioRouting = taskScenarioRouting;
            return this;
        }

        public HttpApiDeployConfig build() {
            return new HttpApiDeployConfig(this);
        } 

    } 

    /**
     * 
     * {@link HttpApiDeployConfig} extends {@link TeaModel}
     *
     * <p>HttpApiDeployConfig</p>
     */
    public static class CustomDomainInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("domainId")
        private String domainId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        private CustomDomainInfos(Builder builder) {
            this.domainId = builder.domainId;
            this.name = builder.name;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CustomDomainInfos create() {
            return builder().build();
        }

        /**
         * @return domainId
         */
        public String getDomainId() {
            return this.domainId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private String domainId; 
            private String name; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(CustomDomainInfos model) {
                this.domainId = model.domainId;
                this.name = model.name;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The domain ID.</p>
             * 
             * <strong>example:</strong>
             * <p>d-cshee6dlhtgk******</p>
             */
            public Builder domainId(String domainId) {
                this.domainId = domainId;
                return this;
            }

            /**
             * <p>The domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>hello-server.com</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public CustomDomainInfos build() {
                return new CustomDomainInfos(this);
            } 

        } 

    }
    /**
     * 
     * {@link HttpApiDeployConfig} extends {@link TeaModel}
     *
     * <p>HttpApiDeployConfig</p>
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
             * <p>The imported ExtProc gRPC service ID. This is required when creating a REST operation or ModelAPI. During an update, it must match the service currently bound to the resource.</p>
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
     * {@link HttpApiDeployConfig} extends {@link TeaModel}
     *
     * <p>HttpApiDeployConfig</p>
     */
    public static class EnvDomainInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("domainId")
        private String domainId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        private EnvDomainInfos(Builder builder) {
            this.domainId = builder.domainId;
            this.name = builder.name;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EnvDomainInfos create() {
            return builder().build();
        }

        /**
         * @return domainId
         */
        public String getDomainId() {
            return this.domainId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private String domainId; 
            private String name; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(EnvDomainInfos model) {
                this.domainId = model.domainId;
                this.name = model.name;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The domain ID.</p>
             * 
             * <strong>example:</strong>
             * <p>d-env-xxx</p>
             */
            public Builder domainId(String domainId) {
                this.domainId = domainId;
                return this;
            }

            /**
             * <p>The domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>api.example.com</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTPS</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public EnvDomainInfos build() {
                return new EnvDomainInfos(this);
            } 

        } 

    }
    /**
     * 
     * {@link HttpApiDeployConfig} extends {@link TeaModel}
     *
     * <p>HttpApiDeployConfig</p>
     */
    public static class ObservabilityRouteConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("queueSize")
        private Integer queueSize;

        @com.aliyun.core.annotation.NameInMap("rateLimit")
        private Float rateLimit;

        private ObservabilityRouteConfig(Builder builder) {
            this.mode = builder.mode;
            this.queueSize = builder.queueSize;
            this.rateLimit = builder.rateLimit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ObservabilityRouteConfig create() {
            return builder().build();
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return queueSize
         */
        public Integer getQueueSize() {
            return this.queueSize;
        }

        /**
         * @return rateLimit
         */
        public Float getRateLimit() {
            return this.rateLimit;
        }

        public static final class Builder {
            private String mode; 
            private Integer queueSize; 
            private Float rateLimit; 

            private Builder() {
            } 

            private Builder(ObservabilityRouteConfig model) {
                this.mode = model.mode;
                this.queueSize = model.queueSize;
                this.rateLimit = model.rateLimit;
            } 

            /**
             * <p>The routing mode.</p>
             * 
             * <strong>example:</strong>
             * <p>LeastBusy</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The queue size.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder queueSize(Integer queueSize) {
                this.queueSize = queueSize;
                return this;
            }

            /**
             * <p>The maximum traffic proportion for a single service.</p>
             * 
             * <strong>example:</strong>
             * <p>0.8</p>
             */
            public Builder rateLimit(Float rateLimit) {
                this.rateLimit = rateLimit;
                return this;
            }

            public ObservabilityRouteConfig build() {
                return new ObservabilityRouteConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link HttpApiDeployConfig} extends {@link TeaModel}
     *
     * <p>HttpApiDeployConfig</p>
     */
    public static class ServiceConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("capabilityTier")
        private String capabilityTier;

        @com.aliyun.core.annotation.NameInMap("gatewayServiceId")
        private String gatewayServiceId;

        @com.aliyun.core.annotation.NameInMap("intentCode")
        private String intentCode;

        @com.aliyun.core.annotation.NameInMap("match")
        private HttpApiBackendMatchConditions match;

        @com.aliyun.core.annotation.NameInMap("modelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("modelNamePattern")
        private String modelNamePattern;

        @com.aliyun.core.annotation.NameInMap("multiServiceRouteStrategy")
        private String multiServiceRouteStrategy;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("observabilityRouteConfig")
        private ObservabilityRouteConfig observabilityRouteConfig;

        @com.aliyun.core.annotation.NameInMap("port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("serviceId")
        private String serviceId;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("weight")
        private Long weight;

        private ServiceConfigs(Builder builder) {
            this.capabilityTier = builder.capabilityTier;
            this.gatewayServiceId = builder.gatewayServiceId;
            this.intentCode = builder.intentCode;
            this.match = builder.match;
            this.modelName = builder.modelName;
            this.modelNamePattern = builder.modelNamePattern;
            this.multiServiceRouteStrategy = builder.multiServiceRouteStrategy;
            this.name = builder.name;
            this.observabilityRouteConfig = builder.observabilityRouteConfig;
            this.port = builder.port;
            this.protocol = builder.protocol;
            this.serviceId = builder.serviceId;
            this.version = builder.version;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServiceConfigs create() {
            return builder().build();
        }

        /**
         * @return capabilityTier
         */
        public String getCapabilityTier() {
            return this.capabilityTier;
        }

        /**
         * @return gatewayServiceId
         */
        public String getGatewayServiceId() {
            return this.gatewayServiceId;
        }

        /**
         * @return intentCode
         */
        public String getIntentCode() {
            return this.intentCode;
        }

        /**
         * @return match
         */
        public HttpApiBackendMatchConditions getMatch() {
            return this.match;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return modelNamePattern
         */
        public String getModelNamePattern() {
            return this.modelNamePattern;
        }

        /**
         * @return multiServiceRouteStrategy
         */
        public String getMultiServiceRouteStrategy() {
            return this.multiServiceRouteStrategy;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return observabilityRouteConfig
         */
        public ObservabilityRouteConfig getObservabilityRouteConfig() {
            return this.observabilityRouteConfig;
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
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return weight
         */
        public Long getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private String capabilityTier; 
            private String gatewayServiceId; 
            private String intentCode; 
            private HttpApiBackendMatchConditions match; 
            private String modelName; 
            private String modelNamePattern; 
            private String multiServiceRouteStrategy; 
            private String name; 
            private ObservabilityRouteConfig observabilityRouteConfig; 
            private Integer port; 
            private String protocol; 
            private String serviceId; 
            private String version; 
            private Long weight; 

            private Builder() {
            } 

            private Builder(ServiceConfigs model) {
                this.capabilityTier = model.capabilityTier;
                this.gatewayServiceId = model.gatewayServiceId;
                this.intentCode = model.intentCode;
                this.match = model.match;
                this.modelName = model.modelName;
                this.modelNamePattern = model.modelNamePattern;
                this.multiServiceRouteStrategy = model.multiServiceRouteStrategy;
                this.name = model.name;
                this.observabilityRouteConfig = model.observabilityRouteConfig;
                this.port = model.port;
                this.protocol = model.protocol;
                this.serviceId = model.serviceId;
                this.version = model.version;
                this.weight = model.weight;
            } 

            /**
             * <p>The capability tier for intelligent routing candidates. Specify this only when the publish scenario is AiAutoRouter. Valid values: economy, standard, and premium.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder capabilityTier(String capabilityTier) {
                this.capabilityTier = capabilityTier;
                return this;
            }

            /**
             * <p>The gateway service ID.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-svc-abc123</p>
             */
            public Builder gatewayServiceId(String gatewayServiceId) {
                this.gatewayServiceId = gatewayServiceId;
                return this;
            }

            /**
             * <p>The intent code.</p>
             * 
             * <strong>example:</strong>
             * <p>INQUIRY</p>
             */
            public Builder intentCode(String intentCode) {
                this.intentCode = intentCode;
                return this;
            }

            /**
             * <p>The matching conditions.</p>
             */
            public Builder match(HttpApiBackendMatchConditions match) {
                this.match = match;
                return this;
            }

            /**
             * <p>The model name.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-max</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The model name matching rule.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-*</p>
             */
            public Builder modelNamePattern(String modelNamePattern) {
                this.modelNamePattern = modelNamePattern;
                return this;
            }

            /**
             * <p>The multi-service routing strategy type.</p>
             * 
             * <strong>example:</strong>
             * <p>ByWeight</p>
             */
            public Builder multiServiceRouteStrategy(String multiServiceRouteStrategy) {
                this.multiServiceRouteStrategy = multiServiceRouteStrategy;
                return this;
            }

            /**
             * <p>The service display name.</p>
             * 
             * <strong>example:</strong>
             * <p>Qwen-Max-Service</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The observability metric routing configuration.</p>
             */
            public Builder observabilityRouteConfig(ObservabilityRouteConfig observabilityRouteConfig) {
                this.observabilityRouteConfig = observabilityRouteConfig;
                return this;
            }

            /**
             * <p>The service port number.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The service protocol (HTTP/HTTPS).</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The service ID.</p>
             * 
             * <strong>example:</strong>
             * <p>svc-xxx</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            /**
             * <p>The service version tag.</p>
             * 
             * <strong>example:</strong>
             * <p>V2</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The service weight.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder weight(Long weight) {
                this.weight = weight;
                return this;
            }

            public ServiceConfigs build() {
                return new ServiceConfigs(this);
            } 

        } 

    }
    /**
     * 
     * {@link HttpApiDeployConfig} extends {@link TeaModel}
     *
     * <p>HttpApiDeployConfig</p>
     */
    public static class SubDomains extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("domainId")
        private String domainId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("networkType")
        private String networkType;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        private SubDomains(Builder builder) {
            this.domainId = builder.domainId;
            this.name = builder.name;
            this.networkType = builder.networkType;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SubDomains create() {
            return builder().build();
        }

        /**
         * @return domainId
         */
        public String getDomainId() {
            return this.domainId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return networkType
         */
        public String getNetworkType() {
            return this.networkType;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private String domainId; 
            private String name; 
            private String networkType; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(SubDomains model) {
                this.domainId = model.domainId;
                this.name = model.name;
                this.networkType = model.networkType;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The domain ID.</p>
             * 
             * <strong>example:</strong>
             * <p>d-csmn42um******</p>
             */
            public Builder domainId(String domainId) {
                this.domainId = domainId;
                return this;
            }

            /**
             * <p>The domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The network type.</p>
             * 
             * <strong>example:</strong>
             * <p>Intranet</p>
             */
            public Builder networkType(String networkType) {
                this.networkType = networkType;
                return this;
            }

            /**
             * <p>The protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public SubDomains build() {
                return new SubDomains(this);
            } 

        } 

    }
}
