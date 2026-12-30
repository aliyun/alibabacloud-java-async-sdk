// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr_serverless_spark20230808.models;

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
 * {@link GetWorkspaceOperationResponseBody} extends {@link TeaModel}
 *
 * <p>GetWorkspaceOperationResponseBody</p>
 */
public class GetWorkspaceOperationResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("operation")
    private Operation operation;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetWorkspaceOperationResponseBody(Builder builder) {
        this.operation = builder.operation;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetWorkspaceOperationResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return operation
     */
    public Operation getOperation() {
        return this.operation;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Operation operation; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetWorkspaceOperationResponseBody model) {
            this.operation = model.operation;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The workspace operation details.</p>
         */
        public Builder operation(Operation operation) {
            this.operation = operation;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetWorkspaceOperationResponseBody build() {
            return new GetWorkspaceOperationResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetWorkspaceOperationResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceOperationResponseBody</p>
     */
    public static class StateChangeReason extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        private StateChangeReason(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StateChangeReason create() {
            return builder().build();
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

        public static final class Builder {
            private String code; 
            private String message; 

            private Builder() {
            } 

            private Builder(StateChangeReason model) {
                this.code = model.code;
                this.message = model.message;
            } 

            /**
             * <p>The error code.</p>
             * 
             * <strong>example:</strong>
             * <p>RESOURCE_EXHAUSTED</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>cu is out of range</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            public StateChangeReason build() {
                return new StateChangeReason(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceOperationResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceOperationResponseBody</p>
     */
    public static class Operation extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("failReason")
        private String failReason;

        @com.aliyun.core.annotation.NameInMap("operationData")
        private String operationData;

        @com.aliyun.core.annotation.NameInMap("operationId")
        private String operationId;

        @com.aliyun.core.annotation.NameInMap("operationType")
        private String operationType;

        @com.aliyun.core.annotation.NameInMap("resourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("stateChangeReason")
        private StateChangeReason stateChangeReason;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("workspaceId")
        private String workspaceId;

        private Operation(Builder builder) {
            this.description = builder.description;
            this.endTime = builder.endTime;
            this.failReason = builder.failReason;
            this.operationData = builder.operationData;
            this.operationId = builder.operationId;
            this.operationType = builder.operationType;
            this.resourceType = builder.resourceType;
            this.startTime = builder.startTime;
            this.stateChangeReason = builder.stateChangeReason;
            this.status = builder.status;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Operation create() {
            return builder().build();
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
         * @return failReason
         */
        public String getFailReason() {
            return this.failReason;
        }

        /**
         * @return operationData
         */
        public String getOperationData() {
            return this.operationData;
        }

        /**
         * @return operationId
         */
        public String getOperationId() {
            return this.operationId;
        }

        /**
         * @return operationType
         */
        public String getOperationType() {
            return this.operationType;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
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
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public static final class Builder {
            private String description; 
            private Long endTime; 
            private String failReason; 
            private String operationData; 
            private String operationId; 
            private String operationType; 
            private String resourceType; 
            private Long startTime; 
            private StateChangeReason stateChangeReason; 
            private String status; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(Operation model) {
                this.description = model.description;
                this.endTime = model.endTime;
                this.failReason = model.failReason;
                this.operationData = model.operationData;
                this.operationId = model.operationId;
                this.operationType = model.operationType;
                this.resourceType = model.resourceType;
                this.startTime = model.startTime;
                this.stateChangeReason = model.stateChangeReason;
                this.status = model.status;
                this.workspaceId = model.workspaceId;
            } 

            /**
             * <p>The description of the operation.</p>
             * 
             * <strong>example:</strong>
             * <p>for create workspace</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The end time of the operation.</p>
             * 
             * <strong>example:</strong>
             * <p>1689055247375</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The failure reason.</p>
             * 
             * <strong>example:</strong>
             * <p>cu is out of range</p>
             */
            public Builder failReason(String failReason) {
                this.failReason = failReason;
                return this;
            }

            /**
             * <p>The operation details.</p>
             * 
             * <strong>example:</strong>
             * <p>others</p>
             */
            public Builder operationData(String operationData) {
                this.operationData = operationData;
                return this;
            }

            /**
             * <p>The operation ID.</p>
             * 
             * <strong>example:</strong>
             * <p>op-******</p>
             */
            public Builder operationId(String operationId) {
                this.operationId = operationId;
                return this;
            }

            /**
             * <p>The operation type.</p>
             * 
             * <strong>example:</strong>
             * <p>create_workspace</p>
             */
            public Builder operationType(String operationType) {
                this.operationType = operationType;
                return this;
            }

            /**
             * <p>The resource type.</p>
             * 
             * <strong>example:</strong>
             * <p>workspace</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The start time of the operation.</p>
             * 
             * <strong>example:</strong>
             * <p>1689055247375</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The reason for the status change.</p>
             */
            public Builder stateChangeReason(StateChangeReason stateChangeReason) {
                this.stateChangeReason = stateChangeReason;
                return this;
            }

            /**
             * <p>The status of the operation.</p>
             * 
             * <strong>example:</strong>
             * <p>RUNNING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>w-******</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            public Operation build() {
                return new Operation(this);
            } 

        } 

    }
}
