// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eflo_controller20221215.models;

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
 * {@link CreateNodeGroupRequest} extends {@link RequestModel}
 *
 * <p>CreateNodeGroupRequest</p>
 */
public class CreateNodeGroupRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NodeGroup")
    @com.aliyun.core.annotation.Validation(required = true)
    private NodeGroup nodeGroup;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NodeUnit")
    private java.util.Map<String, ?> nodeUnit;

    private CreateNodeGroupRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.clusterId = builder.clusterId;
        this.nodeGroup = builder.nodeGroup;
        this.nodeUnit = builder.nodeUnit;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateNodeGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return nodeGroup
     */
    public NodeGroup getNodeGroup() {
        return this.nodeGroup;
    }

    /**
     * @return nodeUnit
     */
    public java.util.Map<String, ?> getNodeUnit() {
        return this.nodeUnit;
    }

    public static final class Builder extends Request.Builder<CreateNodeGroupRequest, Builder> {
        private String regionId; 
        private String clusterId; 
        private NodeGroup nodeGroup; 
        private java.util.Map<String, ?> nodeUnit; 

        private Builder() {
            super();
        } 

        private Builder(CreateNodeGroupRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.clusterId = request.clusterId;
            this.nodeGroup = request.nodeGroup;
            this.nodeUnit = request.nodeUnit;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The cluster ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>i118191731740041623425</p>
         */
        public Builder clusterId(String clusterId) {
            this.putBodyParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The node ID.</p>
         * <p>This parameter is required.</p>
         */
        public Builder nodeGroup(NodeGroup nodeGroup) {
            String nodeGroupShrink = shrink(nodeGroup, "NodeGroup", "json");
            this.putBodyParameter("NodeGroup", nodeGroupShrink);
            this.nodeGroup = nodeGroup;
            return this;
        }

        /**
         * <p>The node information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;NodeUnitId&quot;:&quot;3c2999a8-2b95-4409-93c5-ad3985fc5c9f&quot;,&quot;ResourceGroupId&quot;:&quot;&quot;,&quot;MaxNodes&quot;:0,&quot;NodeUnitName&quot;:&quot;asi_cn-serverless-sale_e01-lingjun-psale&quot;}</p>
         */
        public Builder nodeUnit(java.util.Map<String, ?> nodeUnit) {
            String nodeUnitShrink = shrink(nodeUnit, "NodeUnit", "json");
            this.putBodyParameter("NodeUnit", nodeUnitShrink);
            this.nodeUnit = nodeUnit;
            return this;
        }

        @Override
        public CreateNodeGroupRequest build() {
            return new CreateNodeGroupRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateNodeGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateNodeGroupRequest</p>
     */
    public static class NetworkInterface extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("NetworkInterfaceTrafficMode")
        private String networkInterfaceTrafficMode;

        @com.aliyun.core.annotation.NameInMap("NetworkInterfaceType")
        private String networkInterfaceType;

        @com.aliyun.core.annotation.NameInMap("QueuePairNumber")
        private Integer queuePairNumber;

        private NetworkInterface(Builder builder) {
            this.networkInterfaceTrafficMode = builder.networkInterfaceTrafficMode;
            this.networkInterfaceType = builder.networkInterfaceType;
            this.queuePairNumber = builder.queuePairNumber;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetworkInterface create() {
            return builder().build();
        }

        /**
         * @return networkInterfaceTrafficMode
         */
        public String getNetworkInterfaceTrafficMode() {
            return this.networkInterfaceTrafficMode;
        }

        /**
         * @return networkInterfaceType
         */
        public String getNetworkInterfaceType() {
            return this.networkInterfaceType;
        }

        /**
         * @return queuePairNumber
         */
        public Integer getQueuePairNumber() {
            return this.queuePairNumber;
        }

        public static final class Builder {
            private String networkInterfaceTrafficMode; 
            private String networkInterfaceType; 
            private Integer queuePairNumber; 

            private Builder() {
            } 

            private Builder(NetworkInterface model) {
                this.networkInterfaceTrafficMode = model.networkInterfaceTrafficMode;
                this.networkInterfaceType = model.networkInterfaceType;
                this.queuePairNumber = model.queuePairNumber;
            } 

            /**
             * <p>The traffic mode of the network interface. Valid values:</p>
             * <ul>
             * <li>Standard: Uses the TCP traffic mode. This is the default value.</li>
             * <li>HighPerformance: Enables the Elastic RDMA Interface (ERI) and uses the RDMA traffic mode.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Standard</p>
             */
            public Builder networkInterfaceTrafficMode(String networkInterfaceTrafficMode) {
                this.networkInterfaceTrafficMode = networkInterfaceTrafficMode;
                return this;
            }

            /**
             * <p>The type of elastic network interfaces (ENIs). Valid value:</p>
             * <ul>
             * <li>Primary: Primary network interface controller (NIC).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Primary</p>
             */
            public Builder networkInterfaceType(String networkInterfaceType) {
                this.networkInterfaceType = networkInterfaceType;
                return this;
            }

            /**
             * <p>The number of queue pairs for the RDMA network interface. If you want to attach multiple RDMA network interfaces to the instance, we recommend that you manually specify the QueuePairNumber for each network interface based on the maximum QueuePairNumber supported by the instance type and the planned number of network interfaces. Ensure that the total number of queue pairs for all network interfaces does not exceed the maximum value allowed for the instance type. You can call DescribeNodeType to view the upper limit of the instance type. Note: This parameter takes effect only when NetworkInterfaceTrafficMode is set to HighPerformance. If you do not specify this parameter, the primary network interface occupies the maximum number of queue pairs allowed for the instance type, which is 120.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder queuePairNumber(Integer queuePairNumber) {
                this.queuePairNumber = queuePairNumber;
                return this;
            }

            public NetworkInterface build() {
                return new NetworkInterface(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateNodeGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateNodeGroupRequest</p>
     */
    public static class NetworkOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnableJumboFrame")
        private Boolean enableJumboFrame;

        private NetworkOptions(Builder builder) {
            this.enableJumboFrame = builder.enableJumboFrame;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetworkOptions create() {
            return builder().build();
        }

        /**
         * @return enableJumboFrame
         */
        public Boolean getEnableJumboFrame() {
            return this.enableJumboFrame;
        }

        public static final class Builder {
            private Boolean enableJumboFrame; 

            private Builder() {
            } 

            private Builder(NetworkOptions model) {
                this.enableJumboFrame = model.enableJumboFrame;
            } 

            /**
             * <p>The jumbo frame setting at the node group level. If the machine type supports jumbo frames, you can choose to enable or disable them. Nodes are scaled out based on the group-level jumbo frame setting. If this setting is not configured for the group, the cluster-level jumbo frame configuration is used for scale-out. If the machine type does not support jumbo frames, explicitly passing true or false is rejected, and a 400 InvalidParameter error is returned. You can call ListMachineNetworkInfo to check whether the machine type supports jumbo frames.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableJumboFrame(Boolean enableJumboFrame) {
                this.enableJumboFrame = enableJumboFrame;
                return this;
            }

            public NetworkOptions build() {
                return new NetworkOptions(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateNodeGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateNodeGroupRequest</p>
     */
    public static class SystemDisk extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("Encrypted")
        private Boolean encrypted;

        @com.aliyun.core.annotation.NameInMap("KMSKeyId")
        private String KMSKeyId;

        @com.aliyun.core.annotation.NameInMap("PerformanceLevel")
        private String performanceLevel;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Integer size;

        private SystemDisk(Builder builder) {
            this.category = builder.category;
            this.encrypted = builder.encrypted;
            this.KMSKeyId = builder.KMSKeyId;
            this.performanceLevel = builder.performanceLevel;
            this.size = builder.size;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SystemDisk create() {
            return builder().build();
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return encrypted
         */
        public Boolean getEncrypted() {
            return this.encrypted;
        }

        /**
         * @return KMSKeyId
         */
        public String getKMSKeyId() {
            return this.KMSKeyId;
        }

        /**
         * @return performanceLevel
         */
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        /**
         * @return size
         */
        public Integer getSize() {
            return this.size;
        }

        public static final class Builder {
            private String category; 
            private Boolean encrypted; 
            private String KMSKeyId; 
            private String performanceLevel; 
            private Integer size; 

            private Builder() {
            } 

            private Builder(SystemDisk model) {
                this.category = model.category;
                this.encrypted = model.encrypted;
                this.KMSKeyId = model.KMSKeyId;
                this.performanceLevel = model.performanceLevel;
                this.size = model.size;
            } 

            /**
             * <p>The cloud disk type. Valid values:</p>
             * <ul>
             * <li>cloud_essd: ESSD (which provides higher performance than standard SSD).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>clou_essd</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>Specifies whether to encrypt the system cloud disk. Valid values:</p>
             * <ul>
             * <li>true: Encrypts the cloud disk.</li>
             * <li>false: Does not encrypt the cloud disk.</li>
             * </ul>
             * <p>Default value: false.</p>
             * <blockquote>
             * <p>Notice: When you create a cloud disk from an encrypted snapshot that is shared with you, you must set the Encrypted request parameter to true to ensure that the created cloud disk is encrypted by using your own key.</notice></p>
             * </blockquote>
             * <blockquote>
             * <p>System cloud disk encryption during instance creation is not supported in Hong Kong (China) Zone D and Singapore Zone A (when the zone is active).</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder encrypted(Boolean encrypted) {
                this.encrypted = encrypted;
                return this;
            }

            /**
             * <p>The KMS key ID for the system cloud disk.</p>
             * <p>If the Encrypted Settings are set to true but you do not specify KMSKeyId, the default key is used for encryption, and the KMSKeyId value is returned after the instance is created.</p>
             * <ul>
             * <li>If the cloud disk is created from an unshared encrypted snapshot, the encryption key used for the snapshot is used by default.</li>
             * <li>If the cloud disk is created from a shared encrypted snapshot, the service key is used by default.</li>
             * <li>If the cloud disk is created in a region where account-level default encryption for Elastic Block Storage (EBS) is enabled, the specified account-level key is used by default.</li>
             * <li>In other cases, the service key is used by default.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>2ae0a815-a877-4bce-b5ec-4becb8ab4d89</p>
             */
            public Builder KMSKeyId(String KMSKeyId) {
                this.KMSKeyId = KMSKeyId;
                return this;
            }

            /**
             * <p>The performance level Settings of the ESSD (which provides higher performance than standard SSD) used as the system cloud disk. Valid values:</p>
             * <ul>
             * <li>PL0: A single disk can deliver up to 10,000 random read/write IOPS.</li>
             * <li>PL1: A single disk can deliver up to 50,000 random read/write IOPS.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PL1</p>
             */
            public Builder performanceLevel(String performanceLevel) {
                this.performanceLevel = performanceLevel;
                return this;
            }

            /**
             * <p>The size of the cloud disk. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder size(Integer size) {
                this.size = size;
                return this;
            }

            public SystemDisk build() {
                return new SystemDisk(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateNodeGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateNodeGroupRequest</p>
     */
    public static class NodeGroup extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Az")
        @com.aliyun.core.annotation.Validation(required = true)
        private String az;

        @com.aliyun.core.annotation.NameInMap("FileSystemMountEnabled")
        private Boolean fileSystemMountEnabled;

        @com.aliyun.core.annotation.NameInMap("ImageId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String imageId;

        @com.aliyun.core.annotation.NameInMap("KeyPairName")
        private String keyPairName;

        @com.aliyun.core.annotation.NameInMap("LoginPassword")
        private String loginPassword;

        @com.aliyun.core.annotation.NameInMap("MachineType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String machineType;

        @com.aliyun.core.annotation.NameInMap("NetworkInterface")
        private java.util.List<NetworkInterface> networkInterface;

        @com.aliyun.core.annotation.NameInMap("NetworkOptions")
        private NetworkOptions networkOptions;

        @com.aliyun.core.annotation.NameInMap("NodeGroupDescription")
        private String nodeGroupDescription;

        @com.aliyun.core.annotation.NameInMap("NodeGroupName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String nodeGroupName;

        @com.aliyun.core.annotation.NameInMap("RamRoleName")
        @com.aliyun.core.annotation.Validation(maxLength = 128)
        private String ramRoleName;

        @com.aliyun.core.annotation.NameInMap("SystemDisk")
        private SystemDisk systemDisk;

        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        @com.aliyun.core.annotation.NameInMap("VirtualGpuEnabled")
        private Boolean virtualGpuEnabled;

        private NodeGroup(Builder builder) {
            this.az = builder.az;
            this.fileSystemMountEnabled = builder.fileSystemMountEnabled;
            this.imageId = builder.imageId;
            this.keyPairName = builder.keyPairName;
            this.loginPassword = builder.loginPassword;
            this.machineType = builder.machineType;
            this.networkInterface = builder.networkInterface;
            this.networkOptions = builder.networkOptions;
            this.nodeGroupDescription = builder.nodeGroupDescription;
            this.nodeGroupName = builder.nodeGroupName;
            this.ramRoleName = builder.ramRoleName;
            this.systemDisk = builder.systemDisk;
            this.userData = builder.userData;
            this.virtualGpuEnabled = builder.virtualGpuEnabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeGroup create() {
            return builder().build();
        }

        /**
         * @return az
         */
        public String getAz() {
            return this.az;
        }

        /**
         * @return fileSystemMountEnabled
         */
        public Boolean getFileSystemMountEnabled() {
            return this.fileSystemMountEnabled;
        }

        /**
         * @return imageId
         */
        public String getImageId() {
            return this.imageId;
        }

        /**
         * @return keyPairName
         */
        public String getKeyPairName() {
            return this.keyPairName;
        }

        /**
         * @return loginPassword
         */
        public String getLoginPassword() {
            return this.loginPassword;
        }

        /**
         * @return machineType
         */
        public String getMachineType() {
            return this.machineType;
        }

        /**
         * @return networkInterface
         */
        public java.util.List<NetworkInterface> getNetworkInterface() {
            return this.networkInterface;
        }

        /**
         * @return networkOptions
         */
        public NetworkOptions getNetworkOptions() {
            return this.networkOptions;
        }

        /**
         * @return nodeGroupDescription
         */
        public String getNodeGroupDescription() {
            return this.nodeGroupDescription;
        }

        /**
         * @return nodeGroupName
         */
        public String getNodeGroupName() {
            return this.nodeGroupName;
        }

        /**
         * @return ramRoleName
         */
        public String getRamRoleName() {
            return this.ramRoleName;
        }

        /**
         * @return systemDisk
         */
        public SystemDisk getSystemDisk() {
            return this.systemDisk;
        }

        /**
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        /**
         * @return virtualGpuEnabled
         */
        public Boolean getVirtualGpuEnabled() {
            return this.virtualGpuEnabled;
        }

        public static final class Builder {
            private String az; 
            private Boolean fileSystemMountEnabled; 
            private String imageId; 
            private String keyPairName; 
            private String loginPassword; 
            private String machineType; 
            private java.util.List<NetworkInterface> networkInterface; 
            private NetworkOptions networkOptions; 
            private String nodeGroupDescription; 
            private String nodeGroupName; 
            private String ramRoleName; 
            private SystemDisk systemDisk; 
            private String userData; 
            private Boolean virtualGpuEnabled; 

            private Builder() {
            } 

            private Builder(NodeGroup model) {
                this.az = model.az;
                this.fileSystemMountEnabled = model.fileSystemMountEnabled;
                this.imageId = model.imageId;
                this.keyPairName = model.keyPairName;
                this.loginPassword = model.loginPassword;
                this.machineType = model.machineType;
                this.networkInterface = model.networkInterface;
                this.networkOptions = model.networkOptions;
                this.nodeGroupDescription = model.nodeGroupDescription;
                this.nodeGroupName = model.nodeGroupName;
                this.ramRoleName = model.ramRoleName;
                this.systemDisk = model.systemDisk;
                this.userData = model.userData;
                this.virtualGpuEnabled = model.virtualGpuEnabled;
            } 

            /**
             * <p>The zone.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-wulanchabu-b</p>
             */
            public Builder az(String az) {
                this.az = az;
                return this;
            }

            /**
             * <p>Specifies whether file system mounting is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder fileSystemMountEnabled(Boolean fileSystemMountEnabled) {
                this.fileSystemMountEnabled = fileSystemMountEnabled;
                return this;
            }

            /**
             * <p>The image ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>i191887641687336652616</p>
             */
            public Builder imageId(String imageId) {
                this.imageId = imageId;
                return this;
            }

            /**
             * <p>The name of the key pair. This parameter is optional. You can also set this parameter by calling UpdateNodeAttribute after the scale-out is complete. You must specify at least one of LoginPassword and KeyPairName. If neither is specified, the API returns InvalidParameter.</p>
             * 
             * <strong>example:</strong>
             * <p>test-keypair</p>
             */
            public Builder keyPairName(String keyPairName) {
                this.keyPairName = keyPairName;
                return this;
            }

            /**
             * <p>The logon password. This parameter is optional. You can also set this parameter by calling UpdateNodeAttribute after the scale-out is complete. You must specify at least one of LoginPassword and KeyPairName. If neither is specified, the API returns InvalidParameter.</p>
             * 
             * <strong>example:</strong>
             * <p>test-LoginPassword</p>
             */
            public Builder loginPassword(String loginPassword) {
                this.loginPassword = loginPassword;
                return this;
            }

            /**
             * <p>The machine type.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>mock-machine-type3</p>
             */
            public Builder machineType(String machineType) {
                this.machineType = machineType;
                return this;
            }

            /**
             * <p>The network interface parameters.</p>
             */
            public Builder networkInterface(java.util.List<NetworkInterface> networkInterface) {
                this.networkInterface = networkInterface;
                return this;
            }

            /**
             * <p>The network attribute settings.</p>
             */
            public Builder networkOptions(NetworkOptions networkOptions) {
                this.networkOptions = networkOptions;
                return this;
            }

            /**
             * <p>The description of the node group.</p>
             * 
             * <strong>example:</strong>
             * <p>Node group description</p>
             */
            public Builder nodeGroupDescription(String nodeGroupDescription) {
                this.nodeGroupDescription = nodeGroupDescription;
                return this;
            }

            /**
             * <p>The name of the node group.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>PAI-LINGJUN</p>
             */
            public Builder nodeGroupName(String nodeGroupName) {
                this.nodeGroupName = nodeGroupName;
                return this;
            }

            /**
             * <p>The name of the Resource Access Management (RAM) role for the node. You can call the ListRoles API operation to query the RAM roles that you have created. The trusted entity of the role must be Lingjun AI Computing Service.
             * Note: You cannot clear an existing role.</p>
             * 
             * <strong>example:</strong>
             * <p>xianwen-test-ram-role</p>
             */
            public Builder ramRoleName(String ramRoleName) {
                this.ramRoleName = ramRoleName;
                return this;
            }

            /**
             * <p>The system cloud disk configuration details.</p>
             */
            public Builder systemDisk(SystemDisk systemDisk) {
                this.systemDisk = systemDisk;
                return this;
            }

            /**
             * <p>The custom executable shell script. The script must be Base64-encoded. The maximum size of the raw data is 16 KB.</p>
             * 
             * <strong>example:</strong>
             * <p>ZWNobyBoZWxsbyBlY3Mh</p>
             */
            public Builder userData(String userData) {
                this.userData = userData;
                return this;
            }

            /**
             * <p>Specifies whether to enable GPU virtualization.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder virtualGpuEnabled(Boolean virtualGpuEnabled) {
                this.virtualGpuEnabled = virtualGpuEnabled;
                return this;
            }

            public NodeGroup build() {
                return new NodeGroup(this);
            } 

        } 

    }
}
