// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.elasticsearch20170613.models;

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
 * {@link ListActionRecordsResponseBody} extends {@link TeaModel}
 *
 * <p>ListActionRecordsResponseBody</p>
 */
public class ListActionRecordsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private java.util.List<Result> result;

    private ListActionRecordsResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.result = builder.result;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListActionRecordsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return result
     */
    public java.util.List<Result> getResult() {
        return this.result;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<Result> result; 

        private Builder() {
        } 

        private Builder(ListActionRecordsResponseBody model) {
            this.requestId = model.requestId;
            this.result = model.result;
        } 

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>5FFD9ED4-C2EC-4E89-B22B-1ACB6F******</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of instance change records.</p>
         */
        public Builder result(java.util.List<Result> result) {
            this.result = result;
            return this;
        }

        public ListActionRecordsResponseBody build() {
            return new ListActionRecordsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListActionRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>ListActionRecordsResponseBody</p>
     */
    public static class SubStatusInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("completeNodeCount")
        private Integer completeNodeCount;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("exception")
        private String exception;

        @com.aliyun.core.annotation.NameInMap("latencyMills")
        private Long latencyMills;

        @com.aliyun.core.annotation.NameInMap("nodeCount")
        private Integer nodeCount;

        @com.aliyun.core.annotation.NameInMap("process")
        private String process;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("stateType")
        private String stateType;

        @com.aliyun.core.annotation.NameInMap("subState")
        private String subState;

        private SubStatusInfo(Builder builder) {
            this.completeNodeCount = builder.completeNodeCount;
            this.endTime = builder.endTime;
            this.exception = builder.exception;
            this.latencyMills = builder.latencyMills;
            this.nodeCount = builder.nodeCount;
            this.process = builder.process;
            this.startTime = builder.startTime;
            this.stateType = builder.stateType;
            this.subState = builder.subState;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SubStatusInfo create() {
            return builder().build();
        }

        /**
         * @return completeNodeCount
         */
        public Integer getCompleteNodeCount() {
            return this.completeNodeCount;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return exception
         */
        public String getException() {
            return this.exception;
        }

        /**
         * @return latencyMills
         */
        public Long getLatencyMills() {
            return this.latencyMills;
        }

        /**
         * @return nodeCount
         */
        public Integer getNodeCount() {
            return this.nodeCount;
        }

        /**
         * @return process
         */
        public String getProcess() {
            return this.process;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return stateType
         */
        public String getStateType() {
            return this.stateType;
        }

        /**
         * @return subState
         */
        public String getSubState() {
            return this.subState;
        }

        public static final class Builder {
            private Integer completeNodeCount; 
            private Long endTime; 
            private String exception; 
            private Long latencyMills; 
            private Integer nodeCount; 
            private String process; 
            private Long startTime; 
            private String stateType; 
            private String subState; 

            private Builder() {
            } 

            private Builder(SubStatusInfo model) {
                this.completeNodeCount = model.completeNodeCount;
                this.endTime = model.endTime;
                this.exception = model.exception;
                this.latencyMills = model.latencyMills;
                this.nodeCount = model.nodeCount;
                this.process = model.process;
                this.startTime = model.startTime;
                this.stateType = model.stateType;
                this.subState = model.subState;
            } 

            /**
             * <p>The number of completed nodes in the sub-phase.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder completeNodeCount(Integer completeNodeCount) {
                this.completeNodeCount = completeNodeCount;
                return this;
            }

            /**
             * <p>The end time of the sub-phase. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225650000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The exception information that occurred in the sub-phase.</p>
             * 
             * <strong>example:</strong>
             * <p>Task execution timed out.</p>
             */
            public Builder exception(String exception) {
                this.exception = exception;
                return this;
            }

            /**
             * <p>The time elapsed for the sub-phase, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder latencyMills(Long latencyMills) {
                this.latencyMills = latencyMills;
                return this;
            }

            /**
             * <p>The total number of nodes involved in the sub-phase.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder nodeCount(Integer nodeCount) {
                this.nodeCount = nodeCount;
                return this;
            }

            /**
             * <p>The completion progress of the sub-phase, represented as a percentage string.</p>
             * 
             * <strong>example:</strong>
             * <p>100%</p>
             */
            public Builder process(String process) {
                this.process = process;
                return this;
            }

            /**
             * <p>The start time of the sub-phase. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225610000</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The current change status of the sub-phase.</p>
             * 
             * <strong>example:</strong>
             * <p>FINISHED</p>
             */
            public Builder stateType(String stateType) {
                this.stateType = stateType;
                return this;
            }

            /**
             * <p>The name of the sub-phase.</p>
             * 
             * <strong>example:</strong>
             * <p>clusterStateWait</p>
             */
            public Builder subState(String subState) {
                this.subState = subState;
                return this;
            }

            public SubStatusInfo build() {
                return new SubStatusInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListActionRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>ListActionRecordsResponseBody</p>
     */
    public static class StatusInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("completeNodeCount")
        private Integer completeNodeCount;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("exception")
        private String exception;

        @com.aliyun.core.annotation.NameInMap("latencyMills")
        private Long latencyMills;

        @com.aliyun.core.annotation.NameInMap("nodeCount")
        private Integer nodeCount;

        @com.aliyun.core.annotation.NameInMap("process")
        private String process;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("stateType")
        private String stateType;

        @com.aliyun.core.annotation.NameInMap("subState")
        private String subState;

        @com.aliyun.core.annotation.NameInMap("subStatusInfo")
        private java.util.List<SubStatusInfo> subStatusInfo;

        private StatusInfo(Builder builder) {
            this.completeNodeCount = builder.completeNodeCount;
            this.endTime = builder.endTime;
            this.exception = builder.exception;
            this.latencyMills = builder.latencyMills;
            this.nodeCount = builder.nodeCount;
            this.process = builder.process;
            this.startTime = builder.startTime;
            this.stateType = builder.stateType;
            this.subState = builder.subState;
            this.subStatusInfo = builder.subStatusInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StatusInfo create() {
            return builder().build();
        }

        /**
         * @return completeNodeCount
         */
        public Integer getCompleteNodeCount() {
            return this.completeNodeCount;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return exception
         */
        public String getException() {
            return this.exception;
        }

        /**
         * @return latencyMills
         */
        public Long getLatencyMills() {
            return this.latencyMills;
        }

        /**
         * @return nodeCount
         */
        public Integer getNodeCount() {
            return this.nodeCount;
        }

        /**
         * @return process
         */
        public String getProcess() {
            return this.process;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return stateType
         */
        public String getStateType() {
            return this.stateType;
        }

        /**
         * @return subState
         */
        public String getSubState() {
            return this.subState;
        }

        /**
         * @return subStatusInfo
         */
        public java.util.List<SubStatusInfo> getSubStatusInfo() {
            return this.subStatusInfo;
        }

        public static final class Builder {
            private Integer completeNodeCount; 
            private Long endTime; 
            private String exception; 
            private Long latencyMills; 
            private Integer nodeCount; 
            private String process; 
            private Long startTime; 
            private String stateType; 
            private String subState; 
            private java.util.List<SubStatusInfo> subStatusInfo; 

            private Builder() {
            } 

            private Builder(StatusInfo model) {
                this.completeNodeCount = model.completeNodeCount;
                this.endTime = model.endTime;
                this.exception = model.exception;
                this.latencyMills = model.latencyMills;
                this.nodeCount = model.nodeCount;
                this.process = model.process;
                this.startTime = model.startTime;
                this.stateType = model.stateType;
                this.subState = model.subState;
                this.subStatusInfo = model.subStatusInfo;
            } 

            /**
             * <p>The number of completed nodes in the phase.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder completeNodeCount(Integer completeNodeCount) {
                this.completeNodeCount = completeNodeCount;
                return this;
            }

            /**
             * <p>The end time of the phase. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225660000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The exception information that occurred in the phase.</p>
             * 
             * <strong>example:</strong>
             * <p>Task execution timed out.</p>
             */
            public Builder exception(String exception) {
                this.exception = exception;
                return this;
            }

            /**
             * <p>The time elapsed for the phase, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder latencyMills(Long latencyMills) {
                this.latencyMills = latencyMills;
                return this;
            }

            /**
             * <p>The total number of nodes involved in the phase.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder nodeCount(Integer nodeCount) {
                this.nodeCount = nodeCount;
                return this;
            }

            /**
             * <p>The completion progress of the phase, represented as a percentage string.</p>
             * 
             * <strong>example:</strong>
             * <p>100%</p>
             */
            public Builder process(String process) {
                this.process = process;
                return this;
            }

            /**
             * <p>The start time of the phase. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225600000</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The current change status of the phase.</p>
             * 
             * <strong>example:</strong>
             * <p>FINISHED</p>
             */
            public Builder stateType(String stateType) {
                this.stateType = stateType;
                return this;
            }

            /**
             * <p>The name of the phase.</p>
             * 
             * <strong>example:</strong>
             * <p>rolling</p>
             */
            public Builder subState(String subState) {
                this.subState = subState;
                return this;
            }

            /**
             * <p>The list of status details for the sub-phases included in the current phase.</p>
             */
            public Builder subStatusInfo(java.util.List<SubStatusInfo> subStatusInfo) {
                this.subStatusInfo = subStatusInfo;
                return this;
            }

            public StatusInfo build() {
                return new StatusInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListActionRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>ListActionRecordsResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("actionName")
        private String actionName;

        @com.aliyun.core.annotation.NameInMap("actionParams")
        private java.util.Map<String, ?> actionParams;

        @com.aliyun.core.annotation.NameInMap("actionResultAccessList")
        private java.util.List<String> actionResultAccessList;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("metaNow")
        private String metaNow;

        @com.aliyun.core.annotation.NameInMap("metaOld")
        private String metaOld;

        @com.aliyun.core.annotation.NameInMap("ownerId")
        private String ownerId;

        @com.aliyun.core.annotation.NameInMap("process")
        private String process;

        @com.aliyun.core.annotation.NameInMap("recordDiff")
        private java.util.Map<String, ?> recordDiff;

        @com.aliyun.core.annotation.NameInMap("recordIds")
        private java.util.List<String> recordIds;

        @com.aliyun.core.annotation.NameInMap("requestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("stateType")
        private String stateType;

        @com.aliyun.core.annotation.NameInMap("statusInfo")
        private java.util.List<StatusInfo> statusInfo;

        @com.aliyun.core.annotation.NameInMap("userId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("userInfo")
        private String userInfo;

        @com.aliyun.core.annotation.NameInMap("userType")
        private String userType;

        private Result(Builder builder) {
            this.actionName = builder.actionName;
            this.actionParams = builder.actionParams;
            this.actionResultAccessList = builder.actionResultAccessList;
            this.endTime = builder.endTime;
            this.instanceId = builder.instanceId;
            this.metaNow = builder.metaNow;
            this.metaOld = builder.metaOld;
            this.ownerId = builder.ownerId;
            this.process = builder.process;
            this.recordDiff = builder.recordDiff;
            this.recordIds = builder.recordIds;
            this.requestId = builder.requestId;
            this.startTime = builder.startTime;
            this.stateType = builder.stateType;
            this.statusInfo = builder.statusInfo;
            this.userId = builder.userId;
            this.userInfo = builder.userInfo;
            this.userType = builder.userType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return actionName
         */
        public String getActionName() {
            return this.actionName;
        }

        /**
         * @return actionParams
         */
        public java.util.Map<String, ?> getActionParams() {
            return this.actionParams;
        }

        /**
         * @return actionResultAccessList
         */
        public java.util.List<String> getActionResultAccessList() {
            return this.actionResultAccessList;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return metaNow
         */
        public String getMetaNow() {
            return this.metaNow;
        }

        /**
         * @return metaOld
         */
        public String getMetaOld() {
            return this.metaOld;
        }

        /**
         * @return ownerId
         */
        public String getOwnerId() {
            return this.ownerId;
        }

        /**
         * @return process
         */
        public String getProcess() {
            return this.process;
        }

        /**
         * @return recordDiff
         */
        public java.util.Map<String, ?> getRecordDiff() {
            return this.recordDiff;
        }

        /**
         * @return recordIds
         */
        public java.util.List<String> getRecordIds() {
            return this.recordIds;
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return stateType
         */
        public String getStateType() {
            return this.stateType;
        }

        /**
         * @return statusInfo
         */
        public java.util.List<StatusInfo> getStatusInfo() {
            return this.statusInfo;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return userInfo
         */
        public String getUserInfo() {
            return this.userInfo;
        }

        /**
         * @return userType
         */
        public String getUserType() {
            return this.userType;
        }

        public static final class Builder {
            private String actionName; 
            private java.util.Map<String, ?> actionParams; 
            private java.util.List<String> actionResultAccessList; 
            private Long endTime; 
            private String instanceId; 
            private String metaNow; 
            private String metaOld; 
            private String ownerId; 
            private String process; 
            private java.util.Map<String, ?> recordDiff; 
            private java.util.List<String> recordIds; 
            private String requestId; 
            private Long startTime; 
            private String stateType; 
            private java.util.List<StatusInfo> statusInfo; 
            private String userId; 
            private String userInfo; 
            private String userType; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.actionName = model.actionName;
                this.actionParams = model.actionParams;
                this.actionResultAccessList = model.actionResultAccessList;
                this.endTime = model.endTime;
                this.instanceId = model.instanceId;
                this.metaNow = model.metaNow;
                this.metaOld = model.metaOld;
                this.ownerId = model.ownerId;
                this.process = model.process;
                this.recordDiff = model.recordDiff;
                this.recordIds = model.recordIds;
                this.requestId = model.requestId;
                this.startTime = model.startTime;
                this.stateType = model.stateType;
                this.statusInfo = model.statusInfo;
                this.userId = model.userId;
                this.userInfo = model.userInfo;
                this.userType = model.userType;
            } 

            /**
             * <p>The name of the operation that triggered the change.</p>
             * 
             * <strong>example:</strong>
             * <p>RestartInstance</p>
             */
            public Builder actionName(String actionName) {
                this.actionName = actionName;
                return this;
            }

            /**
             * <p>The parameters used for the change.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;force&quot;:&quot;true&quot;}</p>
             */
            public Builder actionParams(java.util.Map<String, ?> actionParams) {
                this.actionParams = actionParams;
                return this;
            }

            /**
             * <p>The list of internal processing paths used to obtain the final status of the change.</p>
             */
            public Builder actionResultAccessList(java.util.List<String> actionResultAccessList) {
                this.actionResultAccessList = actionResultAccessList;
                return this;
            }

            /**
             * <p>The end time of the change. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225660000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The ID of the Elasticsearch instance where the change occurred.</p>
             * 
             * <strong>example:</strong>
             * <p>es-cn-nif24adwc0082****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The instance information after the change, represented as a JSON string.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;192.0.2.1&quot;,&quot;198.51.100.2&quot;,&quot;203.0.113.3&quot;]</p>
             */
            public Builder metaNow(String metaNow) {
                this.metaNow = metaNow;
                return this;
            }

            /**
             * <p>The instance information before the change, represented as a JSON string.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;192.0.2.1/32&quot;,&quot;198.51.100.2/32&quot;,&quot;203.0.113.3/32&quot;]</p>
             */
            public Builder metaOld(String metaOld) {
                this.metaOld = metaOld;
                return this;
            }

            /**
             * <p>The ID of the Alibaba Cloud account to which the account that triggered the change belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder ownerId(String ownerId) {
                this.ownerId = ownerId;
                return this;
            }

            /**
             * <p>The progress of the change, represented as a percentage string.</p>
             * 
             * <strong>example:</strong>
             * <p>100%</p>
             */
            public Builder process(String process) {
                this.process = process;
                return this;
            }

            /**
             * <p>The field differences before and after the change.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;nodeAmount&quot;:{&quot;old&quot;:&quot;2&quot;,&quot;now&quot;:&quot;3&quot;}}</p>
             */
            public Builder recordDiff(java.util.Map<String, ?> recordDiff) {
                this.recordDiff = recordDiff;
                return this;
            }

            /**
             * <p>The list of associated asynchronous task or change order IDs for internal processing pipelines.</p>
             */
            public Builder recordIds(java.util.List<String> recordIds) {
                this.recordIds = recordIds;
                return this;
            }

            /**
             * <p>The ID of the request that triggered the change.</p>
             * 
             * <strong>example:</strong>
             * <p>request-123</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The start time of the change. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225600000</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The current status of the change.</p>
             * 
             * <strong>example:</strong>
             * <p>FINISHED</p>
             */
            public Builder stateType(String stateType) {
                this.stateType = stateType;
                return this;
            }

            /**
             * <p>The list of status details for each phase of the change.</p>
             */
            public Builder statusInfo(java.util.List<StatusInfo> statusInfo) {
                this.statusInfo = statusInfo;
                return this;
            }

            /**
             * <p>The ID of the user that triggered the change.</p>
             * 
             * <strong>example:</strong>
             * <p>user-123</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The additional user information for internal calls, represented as a JSON string.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;innerapi&quot;:true}</p>
             */
            public Builder userInfo(String userInfo) {
                this.userInfo = userInfo;
                return this;
            }

            /**
             * <p>The type of the account that triggered the change.</p>
             * 
             * <strong>example:</strong>
             * <p>customer</p>
             */
            public Builder userType(String userType) {
                this.userType = userType;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
}
