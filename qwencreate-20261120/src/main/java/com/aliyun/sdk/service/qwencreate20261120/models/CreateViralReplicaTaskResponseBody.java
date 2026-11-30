// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwencreate20261120.models;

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
 * {@link CreateViralReplicaTaskResponseBody} extends {@link TeaModel}
 *
 * <p>CreateViralReplicaTaskResponseBody</p>
 */
public class CreateViralReplicaTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private CreateViralReplicaTaskResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateViralReplicaTaskResponseBody create() {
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
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateViralReplicaTaskResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The result code of the request processing. OK indicates that the call is successful, and the task progress is subject to data.taskStatus. If the call fails, the corresponding error code is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The information about the viral video replication task created in this call, including the task ID and current status. If the task has failed, this object may also contain the task error details. The value is null if the call fails.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The result description of the API call. The value is SUCCESS if the call is successful, or the cause of the failure if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID of the API call. Provide this value when you troubleshoot call issues. To query the task progress, use data.taskId.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-request-001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateViralReplicaTaskResponseBody build() {
            return new CreateViralReplicaTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateViralReplicaTaskResponseBody} extends {@link TeaModel}
     *
     * <p>CreateViralReplicaTaskResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("submitTime")
        private String submitTime;

        @com.aliyun.core.annotation.NameInMap("taskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("taskStatus")
        private String taskStatus;

        @com.aliyun.core.annotation.NameInMap("taskType")
        private String taskType;

        private Data(Builder builder) {
            this.code = builder.code;
            this.endTime = builder.endTime;
            this.message = builder.message;
            this.submitTime = builder.submitTime;
            this.taskId = builder.taskId;
            this.taskStatus = builder.taskStatus;
            this.taskType = builder.taskType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return submitTime
         */
        public String getSubmitTime() {
            return this.submitTime;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return taskStatus
         */
        public String getTaskStatus() {
            return this.taskStatus;
        }

        /**
         * @return taskType
         */
        public String getTaskType() {
            return this.taskType;
        }

        public static final class Builder {
            private String code; 
            private String endTime; 
            private String message; 
            private String submitTime; 
            private String taskId; 
            private String taskStatus; 
            private String taskType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.code = model.code;
                this.endTime = model.endTime;
                this.message = model.message;
                this.submitTime = model.submitTime;
                this.taskId = model.taskId;
                this.taskStatus = model.taskStatus;
                this.taskType = model.taskType;
            } 

            /**
             * <p>The task-level error code. This parameter is returned when an error occurs during task processing and an error code is available. You can use this parameter together with message in the same object for troubleshooting.</p>
             * 
             * <strong>example:</strong>
             * <p>InvalidParameter</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The task end time in ISO 8601 format with the UTC+8 time zone offset. This parameter is omitted if the task has not ended.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-20T20:01:00+08:00</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The task-level error description. This parameter is returned when error details are available to explain the cause of the replication task failure.</p>
             * 
             * <strong>example:</strong>
             * <p>Input material URL is unavailable or expired</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The task submission time in ISO 8601 format with the UTC+8 time zone offset, such as 2026-11-19T00:00:00+08:00.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-20T20:00:00+08:00</p>
             */
            public Builder submitTime(String submitTime) {
                this.submitTime = submitTime;
                return this;
            }

            /**
             * <p>The task ID. When you call GetGenerationTask, pass this value as taskId to query the task progress and generation results.</p>
             * 
             * <strong>example:</strong>
             * <p>task_example_001</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The task status. PENDING indicates that the task is waiting to be processed. RUNNING indicates that the task is being processed. SUCCEEDED indicates that the task is successful. FAILED indicates that the task failed. CANCELED indicates that the task is canceled.</p>
             * 
             * <strong>example:</strong>
             * <p>FAILED</p>
             */
            public Builder taskStatus(String taskStatus) {
                this.taskStatus = taskStatus;
                return this;
            }

            /**
             * <p>The task type. For a viral video replication task created by this operation, the value is VIRAL_REPLICA.</p>
             * 
             * <strong>example:</strong>
             * <p>VIRAL_REPLICA</p>
             */
            public Builder taskType(String taskType) {
                this.taskType = taskType;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
