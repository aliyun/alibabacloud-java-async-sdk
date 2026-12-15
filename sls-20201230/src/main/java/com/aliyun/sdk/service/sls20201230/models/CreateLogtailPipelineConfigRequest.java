// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link CreateLogtailPipelineConfigRequest} extends {@link RequestModel}
 *
 * <p>CreateLogtailPipelineConfigRequest</p>
 */
public class CreateLogtailPipelineConfigRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("aggregators")
    private java.util.List<java.util.Map<String, ?>> aggregators;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("configName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String configName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("flushers")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<java.util.Map<String, ?>> flushers;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("global")
    private java.util.Map<String, ?> global;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("inputs")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<java.util.Map<String, ?>> inputs;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("logSample")
    private String logSample;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("processors")
    private java.util.List<java.util.Map<String, ?>> processors;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("task")
    private java.util.Map<String, ?> task;

    private CreateLogtailPipelineConfigRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.aggregators = builder.aggregators;
        this.configName = builder.configName;
        this.flushers = builder.flushers;
        this.global = builder.global;
        this.inputs = builder.inputs;
        this.logSample = builder.logSample;
        this.processors = builder.processors;
        this.task = builder.task;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLogtailPipelineConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return aggregators
     */
    public java.util.List<java.util.Map<String, ?>> getAggregators() {
        return this.aggregators;
    }

    /**
     * @return configName
     */
    public String getConfigName() {
        return this.configName;
    }

    /**
     * @return flushers
     */
    public java.util.List<java.util.Map<String, ?>> getFlushers() {
        return this.flushers;
    }

    /**
     * @return global
     */
    public java.util.Map<String, ?> getGlobal() {
        return this.global;
    }

    /**
     * @return inputs
     */
    public java.util.List<java.util.Map<String, ?>> getInputs() {
        return this.inputs;
    }

    /**
     * @return logSample
     */
    public String getLogSample() {
        return this.logSample;
    }

    /**
     * @return processors
     */
    public java.util.List<java.util.Map<String, ?>> getProcessors() {
        return this.processors;
    }

    /**
     * @return task
     */
    public java.util.Map<String, ?> getTask() {
        return this.task;
    }

    public static final class Builder extends Request.Builder<CreateLogtailPipelineConfigRequest, Builder> {
        private String project; 
        private java.util.List<java.util.Map<String, ?>> aggregators; 
        private String configName; 
        private java.util.List<java.util.Map<String, ?>> flushers; 
        private java.util.Map<String, ?> global; 
        private java.util.List<java.util.Map<String, ?>> inputs; 
        private String logSample; 
        private java.util.List<java.util.Map<String, ?>> processors; 
        private java.util.Map<String, ?> task; 

        private Builder() {
            super();
        } 

        private Builder(CreateLogtailPipelineConfigRequest request) {
            super(request);
            this.project = request.project;
            this.aggregators = request.aggregators;
            this.configName = request.configName;
            this.flushers = request.flushers;
            this.global = request.global;
            this.inputs = request.inputs;
            this.logSample = request.logSample;
            this.processors = request.processors;
            this.task = request.task;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The list of aggregator plugins.</p>
         * <blockquote>
         * <p>Notice: This is valid only when extended processing plugins are used, and you can use at most one aggregator plugin.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[
         *     {
         *       &quot;type&quot;: &quot;aggregator_context&quot;
         *     }
         *   ]</p>
         */
        public Builder aggregators(java.util.List<java.util.Map<String, ?>> aggregators) {
            this.putBodyParameter("aggregators", aggregators);
            this.aggregators = aggregators;
            return this;
        }

        /**
         * <p>The name of the configuration.</p>
         * <blockquote>
         * <p>The configuration name must be unique within the project to which it belongs and cannot be modified after creation. The naming rules are as follows:</p>
         * <ul>
         * <li>The name can contain only lowercase letters, digits, hyphens (-), and underscores (_).</li>
         * <li>The name must start and end with a lowercase letter or a digit.</li>
         * <li>The name must be 2 to 128 characters in length.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-config</p>
         */
        public Builder configName(String configName) {
            this.putBodyParameter("configName", configName);
            this.configName = configName;
            return this;
        }

        /**
         * <p>The list of output plugins.</p>
         * <blockquote>
         * <p>Notice: Currently, only one flusher_sls plugin is allowed.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         */
        public Builder flushers(java.util.List<java.util.Map<String, ?>> flushers) {
            this.putBodyParameter("flushers", flushers);
            this.flushers = flushers;
            return this;
        }

        /**
         * <p>The global configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;topicType&quot;: &quot;filepath&quot;,
         *     &quot;topicFormat&quot;: &quot;/var/log/(.*).log&quot;,
         *     &quot;enableTimestampNanosecond&quot;: false
         *   }</p>
         */
        public Builder global(java.util.Map<String, ?> global) {
            this.putBodyParameter("global", global);
            this.global = global;
            return this;
        }

        /**
         * <p>The list of input plugins.</p>
         * <blockquote>
         * <p>Notice: Currently, you can configure only one input plugin.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         */
        public Builder inputs(java.util.List<java.util.Map<String, ?>> inputs) {
            this.putBodyParameter("inputs", inputs);
            this.inputs = inputs;
            return this;
        }

        /**
         * <p>The log sample. Multiple logs are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-06-14 11:13:29.796 | DEBUG    | <strong>main</strong>:<module>:1 - hello world</p>
         */
        public Builder logSample(String logSample) {
            this.putBodyParameter("logSample", logSample);
            this.logSample = logSample;
            return this;
        }

        /**
         * <p>The list of processing plugins.</p>
         * <blockquote>
         * <p>Processing plugins are divided into native processing plugins and extended processing plugins. For more information, refer to <a href="https://help.aliyun.com/document_detail/64957.html">Processing plugins</a>.</p>
         * </blockquote>
         * <blockquote>
         * <p>Notice: </p>
         * </blockquote>
         * <blockquote>
         * <ul>
         * <li>Native plugins can only be used to collect text logs.</li>
         * <li>You cannot add native plugins and extended plugins at the same time.</li>
         * <li>When you use native plugins, the following requirements must be met:<ul>
         * <li>The first processing plugin must be a regex parsing plugin, delimiter mode parsing plugin, JSON parsing plugin, NGINX mode parsing plugin, Apache mode parsing plugin, or IIS mode parsing plugin.</li>
         * <li>Only one time parsing plugin, one filtering plugin, and multiple desensitization plugins are allowed after the first processing plugin.</li>
         * </ul>
         * </li>
         * </ul>
         * </blockquote>
         */
        public Builder processors(java.util.List<java.util.Map<String, ?>> processors) {
            this.putBodyParameter("processors", processors);
            this.processors = processors;
            return this;
        }

        /**
         * <p>The task configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;maxLogSize&quot;: 524288,
         *     &quot;flushIntervalMs&quot;: 3000
         * }</p>
         */
        public Builder task(java.util.Map<String, ?> task) {
            this.putBodyParameter("task", task);
            this.task = task;
            return this;
        }

        @Override
        public CreateLogtailPipelineConfigRequest build() {
            return new CreateLogtailPipelineConfigRequest(this);
        } 

    } 

}
