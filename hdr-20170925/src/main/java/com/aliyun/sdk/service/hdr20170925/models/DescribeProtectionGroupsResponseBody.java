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
 * {@link DescribeProtectionGroupsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeProtectionGroupsResponseBody</p>
 */
public class DescribeProtectionGroupsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("ProtectionGroups")
    private ProtectionGroups protectionGroups;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeProtectionGroupsResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.protectionGroups = builder.protectionGroups;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProtectionGroupsResponseBody create() {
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
     * @return protectionGroups
     */
    public ProtectionGroups getProtectionGroups() {
        return this.protectionGroups;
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
        private ProtectionGroups protectionGroups; 
        private String requestId; 
        private Boolean success; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeProtectionGroupsResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.protectionGroups = model.protectionGroups;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The return code. A value of 200 indicates success. A numeric string indicates the corresponding error code upon failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned message. A value of successful indicates success. An error description indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number of the current page in a paging query. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The Settings of the number of entries per page in a paging query. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The protection groups.</p>
         */
        public Builder protectionGroups(ProtectionGroups protectionGroups) {
            this.protectionGroups = protectionGroups;
            return this;
        }

        /**
         * <p>The ID of the request. The ID is generated and passed through by the POP gateway for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful. If the value is false, the gateway maps the response to an API error based on the Code and Message parameters.</p>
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

        public DescribeProtectionGroupsResponseBody build() {
            return new DescribeProtectionGroupsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeProtectionGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProtectionGroupsResponseBody</p>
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
             * <p>The return code. A value of 200 indicates success. A numeric string indicates the corresponding error code upon failure.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The event type. Valid values: ALARM, SET_IMAGE_ID, SET_INSTANCE_TYPE, RECEIVE_META_DATA, and SET_USER_AKSK.</p>
             * 
             * <strong>example:</strong>
             * <p>ALARM</p>
             */
            public Builder eventType(String eventType) {
                this.eventType = eventType;
                return this;
            }

            /**
             * <p>The level of the event. Valid values:</p>
             * <ul>
             * <li>CRITICAL: Critical.</li>
             * <li>WARNING: Warning.</li>
             * <li>INFO: Info.</li>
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
             * <p>The event detail parameters in JSON string format.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder param(String param) {
                this.param = param;
                return this;
            }

            /**
             * <p>The ID of the associated resource.</p>
             * 
             * <strong>example:</strong>
             * <p>pg-0000000000001</p>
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
     * {@link DescribeProtectionGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProtectionGroupsResponseBody</p>
     */
    public static class ProtectionGroup extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowActions")
        private java.util.List<String> allowActions;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Direction")
        private String direction;

        @com.aliyun.core.annotation.NameInMap("DrStorageSetId")
        private String drStorageSetId;

        @com.aliyun.core.annotation.NameInMap("DrStorageSetName")
        private String drStorageSetName;

        @com.aliyun.core.annotation.NameInMap("DrillGroupId")
        private String drillGroupId;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorParams")
        private String errorParams;

        @com.aliyun.core.annotation.NameInMap("Events")
        private java.util.List<Events> events;

        @com.aliyun.core.annotation.NameInMap("FullSyncProgress")
        private Integer fullSyncProgress;

        @com.aliyun.core.annotation.NameInMap("FullSyncRemainingTime")
        private Long fullSyncRemainingTime;

        @com.aliyun.core.annotation.NameInMap("FullSyncStartTime")
        private Long fullSyncStartTime;

        @com.aliyun.core.annotation.NameInMap("GroupId")
        private String groupId;

        @com.aliyun.core.annotation.NameInMap("LastRto")
        private Integer lastRto;

        @com.aliyun.core.annotation.NameInMap("LatestRecoveryPoint")
        private Long latestRecoveryPoint;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("NumberOfEntities")
        private Integer numberOfEntities;

        @com.aliyun.core.annotation.NameInMap("PrimaryZoneId")
        private String primaryZoneId;

        @com.aliyun.core.annotation.NameInMap("ProductStorageSetId")
        private String productStorageSetId;

        @com.aliyun.core.annotation.NameInMap("ProductStorageSetName")
        private String productStorageSetName;

        @com.aliyun.core.annotation.NameInMap("RealRpo")
        private Long realRpo;

        @com.aliyun.core.annotation.NameInMap("ReplicaBandwidth")
        private Long replicaBandwidth;

        @com.aliyun.core.annotation.NameInMap("ReplicationEnabled")
        private Boolean replicationEnabled;

        @com.aliyun.core.annotation.NameInMap("Rpo")
        private Long rpo;

        @com.aliyun.core.annotation.NameInMap("SecondaryZoneId")
        private String secondaryZoneId;

        @com.aliyun.core.annotation.NameInMap("SitePairId")
        private String sitePairId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("TotalTargetInstances")
        private Integer totalTargetInstances;

        private ProtectionGroup(Builder builder) {
            this.allowActions = builder.allowActions;
            this.createTime = builder.createTime;
            this.direction = builder.direction;
            this.drStorageSetId = builder.drStorageSetId;
            this.drStorageSetName = builder.drStorageSetName;
            this.drillGroupId = builder.drillGroupId;
            this.errorCode = builder.errorCode;
            this.errorParams = builder.errorParams;
            this.events = builder.events;
            this.fullSyncProgress = builder.fullSyncProgress;
            this.fullSyncRemainingTime = builder.fullSyncRemainingTime;
            this.fullSyncStartTime = builder.fullSyncStartTime;
            this.groupId = builder.groupId;
            this.lastRto = builder.lastRto;
            this.latestRecoveryPoint = builder.latestRecoveryPoint;
            this.name = builder.name;
            this.numberOfEntities = builder.numberOfEntities;
            this.primaryZoneId = builder.primaryZoneId;
            this.productStorageSetId = builder.productStorageSetId;
            this.productStorageSetName = builder.productStorageSetName;
            this.realRpo = builder.realRpo;
            this.replicaBandwidth = builder.replicaBandwidth;
            this.replicationEnabled = builder.replicationEnabled;
            this.rpo = builder.rpo;
            this.secondaryZoneId = builder.secondaryZoneId;
            this.sitePairId = builder.sitePairId;
            this.status = builder.status;
            this.taskId = builder.taskId;
            this.totalTargetInstances = builder.totalTargetInstances;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProtectionGroup create() {
            return builder().build();
        }

        /**
         * @return allowActions
         */
        public java.util.List<String> getAllowActions() {
            return this.allowActions;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return direction
         */
        public String getDirection() {
            return this.direction;
        }

        /**
         * @return drStorageSetId
         */
        public String getDrStorageSetId() {
            return this.drStorageSetId;
        }

        /**
         * @return drStorageSetName
         */
        public String getDrStorageSetName() {
            return this.drStorageSetName;
        }

        /**
         * @return drillGroupId
         */
        public String getDrillGroupId() {
            return this.drillGroupId;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorParams
         */
        public String getErrorParams() {
            return this.errorParams;
        }

        /**
         * @return events
         */
        public java.util.List<Events> getEvents() {
            return this.events;
        }

        /**
         * @return fullSyncProgress
         */
        public Integer getFullSyncProgress() {
            return this.fullSyncProgress;
        }

        /**
         * @return fullSyncRemainingTime
         */
        public Long getFullSyncRemainingTime() {
            return this.fullSyncRemainingTime;
        }

        /**
         * @return fullSyncStartTime
         */
        public Long getFullSyncStartTime() {
            return this.fullSyncStartTime;
        }

        /**
         * @return groupId
         */
        public String getGroupId() {
            return this.groupId;
        }

        /**
         * @return lastRto
         */
        public Integer getLastRto() {
            return this.lastRto;
        }

        /**
         * @return latestRecoveryPoint
         */
        public Long getLatestRecoveryPoint() {
            return this.latestRecoveryPoint;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return numberOfEntities
         */
        public Integer getNumberOfEntities() {
            return this.numberOfEntities;
        }

        /**
         * @return primaryZoneId
         */
        public String getPrimaryZoneId() {
            return this.primaryZoneId;
        }

        /**
         * @return productStorageSetId
         */
        public String getProductStorageSetId() {
            return this.productStorageSetId;
        }

        /**
         * @return productStorageSetName
         */
        public String getProductStorageSetName() {
            return this.productStorageSetName;
        }

        /**
         * @return realRpo
         */
        public Long getRealRpo() {
            return this.realRpo;
        }

        /**
         * @return replicaBandwidth
         */
        public Long getReplicaBandwidth() {
            return this.replicaBandwidth;
        }

        /**
         * @return replicationEnabled
         */
        public Boolean getReplicationEnabled() {
            return this.replicationEnabled;
        }

        /**
         * @return rpo
         */
        public Long getRpo() {
            return this.rpo;
        }

        /**
         * @return secondaryZoneId
         */
        public String getSecondaryZoneId() {
            return this.secondaryZoneId;
        }

        /**
         * @return sitePairId
         */
        public String getSitePairId() {
            return this.sitePairId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return totalTargetInstances
         */
        public Integer getTotalTargetInstances() {
            return this.totalTargetInstances;
        }

        public static final class Builder {
            private java.util.List<String> allowActions; 
            private String createTime; 
            private String direction; 
            private String drStorageSetId; 
            private String drStorageSetName; 
            private String drillGroupId; 
            private String errorCode; 
            private String errorParams; 
            private java.util.List<Events> events; 
            private Integer fullSyncProgress; 
            private Long fullSyncRemainingTime; 
            private Long fullSyncStartTime; 
            private String groupId; 
            private Integer lastRto; 
            private Long latestRecoveryPoint; 
            private String name; 
            private Integer numberOfEntities; 
            private String primaryZoneId; 
            private String productStorageSetId; 
            private String productStorageSetName; 
            private Long realRpo; 
            private Long replicaBandwidth; 
            private Boolean replicationEnabled; 
            private Long rpo; 
            private String secondaryZoneId; 
            private String sitePairId; 
            private String status; 
            private String taskId; 
            private Integer totalTargetInstances; 

            private Builder() {
            } 

            private Builder(ProtectionGroup model) {
                this.allowActions = model.allowActions;
                this.createTime = model.createTime;
                this.direction = model.direction;
                this.drStorageSetId = model.drStorageSetId;
                this.drStorageSetName = model.drStorageSetName;
                this.drillGroupId = model.drillGroupId;
                this.errorCode = model.errorCode;
                this.errorParams = model.errorParams;
                this.events = model.events;
                this.fullSyncProgress = model.fullSyncProgress;
                this.fullSyncRemainingTime = model.fullSyncRemainingTime;
                this.fullSyncStartTime = model.fullSyncStartTime;
                this.groupId = model.groupId;
                this.lastRto = model.lastRto;
                this.latestRecoveryPoint = model.latestRecoveryPoint;
                this.name = model.name;
                this.numberOfEntities = model.numberOfEntities;
                this.primaryZoneId = model.primaryZoneId;
                this.productStorageSetId = model.productStorageSetId;
                this.productStorageSetName = model.productStorageSetName;
                this.realRpo = model.realRpo;
                this.replicaBandwidth = model.replicaBandwidth;
                this.replicationEnabled = model.replicationEnabled;
                this.rpo = model.rpo;
                this.secondaryZoneId = model.secondaryZoneId;
                this.sitePairId = model.sitePairId;
                this.status = model.status;
                this.taskId = model.taskId;
                this.totalTargetInstances = model.totalTargetInstances;
            } 

            /**
             * <p>The list of active operations that can be executed on the site pair. CreateProtectionGroup is returned only when the site pair has secondary zone mappings, vSwitch mappings, and security group mappings. Otherwise, an empty array is returned.</p>
             */
            public Builder allowActions(java.util.List<String> allowActions) {
                this.allowActions = allowActions;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-15T03:37:11Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The current replication direction. Valid values:</p>
             * <ul>
             * <li>FORWARD: Forward replication.</li>
             * <li>REVERSED: Reverse replication.</li>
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
             * <p>The ID of the storage set at the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>ss-000000000002</p>
             */
            public Builder drStorageSetId(String drStorageSetId) {
                this.drStorageSetId = drStorageSetId;
                return this;
            }

            /**
             * <p>The name of the storage set at the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>ssCluster2</p>
             */
            public Builder drStorageSetName(String drStorageSetName) {
                this.drStorageSetName = drStorageSetName;
                return this;
            }

            /**
             * <p>The ID of the drill group.</p>
             * 
             * <strong>example:</strong>
             * <p>dpg-000r5l3n9xnf953359fn</p>
             */
            public Builder drillGroupId(String drillGroupId) {
                this.drillGroupId = drillGroupId;
                return this;
            }

            /**
             * <p>The error code returned when an exception occurs in the protection group. The error code is an i18n key. Tested values in the production environment include hdr.replicaGroup.ReplicaGroupInInvalidStatus and hdr.replicaGroup.ReplicaGroupNotExist.</p>
             * 
             * <strong>example:</strong>
             * <p>hdr.replicaGroup.ReplicaGroupInInvalidStatus</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The parameters attached to the error code in JSON string format. These parameters are used to fill placeholders in the error message.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;replicaGroupId&quot;:&quot;pg-0007l1j3pd3vpljjlpv3&quot;,&quot;status&quot;:&quot;invalid&quot;}</p>
             */
            public Builder errorParams(String errorParams) {
                this.errorParams = errorParams;
                return this;
            }

            /**
             * <p>The list of events for the protection group. The events are stored as JSON strings in the database and deserialized upon output.</p>
             */
            public Builder events(java.util.List<Events> events) {
                this.events = events;
                return this;
            }

            /**
             * <p>The progress of full replication as an integer percentage. Valid values: 0 to 100. This parameter is returned only when the protection group is in the full replication state.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder fullSyncProgress(Integer fullSyncProgress) {
                this.fullSyncProgress = fullSyncProgress;
                return this;
            }

            /**
             * <p>The estimated remaining time for full replication in seconds. Maximum value: 86400. This parameter is returned only when the protection group is in the full replication state.</p>
             * 
             * <strong>example:</strong>
             * <p>22</p>
             */
            public Builder fullSyncRemainingTime(Long fullSyncRemainingTime) {
                this.fullSyncRemainingTime = fullSyncRemainingTime;
                return this;
            }

            /**
             * <p>The start time of full replication. The value is a UNIX timestamp in seconds (UTC). This parameter is returned only when the protection group is in the full replication state.</p>
             * 
             * <strong>example:</strong>
             * <p>1680016800</p>
             */
            public Builder fullSyncStartTime(Long fullSyncStartTime) {
                this.fullSyncStartTime = fullSyncStartTime;
                return this;
            }

            /**
             * <p>The ID of the protection group.</p>
             * 
             * <strong>example:</strong>
             * <p>pg-0006k0i2oc2uokiikou2</p>
             */
            public Builder groupId(String groupId) {
                this.groupId = groupId;
                return this;
            }

            /**
             * <p>The actual recovery time objective (RTO) of the most recent failover or failback in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>180</p>
             */
            public Builder lastRto(Integer lastRto) {
                this.lastRto = lastRto;
                return this;
            }

            /**
             * <p>The time of the latest recovery point. The value is a UNIX timestamp in seconds (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>1788488333</p>
             */
            public Builder latestRecoveryPoint(Long latestRecoveryPoint) {
                this.latestRecoveryPoint = latestRecoveryPoint;
                return this;
            }

            /**
             * <p>The name of the protection group. The name must be 2 to 128 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>PG-hkg-example</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The number of production instances added to the protection group.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder numberOfEntities(Integer numberOfEntities) {
                this.numberOfEntities = numberOfEntities;
                return this;
            }

            /**
             * <p>The zone ID of the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hongkong-d</p>
             */
            public Builder primaryZoneId(String primaryZoneId) {
                this.primaryZoneId = primaryZoneId;
                return this;
            }

            /**
             * <p>The ID of the storage set at the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>ss-000000000001</p>
             */
            public Builder productStorageSetId(String productStorageSetId) {
                this.productStorageSetId = productStorageSetId;
                return this;
            }

            /**
             * <p>The name of the storage set at the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>ssCluster1</p>
             */
            public Builder productStorageSetName(String productStorageSetName) {
                this.productStorageSetName = productStorageSetName;
                return this;
            }

            /**
             * <p>The actual current RPO of the protection group in seconds. Minimum value: 5.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder realRpo(Long realRpo) {
                this.realRpo = realRpo;
                return this;
            }

            /**
             * <p>The maximum replication bandwidth in Mbit/s. Valid values: 80 to 640. The value must be a multiple of 8. Default value: 640.</p>
             * 
             * <strong>example:</strong>
             * <p>640</p>
             */
            public Builder replicaBandwidth(Long replicaBandwidth) {
                this.replicaBandwidth = replicaBandwidth;
                return this;
            }

            /**
             * <p>Specifies whether replication is enabled. This parameter is derived from the status of the protection group. Valid values:</p>
             * <ul>
             * <li>false: Replication is not enabled. The protection group is in the initial, addingEntities, addingEntitiesError, removingEntities, or removingEntitiesError state. You can call EnableReplicationForGroup to start replication.</li>
             * <li>true: Replication is enabled. The protection group is in other states, indicating that the replication relationship is established. This includes states such as starting replication, performing full replication, performing incremental replication, replication error, stopping replication, and states related to failover and reverse replication.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder replicationEnabled(Boolean replicationEnabled) {
                this.replicationEnabled = replicationEnabled;
                return this;
            }

            /**
             * <p>The expected recovery point objective (RPO) of the protection group in seconds. Valid values: 120 to 604800. Default value in the production environment: 900.</p>
             * 
             * <strong>example:</strong>
             * <p>900</p>
             */
            public Builder rpo(Long rpo) {
                this.rpo = rpo;
                return this;
            }

            /**
             * <p>The zone ID of the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hongkong-c</p>
             */
            public Builder secondaryZoneId(String secondaryZoneId) {
                this.secondaryZoneId = secondaryZoneId;
                return this;
            }

            /**
             * <p>The site pair ID.</p>
             * 
             * <strong>example:</strong>
             * <p>s-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder sitePairId(String sitePairId) {
                this.sitePairId = sitePairId;
                return this;
            }

            /**
             * <p>The status of the protection group. Valid values:</p>
             * <ul>
             * <li>initial: Initializing.</li>
             * <li>addingEntities: Adding instances.</li>
             * <li>addingEntitiesError: Failed to add instances.</li>
             * <li>removingEntities: Removing instances.</li>
             * <li>removingEntitiesError: Failed to remove instances.</li>
             * <li>enableReplicating: Starting replication.</li>
             * <li>enableReplicatingError: Failed to start replication.</li>
             * <li>disableReplicating: Stopping replication.</li>
             * <li>disableReplicatingError: Failed to stop replication.</li>
             * <li>fullReplicating: Performing full replication.</li>
             * <li>replicating: Performing incremental replication.</li>
             * <li>replicatingError: Replication error.</li>
             * <li>failovering: Performing failover.</li>
             * <li>failoverError: Failover error.</li>
             * <li>failovered: Failover completed.</li>
             * <li>committing: Confirming failover.</li>
             * <li>commitError: Failover confirmation error.</li>
             * <li>committed: Failover confirmation completed.</li>
             * <li>reversedRegistering: Performing reverse registration (continuous replication only).</li>
             * <li>reversedRegistered: Reverse registration completed (continuous replication only).</li>
             * <li>reversedRegisterError: Reverse registration error (continuous replication only).</li>
             * <li>reversedFullReplicating: Performing reverse full replication.</li>
             * <li>reversedReplicatingError: Reverse replication error.</li>
             * <li>reversedReplicating: Performing reverse incremental replication.</li>
             * <li>reversedEnableReplicating: Starting reverse replication.</li>
             * <li>reversedEnableReplicatingError: Failed to start reverse replication.</li>
             * <li>reversedDisableReplicating: Stopping reverse replication.</li>
             * <li>reversedDisableReplicatingError: Failed to stop reverse replication.</li>
             * <li>failbacking: Performing failback.</li>
             * <li>failbacked: Failback completed.</li>
             * <li>failbackError: Failback failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>initial</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the task. This parameter is returned when a task is being executed for the protection group. If no task is being executed, this parameter is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>t-000kyewg2qg82ywwy28g</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The total number of target instances created on the disaster recovery side for the protection group.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalTargetInstances(Integer totalTargetInstances) {
                this.totalTargetInstances = totalTargetInstances;
                return this;
            }

            public ProtectionGroup build() {
                return new ProtectionGroup(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProtectionGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProtectionGroupsResponseBody</p>
     */
    public static class ProtectionGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ProtectionGroup")
        private java.util.List<ProtectionGroup> protectionGroup;

        private ProtectionGroups(Builder builder) {
            this.protectionGroup = builder.protectionGroup;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProtectionGroups create() {
            return builder().build();
        }

        /**
         * @return protectionGroup
         */
        public java.util.List<ProtectionGroup> getProtectionGroup() {
            return this.protectionGroup;
        }

        public static final class Builder {
            private java.util.List<ProtectionGroup> protectionGroup; 

            private Builder() {
            } 

            private Builder(ProtectionGroups model) {
                this.protectionGroup = model.protectionGroup;
            } 

            /**
             * <p>The list of protection groups.</p>
             */
            public Builder protectionGroup(java.util.List<ProtectionGroup> protectionGroup) {
                this.protectionGroup = protectionGroup;
                return this;
            }

            public ProtectionGroups build() {
                return new ProtectionGroups(this);
            } 

        } 

    }
}
