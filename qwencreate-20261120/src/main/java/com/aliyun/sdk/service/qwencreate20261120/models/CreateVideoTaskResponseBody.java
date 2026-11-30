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
 * {@link CreateVideoTaskResponseBody} extends {@link TeaModel}
 *
 * <p>CreateVideoTaskResponseBody</p>
 */
public class CreateVideoTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private CreateVideoTaskResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateVideoTaskResponseBody create() {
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

        private Builder(CreateVideoTaskResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The result code of the request processing. <code>OK</code> indicates that the call is successful, and the task progress is subject to data.taskStatus. If the call fails, the corresponding error code is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The video generation task information, including the task ID, task type, current status, and submission time. The value is <code>null</code> if the call fails.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The result description of the API call. The value is <code>SUCCESS</code> if the call is successful, or the cause of failure if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID of the API call. Provide this value when troubleshooting call issues. To query the task progress, use data.taskId.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-request-001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateVideoTaskResponseBody build() {
            return new CreateVideoTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateVideoTaskResponseBody} extends {@link TeaModel}
     *
     * <p>CreateVideoTaskResponseBody</p>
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
             * <p>The error code when the task execution fails, which is used to locate the cause of the task failure. The top-level code indicates the result of the API call. For the task status, see data.taskStatus.</p>
             * 
             * <strong>example:</strong>
             * <p>InvalidParameter</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The task end time in ISO 8601 format with the time zone offset, such as <code>2026-11-20T20:01:00+08:00</code>. This parameter can be empty if the task has not ended.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-20T20:01:00+08:00</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The cause description when the task execution fails. You can use this parameter together with data.code for troubleshooting. The top-level message describes the result of the API call.</p>
             * 
             * <strong>example:</strong>
             * <p>Input material URL is unavailable or expired</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The task submission time in ISO 8601 format with the UTC+8 time zone offset, such as <code>2026-11-19T00:00:00+08:00</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-19T00:00:00+08:00</p>
             */
            public Builder submitTime(String submitTime) {
                this.submitTime = submitTime;
                return this;
            }

            /**
             * <p>The task ID. When calling GetGenerationTask, pass this value as taskId to query the task progress and generation results.</p>
             * 
             * <strong>example:</strong>
             * <p>tsk_8a7247f39b2c4d80a6e51c70fd93b142</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The task status. Valid values: <code>PENDING</code> for waiting to be processed, <code>RUNNING</code> for processing, <code>SUCCEEDED</code> for success, <code>FAILED</code> for failure, and <code>CANCELED</code> for canceled.</p>
             * 
             * <strong>example:</strong>
             * <p>FAILED</p>
             */
            public Builder taskStatus(String taskStatus) {
                this.taskStatus = taskStatus;
                return this;
            }

            /**
             * <p>The task type. For video generation tasks created by this operation, the value is <code>VIDEO_GENERATION</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>VIDEO_GENERATION</p>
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
