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
 * {@link OptimizationProjectResource} extends {@link TeaModel}
 *
 * <p>OptimizationProjectResource</p>
 */
public class OptimizationProjectResource extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("attributes")
    private java.util.Map<String, ?> attributes;

    @com.aliyun.core.annotation.NameInMap("id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("purpose")
    private String purpose;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private OptimizationProjectResource(Builder builder) {
        this.attributes = builder.attributes;
        this.id = builder.id;
        this.name = builder.name;
        this.purpose = builder.purpose;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OptimizationProjectResource create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attributes
     */
    public java.util.Map<String, ?> getAttributes() {
        return this.attributes;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return purpose
     */
    public String getPurpose() {
        return this.purpose;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private java.util.Map<String, ?> attributes; 
        private String id; 
        private String name; 
        private String purpose; 
        private String type; 

        private Builder() {
        } 

        private Builder(OptimizationProjectResource model) {
            this.attributes = model.attributes;
            this.id = model.id;
            this.name = model.name;
            this.purpose = model.purpose;
            this.type = model.type;
        } 

        /**
         * <p>The additional information that varies by resource type and purpose. For example, the project property of a Logstore indicates the Simple Log Service project to which it belongs.</p>
         */
        public Builder attributes(java.util.Map<String, ?> attributes) {
            this.attributes = attributes;
            return this;
        }

        /**
         * <p>The identifier of the associated resource. For example, use this ID when querying evaluation tasks. Resources referenced only by name may not return an ID.</p>
         * 
         * <strong>example:</strong>
         * <p>eval-task-8b36f2e2b1f94f9c91ce7a4b0f6d9c25</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The name of the associated resource. For example, use this name when querying datasets associated with the project. Resources referenced only by ID may not return a name.</p>
         * 
         * <strong>example:</strong>
         * <p>opt_dingtalk-qa_eval_default</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The purpose of the resource in the project. For evaluation tasks, defaultEvaluation indicates default evaluation, and customEvaluation indicates custom evaluation.</p>
         * 
         * <strong>example:</strong>
         * <p>defaultEvaluation</p>
         */
        public Builder purpose(String purpose) {
            this.purpose = purpose;
            return this;
        }

        /**
         * <p>The type of the associated resource. For example, Dataset indicates a dataset, and EvaluationTask indicates an evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>EvaluationTask</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public OptimizationProjectResource build() {
            return new OptimizationProjectResource(this);
        } 

    } 

}
