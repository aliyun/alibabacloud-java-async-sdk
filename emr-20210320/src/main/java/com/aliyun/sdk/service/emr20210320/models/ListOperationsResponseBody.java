// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link ListOperationsResponseBody} extends {@link TeaModel}
 *
 * <p>ListOperationsResponseBody</p>
 */
public class ListOperationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("Operations")
    private java.util.List<Operations> operations;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListOperationsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.operations = builder.operations;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListOperationsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return operations
     */
    public java.util.List<Operations> getOperations() {
        return this.operations;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private java.util.List<Operations> operations; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListOperationsResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.operations = model.operations;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The maximum number of records returned for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token that indicates the position of the next read. An empty value indicates that all data has been read.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The list of operations.</p>
         */
        public Builder operations(java.util.List<Operations> operations) {
            this.operations = operations;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9E3A7161-EB7B-172B-8D18-FFB06BA3****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of records that meet the conditions of the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListOperationsResponseBody build() {
            return new ListOperationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListOperationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListOperationsResponseBody</p>
     */
    public static class Operations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClusterId")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("CostTime")
        private Long costTime;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("OperateUserId")
        private String operateUserId;

        @com.aliyun.core.annotation.NameInMap("OperationData")
        private OperationData operationData;

        @com.aliyun.core.annotation.NameInMap("OperationId")
        private String operationId;

        @com.aliyun.core.annotation.NameInMap("OperationState")
        private String operationState;

        @com.aliyun.core.annotation.NameInMap("OperationStatus")
        @Deprecated
        private String operationStatus;

        @com.aliyun.core.annotation.NameInMap("OperationType")
        private String operationType;

        @com.aliyun.core.annotation.NameInMap("ParentActivityId")
        private String parentActivityId;

        @com.aliyun.core.annotation.NameInMap("Progress")
        private Integer progress;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("StateChangeReason")
        private StateChangeReason stateChangeReason;

        @com.aliyun.core.annotation.NameInMap("StatusSummary")
        private String statusSummary;

        @com.aliyun.core.annotation.NameInMap("SupportActions")
        private java.util.List<String> supportActions;

        @com.aliyun.core.annotation.NameInMap("TargetResourceIds")
        private String targetResourceIds;

        @com.aliyun.core.annotation.NameInMap("TargetResourceType")
        private String targetResourceType;

        private Operations(Builder builder) {
            this.clusterId = builder.clusterId;
            this.costTime = builder.costTime;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.endTime = builder.endTime;
            this.operateUserId = builder.operateUserId;
            this.operationData = builder.operationData;
            this.operationId = builder.operationId;
            this.operationState = builder.operationState;
            this.operationStatus = builder.operationStatus;
            this.operationType = builder.operationType;
            this.parentActivityId = builder.parentActivityId;
            this.progress = builder.progress;
            this.startTime = builder.startTime;
            this.stateChangeReason = builder.stateChangeReason;
            this.statusSummary = builder.statusSummary;
            this.supportActions = builder.supportActions;
            this.targetResourceIds = builder.targetResourceIds;
            this.targetResourceType = builder.targetResourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Operations create() {
            return builder().build();
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        /**
         * @return costTime
         */
        public Long getCostTime() {
            return this.costTime;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return operateUserId
         */
        public String getOperateUserId() {
            return this.operateUserId;
        }

        /**
         * @return operationData
         */
        public OperationData getOperationData() {
            return this.operationData;
        }

        /**
         * @return operationId
         */
        public String getOperationId() {
            return this.operationId;
        }

        /**
         * @return operationState
         */
        public String getOperationState() {
            return this.operationState;
        }

        /**
         * @return operationStatus
         */
        public String getOperationStatus() {
            return this.operationStatus;
        }

        /**
         * @return operationType
         */
        public String getOperationType() {
            return this.operationType;
        }

        /**
         * @return parentActivityId
         */
        public String getParentActivityId() {
            return this.parentActivityId;
        }

        /**
         * @return progress
         */
        public Integer getProgress() {
            return this.progress;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return stateChangeReason
         */
        public StateChangeReason getStateChangeReason() {
            return this.stateChangeReason;
        }

        /**
         * @return statusSummary
         */
        public String getStatusSummary() {
            return this.statusSummary;
        }

        /**
         * @return supportActions
         */
        public java.util.List<String> getSupportActions() {
            return this.supportActions;
        }

        /**
         * @return targetResourceIds
         */
        public String getTargetResourceIds() {
            return this.targetResourceIds;
        }

        /**
         * @return targetResourceType
         */
        public String getTargetResourceType() {
            return this.targetResourceType;
        }

        public static final class Builder {
            private String clusterId; 
            private Long costTime; 
            private Long createTime; 
            private String description; 
            private Long endTime; 
            private String operateUserId; 
            private OperationData operationData; 
            private String operationId; 
            private String operationState; 
            private String operationStatus; 
            private String operationType; 
            private String parentActivityId; 
            private Integer progress; 
            private Long startTime; 
            private StateChangeReason stateChangeReason; 
            private String statusSummary; 
            private java.util.List<String> supportActions; 
            private String targetResourceIds; 
            private String targetResourceType; 

            private Builder() {
            } 

            private Builder(Operations model) {
                this.clusterId = model.clusterId;
                this.costTime = model.costTime;
                this.createTime = model.createTime;
                this.description = model.description;
                this.endTime = model.endTime;
                this.operateUserId = model.operateUserId;
                this.operationData = model.operationData;
                this.operationId = model.operationId;
                this.operationState = model.operationState;
                this.operationStatus = model.operationStatus;
                this.operationType = model.operationType;
                this.parentActivityId = model.parentActivityId;
                this.progress = model.progress;
                this.startTime = model.startTime;
                this.stateChangeReason = model.stateChangeReason;
                this.statusSummary = model.statusSummary;
                this.supportActions = model.supportActions;
                this.targetResourceIds = model.targetResourceIds;
                this.targetResourceType = model.targetResourceType;
            } 

            /**
             * <p>The cluster ID.</p>
             * 
             * <strong>example:</strong>
             * <p>C-C95F0A39D8FF****</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * <p>The time consumed by the operation, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder costTime(Long costTime) {
                this.costTime = costTime;
                return this;
            }

            /**
             * <p>The time when the operation was created. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1628589439114</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>start</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The time when the operation ended. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1628589439114</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The ID of the user who performed the operation.</p>
             * 
             * <strong>example:</strong>
             * <p>170906468757****</p>
             */
            public Builder operateUserId(String operateUserId) {
                this.operateUserId = operateUserId;
                return this;
            }

            /**
             * <p>The cluster operation data.</p>
             */
            public Builder operationData(OperationData operationData) {
                this.operationData = operationData;
                return this;
            }

            /**
             * <p>The operation ID.</p>
             * 
             * <strong>example:</strong>
             * <p>9E3A7161-EB7B-172B-8D18-FFB06BA3****</p>
             */
            public Builder operationId(String operationId) {
                this.operationId = operationId;
                return this;
            }

            /**
             * <p>The operation status. Valid values:</p>
             * <ul>
             * <li>HUMAN_PROCESSING: Pending manual processing.</li>
             * <li>COMPLETED: Completed.</li>
             * <li>FAILED: Failed.</li>
             * <li>IN_PROGRESS: In progress.</li>
             * <li>RUNNING: Running.</li>
             * <li>TERMINATED: Terminated.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>COMPLETED</p>
             */
            public Builder operationState(String operationState) {
                this.operationState = operationState;
                return this;
            }

            /**
             * <p>The operation status. Valid values:</p>
             * <ul>
             * <li>HUMAN_PROCESSING</li>
             * <li>COMPLETED</li>
             * <li>FAILED</li>
             * <li>IN_PROGRESS</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>COMPLETED</p>
             */
            public Builder operationStatus(String operationStatus) {
                this.operationStatus = operationStatus;
                return this;
            }

            /**
             * <p>The operation type. Valid values:</p>
             * <ul>
             * <li>RELEASE_CLUSTER</li>
             * <li>CREATE_CLUSTER</li>
             * <li>DEPLOY_SERVICE_FOR_CREATE_CLUSTER</li>
             * <li>RESIZE_CLUSTER</li>
             * <li>ELASTIC_RELEASE_CLUSTER_HOST_GROUP_GRACEFULLY</li>
             * <li>ELASTIC_RELEASE_CLUSTER_HOST_GROUP</li>
             * <li>REPLACE_DISK</li>
             * <li>MODIFY_CLUSTER_SERVICE_CONFIG</li>
             * <li>CLUSTER_SERVICE_ACTION</li>
             * <li>REPLACE_DISK_FOR_ADMIN</li>
             * <li>RESTART_CLUSTER_HOST_GROUP</li>
             * <li>RESTART_CLUSTER_HOST</li>
             * <li>RESIZE_CLUSTER_DISK</li>
             * <li>RESIZE_HOST_DISK</li>
             * <li>CREATE_ORDER</li>
             * <li>QUERY_PRICE</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CREATE_CLUSTER</p>
             */
            public Builder operationType(String operationType) {
                this.operationType = operationType;
                return this;
            }

            /**
             * <p>The ID of the parent activity.</p>
             * 
             * <strong>example:</strong>
             * <p>9E3A7161-EB7B-172B-8D18-FFB06BA3****</p>
             */
            public Builder parentActivityId(String parentActivityId) {
                this.parentActivityId = parentActivityId;
                return this;
            }

            /**
             * <p>The current progress of the operation in percentage. Valid values: 0 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder progress(Integer progress) {
                this.progress = progress;
                return this;
            }

            /**
             * <p>The time when the operation started. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1628589439114</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The reason for the failure.</p>
             */
            public Builder stateChangeReason(StateChangeReason stateChangeReason) {
                this.stateChangeReason = stateChangeReason;
                return this;
            }

            /**
             * <p>The additional information about the operation status. For example, if a failed task exists, the value is EXIST_FAILED_TASK.</p>
             * 
             * <strong>example:</strong>
             * <p>EXIST_FAILED_TASK</p>
             */
            public Builder statusSummary(String statusSummary) {
                this.statusSummary = statusSummary;
                return this;
            }

            /**
             * <p>The list of supported operations.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;RETRY&quot;]</p>
             */
            public Builder supportActions(java.util.List<String> supportActions) {
                this.supportActions = supportActions;
                return this;
            }

            /**
             * <p>The resource instances.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;c-62096565bc9d****&quot;]</p>
             */
            public Builder targetResourceIds(String targetResourceIds) {
                this.targetResourceIds = targetResourceIds;
                return this;
            }

            /**
             * <p>The target resource type.</p>
             * 
             * <strong>example:</strong>
             * <p>cluster</p>
             */
            public Builder targetResourceType(String targetResourceType) {
                this.targetResourceType = targetResourceType;
                return this;
            }

            public Operations build() {
                return new Operations(this);
            } 

        } 

    }
}
