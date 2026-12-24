// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link ExperimentRecord} extends {@link TeaModel}
 *
 * <p>ExperimentRecord</p>
 */
public class ExperimentRecord extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("completedAt")
    private Long completedAt;

    @com.aliyun.core.annotation.NameInMap("completedTasks")
    private Integer completedTasks;

    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, ?> config;

    @com.aliyun.core.annotation.NameInMap("dataSourceType")
    private String dataSourceType;

    @com.aliyun.core.annotation.NameInMap("datasetId")
    private String datasetId;

    @com.aliyun.core.annotation.NameInMap("datasetProject")
    private String datasetProject;

    @com.aliyun.core.annotation.NameInMap("datasetVersion")
    private String datasetVersion;

    @com.aliyun.core.annotation.NameInMap("errorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("evaluationTaskId")
    private String evaluationTaskId;

    @com.aliyun.core.annotation.NameInMap("evaluators")
    private java.util.List<Evaluator> evaluators;

    @com.aliyun.core.annotation.NameInMap("executedAt")
    private Long executedAt;

    @com.aliyun.core.annotation.NameInMap("experimentConfig")
    private java.util.List<ExperimentConfig> experimentConfig;

    @com.aliyun.core.annotation.NameInMap("experimentPlanId")
    private String experimentPlanId;

    @com.aliyun.core.annotation.NameInMap("failedTasks")
    private Integer failedTasks;

    @com.aliyun.core.annotation.NameInMap("input")
    private java.util.Map<String, ?> input;

    @com.aliyun.core.annotation.NameInMap("modelNames")
    private java.util.List<String> modelNames;

    @com.aliyun.core.annotation.NameInMap("planName")
    private String planName;

    @com.aliyun.core.annotation.NameInMap("progress")
    private Float progress;

    @com.aliyun.core.annotation.NameInMap("querySql")
    private String querySql;

    @com.aliyun.core.annotation.NameInMap("recordId")
    private String recordId;

    @com.aliyun.core.annotation.NameInMap("recordName")
    private String recordName;

    @com.aliyun.core.annotation.NameInMap("selectedItemIds")
    private java.util.List<String> selectedItemIds;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("totalTasks")
    private Integer totalTasks;

    private ExperimentRecord(Builder builder) {
        this.completedAt = builder.completedAt;
        this.completedTasks = builder.completedTasks;
        this.config = builder.config;
        this.dataSourceType = builder.dataSourceType;
        this.datasetId = builder.datasetId;
        this.datasetProject = builder.datasetProject;
        this.datasetVersion = builder.datasetVersion;
        this.errorMessage = builder.errorMessage;
        this.evaluationTaskId = builder.evaluationTaskId;
        this.evaluators = builder.evaluators;
        this.executedAt = builder.executedAt;
        this.experimentConfig = builder.experimentConfig;
        this.experimentPlanId = builder.experimentPlanId;
        this.failedTasks = builder.failedTasks;
        this.input = builder.input;
        this.modelNames = builder.modelNames;
        this.planName = builder.planName;
        this.progress = builder.progress;
        this.querySql = builder.querySql;
        this.recordId = builder.recordId;
        this.recordName = builder.recordName;
        this.selectedItemIds = builder.selectedItemIds;
        this.status = builder.status;
        this.totalTasks = builder.totalTasks;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExperimentRecord create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return completedAt
     */
    public Long getCompletedAt() {
        return this.completedAt;
    }

    /**
     * @return completedTasks
     */
    public Integer getCompletedTasks() {
        return this.completedTasks;
    }

    /**
     * @return config
     */
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    /**
     * @return dataSourceType
     */
    public String getDataSourceType() {
        return this.dataSourceType;
    }

    /**
     * @return datasetId
     */
    public String getDatasetId() {
        return this.datasetId;
    }

    /**
     * @return datasetProject
     */
    public String getDatasetProject() {
        return this.datasetProject;
    }

    /**
     * @return datasetVersion
     */
    public String getDatasetVersion() {
        return this.datasetVersion;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return evaluationTaskId
     */
    public String getEvaluationTaskId() {
        return this.evaluationTaskId;
    }

    /**
     * @return evaluators
     */
    public java.util.List<Evaluator> getEvaluators() {
        return this.evaluators;
    }

    /**
     * @return executedAt
     */
    public Long getExecutedAt() {
        return this.executedAt;
    }

    /**
     * @return experimentConfig
     */
    public java.util.List<ExperimentConfig> getExperimentConfig() {
        return this.experimentConfig;
    }

    /**
     * @return experimentPlanId
     */
    public String getExperimentPlanId() {
        return this.experimentPlanId;
    }

    /**
     * @return failedTasks
     */
    public Integer getFailedTasks() {
        return this.failedTasks;
    }

    /**
     * @return input
     */
    public java.util.Map<String, ?> getInput() {
        return this.input;
    }

    /**
     * @return modelNames
     */
    public java.util.List<String> getModelNames() {
        return this.modelNames;
    }

    /**
     * @return planName
     */
    public String getPlanName() {
        return this.planName;
    }

    /**
     * @return progress
     */
    public Float getProgress() {
        return this.progress;
    }

    /**
     * @return querySql
     */
    public String getQuerySql() {
        return this.querySql;
    }

    /**
     * @return recordId
     */
    public String getRecordId() {
        return this.recordId;
    }

    /**
     * @return recordName
     */
    public String getRecordName() {
        return this.recordName;
    }

    /**
     * @return selectedItemIds
     */
    public java.util.List<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return totalTasks
     */
    public Integer getTotalTasks() {
        return this.totalTasks;
    }

    public static final class Builder {
        private Long completedAt; 
        private Integer completedTasks; 
        private java.util.Map<String, ?> config; 
        private String dataSourceType; 
        private String datasetId; 
        private String datasetProject; 
        private String datasetVersion; 
        private String errorMessage; 
        private String evaluationTaskId; 
        private java.util.List<Evaluator> evaluators; 
        private Long executedAt; 
        private java.util.List<ExperimentConfig> experimentConfig; 
        private String experimentPlanId; 
        private Integer failedTasks; 
        private java.util.Map<String, ?> input; 
        private java.util.List<String> modelNames; 
        private String planName; 
        private Float progress; 
        private String querySql; 
        private String recordId; 
        private String recordName; 
        private java.util.List<String> selectedItemIds; 
        private String status; 
        private Integer totalTasks; 

        private Builder() {
        } 

        private Builder(ExperimentRecord model) {
            this.completedAt = model.completedAt;
            this.completedTasks = model.completedTasks;
            this.config = model.config;
            this.dataSourceType = model.dataSourceType;
            this.datasetId = model.datasetId;
            this.datasetProject = model.datasetProject;
            this.datasetVersion = model.datasetVersion;
            this.errorMessage = model.errorMessage;
            this.evaluationTaskId = model.evaluationTaskId;
            this.evaluators = model.evaluators;
            this.executedAt = model.executedAt;
            this.experimentConfig = model.experimentConfig;
            this.experimentPlanId = model.experimentPlanId;
            this.failedTasks = model.failedTasks;
            this.input = model.input;
            this.modelNames = model.modelNames;
            this.planName = model.planName;
            this.progress = model.progress;
            this.querySql = model.querySql;
            this.recordId = model.recordId;
            this.recordName = model.recordName;
            this.selectedItemIds = model.selectedItemIds;
            this.status = model.status;
            this.totalTasks = model.totalTasks;
        } 

        /**
         * <p>The completion time in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1767229200000</p>
         */
        public Builder completedAt(Long completedAt) {
            this.completedAt = completedAt;
            return this;
        }

        /**
         * <p>The number of completed tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder completedTasks(Integer completedTasks) {
            this.completedTasks = completedTasks;
            return this;
        }

        /**
         * <p>The experiment-level general configuration. The experiment record returns the configuration snapshot at the time of execution creation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;evaluation&quot;:{&quot;scoringCount&quot;:3}}</p>
         */
        public Builder config(java.util.Map<String, ?> config) {
            this.config = config;
            return this;
        }

        /**
         * <p>The data source type. Valid values: simple, dataset-full, and dataset-partial.</p>
         * 
         * <strong>example:</strong>
         * <p>dataset-full</p>
         */
        public Builder dataSourceType(String dataSourceType) {
            this.dataSourceType = dataSourceType;
            return this;
        }

        /**
         * <p>The dataset ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dataset-123456</p>
         */
        public Builder datasetId(String datasetId) {
            this.datasetId = datasetId;
            return this;
        }

        /**
         * <p>The Simple Log Service (SLS) project where the dataset is located.</p>
         * 
         * <strong>example:</strong>
         * <p>agentspace-project</p>
         */
        public Builder datasetProject(String datasetProject) {
            this.datasetProject = datasetProject;
            return this;
        }

        /**
         * <p>The dataset historical version number.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        public Builder datasetVersion(String datasetVersion) {
            this.datasetVersion = datasetVersion;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Model invocation timeout</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The ID of the associated evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>eval-task-6bec93bfa03740dd86ce2bf1496e65fb</p>
         */
        public Builder evaluationTaskId(String evaluationTaskId) {
            this.evaluationTaskId = evaluationTaskId;
            return this;
        }

        /**
         * <p>The list of evaluators.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;name&quot;:&quot;Builtin.agent_correctness&quot;}]</p>
         */
        public Builder evaluators(java.util.List<Evaluator> evaluators) {
            this.evaluators = evaluators;
            return this;
        }

        /**
         * <p>The execution time in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1767225600000</p>
         */
        public Builder executedAt(Long executedAt) {
            this.executedAt = executedAt;
            return this;
        }

        /**
         * <p>The list of experiment configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;label&quot;:&quot;A&quot;,&quot;name&quot;:&quot;baseline&quot;,&quot;modelName&quot;:&quot;qwen-max&quot;}]</p>
         */
        public Builder experimentConfig(java.util.List<ExperimentConfig> experimentConfig) {
            this.experimentConfig = experimentConfig;
            return this;
        }

        /**
         * <p>The ID of the associated experiment plan.</p>
         * 
         * <strong>example:</strong>
         * <p>exp-plan-0242d983f5d340fd8479cf2c19eb279e</p>
         */
        public Builder experimentPlanId(String experimentPlanId) {
            this.experimentPlanId = experimentPlanId;
            return this;
        }

        /**
         * <p>The number of failed tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder failedTasks(Integer failedTasks) {
            this.failedTasks = failedTasks;
            return this;
        }

        /**
         * <p>The single-line input in SIMPLE mode.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;test&quot;:&quot;test&quot;,&quot;test2&quot;:1}</p>
         */
        public Builder input(java.util.Map<String, ?> input) {
            this.input = input;
            return this;
        }

        /**
         * <p>The list of model names used.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;qwen-max&quot;]</p>
         */
        public Builder modelNames(java.util.List<String> modelNames) {
            this.modelNames = modelNames;
            return this;
        }

        /**
         * <p>The name of the associated experiment plan.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-service-eval</p>
         */
        public Builder planName(String planName) {
            this.planName = planName;
            return this;
        }

        /**
         * <p>The execution progress, ranging from 0 to 1.</p>
         * 
         * <strong>example:</strong>
         * <p>0.5</p>
         */
        public Builder progress(Float progress) {
            this.progress = progress;
            return this;
        }

        /**
         * <p>The custom query SQL clause in dataset-partial mode.</p>
         * 
         * <strong>example:</strong>
         * <p>level &gt; 2</p>
         */
        public Builder querySql(String querySql) {
            this.querySql = querySql;
            return this;
        }

        /**
         * <p>The experiment record ID.</p>
         * 
         * <strong>example:</strong>
         * <p>exp-run-f6d419b0ed3d43a7b585948a55efc07b</p>
         */
        public Builder recordId(String recordId) {
            this.recordId = recordId;
            return this;
        }

        /**
         * <p>The experiment record name.</p>
         * 
         * <strong>example:</strong>
         * <p>baseline-run</p>
         */
        public Builder recordName(String recordName) {
            this.recordName = recordName;
            return this;
        }

        /**
         * <p>The list of selected data item IDs in dataset-partial mode.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;item-123456&quot;]</p>
         */
        public Builder selectedItemIds(java.util.List<String> selectedItemIds) {
            this.selectedItemIds = selectedItemIds;
            return this;
        }

        /**
         * <p>The status. Valid values: pending, running, completed, and failed.</p>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The total number of tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder totalTasks(Integer totalTasks) {
            this.totalTasks = totalTasks;
            return this;
        }

        public ExperimentRecord build() {
            return new ExperimentRecord(this);
        } 

    } 

}
