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
 * {@link Service} extends {@link TeaModel}
 *
 * <p>Service</p>
 */
public class Service extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("addresses")
    private java.util.List<String> addresses;

    @com.aliyun.core.annotation.NameInMap("agentServiceConfig")
    private AgentServiceConfig agentServiceConfig;

    @com.aliyun.core.annotation.NameInMap("aiServiceConfig")
    private AiServiceConfig aiServiceConfig;

    @com.aliyun.core.annotation.NameInMap("createTimestamp")
    private Long createTimestamp;

    @com.aliyun.core.annotation.NameInMap("dnsServers")
    private java.util.List<String> dnsServers;

    @com.aliyun.core.annotation.NameInMap("expressType")
    private String expressType;

    @com.aliyun.core.annotation.NameInMap("gatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.NameInMap("groupName")
    private String groupName;

    @com.aliyun.core.annotation.NameInMap("healthCheck")
    private ServiceHealthCheck healthCheck;

    @com.aliyun.core.annotation.NameInMap("healthStatus")
    private String healthStatus;

    @com.aliyun.core.annotation.NameInMap("healthyPanicThreshold")
    private Float healthyPanicThreshold;

    @com.aliyun.core.annotation.NameInMap("labelDetails")
    private java.util.List<LabelDetail> labelDetails;

    @com.aliyun.core.annotation.NameInMap("modelProviderId")
    private String modelProviderId;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("outlierDetection")
    private OutlierDetection outlierDetection;

    @com.aliyun.core.annotation.NameInMap("outlierEndpoints")
    private java.util.List<String> outlierEndpoints;

    @com.aliyun.core.annotation.NameInMap("ports")
    private java.util.List<Ports> ports;

    @com.aliyun.core.annotation.NameInMap("protocol")
    private String protocol;

    @com.aliyun.core.annotation.NameInMap("qualifier")
    private String qualifier;

    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("runtimeDetailErrorCode")
    private String runtimeDetailErrorCode;

    @com.aliyun.core.annotation.NameInMap("runtimeDetailStatus")
    private String runtimeDetailStatus;

    @com.aliyun.core.annotation.NameInMap("serviceFQDN")
    private String serviceFQDN;

    @com.aliyun.core.annotation.NameInMap("serviceId")
    private String serviceId;

    @com.aliyun.core.annotation.NameInMap("serviceMetaData")
    private ServiceMetaData serviceMetaData;

    @com.aliyun.core.annotation.NameInMap("sourceType")
    private String sourceType;

    @com.aliyun.core.annotation.NameInMap("unhealthyEndpoints")
    private java.util.List<String> unhealthyEndpoints;

    @com.aliyun.core.annotation.NameInMap("updateTimestamp")
    private Long updateTimestamp;

    @com.aliyun.core.annotation.NameInMap("useSocks5Proxy")
    private Boolean useSocks5Proxy;

    @com.aliyun.core.annotation.NameInMap("versions")
    private java.util.List<Versions> versions;

    private Service(Builder builder) {
        this.addresses = builder.addresses;
        this.agentServiceConfig = builder.agentServiceConfig;
        this.aiServiceConfig = builder.aiServiceConfig;
        this.createTimestamp = builder.createTimestamp;
        this.dnsServers = builder.dnsServers;
        this.expressType = builder.expressType;
        this.gatewayId = builder.gatewayId;
        this.groupName = builder.groupName;
        this.healthCheck = builder.healthCheck;
        this.healthStatus = builder.healthStatus;
        this.healthyPanicThreshold = builder.healthyPanicThreshold;
        this.labelDetails = builder.labelDetails;
        this.modelProviderId = builder.modelProviderId;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.outlierDetection = builder.outlierDetection;
        this.outlierEndpoints = builder.outlierEndpoints;
        this.ports = builder.ports;
        this.protocol = builder.protocol;
        this.qualifier = builder.qualifier;
        this.resourceGroupId = builder.resourceGroupId;
        this.runtimeDetailErrorCode = builder.runtimeDetailErrorCode;
        this.runtimeDetailStatus = builder.runtimeDetailStatus;
        this.serviceFQDN = builder.serviceFQDN;
        this.serviceId = builder.serviceId;
        this.serviceMetaData = builder.serviceMetaData;
        this.sourceType = builder.sourceType;
        this.unhealthyEndpoints = builder.unhealthyEndpoints;
        this.updateTimestamp = builder.updateTimestamp;
        this.useSocks5Proxy = builder.useSocks5Proxy;
        this.versions = builder.versions;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Service create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return createTimestamp
     */
    public Long getCreateTimestamp() {
        return this.createTimestamp;
    }

    /**
     * @return dnsServers
     */
    public java.util.List<String> getDnsServers() {
        return this.dnsServers;
    }

    /**
     * @return expressType
     */
    public String getExpressType() {
        return this.expressType;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return groupName
     */
    public String getGroupName() {
        return this.groupName;
    }

    /**
     * @return healthCheck
     */
    public ServiceHealthCheck getHealthCheck() {
        return this.healthCheck;
    }

    /**
     * @return healthStatus
     */
    public String getHealthStatus() {
        return this.healthStatus;
    }

    /**
     * @return healthyPanicThreshold
     */
    public Float getHealthyPanicThreshold() {
        return this.healthyPanicThreshold;
    }

    /**
     * @return labelDetails
     */
    public java.util.List<LabelDetail> getLabelDetails() {
        return this.labelDetails;
    }

    /**
     * @return modelProviderId
     */
    public String getModelProviderId() {
        return this.modelProviderId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return outlierDetection
     */
    public OutlierDetection getOutlierDetection() {
        return this.outlierDetection;
    }

    /**
     * @return outlierEndpoints
     */
    public java.util.List<String> getOutlierEndpoints() {
        return this.outlierEndpoints;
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
     * @return qualifier
     */
    public String getQualifier() {
        return this.qualifier;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return runtimeDetailErrorCode
     */
    public String getRuntimeDetailErrorCode() {
        return this.runtimeDetailErrorCode;
    }

    /**
     * @return runtimeDetailStatus
     */
    public String getRuntimeDetailStatus() {
        return this.runtimeDetailStatus;
    }

    /**
     * @return serviceFQDN
     */
    public String getServiceFQDN() {
        return this.serviceFQDN;
    }

    /**
     * @return serviceId
     */
    public String getServiceId() {
        return this.serviceId;
    }

    /**
     * @return serviceMetaData
     */
    public ServiceMetaData getServiceMetaData() {
        return this.serviceMetaData;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    /**
     * @return unhealthyEndpoints
     */
    public java.util.List<String> getUnhealthyEndpoints() {
        return this.unhealthyEndpoints;
    }

    /**
     * @return updateTimestamp
     */
    public Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    /**
     * @return useSocks5Proxy
     */
    public Boolean getUseSocks5Proxy() {
        return this.useSocks5Proxy;
    }

    /**
     * @return versions
     */
    public java.util.List<Versions> getVersions() {
        return this.versions;
    }

    public static final class Builder {
        private java.util.List<String> addresses; 
        private AgentServiceConfig agentServiceConfig; 
        private AiServiceConfig aiServiceConfig; 
        private Long createTimestamp; 
        private java.util.List<String> dnsServers; 
        private String expressType; 
        private String gatewayId; 
        private String groupName; 
        private ServiceHealthCheck healthCheck; 
        private String healthStatus; 
        private Float healthyPanicThreshold; 
        private java.util.List<LabelDetail> labelDetails; 
        private String modelProviderId; 
        private String name; 
        private String namespace; 
        private OutlierDetection outlierDetection; 
        private java.util.List<String> outlierEndpoints; 
        private java.util.List<Ports> ports; 
        private String protocol; 
        private String qualifier; 
        private String resourceGroupId; 
        private String runtimeDetailErrorCode; 
        private String runtimeDetailStatus; 
        private String serviceFQDN; 
        private String serviceId; 
        private ServiceMetaData serviceMetaData; 
        private String sourceType; 
        private java.util.List<String> unhealthyEndpoints; 
        private Long updateTimestamp; 
        private Boolean useSocks5Proxy; 
        private java.util.List<Versions> versions; 

        private Builder() {
        } 

        private Builder(Service model) {
            this.addresses = model.addresses;
            this.agentServiceConfig = model.agentServiceConfig;
            this.aiServiceConfig = model.aiServiceConfig;
            this.createTimestamp = model.createTimestamp;
            this.dnsServers = model.dnsServers;
            this.expressType = model.expressType;
            this.gatewayId = model.gatewayId;
            this.groupName = model.groupName;
            this.healthCheck = model.healthCheck;
            this.healthStatus = model.healthStatus;
            this.healthyPanicThreshold = model.healthyPanicThreshold;
            this.labelDetails = model.labelDetails;
            this.modelProviderId = model.modelProviderId;
            this.name = model.name;
            this.namespace = model.namespace;
            this.outlierDetection = model.outlierDetection;
            this.outlierEndpoints = model.outlierEndpoints;
            this.ports = model.ports;
            this.protocol = model.protocol;
            this.qualifier = model.qualifier;
            this.resourceGroupId = model.resourceGroupId;
            this.runtimeDetailErrorCode = model.runtimeDetailErrorCode;
            this.runtimeDetailStatus = model.runtimeDetailStatus;
            this.serviceFQDN = model.serviceFQDN;
            this.serviceId = model.serviceId;
            this.serviceMetaData = model.serviceMetaData;
            this.sourceType = model.sourceType;
            this.unhealthyEndpoints = model.unhealthyEndpoints;
            this.updateTimestamp = model.updateTimestamp;
            this.useSocks5Proxy = model.useSocks5Proxy;
            this.versions = model.versions;
        } 

        /**
         * <p>The address information, such as an IP address or domain name list.</p>
         */
        public Builder addresses(java.util.List<String> addresses) {
            this.addresses = addresses;
            return this;
        }

        /**
         * <p>The agent service configuration.</p>
         */
        public Builder agentServiceConfig(AgentServiceConfig agentServiceConfig) {
            this.agentServiceConfig = agentServiceConfig;
            return this;
        }

        /**
         * <p>The AI service configuration.</p>
         */
        public Builder aiServiceConfig(AiServiceConfig aiServiceConfig) {
            this.aiServiceConfig = aiServiceConfig;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1725617840096</p>
         */
        public Builder createTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }

        /**
         * <p>The list of DNS servers.</p>
         */
        public Builder dnsServers(java.util.List<String> dnsServers) {
            this.dnsServers = dnsServers;
            return this;
        }

        /**
         * <p>The CloudFlow execution method.</p>
         * 
         * <strong>example:</strong>
         * <p>StartExecution</p>
         */
        public Builder expressType(String expressType) {
            this.expressType = expressType;
            return this;
        }

        /**
         * <p>The gateway instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-xxxx</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The service group name.</p>
         * 
         * <strong>example:</strong>
         * <p>publich</p>
         */
        public Builder groupName(String groupName) {
            this.groupName = groupName;
            return this;
        }

        /**
         * <p>The health check configuration.</p>
         */
        public Builder healthCheck(ServiceHealthCheck healthCheck) {
            this.healthCheck = healthCheck;
            return this;
        }

        /**
         * <p>The health check status. Valid values: Healthy and Unhealthy.</p>
         * 
         * <strong>example:</strong>
         * <p>Healthy</p>
         */
        public Builder healthStatus(String healthStatus) {
            this.healthStatus = healthStatus;
            return this;
        }

        /**
         * <p>The healthy panic threshold.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder healthyPanicThreshold(Float healthyPanicThreshold) {
            this.healthyPanicThreshold = healthyPanicThreshold;
            return this;
        }

        /**
         * <p>The label information of the service.</p>
         */
        public Builder labelDetails(java.util.List<LabelDetail> labelDetails) {
            this.labelDetails = labelDetails;
            return this;
        }

        /**
         * <p>The model provider resource ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mp-xxxx</p>
         */
        public Builder modelProviderId(String modelProviderId) {
            this.modelProviderId = modelProviderId;
            return this;
        }

        /**
         * <p>The service name.</p>
         * 
         * <strong>example:</strong>
         * <p>user-service</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The outlier instance ejection configuration.</p>
         */
        public Builder outlierDetection(OutlierDetection outlierDetection) {
            this.outlierDetection = outlierDetection;
            return this;
        }

        /**
         * <p>The ejected endpoints.</p>
         */
        public Builder outlierEndpoints(java.util.List<String> outlierEndpoints) {
            this.outlierEndpoints = outlierEndpoints;
            return this;
        }

        /**
         * <p>The list of port information.</p>
         */
        public Builder ports(java.util.List<Ports> ports) {
            this.ports = ports;
            return this;
        }

        /**
         * <p>The Terms of Service.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        public Builder protocol(String protocol) {
            this.protocol = protocol;
            return this;
        }

        /**
         * <p>The function qualifier.</p>
         * 
         * <strong>example:</strong>
         * <p>LATEST</p>
         */
        public Builder qualifier(String qualifier) {
            this.qualifier = qualifier;
            return this;
        }

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-xxx</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The masked error code in the runtime details.</p>
         * 
         * <strong>example:</strong>
         * <p>RuntimeEndpointTimeout</p>
         */
        public Builder runtimeDetailErrorCode(String runtimeDetailErrorCode) {
            this.runtimeDetailErrorCode = runtimeDetailErrorCode;
            return this;
        }

        /**
         * <p>The runtime detail status.</p>
         * 
         * <strong>example:</strong>
         * <p>Available</p>
         */
        public Builder runtimeDetailStatus(String runtimeDetailStatus) {
            this.runtimeDetailStatus = runtimeDetailStatus;
            return this;
        }

        /**
         * <p>The fully qualified domain name (FQDN) of the service.</p>
         * 
         * <strong>example:</strong>
         * <p>order-service.default.svc.cluster.local</p>
         */
        public Builder serviceFQDN(String serviceFQDN) {
            this.serviceFQDN = serviceFQDN;
            return this;
        }

        /**
         * <p>The unique service ID.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-cr6pk4tlhtgm***</p>
         */
        public Builder serviceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }

        /**
         * <p>The ExtProc reference status in the service list. This parameter is not returned if the relationship read fails.</p>
         */
        public Builder serviceMetaData(ServiceMetaData serviceMetaData) {
            this.serviceMetaData = serviceMetaData;
            return this;
        }

        /**
         * <p>The service source type.</p>
         * 
         * <strong>example:</strong>
         * <p>MSE_NACOS</p>
         */
        public Builder sourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }

        /**
         * <p>The unhealthy endpoints.</p>
         */
        public Builder unhealthyEndpoints(java.util.List<String> unhealthyEndpoints) {
            this.unhealthyEndpoints = unhealthyEndpoints;
            return this;
        }

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>1725868548440</p>
         */
        public Builder updateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }

        /**
         * <p>Specifies whether to access backend services through a VPC. If this parameter is not returned, the historical egress rules are used.</p>
         */
        public Builder useSocks5Proxy(Boolean useSocks5Proxy) {
            this.useSocks5Proxy = useSocks5Proxy;
            return this;
        }

        /**
         * <p>The list of service versions.</p>
         */
        public Builder versions(java.util.List<Versions> versions) {
            this.versions = versions;
            return this;
        }

        public Service build() {
            return new Service(this);
        } 

    } 

    /**
     * 
     * {@link Service} extends {@link TeaModel}
     *
     * <p>Service</p>
     */
    public static class OutlierDetection extends TeaModel {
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

        private OutlierDetection(Builder builder) {
            this.baseEjectionTime = builder.baseEjectionTime;
            this.enable = builder.enable;
            this.failurePercentageMinimumHosts = builder.failurePercentageMinimumHosts;
            this.failurePercentageThreshold = builder.failurePercentageThreshold;
            this.interval = builder.interval;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OutlierDetection create() {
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

            private Builder(OutlierDetection model) {
                this.baseEjectionTime = model.baseEjectionTime;
                this.enable = model.enable;
                this.failurePercentageMinimumHosts = model.failurePercentageMinimumHosts;
                this.failurePercentageThreshold = model.failurePercentageThreshold;
                this.interval = model.interval;
            } 

            /**
             * <p>The base ejection time in seconds. Valid values: 1 to 3600.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder baseEjectionTime(Integer baseEjectionTime) {
                this.baseEjectionTime = baseEjectionTime;
                return this;
            }

            /**
             * <p>Specifies whether to enable the feature.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enable(Boolean enable) {
                this.enable = enable;
                return this;
            }

            /**
             * <p>The minimum number of hosts. The value must be greater than or equal to 0.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder failurePercentageMinimumHosts(Integer failurePercentageMinimumHosts) {
                this.failurePercentageMinimumHosts = failurePercentageMinimumHosts;
                return this;
            }

            /**
             * <p>The failure percentage threshold. Valid values: 1 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder failurePercentageThreshold(Integer failurePercentageThreshold) {
                this.failurePercentageThreshold = failurePercentageThreshold;
                return this;
            }

            /**
             * <p>The detection interval in seconds. Valid values: 1 to 3600.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder interval(Integer interval) {
                this.interval = interval;
                return this;
            }

            public OutlierDetection build() {
                return new OutlierDetection(this);
            } 

        } 

    }
    /**
     * 
     * {@link Service} extends {@link TeaModel}
     *
     * <p>Service</p>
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
             * <p>The port name.</p>
             * 
             * <strong>example:</strong>
             * <p>user-service</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The port number.</p>
             * 
             * <strong>example:</strong>
             * <p>8080</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The protocol. Valid values: TCP and UDP.</p>
             * 
             * <strong>example:</strong>
             * <p>TCP</p>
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
    /**
     * 
     * {@link Service} extends {@link TeaModel}
     *
     * <p>Service</p>
     */
    public static class ServiceMetaData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dfpReferenced")
        private Boolean dfpReferenced;

        @com.aliyun.core.annotation.NameInMap("extProc")
        private Boolean extProc;

        private ServiceMetaData(Builder builder) {
            this.dfpReferenced = builder.dfpReferenced;
            this.extProc = builder.extProc;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServiceMetaData create() {
            return builder().build();
        }

        /**
         * @return dfpReferenced
         */
        public Boolean getDfpReferenced() {
            return this.dfpReferenced;
        }

        /**
         * @return extProc
         */
        public Boolean getExtProc() {
            return this.extProc;
        }

        public static final class Builder {
            private Boolean dfpReferenced; 
            private Boolean extProc; 

            private Builder() {
            } 

            private Builder(ServiceMetaData model) {
                this.dfpReferenced = model.dfpReferenced;
                this.extProc = model.extProc;
            } 

            /**
             * <p>Specifies whether the current service is referenced by the explicit DFP ExtProc binding of the gateway.</p>
             */
            public Builder dfpReferenced(Boolean dfpReferenced) {
                this.dfpReferenced = dfpReferenced;
                return this;
            }

            /**
             * <p>Specifies whether the current service is referenced by the ExtProc configuration of the same user and gateway.</p>
             */
            public Builder extProc(Boolean extProc) {
                this.extProc = extProc;
                return this;
            }

            public ServiceMetaData build() {
                return new ServiceMetaData(this);
            } 

        } 

    }
    /**
     * 
     * {@link Service} extends {@link TeaModel}
     *
     * <p>Service</p>
     */
    public static class Labels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private Labels(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Labels create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Labels model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The label key.</p>
             * 
             * <strong>example:</strong>
             * <p>version</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The label value.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Labels build() {
                return new Labels(this);
            } 

        } 

    }
    /**
     * 
     * {@link Service} extends {@link TeaModel}
     *
     * <p>Service</p>
     */
    public static class Versions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.List<Labels> labels;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private Versions(Builder builder) {
            this.labels = builder.labels;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Versions create() {
            return builder().build();
        }

        /**
         * @return labels
         */
        public java.util.List<Labels> getLabels() {
            return this.labels;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private java.util.List<Labels> labels; 
            private String name; 

            private Builder() {
            } 

            private Builder(Versions model) {
                this.labels = model.labels;
                this.name = model.name;
            } 

            /**
             * <p>The list of version labels.</p>
             */
            public Builder labels(java.util.List<Labels> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The version name.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Versions build() {
                return new Versions(this);
            } 

        } 

    }
}
