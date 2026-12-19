// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.paistudio20220112.models;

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
 * {@link ComponentSpec} extends {@link TeaModel}
 *
 * <p>ComponentSpec</p>
 */
public class ComponentSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CodeDir")
    private Location codeDir;

    @com.aliyun.core.annotation.NameInMap("Command")
    @com.aliyun.core.annotation.Validation(required = true)
    private String command;

    @com.aliyun.core.annotation.NameInMap("HyperParameters")
    private java.util.List<HyperParameterDefinition> hyperParameters;

    @com.aliyun.core.annotation.NameInMap("Image")
    @com.aliyun.core.annotation.Validation(required = true)
    private String image;

    @com.aliyun.core.annotation.NameInMap("InputChannels")
    private java.util.List<Channel> inputChannels;

    @com.aliyun.core.annotation.NameInMap("JobType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobType;

    @com.aliyun.core.annotation.NameInMap("MetricDefinitions")
    private java.util.List<MetricDefinition> metricDefinitions;

    @com.aliyun.core.annotation.NameInMap("OutputChannels")
    private java.util.List<Channel> outputChannels;

    @com.aliyun.core.annotation.NameInMap("ResourceRequirements")
    private java.util.List<ConditionExpression> resourceRequirements;

    private ComponentSpec(Builder builder) {
        this.codeDir = builder.codeDir;
        this.command = builder.command;
        this.hyperParameters = builder.hyperParameters;
        this.image = builder.image;
        this.inputChannels = builder.inputChannels;
        this.jobType = builder.jobType;
        this.metricDefinitions = builder.metricDefinitions;
        this.outputChannels = builder.outputChannels;
        this.resourceRequirements = builder.resourceRequirements;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ComponentSpec create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return codeDir
     */
    public Location getCodeDir() {
        return this.codeDir;
    }

    /**
     * @return command
     */
    public String getCommand() {
        return this.command;
    }

    /**
     * @return hyperParameters
     */
    public java.util.List<HyperParameterDefinition> getHyperParameters() {
        return this.hyperParameters;
    }

    /**
     * @return image
     */
    public String getImage() {
        return this.image;
    }

    /**
     * @return inputChannels
     */
    public java.util.List<Channel> getInputChannels() {
        return this.inputChannels;
    }

    /**
     * @return jobType
     */
    public String getJobType() {
        return this.jobType;
    }

    /**
     * @return metricDefinitions
     */
    public java.util.List<MetricDefinition> getMetricDefinitions() {
        return this.metricDefinitions;
    }

    /**
     * @return outputChannels
     */
    public java.util.List<Channel> getOutputChannels() {
        return this.outputChannels;
    }

    /**
     * @return resourceRequirements
     */
    public java.util.List<ConditionExpression> getResourceRequirements() {
        return this.resourceRequirements;
    }

    public static final class Builder {
        private Location codeDir; 
        private String command; 
        private java.util.List<HyperParameterDefinition> hyperParameters; 
        private String image; 
        private java.util.List<Channel> inputChannels; 
        private String jobType; 
        private java.util.List<MetricDefinition> metricDefinitions; 
        private java.util.List<Channel> outputChannels; 
        private java.util.List<ConditionExpression> resourceRequirements; 

        private Builder() {
        } 

        private Builder(ComponentSpec model) {
            this.codeDir = model.codeDir;
            this.command = model.command;
            this.hyperParameters = model.hyperParameters;
            this.image = model.image;
            this.inputChannels = model.inputChannels;
            this.jobType = model.jobType;
            this.metricDefinitions = model.metricDefinitions;
            this.outputChannels = model.outputChannels;
            this.resourceRequirements = model.resourceRequirements;
        } 

        /**
         * <p>The code directory configuration.</p>
         */
        public Builder codeDir(Location codeDir) {
            this.codeDir = codeDir;
            return this;
        }

        /**
         * <p>The command used to submit the job.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>python -m training_utils.launch</p>
         */
        public Builder command(String command) {
            this.command = command;
            return this;
        }

        /**
         * <p>The list of hyperparameter settings.</p>
         */
        public Builder hyperParameters(java.util.List<HyperParameterDefinition> hyperParameters) {
            this.hyperParameters = hyperParameters;
            return this;
        }

        /**
         * <p>The Docker image used to run the algorithm job.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.cn-shanghai.aliyuncs.com/pai-training/kmeans:v1.0.0</p>
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * <p>The list of input data channel configurations.</p>
         */
        public Builder inputChannels(java.util.List<Channel> inputChannels) {
            this.inputChannels = inputChannels;
            return this;
        }

        /**
         * <p>The type of training job used when running the algorithm.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TFJob</p>
         */
        public Builder jobType(String jobType) {
            this.jobType = jobType;
            return this;
        }

        /**
         * <p>The list of metric definitions.</p>
         */
        public Builder metricDefinitions(java.util.List<MetricDefinition> metricDefinitions) {
            this.metricDefinitions = metricDefinitions;
            return this;
        }

        /**
         * <p>The list of output data channel configurations.</p>
         */
        public Builder outputChannels(java.util.List<Channel> outputChannels) {
            this.outputChannels = outputChannels;
            return this;
        }

        /**
         * <p>The list of resource requirement configurations.</p>
         */
        public Builder resourceRequirements(java.util.List<ConditionExpression> resourceRequirements) {
            this.resourceRequirements = resourceRequirements;
            return this;
        }

        public ComponentSpec build() {
            return new ComponentSpec(this);
        } 

    } 

}
