// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GetRdGlobalOnceTaskResultInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetRdGlobalOnceTaskResultInfoResponseBody</p>
 */
public class GetRdGlobalOnceTaskResultInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CollectTime")
    private Long collectTime;

    @com.aliyun.core.annotation.NameInMap("FinishCount")
    private Integer finishCount;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("TaskInfo")
    private TaskInfo taskInfo;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private GetRdGlobalOnceTaskResultInfoResponseBody(Builder builder) {
        this.collectTime = builder.collectTime;
        this.finishCount = builder.finishCount;
        this.requestId = builder.requestId;
        this.taskId = builder.taskId;
        this.taskInfo = builder.taskInfo;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetRdGlobalOnceTaskResultInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return collectTime
     */
    public Long getCollectTime() {
        return this.collectTime;
    }

    /**
     * @return finishCount
     */
    public Integer getFinishCount() {
        return this.finishCount;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return taskInfo
     */
    public TaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Long collectTime; 
        private Integer finishCount; 
        private String requestId; 
        private String taskId; 
        private TaskInfo taskInfo; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(GetRdGlobalOnceTaskResultInfoResponseBody model) {
            this.collectTime = model.collectTime;
            this.finishCount = model.finishCount;
            this.requestId = model.requestId;
            this.taskId = model.taskId;
            this.taskInfo = model.taskInfo;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The start time of the task. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1671184531000</p>
         */
        public Builder collectTime(Long collectTime) {
            this.collectTime = collectTime;
            return this;
        }

        /**
         * <p>The number of completed subtasks for member accounts.</p>
         * 
         * <strong>example:</strong>
         * <p>47</p>
         */
        public Builder finishCount(Integer finishCount) {
            this.finishCount = finishCount;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>CE500770-42D3-442E-9DDD-156E0F9F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the global task (root task). The value is a 32-character hexadecimal string.</p>
         * 
         * <strong>example:</strong>
         * <p>9dfa3a7eb9547781632785b49003****</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The task information object.</p>
         */
        public Builder taskInfo(TaskInfo taskInfo) {
            this.taskInfo = taskInfo;
            return this;
        }

        /**
         * <p>The total number of subtasks for the global task, which is the number of managed member accounts covered by the task.</p>
         * 
         * <strong>example:</strong>
         * <p>44</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public GetRdGlobalOnceTaskResultInfoResponseBody build() {
            return new GetRdGlobalOnceTaskResultInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetRdGlobalOnceTaskResultInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetRdGlobalOnceTaskResultInfoResponseBody</p>
     */
    public static class TaskInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private TaskInfo(Builder builder) {
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TaskInfo create() {
            return builder().build();
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String status; 

            private Builder() {
            } 

            private Builder(TaskInfo model) {
                this.status = model.status;
            } 

            /**
             * <p>The status of the root task. Valid values:</p>
             * <ul>
             * <li><strong>INIT</strong>: Pending.</li>
             * <li><strong>START</strong>: Started.</li>
             * <li><strong>PUSH_SUCCESS</strong>: Delivered.</li>
             * <li><strong>SUCCESS</strong>: Completed.</li>
             * <li><strong>FAIL</strong>: Failed.</li>
             * <li><strong>TIMEOUT</strong>: Timed out.</li>
             * <li><strong>CANCEL</strong>: Canceled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public TaskInfo build() {
                return new TaskInfo(this);
            } 

        } 

    }
}
