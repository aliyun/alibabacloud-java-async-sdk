// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpBatchCreateTasksResponseBody} extends {@link TeaModel}
 *
 * <p>SddpBatchCreateTasksResponseBody</p>
 */
public class SddpBatchCreateTasksResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FailedCount")
    private Integer failedCount;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SuccessCount")
    private Integer successCount;

    private SddpBatchCreateTasksResponseBody(Builder builder) {
        this.failedCount = builder.failedCount;
        this.items = builder.items;
        this.requestId = builder.requestId;
        this.successCount = builder.successCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpBatchCreateTasksResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return failedCount
     */
    public Integer getFailedCount() {
        return this.failedCount;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return successCount
     */
    public Integer getSuccessCount() {
        return this.successCount;
    }

    public static final class Builder {
        private Integer failedCount; 
        private java.util.List<Items> items; 
        private String requestId; 
        private Integer successCount; 

        private Builder() {
        } 

        private Builder(SddpBatchCreateTasksResponseBody model) {
            this.failedCount = model.failedCount;
            this.items = model.items;
            this.requestId = model.requestId;
            this.successCount = model.successCount;
        } 

        /**
         * <p>The number of buckets for which task creation failed.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder failedCount(Integer failedCount) {
            this.failedCount = failedCount;
            return this;
        }

        /**
         * <p>The processing results of each bucket, returned in the same order as the input in BucketList.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used to query the call history.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The number of buckets that were successfully processed, including buckets for which an existing task ID is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder successCount(Integer successCount) {
            this.successCount = successCount;
            return this;
        }

        public SddpBatchCreateTasksResponseBody build() {
            return new SddpBatchCreateTasksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpBatchCreateTasksResponseBody} extends {@link TeaModel}
     *
     * <p>SddpBatchCreateTasksResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BucketName")
        private String bucketName;

        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("Success")
        private Boolean success;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private Long taskId;

        private Items(Builder builder) {
            this.bucketName = builder.bucketName;
            this.code = builder.code;
            this.message = builder.message;
            this.success = builder.success;
            this.taskId = builder.taskId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return bucketName
         */
        public String getBucketName() {
            return this.bucketName;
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
         * @return success
         */
        public Boolean getSuccess() {
            return this.success;
        }

        /**
         * @return taskId
         */
        public Long getTaskId() {
            return this.taskId;
        }

        public static final class Builder {
            private String bucketName; 
            private String code; 
            private String message; 
            private Boolean success; 
            private Long taskId; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.bucketName = model.bucketName;
                this.code = model.code;
                this.message = model.message;
                this.success = model.success;
                this.taskId = model.taskId;
            } 

            /**
             * <p>The name of the OSS bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>example-archive</p>
             */
            public Builder bucketName(String bucketName) {
                this.bucketName = bucketName;
                return this;
            }

            /**
             * <p>The error code returned when the bucket fails to be processed.</p>
             * 
             * <strong>example:</strong>
             * <p>oss_task_create_failed</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The error message returned when the bucket fails to be processed.</p>
             * 
             * <strong>example:</strong>
             * <p>The OSS task could not be created. Please retry.</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>Indicates whether the bucket was successfully processed. A value of true indicates that a task ID is returned. A value of false indicates that the processing failed.</p>
             */
            public Builder success(Boolean success) {
                this.success = success;
                return this;
            }

            /**
             * <p>The task ID returned when the processing is successful. You can use it to query or manage the task for the bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>452801</p>
             */
            public Builder taskId(Long taskId) {
                this.taskId = taskId;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
