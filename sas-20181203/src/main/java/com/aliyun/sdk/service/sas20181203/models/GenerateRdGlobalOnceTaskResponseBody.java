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
 * {@link GenerateRdGlobalOnceTaskResponseBody} extends {@link TeaModel}
 *
 * <p>GenerateRdGlobalOnceTaskResponseBody</p>
 */
public class GenerateRdGlobalOnceTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CanCreate")
    private Boolean canCreate;

    @com.aliyun.core.annotation.NameInMap("CollectTime")
    private Long collectTime;

    @com.aliyun.core.annotation.NameInMap("FinishCount")
    private Integer finishCount;

    @com.aliyun.core.annotation.NameInMap("LastTask")
    private String lastTask;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private GenerateRdGlobalOnceTaskResponseBody(Builder builder) {
        this.canCreate = builder.canCreate;
        this.collectTime = builder.collectTime;
        this.finishCount = builder.finishCount;
        this.lastTask = builder.lastTask;
        this.requestId = builder.requestId;
        this.taskId = builder.taskId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GenerateRdGlobalOnceTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return canCreate
     */
    public Boolean getCanCreate() {
        return this.canCreate;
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
     * @return lastTask
     */
    public String getLastTask() {
        return this.lastTask;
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
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Boolean canCreate; 
        private Long collectTime; 
        private Integer finishCount; 
        private String lastTask; 
        private String requestId; 
        private String taskId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(GenerateRdGlobalOnceTaskResponseBody model) {
            this.canCreate = model.canCreate;
            this.collectTime = model.collectTime;
            this.finishCount = model.finishCount;
            this.lastTask = model.lastTask;
            this.requestId = model.requestId;
            this.taskId = model.taskId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>Indicates whether a new task can be created. This is a reserved response field. In the current version, the server does not populate the data object, and this field is always empty. The semantics of this field are derived from the shared task result model, where the field is set to true or false based on the runnability check in the general one-time task pipeline.</p>
         */
        public Builder canCreate(Boolean canCreate) {
            this.canCreate = canCreate;
            return this;
        }

        /**
         * <p>The time when the task was collected. The value is a UNIX timestamp in milliseconds. This is a reserved response field. In the current version, the server does not populate the data object, and this field is always empty. The semantics of this field are derived from the shared task result model, where the query operation GetRdGlobalOnceTaskResultInfo retrieves the startTime value of the root task in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1671184531000</p>
         */
        public Builder collectTime(Long collectTime) {
            this.collectTime = collectTime;
            return this;
        }

        /**
         * <p>The number of completed subtasks for member accounts. This is a reserved response field. In the current version, the server does not populate the data object, and this field is always empty. The semantics of this field are derived from the shared task result model, where the query pipeline retrieves the completeCount value of the root task.</p>
         * 
         * <strong>example:</strong>
         * <p>47</p>
         */
        public Builder finishCount(Integer finishCount) {
            this.finishCount = finishCount;
            return this;
        }

        /**
         * <p>A reserved response field. In the current version, the server does not populate this field, and it is always empty.</p>
         * 
         * <strong>example:</strong>
         * <p>38730bb078f4a1461d4ed283994c****</p>
         */
        public Builder lastTask(String lastTask) {
            this.lastTask = lastTask;
            return this;
        }

        /**
         * <p>The ID of the request. The ID is a unique identifier generated by Alibaba Cloud for the request and can be used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>CE500770-42D3-442E-9DDD-156E0F9F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the global task, which is the root task. The ID is a 32-character hexadecimal string generated by calculating the MD5 hash of the account ID, task name, and a random UUID. You can call the GetRdGlobalOnceTaskResultInfo operation to query the task progress. This is a reserved response field. In the current version, the server does not populate the data object, and this field is always empty.</p>
         * 
         * <strong>example:</strong>
         * <p>9dfa3a7eb9547781632785b49003****</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The total number of subtasks for the global task, which is the number of managed member accounts covered. This is a reserved response field. In the current version, the server does not populate the data object, and this field is always empty.</p>
         * 
         * <strong>example:</strong>
         * <p>44</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public GenerateRdGlobalOnceTaskResponseBody build() {
            return new GenerateRdGlobalOnceTaskResponseBody(this);
        } 

    } 

}
