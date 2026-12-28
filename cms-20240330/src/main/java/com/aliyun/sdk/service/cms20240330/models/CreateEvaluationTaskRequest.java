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
 * {@link CreateEvaluationTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateEvaluationTaskRequest</p>
 */
public class CreateEvaluationTaskRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("channel")
    private String channel;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, String> config;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dataFilter")
    private String dataFilter;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dataType")
    private String dataType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("evaluators")
    private java.util.List<Evaluator> evaluators;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("runStrategies")
    private String runStrategies;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("tags")
    private java.util.Map<String, String> tags;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("taskMode")
    private String taskMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("taskName")
    private String taskName;

    private CreateEvaluationTaskRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.channel = builder.channel;
        this.config = builder.config;
        this.dataFilter = builder.dataFilter;
        this.dataType = builder.dataType;
        this.description = builder.description;
        this.evaluators = builder.evaluators;
        this.runStrategies = builder.runStrategies;
        this.tags = builder.tags;
        this.taskMode = builder.taskMode;
        this.taskName = builder.taskName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateEvaluationTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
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
     * @return runStrategies
     */
    public String getRunStrategies() {
        return this.runStrategies;
    }

    /**
     * @return tags
     */
    public java.util.Map<String, String> getTags() {
        return this.tags;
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

    public static final class Builder extends Request.Builder<CreateEvaluationTaskRequest, Builder> {
        private String workspace; 
        private String channel; 
        private java.util.Map<String, String> config; 
        private String dataFilter; 
        private String dataType; 
        private String description; 
        private java.util.List<Evaluator> evaluators; 
        private String runStrategies; 
        private java.util.Map<String, String> tags; 
        private String taskMode; 
        private String taskName; 

        private Builder() {
            super();
        } 

        private Builder(CreateEvaluationTaskRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.channel = request.channel;
            this.config = request.config;
            this.dataFilter = request.dataFilter;
            this.dataType = request.dataType;
            this.description = request.description;
            this.evaluators = request.evaluators;
            this.runStrategies = request.runStrategies;
            this.tags = request.tags;
            this.taskMode = request.taskMode;
            this.taskName = request.taskName;
        } 

        /**
         * <p>The name of the target workspace (<code>WorkSpaceName</code>), which is specified in the <code>workspace</code> position of the request path.</p>
         * 
         * <strong>example:</strong>
         * <p>eval-demo</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The source channel of the evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>console</p>
         */
        public Builder channel(String channel) {
            this.putBodyParameter("channel", channel);
            this.channel = channel;
            return this;
        }

        /**
         * <p>The configuration items of the evaluation task, passed as key-value pairs. The value of a configuration item is a string. In the example, <code>dataScope</code> indicates the level of trace evaluation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;dataScope&quot;:&quot;trace&quot;}</p>
         */
        public Builder config(java.util.Map<String, String> config) {
            this.putBodyParameter("config", config);
            this.config = config;
            return this;
        }

        /**
         * <p>Filters the data to be evaluated to limit the scope of data involved in the current evaluation. Trace evaluation can be filtered by service name. The example is represented as a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;query&quot;:&quot;serviceName=&quot;checkout-service&quot;&quot;,&quot;maxRecords&quot;:10,&quot;samplingRate&quot;:100}</p>
         */
        public Builder dataFilter(String dataFilter) {
            this.putBodyParameter("dataFilter", dataFilter);
            this.dataFilter = dataFilter;
            return this;
        }

        /**
         * <p>The type of data to be evaluated. <code>trace</code> indicates application trace data.</p>
         * 
         * <strong>example:</strong>
         * <p>trace</p>
         */
        public Builder dataType(String dataType) {
            this.putBodyParameter("dataType", dataType);
            this.dataType = dataType;
            return this;
        }

        /**
         * <p>The description of the evaluation task, which can be used to record the evaluation purpose.</p>
         * 
         * <strong>example:</strong>
         * <p>Evaluate the response quality of customer service Q&amp;A</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The list of evaluators to execute the current evaluation. Each element configures one evaluator.</p>
         */
        public Builder evaluators(java.util.List<Evaluator> evaluators) {
            this.putBodyParameter("evaluators", evaluators);
            this.evaluators = evaluators;
            return this;
        }

        /**
         * <p>The run strategies of the evaluation task, used to configure when to evaluate the selected data. Continuous evaluation processes new data at configured intervals. The example is represented as a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;continuous&quot;:{&quot;enabled&quot;:true,&quot;intervalUnit&quot;:&quot;HOUR&quot;,&quot;intervalValue&quot;:1,&quot;dataDelayMinutes&quot;:5}}</p>
         */
        public Builder runStrategies(String runStrategies) {
            this.putBodyParameter("runStrategies", runStrategies);
            this.runStrategies = runStrategies;
            return this;
        }

        /**
         * <p>The tags of the evaluation task, passed as key-value pairs with string values. For example, you can use the key <code>env</code> and the value <code>dev</code> to indicate the development environment.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;env&quot;:&quot;dev&quot;}</p>
         */
        public Builder tags(java.util.Map<String, String> tags) {
            this.putBodyParameter("tags", tags);
            this.tags = tags;
            return this;
        }

        /**
         * <p>The execution mode adopted by the evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>batch</p>
         */
        public Builder taskMode(String taskMode) {
            this.putBodyParameter("taskMode", taskMode);
            this.taskMode = taskMode;
            return this;
        }

        /**
         * <p>The name of the evaluation task, used to identify the task in the task list.</p>
         * 
         * <strong>example:</strong>
         * <p>support-qa-quality</p>
         */
        public Builder taskName(String taskName) {
            this.putBodyParameter("taskName", taskName);
            this.taskName = taskName;
            return this;
        }

        @Override
        public CreateEvaluationTaskRequest build() {
            return new CreateEvaluationTaskRequest(this);
        } 

    } 

}
