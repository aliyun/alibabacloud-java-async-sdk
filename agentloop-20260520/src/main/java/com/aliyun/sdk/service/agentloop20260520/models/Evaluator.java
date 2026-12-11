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
 * {@link Evaluator} extends {@link TeaModel}
 *
 * <p>Evaluator</p>
 */
public class Evaluator extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, ?> config;

    @com.aliyun.core.annotation.NameInMap("evaluatorRef")
    private String evaluatorRef;

    @com.aliyun.core.annotation.NameInMap("filters")
    private java.util.Map<String, ?> filters;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("resultName")
    private String resultName;

    @com.aliyun.core.annotation.NameInMap("resultType")
    private String resultType;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("variableExtractorMapping")
    private java.util.Map<String, EvaluatorVariableExtractorMappingValue> variableExtractorMapping;

    @com.aliyun.core.annotation.NameInMap("variableMapping")
    private java.util.Map<String, String> variableMapping;

    @com.aliyun.core.annotation.NameInMap("variableValueMapping")
    private java.util.Map<String, String> variableValueMapping;

    private Evaluator(Builder builder) {
        this.config = builder.config;
        this.evaluatorRef = builder.evaluatorRef;
        this.filters = builder.filters;
        this.name = builder.name;
        this.resultName = builder.resultName;
        this.resultType = builder.resultType;
        this.type = builder.type;
        this.variableExtractorMapping = builder.variableExtractorMapping;
        this.variableMapping = builder.variableMapping;
        this.variableValueMapping = builder.variableValueMapping;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Evaluator create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return config
     */
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    /**
     * @return evaluatorRef
     */
    public String getEvaluatorRef() {
        return this.evaluatorRef;
    }

    /**
     * @return filters
     */
    public java.util.Map<String, ?> getFilters() {
        return this.filters;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return resultName
     */
    public String getResultName() {
        return this.resultName;
    }

    /**
     * @return resultType
     */
    public String getResultType() {
        return this.resultType;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return variableExtractorMapping
     */
    public java.util.Map<String, EvaluatorVariableExtractorMappingValue> getVariableExtractorMapping() {
        return this.variableExtractorMapping;
    }

    /**
     * @return variableMapping
     */
    public java.util.Map<String, String> getVariableMapping() {
        return this.variableMapping;
    }

    /**
     * @return variableValueMapping
     */
    public java.util.Map<String, String> getVariableValueMapping() {
        return this.variableValueMapping;
    }

    public static final class Builder {
        private java.util.Map<String, ?> config; 
        private String evaluatorRef; 
        private java.util.Map<String, ?> filters; 
        private String name; 
        private String resultName; 
        private String resultType; 
        private String type; 
        private java.util.Map<String, EvaluatorVariableExtractorMappingValue> variableExtractorMapping; 
        private java.util.Map<String, String> variableMapping; 
        private java.util.Map<String, String> variableValueMapping; 

        private Builder() {
        } 

        private Builder(Evaluator model) {
            this.config = model.config;
            this.evaluatorRef = model.evaluatorRef;
            this.filters = model.filters;
            this.name = model.name;
            this.resultName = model.resultName;
            this.resultType = model.resultType;
            this.type = model.type;
            this.variableExtractorMapping = model.variableExtractorMapping;
            this.variableMapping = model.variableMapping;
            this.variableValueMapping = model.variableValueMapping;
        } 

        /**
         * <p>The runtime configuration of the evaluator. For inline LLM evaluators, configurations such as prompt must be included. This parameter is usually not specified when referencing an existing evaluator, unless runtime parameters such as the version need to be specified.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;version&quot;:&quot;1.0.0&quot;}</p>
         */
        public Builder config(java.util.Map<String, ?> config) {
            this.config = config;
            return this;
        }

        /**
         * <p>The reference name of a registered evaluator. If specified, the evaluator definition is loaded based on this reference first. Both built-in and custom evaluators are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>Builtin.agent_task_completion</p>
         */
        public Builder evaluatorRef(String evaluatorRef) {
            this.evaluatorRef = evaluatorRef;
            return this;
        }

        /**
         * <p>The evaluator-level data filtering conditions. These conditions take effect together with the task-level dataFilter.query.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;query&quot;:&quot;serviceName=&quot;checkout-service&quot;&quot;}</p>
         */
        public Builder filters(java.util.Map<String, ?> filters) {
            this.filters = filters;
            return this;
        }

        /**
         * <p>The name of the evaluator. This parameter is required for inline evaluators when evaluatorRef is not specified. The evaluatorRef or name must be unique within the same task.</p>
         * 
         * <strong>example:</strong>
         * <p>agent_task_completion</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The field name of the evaluation result. This parameter is required for inline evaluators. If not specified when referencing an existing evaluator, the metricName in the evaluator definition is used.</p>
         * 
         * <strong>example:</strong>
         * <p>agent_task_completion</p>
         */
        public Builder resultName(String resultName) {
            this.resultName = resultName;
            return this;
        }

        /**
         * <p>The type of the evaluation result. This parameter is required for inline evaluators. If not specified when referencing an existing evaluator, the default value is score.</p>
         * 
         * <strong>example:</strong>
         * <p>score</p>
         */
        public Builder resultType(String resultType) {
            this.resultType = resultType;
            return this;
        }

        /**
         * <p>The type of the evaluator. Default value: LLM. Inline CODE evaluators are not supported. For the CODE type, reference an existing evaluator by using evaluatorRef.</p>
         * 
         * <strong>example:</strong>
         * <p>AGENT</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The mapping relationship of variable extraction rules, which maps evaluator variables to a portion of the evaluation data field content. This is applicable when the variable value is a small segment of the field content rather than the entire field. This parameter shares the same variable name key space with variableMapping. You can only choose one of them for the same variable. Duplicate configurations cause an error. When referencing an existing evaluator, the variable names must exist in the evaluator definition. You can call ListTraceFieldExtractionsPreview to run a test and verify the configuration before saving it.</p>
         */
        public Builder variableExtractorMapping(java.util.Map<String, EvaluatorVariableExtractorMappingValue> variableExtractorMapping) {
            this.variableExtractorMapping = variableExtractorMapping;
            return this;
        }

        /**
         * <p>The variable mapping relationship, which maps evaluator variables to evaluation data fields. This parameter is required for inline LLM or AGENT evaluators. When referencing an existing evaluator, the variable names must exist in the evaluator definition.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;input&quot;:&quot;trace.input&quot;,&quot;output&quot;:&quot;trace.output&quot;,&quot;agent_trajectory&quot;:&quot;trace.agent_trajectory&quot;}</p>
         */
        public Builder variableMapping(java.util.Map<String, String> variableMapping) {
            this.variableMapping = variableMapping;
            return this;
        }

        /**
         * <p>The fixed literal mapping of evaluator variables. The key is the variable name declared in the variables of the evaluator configuration, and the value is the string passed directly to the evaluator. For multi-select variables, encode the values of the selected options as a JSON array string, such as <code>{&quot;check_items&quot;:&quot;[\&quot;PIC-01\&quot;,\&quot;DLG-02\&quot;]&quot;}</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;check_items&quot;:&quot;[&quot;PIC-01&quot;,&quot;DLG-02&quot;]&quot;}</p>
         */
        public Builder variableValueMapping(java.util.Map<String, String> variableValueMapping) {
            this.variableValueMapping = variableValueMapping;
            return this;
        }

        public Evaluator build() {
            return new Evaluator(this);
        } 

    } 

}
