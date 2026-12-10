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
 * {@link CreateAIDBClusterRequest} extends {@link RequestModel}
 *
 * <p>CreateAIDBClusterRequest</p>
 */
public class CreateAIDBClusterRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AckAdmin")
    private String ackAdmin;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoRenew")
    private String autoRenew;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoUseCoupon")
    private Boolean autoUseCoupon;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Capacity")
    private Long capacity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContainerEnv")
    private java.util.Map<String, String> containerEnv;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CreatePublicEndpoint")
    private String createPublicEndpoint;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterDescription")
    private String DBClusterDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBNodeClass")
    private String DBNodeClass;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DeployForm")
    private String deployForm;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DirectCommand")
    private String directCommand;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DisplayModelName")
    private String displayModelName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Extension")
    private String extension;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InferenceEngine")
    private String inferenceEngine;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KubeClusterId")
    private String kubeClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KubeConfig")
    private String kubeConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KubeManagement")
    private String kubeManagement;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KubeType")
    private String kubeType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KubernetesConfig")
    private String kubernetesConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ManagementMode")
    private String managementMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelName")
    private String modelName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelSpace")
    private String modelSpace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Password")
    private String password;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PayType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String payType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Period")
    private String period;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PromotionCode")
    private String promotionCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
    private String securityGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StorageSpace")
    private Integer storageSpace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StorageType")
    private String storageType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimeSlices")
    private java.util.List<TimeSlices> timeSlices;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UsedTime")
    private String usedTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VPCId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String VPCId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String vSwitchId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    private CreateAIDBClusterRequest(Builder builder) {
        super(builder);
        this.ackAdmin = builder.ackAdmin;
        this.autoRenew = builder.autoRenew;
        this.autoUseCoupon = builder.autoUseCoupon;
        this.capacity = builder.capacity;
        this.clientToken = builder.clientToken;
        this.containerEnv = builder.containerEnv;
        this.createPublicEndpoint = builder.createPublicEndpoint;
        this.DBClusterDescription = builder.DBClusterDescription;
        this.DBClusterId = builder.DBClusterId;
        this.DBNodeClass = builder.DBNodeClass;
        this.deployForm = builder.deployForm;
        this.directCommand = builder.directCommand;
        this.displayModelName = builder.displayModelName;
        this.extension = builder.extension;
        this.inferenceEngine = builder.inferenceEngine;
        this.kubeClusterId = builder.kubeClusterId;
        this.kubeConfig = builder.kubeConfig;
        this.kubeManagement = builder.kubeManagement;
        this.kubeType = builder.kubeType;
        this.kubernetesConfig = builder.kubernetesConfig;
        this.managementMode = builder.managementMode;
        this.modelName = builder.modelName;
        this.modelSpace = builder.modelSpace;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.password = builder.password;
        this.payType = builder.payType;
        this.period = builder.period;
        this.promotionCode = builder.promotionCode;
        this.regionId = builder.regionId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.securityGroupId = builder.securityGroupId;
        this.storageSpace = builder.storageSpace;
        this.storageType = builder.storageType;
        this.timeSlices = builder.timeSlices;
        this.usedTime = builder.usedTime;
        this.VPCId = builder.VPCId;
        this.vSwitchId = builder.vSwitchId;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAIDBClusterRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ackAdmin
     */
    public String getAckAdmin() {
        return this.ackAdmin;
    }

    /**
     * @return autoRenew
     */
    public String getAutoRenew() {
        return this.autoRenew;
    }

    /**
     * @return autoUseCoupon
     */
    public Boolean getAutoUseCoupon() {
        return this.autoUseCoupon;
    }

    /**
     * @return capacity
     */
    public Long getCapacity() {
        return this.capacity;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return containerEnv
     */
    public java.util.Map<String, String> getContainerEnv() {
        return this.containerEnv;
    }

    /**
     * @return createPublicEndpoint
     */
    public String getCreatePublicEndpoint() {
        return this.createPublicEndpoint;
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
     * @return DBNodeClass
     */
    public String getDBNodeClass() {
        return this.DBNodeClass;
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
     * @return extension
     */
    public String getExtension() {
        return this.extension;
    }

    /**
     * @return inferenceEngine
     */
    public String getInferenceEngine() {
        return this.inferenceEngine;
    }

    /**
     * @return kubeClusterId
     */
    public String getKubeClusterId() {
        return this.kubeClusterId;
    }

    /**
     * @return kubeConfig
     */
    public String getKubeConfig() {
        return this.kubeConfig;
    }

    /**
     * @return kubeManagement
     */
    public String getKubeManagement() {
        return this.kubeManagement;
    }

    /**
     * @return kubeType
     */
    public String getKubeType() {
        return this.kubeType;
    }

    /**
     * @return kubernetesConfig
     */
    public String getKubernetesConfig() {
        return this.kubernetesConfig;
    }

    /**
     * @return managementMode
     */
    public String getManagementMode() {
        return this.managementMode;
    }

    /**
     * @return modelName
     */
    public String getModelName() {
        return this.modelName;
    }

    /**
     * @return modelSpace
     */
    public String getModelSpace() {
        return this.modelSpace;
    }

    /**
     * @return ownerAccount
     */
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return password
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * @return payType
     */
    public String getPayType() {
        return this.payType;
    }

    /**
     * @return period
     */
    public String getPeriod() {
        return this.period;
    }

    /**
     * @return promotionCode
     */
    public String getPromotionCode() {
        return this.promotionCode;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return securityGroupId
     */
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    /**
     * @return storageSpace
     */
    public Integer getStorageSpace() {
        return this.storageSpace;
    }

    /**
     * @return storageType
     */
    public String getStorageType() {
        return this.storageType;
    }

    /**
     * @return timeSlices
     */
    public java.util.List<TimeSlices> getTimeSlices() {
        return this.timeSlices;
    }

    /**
     * @return usedTime
     */
    public String getUsedTime() {
        return this.usedTime;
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

    public static final class Builder extends Request.Builder<CreateAIDBClusterRequest, Builder> {
        private String ackAdmin; 
        private String autoRenew; 
        private Boolean autoUseCoupon; 
        private Long capacity; 
        private String clientToken; 
        private java.util.Map<String, String> containerEnv; 
        private String createPublicEndpoint; 
        private String DBClusterDescription; 
        private String DBClusterId; 
        private String DBNodeClass; 
        private String deployForm; 
        private String directCommand; 
        private String displayModelName; 
        private String extension; 
        private String inferenceEngine; 
        private String kubeClusterId; 
        private String kubeConfig; 
        private String kubeManagement; 
        private String kubeType; 
        private String kubernetesConfig; 
        private String managementMode; 
        private String modelName; 
        private String modelSpace; 
        private String ownerAccount; 
        private Long ownerId; 
        private String password; 
        private String payType; 
        private String period; 
        private String promotionCode; 
        private String regionId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String securityGroupId; 
        private Integer storageSpace; 
        private String storageType; 
        private java.util.List<TimeSlices> timeSlices; 
        private String usedTime; 
        private String VPCId; 
        private String vSwitchId; 
        private String zoneId; 

        private Builder() {
            super();
        } 

        private Builder(CreateAIDBClusterRequest request) {
            super(request);
            this.ackAdmin = request.ackAdmin;
            this.autoRenew = request.autoRenew;
            this.autoUseCoupon = request.autoUseCoupon;
            this.capacity = request.capacity;
            this.clientToken = request.clientToken;
            this.containerEnv = request.containerEnv;
            this.createPublicEndpoint = request.createPublicEndpoint;
            this.DBClusterDescription = request.DBClusterDescription;
            this.DBClusterId = request.DBClusterId;
            this.DBNodeClass = request.DBNodeClass;
            this.deployForm = request.deployForm;
            this.directCommand = request.directCommand;
            this.displayModelName = request.displayModelName;
            this.extension = request.extension;
            this.inferenceEngine = request.inferenceEngine;
            this.kubeClusterId = request.kubeClusterId;
            this.kubeConfig = request.kubeConfig;
            this.kubeManagement = request.kubeManagement;
            this.kubeType = request.kubeType;
            this.kubernetesConfig = request.kubernetesConfig;
            this.managementMode = request.managementMode;
            this.modelName = request.modelName;
            this.modelSpace = request.modelSpace;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.password = request.password;
            this.payType = request.payType;
            this.period = request.period;
            this.promotionCode = request.promotionCode;
            this.regionId = request.regionId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.securityGroupId = request.securityGroupId;
            this.storageSpace = request.storageSpace;
            this.storageType = request.storageType;
            this.timeSlices = request.timeSlices;
            this.usedTime = request.usedTime;
            this.VPCId = request.VPCId;
            this.vSwitchId = request.vSwitchId;
            this.zoneId = request.zoneId;
        } 

        /**
         * <p>Specifies whether the cluster is managed by an ACK cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>yes</p>
         */
        public Builder ackAdmin(String ackAdmin) {
            this.putQueryParameter("AckAdmin", ackAdmin);
            this.ackAdmin = ackAdmin;
            return this;
        }

        /**
         * <p>Specifies whether to enable auto-renewal. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enables auto-renewal.</li>
         * <li><strong>false</strong>: disables auto-renewal.</li>
         * </ul>
         * <p>Default value: <strong>false</strong>.</p>
         * <blockquote>
         * <p>This parameter takes effect only when the <strong>PayType</strong> parameter is set to <strong>Prepaid</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoRenew(String autoRenew) {
            this.putQueryParameter("AutoRenew", autoRenew);
            this.autoRenew = autoRenew;
            return this;
        }

        /**
         * <p>Specifies whether to automatically use a coupon. Valid values:</p>
         * <ul>
         * <li>true (default): uses a coupon.</li>
         * <li>false: does not use a coupon.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoUseCoupon(Boolean autoUseCoupon) {
            this.putQueryParameter("AutoUseCoupon", autoUseCoupon);
            this.autoUseCoupon = autoUseCoupon;
            return this;
        }

        /**
         * <p>The initial model capacity of the instance. It must be a positive integer. A capacity unit of 1000 is equivalent to one L20N GPU.</p>
         * 
         * <strong>example:</strong>
         * <p>4000</p>
         */
        public Builder capacity(Long capacity) {
            this.putQueryParameter("Capacity", capacity);
            this.capacity = capacity;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request and prevent duplicate submissions. You can generate the token on the client side. Ensure that the token is unique across different requests. The token is case-sensitive and can be up to 64 ASCII characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>6000170000591aed949d0f54a343f1a4233c1e7d1c5c******</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The container environment variables for the dedicated model, configured based on the desired state.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;MODE&quot;:&quot;fast&quot;}</p>
         */
        public Builder containerEnv(java.util.Map<String, String> containerEnv) {
            String containerEnvShrink = shrink(containerEnv, "ContainerEnv", "json");
            this.putQueryParameter("ContainerEnv", containerEnvShrink);
            this.containerEnv = containerEnv;
            return this;
        }

        /**
         * <p>Specifies whether to create a public endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        public Builder createPublicEndpoint(String createPublicEndpoint) {
            this.putQueryParameter("CreatePublicEndpoint", createPublicEndpoint);
            this.createPublicEndpoint = createPublicEndpoint;
            return this;
        }

        /**
         * <p>The description of the cluster. Fuzzy match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder DBClusterDescription(String DBClusterDescription) {
            this.putQueryParameter("DBClusterDescription", DBClusterDescription);
            this.DBClusterDescription = DBClusterDescription;
            return this;
        }

        /**
         * <p>The PolarDB instance ID on which the application depends.</p>
         * 
         * <strong>example:</strong>
         * <p>pc-******************</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The node specifications. It must be active and available for sale in the target region, and compatible with the selected model (ModelName) and GPU type. Example: polar.pg.g8.8xlarge.gu30 (the actual specification used by AI clusters of the same product, and you must still confirm its availability in the target region and compatibility with the ModelName and GPU type before invoking the API). If the specification is not active, the P_ILLEGAL_CUSTOM_SPEC error is returned. For custom models, you can invoke DescribeAvailableModels to query the model list. The DBInstanceClass field in Items indicates the deployment specification registered for the custom model. For built-in models, this field may currently return a null value and cannot be used as the sole basis for specification discovery.</p>
         * 
         * <strong>example:</strong>
         * <p>polar.pg.g8.8xlarge.gu30</p>
         */
        public Builder DBNodeClass(String DBNodeClass) {
            this.putQueryParameter("DBNodeClass", DBNodeClass);
            this.DBNodeClass = DBNodeClass;
            return this;
        }

        /**
         * <p>The deployment mode. Valid values: shared and dedicated. If this parameter is not specified, the existing configuration is used.</p>
         * 
         * <strong>example:</strong>
         * <p>dedicated</p>
         */
        public Builder deployForm(String deployForm) {
            this.putQueryParameter("DeployForm", deployForm);
            this.deployForm = deployForm;
            return this;
        }

        /**
         * <p>The complete startup command for the dedicated model.</p>
         * 
         * <strong>example:</strong>
         * <p>serve --model qwen</p>
         */
        public Builder directCommand(String directCommand) {
            this.putQueryParameter("DirectCommand", directCommand);
            this.directCommand = directCommand;
            return this;
        }

        /**
         * <p>The model invocation name for clients.</p>
         * 
         * <strong>example:</strong>
         * <p>my-chat</p>
         */
        public Builder displayModelName(String displayModelName) {
            this.putQueryParameter("DisplayModelName", displayModelName);
            this.displayModelName = displayModelName;
            return this;
        }

        /**
         * <p>The extension.</p>
         * 
         * <strong>example:</strong>
         * <p>maas</p>
         */
        public Builder extension(String extension) {
            this.putQueryParameter("Extension", extension);
            this.extension = extension;
            return this;
        }

        /**
         * <p>The inference engine.</p>
         * 
         * <strong>example:</strong>
         * <p>sglang</p>
         */
        public Builder inferenceEngine(String inferenceEngine) {
            this.putQueryParameter("InferenceEngine", inferenceEngine);
            this.inferenceEngine = inferenceEngine;
            return this;
        }

        /**
         * <p>The ACK cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c1234567890abcdef</p>
         */
        public Builder kubeClusterId(String kubeClusterId) {
            this.putQueryParameter("KubeClusterId", kubeClusterId);
            this.kubeClusterId = kubeClusterId;
            return this;
        }

        /**
         * <p>The Kubernetes configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>apiVersion: v1
         * clusters: []
         * contexts: []
         * kind: Config
         * users: []</p>
         */
        public Builder kubeConfig(String kubeConfig) {
            this.putQueryParameter("KubeConfig", kubeConfig);
            this.kubeConfig = kubeConfig;
            return this;
        }

        /**
         * <p>The Kubernetes cluster management mode.</p>
         * 
         * <strong>example:</strong>
         * <p>self_k8s</p>
         */
        public Builder kubeManagement(String kubeManagement) {
            this.putQueryParameter("KubeManagement", kubeManagement);
            this.kubeManagement = kubeManagement;
            return this;
        }

        /**
         * <p>The deployment type.</p>
         * 
         * <strong>example:</strong>
         * <p>aideploy</p>
         */
        public Builder kubeType(String kubeType) {
            this.putQueryParameter("KubeType", kubeType);
            this.kubeType = kubeType;
            return this;
        }

        /**
         * <p>The Kubernetes configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;namespace&quot;:&quot;default&quot;}</p>
         */
        public Builder kubernetesConfig(String kubernetesConfig) {
            this.putQueryParameter("KubernetesConfig", kubernetesConfig);
            this.kubernetesConfig = kubernetesConfig;
            return this;
        }

        /**
         * <p>The management mode.</p>
         * 
         * <strong>example:</strong>
         * <p>ack</p>
         */
        public Builder managementMode(String managementMode) {
            this.putQueryParameter("ManagementMode", managementMode);
            this.managementMode = managementMode;
            return this;
        }

        /**
         * <p>The model name.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-30B-A3B</p>
         */
        public Builder modelName(String modelName) {
            this.putQueryParameter("ModelName", modelName);
            this.modelName = modelName;
            return this;
        }

        /**
         * <p>The model operator space.</p>
         * 
         * <strong>example:</strong>
         * <p>pms-xxx</p>
         */
        public Builder modelSpace(String modelSpace) {
            this.putQueryParameter("ModelSpace", modelSpace);
            this.modelSpace = modelSpace;
            return this;
        }

        /**
         * OwnerAccount.
         */
        public Builder ownerAccount(String ownerAccount) {
            this.putQueryParameter("OwnerAccount", ownerAccount);
            this.ownerAccount = ownerAccount;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The password.</p>
         * 
         * <strong>example:</strong>
         * <p>Example@123</p>
         */
        public Builder password(String password) {
            this.putQueryParameter("Password", password);
            this.password = password;
            return this;
        }

        /**
         * <p>The billing method. Valid values: </p>
         * <ul>
         * <li><strong>Postpaid</strong>: pay-as-you-go.</li>
         * <li><strong>Prepaid</strong>: subscription.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Postpaid</p>
         */
        public Builder payType(String payType) {
            this.putQueryParameter("PayType", payType);
            this.payType = payType;
            return this;
        }

        /**
         * <p>The subscription period. This parameter is required when the billing method is <strong>Prepaid</strong>. Specifies whether the subscription cluster is billed on a yearly or monthly basis. </p>
         * <ul>
         * <li><strong>Year</strong>: yearly.</li>
         * <li><strong>Month</strong>: monthly.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder period(String period) {
            this.putQueryParameter("Period", period);
            this.period = period;
            return this;
        }

        /**
         * <p>The coupon code. If this parameter is not specified, the default coupon is used.</p>
         * 
         * <strong>example:</strong>
         * <p>727xxxxxx934</p>
         */
        public Builder promotionCode(String promotionCode) {
            this.putQueryParameter("PromotionCode", promotionCode);
            this.promotionCode = promotionCode;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The security group ID. This parameter is actually required. If it is not provided, the server may return errors such as InternalError (500). Make sure to specify this parameter. You can call the ECS DescribeSecurityGroups operation to obtain the security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp**************</p>
         */
        public Builder securityGroupId(String securityGroupId) {
            this.putQueryParameter("SecurityGroupId", securityGroupId);
            this.securityGroupId = securityGroupId;
            return this;
        }

        /**
         * <p>The storage space.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder storageSpace(Integer storageSpace) {
            this.putQueryParameter("StorageSpace", storageSpace);
            this.storageSpace = storageSpace;
            return this;
        }

        /**
         * <p>The storage type.</p>
         * 
         * <strong>example:</strong>
         * <p>essdpl0</p>
         */
        public Builder storageType(String storageType) {
            this.putQueryParameter("StorageType", storageType);
            this.storageType = storageType;
            return this;
        }

        /**
         * <p>The pay-as-you-go time ranges.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder timeSlices(java.util.List<TimeSlices> timeSlices) {
            this.putQueryParameter("TimeSlices", timeSlices);
            this.timeSlices = timeSlices;
            return this;
        }

        /**
         * <p>The subscription duration. This parameter is required when the billing method is <strong>Prepaid</strong>.</p>
         * <ul>
         * <li>When <strong>Period</strong> is set to <strong>Month</strong>, <strong>UsedTime</strong> must be an integer in the range of <code>[1-9]</code>.</li>
         * <li>When <strong>Period</strong> is set to <strong>Year</strong>, <strong>UsedTime</strong> must be an integer in the range of <code>[1-3]</code>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder usedTime(String usedTime) {
            this.putQueryParameter("UsedTime", usedTime);
            this.usedTime = usedTime;
            return this;
        }

        /**
         * <p>The VPC ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-*******************</p>
         */
        public Builder VPCId(String VPCId) {
            this.putQueryParameter("VPCId", VPCId);
            this.VPCId = VPCId;
            return this;
        }

        /**
         * <p>The vSwitch ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-**********</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.putQueryParameter("VSwitchId", vSwitchId);
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing-i</p>
         */
        public Builder zoneId(String zoneId) {
            this.putQueryParameter("ZoneId", zoneId);
            this.zoneId = zoneId;
            return this;
        }

        @Override
        public CreateAIDBClusterRequest build() {
            return new CreateAIDBClusterRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAIDBClusterRequest} extends {@link TeaModel}
     *
     * <p>CreateAIDBClusterRequest</p>
     */
    public static class TimeSlices extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BeginTime")
        private Long beginTime;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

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
        public Long getBeginTime() {
            return this.beginTime;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        public static final class Builder {
            private Long beginTime; 
            private Long endTime; 

            private Builder() {
            } 

            private Builder(TimeSlices model) {
                this.beginTime = model.beginTime;
                this.endTime = model.endTime;
            } 

            /**
             * <p>The start time of the task. Specify the time in the <code>YYYY-MM-DDThh:mm:ssZ</code> format. The time must be in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>1758729600</p>
             */
            public Builder beginTime(Long beginTime) {
                this.beginTime = beginTime;
                return this;
            }

            /**
             * <p>The end time of the query. The end time must be later than the start time. Specify the time in the <code>YYYY-MM-DDThh:mmZ</code> format. The time must be in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>1758733200</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            public TimeSlices build() {
                return new TimeSlices(this);
            } 

        } 

    }
}
