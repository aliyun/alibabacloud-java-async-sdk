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
 * {@link Operation} extends {@link TeaModel}
 *
 * <p>Operation</p>
 */
public class Operation extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    private String clusterId;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.NameInMap("OperationId")
    private String operationId;

    @com.aliyun.core.annotation.NameInMap("OperationState")
    private String operationState;

    @com.aliyun.core.annotation.NameInMap("OperationType")
    private String operationType;

    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    @com.aliyun.core.annotation.NameInMap("StateChangeReason")
    private OperationStateChangeReason stateChangeReason;

    private Operation(Builder builder) {
        this.clusterId = builder.clusterId;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.endTime = builder.endTime;
        this.operationId = builder.operationId;
        this.operationState = builder.operationState;
        this.operationType = builder.operationType;
        this.startTime = builder.startTime;
        this.stateChangeReason = builder.stateChangeReason;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Operation create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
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
     * @return operationType
     */
    public String getOperationType() {
        return this.operationType;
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
    public OperationStateChangeReason getStateChangeReason() {
        return this.stateChangeReason;
    }

    public static final class Builder {
        private String clusterId; 
        private Long createTime; 
        private String description; 
        private Long endTime; 
        private String operationId; 
        private String operationState; 
        private String operationType; 
        private Long startTime; 
        private OperationStateChangeReason stateChangeReason; 

        private Builder() {
        } 

        private Builder(Operation model) {
            this.clusterId = model.clusterId;
            this.createTime = model.createTime;
            this.description = model.description;
            this.endTime = model.endTime;
            this.operationId = model.operationId;
            this.operationState = model.operationState;
            this.operationType = model.operationType;
            this.startTime = model.startTime;
            this.stateChangeReason = model.stateChangeReason;
        } 

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c-b933c5aac8fe****</p>
         */
        public Builder clusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The creation time.</p>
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
         * <p>The end time.</p>
         * 
         * <strong>example:</strong>
         * <p>1628589439114</p>
         */
        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The operation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>op-13c37a77c505****</p>
         */
        public Builder operationId(String operationId) {
            this.operationId = operationId;
            return this;
        }

        /**
         * <p>The operation state. Valid values:</p>
         * <ul>
         * <li>IN_PROGRESS: in progress</li>
         * <li>COMPLETED: completed</li>
         * <li>HUMAN_PROCESSING: manual intervention</li>
         * <li>FAILED: failed</li>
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
         * <p>The operation type.</p>
         * 
         * <strong>example:</strong>
         * <p>CREATE_CLUSTER</p>
         */
        public Builder operationType(String operationType) {
            this.operationType = operationType;
            return this;
        }

        /**
         * <p>The start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1628589439114</p>
         */
        public Builder startTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The reason for the operation state change.</p>
         */
        public Builder stateChangeReason(OperationStateChangeReason stateChangeReason) {
            this.stateChangeReason = stateChangeReason;
            return this;
        }

        public Operation build() {
            return new Operation(this);
        } 

    } 

}
