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
 * {@link UpdateServiceRequest} extends {@link RequestModel}
 *
 * <p>UpdateServiceRequest</p>
 */
public class UpdateServiceRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("serviceId")
    private String serviceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("addresses")
    private java.util.List<String> addresses;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("agentServiceConfig")
    private AgentServiceConfig agentServiceConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("aiServiceConfig")
    private AiServiceConfig aiServiceConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("apiKeyIndexToRemove")
    private Integer apiKeyIndexToRemove;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("apiKeyReferencesToAdd")
    private java.util.List<String> apiKeyReferencesToAdd;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("apiKeysToAdd")
    private java.util.List<String> apiKeysToAdd;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dnsServers")
    private java.util.List<String> dnsServers;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("expectedConfigRevision")
    private String expectedConfigRevision;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("healthCheckConfig")
    private HealthCheckConfig healthCheckConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("healthyPanicThreshold")
    private Float healthyPanicThreshold;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("modelProviderId")
    private String modelProviderId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("outlierDetectionConfig")
    private OutlierDetectionConfig outlierDetectionConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ports")
    private java.util.List<Ports> ports;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("protocol")
    private String protocol;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("useSocks5Proxy")
    private Boolean useSocks5Proxy;

    private UpdateServiceRequest(Builder builder) {
        super(builder);
        this.serviceId = builder.serviceId;
        this.addresses = builder.addresses;
        this.agentServiceConfig = builder.agentServiceConfig;
        this.aiServiceConfig = builder.aiServiceConfig;
        this.apiKeyIndexToRemove = builder.apiKeyIndexToRemove;
        this.apiKeyReferencesToAdd = builder.apiKeyReferencesToAdd;
        this.apiKeysToAdd = builder.apiKeysToAdd;
        this.dnsServers = builder.dnsServers;
        this.expectedConfigRevision = builder.expectedConfigRevision;
        this.healthCheckConfig = builder.healthCheckConfig;
        this.healthyPanicThreshold = builder.healthyPanicThreshold;
        this.modelProviderId = builder.modelProviderId;
        this.outlierDetectionConfig = builder.outlierDetectionConfig;
        this.ports = builder.ports;
        this.protocol = builder.protocol;
        this.useSocks5Proxy = builder.useSocks5Proxy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateServiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return serviceId
     */
    public String getServiceId() {
        return this.serviceId;
    }

    /**
     * @return addresses
     */
    public java.util.List<String> getAddresses() {
        return this.addresses;
    }

    /**
     * @return agentServiceConfig
     */
    public AgentServiceConfig getAgentServiceConfig() {
        return this.agentServiceConfig;
    }

    /**
     * @return aiServiceConfig
     */
    public AiServiceConfig getAiServiceConfig() {
        return this.aiServiceConfig;
    }

    /**
     * @return apiKeyIndexToRemove
     */
    public Integer getApiKeyIndexToRemove() {
        return this.apiKeyIndexToRemove;
    }

    /**
     * @return apiKeyReferencesToAdd
     */
    public java.util.List<String> getApiKeyReferencesToAdd() {
        return this.apiKeyReferencesToAdd;
    }

    /**
     * @return apiKeysToAdd
     */
    public java.util.List<String> getApiKeysToAdd() {
        return this.apiKeysToAdd;
    }

    /**
     * @return dnsServers
     */
    public java.util.List<String> getDnsServers() {
        return this.dnsServers;
    }

    /**
     * @return expectedConfigRevision
     */
    public String getExpectedConfigRevision() {
        return this.expectedConfigRevision;
    }

    /**
     * @return healthCheckConfig
     */
    public HealthCheckConfig getHealthCheckConfig() {
        return this.healthCheckConfig;
    }

    /**
     * @return healthyPanicThreshold
     */
    public Float getHealthyPanicThreshold() {
        return this.healthyPanicThreshold;
    }

    /**
     * @return modelProviderId
     */
    public String getModelProviderId() {
        return this.modelProviderId;
    }

    /**
     * @return outlierDetectionConfig
     */
    public OutlierDetectionConfig getOutlierDetectionConfig() {
        return this.outlierDetectionConfig;
    }

    /**
     * @return ports
     */
    public java.util.List<Ports> getPorts() {
        return this.ports;
    }

    /**
     * @return protocol
     */
    public String getProtocol() {
        return this.protocol;
    }

    /**
     * @return useSocks5Proxy
     */
    public Boolean getUseSocks5Proxy() {
        return this.useSocks5Proxy;
    }

    public static final class Builder extends Request.Builder<UpdateServiceRequest, Builder> {
        private String serviceId; 
        private java.util.List<String> addresses; 
        private AgentServiceConfig agentServiceConfig; 
        private AiServiceConfig aiServiceConfig; 
        private Integer apiKeyIndexToRemove; 
        private java.util.List<String> apiKeyReferencesToAdd; 
        private java.util.List<String> apiKeysToAdd; 
        private java.util.List<String> dnsServers; 
        private String expectedConfigRevision; 
        private HealthCheckConfig healthCheckConfig; 
        private Float healthyPanicThreshold; 
        private String modelProviderId; 
        private OutlierDetectionConfig outlierDetectionConfig; 
        private java.util.List<Ports> ports; 
        private String protocol; 
        private Boolean useSocks5Proxy; 

        private Builder() {
            super();
        } 

        private Builder(UpdateServiceRequest request) {
            super(request);
            this.serviceId = request.serviceId;
            this.addresses = request.addresses;
            this.agentServiceConfig = request.agentServiceConfig;
            this.aiServiceConfig = request.aiServiceConfig;
            this.apiKeyIndexToRemove = request.apiKeyIndexToRemove;
            this.apiKeyReferencesToAdd = request.apiKeyReferencesToAdd;
            this.apiKeysToAdd = request.apiKeysToAdd;
            this.dnsServers = request.dnsServers;
            this.expectedConfigRevision = request.expectedConfigRevision;
            this.healthCheckConfig = request.healthCheckConfig;
            this.healthyPanicThreshold = request.healthyPanicThreshold;
            this.modelProviderId = request.modelProviderId;
            this.outlierDetectionConfig = request.outlierDetectionConfig;
            this.ports = request.ports;
            this.protocol = request.protocol;
            this.useSocks5Proxy = request.useSocks5Proxy;
        } 

        /**
         * <p>The ID of the service to update.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-cr6pk4tlhtgm58e***</p>
         */
        public Builder serviceId(String serviceId) {
            this.putPathParameter("serviceId", serviceId);
            this.serviceId = serviceId;
            return this;
        }

        /**
         * <p>The list of domain names or static addresses.</p>
         */
        public Builder addresses(java.util.List<String> addresses) {
            this.putBodyParameter("addresses", addresses);
            this.addresses = addresses;
            return this;
        }

        /**
         * <p>The agent service configuration.</p>
         */
        public Builder agentServiceConfig(AgentServiceConfig agentServiceConfig) {
            this.putBodyParameter("agentServiceConfig", agentServiceConfig);
            this.agentServiceConfig = agentServiceConfig;
            return this;
        }

        /**
         * <p>The configuration information of the AI service.</p>
         */
        public Builder aiServiceConfig(AiServiceConfig aiServiceConfig) {
            this.putBodyParameter("aiServiceConfig", aiServiceConfig);
            this.aiServiceConfig = aiServiceConfig;
            return this;
        }

        /**
         * <p>The index of the custom upstream API key to remove from the current configuration. The index starts from 1. You must pass expectedConfigRevision. The order of the remaining keys is retained, and at least one key must be retained.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder apiKeyIndexToRemove(Integer apiKeyIndexToRemove) {
            this.putBodyParameter("apiKeyIndexToRemove", apiKeyIndexToRemove);
            this.apiKeyIndexToRemove = apiKeyIndexToRemove;
            return this;
        }

        /**
         * <p>The list of Key Management Service (KMS) reference names to append. This parameter is only available in Reference mode. The KMS content is not read.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;my-kms-ref&quot;]</p>
         */
        public Builder apiKeyReferencesToAdd(java.util.List<String> apiKeyReferencesToAdd) {
            this.putBodyParameter("apiKeyReferencesToAdd", apiKeyReferencesToAdd);
            this.apiKeyReferencesToAdd = apiKeyReferencesToAdd;
            return this;
        }

        /**
         * <p>The list of API keys to append. This parameter is only available in the Custom API Key mode for AI services. It must be used with fully masked apiKeys or omitted apiKeys. Existing keys are not read or returned.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sk-example-for-documentation&quot;]</p>
         */
        public Builder apiKeysToAdd(java.util.List<String> apiKeysToAdd) {
            this.putBodyParameter("apiKeysToAdd", apiKeysToAdd);
            this.apiKeysToAdd = apiKeysToAdd;
            return this;
        }

        /**
         * <p>The DNS server addresses.</p>
         */
        public Builder dnsServers(java.util.List<String> dnsServers) {
            this.putBodyParameter("dnsServers", dnsServers);
            this.dnsServers = dnsServers;
            return this;
        }

        /**
         * <p>The conditional update version for AI services. If this parameter is not passed, it is compatible with legacy calls. If the version changes, Conflict.ServiceConfigurationChanged is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>7e4f52a9b0c34d16a268e913f5c2087b</p>
         */
        public Builder expectedConfigRevision(String expectedConfigRevision) {
            this.putBodyParameter("expectedConfigRevision", expectedConfigRevision);
            this.expectedConfigRevision = expectedConfigRevision;
            return this;
        }

        /**
         * <p>The health check configuration of the service.</p>
         */
        public Builder healthCheckConfig(HealthCheckConfig healthCheckConfig) {
            this.putBodyParameter("healthCheckConfig", healthCheckConfig);
            this.healthCheckConfig = healthCheckConfig;
            return this;
        }

        /**
         * <p>The panic threshold for health checks. When the proportion of healthy nodes is higher than this threshold, requests are sent only to healthy nodes. When the proportion is lower than or equal to this threshold, health checks are effectively disabled, and requests are sent to all nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder healthyPanicThreshold(Float healthyPanicThreshold) {
            this.putBodyParameter("healthyPanicThreshold", healthyPanicThreshold);
            this.healthyPanicThreshold = healthyPanicThreshold;
            return this;
        }

        /**
         * <p>The ID of the model provider.</p>
         * 
         * <strong>example:</strong>
         * <p>mp-xxx****</p>
         */
        public Builder modelProviderId(String modelProviderId) {
            this.putBodyParameter("modelProviderId", modelProviderId);
            this.modelProviderId = modelProviderId;
            return this;
        }

        /**
         * <p>The parameter settings for passive health checks.</p>
         */
        public Builder outlierDetectionConfig(OutlierDetectionConfig outlierDetectionConfig) {
            this.putBodyParameter("outlierDetectionConfig", outlierDetectionConfig);
            this.outlierDetectionConfig = outlierDetectionConfig;
            return this;
        }

        /**
         * <p>The list of ports listened to by the service.</p>
         */
        public Builder ports(java.util.List<Ports> ports) {
            this.putBodyParameter("ports", ports);
            this.ports = ports;
            return this;
        }

        /**
         * <p>The protocol type of the service, such as HTTP.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        public Builder protocol(String protocol) {
            this.putBodyParameter("protocol", protocol);
            this.protocol = protocol;
            return this;
        }

        /**
         * <p>Specifies whether to access backend services through a VPC. If omitted, the original setting is retained.</p>
         */
        public Builder useSocks5Proxy(Boolean useSocks5Proxy) {
            this.putBodyParameter("useSocks5Proxy", useSocks5Proxy);
            this.useSocks5Proxy = useSocks5Proxy;
            return this;
        }

        @Override
        public UpdateServiceRequest build() {
            return new UpdateServiceRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateServiceRequest} extends {@link TeaModel}
     *
     * <p>UpdateServiceRequest</p>
     */
    public static class HealthCheckConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enable")
        private Boolean enable;

        @com.aliyun.core.annotation.NameInMap("expectedStatuses")
        private java.util.List<String> expectedStatuses;

        @com.aliyun.core.annotation.NameInMap("healthyThreshold")
        private Integer healthyThreshold;

        @com.aliyun.core.annotation.NameInMap("httpHost")
        private String httpHost;

        @com.aliyun.core.annotation.NameInMap("httpPath")
        private String httpPath;

        @com.aliyun.core.annotation.NameInMap("interval")
        private Integer interval;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("timeout")
        private Integer timeout;

        @com.aliyun.core.annotation.NameInMap("unhealthyThreshold")
        private Integer unhealthyThreshold;

        private HealthCheckConfig(Builder builder) {
            this.enable = builder.enable;
            this.expectedStatuses = builder.expectedStatuses;
            this.healthyThreshold = builder.healthyThreshold;
            this.httpHost = builder.httpHost;
            this.httpPath = builder.httpPath;
            this.interval = builder.interval;
            this.protocol = builder.protocol;
            this.timeout = builder.timeout;
            this.unhealthyThreshold = builder.unhealthyThreshold;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HealthCheckConfig create() {
            return builder().build();
        }

        /**
         * @return enable
         */
        public Boolean getEnable() {
            return this.enable;
        }

        /**
         * @return expectedStatuses
         */
        public java.util.List<String> getExpectedStatuses() {
            return this.expectedStatuses;
        }

        /**
         * @return healthyThreshold
         */
        public Integer getHealthyThreshold() {
            return this.healthyThreshold;
        }

        /**
         * @return httpHost
         */
        public String getHttpHost() {
            return this.httpHost;
        }

        /**
         * @return httpPath
         */
        public String getHttpPath() {
            return this.httpPath;
        }

        /**
         * @return interval
         */
        public Integer getInterval() {
            return this.interval;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return timeout
         */
        public Integer getTimeout() {
            return this.timeout;
        }

        /**
         * @return unhealthyThreshold
         */
        public Integer getUnhealthyThreshold() {
            return this.unhealthyThreshold;
        }

        public static final class Builder {
            private Boolean enable; 
            private java.util.List<String> expectedStatuses; 
            private Integer healthyThreshold; 
            private String httpHost; 
            private String httpPath; 
            private Integer interval; 
            private String protocol; 
            private Integer timeout; 
            private Integer unhealthyThreshold; 

            private Builder() {
            } 

            private Builder(HealthCheckConfig model) {
                this.enable = model.enable;
                this.expectedStatuses = model.expectedStatuses;
                this.healthyThreshold = model.healthyThreshold;
                this.httpHost = model.httpHost;
                this.httpPath = model.httpPath;
                this.interval = model.interval;
                this.protocol = model.protocol;
                this.timeout = model.timeout;
                this.unhealthyThreshold = model.unhealthyThreshold;
            } 

            /**
             * <p>Specifies whether to enable health checks for the service.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enable(Boolean enable) {
                this.enable = enable;
                return this;
            }

            /**
             * <p>The list of normal HTTP status codes returned in responses. This parameter is required when the protocol is HTTP.</p>
             */
            public Builder expectedStatuses(java.util.List<String> expectedStatuses) {
                this.expectedStatuses = expectedStatuses;
                return this;
            }

            /**
             * <p>The healthy threshold for health checks.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder healthyThreshold(Integer healthyThreshold) {
                this.healthyThreshold = healthyThreshold;
                return this;
            }

            /**
             * <p>The domain name for health checks. This parameter is optional and can be configured when the protocol is HTTP.</p>
             * 
             * <strong>example:</strong>
             * <p>dev.itemcener.com</p>
             */
            public Builder httpHost(String httpHost) {
                this.httpHost = httpHost;
                return this;
            }

            /**
             * <p>The request path for health checks. This parameter is required when the protocol is HTTP.</p>
             * 
             * <strong>example:</strong>
             * <p>/healthz</p>
             */
            public Builder httpPath(String httpPath) {
                this.httpPath = httpPath;
                return this;
            }

            /**
             * <p>The health check interval. Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder interval(Integer interval) {
                this.interval = interval;
                return this;
            }

            /**
             * <p>The protocol used for health checks.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The response timeout period for health checks. Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder timeout(Integer timeout) {
                this.timeout = timeout;
                return this;
            }

            /**
             * <p>The unhealthy threshold for health checks.</p>
             * 
             * <strong>example:</strong>
             * <p>22</p>
             */
            public Builder unhealthyThreshold(Integer unhealthyThreshold) {
                this.unhealthyThreshold = unhealthyThreshold;
                return this;
            }

            public HealthCheckConfig build() {
                return new HealthCheckConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateServiceRequest} extends {@link TeaModel}
     *
     * <p>UpdateServiceRequest</p>
     */
    public static class OutlierDetectionConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("baseEjectionTime")
        private Integer baseEjectionTime;

        @com.aliyun.core.annotation.NameInMap("enable")
        private Boolean enable;

        @com.aliyun.core.annotation.NameInMap("failurePercentageMinimumHosts")
        private Integer failurePercentageMinimumHosts;

        @com.aliyun.core.annotation.NameInMap("failurePercentageThreshold")
        private Integer failurePercentageThreshold;

        @com.aliyun.core.annotation.NameInMap("interval")
        private Integer interval;

        private OutlierDetectionConfig(Builder builder) {
            this.baseEjectionTime = builder.baseEjectionTime;
            this.enable = builder.enable;
            this.failurePercentageMinimumHosts = builder.failurePercentageMinimumHosts;
            this.failurePercentageThreshold = builder.failurePercentageThreshold;
            this.interval = builder.interval;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OutlierDetectionConfig create() {
            return builder().build();
        }

        /**
         * @return baseEjectionTime
         */
        public Integer getBaseEjectionTime() {
            return this.baseEjectionTime;
        }

        /**
         * @return enable
         */
        public Boolean getEnable() {
            return this.enable;
        }

        /**
         * @return failurePercentageMinimumHosts
         */
        public Integer getFailurePercentageMinimumHosts() {
            return this.failurePercentageMinimumHosts;
        }

        /**
         * @return failurePercentageThreshold
         */
        public Integer getFailurePercentageThreshold() {
            return this.failurePercentageThreshold;
        }

        /**
         * @return interval
         */
        public Integer getInterval() {
            return this.interval;
        }

        public static final class Builder {
            private Integer baseEjectionTime; 
            private Boolean enable; 
            private Integer failurePercentageMinimumHosts; 
            private Integer failurePercentageThreshold; 
            private Integer interval; 

            private Builder() {
            } 

            private Builder(OutlierDetectionConfig model) {
                this.baseEjectionTime = model.baseEjectionTime;
                this.enable = model.enable;
                this.failurePercentageMinimumHosts = model.failurePercentageMinimumHosts;
                this.failurePercentageThreshold = model.failurePercentageThreshold;
                this.interval = model.interval;
            } 

            /**
             * <p>The initial isolation duration after a node is ejected, such as 30 seconds. The isolation time is calculated as k * base_ejection_time, where the initial value of k is 1. The isolation time is extended each time the node is ejected by incrementing k by 1. If consecutive health checks are normal, the isolation time is gradually reduced by decrementing k by 1.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder baseEjectionTime(Integer baseEjectionTime) {
                this.baseEjectionTime = baseEjectionTime;
                return this;
            }

            /**
             * <p>Specifies whether to enable outlier detection.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enable(Boolean enable) {
                this.enable = enable;
                return this;
            }

            /**
             * <p>The panic threshold.</p>
             * <p>When the proportion of healthy nodes in the service is greater than the panic threshold, health checks take effect normally, and requests are sent only to healthy nodes, not to ejected nodes.
             * When the proportion of healthy nodes in the service is less than or equal to the panic threshold, health checks are effectively disabled, and requests are sent to all nodes, including ejected nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder failurePercentageMinimumHosts(Integer failurePercentageMinimumHosts) {
                this.failurePercentageMinimumHosts = failurePercentageMinimumHosts;
                return this;
            }

            /**
             * <p>The failure percentage threshold. When the proportion of failed requests for a node reaches this threshold, the system triggers the ejection mechanism for the node.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder failurePercentageThreshold(Integer failurePercentageThreshold) {
                this.failurePercentageThreshold = failurePercentageThreshold;
                return this;
            }

            /**
             * <p>The interval for outlier detection. Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder interval(Integer interval) {
                this.interval = interval;
                return this;
            }

            public OutlierDetectionConfig build() {
                return new OutlierDetectionConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateServiceRequest} extends {@link TeaModel}
     *
     * <p>UpdateServiceRequest</p>
     */
    public static class Ports extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        private Ports(Builder builder) {
            this.name = builder.name;
            this.port = builder.port;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Ports create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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

        public static final class Builder {
            private String name; 
            private Integer port; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(Ports model) {
                this.name = model.name;
                this.port = model.port;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The name of the service port.</p>
             * 
             * <strong>example:</strong>
             * <p>catalog</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The port number listened to by the service.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The protocol used by the port, such as TCP or UDP.</p>
             * 
             * <strong>example:</strong>
             * <p>TCP|UDP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public Ports build() {
                return new Ports(this);
            } 

        } 

    }
}
