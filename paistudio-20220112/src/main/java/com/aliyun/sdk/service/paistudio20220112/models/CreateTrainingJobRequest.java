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
 * {@link CreateTrainingJobRequest} extends {@link RequestModel}
 *
 * <p>CreateTrainingJobRequest</p>
 */
public class CreateTrainingJobRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AlgorithmName")
    private String algorithmName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AlgorithmProvider")
    private String algorithmProvider;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AlgorithmSpec")
    private AlgorithmSpec algorithmSpec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AlgorithmVersion")
    private String algorithmVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AssignNodeSpec")
    private AssignNodeSpec assignNodeSpec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CodeDir")
    private Location codeDir;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ComputeResource")
    private ComputeResource computeResource;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CredentialConfig")
    private CredentialConfig credentialConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Environments")
    private java.util.Map<String, String> environments;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExperimentConfig")
    private ExperimentConfig experimentConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("HyperParameters")
    private java.util.List<HyperParameters> hyperParameters;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InputChannels")
    private java.util.List<InputChannels> inputChannels;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Labels")
    private java.util.List<Labels> labels;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OutputChannels")
    private java.util.List<OutputChannels> outputChannels;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Priority")
    private Integer priority;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PythonRequirements")
    private java.util.List<String> pythonRequirements;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleArn")
    private String roleArn;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Scheduler")
    private Scheduler scheduler;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Settings")
    private JobSettings settings;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TrainingJobDescription")
    private String trainingJobDescription;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TrainingJobName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String trainingJobName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UserVpc")
    private UserVpc userVpc;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private CreateTrainingJobRequest(Builder builder) {
        super(builder);
        this.algorithmName = builder.algorithmName;
        this.algorithmProvider = builder.algorithmProvider;
        this.algorithmSpec = builder.algorithmSpec;
        this.algorithmVersion = builder.algorithmVersion;
        this.assignNodeSpec = builder.assignNodeSpec;
        this.codeDir = builder.codeDir;
        this.computeResource = builder.computeResource;
        this.credentialConfig = builder.credentialConfig;
        this.environments = builder.environments;
        this.experimentConfig = builder.experimentConfig;
        this.hyperParameters = builder.hyperParameters;
        this.inputChannels = builder.inputChannels;
        this.labels = builder.labels;
        this.outputChannels = builder.outputChannels;
        this.priority = builder.priority;
        this.pythonRequirements = builder.pythonRequirements;
        this.roleArn = builder.roleArn;
        this.scheduler = builder.scheduler;
        this.settings = builder.settings;
        this.trainingJobDescription = builder.trainingJobDescription;
        this.trainingJobName = builder.trainingJobName;
        this.userVpc = builder.userVpc;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateTrainingJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return algorithmName
     */
    public String getAlgorithmName() {
        return this.algorithmName;
    }

    /**
     * @return algorithmProvider
     */
    public String getAlgorithmProvider() {
        return this.algorithmProvider;
    }

    /**
     * @return algorithmSpec
     */
    public AlgorithmSpec getAlgorithmSpec() {
        return this.algorithmSpec;
    }

    /**
     * @return algorithmVersion
     */
    public String getAlgorithmVersion() {
        return this.algorithmVersion;
    }

    /**
     * @return assignNodeSpec
     */
    public AssignNodeSpec getAssignNodeSpec() {
        return this.assignNodeSpec;
    }

    /**
     * @return codeDir
     */
    public Location getCodeDir() {
        return this.codeDir;
    }

    /**
     * @return computeResource
     */
    public ComputeResource getComputeResource() {
        return this.computeResource;
    }

    /**
     * @return credentialConfig
     */
    public CredentialConfig getCredentialConfig() {
        return this.credentialConfig;
    }

    /**
     * @return environments
     */
    public java.util.Map<String, String> getEnvironments() {
        return this.environments;
    }

    /**
     * @return experimentConfig
     */
    public ExperimentConfig getExperimentConfig() {
        return this.experimentConfig;
    }

    /**
     * @return hyperParameters
     */
    public java.util.List<HyperParameters> getHyperParameters() {
        return this.hyperParameters;
    }

    /**
     * @return inputChannels
     */
    public java.util.List<InputChannels> getInputChannels() {
        return this.inputChannels;
    }

    /**
     * @return labels
     */
    public java.util.List<Labels> getLabels() {
        return this.labels;
    }

    /**
     * @return outputChannels
     */
    public java.util.List<OutputChannels> getOutputChannels() {
        return this.outputChannels;
    }

    /**
     * @return priority
     */
    public Integer getPriority() {
        return this.priority;
    }

    /**
     * @return pythonRequirements
     */
    public java.util.List<String> getPythonRequirements() {
        return this.pythonRequirements;
    }

    /**
     * @return roleArn
     */
    public String getRoleArn() {
        return this.roleArn;
    }

    /**
     * @return scheduler
     */
    public Scheduler getScheduler() {
        return this.scheduler;
    }

    /**
     * @return settings
     */
    public JobSettings getSettings() {
        return this.settings;
    }

    /**
     * @return trainingJobDescription
     */
    public String getTrainingJobDescription() {
        return this.trainingJobDescription;
    }

    /**
     * @return trainingJobName
     */
    public String getTrainingJobName() {
        return this.trainingJobName;
    }

    /**
     * @return userVpc
     */
    public UserVpc getUserVpc() {
        return this.userVpc;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<CreateTrainingJobRequest, Builder> {
        private String algorithmName; 
        private String algorithmProvider; 
        private AlgorithmSpec algorithmSpec; 
        private String algorithmVersion; 
        private AssignNodeSpec assignNodeSpec; 
        private Location codeDir; 
        private ComputeResource computeResource; 
        private CredentialConfig credentialConfig; 
        private java.util.Map<String, String> environments; 
        private ExperimentConfig experimentConfig; 
        private java.util.List<HyperParameters> hyperParameters; 
        private java.util.List<InputChannels> inputChannels; 
        private java.util.List<Labels> labels; 
        private java.util.List<OutputChannels> outputChannels; 
        private Integer priority; 
        private java.util.List<String> pythonRequirements; 
        private String roleArn; 
        private Scheduler scheduler; 
        private JobSettings settings; 
        private String trainingJobDescription; 
        private String trainingJobName; 
        private UserVpc userVpc; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(CreateTrainingJobRequest request) {
            super(request);
            this.algorithmName = request.algorithmName;
            this.algorithmProvider = request.algorithmProvider;
            this.algorithmSpec = request.algorithmSpec;
            this.algorithmVersion = request.algorithmVersion;
            this.assignNodeSpec = request.assignNodeSpec;
            this.codeDir = request.codeDir;
            this.computeResource = request.computeResource;
            this.credentialConfig = request.credentialConfig;
            this.environments = request.environments;
            this.experimentConfig = request.experimentConfig;
            this.hyperParameters = request.hyperParameters;
            this.inputChannels = request.inputChannels;
            this.labels = request.labels;
            this.outputChannels = request.outputChannels;
            this.priority = request.priority;
            this.pythonRequirements = request.pythonRequirements;
            this.roleArn = request.roleArn;
            this.scheduler = request.scheduler;
            this.settings = request.settings;
            this.trainingJobDescription = request.trainingJobDescription;
            this.trainingJobName = request.trainingJobName;
            this.userVpc = request.userVpc;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The name of the algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>ev_classification</p>
         */
        public Builder algorithmName(String algorithmName) {
            this.putBodyParameter("AlgorithmName", algorithmName);
            this.algorithmName = algorithmName;
            return this;
        }

        /**
         * <p>The provider of the algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>pai</p>
         */
        public Builder algorithmProvider(String algorithmProvider) {
            this.putBodyParameter("AlgorithmProvider", algorithmProvider);
            this.algorithmProvider = algorithmProvider;
            return this;
        }

        /**
         * <p>The algorithm configuration for the training job.</p>
         */
        public Builder algorithmSpec(AlgorithmSpec algorithmSpec) {
            this.putBodyParameter("AlgorithmSpec", algorithmSpec);
            this.algorithmSpec = algorithmSpec;
            return this;
        }

        /**
         * <p>The version of the algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.0.0</p>
         */
        public Builder algorithmVersion(String algorithmVersion) {
            this.putBodyParameter("AlgorithmVersion", algorithmVersion);
            this.algorithmVersion = algorithmVersion;
            return this;
        }

        /**
         * <p>The specified node configuration.</p>
         */
        public Builder assignNodeSpec(AssignNodeSpec assignNodeSpec) {
            this.putBodyParameter("AssignNodeSpec", assignNodeSpec);
            this.assignNodeSpec = assignNodeSpec;
            return this;
        }

        /**
         * <p>The code configuration for the training job.</p>
         */
        public Builder codeDir(Location codeDir) {
            this.putBodyParameter("CodeDir", codeDir);
            this.codeDir = codeDir;
            return this;
        }

        /**
         * <p>The compute resource configuration.</p>
         */
        public Builder computeResource(ComputeResource computeResource) {
            this.putBodyParameter("ComputeResource", computeResource);
            this.computeResource = computeResource;
            return this;
        }

        /**
         * <p>The credential configuration.</p>
         */
        public Builder credentialConfig(CredentialConfig credentialConfig) {
            this.putBodyParameter("CredentialConfig", credentialConfig);
            this.credentialConfig = credentialConfig;
            return this;
        }

        /**
         * <p>The environment variables for the training job.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;:&quot;debug=true&quot;}</p>
         */
        public Builder environments(java.util.Map<String, String> environments) {
            this.putBodyParameter("Environments", environments);
            this.environments = environments;
            return this;
        }

        /**
         * <p>The associated experiment configuration for the training job.</p>
         */
        public Builder experimentConfig(ExperimentConfig experimentConfig) {
            this.putBodyParameter("ExperimentConfig", experimentConfig);
            this.experimentConfig = experimentConfig;
            return this;
        }

        /**
         * <p>The hyperparameter settings for training.</p>
         */
        public Builder hyperParameters(java.util.List<HyperParameters> hyperParameters) {
            this.putBodyParameter("HyperParameters", hyperParameters);
            this.hyperParameters = hyperParameters;
            return this;
        }

        /**
         * <p>The input data configuration for training.</p>
         */
        public Builder inputChannels(java.util.List<InputChannels> inputChannels) {
            this.putBodyParameter("InputChannels", inputChannels);
            this.inputChannels = inputChannels;
            return this;
        }

        /**
         * <p>The labels of the training job.</p>
         */
        public Builder labels(java.util.List<Labels> labels) {
            this.putBodyParameter("Labels", labels);
            this.labels = labels;
            return this;
        }

        /**
         * <p>The output data configuration for training.</p>
         */
        public Builder outputChannels(java.util.List<OutputChannels> outputChannels) {
            this.putBodyParameter("OutputChannels", outputChannels);
            this.outputChannels = outputChannels;
            return this;
        }

        /**
         * <p>The priority of the training job.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder priority(Integer priority) {
            this.putBodyParameter("Priority", priority);
            this.priority = priority;
            return this;
        }

        /**
         * <p>The Python package configuration for the training job.</p>
         */
        public Builder pythonRequirements(java.util.List<String> pythonRequirements) {
            this.putBodyParameter("PythonRequirements", pythonRequirements);
            this.pythonRequirements = pythonRequirements;
            return this;
        }

        /**
         * <p>The ARN of the specified role. Format: acs:ram::$accountID:role/$roleName.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1157703270994901:role/aliyunserviceroleforpaiworkspace</p>
         */
        public Builder roleArn(String roleArn) {
            this.putBodyParameter("RoleArn", roleArn);
            this.roleArn = roleArn;
            return this;
        }

        /**
         * <p>The scheduling configuration for the training job.</p>
         */
        public Builder scheduler(Scheduler scheduler) {
            this.putBodyParameter("Scheduler", scheduler);
            this.scheduler = scheduler;
            return this;
        }

        /**
         * <p>The additional parameter settings for the training node.</p>
         */
        public Builder settings(JobSettings settings) {
            this.putBodyParameter("Settings", settings);
            this.settings = settings;
            return this;
        }

        /**
         * <p>The description of the training job.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen large language model training</p>
         */
        public Builder trainingJobDescription(String trainingJobDescription) {
            this.putBodyParameter("TrainingJobDescription", trainingJobDescription);
            this.trainingJobDescription = trainingJobDescription;
            return this;
        }

        /**
         * <p>The name of the training job.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen_llm</p>
         */
        public Builder trainingJobName(String trainingJobName) {
            this.putBodyParameter("TrainingJobName", trainingJobName);
            this.trainingJobName = trainingJobName;
            return this;
        }

        /**
         * <p>The VPC configuration.</p>
         */
        public Builder userVpc(UserVpc userVpc) {
            this.putBodyParameter("UserVpc", userVpc);
            this.userVpc = userVpc;
            return this;
        }

        /**
         * <p>The ID of the workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putBodyParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public CreateTrainingJobRequest build() {
            return new CreateTrainingJobRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateTrainingJobRequest} extends {@link TeaModel}
     *
     * <p>CreateTrainingJobRequest</p>
     */
    public static class InstanceSpec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CPU")
        private String CPU;

        @com.aliyun.core.annotation.NameInMap("GPU")
        private String GPU;

        @com.aliyun.core.annotation.NameInMap("GPUType")
        private String GPUType;

        @com.aliyun.core.annotation.NameInMap("Memory")
        private String memory;

        @com.aliyun.core.annotation.NameInMap("SharedMemory")
        private String sharedMemory;

        private InstanceSpec(Builder builder) {
            this.CPU = builder.CPU;
            this.GPU = builder.GPU;
            this.GPUType = builder.GPUType;
            this.memory = builder.memory;
            this.sharedMemory = builder.sharedMemory;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceSpec create() {
            return builder().build();
        }

        /**
         * @return CPU
         */
        public String getCPU() {
            return this.CPU;
        }

        /**
         * @return GPU
         */
        public String getGPU() {
            return this.GPU;
        }

        /**
         * @return GPUType
         */
        public String getGPUType() {
            return this.GPUType;
        }

        /**
         * @return memory
         */
        public String getMemory() {
            return this.memory;
        }

        /**
         * @return sharedMemory
         */
        public String getSharedMemory() {
            return this.sharedMemory;
        }

        public static final class Builder {
            private String CPU; 
            private String GPU; 
            private String GPUType; 
            private String memory; 
            private String sharedMemory; 

            private Builder() {
            } 

            private Builder(InstanceSpec model) {
                this.CPU = model.CPU;
                this.GPU = model.GPU;
                this.GPUType = model.GPUType;
                this.memory = model.memory;
                this.sharedMemory = model.sharedMemory;
            } 

            /**
             * <p>The number of CPU cores for the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder CPU(String CPU) {
                this.CPU = CPU;
                return this;
            }

            /**
             * <p>The number of GPUs for the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder GPU(String GPU) {
                this.GPU = GPU;
                return this;
            }

            /**
             * <p>The GPU type of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>V100</p>
             */
            public Builder GPUType(String GPUType) {
                this.GPUType = GPUType;
                return this;
            }

            /**
             * <p>The memory size of the instance, in GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>32</p>
             */
            public Builder memory(String memory) {
                this.memory = memory;
                return this;
            }

            /**
             * <p>The shared memory size of the instance, in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>32</p>
             */
            public Builder sharedMemory(String sharedMemory) {
                this.sharedMemory = sharedMemory;
                return this;
            }

            public InstanceSpec build() {
                return new InstanceSpec(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateTrainingJobRequest} extends {@link TeaModel}
     *
     * <p>CreateTrainingJobRequest</p>
     */
    public static class SpotSpec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SpotDiscountLimit")
        private Float spotDiscountLimit;

        @com.aliyun.core.annotation.NameInMap("SpotStrategy")
        private String spotStrategy;

        private SpotSpec(Builder builder) {
            this.spotDiscountLimit = builder.spotDiscountLimit;
            this.spotStrategy = builder.spotStrategy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SpotSpec create() {
            return builder().build();
        }

        /**
         * @return spotDiscountLimit
         */
        public Float getSpotDiscountLimit() {
            return this.spotDiscountLimit;
        }

        /**
         * @return spotStrategy
         */
        public String getSpotStrategy() {
            return this.spotStrategy;
        }

        public static final class Builder {
            private Float spotDiscountLimit; 
            private String spotStrategy; 

            private Builder() {
            } 

            private Builder(SpotSpec model) {
                this.spotDiscountLimit = model.spotDiscountLimit;
                this.spotStrategy = model.spotStrategy;
            } 

            /**
             * <p>Specifies the maximum hourly price discount for the instance. This parameter takes effect only when SpotStrategy is set to SpotWithPriceLimit.</p>
             * 
             * <strong>example:</strong>
             * <p>9</p>
             */
            public Builder spotDiscountLimit(Float spotDiscountLimit) {
                this.spotDiscountLimit = spotDiscountLimit;
                return this;
            }

            /**
             * <p>The preemption policy for the instance. Valid values:</p>
             * <ul>
             * <li>SpotWithPriceLimit: Sets a maximum price for the spot instance.</li>
             * <li>SpotAsPriceGo: The system automatically bids based on the current market price.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SpotWithPriceLimit</p>
             */
            public Builder spotStrategy(String spotStrategy) {
                this.spotStrategy = spotStrategy;
                return this;
            }

            public SpotSpec build() {
                return new SpotSpec(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateTrainingJobRequest} extends {@link TeaModel}
     *
     * <p>CreateTrainingJobRequest</p>
     */
    public static class ComputeResource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EcsCount")
        private Long ecsCount;

        @com.aliyun.core.annotation.NameInMap("EcsSpec")
        private String ecsSpec;

        @com.aliyun.core.annotation.NameInMap("InstanceCount")
        private Long instanceCount;

        @com.aliyun.core.annotation.NameInMap("InstanceSpec")
        private InstanceSpec instanceSpec;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("SpotSpec")
        private SpotSpec spotSpec;

        @com.aliyun.core.annotation.NameInMap("UseSpotInstance")
        private Boolean useSpotInstance;

        private ComputeResource(Builder builder) {
            this.ecsCount = builder.ecsCount;
            this.ecsSpec = builder.ecsSpec;
            this.instanceCount = builder.instanceCount;
            this.instanceSpec = builder.instanceSpec;
            this.resourceId = builder.resourceId;
            this.spotSpec = builder.spotSpec;
            this.useSpotInstance = builder.useSpotInstance;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ComputeResource create() {
            return builder().build();
        }

        /**
         * @return ecsCount
         */
        public Long getEcsCount() {
            return this.ecsCount;
        }

        /**
         * @return ecsSpec
         */
        public String getEcsSpec() {
            return this.ecsSpec;
        }

        /**
         * @return instanceCount
         */
        public Long getInstanceCount() {
            return this.instanceCount;
        }

        /**
         * @return instanceSpec
         */
        public InstanceSpec getInstanceSpec() {
            return this.instanceSpec;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return spotSpec
         */
        public SpotSpec getSpotSpec() {
            return this.spotSpec;
        }

        /**
         * @return useSpotInstance
         */
        public Boolean getUseSpotInstance() {
            return this.useSpotInstance;
        }

        public static final class Builder {
            private Long ecsCount; 
            private String ecsSpec; 
            private Long instanceCount; 
            private InstanceSpec instanceSpec; 
            private String resourceId; 
            private SpotSpec spotSpec; 
            private Boolean useSpotInstance; 

            private Builder() {
            } 

            private Builder(ComputeResource model) {
                this.ecsCount = model.ecsCount;
                this.ecsSpec = model.ecsSpec;
                this.instanceCount = model.instanceCount;
                this.instanceSpec = model.instanceSpec;
                this.resourceId = model.resourceId;
                this.spotSpec = model.spotSpec;
                this.useSpotInstance = model.useSpotInstance;
            } 

            /**
             * <p>The number of ECS instances.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ecsCount(Long ecsCount) {
                this.ecsCount = ecsCount;
                return this;
            }

            /**
             * <p>The ECS instance type.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs.gn5-c8g1.2xlarge</p>
             */
            public Builder ecsSpec(String ecsSpec) {
                this.ecsSpec = ecsSpec;
                return this;
            }

            /**
             * <p>The number of instances used in the resource quota.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder instanceCount(Long instanceCount) {
                this.instanceCount = instanceCount;
                return this;
            }

            /**
             * <p>The instance configuration for the resource quota.</p>
             */
            public Builder instanceSpec(InstanceSpec instanceSpec) {
                this.instanceSpec = instanceSpec;
                return this;
            }

            /**
             * <p>The ID of the resource quota.</p>
             * 
             * <strong>example:</strong>
             * <p>quotam670lixikcs</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The spot instance configuration.</p>
             */
            public Builder spotSpec(SpotSpec spotSpec) {
                this.spotSpec = spotSpec;
                return this;
            }

            /**
             * <p>Specifies whether to use spot instances.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder useSpotInstance(Boolean useSpotInstance) {
                this.useSpotInstance = useSpotInstance;
                return this;
            }

            public ComputeResource build() {
                return new ComputeResource(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateTrainingJobRequest} extends {@link TeaModel}
     *
     * <p>CreateTrainingJobRequest</p>
     */
    public static class ExperimentConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExperimentId")
        private String experimentId;

        private ExperimentConfig(Builder builder) {
            this.experimentId = builder.experimentId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExperimentConfig create() {
            return builder().build();
        }

        /**
         * @return experimentId
         */
        public String getExperimentId() {
            return this.experimentId;
        }

        public static final class Builder {
            private String experimentId; 

            private Builder() {
            } 

            private Builder(ExperimentConfig model) {
                this.experimentId = model.experimentId;
            } 

            /**
             * <p>The ID of the experiment associated with the training job.</p>
             * 
             * <strong>example:</strong>
             * <p>exp-ds9aefia90v</p>
             */
            public Builder experimentId(String experimentId) {
                this.experimentId = experimentId;
                return this;
            }

            public ExperimentConfig build() {
                return new ExperimentConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateTrainingJobRequest} extends {@link TeaModel}
     *
     * <p>CreateTrainingJobRequest</p>
     */
    public static class HyperParameters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private HyperParameters(Builder builder) {
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HyperParameters create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String name; 
            private String value; 

            private Builder() {
            } 

            private Builder(HyperParameters model) {
                this.name = model.name;
                this.value = model.value;
            } 

            /**
             * <p>The name of the parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>learning_rate</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The value of the parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>0.0001</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public HyperParameters build() {
                return new HyperParameters(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateTrainingJobRequest} extends {@link TeaModel}
     *
     * <p>CreateTrainingJobRequest</p>
     */
    public static class InputChannels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DatasetId")
        private String datasetId;

        @com.aliyun.core.annotation.NameInMap("InputUri")
        private String inputUri;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Options")
        private String options;

        @com.aliyun.core.annotation.NameInMap("RoleArn")
        private String roleArn;

        @com.aliyun.core.annotation.NameInMap("VersionName")
        private String versionName;

        private InputChannels(Builder builder) {
            this.datasetId = builder.datasetId;
            this.inputUri = builder.inputUri;
            this.name = builder.name;
            this.options = builder.options;
            this.roleArn = builder.roleArn;
            this.versionName = builder.versionName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InputChannels create() {
            return builder().build();
        }

        /**
         * @return datasetId
         */
        public String getDatasetId() {
            return this.datasetId;
        }

        /**
         * @return inputUri
         */
        public String getInputUri() {
            return this.inputUri;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return options
         */
        public String getOptions() {
            return this.options;
        }

        /**
         * @return roleArn
         */
        public String getRoleArn() {
            return this.roleArn;
        }

        /**
         * @return versionName
         */
        public String getVersionName() {
            return this.versionName;
        }

        public static final class Builder {
            private String datasetId; 
            private String inputUri; 
            private String name; 
            private String options; 
            private String roleArn; 
            private String versionName; 

            private Builder() {
            } 

            private Builder(InputChannels model) {
                this.datasetId = model.datasetId;
                this.inputUri = model.inputUri;
                this.name = model.name;
                this.options = model.options;
                this.roleArn = model.roleArn;
                this.versionName = model.versionName;
            } 

            /**
             * <p>The ID of the dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>d-475megosidivjfgfq6</p>
             */
            public Builder datasetId(String datasetId) {
                this.datasetId = datasetId;
                return this;
            }

            /**
             * <p>The URI of the input data.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://pai-quickstart-cn-hangzhou.oss-cn-hangzhou-internal.aliyuncs.com/modelscope/models/qwen2-0.5b/main/</p>
             */
            public Builder inputUri(String inputUri) {
                this.inputUri = inputUri;
                return this;
            }

            /**
             * <p>The name of the input data.</p>
             * 
             * <strong>example:</strong>
             * <p>model</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The parameter settings for the input data.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;appendable&quot;: true}</p>
             */
            public Builder options(String options) {
                this.options = options;
                return this;
            }

            /**
             * <p>The ARN of the RAM role.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::1157703270994901:role/aliyunserviceroleforpaiworkspace</p>
             */
            public Builder roleArn(String roleArn) {
                this.roleArn = roleArn;
                return this;
            }

            /**
             * <p>The name of the data version.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder versionName(String versionName) {
                this.versionName = versionName;
                return this;
            }

            public InputChannels build() {
                return new InputChannels(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateTrainingJobRequest} extends {@link TeaModel}
     *
     * <p>CreateTrainingJobRequest</p>
     */
    public static class Labels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Labels(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Labels create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Labels model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The key of the label.</p>
             * 
             * <strong>example:</strong>
             * <p>CreatedBy</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the label.</p>
             * 
             * <strong>example:</strong>
             * <p>QuickStart</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Labels build() {
                return new Labels(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateTrainingJobRequest} extends {@link TeaModel}
     *
     * <p>CreateTrainingJobRequest</p>
     */
    public static class OutputChannels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DatasetId")
        private String datasetId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OutputUri")
        private String outputUri;

        @com.aliyun.core.annotation.NameInMap("RoleArn")
        private String roleArn;

        @com.aliyun.core.annotation.NameInMap("VersionName")
        private String versionName;

        private OutputChannels(Builder builder) {
            this.datasetId = builder.datasetId;
            this.name = builder.name;
            this.outputUri = builder.outputUri;
            this.roleArn = builder.roleArn;
            this.versionName = builder.versionName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OutputChannels create() {
            return builder().build();
        }

        /**
         * @return datasetId
         */
        public String getDatasetId() {
            return this.datasetId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return outputUri
         */
        public String getOutputUri() {
            return this.outputUri;
        }

        /**
         * @return roleArn
         */
        public String getRoleArn() {
            return this.roleArn;
        }

        /**
         * @return versionName
         */
        public String getVersionName() {
            return this.versionName;
        }

        public static final class Builder {
            private String datasetId; 
            private String name; 
            private String outputUri; 
            private String roleArn; 
            private String versionName; 

            private Builder() {
            } 

            private Builder(OutputChannels model) {
                this.datasetId = model.datasetId;
                this.name = model.name;
                this.outputUri = model.outputUri;
                this.roleArn = model.roleArn;
                this.versionName = model.versionName;
            } 

            /**
             * <p>The ID of the dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>d-475megosidivjfgfq6</p>
             */
            public Builder datasetId(String datasetId) {
                this.datasetId = datasetId;
                return this;
            }

            /**
             * <p>The name of the output data.</p>
             * 
             * <strong>example:</strong>
             * <p>model</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The output data configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://pai-quickstart-cn-hangzhou.oss-cn-hangzhou-internal.aliyuncs.com/modelscope/models/qwen2-0.5b/main/</p>
             */
            public Builder outputUri(String outputUri) {
                this.outputUri = outputUri;
                return this;
            }

            /**
             * <p>The ARN of the RAM role.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::1157703270994901:role/aliyunserviceroleforpaiworkspace</p>
             */
            public Builder roleArn(String roleArn) {
                this.roleArn = roleArn;
                return this;
            }

            /**
             * <p>The name of the data version.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder versionName(String versionName) {
                this.versionName = versionName;
                return this;
            }

            public OutputChannels build() {
                return new OutputChannels(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateTrainingJobRequest} extends {@link TeaModel}
     *
     * <p>CreateTrainingJobRequest</p>
     */
    public static class Scheduler extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MaxRunningTimeInMinutes")
        private Long maxRunningTimeInMinutes;

        @com.aliyun.core.annotation.NameInMap("MaxRunningTimeInSeconds")
        private Long maxRunningTimeInSeconds;

        private Scheduler(Builder builder) {
            this.maxRunningTimeInMinutes = builder.maxRunningTimeInMinutes;
            this.maxRunningTimeInSeconds = builder.maxRunningTimeInSeconds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Scheduler create() {
            return builder().build();
        }

        /**
         * @return maxRunningTimeInMinutes
         */
        public Long getMaxRunningTimeInMinutes() {
            return this.maxRunningTimeInMinutes;
        }

        /**
         * @return maxRunningTimeInSeconds
         */
        public Long getMaxRunningTimeInSeconds() {
            return this.maxRunningTimeInSeconds;
        }

        public static final class Builder {
            private Long maxRunningTimeInMinutes; 
            private Long maxRunningTimeInSeconds; 

            private Builder() {
            } 

            private Builder(Scheduler model) {
                this.maxRunningTimeInMinutes = model.maxRunningTimeInMinutes;
                this.maxRunningTimeInSeconds = model.maxRunningTimeInSeconds;
            } 

            /**
             * <p>The maximum training duration, in minutes. A value of 0 indicates that the maximum duration is not limited.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder maxRunningTimeInMinutes(Long maxRunningTimeInMinutes) {
                this.maxRunningTimeInMinutes = maxRunningTimeInMinutes;
                return this;
            }

            /**
             * <p>The maximum training duration, in seconds. A value of 0 indicates that the maximum duration is not limited.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder maxRunningTimeInSeconds(Long maxRunningTimeInSeconds) {
                this.maxRunningTimeInSeconds = maxRunningTimeInSeconds;
                return this;
            }

            public Scheduler build() {
                return new Scheduler(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateTrainingJobRequest} extends {@link TeaModel}
     *
     * <p>CreateTrainingJobRequest</p>
     */
    public static class UserVpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DefaultRoute")
        private String defaultRoute;

        @com.aliyun.core.annotation.NameInMap("ExtendedCIDRs")
        private java.util.List<String> extendedCIDRs;

        @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
        private String securityGroupId;

        @com.aliyun.core.annotation.NameInMap("SwitchId")
        private String switchId;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        private UserVpc(Builder builder) {
            this.defaultRoute = builder.defaultRoute;
            this.extendedCIDRs = builder.extendedCIDRs;
            this.securityGroupId = builder.securityGroupId;
            this.switchId = builder.switchId;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserVpc create() {
            return builder().build();
        }

        /**
         * @return defaultRoute
         */
        public String getDefaultRoute() {
            return this.defaultRoute;
        }

        /**
         * @return extendedCIDRs
         */
        public java.util.List<String> getExtendedCIDRs() {
            return this.extendedCIDRs;
        }

        /**
         * @return securityGroupId
         */
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        /**
         * @return switchId
         */
        public String getSwitchId() {
            return this.switchId;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private String defaultRoute; 
            private java.util.List<String> extendedCIDRs; 
            private String securityGroupId; 
            private String switchId; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(UserVpc model) {
                this.defaultRoute = model.defaultRoute;
                this.extendedCIDRs = model.extendedCIDRs;
                this.securityGroupId = model.securityGroupId;
                this.switchId = model.switchId;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The default route interface. A value of eth0 indicates that the default route uses the PAI VPC, and a value of eth1 indicates that the default route uses the user VPC. Default value: eth0.</p>
             * 
             * <strong>example:</strong>
             * <p>eth0</p>
             */
            public Builder defaultRoute(String defaultRoute) {
                this.defaultRoute = defaultRoute;
                return this;
            }

            /**
             * <p>The extended CIDR block configuration.</p>
             */
            public Builder extendedCIDRs(java.util.List<String> extendedCIDRs) {
                this.extendedCIDRs = extendedCIDRs;
                return this;
            }

            /**
             * <p>The ID of the security group.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-qdfasd13sdasf</p>
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * <p>The ID of the vSwitch.</p>
             * 
             * <strong>example:</strong>
             * <p>vs-icrc813vdsfol</p>
             */
            public Builder switchId(String switchId) {
                this.switchId = switchId;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-dxiflssjx978sl</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public UserVpc build() {
                return new UserVpc(this);
            } 

        } 

    }
}
