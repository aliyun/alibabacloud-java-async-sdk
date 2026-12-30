// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.milvus20231012.models;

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
 * {@link InstanceDetail} extends {@link TeaModel}
 *
 * <p>InstanceDetail</p>
 */
public class InstanceDetail extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("autoBackup")
    private Boolean autoBackup;

    @com.aliyun.core.annotation.NameInMap("components")
    private java.util.List<Components> components;

    @com.aliyun.core.annotation.NameInMap("configuration")
    private String configuration;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("dbVersion")
    private String dbVersion;

    @com.aliyun.core.annotation.NameInMap("encrypted")
    private Boolean encrypted;

    @com.aliyun.core.annotation.NameInMap("expireTime")
    private String expireTime;

    @com.aliyun.core.annotation.NameInMap("ha")
    private Boolean ha;

    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("instanceName")
    private String instanceName;

    @com.aliyun.core.annotation.NameInMap("kmsKeyId")
    private String kmsKeyId;

    @com.aliyun.core.annotation.NameInMap("multiZoneMode")
    private String multiZoneMode;

    @com.aliyun.core.annotation.NameInMap("orderId")
    private String orderId;

    @com.aliyun.core.annotation.NameInMap("paymentType")
    private String paymentType;

    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("runningTime")
    private Long runningTime;

    @com.aliyun.core.annotation.NameInMap("securityGroupIds")
    private java.util.List<String> securityGroupIds;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("tags")
    private java.util.List<Tags> tags;

    @com.aliyun.core.annotation.NameInMap("vSwitchIds")
    private java.util.List<VSwitchIds> vSwitchIds;

    @com.aliyun.core.annotation.NameInMap("vpcId")
    private String vpcId;

    @com.aliyun.core.annotation.NameInMap("zoneId")
    private String zoneId;

    private InstanceDetail(Builder builder) {
        this.autoBackup = builder.autoBackup;
        this.components = builder.components;
        this.configuration = builder.configuration;
        this.createTime = builder.createTime;
        this.dbVersion = builder.dbVersion;
        this.encrypted = builder.encrypted;
        this.expireTime = builder.expireTime;
        this.ha = builder.ha;
        this.instanceId = builder.instanceId;
        this.instanceName = builder.instanceName;
        this.kmsKeyId = builder.kmsKeyId;
        this.multiZoneMode = builder.multiZoneMode;
        this.orderId = builder.orderId;
        this.paymentType = builder.paymentType;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.runningTime = builder.runningTime;
        this.securityGroupIds = builder.securityGroupIds;
        this.status = builder.status;
        this.tags = builder.tags;
        this.vSwitchIds = builder.vSwitchIds;
        this.vpcId = builder.vpcId;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InstanceDetail create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoBackup
     */
    public Boolean getAutoBackup() {
        return this.autoBackup;
    }

    /**
     * @return components
     */
    public java.util.List<Components> getComponents() {
        return this.components;
    }

    /**
     * @return configuration
     */
    public String getConfiguration() {
        return this.configuration;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return dbVersion
     */
    public String getDbVersion() {
        return this.dbVersion;
    }

    /**
     * @return encrypted
     */
    public Boolean getEncrypted() {
        return this.encrypted;
    }

    /**
     * @return expireTime
     */
    public String getExpireTime() {
        return this.expireTime;
    }

    /**
     * @return ha
     */
    public Boolean getHa() {
        return this.ha;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return kmsKeyId
     */
    public String getKmsKeyId() {
        return this.kmsKeyId;
    }

    /**
     * @return multiZoneMode
     */
    public String getMultiZoneMode() {
        return this.multiZoneMode;
    }

    /**
     * @return orderId
     */
    public String getOrderId() {
        return this.orderId;
    }

    /**
     * @return paymentType
     */
    public String getPaymentType() {
        return this.paymentType;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return runningTime
     */
    public Long getRunningTime() {
        return this.runningTime;
    }

    /**
     * @return securityGroupIds
     */
    public java.util.List<String> getSecurityGroupIds() {
        return this.securityGroupIds;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tags
     */
    public java.util.List<Tags> getTags() {
        return this.tags;
    }

    /**
     * @return vSwitchIds
     */
    public java.util.List<VSwitchIds> getVSwitchIds() {
        return this.vSwitchIds;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder {
        private Boolean autoBackup; 
        private java.util.List<Components> components; 
        private String configuration; 
        private String createTime; 
        private String dbVersion; 
        private Boolean encrypted; 
        private String expireTime; 
        private Boolean ha; 
        private String instanceId; 
        private String instanceName; 
        private String kmsKeyId; 
        private String multiZoneMode; 
        private String orderId; 
        private String paymentType; 
        private String regionId; 
        private String resourceGroupId; 
        private Long runningTime; 
        private java.util.List<String> securityGroupIds; 
        private String status; 
        private java.util.List<Tags> tags; 
        private java.util.List<VSwitchIds> vSwitchIds; 
        private String vpcId; 
        private String zoneId; 

        private Builder() {
        } 

        private Builder(InstanceDetail model) {
            this.autoBackup = model.autoBackup;
            this.components = model.components;
            this.configuration = model.configuration;
            this.createTime = model.createTime;
            this.dbVersion = model.dbVersion;
            this.encrypted = model.encrypted;
            this.expireTime = model.expireTime;
            this.ha = model.ha;
            this.instanceId = model.instanceId;
            this.instanceName = model.instanceName;
            this.kmsKeyId = model.kmsKeyId;
            this.multiZoneMode = model.multiZoneMode;
            this.orderId = model.orderId;
            this.paymentType = model.paymentType;
            this.regionId = model.regionId;
            this.resourceGroupId = model.resourceGroupId;
            this.runningTime = model.runningTime;
            this.securityGroupIds = model.securityGroupIds;
            this.status = model.status;
            this.tags = model.tags;
            this.vSwitchIds = model.vSwitchIds;
            this.vpcId = model.vpcId;
            this.zoneId = model.zoneId;
        } 

        /**
         * <p>The automatic backup.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoBackup(Boolean autoBackup) {
            this.autoBackup = autoBackup;
            return this;
        }

        /**
         * <p>The component information.</p>
         */
        public Builder components(java.util.List<Components> components) {
            this.components = components;
            return this;
        }

        /**
         * <p>The configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>rootCoord:
         *     maxDatabaseNum: 64 # Maximum number of database
         *     maxPartitionNum: 4096</p>
         */
        public Builder configuration(String configuration) {
            this.configuration = configuration;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2025-04-27T02:04:25Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The instance version.</p>
         * 
         * <strong>example:</strong>
         * <p>2.5</p>
         */
        public Builder dbVersion(String dbVersion) {
            this.dbVersion = dbVersion;
            return this;
        }

        /**
         * <p>Specifies whether data encryption is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder encrypted(Boolean encrypted) {
            this.encrypted = encrypted;
            return this;
        }

        /**
         * <p>The expiration time.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2025-04-27T02:04:25Z</p>
         */
        public Builder expireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }

        /**
         * <p>Specifies whether high availability is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder ha(Boolean ha) {
            this.ha = ha;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c-xxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>milvus-test</p>
         */
        public Builder instanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>The KMS key ID.</p>
         * 
         * <strong>example:</strong>
         * <p>key-xxx</p>
         */
        public Builder kmsKeyId(String kmsKeyId) {
            this.kmsKeyId = kmsKeyId;
            return this;
        }

        /**
         * <p>The multi-zone mode.</p>
         * 
         * <strong>example:</strong>
         * <p>Single</p>
         */
        public Builder multiZoneMode(String multiZoneMode) {
            this.multiZoneMode = multiZoneMode;
            return this;
        }

        /**
         * <p>The order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>4751</p>
         */
        public Builder orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li>PayAsYouGo: pay-as-you-go billing method</li>
         * <li>Subscription: subscription</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PayAsYouGo</p>
         */
        public Builder paymentType(String paymentType) {
            this.paymentType = paymentType;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-aek3dcgyq7pnqwa</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The running time.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder runningTime(Long runningTime) {
            this.runningTime = runningTime;
            return this;
        }

        /**
         * <p>The security group IDs.</p>
         */
        public Builder securityGroupIds(java.util.List<String> securityGroupIds) {
            this.securityGroupIds = securityGroupIds;
            return this;
        }

        /**
         * <p>The instance status. Valid values:</p>
         * <ul>
         * <li>creating: The instance is being created.</li>
         * <li>running: The instance is running.</li>
         * <li>updating: The instance is being updated, such as cluster scaling, configuration changes, and enabling or disabling public network access.</li>
         * <li>disable: The instance is unavailable. The cluster has expired and must be renewed to be activated.</li>
         * <li>deleting: The instance is being deleted.</li>
         * <li>deleted: The instance is deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The tags.</p>
         */
        public Builder tags(java.util.List<Tags> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * <p>The vSwitch IDs.</p>
         */
        public Builder vSwitchIds(java.util.List<VSwitchIds> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-xxx</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>The ID of the zone where the instance is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-i</p>
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        public InstanceDetail build() {
            return new InstanceDetail(this);
        } 

    } 

    /**
     * 
     * {@link InstanceDetail} extends {@link TeaModel}
     *
     * <p>InstanceDetail</p>
     */
    public static class DataDisk extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("performanceLevel")
        private String performanceLevel;

        @com.aliyun.core.annotation.NameInMap("size")
        private Integer size;

        @com.aliyun.core.annotation.NameInMap("storageClass")
        private String storageClass;

        private DataDisk(Builder builder) {
            this.enabled = builder.enabled;
            this.performanceLevel = builder.performanceLevel;
            this.size = builder.size;
            this.storageClass = builder.storageClass;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataDisk create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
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

        /**
         * @return storageClass
         */
        public String getStorageClass() {
            return this.storageClass;
        }

        public static final class Builder {
            private Boolean enabled; 
            private String performanceLevel; 
            private Integer size; 
            private String storageClass; 

            private Builder() {
            } 

            private Builder(DataDisk model) {
                this.enabled = model.enabled;
                this.performanceLevel = model.performanceLevel;
                this.size = model.size;
                this.storageClass = model.storageClass;
            } 

            /**
             * <p>Specifies whether the data cloud disk of the query node is enabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The performance level of the ESSD.</p>
             * 
             * <strong>example:</strong>
             * <p>PL1</p>
             */
            public Builder performanceLevel(String performanceLevel) {
                this.performanceLevel = performanceLevel;
                return this;
            }

            /**
             * <p>The capacity of the data cloud disk, in GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder size(Integer size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The storage class of the data cloud disk.</p>
             * 
             * <strong>example:</strong>
             * <p>alicloud-disk-essd-pl1</p>
             */
            public Builder storageClass(String storageClass) {
                this.storageClass = storageClass;
                return this;
            }

            public DataDisk build() {
                return new DataDisk(this);
            } 

        } 

    }
    /**
     * 
     * {@link InstanceDetail} extends {@link TeaModel}
     *
     * <p>InstanceDetail</p>
     */
    public static class PodsList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("podId")
        private String podId;

        @com.aliyun.core.annotation.NameInMap("podName")
        private String podName;

        private PodsList(Builder builder) {
            this.podId = builder.podId;
            this.podName = builder.podName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PodsList create() {
            return builder().build();
        }

        /**
         * @return podId
         */
        public String getPodId() {
            return this.podId;
        }

        /**
         * @return podName
         */
        public String getPodName() {
            return this.podName;
        }

        public static final class Builder {
            private String podId; 
            private String podName; 

            private Builder() {
            } 

            private Builder(PodsList model) {
                this.podId = model.podId;
                this.podName = model.podName;
            } 

            /**
             * <p>The pod ID.</p>
             * 
             * <strong>example:</strong>
             * <p>milvus-milvus-standalone-123abc456-7defg</p>
             */
            public Builder podId(String podId) {
                this.podId = podId;
                return this;
            }

            /**
             * <p>The pod name.</p>
             * 
             * <strong>example:</strong>
             * <p>milvus-milvus-standalone-123abc456-7defg</p>
             */
            public Builder podName(String podName) {
                this.podName = podName;
                return this;
            }

            public PodsList build() {
                return new PodsList(this);
            } 

        } 

    }
    /**
     * 
     * {@link InstanceDetail} extends {@link TeaModel}
     *
     * <p>InstanceDetail</p>
     */
    public static class Components extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cuNum")
        private Integer cuNum;

        @com.aliyun.core.annotation.NameInMap("cuType")
        private String cuType;

        @com.aliyun.core.annotation.NameInMap("dataDisk")
        private DataDisk dataDisk;

        @com.aliyun.core.annotation.NameInMap("diskSizeType")
        private String diskSizeType;

        @com.aliyun.core.annotation.NameInMap("payType")
        private String payType;

        @com.aliyun.core.annotation.NameInMap("podsList")
        private java.util.List<PodsList> podsList;

        @com.aliyun.core.annotation.NameInMap("replica")
        private Integer replica;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Components(Builder builder) {
            this.cuNum = builder.cuNum;
            this.cuType = builder.cuType;
            this.dataDisk = builder.dataDisk;
            this.diskSizeType = builder.diskSizeType;
            this.payType = builder.payType;
            this.podsList = builder.podsList;
            this.replica = builder.replica;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Components create() {
            return builder().build();
        }

        /**
         * @return cuNum
         */
        public Integer getCuNum() {
            return this.cuNum;
        }

        /**
         * @return cuType
         */
        public String getCuType() {
            return this.cuType;
        }

        /**
         * @return dataDisk
         */
        public DataDisk getDataDisk() {
            return this.dataDisk;
        }

        /**
         * @return diskSizeType
         */
        public String getDiskSizeType() {
            return this.diskSizeType;
        }

        /**
         * @return payType
         */
        public String getPayType() {
            return this.payType;
        }

        /**
         * @return podsList
         */
        public java.util.List<PodsList> getPodsList() {
            return this.podsList;
        }

        /**
         * @return replica
         */
        public Integer getReplica() {
            return this.replica;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Integer cuNum; 
            private String cuType; 
            private DataDisk dataDisk; 
            private String diskSizeType; 
            private String payType; 
            private java.util.List<PodsList> podsList; 
            private Integer replica; 
            private String type; 

            private Builder() {
            } 

            private Builder(Components model) {
                this.cuNum = model.cuNum;
                this.cuType = model.cuType;
                this.dataDisk = model.dataDisk;
                this.diskSizeType = model.diskSizeType;
                this.payType = model.payType;
                this.podsList = model.podsList;
                this.replica = model.replica;
                this.type = model.type;
            } 

            /**
             * <p>The number of CUs.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder cuNum(Integer cuNum) {
                this.cuNum = cuNum;
                return this;
            }

            /**
             * <p>The CU type.</p>
             * 
             * <strong>example:</strong>
             * <p>general</p>
             */
            public Builder cuType(String cuType) {
                this.cuType = cuType;
                return this;
            }

            /**
             * <p>The data cloud disk configuration of the query node.</p>
             */
            public Builder dataDisk(DataDisk dataDisk) {
                this.dataDisk = dataDisk;
                return this;
            }

            /**
             * <p>The disk size type of the query node. The value is Large for storage-optimized configurations and Normal for other configurations.</p>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder diskSizeType(String diskSizeType) {
                this.diskSizeType = diskSizeType;
                return this;
            }

            /**
             * <p>The billing method of the component.</p>
             * 
             * <strong>example:</strong>
             * <p>postPaid</p>
             */
            public Builder payType(String payType) {
                this.payType = payType;
                return this;
            }

            /**
             * <p>The list of pods for the component.</p>
             */
            public Builder podsList(java.util.List<PodsList> podsList) {
                this.podsList = podsList;
                return this;
            }

            /**
             * <p>The number of replicas.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder replica(Integer replica) {
                this.replica = replica;
                return this;
            }

            /**
             * <p>The component type.</p>
             * 
             * <strong>example:</strong>
             * <p>data</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Components build() {
                return new Components(this);
            } 

        } 

    }
    /**
     * 
     * {@link InstanceDetail} extends {@link TeaModel}
     *
     * <p>InstanceDetail</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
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

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>k1</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link InstanceDetail} extends {@link TeaModel}
     *
     * <p>InstanceDetail</p>
     */
    public static class VSwitchIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("vswId")
        private String vswId;

        @com.aliyun.core.annotation.NameInMap("zoneId")
        private String zoneId;

        private VSwitchIds(Builder builder) {
            this.vswId = builder.vswId;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VSwitchIds create() {
            return builder().build();
        }

        /**
         * @return vswId
         */
        public String getVswId() {
            return this.vswId;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String vswId; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(VSwitchIds model) {
                this.vswId = model.vswId;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The vSwitch IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-xxx</p>
             */
            public Builder vswId(String vswId) {
                this.vswId = vswId;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-i</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public VSwitchIds build() {
                return new VSwitchIds(this);
            } 

        } 

    }
}
