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
 * {@link CreateServiceRequest} extends {@link RequestModel}
 *
 * <p>CreateServiceRequest</p>
 */
public class CreateServiceRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("serviceConfigs")
    private java.util.List<ServiceConfigs> serviceConfigs;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sourceType")
    private String sourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateServiceRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.resourceGroupId = builder.resourceGroupId;
        this.serviceConfigs = builder.serviceConfigs;
        this.sourceType = builder.sourceType;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateServiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return serviceConfigs
     */
    public java.util.List<ServiceConfigs> getServiceConfigs() {
        return this.serviceConfigs;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateServiceRequest, Builder> {
        private String gatewayId; 
        private String resourceGroupId; 
        private java.util.List<ServiceConfigs> serviceConfigs; 
        private String sourceType; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateServiceRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.resourceGroupId = request.resourceGroupId;
            this.serviceConfigs = request.serviceConfigs;
            this.sourceType = request.sourceType;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The gateway ID.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-cq7l5s5lhtg***</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putBodyParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-xxx</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putBodyParameter("resourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The list of service configurations. At least one service configuration must be included.</p>
         */
        public Builder serviceConfigs(java.util.List<ServiceConfigs> serviceConfigs) {
            this.putBodyParameter("serviceConfigs", serviceConfigs);
            this.serviceConfigs = serviceConfigs;
            return this;
        }

        /**
         * <p>The service source. Valid values:</p>
         * <ul>
         * <li>MSE_NACOS: Services in MSE Nacos</li>
         * <li>K8S: Services in a Container Service for Kubernetes cluster</li>
         * <li>VIP: Fixed address services</li>
         * <li>DNS: DNS domain name services</li>
         * <li>FC3: Services in Function Compute</li>
         * <li>SAE_K8S_SERVICE: SAE Kubernetes services</li>
         * <li>AI: AI services</li>
         * <li>AGENT: Agent services</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MSE_NACOS</p>
         */
        public Builder sourceType(String sourceType) {
            this.putBodyParameter("sourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        /**
         * <p>The client token. You can generate a globally unique value (a UUID is recommended) with a maximum length of 64 characters to ensure idempotency. If the first request succeeds, repeated requests with the same ClientToken and identical parameters within approximately 24 hours directly return the serviceIds created in the first request without creating services again. If a repeated request has the same ClientToken but different parameters, the IdempotentParameterMismatch error is returned. If the first request is still being processed, the IdempotentProcessing error is returned. If this parameter is not specified, idempotency control is disabled, and the behavior is consistent with the existing version.</p>
         * 
         * <strong>example:</strong>
         * <p>create-service-client-token-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateServiceRequest build() {
            return new CreateServiceRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateServiceRequest} extends {@link TeaModel}
     *
     * <p>CreateServiceRequest</p>
     */
    public static class ValidationOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("skipVerifyAIChatCompletion")
        private Boolean skipVerifyAIChatCompletion;

        private ValidationOptions(Builder builder) {
            this.skipVerifyAIChatCompletion = builder.skipVerifyAIChatCompletion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ValidationOptions create() {
            return builder().build();
        }

        /**
         * @return skipVerifyAIChatCompletion
         */
        public Boolean getSkipVerifyAIChatCompletion() {
            return this.skipVerifyAIChatCompletion;
        }

        public static final class Builder {
            private Boolean skipVerifyAIChatCompletion; 

            private Builder() {
            } 

            private Builder(ValidationOptions model) {
                this.skipVerifyAIChatCompletion = model.skipVerifyAIChatCompletion;
            } 

            /**
             * <p>Specifies whether to skip the AI chat completion validation.</p>
             */
            public Builder skipVerifyAIChatCompletion(Boolean skipVerifyAIChatCompletion) {
                this.skipVerifyAIChatCompletion = skipVerifyAIChatCompletion;
                return this;
            }

            public ValidationOptions build() {
                return new ValidationOptions(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateServiceRequest} extends {@link TeaModel}
     *
     * <p>CreateServiceRequest</p>
     */
    public static class ServiceConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("addresses")
        private java.util.List<String> addresses;

        @com.aliyun.core.annotation.NameInMap("agentServiceConfig")
        private AgentServiceConfig agentServiceConfig;

        @com.aliyun.core.annotation.NameInMap("aiServiceConfig")
        private AiServiceConfig aiServiceConfig;

        @com.aliyun.core.annotation.NameInMap("dnsServers")
        private java.util.List<String> dnsServers;

        @com.aliyun.core.annotation.NameInMap("expressType")
        private String expressType;

        @com.aliyun.core.annotation.NameInMap("groupName")
        private String groupName;

        @com.aliyun.core.annotation.NameInMap("modelProviderId")
        private String modelProviderId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("namespace")
        private String namespace;

        @com.aliyun.core.annotation.NameInMap("qualifier")
        private String qualifier;

        @com.aliyun.core.annotation.NameInMap("sourceId")
        private String sourceId;

        @com.aliyun.core.annotation.NameInMap("useSocks5Proxy")
        private Boolean useSocks5Proxy;

        @com.aliyun.core.annotation.NameInMap("validationOptions")
        private ValidationOptions validationOptions;

        private ServiceConfigs(Builder builder) {
            this.addresses = builder.addresses;
            this.agentServiceConfig = builder.agentServiceConfig;
            this.aiServiceConfig = builder.aiServiceConfig;
            this.dnsServers = builder.dnsServers;
            this.expressType = builder.expressType;
            this.groupName = builder.groupName;
            this.modelProviderId = builder.modelProviderId;
            this.name = builder.name;
            this.namespace = builder.namespace;
            this.qualifier = builder.qualifier;
            this.sourceId = builder.sourceId;
            this.useSocks5Proxy = builder.useSocks5Proxy;
            this.validationOptions = builder.validationOptions;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServiceConfigs create() {
            return builder().build();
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
         * @return groupName
         */
        public String getGroupName() {
            return this.groupName;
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
         * @return qualifier
         */
        public String getQualifier() {
            return this.qualifier;
        }

        /**
         * @return sourceId
         */
        public String getSourceId() {
            return this.sourceId;
        }

        /**
         * @return useSocks5Proxy
         */
        public Boolean getUseSocks5Proxy() {
            return this.useSocks5Proxy;
        }

        /**
         * @return validationOptions
         */
        public ValidationOptions getValidationOptions() {
            return this.validationOptions;
        }

        public static final class Builder {
            private java.util.List<String> addresses; 
            private AgentServiceConfig agentServiceConfig; 
            private AiServiceConfig aiServiceConfig; 
            private java.util.List<String> dnsServers; 
            private String expressType; 
            private String groupName; 
            private String modelProviderId; 
            private String name; 
            private String namespace; 
            private String qualifier; 
            private String sourceId; 
            private Boolean useSocks5Proxy; 
            private ValidationOptions validationOptions; 

            private Builder() {
            } 

            private Builder(ServiceConfigs model) {
                this.addresses = model.addresses;
                this.agentServiceConfig = model.agentServiceConfig;
                this.aiServiceConfig = model.aiServiceConfig;
                this.dnsServers = model.dnsServers;
                this.expressType = model.expressType;
                this.groupName = model.groupName;
                this.modelProviderId = model.modelProviderId;
                this.name = model.name;
                this.namespace = model.namespace;
                this.qualifier = model.qualifier;
                this.sourceId = model.sourceId;
                this.useSocks5Proxy = model.useSocks5Proxy;
                this.validationOptions = model.validationOptions;
            } 

            /**
             * <p>The list of domain names or fixed addresses.</p>
             */
            public Builder addresses(java.util.List<String> addresses) {
                this.addresses = addresses;
                return this;
            }

            /**
             * <p>The Agent service configuration. This parameter is required when sourceType is set to AGENT.</p>
             */
            public Builder agentServiceConfig(AgentServiceConfig agentServiceConfig) {
                this.agentServiceConfig = agentServiceConfig;
                return this;
            }

            /**
             * <p>The AI service configuration. This parameter is required when sourceType is set to AI.</p>
             */
            public Builder aiServiceConfig(AiServiceConfig aiServiceConfig) {
                this.aiServiceConfig = aiServiceConfig;
                return this;
            }

            /**
             * <p>The list of DNS server addresses.</p>
             */
            public Builder dnsServers(java.util.List<String> dnsServers) {
                this.dnsServers = dnsServers;
                return this;
            }

            /**
             * <p>The service expression type, which identifies the special type or mode of the service.</p>
             * 
             * <strong>example:</strong>
             * <p>Standard</p>
             */
            public Builder expressType(String expressType) {
                this.expressType = expressType;
                return this;
            }

            /**
             * <p>The service group name. This parameter is required when sourceType is set to MSE_NACOS.</p>
             * 
             * <strong>example:</strong>
             * <p>DEFAULT_GROUP</p>
             */
            public Builder groupName(String groupName) {
                this.groupName = groupName;
                return this;
            }

            /**
             * <p>The model provider ID. This parameter is applicable only to AI services.</p>
             * 
             * <strong>example:</strong>
             * <p>mp-xxx****</p>
             */
            public Builder modelProviderId(String modelProviderId) {
                this.modelProviderId = modelProviderId;
                return this;
            }

            /**
             * <p>The service name. This parameter is required for FC3.</p>
             * 
             * <strong>example:</strong>
             * <p>user-service</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The namespace of the service.</p>
             * <ul>
             * <li>If sourceType is set to K8S, this parameter specifies the namespace where the Kubernetes service resides.</li>
             * <li>If sourceType is set to MSE_NACOS, this parameter specifies the namespace in Nacos.
             * This parameter is required when sourceType is set to K8S or MSE_NACOS.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PUBLIC</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            /**
             * <p>The function version or alias.</p>
             * 
             * <strong>example:</strong>
             * <p>LATEST</p>
             */
            public Builder qualifier(String qualifier) {
                this.qualifier = qualifier;
                return this;
            }

            /**
             * <p>The service source ID. This parameter is required in scenarios with multiple Nacos instances.</p>
             * 
             * <strong>example:</strong>
             * <p>nacos-instance-001</p>
             */
            public Builder sourceId(String sourceId) {
                this.sourceId = sourceId;
                return this;
            }

            /**
             * <p>Specifies whether to access backend services through a VPC. If not specified, the default value is determined by the service type.</p>
             */
            public Builder useSocks5Proxy(Boolean useSocks5Proxy) {
                this.useSocks5Proxy = useSocks5Proxy;
                return this;
            }

            /**
             * <p>The validation options, which include configuration options related to service validation.</p>
             */
            public Builder validationOptions(ValidationOptions validationOptions) {
                this.validationOptions = validationOptions;
                return this;
            }

            public ServiceConfigs build() {
                return new ServiceConfigs(this);
            } 

        } 

    }
}
