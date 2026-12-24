// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imm20200930.models;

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
 * {@link TaskInfo} extends {@link TeaModel}
 *
 * <p>TaskInfo</p>
 */
public class TaskInfo extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Progress")
    private Integer progress;

    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.Map<String, ?> tags;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("TaskRequestDefinition")
    private String taskRequestDefinition;

    @com.aliyun.core.annotation.NameInMap("TaskType")
    private String taskType;

    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    private TaskInfo(Builder builder) {
        this.code = builder.code;
        this.endTime = builder.endTime;
        this.message = builder.message;
        this.progress = builder.progress;
        this.startTime = builder.startTime;
        this.status = builder.status;
        this.tags = builder.tags;
        this.taskId = builder.taskId;
        this.taskRequestDefinition = builder.taskRequestDefinition;
        this.taskType = builder.taskType;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TaskInfo create() {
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
     * @return progress
     */
    public Integer getProgress() {
        return this.progress;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tags
     */
    public java.util.Map<String, ?> getTags() {
        return this.tags;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return taskRequestDefinition
     */
    public String getTaskRequestDefinition() {
        return this.taskRequestDefinition;
    }

    /**
     * @return taskType
     */
    public String getTaskType() {
        return this.taskType;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    public static final class Builder {
        private String code; 
        private String endTime; 
        private String message; 
        private Integer progress; 
        private String startTime; 
        private String status; 
        private java.util.Map<String, ?> tags; 
        private String taskId; 
        private String taskRequestDefinition; 
        private String taskType; 
        private String userData; 

        private Builder() {
        } 

        private Builder(TaskInfo model) {
            this.code = model.code;
            this.endTime = model.endTime;
            this.message = model.message;
            this.progress = model.progress;
            this.startTime = model.startTime;
            this.status = model.status;
            this.tags = model.tags;
            this.taskId = model.taskId;
            this.taskRequestDefinition = model.taskRequestDefinition;
            this.taskType = model.taskType;
            this.userData = model.userData;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceNotFound</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The task end time.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-12-24T03:01:49.480109219Z</p>
         */
        public Builder endTime(String endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified resource project is not found.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The task progress.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder progress(Integer progress) {
            this.progress = progress;
            return this;
        }

        /**
         * <p>The task start time.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-12-24T03:01:41.662060377Z</p>
         */
        public Builder startTime(String startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The task running status. Valid values:</p>
         * <ul>
         * <li><p>Running: The task is running.</p>
         * </li>
         * <li><p>Succeeded: The task succeeded.</p>
         * </li>
         * <li><p>Failed: The task failed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The tag information of the task, used to search for tasks by tag.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;: &quot;val&quot;}</p>
         */
        public Builder tags(java.util.Map<String, ?> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c2b277b9-0d30-4882-ad6d-ad661382****</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The format is a JSON string. The content refers to the request parameter definitions for various data processing asynchronous nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;ProjectName&quot;:&quot;test-project&quot;,
         *     &quot;CompressedFormat&quot;:&quot;zip&quot;,
         *     &quot;TargetURI&quot;:&quot;oss://test-bucket/output/test.zip&quot;,
         *     &quot;Sources&quot;:[{&quot;URI&quot;:&quot;oss://test-bucket/input/test.jpg&quot;}]
         * }</p>
         */
        public Builder taskRequestDefinition(String taskRequestDefinition) {
            this.taskRequestDefinition = taskRequestDefinition;
            return this;
        }

        /**
         * <p>The task type.</p>
         * 
         * <strong>example:</strong>
         * <p>VideoLabelClassification</p>
         */
        public Builder taskType(String taskType) {
            this.taskType = taskType;
            return this;
        }

        /**
         * <p>The user-defined data.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ID&quot;: &quot;user1&quot;,&quot;Name&quot;: &quot;test-user1&quot;,&quot;Avatar&quot;: &quot;<a href="http://example.com?id=user1%22%7D">http://example.com?id=user1&quot;}</a></p>
         */
        public Builder userData(String userData) {
            this.userData = userData;
            return this;
        }

        public TaskInfo build() {
            return new TaskInfo(this);
        } 

    } 

}
