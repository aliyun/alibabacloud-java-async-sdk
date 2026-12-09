// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeProtectionEntitiesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeProtectionEntitiesResponseBody</p>
 */
public class DescribeProtectionEntitiesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("ProtectionEntities")
    private ProtectionEntities protectionEntities;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeProtectionEntitiesResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.protectionEntities = builder.protectionEntities;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProtectionEntitiesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return protectionEntities
     */
    public ProtectionEntities getProtectionEntities() {
        return this.protectionEntities;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private ProtectionEntities protectionEntities; 
        private String requestId; 
        private Boolean success; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeProtectionEntitiesResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.protectionEntities = model.protectionEntities;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The error code or status code corresponding to the event. For ALARM events, this is the HDR business error code. For other event types, this field may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>hdr.replicaGroup.ReplicaGroupInInvalidStatus</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned message. The value is successful if the call succeeds, or an error description if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The current page number for paging in the paged query. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The paging Settings for the number of entries per page in the paged query. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The protection instances.</p>
         */
        public Builder protectionEntities(ProtectionEntities protectionEntities) {
            this.protectionEntities = protectionEntities;
            return this;
        }

        /**
         * <p>The request ID. This ID is generated and passed through by the POP gateway for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful. If the value is false, the gateway maps the response to an API error based on the Code and Message fields.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of records that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>21</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeProtectionEntitiesResponseBody build() {
            return new DescribeProtectionEntitiesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeProtectionEntitiesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProtectionEntitiesResponseBody</p>
     */
    public static class CdrExtendDTO extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ProtectionInstanceId")
        private String protectionInstanceId;

        @com.aliyun.core.annotation.NameInMap("RecoveryCpu")
        private Integer recoveryCpu;

        @com.aliyun.core.annotation.NameInMap("RecoveryDiskCategory")
        private String recoveryDiskCategory;

        @com.aliyun.core.annotation.NameInMap("RecoveryEipAddressId")
        private String recoveryEipAddressId;

        @com.aliyun.core.annotation.NameInMap("RecoveryInstanceName")
        private String recoveryInstanceName;

        @com.aliyun.core.annotation.NameInMap("RecoveryInstanceType")
        private String recoveryInstanceType;

        @com.aliyun.core.annotation.NameInMap("RecoveryMemory")
        private Long recoveryMemory;

        @com.aliyun.core.annotation.NameInMap("RecoveryPointId")
        private String recoveryPointId;

        @com.aliyun.core.annotation.NameInMap("RecoveryPointTime")
        private Long recoveryPointTime;

        @com.aliyun.core.annotation.NameInMap("RecoveryPostScriptContent")
        private String recoveryPostScriptContent;

        @com.aliyun.core.annotation.NameInMap("RecoveryPostScriptType")
        private String recoveryPostScriptType;

        @com.aliyun.core.annotation.NameInMap("RecoveryStorageSetId")
        private String recoveryStorageSetId;

        @com.aliyun.core.annotation.NameInMap("RecoveryStorageSetPartitionNumber")
        private Integer recoveryStorageSetPartitionNumber;

        @com.aliyun.core.annotation.NameInMap("ReplicationUseOriginalInstance")
        private Boolean replicationUseOriginalInstance;

        private CdrExtendDTO(Builder builder) {
            this.protectionInstanceId = builder.protectionInstanceId;
            this.recoveryCpu = builder.recoveryCpu;
            this.recoveryDiskCategory = builder.recoveryDiskCategory;
            this.recoveryEipAddressId = builder.recoveryEipAddressId;
            this.recoveryInstanceName = builder.recoveryInstanceName;
            this.recoveryInstanceType = builder.recoveryInstanceType;
            this.recoveryMemory = builder.recoveryMemory;
            this.recoveryPointId = builder.recoveryPointId;
            this.recoveryPointTime = builder.recoveryPointTime;
            this.recoveryPostScriptContent = builder.recoveryPostScriptContent;
            this.recoveryPostScriptType = builder.recoveryPostScriptType;
            this.recoveryStorageSetId = builder.recoveryStorageSetId;
            this.recoveryStorageSetPartitionNumber = builder.recoveryStorageSetPartitionNumber;
            this.replicationUseOriginalInstance = builder.replicationUseOriginalInstance;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CdrExtendDTO create() {
            return builder().build();
        }

        /**
         * @return protectionInstanceId
         */
        public String getProtectionInstanceId() {
            return this.protectionInstanceId;
        }

        /**
         * @return recoveryCpu
         */
        public Integer getRecoveryCpu() {
            return this.recoveryCpu;
        }

        /**
         * @return recoveryDiskCategory
         */
        public String getRecoveryDiskCategory() {
            return this.recoveryDiskCategory;
        }

        /**
         * @return recoveryEipAddressId
         */
        public String getRecoveryEipAddressId() {
            return this.recoveryEipAddressId;
        }

        /**
         * @return recoveryInstanceName
         */
        public String getRecoveryInstanceName() {
            return this.recoveryInstanceName;
        }

        /**
         * @return recoveryInstanceType
         */
        public String getRecoveryInstanceType() {
            return this.recoveryInstanceType;
        }

        /**
         * @return recoveryMemory
         */
        public Long getRecoveryMemory() {
            return this.recoveryMemory;
        }

        /**
         * @return recoveryPointId
         */
        public String getRecoveryPointId() {
            return this.recoveryPointId;
        }

        /**
         * @return recoveryPointTime
         */
        public Long getRecoveryPointTime() {
            return this.recoveryPointTime;
        }

        /**
         * @return recoveryPostScriptContent
         */
        public String getRecoveryPostScriptContent() {
            return this.recoveryPostScriptContent;
        }

        /**
         * @return recoveryPostScriptType
         */
        public String getRecoveryPostScriptType() {
            return this.recoveryPostScriptType;
        }

        /**
         * @return recoveryStorageSetId
         */
        public String getRecoveryStorageSetId() {
            return this.recoveryStorageSetId;
        }

        /**
         * @return recoveryStorageSetPartitionNumber
         */
        public Integer getRecoveryStorageSetPartitionNumber() {
            return this.recoveryStorageSetPartitionNumber;
        }

        /**
         * @return replicationUseOriginalInstance
         */
        public Boolean getReplicationUseOriginalInstance() {
            return this.replicationUseOriginalInstance;
        }

        public static final class Builder {
            private String protectionInstanceId; 
            private Integer recoveryCpu; 
            private String recoveryDiskCategory; 
            private String recoveryEipAddressId; 
            private String recoveryInstanceName; 
            private String recoveryInstanceType; 
            private Long recoveryMemory; 
            private String recoveryPointId; 
            private Long recoveryPointTime; 
            private String recoveryPostScriptContent; 
            private String recoveryPostScriptType; 
            private String recoveryStorageSetId; 
            private Integer recoveryStorageSetPartitionNumber; 
            private Boolean replicationUseOriginalInstance; 

            private Builder() {
            } 

            private Builder(CdrExtendDTO model) {
                this.protectionInstanceId = model.protectionInstanceId;
                this.recoveryCpu = model.recoveryCpu;
                this.recoveryDiskCategory = model.recoveryDiskCategory;
                this.recoveryEipAddressId = model.recoveryEipAddressId;
                this.recoveryInstanceName = model.recoveryInstanceName;
                this.recoveryInstanceType = model.recoveryInstanceType;
                this.recoveryMemory = model.recoveryMemory;
                this.recoveryPointId = model.recoveryPointId;
                this.recoveryPointTime = model.recoveryPointTime;
                this.recoveryPostScriptContent = model.recoveryPostScriptContent;
                this.recoveryPostScriptType = model.recoveryPostScriptType;
                this.recoveryStorageSetId = model.recoveryStorageSetId;
                this.recoveryStorageSetPartitionNumber = model.recoveryStorageSetPartitionNumber;
                this.replicationUseOriginalInstance = model.replicationUseOriginalInstance;
            } 

            /**
             * <p>The protection instance ID used to filter the results. If this parameter is specified and no results are found, the ProtectionInstanceNotExist error code is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>pi-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder protectionInstanceId(String protectionInstanceId) {
                this.protectionInstanceId = protectionInstanceId;
                return this;
            }

            /**
             * <p>The number of vCPUs of the ECS instance at the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder recoveryCpu(Integer recoveryCpu) {
                this.recoveryCpu = recoveryCpu;
                return this;
            }

            /**
             * <p>The cloud disk category of the ECS instance at the disaster recovery site. Valid values: cloud, cloud_efficiency, cloud_ssd, cloud_pperf, cloud_sperf, cloud_essd, local_ssd_pro, local_hdd_pro, ephemeral, and ephemeral_ssd.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud_essd</p>
             */
            public Builder recoveryDiskCategory(String recoveryDiskCategory) {
                this.recoveryDiskCategory = recoveryDiskCategory;
                return this;
            }

            /**
             * <p>The elastic IP address (EIP) instance ID attached to the ECS instance at the disaster recovery site. This field is empty if no EIP is specified.</p>
             * 
             * <strong>example:</strong>
             * <p>eip-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder recoveryEipAddressId(String recoveryEipAddressId) {
                this.recoveryEipAddressId = recoveryEipAddressId;
                return this;
            }

            /**
             * <p>The name of the ECS instance at the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>iZ0007l1j3pd3vpljjZ</p>
             */
            public Builder recoveryInstanceName(String recoveryInstanceName) {
                this.recoveryInstanceName = recoveryInstanceName;
                return this;
            }

            /**
             * <p>The instance type of the ECS instance at the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs.c6.large</p>
             */
            public Builder recoveryInstanceType(String recoveryInstanceType) {
                this.recoveryInstanceType = recoveryInstanceType;
                return this;
            }

            /**
             * <p>The memory size of the ECS instance at the disaster recovery site, in MB.</p>
             * 
             * <strong>example:</strong>
             * <p>2048</p>
             */
            public Builder recoveryMemory(Long recoveryMemory) {
                this.recoveryMemory = recoveryMemory;
                return this;
            }

            /**
             * <p>The ID of the recovery point.</p>
             * 
             * <strong>example:</strong>
             * <p>rp-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder recoveryPointId(String recoveryPointId) {
                this.recoveryPointId = recoveryPointId;
                return this;
            }

            /**
             * <p>The time of the recovery point. The value is a UNIX timestamp in seconds (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>1680016800</p>
             */
            public Builder recoveryPointTime(Long recoveryPointTime) {
                this.recoveryPointTime = recoveryPointTime;
                return this;
            }

            /**
             * <p>The content of the script to execute after recovery. This field is empty if the script type is NONE.</p>
             * 
             * <strong>example:</strong>
             * <p>#!/bin/sh
             * echo hello</p>
             */
            public Builder recoveryPostScriptContent(String recoveryPostScriptContent) {
                this.recoveryPostScriptContent = recoveryPostScriptContent;
                return this;
            }

            /**
             * <p>The type of script to execute after the ECS instance at the disaster recovery site is recovered. Valid values:</p>
             * <ul>
             * <li>NONE: No script is executed.</li>
             * <li>BAT: Windows batch script.</li>
             * <li>POWERSHELL: PowerShell script.</li>
             * <li>SHELL: Shell script.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SHELL</p>
             */
            public Builder recoveryPostScriptType(String recoveryPostScriptType) {
                this.recoveryPostScriptType = recoveryPostScriptType;
                return this;
            }

            /**
             * <p>The ID of the storage set at the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>ss-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder recoveryStorageSetId(String recoveryStorageSetId) {
                this.recoveryStorageSetId = recoveryStorageSetId;
                return this;
            }

            /**
             * <p>The number of partitions in the storage set at the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder recoveryStorageSetPartitionNumber(Integer recoveryStorageSetPartitionNumber) {
                this.recoveryStorageSetPartitionNumber = recoveryStorageSetPartitionNumber;
                return this;
            }

            /**
             * <p>Specifies whether to reuse the original ECS instance at the production site for replication. Valid values:</p>
             * <ul>
             * <li>true: Reuses the original instance.</li>
             * <li>false: Creates a new disaster recovery instance.</li>
             * </ul>
             */
            public Builder replicationUseOriginalInstance(Boolean replicationUseOriginalInstance) {
                this.replicationUseOriginalInstance = replicationUseOriginalInstance;
                return this;
            }

            public CdrExtendDTO build() {
                return new CdrExtendDTO(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProtectionEntitiesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProtectionEntitiesResponseBody</p>
     */
    public static class Events extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("EventType")
        private String eventType;

        @com.aliyun.core.annotation.NameInMap("Level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("Param")
        private String param;

        @com.aliyun.core.annotation.NameInMap("RelationId")
        private String relationId;

        private Events(Builder builder) {
            this.code = builder.code;
            this.eventType = builder.eventType;
            this.level = builder.level;
            this.param = builder.param;
            this.relationId = builder.relationId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Events create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return eventType
         */
        public String getEventType() {
            return this.eventType;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return param
         */
        public String getParam() {
            return this.param;
        }

        /**
         * @return relationId
         */
        public String getRelationId() {
            return this.relationId;
        }

        public static final class Builder {
            private String code; 
            private String eventType; 
            private String level; 
            private String param; 
            private String relationId; 

            private Builder() {
            } 

            private Builder(Events model) {
                this.code = model.code;
                this.eventType = model.eventType;
                this.level = model.level;
                this.param = model.param;
                this.relationId = model.relationId;
            } 

            /**
             * <p>The error code or status code corresponding to the event. For ALARM events, this is the HDR business error code. For other event types, this field may be empty.</p>
             * 
             * <strong>example:</strong>
             * <p>hdr.replicaGroup.ReplicaGroupInInvalidStatus</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The event type. Valid values:</p>
             * <ul>
             * <li>ALARM: Alert event.</li>
             * <li>SET_IMAGE_ID: Set recovery image.</li>
             * <li>SET_INSTANCE_TYPE: Set recovery instance type.</li>
             * <li>RECEIVE_META_DATA: Receive instance metadata.</li>
             * <li>SET_USER_AKSK: Set access credentials.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ALARM</p>
             */
            public Builder eventType(String eventType) {
                this.eventType = eventType;
                return this;
            }

            /**
             * <p>The event level. Valid values:</p>
             * <ul>
             * <li>CRITICAL: Critical.</li>
             * <li>WARNING: Warning.</li>
             * <li>INFO: Information.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CRITICAL</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The event detail parameters in JSON string format. The content varies depending on the event type.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder param(String param) {
                this.param = param;
                return this;
            }

            /**
             * <p>The ID of the resource associated with the event. The target resource varies depending on the event type.</p>
             * 
             * <strong>example:</strong>
             * <p>pi-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder relationId(String relationId) {
                this.relationId = relationId;
                return this;
            }

            public Events build() {
                return new Events(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProtectionEntitiesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProtectionEntitiesResponseBody</p>
     */
    public static class FailoverStrategy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        private FailoverStrategy(Builder builder) {
            this.userData = builder.userData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FailoverStrategy create() {
            return builder().build();
        }

        /**
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        public static final class Builder {
            private String userData; 

            private Builder() {
            } 

            private Builder(FailoverStrategy model) {
                this.userData = model.userData;
            } 

            /**
             * <p>The custom user data of the ECS instance at the disaster recovery site, which must be Base64-encoded. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
             * 
             * <strong>example:</strong>
             * <p>ZWNobyBoZWxsbyBlY3Mh</p>
             */
            public Builder userData(String userData) {
                this.userData = userData;
                return this;
            }

            public FailoverStrategy build() {
                return new FailoverStrategy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProtectionEntitiesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProtectionEntitiesResponseBody</p>
     */
    public static class ReplicationStrategy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppConsistencyPolicy")
        private String appConsistencyPolicy;

        @com.aliyun.core.annotation.NameInMap("ConsistentType")
        private String consistentType;

        @com.aliyun.core.annotation.NameInMap("CrashConsistencyPolicy")
        private String crashConsistencyPolicy;

        private ReplicationStrategy(Builder builder) {
            this.appConsistencyPolicy = builder.appConsistencyPolicy;
            this.consistentType = builder.consistentType;
            this.crashConsistencyPolicy = builder.crashConsistencyPolicy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReplicationStrategy create() {
            return builder().build();
        }

        /**
         * @return appConsistencyPolicy
         */
        public String getAppConsistencyPolicy() {
            return this.appConsistencyPolicy;
        }

        /**
         * @return consistentType
         */
        public String getConsistentType() {
            return this.consistentType;
        }

        /**
         * @return crashConsistencyPolicy
         */
        public String getCrashConsistencyPolicy() {
            return this.crashConsistencyPolicy;
        }

        public static final class Builder {
            private String appConsistencyPolicy; 
            private String consistentType; 
            private String crashConsistencyPolicy; 

            private Builder() {
            } 

            private Builder(ReplicationStrategy model) {
                this.appConsistencyPolicy = model.appConsistencyPolicy;
                this.consistentType = model.consistentType;
                this.crashConsistencyPolicy = model.crashConsistencyPolicy;
            } 

            /**
             * <p>The application consistency policy. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
             * 
             * <strong>example:</strong>
             * <p>app</p>
             */
            public Builder appConsistencyPolicy(String appConsistencyPolicy) {
                this.appConsistencyPolicy = appConsistencyPolicy;
                return this;
            }

            /**
             * <p>The consistency type. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
             * 
             * <strong>example:</strong>
             * <p>crash</p>
             */
            public Builder consistentType(String consistentType) {
                this.consistentType = consistentType;
                return this;
            }

            /**
             * <p>The crash consistency policy. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
             * 
             * <strong>example:</strong>
             * <p>crash</p>
             */
            public Builder crashConsistencyPolicy(String crashConsistencyPolicy) {
                this.crashConsistencyPolicy = crashConsistencyPolicy;
                return this;
            }

            public ReplicationStrategy build() {
                return new ReplicationStrategy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProtectionEntitiesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProtectionEntitiesResponseBody</p>
     */
    public static class ProtectionEntity extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActualRpo")
        private Integer actualRpo;

        @com.aliyun.core.annotation.NameInMap("AllowActions")
        private java.util.List<String> allowActions;

        @com.aliyun.core.annotation.NameInMap("CdrExtendDTO")
        private CdrExtendDTO cdrExtendDTO;

        @com.aliyun.core.annotation.NameInMap("DeletionProtection")
        private Boolean deletionProtection;

        @com.aliyun.core.annotation.NameInMap("Direction")
        private String direction;

        @com.aliyun.core.annotation.NameInMap("DiskCount")
        private Integer diskCount;

        @com.aliyun.core.annotation.NameInMap("DiskSize")
        private Integer diskSize;

        @com.aliyun.core.annotation.NameInMap("DrChargeType")
        private String drChargeType;

        @com.aliyun.core.annotation.NameInMap("DrInstanceId")
        private String drInstanceId;

        @com.aliyun.core.annotation.NameInMap("DrInstanceName")
        private String drInstanceName;

        @com.aliyun.core.annotation.NameInMap("DrillInstanceId")
        private String drillInstanceId;

        @com.aliyun.core.annotation.NameInMap("DrillInstanceName")
        private String drillInstanceName;

        @com.aliyun.core.annotation.NameInMap("DrillStatus")
        private String drillStatus;

        @com.aliyun.core.annotation.NameInMap("EntityId")
        private String entityId;

        @com.aliyun.core.annotation.NameInMap("Errno")
        private String errno;

        @com.aliyun.core.annotation.NameInMap("Events")
        private java.util.List<Events> events;

        @com.aliyun.core.annotation.NameInMap("ExpectRpo")
        private Integer expectRpo;

        @com.aliyun.core.annotation.NameInMap("FailoverStrategy")
        private FailoverStrategy failoverStrategy;

        @com.aliyun.core.annotation.NameInMap("FullSyncCurrentSize")
        private Long fullSyncCurrentSize;

        @com.aliyun.core.annotation.NameInMap("FullSyncProgress")
        private Integer fullSyncProgress;

        @com.aliyun.core.annotation.NameInMap("FullSyncStartTime")
        private Long fullSyncStartTime;

        @com.aliyun.core.annotation.NameInMap("FullSyncTotalSize")
        private Long fullSyncTotalSize;

        @com.aliyun.core.annotation.NameInMap("GroupId")
        private String groupId;

        @com.aliyun.core.annotation.NameInMap("ProductChargeType")
        private String productChargeType;

        @com.aliyun.core.annotation.NameInMap("ProductInstanceId")
        private String productInstanceId;

        @com.aliyun.core.annotation.NameInMap("ProductInstanceName")
        private String productInstanceName;

        @com.aliyun.core.annotation.NameInMap("ProtectionInstanceId")
        private String protectionInstanceId;

        @com.aliyun.core.annotation.NameInMap("RecoveredInstanceId")
        private String recoveredInstanceId;

        @com.aliyun.core.annotation.NameInMap("RecoveredInstanceName")
        private String recoveredInstanceName;

        @com.aliyun.core.annotation.NameInMap("ReplicationHealth")
        private String replicationHealth;

        @com.aliyun.core.annotation.NameInMap("ReplicationInstanceId")
        private String replicationInstanceId;

        @com.aliyun.core.annotation.NameInMap("ReplicationInstanceName")
        private String replicationInstanceName;

        @com.aliyun.core.annotation.NameInMap("ReplicationStrategy")
        private ReplicationStrategy replicationStrategy;

        @com.aliyun.core.annotation.NameInMap("SitePairId")
        private String sitePairId;

        @com.aliyun.core.annotation.NameInMap("SourceInstanceId")
        private String sourceInstanceId;

        @com.aliyun.core.annotation.NameInMap("SourceInstanceName")
        private String sourceInstanceName;

        @com.aliyun.core.annotation.NameInMap("StartProtectTimestamp")
        private String startProtectTimestamp;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TargetInstanceId")
        private String targetInstanceId;

        @com.aliyun.core.annotation.NameInMap("TargetInstanceName")
        private String targetInstanceName;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("TestRecoveredInstanceId")
        private String testRecoveredInstanceId;

        @com.aliyun.core.annotation.NameInMap("TestRecoveredInstanceName")
        private String testRecoveredInstanceName;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private ProtectionEntity(Builder builder) {
            this.actualRpo = builder.actualRpo;
            this.allowActions = builder.allowActions;
            this.cdrExtendDTO = builder.cdrExtendDTO;
            this.deletionProtection = builder.deletionProtection;
            this.direction = builder.direction;
            this.diskCount = builder.diskCount;
            this.diskSize = builder.diskSize;
            this.drChargeType = builder.drChargeType;
            this.drInstanceId = builder.drInstanceId;
            this.drInstanceName = builder.drInstanceName;
            this.drillInstanceId = builder.drillInstanceId;
            this.drillInstanceName = builder.drillInstanceName;
            this.drillStatus = builder.drillStatus;
            this.entityId = builder.entityId;
            this.errno = builder.errno;
            this.events = builder.events;
            this.expectRpo = builder.expectRpo;
            this.failoverStrategy = builder.failoverStrategy;
            this.fullSyncCurrentSize = builder.fullSyncCurrentSize;
            this.fullSyncProgress = builder.fullSyncProgress;
            this.fullSyncStartTime = builder.fullSyncStartTime;
            this.fullSyncTotalSize = builder.fullSyncTotalSize;
            this.groupId = builder.groupId;
            this.productChargeType = builder.productChargeType;
            this.productInstanceId = builder.productInstanceId;
            this.productInstanceName = builder.productInstanceName;
            this.protectionInstanceId = builder.protectionInstanceId;
            this.recoveredInstanceId = builder.recoveredInstanceId;
            this.recoveredInstanceName = builder.recoveredInstanceName;
            this.replicationHealth = builder.replicationHealth;
            this.replicationInstanceId = builder.replicationInstanceId;
            this.replicationInstanceName = builder.replicationInstanceName;
            this.replicationStrategy = builder.replicationStrategy;
            this.sitePairId = builder.sitePairId;
            this.sourceInstanceId = builder.sourceInstanceId;
            this.sourceInstanceName = builder.sourceInstanceName;
            this.startProtectTimestamp = builder.startProtectTimestamp;
            this.status = builder.status;
            this.targetInstanceId = builder.targetInstanceId;
            this.targetInstanceName = builder.targetInstanceName;
            this.taskId = builder.taskId;
            this.testRecoveredInstanceId = builder.testRecoveredInstanceId;
            this.testRecoveredInstanceName = builder.testRecoveredInstanceName;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProtectionEntity create() {
            return builder().build();
        }

        /**
         * @return actualRpo
         */
        public Integer getActualRpo() {
            return this.actualRpo;
        }

        /**
         * @return allowActions
         */
        public java.util.List<String> getAllowActions() {
            return this.allowActions;
        }

        /**
         * @return cdrExtendDTO
         */
        public CdrExtendDTO getCdrExtendDTO() {
            return this.cdrExtendDTO;
        }

        /**
         * @return deletionProtection
         */
        public Boolean getDeletionProtection() {
            return this.deletionProtection;
        }

        /**
         * @return direction
         */
        public String getDirection() {
            return this.direction;
        }

        /**
         * @return diskCount
         */
        public Integer getDiskCount() {
            return this.diskCount;
        }

        /**
         * @return diskSize
         */
        public Integer getDiskSize() {
            return this.diskSize;
        }

        /**
         * @return drChargeType
         */
        public String getDrChargeType() {
            return this.drChargeType;
        }

        /**
         * @return drInstanceId
         */
        public String getDrInstanceId() {
            return this.drInstanceId;
        }

        /**
         * @return drInstanceName
         */
        public String getDrInstanceName() {
            return this.drInstanceName;
        }

        /**
         * @return drillInstanceId
         */
        public String getDrillInstanceId() {
            return this.drillInstanceId;
        }

        /**
         * @return drillInstanceName
         */
        public String getDrillInstanceName() {
            return this.drillInstanceName;
        }

        /**
         * @return drillStatus
         */
        public String getDrillStatus() {
            return this.drillStatus;
        }

        /**
         * @return entityId
         */
        public String getEntityId() {
            return this.entityId;
        }

        /**
         * @return errno
         */
        public String getErrno() {
            return this.errno;
        }

        /**
         * @return events
         */
        public java.util.List<Events> getEvents() {
            return this.events;
        }

        /**
         * @return expectRpo
         */
        public Integer getExpectRpo() {
            return this.expectRpo;
        }

        /**
         * @return failoverStrategy
         */
        public FailoverStrategy getFailoverStrategy() {
            return this.failoverStrategy;
        }

        /**
         * @return fullSyncCurrentSize
         */
        public Long getFullSyncCurrentSize() {
            return this.fullSyncCurrentSize;
        }

        /**
         * @return fullSyncProgress
         */
        public Integer getFullSyncProgress() {
            return this.fullSyncProgress;
        }

        /**
         * @return fullSyncStartTime
         */
        public Long getFullSyncStartTime() {
            return this.fullSyncStartTime;
        }

        /**
         * @return fullSyncTotalSize
         */
        public Long getFullSyncTotalSize() {
            return this.fullSyncTotalSize;
        }

        /**
         * @return groupId
         */
        public String getGroupId() {
            return this.groupId;
        }

        /**
         * @return productChargeType
         */
        public String getProductChargeType() {
            return this.productChargeType;
        }

        /**
         * @return productInstanceId
         */
        public String getProductInstanceId() {
            return this.productInstanceId;
        }

        /**
         * @return productInstanceName
         */
        public String getProductInstanceName() {
            return this.productInstanceName;
        }

        /**
         * @return protectionInstanceId
         */
        public String getProtectionInstanceId() {
            return this.protectionInstanceId;
        }

        /**
         * @return recoveredInstanceId
         */
        public String getRecoveredInstanceId() {
            return this.recoveredInstanceId;
        }

        /**
         * @return recoveredInstanceName
         */
        public String getRecoveredInstanceName() {
            return this.recoveredInstanceName;
        }

        /**
         * @return replicationHealth
         */
        public String getReplicationHealth() {
            return this.replicationHealth;
        }

        /**
         * @return replicationInstanceId
         */
        public String getReplicationInstanceId() {
            return this.replicationInstanceId;
        }

        /**
         * @return replicationInstanceName
         */
        public String getReplicationInstanceName() {
            return this.replicationInstanceName;
        }

        /**
         * @return replicationStrategy
         */
        public ReplicationStrategy getReplicationStrategy() {
            return this.replicationStrategy;
        }

        /**
         * @return sitePairId
         */
        public String getSitePairId() {
            return this.sitePairId;
        }

        /**
         * @return sourceInstanceId
         */
        public String getSourceInstanceId() {
            return this.sourceInstanceId;
        }

        /**
         * @return sourceInstanceName
         */
        public String getSourceInstanceName() {
            return this.sourceInstanceName;
        }

        /**
         * @return startProtectTimestamp
         */
        public String getStartProtectTimestamp() {
            return this.startProtectTimestamp;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return targetInstanceId
         */
        public String getTargetInstanceId() {
            return this.targetInstanceId;
        }

        /**
         * @return targetInstanceName
         */
        public String getTargetInstanceName() {
            return this.targetInstanceName;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return testRecoveredInstanceId
         */
        public String getTestRecoveredInstanceId() {
            return this.testRecoveredInstanceId;
        }

        /**
         * @return testRecoveredInstanceName
         */
        public String getTestRecoveredInstanceName() {
            return this.testRecoveredInstanceName;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Integer actualRpo; 
            private java.util.List<String> allowActions; 
            private CdrExtendDTO cdrExtendDTO; 
            private Boolean deletionProtection; 
            private String direction; 
            private Integer diskCount; 
            private Integer diskSize; 
            private String drChargeType; 
            private String drInstanceId; 
            private String drInstanceName; 
            private String drillInstanceId; 
            private String drillInstanceName; 
            private String drillStatus; 
            private String entityId; 
            private String errno; 
            private java.util.List<Events> events; 
            private Integer expectRpo; 
            private FailoverStrategy failoverStrategy; 
            private Long fullSyncCurrentSize; 
            private Integer fullSyncProgress; 
            private Long fullSyncStartTime; 
            private Long fullSyncTotalSize; 
            private String groupId; 
            private String productChargeType; 
            private String productInstanceId; 
            private String productInstanceName; 
            private String protectionInstanceId; 
            private String recoveredInstanceId; 
            private String recoveredInstanceName; 
            private String replicationHealth; 
            private String replicationInstanceId; 
            private String replicationInstanceName; 
            private ReplicationStrategy replicationStrategy; 
            private String sitePairId; 
            private String sourceInstanceId; 
            private String sourceInstanceName; 
            private String startProtectTimestamp; 
            private String status; 
            private String targetInstanceId; 
            private String targetInstanceName; 
            private String taskId; 
            private String testRecoveredInstanceId; 
            private String testRecoveredInstanceName; 
            private String type; 

            private Builder() {
            } 

            private Builder(ProtectionEntity model) {
                this.actualRpo = model.actualRpo;
                this.allowActions = model.allowActions;
                this.cdrExtendDTO = model.cdrExtendDTO;
                this.deletionProtection = model.deletionProtection;
                this.direction = model.direction;
                this.diskCount = model.diskCount;
                this.diskSize = model.diskSize;
                this.drChargeType = model.drChargeType;
                this.drInstanceId = model.drInstanceId;
                this.drInstanceName = model.drInstanceName;
                this.drillInstanceId = model.drillInstanceId;
                this.drillInstanceName = model.drillInstanceName;
                this.drillStatus = model.drillStatus;
                this.entityId = model.entityId;
                this.errno = model.errno;
                this.events = model.events;
                this.expectRpo = model.expectRpo;
                this.failoverStrategy = model.failoverStrategy;
                this.fullSyncCurrentSize = model.fullSyncCurrentSize;
                this.fullSyncProgress = model.fullSyncProgress;
                this.fullSyncStartTime = model.fullSyncStartTime;
                this.fullSyncTotalSize = model.fullSyncTotalSize;
                this.groupId = model.groupId;
                this.productChargeType = model.productChargeType;
                this.productInstanceId = model.productInstanceId;
                this.productInstanceName = model.productInstanceName;
                this.protectionInstanceId = model.protectionInstanceId;
                this.recoveredInstanceId = model.recoveredInstanceId;
                this.recoveredInstanceName = model.recoveredInstanceName;
                this.replicationHealth = model.replicationHealth;
                this.replicationInstanceId = model.replicationInstanceId;
                this.replicationInstanceName = model.replicationInstanceName;
                this.replicationStrategy = model.replicationStrategy;
                this.sitePairId = model.sitePairId;
                this.sourceInstanceId = model.sourceInstanceId;
                this.sourceInstanceName = model.sourceInstanceName;
                this.startProtectTimestamp = model.startProtectTimestamp;
                this.status = model.status;
                this.targetInstanceId = model.targetInstanceId;
                this.targetInstanceName = model.targetInstanceName;
                this.taskId = model.taskId;
                this.testRecoveredInstanceId = model.testRecoveredInstanceId;
                this.testRecoveredInstanceName = model.testRecoveredInstanceName;
                this.type = model.type;
            } 

            /**
             * <p>The actual RPO, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>900</p>
             */
            public Builder actualRpo(Integer actualRpo) {
                this.actualRpo = actualRpo;
                return this;
            }

            /**
             * <p>The list of operations that can be executed on the protection instance. This list is determined by the protection instance status and the drill status. The values are the enumeration names of ProtectionInstanceAction. Common values include enableReplication (start replication), disableReplication (stop replication), testFailover (drill switch), testCleanup (drill cleanup), forcedFailover (forced fault switch), commitFailover (commit fault switch), failback (fault switchback), commitFailback (commit fault switchback), changeRecoveryPoint (change recovery point), reversedEnableReplication (start reverse replication), restart (restart), and unregister (unregister). An empty array is returned if no operations can be executed.</p>
             */
            public Builder allowActions(java.util.List<String> allowActions) {
                this.allowActions = allowActions;
                return this;
            }

            /**
             * <p>The extended information for continuous replication disaster recovery (hdr_cdp). This field is empty for cloud disk asynchronous replication (hdr_ebs).</p>
             */
            public Builder cdrExtendDTO(CdrExtendDTO cdrExtendDTO) {
                this.cdrExtendDTO = cdrExtendDTO;
                return this;
            }

            /**
             * <p>Indicates whether release protection is enabled for the production instance. Valid values:</p>
             * <ul>
             * <li>true: Release protection is enabled. The protection instance cannot be removed from the protection group.</li>
             * <li>false: Release protection is disabled.</li>
             * </ul>
             */
            public Builder deletionProtection(Boolean deletionProtection) {
                this.deletionProtection = deletionProtection;
                return this;
            }

            /**
             * <p>The current replication direction. Valid values:</p>
             * <ul>
             * <li>FORWARD: Forward replication from the production site to the disaster recovery site.</li>
             * <li>REVERSED: Reverse replication from the disaster recovery site to the production site.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>FORWARD</p>
             */
            public Builder direction(String direction) {
                this.direction = direction;
                return this;
            }

            /**
             * <p>The number of protected cloud disks.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder diskCount(Integer diskCount) {
                this.diskCount = diskCount;
                return this;
            }

            /**
             * <p>The total capacity of the protected cloud disks, in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder diskSize(Integer diskSize) {
                this.diskSize = diskSize;
                return this;
            }

            /**
             * <p>The billing type of the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>PostPaid</p>
             */
            public Builder drChargeType(String drChargeType) {
                this.drChargeType = drChargeType;
                return this;
            }

            /**
             * <p>The ECS instance ID at the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>i-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder drInstanceId(String drInstanceId) {
                this.drInstanceId = drInstanceId;
                return this;
            }

            /**
             * <p>The name of the ECS instance at the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>iZ0007l1j3pd3vpljjZ</p>
             */
            public Builder drInstanceName(String drInstanceName) {
                this.drInstanceName = drInstanceName;
                return this;
            }

            /**
             * <p>The drill ECS instance ID at the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>i-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder drillInstanceId(String drillInstanceId) {
                this.drillInstanceId = drillInstanceId;
                return this;
            }

            /**
             * <p>The name of the drill ECS instance at the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>iZ0007l1j3pd3vpljjZ</p>
             */
            public Builder drillInstanceName(String drillInstanceName) {
                this.drillInstanceName = drillInstanceName;
                return this;
            }

            /**
             * <p>The drill ECS instance status. Valid values:</p>
             * <ul>
             * <li>testFailovering: Drill switch in progress.</li>
             * <li>testFailovered: Drill switch completed.</li>
             * <li>testFailoverError: Drill switch failed.</li>
             * <li>testCleanuping: Drill cleanup in progress.</li>
             * <li>testCleanupError: Drill cleanup failed.
             * This field is empty if no drill has been performed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>testFailovered</p>
             */
            public Builder drillStatus(String drillStatus) {
                this.drillStatus = drillStatus;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Use ProtectionInstanceId instead.</p>
             * 
             * <strong>example:</strong>
             * <p>pi-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder entityId(String entityId) {
                this.entityId = entityId;
                return this;
            }

            /**
             * <p>The error code. This field is returned when the protection instance is in an abnormal state and is used to locate faults in the replication task.</p>
             * 
             * <strong>example:</strong>
             * <p>hdr.replicaGroup.ReplicaGroupInInvalidStatus</p>
             */
            public Builder errno(String errno) {
                this.errno = errno;
                return this;
            }

            /**
             * <p>The list of events for the protection instance, which records recent alerts and configuration change events for the instance. An empty array is returned if no events exist.</p>
             */
            public Builder events(java.util.List<Events> events) {
                this.events = events;
                return this;
            }

            /**
             * <p>The expected recovery point objective (RPO), in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>900</p>
             */
            public Builder expectRpo(Integer expectRpo) {
                this.expectRpo = expectRpo;
                return this;
            }

            /**
             * <p>The recovery policy. This field is returned only for continuous replication disaster recovery (hdr_cdp) and is empty for cloud disk asynchronous replication (hdr_ebs).</p>
             */
            public Builder failoverStrategy(FailoverStrategy failoverStrategy) {
                this.failoverStrategy = failoverStrategy;
                return this;
            }

            /**
             * <p>The size of replicated data, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>900000</p>
             */
            public Builder fullSyncCurrentSize(Long fullSyncCurrentSize) {
                this.fullSyncCurrentSize = fullSyncCurrentSize;
                return this;
            }

            /**
             * <p>The progress of full replication, as an integer percentage ranging from 0 to 100. This field is returned only when the instance is in the full replication state.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder fullSyncProgress(Integer fullSyncProgress) {
                this.fullSyncProgress = fullSyncProgress;
                return this;
            }

            /**
             * <p>The start time of full replication. The value is a UNIX timestamp in seconds (UTC). This field is returned only when the instance is in the full replication state.</p>
             * 
             * <strong>example:</strong>
             * <p>1680016800</p>
             */
            public Builder fullSyncStartTime(Long fullSyncStartTime) {
                this.fullSyncStartTime = fullSyncStartTime;
                return this;
            }

            /**
             * <p>The total size of full replication, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>10244444</p>
             */
            public Builder fullSyncTotalSize(Long fullSyncTotalSize) {
                this.fullSyncTotalSize = fullSyncTotalSize;
                return this;
            }

            /**
             * <p>The protection group ID used to filter the results.</p>
             * 
             * <strong>example:</strong>
             * <p>pg-0006k0i2oc2uokiikou2</p>
             */
            public Builder groupId(String groupId) {
                this.groupId = groupId;
                return this;
            }

            /**
             * <p>The billing type of the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>PostPaid</p>
             */
            public Builder productChargeType(String productChargeType) {
                this.productChargeType = productChargeType;
                return this;
            }

            /**
             * <p>The ECS instance ID at the production site, which is the protected instance.</p>
             * 
             * <strong>example:</strong>
             * <p>i-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder productInstanceId(String productInstanceId) {
                this.productInstanceId = productInstanceId;
                return this;
            }

            /**
             * <p>The name of the ECS instance at the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>iZ0007l1j3pd3vpljjZ</p>
             */
            public Builder productInstanceName(String productInstanceName) {
                this.productInstanceName = productInstanceName;
                return this;
            }

            /**
             * <p>The protection instance ID used to filter the results. If this parameter is specified and no results are found, the ProtectionInstanceNotExist error code is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>pi-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder protectionInstanceId(String protectionInstanceId) {
                this.protectionInstanceId = protectionInstanceId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Use DrInstanceId instead.</p>
             * 
             * <strong>example:</strong>
             * <p>i-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder recoveredInstanceId(String recoveredInstanceId) {
                this.recoveredInstanceId = recoveredInstanceId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Use DrInstanceName instead.</p>
             * 
             * <strong>example:</strong>
             * <p>iZ0007l1j3pd3vpljjZ</p>
             */
            public Builder recoveredInstanceName(String recoveredInstanceName) {
                this.recoveredInstanceName = recoveredInstanceName;
                return this;
            }

            /**
             * <p>The replication health status. Valid values:</p>
             * <ul>
             * <li>healthy: Normal.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>healthy</p>
             */
            public Builder replicationHealth(String replicationHealth) {
                this.replicationHealth = replicationHealth;
                return this;
            }

            /**
             * <p>The replication instance ID at the disaster recovery site. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
             * 
             * <strong>example:</strong>
             * <p>i-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder replicationInstanceId(String replicationInstanceId) {
                this.replicationInstanceId = replicationInstanceId;
                return this;
            }

            /**
             * <p>The name of the replication instance at the disaster recovery site. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
             * 
             * <strong>example:</strong>
             * <p>iZ0007l1j3pd3vpljjZ</p>
             */
            public Builder replicationInstanceName(String replicationInstanceName) {
                this.replicationInstanceName = replicationInstanceName;
                return this;
            }

            /**
             * <p>The replication policy. This field is returned only for continuous replication disaster recovery (hdr_cdp) and is empty for cloud disk asynchronous replication (hdr_ebs).</p>
             */
            public Builder replicationStrategy(ReplicationStrategy replicationStrategy) {
                this.replicationStrategy = replicationStrategy;
                return this;
            }

            /**
             * <p>The ID of the site pair.</p>
             * 
             * <strong>example:</strong>
             * <p>s-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder sitePairId(String sitePairId) {
                this.sitePairId = sitePairId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Use ProductInstanceId instead.</p>
             * 
             * <strong>example:</strong>
             * <p>i-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder sourceInstanceId(String sourceInstanceId) {
                this.sourceInstanceId = sourceInstanceId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Use ProductInstanceName instead.</p>
             * 
             * <strong>example:</strong>
             * <p>iZ0007l1j3pd3vpljjZ</p>
             */
            public Builder sourceInstanceName(String sourceInstanceName) {
                this.sourceInstanceName = sourceInstanceName;
                return this;
            }

            /**
             * <p>The time when protection was enabled. The value is a UNIX timestamp in seconds (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>1680016800</p>
             */
            public Builder startProtectTimestamp(String startProtectTimestamp) {
                this.startProtectTimestamp = startProtectTimestamp;
                return this;
            }

            /**
             * <p>The protection instance status. Valid values:</p>
             * <ul>
             * <li>preparing: Preparing.</li>
             * <li>agentInstalling: Installing the agent.</li>
             * <li>agentInstalled: Agent installed.</li>
             * <li>agentInstallError: Agent installation failed.</li>
             * <li>registering: Registering.</li>
             * <li>registered: Registered.</li>
             * <li>registerError: Registration failed.</li>
             * <li>initialized: Initialized.</li>
             * <li>enableReplicating: Starting replication.</li>
             * <li>enableReplicatingError: Failed to start replication.</li>
             * <li>initialFullSync: Performing full replication.</li>
             * <li>replicating: Performing incremental replication.</li>
             * <li>replicatingError: Replication fault.</li>
             * <li>disableReplicating: Stopping replication.</li>
             * <li>disableReplicatingError: Failed to stop replication.</li>
             * <li>failovering: Fault switch in progress.</li>
             * <li>failovered: Fault switch completed.</li>
             * <li>failoverError: Fault switch failed.</li>
             * <li>committing: Committing.</li>
             * <li>committed: Committed.</li>
             * <li>commitError: Commit failed.</li>
             * <li>failbackCommitting: Committing fault switchback.</li>
             * <li>failbackCommitError: Fault switchback commit failed.</li>
             * <li>reversedRegistering: Performing reverse registration.</li>
             * <li>reversedRegistered: Reverse registration completed.</li>
             * <li>reversedRegisterError: Reverse registration failed.</li>
             * <li>reversedInitialized: Reverse initialization completed.</li>
             * <li>reversedEnableReplicating: Starting reverse replication.</li>
             * <li>reversedEnableReplicatingError: Failed to start reverse replication.</li>
             * <li>reversedInitialFullSync: Performing reverse full replication.</li>
             * <li>reversedReplicating: Performing reverse incremental replication.</li>
             * <li>reversedReplicatingError: Reverse replication fault.</li>
             * <li>reversedDisableReplicating: Stopping reverse replication.</li>
             * <li>reversedDisableReplicatingError: Failed to stop reverse replication.</li>
             * <li>failbacking: Performing fault switchback.</li>
             * <li>failbacked: Fault switchback completed.</li>
             * <li>failbackError: Fault switchback failed.</li>
             * <li>unregistering: Unregistering.</li>
             * <li>unregisterError: Unregistration failed.</li>
             * <li>repairReplicating: Repairing replication.</li>
             * <li>repairReplicatingError: Replication repair failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>replicating</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The recovery instance ID at the disaster recovery site. This field is returned only for continuous replication disaster recovery (hdr_cdp) and is empty for cloud disk asynchronous replication (hdr_ebs).</p>
             * 
             * <strong>example:</strong>
             * <p>i-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder targetInstanceId(String targetInstanceId) {
                this.targetInstanceId = targetInstanceId;
                return this;
            }

            /**
             * <p>The name of the recovery instance at the disaster recovery site. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
             * 
             * <strong>example:</strong>
             * <p>iZ0007l1j3pd3vpljjZ</p>
             */
            public Builder targetInstanceName(String targetInstanceName) {
                this.targetInstanceName = targetInstanceName;
                return this;
            }

            /**
             * <p>The ID of the task that is currently being executed on the protection instance. This field is empty if no task is being executed.</p>
             * 
             * <strong>example:</strong>
             * <p>t-000kyewg2qg82ywwy28g</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Use DrillInstanceId instead.</p>
             * 
             * <strong>example:</strong>
             * <p>i-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder testRecoveredInstanceId(String testRecoveredInstanceId) {
                this.testRecoveredInstanceId = testRecoveredInstanceId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Use DrillInstanceName instead.</p>
             * 
             * <strong>example:</strong>
             * <p>iZ0007l1j3pd3vpljjZ</p>
             */
            public Builder testRecoveredInstanceName(String testRecoveredInstanceName) {
                this.testRecoveredInstanceName = testRecoveredInstanceName;
                return this;
            }

            /**
             * <p>The instance protection type. This field is not used in the current version and the returned value has no business meaning.</p>
             * 
             * <strong>example:</strong>
             * <p>type</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public ProtectionEntity build() {
                return new ProtectionEntity(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProtectionEntitiesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProtectionEntitiesResponseBody</p>
     */
    public static class ProtectionEntities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ProtectionEntity")
        private java.util.List<ProtectionEntity> protectionEntity;

        private ProtectionEntities(Builder builder) {
            this.protectionEntity = builder.protectionEntity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProtectionEntities create() {
            return builder().build();
        }

        /**
         * @return protectionEntity
         */
        public java.util.List<ProtectionEntity> getProtectionEntity() {
            return this.protectionEntity;
        }

        public static final class Builder {
            private java.util.List<ProtectionEntity> protectionEntity; 

            private Builder() {
            } 

            private Builder(ProtectionEntities model) {
                this.protectionEntity = model.protectionEntity;
            } 

            /**
             * <p>The list of protection instances.</p>
             */
            public Builder protectionEntity(java.util.List<ProtectionEntity> protectionEntity) {
                this.protectionEntity = protectionEntity;
                return this;
            }

            public ProtectionEntities build() {
                return new ProtectionEntities(this);
            } 

        } 

    }
}
