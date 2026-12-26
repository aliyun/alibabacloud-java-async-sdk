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
 * {@link ModelApiApiInfo} extends {@link TeaModel}
 *
 * <p>ModelApiApiInfo</p>
 */
public class ModelApiApiInfo extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("agentProtocols")
    private java.util.List<String> agentProtocols;

    @com.aliyun.core.annotation.NameInMap("basePath")
    private String basePath;

    @com.aliyun.core.annotation.NameInMap("creationClientToken")
    private String creationClientToken;

    @com.aliyun.core.annotation.NameInMap("deleteStatus")
    private String deleteStatus;

    @com.aliyun.core.annotation.NameInMap("deployCntMap")
    private java.util.Map<String, ModelApiApiInfoDeployCntMapValue> deployCntMap;

    @com.aliyun.core.annotation.NameInMap("deployErrorMessage")
    private String deployErrorMessage;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("domainIds")
    private java.util.List<String> domainIds;

    @com.aliyun.core.annotation.NameInMap("domainInfos")
    private java.util.List<ModelApiDomainInfo> domainInfos;

    @com.aliyun.core.annotation.NameInMap("enableAuth")
    private Boolean enableAuth;

    @com.aliyun.core.annotation.NameInMap("environmentId")
    private String environmentId;

    @com.aliyun.core.annotation.NameInMap("gatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.NameInMap("gatewayInfo")
    private GatewayInfo gatewayInfo;

    @com.aliyun.core.annotation.NameInMap("httpApiId")
    private String httpApiId;

    @com.aliyun.core.annotation.NameInMap("ingressInfo")
    private IngressInfo ingressInfo;

    @com.aliyun.core.annotation.NameInMap("modelApiInfo")
    private ModelApiInfo modelApiInfo;

    @com.aliyun.core.annotation.NameInMap("modelCardRuntimeDiagnostics")
    private java.util.List<ModelCardRuntimeDiagnostics> modelCardRuntimeDiagnostics;

    @com.aliyun.core.annotation.NameInMap("modelCategory")
    private String modelCategory;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("policyConfigs")
    private java.util.List<ModelApiPolicyConfig> policyConfigs;

    @com.aliyun.core.annotation.NameInMap("protocols")
    private java.util.List<String> protocols;

    @com.aliyun.core.annotation.NameInMap("publishedEndpoints")
    private java.util.List<PublishedEndpoints> publishedEndpoints;

    @com.aliyun.core.annotation.NameInMap("publishedExecution")
    private PublishedExecution publishedExecution;

    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("versionInfo")
    private HttpApiVersionInfo versionInfo;

    private ModelApiApiInfo(Builder builder) {
        this.agentProtocols = builder.agentProtocols;
        this.basePath = builder.basePath;
        this.creationClientToken = builder.creationClientToken;
        this.deleteStatus = builder.deleteStatus;
        this.deployCntMap = builder.deployCntMap;
        this.deployErrorMessage = builder.deployErrorMessage;
        this.description = builder.description;
        this.domainIds = builder.domainIds;
        this.domainInfos = builder.domainInfos;
        this.enableAuth = builder.enableAuth;
        this.environmentId = builder.environmentId;
        this.gatewayId = builder.gatewayId;
        this.gatewayInfo = builder.gatewayInfo;
        this.httpApiId = builder.httpApiId;
        this.ingressInfo = builder.ingressInfo;
        this.modelApiInfo = builder.modelApiInfo;
        this.modelCardRuntimeDiagnostics = builder.modelCardRuntimeDiagnostics;
        this.modelCategory = builder.modelCategory;
        this.name = builder.name;
        this.policyConfigs = builder.policyConfigs;
        this.protocols = builder.protocols;
        this.publishedEndpoints = builder.publishedEndpoints;
        this.publishedExecution = builder.publishedExecution;
        this.resourceGroupId = builder.resourceGroupId;
        this.status = builder.status;
        this.type = builder.type;
        this.versionInfo = builder.versionInfo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModelApiApiInfo create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentProtocols
     */
    public java.util.List<String> getAgentProtocols() {
        return this.agentProtocols;
    }

    /**
     * @return basePath
     */
    public String getBasePath() {
        return this.basePath;
    }

    /**
     * @return creationClientToken
     */
    public String getCreationClientToken() {
        return this.creationClientToken;
    }

    /**
     * @return deleteStatus
     */
    public String getDeleteStatus() {
        return this.deleteStatus;
    }

    /**
     * @return deployCntMap
     */
    public java.util.Map<String, ModelApiApiInfoDeployCntMapValue> getDeployCntMap() {
        return this.deployCntMap;
    }

    /**
     * @return deployErrorMessage
     */
    public String getDeployErrorMessage() {
        return this.deployErrorMessage;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return domainIds
     */
    public java.util.List<String> getDomainIds() {
        return this.domainIds;
    }

    /**
     * @return domainInfos
     */
    public java.util.List<ModelApiDomainInfo> getDomainInfos() {
        return this.domainInfos;
    }

    /**
     * @return enableAuth
     */
    public Boolean getEnableAuth() {
        return this.enableAuth;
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
     * @return httpApiId
     */
    public String getHttpApiId() {
        return this.httpApiId;
    }

    /**
     * @return ingressInfo
     */
    public IngressInfo getIngressInfo() {
        return this.ingressInfo;
    }

    /**
     * @return modelApiInfo
     */
    public ModelApiInfo getModelApiInfo() {
        return this.modelApiInfo;
    }

    /**
     * @return modelCardRuntimeDiagnostics
     */
    public java.util.List<ModelCardRuntimeDiagnostics> getModelCardRuntimeDiagnostics() {
        return this.modelCardRuntimeDiagnostics;
    }

    /**
     * @return modelCategory
     */
    public String getModelCategory() {
        return this.modelCategory;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return policyConfigs
     */
    public java.util.List<ModelApiPolicyConfig> getPolicyConfigs() {
        return this.policyConfigs;
    }

    /**
     * @return protocols
     */
    public java.util.List<String> getProtocols() {
        return this.protocols;
    }

    /**
     * @return publishedEndpoints
     */
    public java.util.List<PublishedEndpoints> getPublishedEndpoints() {
        return this.publishedEndpoints;
    }

    /**
     * @return publishedExecution
     */
    public PublishedExecution getPublishedExecution() {
        return this.publishedExecution;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return versionInfo
     */
    public HttpApiVersionInfo getVersionInfo() {
        return this.versionInfo;
    }

    public static final class Builder {
        private java.util.List<String> agentProtocols; 
        private String basePath; 
        private String creationClientToken; 
        private String deleteStatus; 
        private java.util.Map<String, ModelApiApiInfoDeployCntMapValue> deployCntMap; 
        private String deployErrorMessage; 
        private String description; 
        private java.util.List<String> domainIds; 
        private java.util.List<ModelApiDomainInfo> domainInfos; 
        private Boolean enableAuth; 
        private String environmentId; 
        private String gatewayId; 
        private GatewayInfo gatewayInfo; 
        private String httpApiId; 
        private IngressInfo ingressInfo; 
        private ModelApiInfo modelApiInfo; 
        private java.util.List<ModelCardRuntimeDiagnostics> modelCardRuntimeDiagnostics; 
        private String modelCategory; 
        private String name; 
        private java.util.List<ModelApiPolicyConfig> policyConfigs; 
        private java.util.List<String> protocols; 
        private java.util.List<PublishedEndpoints> publishedEndpoints; 
        private PublishedExecution publishedExecution; 
        private String resourceGroupId; 
        private String status; 
        private String type; 
        private HttpApiVersionInfo versionInfo; 

        private Builder() {
        } 

        private Builder(ModelApiApiInfo model) {
            this.agentProtocols = model.agentProtocols;
            this.basePath = model.basePath;
            this.creationClientToken = model.creationClientToken;
            this.deleteStatus = model.deleteStatus;
            this.deployCntMap = model.deployCntMap;
            this.deployErrorMessage = model.deployErrorMessage;
            this.description = model.description;
            this.domainIds = model.domainIds;
            this.domainInfos = model.domainInfos;
            this.enableAuth = model.enableAuth;
            this.environmentId = model.environmentId;
            this.gatewayId = model.gatewayId;
            this.gatewayInfo = model.gatewayInfo;
            this.httpApiId = model.httpApiId;
            this.ingressInfo = model.ingressInfo;
            this.modelApiInfo = model.modelApiInfo;
            this.modelCardRuntimeDiagnostics = model.modelCardRuntimeDiagnostics;
            this.modelCategory = model.modelCategory;
            this.name = model.name;
            this.policyConfigs = model.policyConfigs;
            this.protocols = model.protocols;
            this.publishedEndpoints = model.publishedEndpoints;
            this.publishedExecution = model.publishedExecution;
            this.resourceGroupId = model.resourceGroupId;
            this.status = model.status;
            this.type = model.type;
            this.versionInfo = model.versionInfo;
        } 

        /**
         * <p>The collection of agent protocols for the model API.</p>
         */
        public Builder agentProtocols(java.util.List<String> agentProtocols) {
            this.agentProtocols = agentProtocols;
            return this;
        }

        /**
         * <p>The API base path.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1</p>
         */
        public Builder basePath(String basePath) {
            this.basePath = basePath;
            return this;
        }

        /**
         * <p>The read-only association identifier for creation requests. Returned only within approximately 24 hours after the first persistence upon successful authentication and when uniquely associated with the same instance. Omitted for historical, expired, or ambiguous cases. Do not use this to determine whether publishing or authorization succeeded, and it does not replace idempotent creation records.</p>
         * 
         * <strong>example:</strong>
         * <p>b1907ca4-952c-4c5f-8d1f-0aa6ae339c96</p>
         */
        public Builder creationClientToken(String creationClientToken) {
            this.creationClientToken = creationClientToken;
            return this;
        }

        /**
         * <p>The read-only and optional deletion status of the new model API. Deleting indicates that the deletion request is accepted but not yet completed. DeleteFailed indicates that the background deletion failed, and you can retry the DeleteModelApi operation with the original clientToken. This field is not returned for normal publishing and historical offlining. The absence of this field does not indicate that the deletion is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>Deleting</p>
         */
        public Builder deleteStatus(String deleteStatus) {
            this.deleteStatus = deleteStatus;
            return this;
        }

        /**
         * <p>The publication status of the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;example-scope&quot;:{&quot;deployedCnt&quot;:1,&quot;cnt&quot;:1}}</p>
         */
        public Builder deployCntMap(java.util.Map<String, ModelApiApiInfoDeployCntMapValue> deployCntMap) {
            this.deployCntMap = deployCntMap;
            return this;
        }

        /**
         * <p>The read-only reason for publishing or deletion failure.</p>
         * 
         * <strong>example:</strong>
         * <p>The model configuration is unavailable</p>
         */
        public Builder deployErrorMessage(String deployErrorMessage) {
            this.deployErrorMessage = deployErrorMessage;
            return this;
        }

        /**
         * <p>The API description.</p>
         * 
         * <strong>example:</strong>
         * <p>Model API for business integration</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The selected domain IDs.</p>
         */
        public Builder domainIds(java.util.List<String> domainIds) {
            this.domainIds = domainIds;
            return this;
        }

        /**
         * <p>The read-only domain name details and default domain name flag.</p>
         */
        public Builder domainInfos(java.util.List<ModelApiDomainInfo> domainInfos) {
            this.domainInfos = domainInfos;
            return this;
        }

        /**
         * <p>Specifies whether to enable authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableAuth(Boolean enableAuth) {
            this.enableAuth = enableAuth;
            return this;
        }

        /**
         * <p>The read-only default environment ID of the bound instance.</p>
         * 
         * <strong>example:</strong>
         * <p>env-d00000000000000000000</p>
         */
        public Builder environmentId(String environmentId) {
            this.environmentId = environmentId;
            return this;
        }

        /**
         * <p>The ID of the gateway instance to which the API belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-d00000000000000000000</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The read-only information of the bound instance.</p>
         */
        public Builder gatewayInfo(GatewayInfo gatewayInfo) {
            this.gatewayInfo = gatewayInfo;
            return this;
        }

        /**
         * <p>The model API ID.</p>
         * 
         * <strong>example:</strong>
         * <p>api-xxx</p>
         */
        public Builder httpApiId(String httpApiId) {
            this.httpApiId = httpApiId;
            return this;
        }

        /**
         * <p>The HTTP ingress API information.</p>
         */
        public Builder ingressInfo(IngressInfo ingressInfo) {
            this.ingressInfo = ingressInfo;
            return this;
        }

        /**
         * <p>The public selection information of the model API.</p>
         */
        public Builder modelApiInfo(ModelApiInfo modelApiInfo) {
            this.modelApiInfo = modelApiInfo;
            return this;
        }

        /**
         * <p>The read-only runtime diagnostics information of the model card, derived from the original markers of the deployment configuration. This is used only for the readability and diagnosability of abnormal drafts.</p>
         */
        public Builder modelCardRuntimeDiagnostics(java.util.List<ModelCardRuntimeDiagnostics> modelCardRuntimeDiagnostics) {
            this.modelCardRuntimeDiagnostics = modelCardRuntimeDiagnostics;
            return this;
        }

        /**
         * <p>The model category of the model API.</p>
         * 
         * <strong>example:</strong>
         * <p>Text</p>
         */
        public Builder modelCategory(String modelCategory) {
            this.modelCategory = modelCategory;
            return this;
        }

        /**
         * <p>The API name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The inline configurations for AI request logs and AI security protection.</p>
         */
        public Builder policyConfigs(java.util.List<ModelApiPolicyConfig> policyConfigs) {
            this.policyConfigs = policyConfigs;
            return this;
        }

        /**
         * <p>The list of API protocols.</p>
         */
        public Builder protocols(java.util.List<String> protocols) {
            this.protocols = protocols;
            return this;
        }

        /**
         * <p>The read-only collection of successfully published path-specific executable models. This collection is empty when the snapshot is missing and does not represent consumer permissions.</p>
         */
        public Builder publishedEndpoints(java.util.List<PublishedEndpoints> publishedEndpoints) {
            this.publishedEndpoints = publishedEndpoints;
            return this;
        }

        /**
         * <p>The read-only execution rules of the most recent successful publishing. Fallback order is not inferred when historical evidence is missing.</p>
         */
        public Builder publishedExecution(PublishedExecution publishedExecution) {
            this.publishedExecution = publishedExecution;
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
         * <p>The publishing status on the bound instance. In the new version, Undeploying indicates that deletion is in progress, and UndeployFailed indicates that deletion failed. Refer to deleteStatus to determine whether the operation is a deletion.</p>
         * 
         * <strong>example:</strong>
         * <p>Deployed</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The API type.</p>
         * 
         * <strong>example:</strong>
         * <p>LLM</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The API versioning information.</p>
         */
        public Builder versionInfo(HttpApiVersionInfo versionInfo) {
            this.versionInfo = versionInfo;
            return this;
        }

        public ModelApiApiInfo build() {
            return new ModelApiApiInfo(this);
        } 

    } 

    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class EnvironmentInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("environmentId")
        private String environmentId;

        private EnvironmentInfo(Builder builder) {
            this.environmentId = builder.environmentId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EnvironmentInfo create() {
            return builder().build();
        }

        /**
         * @return environmentId
         */
        public String getEnvironmentId() {
            return this.environmentId;
        }

        public static final class Builder {
            private String environmentId; 

            private Builder() {
            } 

            private Builder(EnvironmentInfo model) {
                this.environmentId = model.environmentId;
            } 

            /**
             * <p>The environment ID.</p>
             * 
             * <strong>example:</strong>
             * <p>env-d00000000000000000000</p>
             */
            public Builder environmentId(String environmentId) {
                this.environmentId = environmentId;
                return this;
            }

            public EnvironmentInfo build() {
                return new EnvironmentInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class K8sClusterInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("clusterId")
        private String clusterId;

        private K8sClusterInfo(Builder builder) {
            this.clusterId = builder.clusterId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static K8sClusterInfo create() {
            return builder().build();
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        public static final class Builder {
            private String clusterId; 

            private Builder() {
            } 

            private Builder(K8sClusterInfo model) {
                this.clusterId = model.clusterId;
            } 

            /**
             * <p>The cluster ID.</p>
             * 
             * <strong>example:</strong>
             * <p>c00000000000000000000000000000001</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            public K8sClusterInfo build() {
                return new K8sClusterInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class IngressInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("environmentInfo")
        private EnvironmentInfo environmentInfo;

        @com.aliyun.core.annotation.NameInMap("ingressClass")
        private String ingressClass;

        @com.aliyun.core.annotation.NameInMap("k8sClusterInfo")
        private K8sClusterInfo k8sClusterInfo;

        @com.aliyun.core.annotation.NameInMap("overrideIngressIp")
        private Boolean overrideIngressIp;

        @com.aliyun.core.annotation.NameInMap("sourceId")
        private String sourceId;

        @com.aliyun.core.annotation.NameInMap("watchNamespace")
        private String watchNamespace;

        private IngressInfo(Builder builder) {
            this.environmentInfo = builder.environmentInfo;
            this.ingressClass = builder.ingressClass;
            this.k8sClusterInfo = builder.k8sClusterInfo;
            this.overrideIngressIp = builder.overrideIngressIp;
            this.sourceId = builder.sourceId;
            this.watchNamespace = builder.watchNamespace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IngressInfo create() {
            return builder().build();
        }

        /**
         * @return environmentInfo
         */
        public EnvironmentInfo getEnvironmentInfo() {
            return this.environmentInfo;
        }

        /**
         * @return ingressClass
         */
        public String getIngressClass() {
            return this.ingressClass;
        }

        /**
         * @return k8sClusterInfo
         */
        public K8sClusterInfo getK8sClusterInfo() {
            return this.k8sClusterInfo;
        }

        /**
         * @return overrideIngressIp
         */
        public Boolean getOverrideIngressIp() {
            return this.overrideIngressIp;
        }

        /**
         * @return sourceId
         */
        public String getSourceId() {
            return this.sourceId;
        }

        /**
         * @return watchNamespace
         */
        public String getWatchNamespace() {
            return this.watchNamespace;
        }

        public static final class Builder {
            private EnvironmentInfo environmentInfo; 
            private String ingressClass; 
            private K8sClusterInfo k8sClusterInfo; 
            private Boolean overrideIngressIp; 
            private String sourceId; 
            private String watchNamespace; 

            private Builder() {
            } 

            private Builder(IngressInfo model) {
                this.environmentInfo = model.environmentInfo;
                this.ingressClass = model.ingressClass;
                this.k8sClusterInfo = model.k8sClusterInfo;
                this.overrideIngressIp = model.overrideIngressIp;
                this.sourceId = model.sourceId;
                this.watchNamespace = model.watchNamespace;
            } 

            /**
             * <p>The environment context.</p>
             */
            public Builder environmentInfo(EnvironmentInfo environmentInfo) {
                this.environmentInfo = environmentInfo;
                return this;
            }

            /**
             * <p>The ingress class to listen on.</p>
             * 
             * <strong>example:</strong>
             * <p>apig</p>
             */
            public Builder ingressClass(String ingressClass) {
                this.ingressClass = ingressClass;
                return this;
            }

            /**
             * <p>The Kubernetes cluster information.</p>
             */
            public Builder k8sClusterInfo(K8sClusterInfo k8sClusterInfo) {
                this.k8sClusterInfo = k8sClusterInfo;
                return this;
            }

            /**
             * <p>Specifies whether to update the IP address in the ingress status.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder overrideIngressIp(Boolean overrideIngressIp) {
                this.overrideIngressIp = overrideIngressIp;
                return this;
            }

            /**
             * <p>The source ID.</p>
             * 
             * <strong>example:</strong>
             * <p>src-d00000000000000000000</p>
             */
            public Builder sourceId(String sourceId) {
                this.sourceId = sourceId;
                return this;
            }

            /**
             * <p>The namespace to watch.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder watchNamespace(String watchNamespace) {
                this.watchNamespace = watchNamespace;
                return this;
            }

            public IngressInfo build() {
                return new IngressInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class ResolvedModelSelection extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("complete")
        private Boolean complete;

        @com.aliyun.core.annotation.NameInMap("modelCardIds")
        private java.util.List<String> modelCardIds;

        private ResolvedModelSelection(Builder builder) {
            this.complete = builder.complete;
            this.modelCardIds = builder.modelCardIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResolvedModelSelection create() {
            return builder().build();
        }

        /**
         * @return complete
         */
        public Boolean getComplete() {
            return this.complete;
        }

        /**
         * @return modelCardIds
         */
        public java.util.List<String> getModelCardIds() {
            return this.modelCardIds;
        }

        public static final class Builder {
            private Boolean complete; 
            private java.util.List<String> modelCardIds; 

            private Builder() {
            } 

            private Builder(ResolvedModelSelection model) {
                this.complete = model.complete;
                this.modelCardIds = model.modelCardIds;
            } 

            /**
             * <p>Specifies whether the group expansion collection of the current configuration is completely read. The value is true and the array is empty for a completely empty group. The value is false for missing, illegal groups, or read failures. This does not represent the online publication or consumer permission status.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder complete(Boolean complete) {
                this.complete = complete;
                return this;
            }

            /**
             * <p>The model identities publicly selected in the current configuration, stably sorted and deduplicated. Logical models retain their own IDs and do not include fallback-only targets or underlying execution cards of logical models. This is an empty array when complete is false, which cannot be interpreted as zero models.</p>
             */
            public Builder modelCardIds(java.util.List<String> modelCardIds) {
                this.modelCardIds = modelCardIds;
                return this;
            }

            public ResolvedModelSelection build() {
                return new ResolvedModelSelection(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class ModelApiInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("directSupplyFallbackEnabled")
        private Boolean directSupplyFallbackEnabled;

        @com.aliyun.core.annotation.NameInMap("exposureMode")
        private String exposureMode;

        @com.aliyun.core.annotation.NameInMap("modelSelection")
        private ModelSelection modelSelection;

        @com.aliyun.core.annotation.NameInMap("resolvedModelSelection")
        private ResolvedModelSelection resolvedModelSelection;

        @com.aliyun.core.annotation.NameInMap("routingMode")
        private String routingMode;

        private ModelApiInfo(Builder builder) {
            this.directSupplyFallbackEnabled = builder.directSupplyFallbackEnabled;
            this.exposureMode = builder.exposureMode;
            this.modelSelection = builder.modelSelection;
            this.resolvedModelSelection = builder.resolvedModelSelection;
            this.routingMode = builder.routingMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelApiInfo create() {
            return builder().build();
        }

        /**
         * @return directSupplyFallbackEnabled
         */
        public Boolean getDirectSupplyFallbackEnabled() {
            return this.directSupplyFallbackEnabled;
        }

        /**
         * @return exposureMode
         */
        public String getExposureMode() {
            return this.exposureMode;
        }

        /**
         * @return modelSelection
         */
        public ModelSelection getModelSelection() {
            return this.modelSelection;
        }

        /**
         * @return resolvedModelSelection
         */
        public ResolvedModelSelection getResolvedModelSelection() {
            return this.resolvedModelSelection;
        }

        /**
         * @return routingMode
         */
        public String getRoutingMode() {
            return this.routingMode;
        }

        public static final class Builder {
            private Boolean directSupplyFallbackEnabled; 
            private String exposureMode; 
            private ModelSelection modelSelection; 
            private ResolvedModelSelection resolvedModelSelection; 
            private String routingMode; 

            private Builder() {
            } 

            private Builder(ModelApiInfo model) {
                this.directSupplyFallbackEnabled = model.directSupplyFallbackEnabled;
                this.exposureMode = model.exposureMode;
                this.modelSelection = model.modelSelection;
                this.resolvedModelSelection = model.resolvedModelSelection;
                this.routingMode = model.routingMode;
            } 

            /**
             * <p>The save state of the direct supply fallback. A value of false indicates that it is disabled. This only reflects the saved configuration and does not indicate successful publication or activation.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder directSupplyFallbackEnabled(Boolean directSupplyFallbackEnabled) {
                this.directSupplyFallbackEnabled = directSupplyFallbackEnabled;
                return this;
            }

            /**
             * <p>The model exposure mode. Only SELECTED is supported in the first phase.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECTED</p>
             */
            public Builder exposureMode(String exposureMode) {
                this.exposureMode = exposureMode;
                return this;
            }

            /**
             * <p>The model selection configuration.</p>
             */
            public Builder modelSelection(ModelSelection modelSelection) {
                this.modelSelection = modelSelection;
                return this;
            }

            /**
             * <p>The read-only collection of public models in the current configuration. The edit source of modelSelection is retained, and the successful online collection is still subject to publishedEndpoints.</p>
             */
            public Builder resolvedModelSelection(ResolvedModelSelection resolvedModelSelection) {
                this.resolvedModelSelection = resolvedModelSelection;
                return this;
            }

            /**
             * <p>The routing mode. Only Direct is supported in the first phase.</p>
             * 
             * <strong>example:</strong>
             * <p>Direct</p>
             */
            public Builder routingMode(String routingMode) {
                this.routingMode = routingMode;
                return this;
            }

            public ModelApiInfo build() {
                return new ModelApiInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class ModelCardRuntimeDiagnostics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deployConfigIndex")
        private Integer deployConfigIndex;

        @com.aliyun.core.annotation.NameInMap("gatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("invalidConfiguration")
        private Boolean invalidConfiguration;

        @com.aliyun.core.annotation.NameInMap("reasons")
        private java.util.List<String> reasons;

        private ModelCardRuntimeDiagnostics(Builder builder) {
            this.deployConfigIndex = builder.deployConfigIndex;
            this.gatewayId = builder.gatewayId;
            this.invalidConfiguration = builder.invalidConfiguration;
            this.reasons = builder.reasons;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelCardRuntimeDiagnostics create() {
            return builder().build();
        }

        /**
         * @return deployConfigIndex
         */
        public Integer getDeployConfigIndex() {
            return this.deployConfigIndex;
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return invalidConfiguration
         */
        public Boolean getInvalidConfiguration() {
            return this.invalidConfiguration;
        }

        /**
         * @return reasons
         */
        public java.util.List<String> getReasons() {
            return this.reasons;
        }

        public static final class Builder {
            private Integer deployConfigIndex; 
            private String gatewayId; 
            private Boolean invalidConfiguration; 
            private java.util.List<String> reasons; 

            private Builder() {
            } 

            private Builder(ModelCardRuntimeDiagnostics model) {
                this.deployConfigIndex = model.deployConfigIndex;
                this.gatewayId = model.gatewayId;
                this.invalidConfiguration = model.invalidConfiguration;
                this.reasons = model.reasons;
            } 

            /**
             * <p>The index of the corresponding deployment configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder deployConfigIndex(Integer deployConfigIndex) {
                this.deployConfigIndex = deployConfigIndex;
                return this;
            }

            /**
             * <p>The gateway instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-d00000000000000000000</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>Specifies whether the marker of the deployment configuration is an invalid configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder invalidConfiguration(Boolean invalidConfiguration) {
                this.invalidConfiguration = invalidConfiguration;
                return this;
            }

            /**
             * <p>The list of invalidity reasons.</p>
             */
            public Builder reasons(java.util.List<String> reasons) {
                this.reasons = reasons;
                return this;
            }

            public ModelCardRuntimeDiagnostics build() {
                return new ModelCardRuntimeDiagnostics(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class PublishedEndpoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endpoint")
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("modelCardIds")
        private java.util.List<String> modelCardIds;

        private PublishedEndpoints(Builder builder) {
            this.endpoint = builder.endpoint;
            this.modelCardIds = builder.modelCardIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PublishedEndpoints create() {
            return builder().build();
        }

        /**
         * @return endpoint
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return modelCardIds
         */
        public java.util.List<String> getModelCardIds() {
            return this.modelCardIds;
        }

        public static final class Builder {
            private String endpoint; 
            private java.util.List<String> modelCardIds; 

            private Builder() {
            } 

            private Builder(PublishedEndpoints model) {
                this.endpoint = model.endpoint;
                this.modelCardIds = model.modelCardIds;
            } 

            /**
             * <p>The name of the successfully published built-in endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>model-responses</p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The collection of executable ModelCard IDs successfully published for the path.</p>
             */
            public Builder modelCardIds(java.util.List<String> modelCardIds) {
                this.modelCardIds = modelCardIds;
                return this;
            }

            public PublishedEndpoints build() {
                return new PublishedEndpoints(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class Fallbacks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("convertTo")
        private String convertTo;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("protocolMode")
        private String protocolMode;

        @com.aliyun.core.annotation.NameInMap("source")
        private String source;

        private Fallbacks(Builder builder) {
            this.convertTo = builder.convertTo;
            this.name = builder.name;
            this.protocolMode = builder.protocolMode;
            this.source = builder.source;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Fallbacks create() {
            return builder().build();
        }

        /**
         * @return convertTo
         */
        public String getConvertTo() {
            return this.convertTo;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return protocolMode
         */
        public String getProtocolMode() {
            return this.protocolMode;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        public static final class Builder {
            private String convertTo; 
            private String name; 
            private String protocolMode; 
            private String source; 

            private Builder() {
            } 

            private Builder(Fallbacks model) {
                this.convertTo = model.convertTo;
                this.name = model.name;
                this.protocolMode = model.protocolMode;
                this.source = model.source;
            } 

            /**
             * <p>The target path, which is set to /v1/chat/completions only when converting new Messages.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder convertTo(String convertTo) {
                this.convertTo = convertTo;
                return this;
            }

            /**
             * <p>The display name of the target.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-plus</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The invocation mode of the last successful publication. Valid values: native, convert. Omitted for legacy targets.</p>
             * 
             * <strong>example:</strong>
             * <p>convert</p>
             */
            public Builder protocolMode(String protocolMode) {
                this.protocolMode = protocolMode;
                return this;
            }

            /**
             * <p>The source of the fallback target. Valid values: Explicit, Logical, or Platform.</p>
             * 
             * <strong>example:</strong>
             * <p>Explicit</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            public Fallbacks build() {
                return new Fallbacks(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class PrimaryTargets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("convertTo")
        private String convertTo;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("protocolMode")
        private String protocolMode;

        @com.aliyun.core.annotation.NameInMap("slot")
        private String slot;

        @com.aliyun.core.annotation.NameInMap("weight")
        private Integer weight;

        private PrimaryTargets(Builder builder) {
            this.convertTo = builder.convertTo;
            this.name = builder.name;
            this.protocolMode = builder.protocolMode;
            this.slot = builder.slot;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrimaryTargets create() {
            return builder().build();
        }

        /**
         * @return convertTo
         */
        public String getConvertTo() {
            return this.convertTo;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return protocolMode
         */
        public String getProtocolMode() {
            return this.protocolMode;
        }

        /**
         * @return slot
         */
        public String getSlot() {
            return this.slot;
        }

        /**
         * @return weight
         */
        public Integer getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private String convertTo; 
            private String name; 
            private String protocolMode; 
            private String slot; 
            private Integer weight; 

            private Builder() {
            } 

            private Builder(PrimaryTargets model) {
                this.convertTo = model.convertTo;
                this.name = model.name;
                this.protocolMode = model.protocolMode;
                this.slot = model.slot;
                this.weight = model.weight;
            } 

            /**
             * <p>The target path, which is set to /v1/chat/completions only when converting new Messages.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder convertTo(String convertTo) {
                this.convertTo = convertTo;
                return this;
            }

            /**
             * <p>The display name of the target.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-plus</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The invocation mode of the last successful publication. Valid values: native, convert. Omitted for legacy targets.</p>
             * 
             * <strong>example:</strong>
             * <p>convert</p>
             */
            public Builder protocolMode(String protocolMode) {
                this.protocolMode = protocolMode;
                return this;
            }

            /**
             * <p>The Auto slot.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder slot(String slot) {
                this.slot = slot;
                return this;
            }

            /**
             * <p>The weight of the positive weight target.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder weight(Integer weight) {
                this.weight = weight;
                return this;
            }

            public PrimaryTargets build() {
                return new PrimaryTargets(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class Reasons extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private Reasons(Builder builder) {
            this.code = builder.code;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Reasons create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String code; 
            private String name; 

            private Builder() {
            } 

            private Builder(Reasons model) {
                this.code = model.code;
                this.name = model.name;
            } 

            /**
             * <p>The reason code. Valid values: NotConfigured, BackupFiltered, PrimaryUnavailable, or PolicyUnsupported.</p>
             * 
             * <strong>example:</strong>
             * <p>BackupFiltered</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The display name of the filtered fallback.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-plus</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Reasons build() {
                return new Reasons(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class Entries extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("directSupply")
        private String directSupply;

        @com.aliyun.core.annotation.NameInMap("directSupplyModel")
        private String directSupplyModel;

        @com.aliyun.core.annotation.NameInMap("fallbacks")
        private java.util.List<Fallbacks> fallbacks;

        @com.aliyun.core.annotation.NameInMap("modelCardId")
        private String modelCardId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("policy")
        private String policy;

        @com.aliyun.core.annotation.NameInMap("primaryTargets")
        private java.util.List<PrimaryTargets> primaryTargets;

        @com.aliyun.core.annotation.NameInMap("reasons")
        private java.util.List<Reasons> reasons;

        private Entries(Builder builder) {
            this.directSupply = builder.directSupply;
            this.directSupplyModel = builder.directSupplyModel;
            this.fallbacks = builder.fallbacks;
            this.modelCardId = builder.modelCardId;
            this.name = builder.name;
            this.policy = builder.policy;
            this.primaryTargets = builder.primaryTargets;
            this.reasons = builder.reasons;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Entries create() {
            return builder().build();
        }

        /**
         * @return directSupply
         */
        public String getDirectSupply() {
            return this.directSupply;
        }

        /**
         * @return directSupplyModel
         */
        public String getDirectSupplyModel() {
            return this.directSupplyModel;
        }

        /**
         * @return fallbacks
         */
        public java.util.List<Fallbacks> getFallbacks() {
            return this.fallbacks;
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return policy
         */
        public String getPolicy() {
            return this.policy;
        }

        /**
         * @return primaryTargets
         */
        public java.util.List<PrimaryTargets> getPrimaryTargets() {
            return this.primaryTargets;
        }

        /**
         * @return reasons
         */
        public java.util.List<Reasons> getReasons() {
            return this.reasons;
        }

        public static final class Builder {
            private String directSupply; 
            private String directSupplyModel; 
            private java.util.List<Fallbacks> fallbacks; 
            private String modelCardId; 
            private String name; 
            private String policy; 
            private java.util.List<PrimaryTargets> primaryTargets; 
            private java.util.List<Reasons> reasons; 

            private Builder() {
            } 

            private Builder(Entries model) {
                this.directSupply = model.directSupply;
                this.directSupplyModel = model.directSupplyModel;
                this.fallbacks = model.fallbacks;
                this.modelCardId = model.modelCardId;
                this.name = model.name;
                this.policy = model.policy;
                this.primaryTargets = model.primaryTargets;
                this.reasons = model.reasons;
            } 

            /**
             * <p>The platform tail status. Valid values: Disabled, Unsupported, Appended, or Deduplicated.</p>
             * 
             * <strong>example:</strong>
             * <p>Appended</p>
             */
            public Builder directSupply(String directSupply) {
                this.directSupply = directSupply;
                return this;
            }

            /**
             * <p>The public platform tier selected in the last successful publication.</p>
             * 
             * <strong>example:</strong>
             * <p>aigw/pro</p>
             */
            public Builder directSupplyModel(String directSupplyModel) {
                this.directSupplyModel = directSupplyModel;
                return this;
            }

            /**
             * <p>The fallback targets ordered by attempt sequence. The platform tail is deduplicated based on existing execution rules.</p>
             */
            public Builder fallbacks(java.util.List<Fallbacks> fallbacks) {
                this.fallbacks = fallbacks;
                return this;
            }

            /**
             * <p>The ID of the selected entry model. Do not use this to infer consumer permissions.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            /**
             * <p>The display name of the entry model.</p>
             * 
             * <strong>example:</strong>
             * <p>my-model</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The entry policy. Valid values: Direct, Mapping, Weighted, or Auto.</p>
             * 
             * <strong>example:</strong>
             * <p>Direct</p>
             */
            public Builder policy(String policy) {
                this.policy = policy;
                return this;
            }

            /**
             * <p>The primary targets or policy candidates, which do not represent the actual hit result of a specific request.</p>
             */
            public Builder primaryTargets(java.util.List<PrimaryTargets> primaryTargets) {
                this.primaryTargets = primaryTargets;
                return this;
            }

            /**
             * <p>The reasons for being inactive or unconfigured.</p>
             */
            public Builder reasons(java.util.List<Reasons> reasons) {
                this.reasons = reasons;
                return this;
            }

            public Entries build() {
                return new Entries(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class Endpoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deliveryMode")
        private String deliveryMode;

        @com.aliyun.core.annotation.NameInMap("endpoint")
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("entries")
        private java.util.List<Entries> entries;

        private Endpoints(Builder builder) {
            this.deliveryMode = builder.deliveryMode;
            this.endpoint = builder.endpoint;
            this.entries = builder.entries;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Endpoints create() {
            return builder().build();
        }

        /**
         * @return deliveryMode
         */
        public String getDeliveryMode() {
            return this.deliveryMode;
        }

        /**
         * @return endpoint
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return entries
         */
        public java.util.List<Entries> getEntries() {
            return this.entries;
        }

        public static final class Builder {
            private String deliveryMode; 
            private String endpoint; 
            private java.util.List<Entries> entries; 

            private Builder() {
            } 

            private Builder(Endpoints model) {
                this.deliveryMode = model.deliveryMode;
                this.endpoint = model.endpoint;
                this.entries = model.entries;
            } 

            /**
             * <p>The endpoint type. Valid values: standard and passthrough.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder deliveryMode(String deliveryMode) {
                this.deliveryMode = deliveryMode;
                return this;
            }

            /**
             * <p>The name of the built-in endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>create-chat-completion</p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The entry models and exclusions under the endpoint.</p>
             */
            public Builder entries(java.util.List<Entries> entries) {
                this.entries = entries;
                return this;
            }

            public Endpoints build() {
                return new Endpoints(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModelApiApiInfo} extends {@link TeaModel}
     *
     * <p>ModelApiApiInfo</p>
     */
    public static class PublishedExecution extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endpoints")
        private java.util.List<Endpoints> endpoints;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        private PublishedExecution(Builder builder) {
            this.endpoints = builder.endpoints;
            this.state = builder.state;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PublishedExecution create() {
            return builder().build();
        }

        /**
         * @return endpoints
         */
        public java.util.List<Endpoints> getEndpoints() {
            return this.endpoints;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        public static final class Builder {
            private java.util.List<Endpoints> endpoints; 
            private String state; 

            private Builder() {
            } 

            private Builder(PublishedExecution model) {
                this.endpoints = model.endpoints;
                this.state = model.state;
            } 

            /**
             * <p>The published endpoints.</p>
             */
            public Builder endpoints(java.util.List<Endpoints> endpoints) {
                this.endpoints = endpoints;
                return this;
            }

            /**
             * <p>The availability status of the most recent successful publishing result. Valid values: Available, NeverPublished, Offline, and Unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>Available</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            public PublishedExecution build() {
                return new PublishedExecution(this);
            } 

        } 

    }
}
