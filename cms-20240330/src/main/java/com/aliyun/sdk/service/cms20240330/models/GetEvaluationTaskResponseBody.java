// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link GetEvaluationTaskResponseBody} extends {@link TeaModel}
 *
 * <p>GetEvaluationTaskResponseBody</p>
 */
public class GetEvaluationTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("channel")
    private String channel;

    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, String> config;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Integer createdAt;

    @com.aliyun.core.annotation.NameInMap("dataFilter")
    private String dataFilter;

    @com.aliyun.core.annotation.NameInMap("dataType")
    private String dataType;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("evaluators")
    private java.util.List<Evaluator> evaluators;

    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("runStrategies")
    private String runStrategies;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("tags")
    private java.util.Map<String, String> tags;

    @com.aliyun.core.annotation.NameInMap("taskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("taskMode")
    private String taskMode;

    @com.aliyun.core.annotation.NameInMap("taskName")
    private String taskName;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private Integer updatedAt;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private GetEvaluationTaskResponseBody(Builder builder) {
        this.channel = builder.channel;
        this.config = builder.config;
        this.createdAt = builder.createdAt;
        this.dataFilter = builder.dataFilter;
        this.dataType = builder.dataType;
        this.description = builder.description;
        this.evaluators = builder.evaluators;
        this.regionId = builder.regionId;
        this.requestId = builder.requestId;
        this.runStrategies = builder.runStrategies;
        this.status = builder.status;
        this.tags = builder.tags;
        this.taskId = builder.taskId;
        this.taskMode = builder.taskMode;
        this.taskName = builder.taskName;
        this.updatedAt = builder.updatedAt;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEvaluationTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return channel
     */
    public String getChannel() {
        return this.channel;
    }

    /**
     * @return config
     */
    public java.util.Map<String, String> getConfig() {
        return this.config;
    }

    /**
     * @return createdAt
     */
    public Integer getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return dataFilter
     */
    public String getDataFilter() {
        return this.dataFilter;
    }

    /**
     * @return dataType
     */
    public String getDataType() {
        return this.dataType;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return evaluators
     */
    public java.util.List<Evaluator> getEvaluators() {
        return this.evaluators;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return runStrategies
     */
    public String getRunStrategies() {
        return this.runStrategies;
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
    public java.util.Map<String, String> getTags() {
        return this.tags;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return taskMode
     */
    public String getTaskMode() {
        return this.taskMode;
    }

    /**
     * @return taskName
     */
    public String getTaskName() {
        return this.taskName;
    }

    /**
     * @return updatedAt
     */
    public Integer getUpdatedAt() {
        return this.updatedAt;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private String channel; 
        private java.util.Map<String, String> config; 
        private Integer createdAt; 
        private String dataFilter; 
        private String dataType; 
        private String description; 
        private java.util.List<Evaluator> evaluators; 
        private String regionId; 
        private String requestId; 
        private String runStrategies; 
        private String status; 
        private java.util.Map<String, String> tags; 
        private String taskId; 
        private String taskMode; 
        private String taskName; 
        private Integer updatedAt; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(GetEvaluationTaskResponseBody model) {
            this.channel = model.channel;
            this.config = model.config;
            this.createdAt = model.createdAt;
            this.dataFilter = model.dataFilter;
            this.dataType = model.dataType;
            this.description = model.description;
            this.evaluators = model.evaluators;
            this.regionId = model.regionId;
            this.requestId = model.requestId;
            this.runStrategies = model.runStrategies;
            this.status = model.status;
            this.tags = model.tags;
            this.taskId = model.taskId;
            this.taskMode = model.taskMode;
            this.taskName = model.taskName;
            this.updatedAt = model.updatedAt;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The channel identifier of the evaluation task, which can be used to filter the evaluation task list.</p>
         * 
         * <strong>example:</strong>
         * <p>console</p>
         */
        public Builder channel(String channel) {
            this.channel = channel;
            return this;
        }

        /**
         * <p>The configuration items of the evaluation task, returned as a map of configuration keys to string values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;dataScope&quot;:&quot;trace&quot;}</p>
         */
        public Builder config(java.util.Map<String, String> config) {
            this.config = config;
            return this;
        }

        /**
         * <p>The creation time of the evaluation task, represented as a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1782816000</p>
         */
        public Builder createdAt(Integer createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The conditions used to filter the data to be evaluated, returned as a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;query&quot;:&quot;serviceName=&quot;checkout-service&quot;&quot;,&quot;maxRecords&quot;:10,&quot;samplingRate&quot;:100}</p>
         */
        public Builder dataFilter(String dataFilter) {
            this.dataFilter = dataFilter;
            return this;
        }

        /**
         * <p>The data type processed by the evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>trace</p>
         */
        public Builder dataType(String dataType) {
            this.dataType = dataType;
            return this;
        }

        /**
         * <p>The description provided by the user for the evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>Evaluate the accuracy and relevance of answers in customer service Q&amp;A</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The list of evaluators used by the task.</p>
         */
        public Builder evaluators(java.util.List<Evaluator> evaluators) {
            this.evaluators = evaluators;
            return this;
        }

        /**
         * <p>The ID of the region where the evaluation task resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>12A345B6-7890-412C-A123-45D678EF9A0B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The run strategies of the evaluation task, returned as a JSON string, which describes how the task continuously evaluates new data or retrospectively evaluates historical data.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;continuous&quot;:{&quot;enabled&quot;:true,&quot;intervalUnit&quot;:&quot;HOUR&quot;,&quot;intervalValue&quot;:1,&quot;dataDelayMinutes&quot;:5}}</p>
         */
        public Builder runStrategies(String runStrategies) {
            this.runStrategies = runStrategies;
            return this;
        }

        /**
         * <p>The current execution status of the evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The tags of the evaluation task, returned as a map of tag keys to string values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;env&quot;:&quot;test&quot;}</p>
         */
        public Builder tags(java.util.Map<String, String> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * <p>The ID of the evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-task-27b495e163a80c2df7be4951638acdfb</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The execution mode adopted by the evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>batch</p>
         */
        public Builder taskMode(String taskMode) {
            this.taskMode = taskMode;
            return this;
        }

        /**
         * <p>The name of the evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer service Q&amp;A quality evaluation</p>
         */
        public Builder taskName(String taskName) {
            this.taskName = taskName;
            return this;
        }

        /**
         * <p>The time when the evaluation task was last modified, represented as a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1782816600</p>
         */
        public Builder updatedAt(Integer updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>The name of the workspace to which the evaluation task belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ai-evaluation-demo</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public GetEvaluationTaskResponseBody build() {
            return new GetEvaluationTaskResponseBody(this);
        } 

    } 

}
