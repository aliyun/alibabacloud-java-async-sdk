// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link DescribeAvailableModelsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAvailableModelsResponseBody</p>
 */
public class DescribeAvailableModelsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Engine")
    private String engine;

    @com.aliyun.core.annotation.NameInMap("EngineVersion")
    private String engineVersion;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("ModelType")
    private String modelType;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TuneArch")
    private String tuneArch;

    private DescribeAvailableModelsResponseBody(Builder builder) {
        this.engine = builder.engine;
        this.engineVersion = builder.engineVersion;
        this.items = builder.items;
        this.modelType = builder.modelType;
        this.requestId = builder.requestId;
        this.tuneArch = builder.tuneArch;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAvailableModelsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return engine
     */
    public String getEngine() {
        return this.engine;
    }

    /**
     * @return engineVersion
     */
    public String getEngineVersion() {
        return this.engineVersion;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return modelType
     */
    public String getModelType() {
        return this.modelType;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return tuneArch
     */
    public String getTuneArch() {
        return this.tuneArch;
    }

    public static final class Builder {
        private String engine; 
        private String engineVersion; 
        private java.util.List<Items> items; 
        private String modelType; 
        private String requestId; 
        private String tuneArch; 

        private Builder() {
        } 

        private Builder(DescribeAvailableModelsResponseBody model) {
            this.engine = model.engine;
            this.engineVersion = model.engineVersion;
            this.items = model.items;
            this.modelType = model.modelType;
            this.requestId = model.requestId;
            this.tuneArch = model.tuneArch;
        } 

        /**
         * <p>The database engine.</p>
         * 
         * <strong>example:</strong>
         * <p>polardb_ai</p>
         */
        public Builder engine(String engine) {
            this.engine = engine;
            return this;
        }

        /**
         * <p>The DPI engine version.</p>
         * 
         * <strong>example:</strong>
         * <p>3.0</p>
         */
        public Builder engineVersion(String engineVersion) {
            this.engineVersion = engineVersion;
            return this;
        }

        /**
         * <p>The list of models.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The model type corresponding to the request.</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        public Builder modelType(String modelType) {
            this.modelType = modelType;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3AA69096-757C-4647-B36C-29EBC2******</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The model fine-tuning architecture.</p>
         * 
         * <strong>example:</strong>
         * <p>swift</p>
         */
        public Builder tuneArch(String tuneArch) {
            this.tuneArch = tuneArch;
            return this;
        }

        public DescribeAvailableModelsResponseBody build() {
            return new DescribeAvailableModelsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAvailableModelsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAvailableModelsResponseBody</p>
     */
    public static class GpuRequired extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GpuMinCount")
        private String gpuMinCount;

        @com.aliyun.core.annotation.NameInMap("GpuModel")
        private String gpuModel;

        private GpuRequired(Builder builder) {
            this.gpuMinCount = builder.gpuMinCount;
            this.gpuModel = builder.gpuModel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GpuRequired create() {
            return builder().build();
        }

        /**
         * @return gpuMinCount
         */
        public String getGpuMinCount() {
            return this.gpuMinCount;
        }

        /**
         * @return gpuModel
         */
        public String getGpuModel() {
            return this.gpuModel;
        }

        public static final class Builder {
            private String gpuMinCount; 
            private String gpuModel; 

            private Builder() {
            } 

            private Builder(GpuRequired model) {
                this.gpuMinCount = model.gpuMinCount;
                this.gpuModel = model.gpuModel;
            } 

            /**
             * <p>The minimum number of GPU cards.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder gpuMinCount(String gpuMinCount) {
                this.gpuMinCount = gpuMinCount;
                return this;
            }

            /**
             * <p>The GPU card type.</p>
             * 
             * <strong>example:</strong>
             * <p>NVIDIA A10</p>
             */
            public Builder gpuModel(String gpuModel) {
                this.gpuModel = gpuModel;
                return this;
            }

            public GpuRequired build() {
                return new GpuRequired(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAvailableModelsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAvailableModelsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BaseModelName")
        private String baseModelName;

        @com.aliyun.core.annotation.NameInMap("CommandPreview")
        private String commandPreview;

        @com.aliyun.core.annotation.NameInMap("ContainerEnv")
        private java.util.Map<String, String> containerEnv;

        @com.aliyun.core.annotation.NameInMap("CustomImageSource")
        private String customImageSource;

        @com.aliyun.core.annotation.NameInMap("CustomModelName")
        private String customModelName;

        @com.aliyun.core.annotation.NameInMap("CustomOssBucketName")
        private String customOssBucketName;

        @com.aliyun.core.annotation.NameInMap("CustomOssBucketPath")
        private String customOssBucketPath;

        @com.aliyun.core.annotation.NameInMap("DBInstanceClass")
        private String DBInstanceClass;

        @com.aliyun.core.annotation.NameInMap("DefaultModelInputRange")
        private String defaultModelInputRange;

        @com.aliyun.core.annotation.NameInMap("DirectCommand")
        private String directCommand;

        @com.aliyun.core.annotation.NameInMap("DisplayModelName")
        private String displayModelName;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("GpuRequired")
        private java.util.List<GpuRequired> gpuRequired;

        @com.aliyun.core.annotation.NameInMap("ImageImportStatus")
        private String imageImportStatus;

        @com.aliyun.core.annotation.NameInMap("ImageName")
        private String imageName;

        @com.aliyun.core.annotation.NameInMap("InferenceEngine")
        private String inferenceEngine;

        @com.aliyun.core.annotation.NameInMap("MinimumCpu")
        private Long minimumCpu;

        @com.aliyun.core.annotation.NameInMap("MinimumMemory")
        private Long minimumMemory;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("ModelInputRanges")
        private java.util.List<String> modelInputRanges;

        @com.aliyun.core.annotation.NameInMap("ModelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("ModelParams")
        private java.util.Map<String, String> modelParams;

        @com.aliyun.core.annotation.NameInMap("ModelSeries")
        private String modelSeries;

        @com.aliyun.core.annotation.NameInMap("ModelSpec")
        private String modelSpec;

        @com.aliyun.core.annotation.NameInMap("ModelType")
        private String modelType;

        @com.aliyun.core.annotation.NameInMap("OssPath")
        private String ossPath;

        @com.aliyun.core.annotation.NameInMap("PfsInstanceId")
        private String pfsInstanceId;

        @com.aliyun.core.annotation.NameInMap("PfsPath")
        private String pfsPath;

        @com.aliyun.core.annotation.NameInMap("PublicWeightId")
        private String publicWeightId;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("RegistrationVersion")
        private String registrationVersion;

        @com.aliyun.core.annotation.NameInMap("Source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("SupportedGpuModels")
        private java.util.List<String> supportedGpuModels;

        @com.aliyun.core.annotation.NameInMap("TuneArch")
        private String tuneArch;

        private Items(Builder builder) {
            this.baseModelName = builder.baseModelName;
            this.commandPreview = builder.commandPreview;
            this.containerEnv = builder.containerEnv;
            this.customImageSource = builder.customImageSource;
            this.customModelName = builder.customModelName;
            this.customOssBucketName = builder.customOssBucketName;
            this.customOssBucketPath = builder.customOssBucketPath;
            this.DBInstanceClass = builder.DBInstanceClass;
            this.defaultModelInputRange = builder.defaultModelInputRange;
            this.directCommand = builder.directCommand;
            this.displayModelName = builder.displayModelName;
            this.gmtModified = builder.gmtModified;
            this.gpuRequired = builder.gpuRequired;
            this.imageImportStatus = builder.imageImportStatus;
            this.imageName = builder.imageName;
            this.inferenceEngine = builder.inferenceEngine;
            this.minimumCpu = builder.minimumCpu;
            this.minimumMemory = builder.minimumMemory;
            this.modelId = builder.modelId;
            this.modelInputRanges = builder.modelInputRanges;
            this.modelName = builder.modelName;
            this.modelParams = builder.modelParams;
            this.modelSeries = builder.modelSeries;
            this.modelSpec = builder.modelSpec;
            this.modelType = builder.modelType;
            this.ossPath = builder.ossPath;
            this.pfsInstanceId = builder.pfsInstanceId;
            this.pfsPath = builder.pfsPath;
            this.publicWeightId = builder.publicWeightId;
            this.regionId = builder.regionId;
            this.registrationVersion = builder.registrationVersion;
            this.source = builder.source;
            this.supportedGpuModels = builder.supportedGpuModels;
            this.tuneArch = builder.tuneArch;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return baseModelName
         */
        public String getBaseModelName() {
            return this.baseModelName;
        }

        /**
         * @return commandPreview
         */
        public String getCommandPreview() {
            return this.commandPreview;
        }

        /**
         * @return containerEnv
         */
        public java.util.Map<String, String> getContainerEnv() {
            return this.containerEnv;
        }

        /**
         * @return customImageSource
         */
        public String getCustomImageSource() {
            return this.customImageSource;
        }

        /**
         * @return customModelName
         */
        public String getCustomModelName() {
            return this.customModelName;
        }

        /**
         * @return customOssBucketName
         */
        public String getCustomOssBucketName() {
            return this.customOssBucketName;
        }

        /**
         * @return customOssBucketPath
         */
        public String getCustomOssBucketPath() {
            return this.customOssBucketPath;
        }

        /**
         * @return DBInstanceClass
         */
        public String getDBInstanceClass() {
            return this.DBInstanceClass;
        }

        /**
         * @return defaultModelInputRange
         */
        public String getDefaultModelInputRange() {
            return this.defaultModelInputRange;
        }

        /**
         * @return directCommand
         */
        public String getDirectCommand() {
            return this.directCommand;
        }

        /**
         * @return displayModelName
         */
        public String getDisplayModelName() {
            return this.displayModelName;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return gpuRequired
         */
        public java.util.List<GpuRequired> getGpuRequired() {
            return this.gpuRequired;
        }

        /**
         * @return imageImportStatus
         */
        public String getImageImportStatus() {
            return this.imageImportStatus;
        }

        /**
         * @return imageName
         */
        public String getImageName() {
            return this.imageName;
        }

        /**
         * @return inferenceEngine
         */
        public String getInferenceEngine() {
            return this.inferenceEngine;
        }

        /**
         * @return minimumCpu
         */
        public Long getMinimumCpu() {
            return this.minimumCpu;
        }

        /**
         * @return minimumMemory
         */
        public Long getMinimumMemory() {
            return this.minimumMemory;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return modelInputRanges
         */
        public java.util.List<String> getModelInputRanges() {
            return this.modelInputRanges;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return modelParams
         */
        public java.util.Map<String, String> getModelParams() {
            return this.modelParams;
        }

        /**
         * @return modelSeries
         */
        public String getModelSeries() {
            return this.modelSeries;
        }

        /**
         * @return modelSpec
         */
        public String getModelSpec() {
            return this.modelSpec;
        }

        /**
         * @return modelType
         */
        public String getModelType() {
            return this.modelType;
        }

        /**
         * @return ossPath
         */
        public String getOssPath() {
            return this.ossPath;
        }

        /**
         * @return pfsInstanceId
         */
        public String getPfsInstanceId() {
            return this.pfsInstanceId;
        }

        /**
         * @return pfsPath
         */
        public String getPfsPath() {
            return this.pfsPath;
        }

        /**
         * @return publicWeightId
         */
        public String getPublicWeightId() {
            return this.publicWeightId;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return registrationVersion
         */
        public String getRegistrationVersion() {
            return this.registrationVersion;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        /**
         * @return supportedGpuModels
         */
        public java.util.List<String> getSupportedGpuModels() {
            return this.supportedGpuModels;
        }

        /**
         * @return tuneArch
         */
        public String getTuneArch() {
            return this.tuneArch;
        }

        public static final class Builder {
            private String baseModelName; 
            private String commandPreview; 
            private java.util.Map<String, String> containerEnv; 
            private String customImageSource; 
            private String customModelName; 
            private String customOssBucketName; 
            private String customOssBucketPath; 
            private String DBInstanceClass; 
            private String defaultModelInputRange; 
            private String directCommand; 
            private String displayModelName; 
            private String gmtModified; 
            private java.util.List<GpuRequired> gpuRequired; 
            private String imageImportStatus; 
            private String imageName; 
            private String inferenceEngine; 
            private Long minimumCpu; 
            private Long minimumMemory; 
            private Long modelId; 
            private java.util.List<String> modelInputRanges; 
            private String modelName; 
            private java.util.Map<String, String> modelParams; 
            private String modelSeries; 
            private String modelSpec; 
            private String modelType; 
            private String ossPath; 
            private String pfsInstanceId; 
            private String pfsPath; 
            private String publicWeightId; 
            private String regionId; 
            private String registrationVersion; 
            private String source; 
            private java.util.List<String> supportedGpuModels; 
            private String tuneArch; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.baseModelName = model.baseModelName;
                this.commandPreview = model.commandPreview;
                this.containerEnv = model.containerEnv;
                this.customImageSource = model.customImageSource;
                this.customModelName = model.customModelName;
                this.customOssBucketName = model.customOssBucketName;
                this.customOssBucketPath = model.customOssBucketPath;
                this.DBInstanceClass = model.DBInstanceClass;
                this.defaultModelInputRange = model.defaultModelInputRange;
                this.directCommand = model.directCommand;
                this.displayModelName = model.displayModelName;
                this.gmtModified = model.gmtModified;
                this.gpuRequired = model.gpuRequired;
                this.imageImportStatus = model.imageImportStatus;
                this.imageName = model.imageName;
                this.inferenceEngine = model.inferenceEngine;
                this.minimumCpu = model.minimumCpu;
                this.minimumMemory = model.minimumMemory;
                this.modelId = model.modelId;
                this.modelInputRanges = model.modelInputRanges;
                this.modelName = model.modelName;
                this.modelParams = model.modelParams;
                this.modelSeries = model.modelSeries;
                this.modelSpec = model.modelSpec;
                this.modelType = model.modelType;
                this.ossPath = model.ossPath;
                this.pfsInstanceId = model.pfsInstanceId;
                this.pfsPath = model.pfsPath;
                this.publicWeightId = model.publicWeightId;
                this.regionId = model.regionId;
                this.registrationVersion = model.registrationVersion;
                this.source = model.source;
                this.supportedGpuModels = model.supportedGpuModels;
                this.tuneArch = model.tuneArch;
            } 

            /**
             * <p>The registered foundation model.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3.6-plus</p>
             */
            public Builder baseModelName(String baseModelName) {
                this.baseModelName = baseModelName;
                return this;
            }

            /**
             * <p>The preview of the full startup command for the default deployment configuration of the model. After selecting the specification and engine, use the corresponding CommandPreview in DescribeModelClassList.</p>
             * 
             * <strong>example:</strong>
             * <p>vllm serve /model/Qwen3-32B --tensor-parallel-size 4 --port 5000</p>
             */
            public Builder commandPreview(String commandPreview) {
                this.commandPreview = commandPreview;
                return this;
            }

            /**
             * <p>The container startup environment variables of the custom model registration.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;HF_HOME&quot;:&quot;/cache/hf&quot;}</p>
             */
            public Builder containerEnv(java.util.Map<String, String> containerEnv) {
                this.containerEnv = containerEnv;
                return this;
            }

            /**
             * <p>The source image address registered by the customer.</p>
             * 
             * <strong>example:</strong>
             * <p>registry.example.com/customer/model:v1</p>
             */
            public Builder customImageSource(String customImageSource) {
                this.customImageSource = customImageSource;
                return this;
            }

            /**
             * <p>The registration key of the custom model.</p>
             * 
             * <strong>example:</strong>
             * <p>Qwen3-32B</p>
             */
            public Builder customModelName(String customModelName) {
                this.customModelName = customModelName;
                return this;
            }

            /**
             * <p>The name of the source OSS bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>model-bucket</p>
             */
            public Builder customOssBucketName(String customOssBucketName) {
                this.customOssBucketName = customOssBucketName;
                return this;
            }

            /**
             * <p>The path in the source OSS bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>/models</p>
             */
            public Builder customOssBucketPath(String customOssBucketPath) {
                this.customOssBucketPath = customOssBucketPath;
                return this;
            }

            /**
             * <p>The deployment specification of the custom model registration.</p>
             * 
             * <strong>example:</strong>
             * <p>polardb.gpu.gn8is.4xlarge</p>
             */
            public Builder DBInstanceClass(String DBInstanceClass) {
                this.DBInstanceClass = DBInstanceClass;
                return this;
            }

            /**
             * <p>The default input range code returned by the model catalog. Do not infer this value.</p>
             * 
             * <strong>example:</strong>
             * <p>32k</p>
             */
            public Builder defaultModelInputRange(String defaultModelInputRange) {
                this.defaultModelInputRange = defaultModelInputRange;
                return this;
            }

            /**
             * <p>The direct startup command of the custom model registration.</p>
             * 
             * <strong>example:</strong>
             * <p>python -m vllm.entrypoints.openai.api_server</p>
             */
            public Builder directCommand(String directCommand) {
                this.directCommand = directCommand;
                return this;
            }

            /**
             * <p>The display name of the model.</p>
             * 
             * <strong>example:</strong>
             * <p>My Qwen3 32B</p>
             */
            public Builder displayModelName(String displayModelName) {
                this.displayModelName = displayModelName;
                return this;
            }

            /**
             * <p>The last modification time of the registration.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-07 20:57:20</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The supported GPU card types.</p>
             */
            public Builder gpuRequired(java.util.List<GpuRequired> gpuRequired) {
                this.gpuRequired = gpuRequired;
                return this;
            }

            /**
             * <p>The image import status. Valid values: Importing, Available, and Failed.</p>
             * 
             * <strong>example:</strong>
             * <p>Available</p>
             */
            public Builder imageImportStatus(String imageImportStatus) {
                this.imageImportStatus = imageImportStatus;
                return this;
            }

            /**
             * <p>The image address of the model service registered by the customer.</p>
             * 
             * <strong>example:</strong>
             * <p>registry.example.com/customer/model:v1</p>
             */
            public Builder imageName(String imageName) {
                this.imageName = imageName;
                return this;
            }

            /**
             * <p>The inference engine of the custom model registration.</p>
             * 
             * <strong>example:</strong>
             * <p>vllm</p>
             */
            public Builder inferenceEngine(String inferenceEngine) {
                this.inferenceEngine = inferenceEngine;
                return this;
            }

            /**
             * <p>The minimum CPU.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder minimumCpu(Long minimumCpu) {
                this.minimumCpu = minimumCpu;
                return this;
            }

            /**
             * <p>The minimum memory.</p>
             * 
             * <strong>example:</strong>
             * <p>16384</p>
             */
            public Builder minimumMemory(Long minimumMemory) {
                this.minimumMemory = minimumMemory;
                return this;
            }

            /**
             * <p>The registration ID of the custom model.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The full list of input range codes returned by the model catalog.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;32k&quot;,&quot;128k&quot;]</p>
             */
            public Builder modelInputRanges(java.util.List<String> modelInputRanges) {
                this.modelInputRanges = modelInputRanges;
                return this;
            }

            /**
             * <p>The model name.</p>
             * 
             * <strong>example:</strong>
             * <p>Qwen3-32B-GPTQ-Int4</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The startup parameters of the custom model registration.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;--max-model-len&quot;:&quot;32768&quot;}</p>
             */
            public Builder modelParams(java.util.Map<String, String> modelParams) {
                this.modelParams = modelParams;
                return this;
            }

            /**
             * <p>The model series.</p>
             * 
             * <strong>example:</strong>
             * <p>BERT</p>
             */
            public Builder modelSeries(String modelSeries) {
                this.modelSeries = modelSeries;
                return this;
            }

            /**
             * <p>The model billing specification, which may differ from the deployed model name.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3-32b</p>
             */
            public Builder modelSpec(String modelSpec) {
                this.modelSpec = modelSpec;
                return this;
            }

            /**
             * <p>The model type.</p>
             * 
             * <strong>example:</strong>
             * <p>custom</p>
             */
            public Builder modelType(String modelType) {
                this.modelType = modelType;
                return this;
            }

            /**
             * <p>The OSS path of the custom model.</p>
             * 
             * <strong>example:</strong>
             * <p>/my-model-bucket/models</p>
             */
            public Builder ossPath(String ossPath) {
                this.ossPath = ossPath;
                return this;
            }

            /**
             * <p>The ID of the AI cache instance for the PFS source.</p>
             * 
             * <strong>example:</strong>
             * <p>pfs-example</p>
             */
            public Builder pfsInstanceId(String pfsInstanceId) {
                this.pfsInstanceId = pfsInstanceId;
                return this;
            }

            /**
             * <p>The absolute weight directory for the PFS source.</p>
             * 
             * <strong>example:</strong>
             * <p>/weights/my-qwen</p>
             */
            public Builder pfsPath(String pfsPath) {
                this.pfsPath = pfsPath;
                return this;
            }

            /**
             * <p>The model name in the public weight directory.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3.6-plus</p>
             */
            public Builder publicWeightId(String publicWeightId) {
                this.publicWeightId = publicWeightId;
                return this;
            }

            /**
             * <p>The registered storage region.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The registration version fingerprint of the model-level configuration. Pass this value as is to ExpectedRegistrationVersion when modifying the model-level configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>dd606c9aabc677d318dcd242e17418bd</p>
             */
            public Builder registrationVersion(String registrationVersion) {
                this.registrationVersion = registrationVersion;
                return this;
            }

            /**
             * <p>The weight source. Valid values: oss, pfs, and public.</p>
             * 
             * <strong>example:</strong>
             * <p>pfs</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The supported GPU models.</p>
             */
            public Builder supportedGpuModels(java.util.List<String> supportedGpuModels) {
                this.supportedGpuModels = supportedGpuModels;
                return this;
            }

            /**
             * <p>The model fine-tuning architecture.</p>
             * 
             * <strong>example:</strong>
             * <p>swift</p>
             */
            public Builder tuneArch(String tuneArch) {
                this.tuneArch = tuneArch;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
