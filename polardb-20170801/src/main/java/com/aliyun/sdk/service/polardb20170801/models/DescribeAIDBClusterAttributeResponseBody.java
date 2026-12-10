// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAIDBClusterAttributeResponseBody</p>
 */
public class DescribeAIDBClusterAttributeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AiNodeType")
    private String aiNodeType;

    @com.aliyun.core.annotation.NameInMap("ApiKey")
    private String apiKey;

    @com.aliyun.core.annotation.NameInMap("BaseModelName")
    private String baseModelName;

    @com.aliyun.core.annotation.NameInMap("Command")
    private String command;

    @com.aliyun.core.annotation.NameInMap("ContainerEnv")
    private java.util.Map<String, String> containerEnv;

    @com.aliyun.core.annotation.NameInMap("CreationTime")
    private String creationTime;

    @com.aliyun.core.annotation.NameInMap("CurrentCapacity")
    private Long currentCapacity;

    @com.aliyun.core.annotation.NameInMap("CustomModelName")
    private String customModelName;

    @com.aliyun.core.annotation.NameInMap("CustomOssBucketName")
    private String customOssBucketName;

    @com.aliyun.core.annotation.NameInMap("CustomOssBucketPath")
    private String customOssBucketPath;

    @com.aliyun.core.annotation.NameInMap("CustomOssPath")
    private String customOssPath;

    @com.aliyun.core.annotation.NameInMap("DBClusterDescription")
    private String DBClusterDescription;

    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    private String DBClusterId;

    @com.aliyun.core.annotation.NameInMap("DBClusterStatus")
    private String DBClusterStatus;

    @com.aliyun.core.annotation.NameInMap("DBInstanceStatusDesc")
    private String DBInstanceStatusDesc;

    @com.aliyun.core.annotation.NameInMap("DBNodes")
    private java.util.List<DBNodes> DBNodes;

    @com.aliyun.core.annotation.NameInMap("DBVersion")
    private String DBVersion;

    @com.aliyun.core.annotation.NameInMap("DedicatedHostModel")
    private Boolean dedicatedHostModel;

    @com.aliyun.core.annotation.NameInMap("DeployForm")
    private String deployForm;

    @com.aliyun.core.annotation.NameInMap("DirectCommand")
    private String directCommand;

    @com.aliyun.core.annotation.NameInMap("DisplayModelName")
    private String displayModelName;

    @com.aliyun.core.annotation.NameInMap("EcsSecurityGroupId")
    private String ecsSecurityGroupId;

    @com.aliyun.core.annotation.NameInMap("EndpointList")
    private java.util.List<EndpointList> endpointList;

    @com.aliyun.core.annotation.NameInMap("EngineMetricCollectEnabled")
    private Boolean engineMetricCollectEnabled;

    @com.aliyun.core.annotation.NameInMap("ExpireTime")
    private String expireTime;

    @com.aliyun.core.annotation.NameInMap("Expired")
    private Boolean expired;

    @com.aliyun.core.annotation.NameInMap("GatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.NameInMap("GpuMetricCollectEnabled")
    private Boolean gpuMetricCollectEnabled;

    @com.aliyun.core.annotation.NameInMap("ImageName")
    private String imageName;

    @com.aliyun.core.annotation.NameInMap("InferenceEngine")
    private String inferenceEngine;

    @com.aliyun.core.annotation.NameInMap("InternalIp")
    private String internalIp;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("KVCacheInstanceId")
    private String KVCacheInstanceId;

    @com.aliyun.core.annotation.NameInMap("KubeClusterId")
    private String kubeClusterId;

    @com.aliyun.core.annotation.NameInMap("LockMode")
    private String lockMode;

    @com.aliyun.core.annotation.NameInMap("MaxQPM")
    private String maxQPM;

    @com.aliyun.core.annotation.NameInMap("MaxTPM")
    private String maxTPM;

    @com.aliyun.core.annotation.NameInMap("ModelId")
    private Object modelId;

    @com.aliyun.core.annotation.NameInMap("ModelName")
    private String modelName;

    @com.aliyun.core.annotation.NameInMap("ModelParams")
    private java.util.Map<String, ?> modelParams;

    @com.aliyun.core.annotation.NameInMap("ModelSpaceName")
    private String modelSpaceName;

    @com.aliyun.core.annotation.NameInMap("ModelType")
    private String modelType;

    @com.aliyun.core.annotation.NameInMap("OssPath")
    private String ossPath;

    @com.aliyun.core.annotation.NameInMap("PayType")
    private String payType;

    @com.aliyun.core.annotation.NameInMap("PfsInstanceId")
    private String pfsInstanceId;

    @com.aliyun.core.annotation.NameInMap("PfsPath")
    private String pfsPath;

    @com.aliyun.core.annotation.NameInMap("PreviousCustomOssPath")
    private String previousCustomOssPath;

    @com.aliyun.core.annotation.NameInMap("PublicIp")
    private String publicIp;

    @com.aliyun.core.annotation.NameInMap("PublicWeightId")
    private String publicWeightId;

    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RunType")
    private String runType;

    @com.aliyun.core.annotation.NameInMap("SecurityIPGroups")
    private java.util.List<SecurityIPGroups> securityIPGroups;

    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.NameInMap("StorageType")
    private String storageType;

    @com.aliyun.core.annotation.NameInMap("SupportedApis")
    private java.util.List<SupportedApis> supportedApis;

    @com.aliyun.core.annotation.NameInMap("TimeSlicesInfo")
    private TimeSlicesInfo timeSlicesInfo;

    @com.aliyun.core.annotation.NameInMap("TimeSlicesType")
    private String timeSlicesType;

    @com.aliyun.core.annotation.NameInMap("VPCId")
    private String VPCId;

    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    private String vSwitchId;

    @com.aliyun.core.annotation.NameInMap("VnodeKubernetesConfig")
    private VnodeKubernetesConfig vnodeKubernetesConfig;

    @com.aliyun.core.annotation.NameInMap("Volumes")
    private java.util.List<Volumes> volumes;

    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    @com.aliyun.core.annotation.NameInMap("ZoneIds")
    private String zoneIds;

    private DescribeAIDBClusterAttributeResponseBody(Builder builder) {
        this.aiNodeType = builder.aiNodeType;
        this.apiKey = builder.apiKey;
        this.baseModelName = builder.baseModelName;
        this.command = builder.command;
        this.containerEnv = builder.containerEnv;
        this.creationTime = builder.creationTime;
        this.currentCapacity = builder.currentCapacity;
        this.customModelName = builder.customModelName;
        this.customOssBucketName = builder.customOssBucketName;
        this.customOssBucketPath = builder.customOssBucketPath;
        this.customOssPath = builder.customOssPath;
        this.DBClusterDescription = builder.DBClusterDescription;
        this.DBClusterId = builder.DBClusterId;
        this.DBClusterStatus = builder.DBClusterStatus;
        this.DBInstanceStatusDesc = builder.DBInstanceStatusDesc;
        this.DBNodes = builder.DBNodes;
        this.DBVersion = builder.DBVersion;
        this.dedicatedHostModel = builder.dedicatedHostModel;
        this.deployForm = builder.deployForm;
        this.directCommand = builder.directCommand;
        this.displayModelName = builder.displayModelName;
        this.ecsSecurityGroupId = builder.ecsSecurityGroupId;
        this.endpointList = builder.endpointList;
        this.engineMetricCollectEnabled = builder.engineMetricCollectEnabled;
        this.expireTime = builder.expireTime;
        this.expired = builder.expired;
        this.gatewayId = builder.gatewayId;
        this.gpuMetricCollectEnabled = builder.gpuMetricCollectEnabled;
        this.imageName = builder.imageName;
        this.inferenceEngine = builder.inferenceEngine;
        this.internalIp = builder.internalIp;
        this.items = builder.items;
        this.KVCacheInstanceId = builder.KVCacheInstanceId;
        this.kubeClusterId = builder.kubeClusterId;
        this.lockMode = builder.lockMode;
        this.maxQPM = builder.maxQPM;
        this.maxTPM = builder.maxTPM;
        this.modelId = builder.modelId;
        this.modelName = builder.modelName;
        this.modelParams = builder.modelParams;
        this.modelSpaceName = builder.modelSpaceName;
        this.modelType = builder.modelType;
        this.ossPath = builder.ossPath;
        this.payType = builder.payType;
        this.pfsInstanceId = builder.pfsInstanceId;
        this.pfsPath = builder.pfsPath;
        this.previousCustomOssPath = builder.previousCustomOssPath;
        this.publicIp = builder.publicIp;
        this.publicWeightId = builder.publicWeightId;
        this.regionId = builder.regionId;
        this.requestId = builder.requestId;
        this.runType = builder.runType;
        this.securityIPGroups = builder.securityIPGroups;
        this.source = builder.source;
        this.storageType = builder.storageType;
        this.supportedApis = builder.supportedApis;
        this.timeSlicesInfo = builder.timeSlicesInfo;
        this.timeSlicesType = builder.timeSlicesType;
        this.VPCId = builder.VPCId;
        this.vSwitchId = builder.vSwitchId;
        this.vnodeKubernetesConfig = builder.vnodeKubernetesConfig;
        this.volumes = builder.volumes;
        this.zoneId = builder.zoneId;
        this.zoneIds = builder.zoneIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAIDBClusterAttributeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aiNodeType
     */
    public String getAiNodeType() {
        return this.aiNodeType;
    }

    /**
     * @return apiKey
     */
    public String getApiKey() {
        return this.apiKey;
    }

    /**
     * @return baseModelName
     */
    public String getBaseModelName() {
        return this.baseModelName;
    }

    /**
     * @return command
     */
    public String getCommand() {
        return this.command;
    }

    /**
     * @return containerEnv
     */
    public java.util.Map<String, String> getContainerEnv() {
        return this.containerEnv;
    }

    /**
     * @return creationTime
     */
    public String getCreationTime() {
        return this.creationTime;
    }

    /**
     * @return currentCapacity
     */
    public Long getCurrentCapacity() {
        return this.currentCapacity;
    }

    /**
     * @return customModelName
     */
    public String getCustomModelName() {
        return this.customModelName;
    }

    /**
     * @return customOssBucketName
     */
    public String getCustomOssBucketName() {
        return this.customOssBucketName;
    }

    /**
     * @return customOssBucketPath
     */
    public String getCustomOssBucketPath() {
        return this.customOssBucketPath;
    }

    /**
     * @return customOssPath
     */
    public String getCustomOssPath() {
        return this.customOssPath;
    }

    /**
     * @return DBClusterDescription
     */
    public String getDBClusterDescription() {
        return this.DBClusterDescription;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return DBClusterStatus
     */
    public String getDBClusterStatus() {
        return this.DBClusterStatus;
    }

    /**
     * @return DBInstanceStatusDesc
     */
    public String getDBInstanceStatusDesc() {
        return this.DBInstanceStatusDesc;
    }

    /**
     * @return DBNodes
     */
    public java.util.List<DBNodes> getDBNodes() {
        return this.DBNodes;
    }

    /**
     * @return DBVersion
     */
    public String getDBVersion() {
        return this.DBVersion;
    }

    /**
     * @return dedicatedHostModel
     */
    public Boolean getDedicatedHostModel() {
        return this.dedicatedHostModel;
    }

    /**
     * @return deployForm
     */
    public String getDeployForm() {
        return this.deployForm;
    }

    /**
     * @return directCommand
     */
    public String getDirectCommand() {
        return this.directCommand;
    }

    /**
     * @return displayModelName
     */
    public String getDisplayModelName() {
        return this.displayModelName;
    }

    /**
     * @return ecsSecurityGroupId
     */
    public String getEcsSecurityGroupId() {
        return this.ecsSecurityGroupId;
    }

    /**
     * @return endpointList
     */
    public java.util.List<EndpointList> getEndpointList() {
        return this.endpointList;
    }

    /**
     * @return engineMetricCollectEnabled
     */
    public Boolean getEngineMetricCollectEnabled() {
        return this.engineMetricCollectEnabled;
    }

    /**
     * @return expireTime
     */
    public String getExpireTime() {
        return this.expireTime;
    }

    /**
     * @return expired
     */
    public Boolean getExpired() {
        return this.expired;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return gpuMetricCollectEnabled
     */
    public Boolean getGpuMetricCollectEnabled() {
        return this.gpuMetricCollectEnabled;
    }

    /**
     * @return imageName
     */
    public String getImageName() {
        return this.imageName;
    }

    /**
     * @return inferenceEngine
     */
    public String getInferenceEngine() {
        return this.inferenceEngine;
    }

    /**
     * @return internalIp
     */
    public String getInternalIp() {
        return this.internalIp;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return KVCacheInstanceId
     */
    public String getKVCacheInstanceId() {
        return this.KVCacheInstanceId;
    }

    /**
     * @return kubeClusterId
     */
    public String getKubeClusterId() {
        return this.kubeClusterId;
    }

    /**
     * @return lockMode
     */
    public String getLockMode() {
        return this.lockMode;
    }

    /**
     * @return maxQPM
     */
    public String getMaxQPM() {
        return this.maxQPM;
    }

    /**
     * @return maxTPM
     */
    public String getMaxTPM() {
        return this.maxTPM;
    }

    /**
     * @return modelId
     */
    public Object getModelId() {
        return this.modelId;
    }

    /**
     * @return modelName
     */
    public String getModelName() {
        return this.modelName;
    }

    /**
     * @return modelParams
     */
    public java.util.Map<String, ?> getModelParams() {
        return this.modelParams;
    }

    /**
     * @return modelSpaceName
     */
    public String getModelSpaceName() {
        return this.modelSpaceName;
    }

    /**
     * @return modelType
     */
    public String getModelType() {
        return this.modelType;
    }

    /**
     * @return ossPath
     */
    public String getOssPath() {
        return this.ossPath;
    }

    /**
     * @return payType
     */
    public String getPayType() {
        return this.payType;
    }

    /**
     * @return pfsInstanceId
     */
    public String getPfsInstanceId() {
        return this.pfsInstanceId;
    }

    /**
     * @return pfsPath
     */
    public String getPfsPath() {
        return this.pfsPath;
    }

    /**
     * @return previousCustomOssPath
     */
    public String getPreviousCustomOssPath() {
        return this.previousCustomOssPath;
    }

    /**
     * @return publicIp
     */
    public String getPublicIp() {
        return this.publicIp;
    }

    /**
     * @return publicWeightId
     */
    public String getPublicWeightId() {
        return this.publicWeightId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return runType
     */
    public String getRunType() {
        return this.runType;
    }

    /**
     * @return securityIPGroups
     */
    public java.util.List<SecurityIPGroups> getSecurityIPGroups() {
        return this.securityIPGroups;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return storageType
     */
    public String getStorageType() {
        return this.storageType;
    }

    /**
     * @return supportedApis
     */
    public java.util.List<SupportedApis> getSupportedApis() {
        return this.supportedApis;
    }

    /**
     * @return timeSlicesInfo
     */
    public TimeSlicesInfo getTimeSlicesInfo() {
        return this.timeSlicesInfo;
    }

    /**
     * @return timeSlicesType
     */
    public String getTimeSlicesType() {
        return this.timeSlicesType;
    }

    /**
     * @return VPCId
     */
    public String getVPCId() {
        return this.VPCId;
    }

    /**
     * @return vSwitchId
     */
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    /**
     * @return vnodeKubernetesConfig
     */
    public VnodeKubernetesConfig getVnodeKubernetesConfig() {
        return this.vnodeKubernetesConfig;
    }

    /**
     * @return volumes
     */
    public java.util.List<Volumes> getVolumes() {
        return this.volumes;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    /**
     * @return zoneIds
     */
    public String getZoneIds() {
        return this.zoneIds;
    }

    public static final class Builder {
        private String aiNodeType; 
        private String apiKey; 
        private String baseModelName; 
        private String command; 
        private java.util.Map<String, String> containerEnv; 
        private String creationTime; 
        private Long currentCapacity; 
        private String customModelName; 
        private String customOssBucketName; 
        private String customOssBucketPath; 
        private String customOssPath; 
        private String DBClusterDescription; 
        private String DBClusterId; 
        private String DBClusterStatus; 
        private String DBInstanceStatusDesc; 
        private java.util.List<DBNodes> DBNodes; 
        private String DBVersion; 
        private Boolean dedicatedHostModel; 
        private String deployForm; 
        private String directCommand; 
        private String displayModelName; 
        private String ecsSecurityGroupId; 
        private java.util.List<EndpointList> endpointList; 
        private Boolean engineMetricCollectEnabled; 
        private String expireTime; 
        private Boolean expired; 
        private String gatewayId; 
        private Boolean gpuMetricCollectEnabled; 
        private String imageName; 
        private String inferenceEngine; 
        private String internalIp; 
        private java.util.List<Items> items; 
        private String KVCacheInstanceId; 
        private String kubeClusterId; 
        private String lockMode; 
        private String maxQPM; 
        private String maxTPM; 
        private Object modelId; 
        private String modelName; 
        private java.util.Map<String, ?> modelParams; 
        private String modelSpaceName; 
        private String modelType; 
        private String ossPath; 
        private String payType; 
        private String pfsInstanceId; 
        private String pfsPath; 
        private String previousCustomOssPath; 
        private String publicIp; 
        private String publicWeightId; 
        private String regionId; 
        private String requestId; 
        private String runType; 
        private java.util.List<SecurityIPGroups> securityIPGroups; 
        private String source; 
        private String storageType; 
        private java.util.List<SupportedApis> supportedApis; 
        private TimeSlicesInfo timeSlicesInfo; 
        private String timeSlicesType; 
        private String VPCId; 
        private String vSwitchId; 
        private VnodeKubernetesConfig vnodeKubernetesConfig; 
        private java.util.List<Volumes> volumes; 
        private String zoneId; 
        private String zoneIds; 

        private Builder() {
        } 

        private Builder(DescribeAIDBClusterAttributeResponseBody model) {
            this.aiNodeType = model.aiNodeType;
            this.apiKey = model.apiKey;
            this.baseModelName = model.baseModelName;
            this.command = model.command;
            this.containerEnv = model.containerEnv;
            this.creationTime = model.creationTime;
            this.currentCapacity = model.currentCapacity;
            this.customModelName = model.customModelName;
            this.customOssBucketName = model.customOssBucketName;
            this.customOssBucketPath = model.customOssBucketPath;
            this.customOssPath = model.customOssPath;
            this.DBClusterDescription = model.DBClusterDescription;
            this.DBClusterId = model.DBClusterId;
            this.DBClusterStatus = model.DBClusterStatus;
            this.DBInstanceStatusDesc = model.DBInstanceStatusDesc;
            this.DBNodes = model.DBNodes;
            this.DBVersion = model.DBVersion;
            this.dedicatedHostModel = model.dedicatedHostModel;
            this.deployForm = model.deployForm;
            this.directCommand = model.directCommand;
            this.displayModelName = model.displayModelName;
            this.ecsSecurityGroupId = model.ecsSecurityGroupId;
            this.endpointList = model.endpointList;
            this.engineMetricCollectEnabled = model.engineMetricCollectEnabled;
            this.expireTime = model.expireTime;
            this.expired = model.expired;
            this.gatewayId = model.gatewayId;
            this.gpuMetricCollectEnabled = model.gpuMetricCollectEnabled;
            this.imageName = model.imageName;
            this.inferenceEngine = model.inferenceEngine;
            this.internalIp = model.internalIp;
            this.items = model.items;
            this.KVCacheInstanceId = model.KVCacheInstanceId;
            this.kubeClusterId = model.kubeClusterId;
            this.lockMode = model.lockMode;
            this.maxQPM = model.maxQPM;
            this.maxTPM = model.maxTPM;
            this.modelId = model.modelId;
            this.modelName = model.modelName;
            this.modelParams = model.modelParams;
            this.modelSpaceName = model.modelSpaceName;
            this.modelType = model.modelType;
            this.ossPath = model.ossPath;
            this.payType = model.payType;
            this.pfsInstanceId = model.pfsInstanceId;
            this.pfsPath = model.pfsPath;
            this.previousCustomOssPath = model.previousCustomOssPath;
            this.publicIp = model.publicIp;
            this.publicWeightId = model.publicWeightId;
            this.regionId = model.regionId;
            this.requestId = model.requestId;
            this.runType = model.runType;
            this.securityIPGroups = model.securityIPGroups;
            this.source = model.source;
            this.storageType = model.storageType;
            this.supportedApis = model.supportedApis;
            this.timeSlicesInfo = model.timeSlicesInfo;
            this.timeSlicesType = model.timeSlicesType;
            this.VPCId = model.VPCId;
            this.vSwitchId = model.vSwitchId;
            this.vnodeKubernetesConfig = model.vnodeKubernetesConfig;
            this.volumes = model.volumes;
            this.zoneId = model.zoneId;
            this.zoneIds = model.zoneIds;
        } 

        /**
         * <p>The node type. Valid values:</p>
         * <ul>
         * <li><strong>vnode</strong>: ACK-managed.</li>
         * <li><strong>container</strong>: logon-enabled container.</li>
         * <li><strong>maas</strong>: model service.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>vnode</p>
         */
        public Builder aiNodeType(String aiNodeType) {
            this.aiNodeType = aiNodeType;
            return this;
        }

        /**
         * <p>The API key.</p>
         * 
         * <strong>example:</strong>
         * <p>example-api-key-123456</p>
         */
        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        /**
         * <p>The name of the registered foundation model.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-32b</p>
         */
        public Builder baseModelName(String baseModelName) {
            this.baseModelName = baseModelName;
            return this;
        }

        /**
         * <p>The startup command currently used by the model service.</p>
         * 
         * <strong>example:</strong>
         * <p>python -m vllm.entrypoints.openai.api_server</p>
         */
        public Builder command(String command) {
            this.command = command;
            return this;
        }

        /**
         * <p>The container environment variable dictionary. The case of business keys and the nested JSON value types are preserved.</p>
         */
        public Builder containerEnv(java.util.Map<String, String> containerEnv) {
            this.containerEnv = containerEnv;
            return this;
        }

        /**
         * <p>The time when the cluster was created. The time is displayed in ISO 8601 format in UTC (YYYY-MM-DDTHH:mm:ssZ).</p>
         * 
         * <strong>example:</strong>
         * <p>2020-08-14T05:58:42Z</p>
         */
        public Builder creationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }

        /**
         * <p>The current measured model capacity of the instance. The abstract capacity unit is 1000, which is equivalent to one L20N card.</p>
         * 
         * <strong>example:</strong>
         * <p>8000</p>
         */
        public Builder currentCapacity(Long currentCapacity) {
            this.currentCapacity = currentCapacity;
            return this;
        }

        /**
         * <p>The registered asset name of the custom model.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-32B</p>
         */
        public Builder customModelName(String customModelName) {
            this.customModelName = customModelName;
            return this;
        }

        /**
         * <p>The name of the OSS bucket for weights.</p>
         * 
         * <strong>example:</strong>
         * <p>model-bucket</p>
         */
        public Builder customOssBucketName(String customOssBucketName) {
            this.customOssBucketName = customOssBucketName;
            return this;
        }

        /**
         * <p>The path within the OSS bucket for weights.</p>
         * 
         * <strong>example:</strong>
         * <p>/models/qwen3</p>
         */
        public Builder customOssBucketPath(String customOssBucketPath) {
            this.customOssBucketPath = customOssBucketPath;
            return this;
        }

        /**
         * <p>The custom model OSS path currently used by the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>/my-model-bucket/models/qwen3</p>
         */
        public Builder customOssPath(String customOssPath) {
            this.customOssPath = customOssPath;
            return this;
        }

        /**
         * <p>The cluster description. Fuzzy match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder DBClusterDescription(String DBClusterDescription) {
            this.DBClusterDescription = DBClusterDescription;
            return this;
        }

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pc-**************</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The cluster status. Valid values:</p>
         * <ul>
         * <li><strong>Creating</strong>: The cluster is being created.</li>
         * <li><strong>Running</strong>: The cluster is running.</li>
         * <li><strong>Deleting</strong>: The cluster is being released.</li>
         * <li><strong>DBNodeCreating</strong>: Nodes are being added.</li>
         * <li><strong>DBNodeDeleting</strong>: Nodes are being deleted.</li>
         * <li><strong>ClassChanging</strong>: The node specifications are being changed. </li>
         * <li><strong>Deleted</strong>: The cluster is released.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder DBClusterStatus(String DBClusterStatus) {
            this.DBClusterStatus = DBClusterStatus;
            return this;
        }

        /**
         * <p>The database instance status description. ACTIVATION indicates that the instance is running.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVATION</p>
         */
        public Builder DBInstanceStatusDesc(String DBInstanceStatusDesc) {
            this.DBInstanceStatusDesc = DBInstanceStatusDesc;
            return this;
        }

        /**
         * <p>The details of the node information.</p>
         */
        public Builder DBNodes(java.util.List<DBNodes> DBNodes) {
            this.DBNodes = DBNodes;
            return this;
        }

        /**
         * <p>The cluster version. Valid values:</p>
         * <ul>
         * <li><strong>1.0</strong></li>
         * <li><strong>2.0</strong></li>
         * <li><strong>3.0</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        public Builder DBVersion(String DBVersion) {
            this.DBVersion = DBVersion;
            return this;
        }

        /**
         * <p>Indicates whether the dedicated host mode is used.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder dedicatedHostModel(Boolean dedicatedHostModel) {
            this.dedicatedHostModel = dedicatedHostModel;
            return this;
        }

        /**
         * <p>The deployment mode. Valid values: shared or dedicated. This field is independent of the ModelType asset type.</p>
         * 
         * <strong>example:</strong>
         * <p>dedicated</p>
         */
        public Builder deployForm(String deployForm) {
            this.deployForm = deployForm;
            return this;
        }

        /**
         * <p>The direct startup command registered for the dedicated model.</p>
         * 
         * <strong>example:</strong>
         * <p>python -m vllm.entrypoints.openai.api_server</p>
         */
        public Builder directCommand(String directCommand) {
            this.directCommand = directCommand;
            return this;
        }

        /**
         * <p>The current client-facing invocation name of the model instance.</p>
         * 
         * <strong>example:</strong>
         * <p>PFC</p>
         */
        public Builder displayModelName(String displayModelName) {
            this.displayModelName = displayModelName;
            return this;
        }

        /**
         * <p>The ID of the security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-xxxxxx</p>
         */
        public Builder ecsSecurityGroupId(String ecsSecurityGroupId) {
            this.ecsSecurityGroupId = ecsSecurityGroupId;
            return this;
        }

        /**
         * <p>The list of network endpoint addresses of the instance.</p>
         */
        public Builder endpointList(java.util.List<EndpointList> endpointList) {
            this.endpointList = endpointList;
            return this;
        }

        /**
         * <p>Indicates whether engine metric collection is enabled. This field is not returned if the status is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder engineMetricCollectEnabled(Boolean engineMetricCollectEnabled) {
            this.engineMetricCollectEnabled = engineMetricCollectEnabled;
            return this;
        }

        /**
         * <p>The expiration time of the cluster.</p>
         * <blockquote>
         * <p>A specific value is returned only for clusters whose billing method is <strong>Prepaid</strong> (subscription). For <strong>Postpaid</strong> (pay-as-you-go) clusters, an empty value is returned.</p>
         * </blockquote>
         * <p>The time is displayed in ISO 8601 format in UTC (YYYY-MM-DDTHH:mm:ssZ).</p>
         * 
         * <strong>example:</strong>
         * <p>2020-11-14T16:00:00Z</p>
         */
        public Builder expireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }

        /**
         * <p>Indicates whether the cluster has expired. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong></p>
         * </li>
         * <li><p><strong>false</strong></p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder expired(Boolean expired) {
            this.expired = expired;
            return this;
        }

        /**
         * <p>The AI gateway instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-2ze24rr575j5b18cg</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>Indicates whether GPU metric collection is enabled. This field is not returned if the status is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder gpuMetricCollectEnabled(Boolean gpuMetricCollectEnabled) {
            this.gpuMetricCollectEnabled = gpuMetricCollectEnabled;
            return this;
        }

        /**
         * <p>The current running image of the single model. This field is empty if the image cannot be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/customer/model:v1</p>
         */
        public Builder imageName(String imageName) {
            this.imageName = imageName;
            return this;
        }

        /**
         * <p>The model inference engine.</p>
         * 
         * <strong>example:</strong>
         * <p>sglang</p>
         */
        public Builder inferenceEngine(String inferenceEngine) {
            this.inferenceEngine = inferenceEngine;
            return this;
        }

        /**
         * <p>The internal IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>10.<em>.</em>.72</p>
         */
        public Builder internalIp(String internalIp) {
            this.internalIp = internalIp;
            return this;
        }

        /**
         * <p>The list of models returned in the space view, or the list of worker nodes returned in the single model view.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The ID of the KVCache instance.</p>
         * 
         * <strong>example:</strong>
         * <p>pkv-xxxxx</p>
         */
        public Builder KVCacheInstanceId(String KVCacheInstanceId) {
            this.KVCacheInstanceId = KVCacheInstanceId;
            return this;
        }

        /**
         * <p>The ACK cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ack-example-cluster-id</p>
         */
        public Builder kubeClusterId(String kubeClusterId) {
            this.kubeClusterId = kubeClusterId;
            return this;
        }

        /**
         * <p>The lock mode of the instance. Valid value: <strong>lock</strong>, which indicates that the instance has automatically expired or has an overdue payment.</p>
         * 
         * <strong>example:</strong>
         * <p>Unlock</p>
         */
        public Builder lockMode(String lockMode) {
            this.lockMode = lockMode;
            return this;
        }

        /**
         * <p>The maximum number of requests per minute.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxQPM(String maxQPM) {
            this.maxQPM = maxQPM;
            return this;
        }

        /**
         * <p>The maximum number of tokens allowed per minute.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder maxTPM(String maxTPM) {
            this.maxTPM = maxTPM;
            return this;
        }

        /**
         * <p>The valid registration ID of the custom model. This parameter is empty for public models or when the ID is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>35</p>
         */
        public Builder modelId(Object modelId) {
            this.modelId = modelId;
            return this;
        }

        /**
         * <p>The model name.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-Embedding-8B</p>
         */
        public Builder modelName(String modelName) {
            this.modelName = modelName;
            return this;
        }

        /**
         * <p>The model parameter dictionary. The case of business keys and the nested JSON value types are preserved.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;--context-length&quot;:&quot;32768&quot;}</p>
         */
        public Builder modelParams(java.util.Map<String, ?> modelParams) {
            this.modelParams = modelParams;
            return this;
        }

        /**
         * <p>The name of the space to which the model belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>my-model-space</p>
         */
        public Builder modelSpaceName(String modelSpaceName) {
            this.modelSpaceName = modelSpaceName;
            return this;
        }

        /**
         * <p>The model type.</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        public Builder modelType(String modelType) {
            this.modelType = modelType;
            return this;
        }

        /**
         * <p>The OSS weight path of the model.</p>
         * 
         * <strong>example:</strong>
         * <p>/model-bucket/models/qwen3</p>
         */
        public Builder ossPath(String ossPath) {
            this.ossPath = ossPath;
            return this;
        }

        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li><strong>Postpaid</strong>: pay-as-you-go.</li>
         * <li><strong>Prepaid</strong>: subscription.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Postpaid</p>
         */
        public Builder payType(String payType) {
            this.payType = payType;
            return this;
        }

        /**
         * <p>The ID of the PFS instance for the weight source.</p>
         * 
         * <strong>example:</strong>
         * <p>pfs-example</p>
         */
        public Builder pfsInstanceId(String pfsInstanceId) {
            this.pfsInstanceId = pfsInstanceId;
            return this;
        }

        /**
         * <p>The absolute path of the weights in PFS.</p>
         * 
         * <strong>example:</strong>
         * <p>/weights/qwen3</p>
         */
        public Builder pfsPath(String pfsPath) {
            this.pfsPath = pfsPath;
            return this;
        }

        /**
         * <p>The custom model OSS path used before the last change.</p>
         * 
         * <strong>example:</strong>
         * <p>/my-model-bucket/models/qwen2</p>
         */
        public Builder previousCustomOssPath(String previousCustomOssPath) {
            this.previousCustomOssPath = previousCustomOssPath;
            return this;
        }

        /**
         * <p>The public IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>8.xxx.xxx.xxx</p>
         */
        public Builder publicIp(String publicIp) {
            this.publicIp = publicIp;
            return this;
        }

        /**
         * <p>The identifier of the public weight model.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-32b</p>
         */
        public Builder publicWeightId(String publicWeightId) {
            this.publicWeightId = publicWeightId;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>EBEAA83D-1734-42E3-85E3-E25F6E******</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The architecture type. Valid values:</p>
         * <ul>
         * <li><strong>container</strong>: AI container.</li>
         * <li><strong>ainode</strong>: AI node.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>container</p>
         */
        public Builder runType(String runType) {
            this.runType = runType;
            return this;
        }

        /**
         * <p>The IP address whitelist groups of the model instance.</p>
         */
        public Builder securityIPGroups(java.util.List<SecurityIPGroups> securityIPGroups) {
            this.securityIPGroups = securityIPGroups;
            return this;
        }

        /**
         * <p>The weight source. Valid values: oss, pfs, or public.</p>
         * 
         * <strong>example:</strong>
         * <p>pfs</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * <p>The storage type. Valid values for Enterprise Edition:</p>
         * <ul>
         * <li><strong>PSL5</strong></li>
         * <li><strong>PSL4</strong></li>
         * </ul>
         * <p>Valid values for Standard Edition:</p>
         * <ul>
         * <li><strong>ESSDPL0</strong></li>
         * <li><strong>ESSDPL1</strong></li>
         * <li><strong>ESSDPL2</strong></li>
         * <li><strong>ESSDPL3</strong></li>
         * <li><strong>ESSDAUTOPL</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>essdpl1</p>
         */
        public Builder storageType(String storageType) {
            this.storageType = storageType;
            return this;
        }

        /**
         * <p>The list of APIs supported by the model.</p>
         */
        public Builder supportedApis(java.util.List<SupportedApis> supportedApis) {
            this.supportedApis = supportedApis;
            return this;
        }

        /**
         * <p>The time slice configuration for pay-as-you-go billing.</p>
         */
        public Builder timeSlicesInfo(TimeSlicesInfo timeSlicesInfo) {
            this.timeSlicesInfo = timeSlicesInfo;
            return this;
        }

        /**
         * <p>The cycle type of the time slice configuration, such as daily. This field represents the name of the cycle type, not a date or timestamp, and is not subject to time zones or time formats.</p>
         * 
         * <strong>example:</strong>
         * <p>daily</p>
         */
        public Builder timeSlicesType(String timeSlicesType) {
            this.timeSlicesType = timeSlicesType;
            return this;
        }

        /**
         * <p>The ID of the virtual private cloud (VPC) specified for zone switching.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-*******************</p>
         */
        public Builder VPCId(String VPCId) {
            this.VPCId = VPCId;
            return this;
        }

        /**
         * <p>The vSwitch ID.</p>
         * <blockquote>
         * <p>If VPCId is specified, VSwitchId is required.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>vsw-*********************</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * <p>The Kubernetes configuration of the virtual node.</p>
         */
        public Builder vnodeKubernetesConfig(VnodeKubernetesConfig vnodeKubernetesConfig) {
            this.vnodeKubernetesConfig = vnodeKubernetesConfig;
            return this;
        }

        /**
         * <p>The list of data cloud disks.</p>
         */
        public Builder volumes(java.util.List<Volumes> volumes) {
            this.volumes = volumes;
            return this;
        }

        /**
         * <p>The zone ID of the PolarDB cluster node.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-d</p>
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-i,cn-hangzhou-g</p>
         */
        public Builder zoneIds(String zoneIds) {
            this.zoneIds = zoneIds;
            return this;
        }

        public DescribeAIDBClusterAttributeResponseBody build() {
            return new DescribeAIDBClusterAttributeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class ChildVolumes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MountPath")
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("SizeGB")
        private String sizeGB;

        @com.aliyun.core.annotation.NameInMap("StorageCategory")
        private String storageCategory;

        @com.aliyun.core.annotation.NameInMap("StorageType")
        private String storageType;

        private ChildVolumes(Builder builder) {
            this.mountPath = builder.mountPath;
            this.name = builder.name;
            this.sizeGB = builder.sizeGB;
            this.storageCategory = builder.storageCategory;
            this.storageType = builder.storageType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ChildVolumes create() {
            return builder().build();
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sizeGB
         */
        public String getSizeGB() {
            return this.sizeGB;
        }

        /**
         * @return storageCategory
         */
        public String getStorageCategory() {
            return this.storageCategory;
        }

        /**
         * @return storageType
         */
        public String getStorageType() {
            return this.storageType;
        }

        public static final class Builder {
            private String mountPath; 
            private String name; 
            private String sizeGB; 
            private String storageCategory; 
            private String storageType; 

            private Builder() {
            } 

            private Builder(ChildVolumes model) {
                this.mountPath = model.mountPath;
                this.name = model.name;
                this.sizeGB = model.sizeGB;
                this.storageCategory = model.storageCategory;
                this.storageType = model.storageType;
            } 

            /**
             * <p>The actual mount path.</p>
             * 
             * <strong>example:</strong>
             * <p>/tmp/CrowdStrike</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The name of the cloud disk.</p>
             * 
             * <strong>example:</strong>
             * <p>jueming</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The size of the cloud disk.</p>
             * 
             * <strong>example:</strong>
             * <p>8192</p>
             */
            public Builder sizeGB(String sizeGB) {
                this.sizeGB = sizeGB;
                return this;
            }

            /**
             * <p>The storage type.</p>
             * 
             * <strong>example:</strong>
             * <p>PolarFs</p>
             */
            public Builder storageCategory(String storageCategory) {
                this.storageCategory = storageCategory;
                return this;
            }

            /**
             * <p>The storage class.</p>
             * 
             * <strong>example:</strong>
             * <p>PL1</p>
             */
            public Builder storageType(String storageType) {
                this.storageType = storageType;
                return this;
            }

            public ChildVolumes build() {
                return new ChildVolumes(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class DBNodesSupportedApis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApiName")
        private String apiName;

        @com.aliyun.core.annotation.NameInMap("GenerationMode")
        private String generationMode;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        private DBNodesSupportedApis(Builder builder) {
            this.apiName = builder.apiName;
            this.generationMode = builder.generationMode;
            this.path = builder.path;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DBNodesSupportedApis create() {
            return builder().build();
        }

        /**
         * @return apiName
         */
        public String getApiName() {
            return this.apiName;
        }

        /**
         * @return generationMode
         */
        public String getGenerationMode() {
            return this.generationMode;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private String apiName; 
            private String generationMode; 
            private String path; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(DBNodesSupportedApis model) {
                this.apiName = model.apiName;
                this.generationMode = model.generationMode;
                this.path = model.path;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The name of the API supported by the database node.</p>
             * 
             * <strong>example:</strong>
             * <p>Completions</p>
             */
            public Builder apiName(String apiName) {
                this.apiName = apiName;
                return this;
            }

            /**
             * <p>The generation mode of the API.</p>
             * 
             * <strong>example:</strong>
             * <p>stream</p>
             */
            public Builder generationMode(String generationMode) {
                this.generationMode = generationMode;
                return this;
            }

            /**
             * <p>The path of the supported API.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The protocol type of the supported API.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public DBNodesSupportedApis build() {
                return new DBNodesSupportedApis(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class DBNodes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChildVolumes")
        private java.util.List<ChildVolumes> childVolumes;

        @com.aliyun.core.annotation.NameInMap("Command")
        private String command;

        @com.aliyun.core.annotation.NameInMap("ContainerEnv")
        private java.util.Map<String, String> containerEnv;

        @com.aliyun.core.annotation.NameInMap("CpuCores")
        private String cpuCores;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("CurrentCapacity")
        private Long currentCapacity;

        @com.aliyun.core.annotation.NameInMap("CustomModelName")
        private String customModelName;

        @com.aliyun.core.annotation.NameInMap("DBInstanceClass")
        private String DBInstanceClass;

        @com.aliyun.core.annotation.NameInMap("DBInstanceStatus")
        private String DBInstanceStatus;

        @com.aliyun.core.annotation.NameInMap("DBInstanceStatusDesc")
        private String DBInstanceStatusDesc;

        @com.aliyun.core.annotation.NameInMap("DBNodeClass")
        private String DBNodeClass;

        @com.aliyun.core.annotation.NameInMap("DBNodeDescription")
        private String DBNodeDescription;

        @com.aliyun.core.annotation.NameInMap("DBNodeId")
        private String DBNodeId;

        @com.aliyun.core.annotation.NameInMap("DBNodeStatus")
        private String DBNodeStatus;

        @com.aliyun.core.annotation.NameInMap("DedicatedHostModel")
        private Boolean dedicatedHostModel;

        @com.aliyun.core.annotation.NameInMap("DeployForm")
        private String deployForm;

        @com.aliyun.core.annotation.NameInMap("DirectCommand")
        private String directCommand;

        @com.aliyun.core.annotation.NameInMap("DisplayModelName")
        private String displayModelName;

        @com.aliyun.core.annotation.NameInMap("GPU")
        private String GPU;

        @com.aliyun.core.annotation.NameInMap("ImageName")
        private String imageName;

        @com.aliyun.core.annotation.NameInMap("LinkIP")
        private String linkIP;

        @com.aliyun.core.annotation.NameInMap("LogIndex")
        private String logIndex;

        @com.aliyun.core.annotation.NameInMap("MemorySize")
        private String memorySize;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Object modelId;

        @com.aliyun.core.annotation.NameInMap("ModelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("ModelParams")
        private java.util.Map<String, ?> modelParams;

        @com.aliyun.core.annotation.NameInMap("ModelSpaceName")
        private String modelSpaceName;

        @com.aliyun.core.annotation.NameInMap("ModelType")
        private String modelType;

        @com.aliyun.core.annotation.NameInMap("PublicIp")
        private String publicIp;

        @com.aliyun.core.annotation.NameInMap("SupportedApis")
        private java.util.List<DBNodesSupportedApis> supportedApis;

        @com.aliyun.core.annotation.NameInMap("VNodeId")
        private String vNodeId;

        @com.aliyun.core.annotation.NameInMap("VPCId")
        private String VPCId;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private DBNodes(Builder builder) {
            this.childVolumes = builder.childVolumes;
            this.command = builder.command;
            this.containerEnv = builder.containerEnv;
            this.cpuCores = builder.cpuCores;
            this.creationTime = builder.creationTime;
            this.currentCapacity = builder.currentCapacity;
            this.customModelName = builder.customModelName;
            this.DBInstanceClass = builder.DBInstanceClass;
            this.DBInstanceStatus = builder.DBInstanceStatus;
            this.DBInstanceStatusDesc = builder.DBInstanceStatusDesc;
            this.DBNodeClass = builder.DBNodeClass;
            this.DBNodeDescription = builder.DBNodeDescription;
            this.DBNodeId = builder.DBNodeId;
            this.DBNodeStatus = builder.DBNodeStatus;
            this.dedicatedHostModel = builder.dedicatedHostModel;
            this.deployForm = builder.deployForm;
            this.directCommand = builder.directCommand;
            this.displayModelName = builder.displayModelName;
            this.GPU = builder.GPU;
            this.imageName = builder.imageName;
            this.linkIP = builder.linkIP;
            this.logIndex = builder.logIndex;
            this.memorySize = builder.memorySize;
            this.modelId = builder.modelId;
            this.modelName = builder.modelName;
            this.modelParams = builder.modelParams;
            this.modelSpaceName = builder.modelSpaceName;
            this.modelType = builder.modelType;
            this.publicIp = builder.publicIp;
            this.supportedApis = builder.supportedApis;
            this.vNodeId = builder.vNodeId;
            this.VPCId = builder.VPCId;
            this.vSwitchId = builder.vSwitchId;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DBNodes create() {
            return builder().build();
        }

        /**
         * @return childVolumes
         */
        public java.util.List<ChildVolumes> getChildVolumes() {
            return this.childVolumes;
        }

        /**
         * @return command
         */
        public String getCommand() {
            return this.command;
        }

        /**
         * @return containerEnv
         */
        public java.util.Map<String, String> getContainerEnv() {
            return this.containerEnv;
        }

        /**
         * @return cpuCores
         */
        public String getCpuCores() {
            return this.cpuCores;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return currentCapacity
         */
        public Long getCurrentCapacity() {
            return this.currentCapacity;
        }

        /**
         * @return customModelName
         */
        public String getCustomModelName() {
            return this.customModelName;
        }

        /**
         * @return DBInstanceClass
         */
        public String getDBInstanceClass() {
            return this.DBInstanceClass;
        }

        /**
         * @return DBInstanceStatus
         */
        public String getDBInstanceStatus() {
            return this.DBInstanceStatus;
        }

        /**
         * @return DBInstanceStatusDesc
         */
        public String getDBInstanceStatusDesc() {
            return this.DBInstanceStatusDesc;
        }

        /**
         * @return DBNodeClass
         */
        public String getDBNodeClass() {
            return this.DBNodeClass;
        }

        /**
         * @return DBNodeDescription
         */
        public String getDBNodeDescription() {
            return this.DBNodeDescription;
        }

        /**
         * @return DBNodeId
         */
        public String getDBNodeId() {
            return this.DBNodeId;
        }

        /**
         * @return DBNodeStatus
         */
        public String getDBNodeStatus() {
            return this.DBNodeStatus;
        }

        /**
         * @return dedicatedHostModel
         */
        public Boolean getDedicatedHostModel() {
            return this.dedicatedHostModel;
        }

        /**
         * @return deployForm
         */
        public String getDeployForm() {
            return this.deployForm;
        }

        /**
         * @return directCommand
         */
        public String getDirectCommand() {
            return this.directCommand;
        }

        /**
         * @return displayModelName
         */
        public String getDisplayModelName() {
            return this.displayModelName;
        }

        /**
         * @return GPU
         */
        public String getGPU() {
            return this.GPU;
        }

        /**
         * @return imageName
         */
        public String getImageName() {
            return this.imageName;
        }

        /**
         * @return linkIP
         */
        public String getLinkIP() {
            return this.linkIP;
        }

        /**
         * @return logIndex
         */
        public String getLogIndex() {
            return this.logIndex;
        }

        /**
         * @return memorySize
         */
        public String getMemorySize() {
            return this.memorySize;
        }

        /**
         * @return modelId
         */
        public Object getModelId() {
            return this.modelId;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return modelParams
         */
        public java.util.Map<String, ?> getModelParams() {
            return this.modelParams;
        }

        /**
         * @return modelSpaceName
         */
        public String getModelSpaceName() {
            return this.modelSpaceName;
        }

        /**
         * @return modelType
         */
        public String getModelType() {
            return this.modelType;
        }

        /**
         * @return publicIp
         */
        public String getPublicIp() {
            return this.publicIp;
        }

        /**
         * @return supportedApis
         */
        public java.util.List<DBNodesSupportedApis> getSupportedApis() {
            return this.supportedApis;
        }

        /**
         * @return vNodeId
         */
        public String getVNodeId() {
            return this.vNodeId;
        }

        /**
         * @return VPCId
         */
        public String getVPCId() {
            return this.VPCId;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private java.util.List<ChildVolumes> childVolumes; 
            private String command; 
            private java.util.Map<String, String> containerEnv; 
            private String cpuCores; 
            private String creationTime; 
            private Long currentCapacity; 
            private String customModelName; 
            private String DBInstanceClass; 
            private String DBInstanceStatus; 
            private String DBInstanceStatusDesc; 
            private String DBNodeClass; 
            private String DBNodeDescription; 
            private String DBNodeId; 
            private String DBNodeStatus; 
            private Boolean dedicatedHostModel; 
            private String deployForm; 
            private String directCommand; 
            private String displayModelName; 
            private String GPU; 
            private String imageName; 
            private String linkIP; 
            private String logIndex; 
            private String memorySize; 
            private Object modelId; 
            private String modelName; 
            private java.util.Map<String, ?> modelParams; 
            private String modelSpaceName; 
            private String modelType; 
            private String publicIp; 
            private java.util.List<DBNodesSupportedApis> supportedApis; 
            private String vNodeId; 
            private String VPCId; 
            private String vSwitchId; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(DBNodes model) {
                this.childVolumes = model.childVolumes;
                this.command = model.command;
                this.containerEnv = model.containerEnv;
                this.cpuCores = model.cpuCores;
                this.creationTime = model.creationTime;
                this.currentCapacity = model.currentCapacity;
                this.customModelName = model.customModelName;
                this.DBInstanceClass = model.DBInstanceClass;
                this.DBInstanceStatus = model.DBInstanceStatus;
                this.DBInstanceStatusDesc = model.DBInstanceStatusDesc;
                this.DBNodeClass = model.DBNodeClass;
                this.DBNodeDescription = model.DBNodeDescription;
                this.DBNodeId = model.DBNodeId;
                this.DBNodeStatus = model.DBNodeStatus;
                this.dedicatedHostModel = model.dedicatedHostModel;
                this.deployForm = model.deployForm;
                this.directCommand = model.directCommand;
                this.displayModelName = model.displayModelName;
                this.GPU = model.GPU;
                this.imageName = model.imageName;
                this.linkIP = model.linkIP;
                this.logIndex = model.logIndex;
                this.memorySize = model.memorySize;
                this.modelId = model.modelId;
                this.modelName = model.modelName;
                this.modelParams = model.modelParams;
                this.modelSpaceName = model.modelSpaceName;
                this.modelType = model.modelType;
                this.publicIp = model.publicIp;
                this.supportedApis = model.supportedApis;
                this.vNodeId = model.vNodeId;
                this.VPCId = model.VPCId;
                this.vSwitchId = model.vSwitchId;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The list of data cloud disks.</p>
             */
            public Builder childVolumes(java.util.List<ChildVolumes> childVolumes) {
                this.childVolumes = childVolumes;
                return this;
            }

            /**
             * <p>The startup command currently used by the model. This field is an empty string if no record exists.</p>
             * 
             * <strong>example:</strong>
             * <p>python -m vllm.entrypoints.openai.api_server</p>
             */
            public Builder command(String command) {
                this.command = command;
                return this;
            }

            /**
             * <p>The container environment variable dictionary. The case of business keys and the nested JSON value types are preserved.</p>
             */
            public Builder containerEnv(java.util.Map<String, String> containerEnv) {
                this.containerEnv = containerEnv;
                return this;
            }

            /**
             * <p>The number of CPU cores of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder cpuCores(String cpuCores) {
                this.cpuCores = cpuCores;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * <p>The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-08-14T05:58:42Z</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The capacity of the model instance. This field is not returned if the read operation fails.</p>
             * 
             * <strong>example:</strong>
             * <p>8000</p>
             */
            public Builder currentCapacity(Long currentCapacity) {
                this.currentCapacity = currentCapacity;
                return this;
            }

            /**
             * <p>The registered asset name of the custom model.</p>
             * 
             * <strong>example:</strong>
             * <p>Qwen3-32B</p>
             */
            public Builder customModelName(String customModelName) {
                this.customModelName = customModelName;
                return this;
            }

            /**
             * <p>The specification code of the model instance. This parameter is empty when the code cannot be determined.</p>
             * 
             * <strong>example:</strong>
             * <p>polar.ai.g8.2xlarge</p>
             */
            public Builder DBInstanceClass(String DBInstanceClass) {
                this.DBInstanceClass = DBInstanceClass;
                return this;
            }

            /**
             * <p>The model instance status. This uses the same criteria as the single-instance view.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder DBInstanceStatus(String DBInstanceStatus) {
                this.DBInstanceStatus = DBInstanceStatus;
                return this;
            }

            /**
             * <p>The description of the model instance status.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder DBInstanceStatusDesc(String DBInstanceStatusDesc) {
                this.DBInstanceStatusDesc = DBInstanceStatusDesc;
                return this;
            }

            /**
             * <p>The cluster specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>polar.pg.g8.8xlarge.gu30</p>
             */
            public Builder DBNodeClass(String DBNodeClass) {
                this.DBNodeClass = DBNodeClass;
                return this;
            }

            /**
             * <p>The node description.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder DBNodeDescription(String DBNodeDescription) {
                this.DBNodeDescription = DBNodeDescription;
                return this;
            }

            /**
             * <p>The node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>pi-****************</p>
             */
            public Builder DBNodeId(String DBNodeId) {
                this.DBNodeId = DBNodeId;
                return this;
            }

            /**
             * <p>The node status. Valid values:</p>
             * <ul>
             * <li><strong>Creating</strong>: The node is being created. </li>
             * <li><strong>Running</strong>: The node is running. </li>
             * <li><strong>Deleting</strong>: The node is being deleted.  </li>
             * <li><strong>Rebooting</strong>: The node is being restarted.  </li>
             * <li><strong>DBNodeCreating</strong>: Nodes are being added.  </li>
             * <li><strong>DBNodeDeleting</strong>: Nodes are being deleted. </li>
             * <li><strong>ClassChanging</strong>: The node specifications are being modified.  </li>
             * <li><strong>MinorVersionUpgrading</strong>: The minor version is being upgraded.</li>
             * <li><strong>Maintaining</strong>: The instance is being maintained.  </li>
             * <li><strong>Switching</strong>: The node is being switched.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder DBNodeStatus(String DBNodeStatus) {
                this.DBNodeStatus = DBNodeStatus;
                return this;
            }

            /**
             * <p>The collection gating identifier of the dedicated model. For the deployment form, see DeployForm. This parameter is not returned when the identifier is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder dedicatedHostModel(Boolean dedicatedHostModel) {
                this.dedicatedHostModel = dedicatedHostModel;
                return this;
            }

            /**
             * <p>The deployment form. Valid values: shared and dedicated. This value is not inferred from DedicatedHostModel.</p>
             * 
             * <strong>example:</strong>
             * <p>dedicated</p>
             */
            public Builder deployForm(String deployForm) {
                this.deployForm = deployForm;
                return this;
            }

            /**
             * <p>The direct startup command registered for the dedicated model.</p>
             * 
             * <strong>example:</strong>
             * <p>python -m vllm.entrypoints.openai.api_server</p>
             */
            public Builder directCommand(String directCommand) {
                this.directCommand = directCommand;
                return this;
            }

            /**
             * <p>The current client-facing invocation name of the model instance.</p>
             * 
             * <strong>example:</strong>
             * <p>PFC</p>
             */
            public Builder displayModelName(String displayModelName) {
                this.displayModelName = displayModelName;
                return this;
            }

            /**
             * <p>The number of GPUs.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder GPU(String GPU) {
                this.GPU = GPU;
                return this;
            }

            /**
             * <p>The current running image of the single model. This parameter is empty when the image is unknown, and no fallback image is registered.</p>
             * 
             * <strong>example:</strong>
             * <p>registry.example.com/customer/model:v1</p>
             */
            public Builder imageName(String imageName) {
                this.imageName = imageName;
                return this;
            }

            /**
             * <p>The private IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>10.*.*12</p>
             */
            public Builder linkIP(String linkIP) {
                this.linkIP = linkIP;
                return this;
            }

            /**
             * <p>The log indexing of the worker node.</p>
             * 
             * <strong>example:</strong>
             * <p>worker-0</p>
             */
            public Builder logIndex(String logIndex) {
                this.logIndex = logIndex;
                return this;
            }

            /**
             * <p>The memory size of the node. Unit: MB.</p>
             * 
             * <strong>example:</strong>
             * <p>8192</p>
             */
            public Builder memorySize(String memorySize) {
                this.memorySize = memorySize;
                return this;
            }

            /**
             * <p>The valid registration ID of the custom model. This parameter is empty for public models or when the ID is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>35</p>
             */
            public Builder modelId(Object modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The model name.</p>
             * 
             * <strong>example:</strong>
             * <p>Qwen3-Embedding-8B</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The model parameter dictionary. The case of business keys and the nested JSON value types are preserved.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;--context-length&quot;:&quot;32768&quot;}</p>
             */
            public Builder modelParams(java.util.Map<String, ?> modelParams) {
                this.modelParams = modelParams;
                return this;
            }

            /**
             * <p>The name of the space to which the model belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>my-model-space</p>
             */
            public Builder modelSpaceName(String modelSpaceName) {
                this.modelSpaceName = modelSpaceName;
                return this;
            }

            /**
             * <p>The model type.</p>
             * 
             * <strong>example:</strong>
             * <p>custom</p>
             */
            public Builder modelType(String modelType) {
                this.modelType = modelType;
                return this;
            }

            /**
             * <p>The public IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>101.101.101.101</p>
             */
            public Builder publicIp(String publicIp) {
                this.publicIp = publicIp;
                return this;
            }

            /**
             * <p>The supported APIs.</p>
             */
            public Builder supportedApis(java.util.List<DBNodesSupportedApis> supportedApis) {
                this.supportedApis = supportedApis;
                return this;
            }

            /**
             * <p>The ID of the Kubernetes virtual node.</p>
             * 
             * <strong>example:</strong>
             * <p>vn-***************</p>
             */
            public Builder vNodeId(String vNodeId) {
                this.vNodeId = vNodeId;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-*******************</p>
             */
            public Builder VPCId(String VPCId) {
                this.VPCId = VPCId;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-*********************</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The zone.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-d</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public DBNodes build() {
                return new DBNodes(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class NetInfoItems extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConnectionString")
        private String connectionString;

        @com.aliyun.core.annotation.NameInMap("NetType")
        private String netType;

        @com.aliyun.core.annotation.NameInMap("Port")
        private String port;

        private NetInfoItems(Builder builder) {
            this.connectionString = builder.connectionString;
            this.netType = builder.netType;
            this.port = builder.port;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetInfoItems create() {
            return builder().build();
        }

        /**
         * @return connectionString
         */
        public String getConnectionString() {
            return this.connectionString;
        }

        /**
         * @return netType
         */
        public String getNetType() {
            return this.netType;
        }

        /**
         * @return port
         */
        public String getPort() {
            return this.port;
        }

        public static final class Builder {
            private String connectionString; 
            private String netType; 
            private String port; 

            private Builder() {
            } 

            private Builder(NetInfoItems model) {
                this.connectionString = model.connectionString;
                this.netType = model.netType;
                this.port = model.port;
            } 

            /**
             * <p>The database endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>pc-**********.rwlb.rds.aliyuncs.com</p>
             */
            public Builder connectionString(String connectionString) {
                this.connectionString = connectionString;
                return this;
            }

            /**
             * <p>The network type of the connection string. Valid values:</p>
             * <ul>
             * <li><strong>Public</strong>: public endpoint.</li>
             * <li><strong>Private</strong>: private endpoint.</li>
             * <li><strong>Inner</strong>: private endpoint (classic network).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Public</p>
             */
            public Builder netType(String netType) {
                this.netType = netType;
                return this;
            }

            /**
             * <p>The port number.</p>
             * 
             * <strong>example:</strong>
             * <p>3306</p>
             */
            public Builder port(String port) {
                this.port = port;
                return this;
            }

            public NetInfoItems build() {
                return new NetInfoItems(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class EndpointList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("NetInfoItems")
        private java.util.List<NetInfoItems> netInfoItems;

        private EndpointList(Builder builder) {
            this.netInfoItems = builder.netInfoItems;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EndpointList create() {
            return builder().build();
        }

        /**
         * @return netInfoItems
         */
        public java.util.List<NetInfoItems> getNetInfoItems() {
            return this.netInfoItems;
        }

        public static final class Builder {
            private java.util.List<NetInfoItems> netInfoItems; 

            private Builder() {
            } 

            private Builder(EndpointList model) {
                this.netInfoItems = model.netInfoItems;
            } 

            /**
             * <p>The list of network information of the instance.</p>
             */
            public Builder netInfoItems(java.util.List<NetInfoItems> netInfoItems) {
                this.netInfoItems = netInfoItems;
                return this;
            }

            public EndpointList build() {
                return new EndpointList(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class ItemsChildVolumes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MountPath")
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("SizeGB")
        private String sizeGB;

        @com.aliyun.core.annotation.NameInMap("StorageCategory")
        private String storageCategory;

        @com.aliyun.core.annotation.NameInMap("StorageType")
        private String storageType;

        private ItemsChildVolumes(Builder builder) {
            this.mountPath = builder.mountPath;
            this.name = builder.name;
            this.sizeGB = builder.sizeGB;
            this.storageCategory = builder.storageCategory;
            this.storageType = builder.storageType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ItemsChildVolumes create() {
            return builder().build();
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sizeGB
         */
        public String getSizeGB() {
            return this.sizeGB;
        }

        /**
         * @return storageCategory
         */
        public String getStorageCategory() {
            return this.storageCategory;
        }

        /**
         * @return storageType
         */
        public String getStorageType() {
            return this.storageType;
        }

        public static final class Builder {
            private String mountPath; 
            private String name; 
            private String sizeGB; 
            private String storageCategory; 
            private String storageType; 

            private Builder() {
            } 

            private Builder(ItemsChildVolumes model) {
                this.mountPath = model.mountPath;
                this.name = model.name;
                this.sizeGB = model.sizeGB;
                this.storageCategory = model.storageCategory;
                this.storageType = model.storageType;
            } 

            /**
             * <p>The actual mount path.</p>
             * 
             * <strong>example:</strong>
             * <p>/tmp/CrowdStrike</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The name of the cloud disk.</p>
             * 
             * <strong>example:</strong>
             * <p>jueming</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The size of the cloud disk.</p>
             * 
             * <strong>example:</strong>
             * <p>8192</p>
             */
            public Builder sizeGB(String sizeGB) {
                this.sizeGB = sizeGB;
                return this;
            }

            /**
             * <p>The storage type.</p>
             * 
             * <strong>example:</strong>
             * <p>PolarFs</p>
             */
            public Builder storageCategory(String storageCategory) {
                this.storageCategory = storageCategory;
                return this;
            }

            /**
             * <p>The storage class.</p>
             * 
             * <strong>example:</strong>
             * <p>PL1</p>
             */
            public Builder storageType(String storageType) {
                this.storageType = storageType;
                return this;
            }

            public ItemsChildVolumes build() {
                return new ItemsChildVolumes(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class ItemsSupportedApis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApiName")
        private String apiName;

        @com.aliyun.core.annotation.NameInMap("GenerationMode")
        private String generationMode;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        private ItemsSupportedApis(Builder builder) {
            this.apiName = builder.apiName;
            this.generationMode = builder.generationMode;
            this.path = builder.path;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ItemsSupportedApis create() {
            return builder().build();
        }

        /**
         * @return apiName
         */
        public String getApiName() {
            return this.apiName;
        }

        /**
         * @return generationMode
         */
        public String getGenerationMode() {
            return this.generationMode;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private String apiName; 
            private String generationMode; 
            private String path; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(ItemsSupportedApis model) {
                this.apiName = model.apiName;
                this.generationMode = model.generationMode;
                this.path = model.path;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The name of the API supported by the database node.</p>
             * 
             * <strong>example:</strong>
             * <p>Completions</p>
             */
            public Builder apiName(String apiName) {
                this.apiName = apiName;
                return this;
            }

            /**
             * <p>The generation mode of the API.</p>
             * 
             * <strong>example:</strong>
             * <p>stream</p>
             */
            public Builder generationMode(String generationMode) {
                this.generationMode = generationMode;
                return this;
            }

            /**
             * <p>The path of the supported API.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The protocol type of the supported API.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public ItemsSupportedApis build() {
                return new ItemsSupportedApis(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChildVolumes")
        private java.util.List<ItemsChildVolumes> childVolumes;

        @com.aliyun.core.annotation.NameInMap("Command")
        private String command;

        @com.aliyun.core.annotation.NameInMap("ContainerEnv")
        private java.util.Map<String, String> containerEnv;

        @com.aliyun.core.annotation.NameInMap("CpuCores")
        private String cpuCores;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("CurrentCapacity")
        private Long currentCapacity;

        @com.aliyun.core.annotation.NameInMap("CustomModelName")
        private String customModelName;

        @com.aliyun.core.annotation.NameInMap("DBInstanceClass")
        private String DBInstanceClass;

        @com.aliyun.core.annotation.NameInMap("DBInstanceStatus")
        private String DBInstanceStatus;

        @com.aliyun.core.annotation.NameInMap("DBInstanceStatusDesc")
        private String DBInstanceStatusDesc;

        @com.aliyun.core.annotation.NameInMap("DBNodeClass")
        private String DBNodeClass;

        @com.aliyun.core.annotation.NameInMap("DBNodeDescription")
        private String DBNodeDescription;

        @com.aliyun.core.annotation.NameInMap("DBNodeId")
        private String DBNodeId;

        @com.aliyun.core.annotation.NameInMap("DBNodeStatus")
        private String DBNodeStatus;

        @com.aliyun.core.annotation.NameInMap("DedicatedHostModel")
        private Boolean dedicatedHostModel;

        @com.aliyun.core.annotation.NameInMap("DeployForm")
        private String deployForm;

        @com.aliyun.core.annotation.NameInMap("DirectCommand")
        private String directCommand;

        @com.aliyun.core.annotation.NameInMap("DisplayModelName")
        private String displayModelName;

        @com.aliyun.core.annotation.NameInMap("GPU")
        private String GPU;

        @com.aliyun.core.annotation.NameInMap("ImageName")
        private String imageName;

        @com.aliyun.core.annotation.NameInMap("LinkIP")
        private String linkIP;

        @com.aliyun.core.annotation.NameInMap("LogIndex")
        private String logIndex;

        @com.aliyun.core.annotation.NameInMap("MemorySize")
        private String memorySize;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Object modelId;

        @com.aliyun.core.annotation.NameInMap("ModelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("ModelParams")
        private java.util.Map<String, ?> modelParams;

        @com.aliyun.core.annotation.NameInMap("ModelSpaceName")
        private String modelSpaceName;

        @com.aliyun.core.annotation.NameInMap("ModelType")
        private String modelType;

        @com.aliyun.core.annotation.NameInMap("PublicIp")
        private String publicIp;

        @com.aliyun.core.annotation.NameInMap("SupportedApis")
        private java.util.List<ItemsSupportedApis> supportedApis;

        @com.aliyun.core.annotation.NameInMap("VNodeId")
        private String vNodeId;

        @com.aliyun.core.annotation.NameInMap("VPCId")
        private String VPCId;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private Items(Builder builder) {
            this.childVolumes = builder.childVolumes;
            this.command = builder.command;
            this.containerEnv = builder.containerEnv;
            this.cpuCores = builder.cpuCores;
            this.creationTime = builder.creationTime;
            this.currentCapacity = builder.currentCapacity;
            this.customModelName = builder.customModelName;
            this.DBInstanceClass = builder.DBInstanceClass;
            this.DBInstanceStatus = builder.DBInstanceStatus;
            this.DBInstanceStatusDesc = builder.DBInstanceStatusDesc;
            this.DBNodeClass = builder.DBNodeClass;
            this.DBNodeDescription = builder.DBNodeDescription;
            this.DBNodeId = builder.DBNodeId;
            this.DBNodeStatus = builder.DBNodeStatus;
            this.dedicatedHostModel = builder.dedicatedHostModel;
            this.deployForm = builder.deployForm;
            this.directCommand = builder.directCommand;
            this.displayModelName = builder.displayModelName;
            this.GPU = builder.GPU;
            this.imageName = builder.imageName;
            this.linkIP = builder.linkIP;
            this.logIndex = builder.logIndex;
            this.memorySize = builder.memorySize;
            this.modelId = builder.modelId;
            this.modelName = builder.modelName;
            this.modelParams = builder.modelParams;
            this.modelSpaceName = builder.modelSpaceName;
            this.modelType = builder.modelType;
            this.publicIp = builder.publicIp;
            this.supportedApis = builder.supportedApis;
            this.vNodeId = builder.vNodeId;
            this.VPCId = builder.VPCId;
            this.vSwitchId = builder.vSwitchId;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return childVolumes
         */
        public java.util.List<ItemsChildVolumes> getChildVolumes() {
            return this.childVolumes;
        }

        /**
         * @return command
         */
        public String getCommand() {
            return this.command;
        }

        /**
         * @return containerEnv
         */
        public java.util.Map<String, String> getContainerEnv() {
            return this.containerEnv;
        }

        /**
         * @return cpuCores
         */
        public String getCpuCores() {
            return this.cpuCores;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return currentCapacity
         */
        public Long getCurrentCapacity() {
            return this.currentCapacity;
        }

        /**
         * @return customModelName
         */
        public String getCustomModelName() {
            return this.customModelName;
        }

        /**
         * @return DBInstanceClass
         */
        public String getDBInstanceClass() {
            return this.DBInstanceClass;
        }

        /**
         * @return DBInstanceStatus
         */
        public String getDBInstanceStatus() {
            return this.DBInstanceStatus;
        }

        /**
         * @return DBInstanceStatusDesc
         */
        public String getDBInstanceStatusDesc() {
            return this.DBInstanceStatusDesc;
        }

        /**
         * @return DBNodeClass
         */
        public String getDBNodeClass() {
            return this.DBNodeClass;
        }

        /**
         * @return DBNodeDescription
         */
        public String getDBNodeDescription() {
            return this.DBNodeDescription;
        }

        /**
         * @return DBNodeId
         */
        public String getDBNodeId() {
            return this.DBNodeId;
        }

        /**
         * @return DBNodeStatus
         */
        public String getDBNodeStatus() {
            return this.DBNodeStatus;
        }

        /**
         * @return dedicatedHostModel
         */
        public Boolean getDedicatedHostModel() {
            return this.dedicatedHostModel;
        }

        /**
         * @return deployForm
         */
        public String getDeployForm() {
            return this.deployForm;
        }

        /**
         * @return directCommand
         */
        public String getDirectCommand() {
            return this.directCommand;
        }

        /**
         * @return displayModelName
         */
        public String getDisplayModelName() {
            return this.displayModelName;
        }

        /**
         * @return GPU
         */
        public String getGPU() {
            return this.GPU;
        }

        /**
         * @return imageName
         */
        public String getImageName() {
            return this.imageName;
        }

        /**
         * @return linkIP
         */
        public String getLinkIP() {
            return this.linkIP;
        }

        /**
         * @return logIndex
         */
        public String getLogIndex() {
            return this.logIndex;
        }

        /**
         * @return memorySize
         */
        public String getMemorySize() {
            return this.memorySize;
        }

        /**
         * @return modelId
         */
        public Object getModelId() {
            return this.modelId;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return modelParams
         */
        public java.util.Map<String, ?> getModelParams() {
            return this.modelParams;
        }

        /**
         * @return modelSpaceName
         */
        public String getModelSpaceName() {
            return this.modelSpaceName;
        }

        /**
         * @return modelType
         */
        public String getModelType() {
            return this.modelType;
        }

        /**
         * @return publicIp
         */
        public String getPublicIp() {
            return this.publicIp;
        }

        /**
         * @return supportedApis
         */
        public java.util.List<ItemsSupportedApis> getSupportedApis() {
            return this.supportedApis;
        }

        /**
         * @return vNodeId
         */
        public String getVNodeId() {
            return this.vNodeId;
        }

        /**
         * @return VPCId
         */
        public String getVPCId() {
            return this.VPCId;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private java.util.List<ItemsChildVolumes> childVolumes; 
            private String command; 
            private java.util.Map<String, String> containerEnv; 
            private String cpuCores; 
            private String creationTime; 
            private Long currentCapacity; 
            private String customModelName; 
            private String DBInstanceClass; 
            private String DBInstanceStatus; 
            private String DBInstanceStatusDesc; 
            private String DBNodeClass; 
            private String DBNodeDescription; 
            private String DBNodeId; 
            private String DBNodeStatus; 
            private Boolean dedicatedHostModel; 
            private String deployForm; 
            private String directCommand; 
            private String displayModelName; 
            private String GPU; 
            private String imageName; 
            private String linkIP; 
            private String logIndex; 
            private String memorySize; 
            private Object modelId; 
            private String modelName; 
            private java.util.Map<String, ?> modelParams; 
            private String modelSpaceName; 
            private String modelType; 
            private String publicIp; 
            private java.util.List<ItemsSupportedApis> supportedApis; 
            private String vNodeId; 
            private String VPCId; 
            private String vSwitchId; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.childVolumes = model.childVolumes;
                this.command = model.command;
                this.containerEnv = model.containerEnv;
                this.cpuCores = model.cpuCores;
                this.creationTime = model.creationTime;
                this.currentCapacity = model.currentCapacity;
                this.customModelName = model.customModelName;
                this.DBInstanceClass = model.DBInstanceClass;
                this.DBInstanceStatus = model.DBInstanceStatus;
                this.DBInstanceStatusDesc = model.DBInstanceStatusDesc;
                this.DBNodeClass = model.DBNodeClass;
                this.DBNodeDescription = model.DBNodeDescription;
                this.DBNodeId = model.DBNodeId;
                this.DBNodeStatus = model.DBNodeStatus;
                this.dedicatedHostModel = model.dedicatedHostModel;
                this.deployForm = model.deployForm;
                this.directCommand = model.directCommand;
                this.displayModelName = model.displayModelName;
                this.GPU = model.GPU;
                this.imageName = model.imageName;
                this.linkIP = model.linkIP;
                this.logIndex = model.logIndex;
                this.memorySize = model.memorySize;
                this.modelId = model.modelId;
                this.modelName = model.modelName;
                this.modelParams = model.modelParams;
                this.modelSpaceName = model.modelSpaceName;
                this.modelType = model.modelType;
                this.publicIp = model.publicIp;
                this.supportedApis = model.supportedApis;
                this.vNodeId = model.vNodeId;
                this.VPCId = model.VPCId;
                this.vSwitchId = model.vSwitchId;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The list of data cloud disks.</p>
             */
            public Builder childVolumes(java.util.List<ItemsChildVolumes> childVolumes) {
                this.childVolumes = childVolumes;
                return this;
            }

            /**
             * <p>The startup command currently used by the model. This field is an empty string if no record exists.</p>
             * 
             * <strong>example:</strong>
             * <p>python -m vllm.entrypoints.openai.api_server</p>
             */
            public Builder command(String command) {
                this.command = command;
                return this;
            }

            /**
             * <p>The container environment variable dictionary. The case of business keys and the nested JSON value types are preserved.</p>
             */
            public Builder containerEnv(java.util.Map<String, String> containerEnv) {
                this.containerEnv = containerEnv;
                return this;
            }

            /**
             * <p>The number of CPU cores of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder cpuCores(String cpuCores) {
                this.cpuCores = cpuCores;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-08-14T05:58:42Z</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The capacity of the model instance. This field is not returned if the read operation fails.</p>
             * 
             * <strong>example:</strong>
             * <p>8000</p>
             */
            public Builder currentCapacity(Long currentCapacity) {
                this.currentCapacity = currentCapacity;
                return this;
            }

            /**
             * <p>The registered asset name of the custom model.</p>
             * 
             * <strong>example:</strong>
             * <p>Qwen3-32B</p>
             */
            public Builder customModelName(String customModelName) {
                this.customModelName = customModelName;
                return this;
            }

            /**
             * <p>The specification code of the model instance. This parameter is empty when the code cannot be determined.</p>
             * 
             * <strong>example:</strong>
             * <p>polar.ai.g8.2xlarge</p>
             */
            public Builder DBInstanceClass(String DBInstanceClass) {
                this.DBInstanceClass = DBInstanceClass;
                return this;
            }

            /**
             * <p>The instance status of the model. This field uses the same criteria as the single instance view.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder DBInstanceStatus(String DBInstanceStatus) {
                this.DBInstanceStatus = DBInstanceStatus;
                return this;
            }

            /**
             * <p>The description of the model instance status.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder DBInstanceStatusDesc(String DBInstanceStatusDesc) {
                this.DBInstanceStatusDesc = DBInstanceStatusDesc;
                return this;
            }

            /**
             * <p>The cluster specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>polar.pg.g8.8xlarge.gu30</p>
             */
            public Builder DBNodeClass(String DBNodeClass) {
                this.DBNodeClass = DBNodeClass;
                return this;
            }

            /**
             * <p>The node description.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder DBNodeDescription(String DBNodeDescription) {
                this.DBNodeDescription = DBNodeDescription;
                return this;
            }

            /**
             * <p>The node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>pi-****************</p>
             */
            public Builder DBNodeId(String DBNodeId) {
                this.DBNodeId = DBNodeId;
                return this;
            }

            /**
             * <p>The node status. Valid values:</p>
             * <ul>
             * <li><strong>Creating</strong>: The node is being created. </li>
             * <li><strong>Running</strong>: The node is running. </li>
             * <li><strong>Deleting</strong>: The node is being deleted.  </li>
             * <li><strong>Rebooting</strong>: The node is being restarted.  </li>
             * <li><strong>DBNodeCreating</strong>: Nodes are being added.  </li>
             * <li><strong>DBNodeDeleting</strong>: Nodes are being deleted. </li>
             * <li><strong>ClassChanging</strong>: The node specifications are being modified.  </li>
             * <li><strong>MinorVersionUpgrading</strong>: The minor version is being upgraded.</li>
             * <li><strong>Maintaining</strong>: The instance is being maintained.  </li>
             * <li><strong>Switching</strong>: The node is being switched.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder DBNodeStatus(String DBNodeStatus) {
                this.DBNodeStatus = DBNodeStatus;
                return this;
            }

            /**
             * <p>The collection gating identifier of the dedicated model. For the deployment form, see DeployForm. This parameter is not returned when the identifier is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder dedicatedHostModel(Boolean dedicatedHostModel) {
                this.dedicatedHostModel = dedicatedHostModel;
                return this;
            }

            /**
             * <p>The deployment form. Valid values: shared and dedicated. This value is not inferred from DedicatedHostModel.</p>
             * 
             * <strong>example:</strong>
             * <p>dedicated</p>
             */
            public Builder deployForm(String deployForm) {
                this.deployForm = deployForm;
                return this;
            }

            /**
             * <p>The direct startup command registered for the dedicated model.</p>
             * 
             * <strong>example:</strong>
             * <p>python -m vllm.entrypoints.openai.api_server</p>
             */
            public Builder directCommand(String directCommand) {
                this.directCommand = directCommand;
                return this;
            }

            /**
             * <p>The current client-facing invocation name of the model instance.</p>
             * 
             * <strong>example:</strong>
             * <p>PFC</p>
             */
            public Builder displayModelName(String displayModelName) {
                this.displayModelName = displayModelName;
                return this;
            }

            /**
             * <p>The number of GPUs.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder GPU(String GPU) {
                this.GPU = GPU;
                return this;
            }

            /**
             * <p>The current running image of the single model. This parameter is empty when the image is unknown, and no fallback image is registered.</p>
             * 
             * <strong>example:</strong>
             * <p>registry.example.com/customer/model:v1</p>
             */
            public Builder imageName(String imageName) {
                this.imageName = imageName;
                return this;
            }

            /**
             * <p>The private IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>10.*.*12</p>
             */
            public Builder linkIP(String linkIP) {
                this.linkIP = linkIP;
                return this;
            }

            /**
             * <p>The worker node log indexing.</p>
             * 
             * <strong>example:</strong>
             * <p>worker-0</p>
             */
            public Builder logIndex(String logIndex) {
                this.logIndex = logIndex;
                return this;
            }

            /**
             * <p>The memory size of the node. Unit: MB.</p>
             * 
             * <strong>example:</strong>
             * <p>8192</p>
             */
            public Builder memorySize(String memorySize) {
                this.memorySize = memorySize;
                return this;
            }

            /**
             * <p>The valid registration ID of the custom model. This parameter is empty for public models or when the ID is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>35</p>
             */
            public Builder modelId(Object modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The original name of the model asset. For the invocation name, refer to DisplayModelName.</p>
             * 
             * <strong>example:</strong>
             * <p>Qwen3-Embedding-8B</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The model parameter dictionary. The case of business keys and the nested JSON value types are preserved.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;--context-length&quot;:&quot;32768&quot;}</p>
             */
            public Builder modelParams(java.util.Map<String, ?> modelParams) {
                this.modelParams = modelParams;
                return this;
            }

            /**
             * <p>The name of the space to which the model belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>my-model-space</p>
             */
            public Builder modelSpaceName(String modelSpaceName) {
                this.modelSpaceName = modelSpaceName;
                return this;
            }

            /**
             * <p>The model type.</p>
             * 
             * <strong>example:</strong>
             * <p>custom</p>
             */
            public Builder modelType(String modelType) {
                this.modelType = modelType;
                return this;
            }

            /**
             * <p>The public IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>101.101.101.101</p>
             */
            public Builder publicIp(String publicIp) {
                this.publicIp = publicIp;
                return this;
            }

            /**
             * <p>The supported APIs.</p>
             */
            public Builder supportedApis(java.util.List<ItemsSupportedApis> supportedApis) {
                this.supportedApis = supportedApis;
                return this;
            }

            /**
             * <p>The ID of the Kubernetes virtual node.</p>
             * 
             * <strong>example:</strong>
             * <p>vn-***************</p>
             */
            public Builder vNodeId(String vNodeId) {
                this.vNodeId = vNodeId;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-*******************</p>
             */
            public Builder VPCId(String VPCId) {
                this.VPCId = VPCId;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-*********************</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The zone.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-d</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class SecurityIPGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DBInstanceIPArrayAttribute")
        private String DBInstanceIPArrayAttribute;

        @com.aliyun.core.annotation.NameInMap("DBInstanceIPArrayName")
        private String DBInstanceIPArrayName;

        @com.aliyun.core.annotation.NameInMap("SecurityIps")
        private String securityIps;

        private SecurityIPGroups(Builder builder) {
            this.DBInstanceIPArrayAttribute = builder.DBInstanceIPArrayAttribute;
            this.DBInstanceIPArrayName = builder.DBInstanceIPArrayName;
            this.securityIps = builder.securityIps;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecurityIPGroups create() {
            return builder().build();
        }

        /**
         * @return DBInstanceIPArrayAttribute
         */
        public String getDBInstanceIPArrayAttribute() {
            return this.DBInstanceIPArrayAttribute;
        }

        /**
         * @return DBInstanceIPArrayName
         */
        public String getDBInstanceIPArrayName() {
            return this.DBInstanceIPArrayName;
        }

        /**
         * @return securityIps
         */
        public String getSecurityIps() {
            return this.securityIps;
        }

        public static final class Builder {
            private String DBInstanceIPArrayAttribute; 
            private String DBInstanceIPArrayName; 
            private String securityIps; 

            private Builder() {
            } 

            private Builder(SecurityIPGroups model) {
                this.DBInstanceIPArrayAttribute = model.DBInstanceIPArrayAttribute;
                this.DBInstanceIPArrayName = model.DBInstanceIPArrayName;
                this.securityIps = model.securityIps;
            } 

            /**
             * <p>The attribute of the whitelist group.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder DBInstanceIPArrayAttribute(String DBInstanceIPArrayAttribute) {
                this.DBInstanceIPArrayAttribute = DBInstanceIPArrayAttribute;
                return this;
            }

            /**
             * <p>The name of the whitelist group.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder DBInstanceIPArrayName(String DBInstanceIPArrayName) {
                this.DBInstanceIPArrayName = DBInstanceIPArrayName;
                return this;
            }

            /**
             * <p>The list of IP addresses in the whitelist.</p>
             * 
             * <strong>example:</strong>
             * <p>127.0.0.1</p>
             */
            public Builder securityIps(String securityIps) {
                this.securityIps = securityIps;
                return this;
            }

            public SecurityIPGroups build() {
                return new SecurityIPGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class SupportedApis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApiName")
        private String apiName;

        @com.aliyun.core.annotation.NameInMap("GenerationMode")
        private String generationMode;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        private SupportedApis(Builder builder) {
            this.apiName = builder.apiName;
            this.generationMode = builder.generationMode;
            this.path = builder.path;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SupportedApis create() {
            return builder().build();
        }

        /**
         * @return apiName
         */
        public String getApiName() {
            return this.apiName;
        }

        /**
         * @return generationMode
         */
        public String getGenerationMode() {
            return this.generationMode;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private String apiName; 
            private String generationMode; 
            private String path; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(SupportedApis model) {
                this.apiName = model.apiName;
                this.generationMode = model.generationMode;
                this.path = model.path;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The name of the API supported by the database node.</p>
             * 
             * <strong>example:</strong>
             * <p>Completions</p>
             */
            public Builder apiName(String apiName) {
                this.apiName = apiName;
                return this;
            }

            /**
             * <p>The generation mode of the API.</p>
             * 
             * <strong>example:</strong>
             * <p>stream</p>
             */
            public Builder generationMode(String generationMode) {
                this.generationMode = generationMode;
                return this;
            }

            /**
             * <p>The path of the supported API.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The protocol type of the supported API.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public SupportedApis build() {
                return new SupportedApis(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class TimeSlices extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BeginTime")
        private String beginTime;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private String endTime;

        private TimeSlices(Builder builder) {
            this.beginTime = builder.beginTime;
            this.endTime = builder.endTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TimeSlices create() {
            return builder().build();
        }

        /**
         * @return beginTime
         */
        public String getBeginTime() {
            return this.beginTime;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        public static final class Builder {
            private String beginTime; 
            private String endTime; 

            private Builder() {
            } 

            private Builder(TimeSlices model) {
                this.beginTime = model.beginTime;
                this.endTime = model.endTime;
            } 

            /**
             * <p>The start time of the time slice, in HH:mm format.</p>
             * 
             * <strong>example:</strong>
             * <p>08:00</p>
             */
            public Builder beginTime(String beginTime) {
                this.beginTime = beginTime;
                return this;
            }

            /**
             * <p>The end time of the time slice, in HH:mm format.</p>
             * 
             * <strong>example:</strong>
             * <p>18:00</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            public TimeSlices build() {
                return new TimeSlices(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class TimeSlicesInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TimeSlices")
        private java.util.List<TimeSlices> timeSlices;

        private TimeSlicesInfo(Builder builder) {
            this.timeSlices = builder.timeSlices;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TimeSlicesInfo create() {
            return builder().build();
        }

        /**
         * @return timeSlices
         */
        public java.util.List<TimeSlices> getTimeSlices() {
            return this.timeSlices;
        }

        public static final class Builder {
            private java.util.List<TimeSlices> timeSlices; 

            private Builder() {
            } 

            private Builder(TimeSlicesInfo model) {
                this.timeSlices = model.timeSlices;
            } 

            /**
             * <p>The list of time slices for pay-as-you-go billing.</p>
             */
            public Builder timeSlices(java.util.List<TimeSlices> timeSlices) {
                this.timeSlices = timeSlices;
                return this;
            }

            public TimeSlicesInfo build() {
                return new TimeSlicesInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class Labels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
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
             * <p>The key of the node label.</p>
             * 
             * <strong>example:</strong>
             * <p>environment</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the node label.</p>
             * 
             * <strong>example:</strong>
             * <p>production</p>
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
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class Taints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Effect")
        private String effect;

        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Taints(Builder builder) {
            this.effect = builder.effect;
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Taints create() {
            return builder().build();
        }

        /**
         * @return effect
         */
        public String getEffect() {
            return this.effect;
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
            private String effect; 
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Taints model) {
                this.effect = model.effect;
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The scheduling effect of the node taint.</p>
             * 
             * <strong>example:</strong>
             * <p>NoSchedule</p>
             */
            public Builder effect(String effect) {
                this.effect = effect;
                return this;
            }

            /**
             * <p>The key of the node taint.</p>
             * 
             * <strong>example:</strong>
             * <p>dedicated</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the node taint.</p>
             * 
             * <strong>example:</strong>
             * <p>groupName</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Taints build() {
                return new Taints(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class VnodeKubernetesConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Labels")
        private java.util.List<Labels> labels;

        @com.aliyun.core.annotation.NameInMap("Taints")
        private java.util.List<Taints> taints;

        private VnodeKubernetesConfig(Builder builder) {
            this.labels = builder.labels;
            this.taints = builder.taints;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VnodeKubernetesConfig create() {
            return builder().build();
        }

        /**
         * @return labels
         */
        public java.util.List<Labels> getLabels() {
            return this.labels;
        }

        /**
         * @return taints
         */
        public java.util.List<Taints> getTaints() {
            return this.taints;
        }

        public static final class Builder {
            private java.util.List<Labels> labels; 
            private java.util.List<Taints> taints; 

            private Builder() {
            } 

            private Builder(VnodeKubernetesConfig model) {
                this.labels = model.labels;
                this.taints = model.taints;
            } 

            /**
             * <p>The list of Kubernetes node labels.</p>
             */
            public Builder labels(java.util.List<Labels> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The list of Kubernetes node taints.</p>
             */
            public Builder taints(java.util.List<Taints> taints) {
                this.taints = taints;
                return this;
            }

            public VnodeKubernetesConfig build() {
                return new VnodeKubernetesConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAIDBClusterAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAIDBClusterAttributeResponseBody</p>
     */
    public static class Volumes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MountPath")
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("SizeGB")
        private String sizeGB;

        @com.aliyun.core.annotation.NameInMap("StorageCategory")
        private String storageCategory;

        @com.aliyun.core.annotation.NameInMap("StorageType")
        private String storageType;

        private Volumes(Builder builder) {
            this.mountPath = builder.mountPath;
            this.name = builder.name;
            this.sizeGB = builder.sizeGB;
            this.storageCategory = builder.storageCategory;
            this.storageType = builder.storageType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Volumes create() {
            return builder().build();
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sizeGB
         */
        public String getSizeGB() {
            return this.sizeGB;
        }

        /**
         * @return storageCategory
         */
        public String getStorageCategory() {
            return this.storageCategory;
        }

        /**
         * @return storageType
         */
        public String getStorageType() {
            return this.storageType;
        }

        public static final class Builder {
            private String mountPath; 
            private String name; 
            private String sizeGB; 
            private String storageCategory; 
            private String storageType; 

            private Builder() {
            } 

            private Builder(Volumes model) {
                this.mountPath = model.mountPath;
                this.name = model.name;
                this.sizeGB = model.sizeGB;
                this.storageCategory = model.storageCategory;
                this.storageType = model.storageType;
            } 

            /**
             * <p>The mount path in the container.</p>
             * 
             * <strong>example:</strong>
             * <p>/var/run/secrets/kubernetes.io/serviceaccount</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The name of the cloud disk.</p>
             * 
             * <strong>example:</strong>
             * <p>jueming</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The storage size.</p>
             * 
             * <strong>example:</strong>
             * <p>8192</p>
             */
            public Builder sizeGB(String sizeGB) {
                this.sizeGB = sizeGB;
                return this;
            }

            /**
             * <p>The storage type.</p>
             * 
             * <strong>example:</strong>
             * <p>PL1</p>
             */
            public Builder storageCategory(String storageCategory) {
                this.storageCategory = storageCategory;
                return this;
            }

            /**
             * <p>The storage class.</p>
             * 
             * <strong>example:</strong>
             * <p>PolarFs</p>
             */
            public Builder storageType(String storageType) {
                this.storageType = storageType;
                return this;
            }

            public Volumes build() {
                return new Volumes(this);
            } 

        } 

    }
}
