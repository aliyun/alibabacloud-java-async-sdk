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
 * {@link ListEvaluationTasksResponseBody} extends {@link TeaModel}
 *
 * <p>ListEvaluationTasksResponseBody</p>
 */
public class ListEvaluationTasksResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("evaluationTasks")
    private java.util.List<EvaluationTasks> evaluationTasks;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private ListEvaluationTasksResponseBody(Builder builder) {
        this.evaluationTasks = builder.evaluationTasks;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEvaluationTasksResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return evaluationTasks
     */
    public java.util.List<EvaluationTasks> getEvaluationTasks() {
        return this.evaluationTasks;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<EvaluationTasks> evaluationTasks; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListEvaluationTasksResponseBody model) {
            this.evaluationTasks = model.evaluationTasks;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of evaluation tasks returned in this query. Each element contains information such as the task ID, name, and status.</p>
         */
        public Builder evaluationTasks(java.util.List<EvaluationTasks> evaluationTasks) {
            this.evaluationTasks = evaluationTasks;
            return this;
        }

        /**
         * <p>The maximum number of tasks per page in this paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token returned in this query for the next paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJsYXN0SWQiOjEwMSwib2Zmc2V0IjoyMH0=</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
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
         * <p>The total number of evaluation tasks that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListEvaluationTasksResponseBody build() {
            return new ListEvaluationTasksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListEvaluationTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListEvaluationTasksResponseBody</p>
     */
    public static class EvaluationTasks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("config")
        private java.util.Map<String, String> config;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private Integer createdAt;

        @com.aliyun.core.annotation.NameInMap("dataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("evaluators")
        private String evaluators;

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

        private EvaluationTasks(Builder builder) {
            this.config = builder.config;
            this.createdAt = builder.createdAt;
            this.dataType = builder.dataType;
            this.description = builder.description;
            this.evaluators = builder.evaluators;
            this.runStrategies = builder.runStrategies;
            this.status = builder.status;
            this.tags = builder.tags;
            this.taskId = builder.taskId;
            this.taskMode = builder.taskMode;
            this.taskName = builder.taskName;
            this.updatedAt = builder.updatedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EvaluationTasks create() {
            return builder().build();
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
        public String getEvaluators() {
            return this.evaluators;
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

        public static final class Builder {
            private java.util.Map<String, String> config; 
            private Integer createdAt; 
            private String dataType; 
            private String description; 
            private String evaluators; 
            private String runStrategies; 
            private String status; 
            private java.util.Map<String, String> tags; 
            private String taskId; 
            private String taskMode; 
            private String taskName; 
            private Integer updatedAt; 

            private Builder() {
            } 

            private Builder(EvaluationTasks model) {
                this.config = model.config;
                this.createdAt = model.createdAt;
                this.dataType = model.dataType;
                this.description = model.description;
                this.evaluators = model.evaluators;
                this.runStrategies = model.runStrategies;
                this.status = model.status;
                this.tags = model.tags;
                this.taskId = model.taskId;
                this.taskMode = model.taskMode;
                this.taskName = model.taskName;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>The data source and execution configurations of the evaluation task. The key is the configuration item name, and the value is a string.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;dataScope&quot;:&quot;trace&quot;}</p>
             */
            public Builder config(java.util.Map<String, String> config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The creation time of the evaluation task, as a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1782816000</p>
             */
            public Builder createdAt(Integer createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The data source type of the evaluation task, such as application call traces.</p>
             * 
             * <strong>example:</strong>
             * <p>trace</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>The description of the purpose or content of the evaluation task.</p>
             * 
             * <strong>example:</strong>
             * <p>Evaluate the response quality of the conversation trace</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The summary of the evaluator configurations selected for the evaluation task, returned as a JSON array string.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;name&quot;:&quot;answer_quality&quot;}]</p>
             */
            public Builder evaluators(String evaluators) {
                this.evaluators = evaluators;
                return this;
            }

            /**
             * <p>The run strategy configurations of the evaluation task, returned as a JSON string. Run strategies are used to specify execution methods such as continuous evaluation or historical data evaluation.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;continuous&quot;:{&quot;enabled&quot;:true,&quot;intervalUnit&quot;:&quot;HOUR&quot;,&quot;intervalValue&quot;:1,&quot;dataDelayMinutes&quot;:5}}</p>
             */
            public Builder runStrategies(String runStrategies) {
                this.runStrategies = runStrategies;
                return this;
            }

            /**
             * <p>The current status of the evaluation task, such as running or completed.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The tag key-value pairs of the evaluation task. The key is the tag name, and the value is a string.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;env&quot;:&quot;test&quot;}</p>
             */
            public Builder tags(java.util.Map<String, String> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The unique identifier of the evaluation task.</p>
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
             * <p>trace_quality_eval</p>
             */
            public Builder taskName(String taskName) {
                this.taskName = taskName;
                return this;
            }

            /**
             * <p>The time when the evaluation task was last updated, as a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1782816600</p>
             */
            public Builder updatedAt(Integer updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            public EvaluationTasks build() {
                return new EvaluationTasks(this);
            } 

        } 

    }
}
