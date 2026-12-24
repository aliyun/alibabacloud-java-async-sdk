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
 * {@link DescribeLangfuseInstanceAttributeResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeLangfuseInstanceAttributeResponseBody</p>
 */
public class DescribeLangfuseInstanceAttributeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeLangfuseInstanceAttributeResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeLangfuseInstanceAttributeResponseBody create() {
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

        private Builder(DescribeLangfuseInstanceAttributeResponseBody model) {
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

        public DescribeLangfuseInstanceAttributeResponseBody build() {
            return new DescribeLangfuseInstanceAttributeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeLangfuseInstanceAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeLangfuseInstanceAttributeResponseBody</p>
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
             * <p>The vSwitch ID.</p>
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
     * {@link DescribeLangfuseInstanceAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeLangfuseInstanceAttributeResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AiGatewayInstanceName")
        private String aiGatewayInstanceName;

        @com.aliyun.core.annotation.NameInMap("ChargeType")
        private String chargeType;

        @com.aliyun.core.annotation.NameInMap("ClickhouseDatabase")
        private String clickhouseDatabase;

        @com.aliyun.core.annotation.NameInMap("ClickhouseInstanceId")
        private String clickhouseInstanceId;

        @com.aliyun.core.annotation.NameInMap("ClickhouseInstanceType")
        private String clickhouseInstanceType;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("DBInstanceId")
        private String DBInstanceId;

        @com.aliyun.core.annotation.NameInMap("DeploySchema")
        private String deploySchema;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisableSignup")
        private Boolean disableSignup;

        @com.aliyun.core.annotation.NameInMap("DisableUsernamePassword")
        private Boolean disableUsernamePassword;

        @com.aliyun.core.annotation.NameInMap("Engine")
        private String engine;

        @com.aliyun.core.annotation.NameInMap("EngineVersion")
        private String engineVersion;

        @com.aliyun.core.annotation.NameInMap("ExpireTime")
        private String expireTime;

        @com.aliyun.core.annotation.NameInMap("InstanceClass")
        private String instanceClass;

        @com.aliyun.core.annotation.NameInMap("LatestEngineMinorVersion")
        private String latestEngineMinorVersion;

        @com.aliyun.core.annotation.NameInMap("LockMode")
        private String lockMode;

        @com.aliyun.core.annotation.NameInMap("LockReason")
        private String lockReason;

        @com.aliyun.core.annotation.NameInMap("LoginEndpointType")
        private String loginEndpointType;

        @com.aliyun.core.annotation.NameInMap("MaintainEndTime")
        private String maintainEndTime;

        @com.aliyun.core.annotation.NameInMap("MaintainStartTime")
        private String maintainStartTime;

        @com.aliyun.core.annotation.NameInMap("MultiZones")
        private java.util.List<MultiZones> multiZones;

        @com.aliyun.core.annotation.NameInMap("NodeCount")
        private Long nodeCount;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpgradeSwitchTime")
        private String upgradeSwitchTime;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private Data(Builder builder) {
            this.aiGatewayInstanceName = builder.aiGatewayInstanceName;
            this.chargeType = builder.chargeType;
            this.clickhouseDatabase = builder.clickhouseDatabase;
            this.clickhouseInstanceId = builder.clickhouseInstanceId;
            this.clickhouseInstanceType = builder.clickhouseInstanceType;
            this.createTime = builder.createTime;
            this.DBInstanceId = builder.DBInstanceId;
            this.deploySchema = builder.deploySchema;
            this.description = builder.description;
            this.disableSignup = builder.disableSignup;
            this.disableUsernamePassword = builder.disableUsernamePassword;
            this.engine = builder.engine;
            this.engineVersion = builder.engineVersion;
            this.expireTime = builder.expireTime;
            this.instanceClass = builder.instanceClass;
            this.latestEngineMinorVersion = builder.latestEngineMinorVersion;
            this.lockMode = builder.lockMode;
            this.lockReason = builder.lockReason;
            this.loginEndpointType = builder.loginEndpointType;
            this.maintainEndTime = builder.maintainEndTime;
            this.maintainStartTime = builder.maintainStartTime;
            this.multiZones = builder.multiZones;
            this.nodeCount = builder.nodeCount;
            this.regionId = builder.regionId;
            this.resourceGroupId = builder.resourceGroupId;
            this.status = builder.status;
            this.upgradeSwitchTime = builder.upgradeSwitchTime;
            this.vSwitchId = builder.vSwitchId;
            this.vpcId = builder.vpcId;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return aiGatewayInstanceName
         */
        public String getAiGatewayInstanceName() {
            return this.aiGatewayInstanceName;
        }

        /**
         * @return chargeType
         */
        public String getChargeType() {
            return this.chargeType;
        }

        /**
         * @return clickhouseDatabase
         */
        public String getClickhouseDatabase() {
            return this.clickhouseDatabase;
        }

        /**
         * @return clickhouseInstanceId
         */
        public String getClickhouseInstanceId() {
            return this.clickhouseInstanceId;
        }

        /**
         * @return clickhouseInstanceType
         */
        public String getClickhouseInstanceType() {
            return this.clickhouseInstanceType;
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
         * @return disableSignup
         */
        public Boolean getDisableSignup() {
            return this.disableSignup;
        }

        /**
         * @return disableUsernamePassword
         */
        public Boolean getDisableUsernamePassword() {
            return this.disableUsernamePassword;
        }

        /**
         * @return engine
         */
        public String getEngine() {
            return this.engine;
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
         * @return instanceClass
         */
        public String getInstanceClass() {
            return this.instanceClass;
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
         * @return loginEndpointType
         */
        public String getLoginEndpointType() {
            return this.loginEndpointType;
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
        public Long getNodeCount() {
            return this.nodeCount;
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
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return upgradeSwitchTime
         */
        public String getUpgradeSwitchTime() {
            return this.upgradeSwitchTime;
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
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String aiGatewayInstanceName; 
            private String chargeType; 
            private String clickhouseDatabase; 
            private String clickhouseInstanceId; 
            private String clickhouseInstanceType; 
            private String createTime; 
            private String DBInstanceId; 
            private String deploySchema; 
            private String description; 
            private Boolean disableSignup; 
            private Boolean disableUsernamePassword; 
            private String engine; 
            private String engineVersion; 
            private String expireTime; 
            private String instanceClass; 
            private String latestEngineMinorVersion; 
            private String lockMode; 
            private String lockReason; 
            private String loginEndpointType; 
            private String maintainEndTime; 
            private String maintainStartTime; 
            private java.util.List<MultiZones> multiZones; 
            private Long nodeCount; 
            private String regionId; 
            private String resourceGroupId; 
            private String status; 
            private String upgradeSwitchTime; 
            private String vSwitchId; 
            private String vpcId; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.aiGatewayInstanceName = model.aiGatewayInstanceName;
                this.chargeType = model.chargeType;
                this.clickhouseDatabase = model.clickhouseDatabase;
                this.clickhouseInstanceId = model.clickhouseInstanceId;
                this.clickhouseInstanceType = model.clickhouseInstanceType;
                this.createTime = model.createTime;
                this.DBInstanceId = model.DBInstanceId;
                this.deploySchema = model.deploySchema;
                this.description = model.description;
                this.disableSignup = model.disableSignup;
                this.disableUsernamePassword = model.disableUsernamePassword;
                this.engine = model.engine;
                this.engineVersion = model.engineVersion;
                this.expireTime = model.expireTime;
                this.instanceClass = model.instanceClass;
                this.latestEngineMinorVersion = model.latestEngineMinorVersion;
                this.lockMode = model.lockMode;
                this.lockReason = model.lockReason;
                this.loginEndpointType = model.loginEndpointType;
                this.maintainEndTime = model.maintainEndTime;
                this.maintainStartTime = model.maintainStartTime;
                this.multiZones = model.multiZones;
                this.nodeCount = model.nodeCount;
                this.regionId = model.regionId;
                this.resourceGroupId = model.resourceGroupId;
                this.status = model.status;
                this.upgradeSwitchTime = model.upgradeSwitchTime;
                this.vSwitchId = model.vSwitchId;
                this.vpcId = model.vpcId;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The name of the associated AI gateway instance. The format is cgw- followed by 16 hexadecimal characters. If no AI gateway is associated, an empty value is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>cgw-3f7a1c9e2b4d6058</p>
             */
            public Builder aiGatewayInstanceName(String aiGatewayInstanceName) {
                this.aiGatewayInstanceName = aiGatewayInstanceName;
                return this;
            }

            /**
             * <p>The billing method.</p>
             * 
             * <strong>example:</strong>
             * <p>POSTPAY</p>
             */
            public Builder chargeType(String chargeType) {
                this.chargeType = chargeType;
                return this;
            }

            /**
             * <p>The name of the ApsaraDB for ClickHouse database used by Langfuse.</p>
             * 
             * <strong>example:</strong>
             * <p>langfuse</p>
             */
            public Builder clickhouseDatabase(String clickhouseDatabase) {
                this.clickhouseDatabase = clickhouseDatabase;
                return this;
            }

            /**
             * <p>The ID of the ApsaraDB for ClickHouse instance used by the Langfuse instance.</p>
             * 
             * <strong>example:</strong>
             * <p>cc-abcd1234</p>
             */
            public Builder clickhouseInstanceId(String clickhouseInstanceId) {
                this.clickhouseInstanceId = clickhouseInstanceId;
                return this;
            }

            /**
             * <p>The type of the ApsaraDB for ClickHouse instance used by Langfuse, such as Enterprise Edition or Community Edition.</p>
             * 
             * <strong>example:</strong>
             * <p>enterprise</p>
             */
            public Builder clickhouseInstanceType(String clickhouseInstanceType) {
                this.clickhouseInstanceType = clickhouseInstanceType;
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
             * <p>The zone deployment status of the cluster. Valid values:</p>
             * <ul>
             * <li>single_az: The server is deployed to the primary zone specified by ZoneId.</li>
             * <li>multi_az: The server is deployed to multiple zones specified by MultiZones.</li>
             * </ul>
             * <p>The keeper is always deployed to multiple zones specified by MultiZones.</p>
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
             * <p>Cluster test</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Specifies whether registration through the Langfuse UI is disabled. Valid values:</p>
             * <ul>
             * <li>true: Registration is disabled.</li>
             * <li>false: Registration is allowed.
             * If this parameter is not specified, false is returned.</li>
             * </ul>
             */
            public Builder disableSignup(Boolean disableSignup) {
                this.disableSignup = disableSignup;
                return this;
            }

            /**
             * <p>Specifies whether logon with a username and password is disabled. Valid values:</p>
             * <ul>
             * <li>true: Logon with a username and password is disabled.</li>
             * <li>false: Logon with a username and password is allowed.
             * If this parameter is not specified, false is returned. After logon with a username and password is disabled, users can only log on through SSO.</li>
             * </ul>
             */
            public Builder disableUsernamePassword(Boolean disableUsernamePassword) {
                this.disableUsernamePassword = disableUsernamePassword;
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
             * <p>The DPI engine version.</p>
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
             * <p>For pay-as-you-go clusters, no expiration time is available and an empty value is returned.</p>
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
             * <p>The instance class. Valid values:</p>
             * <ul>
             * <li>enterprise: Enterprise Edition.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enterprise</p>
             */
            public Builder instanceClass(String instanceClass) {
                this.instanceClass = instanceClass;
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
             * <p>The reason why the cluster is locked.</p>
             * 
             * <strong>example:</strong>
             * <p>nolock</p>
             */
            public Builder lockReason(String lockReason) {
                this.lockReason = lockReason;
                return this;
            }

            /**
             * <p>The type of the logon access endpoint, which determines whether the public endpoint or the VPC internal endpoint is used as the base URL for SSO callbacks. Valid values:</p>
             * <ul>
             * <li>public: The public endpoint.</li>
             * <li>vpc: The VPC internal endpoint.
             * If this parameter is not specified, public is returned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>public</p>
             */
            public Builder loginEndpointType(String loginEndpointType) {
                this.loginEndpointType = loginEndpointType;
                return this;
            }

            /**
             * <p>The end time of the maintenance window.</p>
             * 
             * <strong>example:</strong>
             * <p>12:00Z</p>
             */
            public Builder maintainEndTime(String maintainEndTime) {
                this.maintainEndTime = maintainEndTime;
                return this;
            }

            /**
             * <p>The start time of the maintenance window.</p>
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
            public Builder nodeCount(Long nodeCount) {
                this.nodeCount = nodeCount;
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
             * <p>The scheduled switchover time for the upgrade last requested by calling UpgradeLangfuseMinorVersion. Format: yyyy-MM-ddTHH:mm:ssZ (UTC). If no upgrade is scheduled, an empty value is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-10T05:00:00Z</p>
             */
            public Builder upgradeSwitchTime(String upgradeSwitchTime) {
                this.upgradeSwitchTime = upgradeSwitchTime;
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
             * <p>The ID of the virtual private cloud (VPC).</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-wz9duj8xd6r1gzhsg*****</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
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
