// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.clickhouse20230522.models;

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
 * {@link DescribeDBInstanceAttributeResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDBInstanceAttributeResponseBody</p>
 */
public class DescribeDBInstanceAttributeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeDBInstanceAttributeResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDBInstanceAttributeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeDBInstanceAttributeResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>2FED790E-FB61-4721-8C1C-07C627FA5A19</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeDBInstanceAttributeResponseBody build() {
            return new DescribeDBInstanceAttributeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDBInstanceAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDBInstanceAttributeResponseBody</p>
     */
    public static class MultiZones extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("VSwitchIds")
        private java.util.List<String> vSwitchIds;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private MultiZones(Builder builder) {
            this.vSwitchIds = builder.vSwitchIds;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MultiZones create() {
            return builder().build();
        }

        /**
         * @return vSwitchIds
         */
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private java.util.List<String> vSwitchIds; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(MultiZones model) {
                this.vSwitchIds = model.vSwitchIds;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The array of vSwitch IDs.</p>
             */
            public Builder vSwitchIds(java.util.List<String> vSwitchIds) {
                this.vSwitchIds = vSwitchIds;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-h</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public MultiZones build() {
                return new MultiZones(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDBInstanceAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDBInstanceAttributeResponseBody</p>
     */
    public static class Nodes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("NodeStatus")
        private String nodeStatus;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private Nodes(Builder builder) {
            this.nodeStatus = builder.nodeStatus;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Nodes create() {
            return builder().build();
        }

        /**
         * @return nodeStatus
         */
        public String getNodeStatus() {
            return this.nodeStatus;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String nodeStatus; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Nodes model) {
                this.nodeStatus = model.nodeStatus;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The running status of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder nodeStatus(String nodeStatus) {
                this.nodeStatus = nodeStatus;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-h</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Nodes build() {
                return new Nodes(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDBInstanceAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDBInstanceAttributeResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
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
             * <p>id</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>ck</p>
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
     * {@link DescribeDBInstanceAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDBInstanceAttributeResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AliUid")
        private Long aliUid;

        @com.aliyun.core.annotation.NameInMap("Bid")
        private String bid;

        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("ChargeType")
        private String chargeType;

        @com.aliyun.core.annotation.NameInMap("ClickObserveServiceStatus")
        private String clickObserveServiceStatus;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("DBInstanceId")
        private String DBInstanceId;

        @com.aliyun.core.annotation.NameInMap("DeletionProtection")
        private Boolean deletionProtection;

        @com.aliyun.core.annotation.NameInMap("DeploySchema")
        private String deploySchema;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisabledPorts")
        private String disabledPorts;

        @com.aliyun.core.annotation.NameInMap("Engine")
        private String engine;

        @com.aliyun.core.annotation.NameInMap("EngineMinorVersion")
        private String engineMinorVersion;

        @com.aliyun.core.annotation.NameInMap("EngineVersion")
        private String engineVersion;

        @com.aliyun.core.annotation.NameInMap("ExpireTime")
        private String expireTime;

        @com.aliyun.core.annotation.NameInMap("LangfuseInstanceIds")
        private java.util.List<String> langfuseInstanceIds;

        @com.aliyun.core.annotation.NameInMap("LatestEngineMinorVersion")
        private String latestEngineMinorVersion;

        @com.aliyun.core.annotation.NameInMap("LockMode")
        private String lockMode;

        @com.aliyun.core.annotation.NameInMap("LockReason")
        private String lockReason;

        @com.aliyun.core.annotation.NameInMap("MaintainEndTime")
        private String maintainEndTime;

        @com.aliyun.core.annotation.NameInMap("MaintainStartTime")
        private String maintainStartTime;

        @com.aliyun.core.annotation.NameInMap("MultiZones")
        private java.util.List<MultiZones> multiZones;

        @com.aliyun.core.annotation.NameInMap("NodeCount")
        private String nodeCount;

        @com.aliyun.core.annotation.NameInMap("NodeScaleMax")
        private String nodeScaleMax;

        @com.aliyun.core.annotation.NameInMap("NodeScaleMin")
        private String nodeScaleMin;

        @com.aliyun.core.annotation.NameInMap("Nodes")
        private java.util.List<Nodes> nodes;

        @com.aliyun.core.annotation.NameInMap("ObjectStoreSize")
        private String objectStoreSize;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("ScaleMax")
        private Integer scaleMax;

        @com.aliyun.core.annotation.NameInMap("ScaleMin")
        private Integer scaleMin;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("StorageQuota")
        private String storageQuota;

        @com.aliyun.core.annotation.NameInMap("StorageSize")
        private Integer storageSize;

        @com.aliyun.core.annotation.NameInMap("StorageType")
        private String storageType;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<Tags> tags;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("WebUISnatStatus")
        private String webUISnatStatus;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private Data(Builder builder) {
            this.aliUid = builder.aliUid;
            this.bid = builder.bid;
            this.category = builder.category;
            this.chargeType = builder.chargeType;
            this.clickObserveServiceStatus = builder.clickObserveServiceStatus;
            this.createTime = builder.createTime;
            this.DBInstanceId = builder.DBInstanceId;
            this.deletionProtection = builder.deletionProtection;
            this.deploySchema = builder.deploySchema;
            this.description = builder.description;
            this.disabledPorts = builder.disabledPorts;
            this.engine = builder.engine;
            this.engineMinorVersion = builder.engineMinorVersion;
            this.engineVersion = builder.engineVersion;
            this.expireTime = builder.expireTime;
            this.langfuseInstanceIds = builder.langfuseInstanceIds;
            this.latestEngineMinorVersion = builder.latestEngineMinorVersion;
            this.lockMode = builder.lockMode;
            this.lockReason = builder.lockReason;
            this.maintainEndTime = builder.maintainEndTime;
            this.maintainStartTime = builder.maintainStartTime;
            this.multiZones = builder.multiZones;
            this.nodeCount = builder.nodeCount;
            this.nodeScaleMax = builder.nodeScaleMax;
            this.nodeScaleMin = builder.nodeScaleMin;
            this.nodes = builder.nodes;
            this.objectStoreSize = builder.objectStoreSize;
            this.regionId = builder.regionId;
            this.resourceGroupId = builder.resourceGroupId;
            this.scaleMax = builder.scaleMax;
            this.scaleMin = builder.scaleMin;
            this.status = builder.status;
            this.storageQuota = builder.storageQuota;
            this.storageSize = builder.storageSize;
            this.storageType = builder.storageType;
            this.tags = builder.tags;
            this.vSwitchId = builder.vSwitchId;
            this.vpcId = builder.vpcId;
            this.webUISnatStatus = builder.webUISnatStatus;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return aliUid
         */
        public Long getAliUid() {
            return this.aliUid;
        }

        /**
         * @return bid
         */
        public String getBid() {
            return this.bid;
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return chargeType
         */
        public String getChargeType() {
            return this.chargeType;
        }

        /**
         * @return clickObserveServiceStatus
         */
        public String getClickObserveServiceStatus() {
            return this.clickObserveServiceStatus;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return DBInstanceId
         */
        public String getDBInstanceId() {
            return this.DBInstanceId;
        }

        /**
         * @return deletionProtection
         */
        public Boolean getDeletionProtection() {
            return this.deletionProtection;
        }

        /**
         * @return deploySchema
         */
        public String getDeploySchema() {
            return this.deploySchema;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return disabledPorts
         */
        public String getDisabledPorts() {
            return this.disabledPorts;
        }

        /**
         * @return engine
         */
        public String getEngine() {
            return this.engine;
        }

        /**
         * @return engineMinorVersion
         */
        public String getEngineMinorVersion() {
            return this.engineMinorVersion;
        }

        /**
         * @return engineVersion
         */
        public String getEngineVersion() {
            return this.engineVersion;
        }

        /**
         * @return expireTime
         */
        public String getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return langfuseInstanceIds
         */
        public java.util.List<String> getLangfuseInstanceIds() {
            return this.langfuseInstanceIds;
        }

        /**
         * @return latestEngineMinorVersion
         */
        public String getLatestEngineMinorVersion() {
            return this.latestEngineMinorVersion;
        }

        /**
         * @return lockMode
         */
        public String getLockMode() {
            return this.lockMode;
        }

        /**
         * @return lockReason
         */
        public String getLockReason() {
            return this.lockReason;
        }

        /**
         * @return maintainEndTime
         */
        public String getMaintainEndTime() {
            return this.maintainEndTime;
        }

        /**
         * @return maintainStartTime
         */
        public String getMaintainStartTime() {
            return this.maintainStartTime;
        }

        /**
         * @return multiZones
         */
        public java.util.List<MultiZones> getMultiZones() {
            return this.multiZones;
        }

        /**
         * @return nodeCount
         */
        public String getNodeCount() {
            return this.nodeCount;
        }

        /**
         * @return nodeScaleMax
         */
        public String getNodeScaleMax() {
            return this.nodeScaleMax;
        }

        /**
         * @return nodeScaleMin
         */
        public String getNodeScaleMin() {
            return this.nodeScaleMin;
        }

        /**
         * @return nodes
         */
        public java.util.List<Nodes> getNodes() {
            return this.nodes;
        }

        /**
         * @return objectStoreSize
         */
        public String getObjectStoreSize() {
            return this.objectStoreSize;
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
         * @return scaleMax
         */
        public Integer getScaleMax() {
            return this.scaleMax;
        }

        /**
         * @return scaleMin
         */
        public Integer getScaleMin() {
            return this.scaleMin;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return storageQuota
         */
        public String getStorageQuota() {
            return this.storageQuota;
        }

        /**
         * @return storageSize
         */
        public Integer getStorageSize() {
            return this.storageSize;
        }

        /**
         * @return storageType
         */
        public String getStorageType() {
            return this.storageType;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        /**
         * @return webUISnatStatus
         */
        public String getWebUISnatStatus() {
            return this.webUISnatStatus;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private Long aliUid; 
            private String bid; 
            private String category; 
            private String chargeType; 
            private String clickObserveServiceStatus; 
            private String createTime; 
            private String DBInstanceId; 
            private Boolean deletionProtection; 
            private String deploySchema; 
            private String description; 
            private String disabledPorts; 
            private String engine; 
            private String engineMinorVersion; 
            private String engineVersion; 
            private String expireTime; 
            private java.util.List<String> langfuseInstanceIds; 
            private String latestEngineMinorVersion; 
            private String lockMode; 
            private String lockReason; 
            private String maintainEndTime; 
            private String maintainStartTime; 
            private java.util.List<MultiZones> multiZones; 
            private String nodeCount; 
            private String nodeScaleMax; 
            private String nodeScaleMin; 
            private java.util.List<Nodes> nodes; 
            private String objectStoreSize; 
            private String regionId; 
            private String resourceGroupId; 
            private Integer scaleMax; 
            private Integer scaleMin; 
            private String status; 
            private String storageQuota; 
            private Integer storageSize; 
            private String storageType; 
            private java.util.List<Tags> tags; 
            private String vSwitchId; 
            private String vpcId; 
            private String webUISnatStatus; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.aliUid = model.aliUid;
                this.bid = model.bid;
                this.category = model.category;
                this.chargeType = model.chargeType;
                this.clickObserveServiceStatus = model.clickObserveServiceStatus;
                this.createTime = model.createTime;
                this.DBInstanceId = model.DBInstanceId;
                this.deletionProtection = model.deletionProtection;
                this.deploySchema = model.deploySchema;
                this.description = model.description;
                this.disabledPorts = model.disabledPorts;
                this.engine = model.engine;
                this.engineMinorVersion = model.engineMinorVersion;
                this.engineVersion = model.engineVersion;
                this.expireTime = model.expireTime;
                this.langfuseInstanceIds = model.langfuseInstanceIds;
                this.latestEngineMinorVersion = model.latestEngineMinorVersion;
                this.lockMode = model.lockMode;
                this.lockReason = model.lockReason;
                this.maintainEndTime = model.maintainEndTime;
                this.maintainStartTime = model.maintainStartTime;
                this.multiZones = model.multiZones;
                this.nodeCount = model.nodeCount;
                this.nodeScaleMax = model.nodeScaleMax;
                this.nodeScaleMin = model.nodeScaleMin;
                this.nodes = model.nodes;
                this.objectStoreSize = model.objectStoreSize;
                this.regionId = model.regionId;
                this.resourceGroupId = model.resourceGroupId;
                this.scaleMax = model.scaleMax;
                this.scaleMin = model.scaleMin;
                this.status = model.status;
                this.storageQuota = model.storageQuota;
                this.storageSize = model.storageSize;
                this.storageType = model.storageType;
                this.tags = model.tags;
                this.vSwitchId = model.vSwitchId;
                this.vpcId = model.vpcId;
                this.webUISnatStatus = model.webUISnatStatus;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The Alibaba Cloud account ID.</p>
             * 
             * <strong>example:</strong>
             * <p>140692647406****</p>
             */
            public Builder aliUid(Long aliUid) {
                this.aliUid = aliUid;
                return this;
            }

            /**
             * <p>The channel ID.</p>
             * 
             * <strong>example:</strong>
             * <p>PD39050615820269****</p>
             */
            public Builder bid(String bid) {
                this.bid = bid;
                return this;
            }

            /**
             * <p>The category. Valid values:</p>
             * <ul>
             * <li>enterprise: Enterprise Edition.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enterprise</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The billing method. Enterprise Edition clusters only support the pay-as-you-go billing method.</p>
             * 
             * <strong>example:</strong>
             * <p>POSTPAY</p>
             */
            public Builder chargeType(String chargeType) {
                this.chargeType = chargeType;
                return this;
            }

            /**
             * <p>The status of the ClickObserve service.</p>
             * 
             * <strong>example:</strong>
             * <p>activation</p>
             */
            public Builder clickObserveServiceStatus(String clickObserveServiceStatus) {
                this.clickObserveServiceStatus = clickObserveServiceStatus;
                return this;
            }

            /**
             * <p>The creation time of the cluster. Format: yyyy-MM-ddTHH:mm:ssZ.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-09-14T08:14:48Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The cluster ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cc-bp100p4q1g9z3****</p>
             */
            public Builder DBInstanceId(String DBInstanceId) {
                this.DBInstanceId = DBInstanceId;
                return this;
            }

            /**
             * <p>Indicates whether release protection is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder deletionProtection(Boolean deletionProtection) {
                this.deletionProtection = deletionProtection;
                return this;
            }

            /**
             * <p>The zone deployment mode of the cluster. Valid values:</p>
             * <ul>
             * <li>single_az: Servers are deployed in the primary zone specified by ZoneId.</li>
             * <li>multi_az: Servers are deployed in multiple zones specified by MultiZones.</li>
             * </ul>
             * <p>Keepers are always deployed in multiple zones specified by MultiZones.</p>
             * 
             * <strong>example:</strong>
             * <p>single_az</p>
             */
            public Builder deploySchema(String deploySchema) {
                this.deploySchema = deploySchema;
                return this;
            }

            /**
             * <p>The cluster description.</p>
             * 
             * <strong>example:</strong>
             * <p>cluster test</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The disabled database ports. Separate multiple ports with commas (,).</p>
             * 
             * <strong>example:</strong>
             * <p>9001,8123</p>
             */
            public Builder disabledPorts(String disabledPorts) {
                this.disabledPorts = disabledPorts;
                return this;
            }

            /**
             * <p>The engine type.</p>
             * 
             * <strong>example:</strong>
             * <p>clickhouse</p>
             */
            public Builder engine(String engine) {
                this.engine = engine;
                return this;
            }

            /**
             * <p>The minor engine version of the cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>23.8.1.41495_6</p>
             */
            public Builder engineMinorVersion(String engineMinorVersion) {
                this.engineMinorVersion = engineMinorVersion;
                return this;
            }

            /**
             * <p>The database engine version.</p>
             * 
             * <strong>example:</strong>
             * <p>23.8</p>
             */
            public Builder engineVersion(String engineVersion) {
                this.engineVersion = engineVersion;
                return this;
            }

            /**
             * <p>The expiration time of the cluster. Format: yyyy-MM-ddTHH:mm:ssZ.</p>
             * <blockquote>
             * <p>This parameter is empty for pay-as-you-go clusters because they do not expire.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>2024-04-17T08:14:48Z</p>
             */
            public Builder expireTime(String expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The list of Langfuse instance IDs.</p>
             */
            public Builder langfuseInstanceIds(java.util.List<String> langfuseInstanceIds) {
                this.langfuseInstanceIds = langfuseInstanceIds;
                return this;
            }

            /**
             * <p>The latest minor engine version.</p>
             * 
             * <strong>example:</strong>
             * <p>23.8.1.41495_6</p>
             */
            public Builder latestEngineMinorVersion(String latestEngineMinorVersion) {
                this.latestEngineMinorVersion = latestEngineMinorVersion;
                return this;
            }

            /**
             * <p>The lock mode of the cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder lockMode(String lockMode) {
                this.lockMode = lockMode;
                return this;
            }

            /**
             * <p>The lock reason.</p>
             * 
             * <strong>example:</strong>
             * <p>nolock</p>
             */
            public Builder lockReason(String lockReason) {
                this.lockReason = lockReason;
                return this;
            }

            /**
             * <p>The end time of the maintenance window. Format: HH:mmZ. Z represents UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>12:00Z</p>
             */
            public Builder maintainEndTime(String maintainEndTime) {
                this.maintainEndTime = maintainEndTime;
                return this;
            }

            /**
             * <p>The start time of the maintenance window. Format: HH:mmZ. Z represents UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>11:00Z</p>
             */
            public Builder maintainStartTime(String maintainStartTime) {
                this.maintainStartTime = maintainStartTime;
                return this;
            }

            /**
             * <p>The multi-zone information.</p>
             */
            public Builder multiZones(java.util.List<MultiZones> multiZones) {
                this.multiZones = multiZones;
                return this;
            }

            /**
             * <p>The number of nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder nodeCount(String nodeCount) {
                this.nodeCount = nodeCount;
                return this;
            }

            /**
             * <p>The maximum scaling limit for serverless nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>32</p>
             */
            public Builder nodeScaleMax(String nodeScaleMax) {
                this.nodeScaleMax = nodeScaleMax;
                return this;
            }

            /**
             * <p>The minimum scaling limit for serverless nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder nodeScaleMin(String nodeScaleMin) {
                this.nodeScaleMin = nodeScaleMin;
                return this;
            }

            /**
             * <p>The node information.</p>
             */
            public Builder nodes(java.util.List<Nodes> nodes) {
                this.nodes = nodes;
                return this;
            }

            /**
             * <p>The object storage size.</p>
             * 
             * <strong>example:</strong>
             * <p>13</p>
             */
            public Builder objectStoreSize(String objectStoreSize) {
                this.objectStoreSize = objectStoreSize;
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
             * <p>The resource group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-acfmzygvt54****</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The maximum elastic scaling value for the serverless cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>32</p>
             */
            public Builder scaleMax(Integer scaleMax) {
                this.scaleMax = scaleMax;
                return this;
            }

            /**
             * <p>The minimum elastic scaling value for the serverless cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder scaleMin(Integer scaleMin) {
                this.scaleMin = scaleMin;
                return this;
            }

            /**
             * <p>The instance status.</p>
             * 
             * <strong>example:</strong>
             * <p>ACTIVATION</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The storage quota in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder storageQuota(String storageQuota) {
                this.storageQuota = storageQuota;
                return this;
            }

            /**
             * <p>The storage space size. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder storageSize(Integer storageSize) {
                this.storageSize = storageSize;
                return this;
            }

            /**
             * <p>The storage type.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder storageType(String storageType) {
                this.storageType = storageType;
                return this;
            }

            /**
             * <p>The tag information.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-uf67ij56zm9x4uc6hmilg</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-wz9duj8xd6r1gzhsg*****</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * <p>The public network Source Network Address Translation (SNAT) status of the WebUI service.</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder webUISnatStatus(String webUISnatStatus) {
                this.webUISnatStatus = webUISnatStatus;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-h</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
