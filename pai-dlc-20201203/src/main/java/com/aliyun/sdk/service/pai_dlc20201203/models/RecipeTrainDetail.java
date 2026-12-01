// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link RecipeTrainDetail} extends {@link TeaModel}
 *
 * <p>RecipeTrainDetail</p>
 */
public class RecipeTrainDetail extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Command")
    private String command;

    @com.aliyun.core.annotation.NameInMap("Envs")
    private java.util.Map<String, String> envs;

    @com.aliyun.core.annotation.NameInMap("Image")
    private String image;

    @com.aliyun.core.annotation.NameInMap("InferenceImage")
    private String inferenceImage;

    @com.aliyun.core.annotation.NameInMap("InferenceParamsJson")
    private java.util.Map<String, ?> inferenceParamsJson;

    @com.aliyun.core.annotation.NameInMap("InferenceResource")
    private RecipeResource inferenceResource;

    @com.aliyun.core.annotation.NameInMap("InferenceResourceId")
    private Long inferenceResourceId;

    @com.aliyun.core.annotation.NameInMap("IsDefaultDetail")
    private Boolean isDefaultDetail;

    @com.aliyun.core.annotation.NameInMap("Model")
    private String model;

    @com.aliyun.core.annotation.NameInMap("Renderer")
    private String renderer;

    @com.aliyun.core.annotation.NameInMap("RuntimeMinutes")
    private Integer runtimeMinutes;

    @com.aliyun.core.annotation.NameInMap("SaveIntervalStepsDefault")
    private Integer saveIntervalStepsDefault;

    @com.aliyun.core.annotation.NameInMap("TrainResource")
    private RecipeResource trainResource;

    @com.aliyun.core.annotation.NameInMap("TrainResourceId")
    private Long trainResourceId;

    @com.aliyun.core.annotation.NameInMap("TrainerMode")
    private String trainerMode;

    @com.aliyun.core.annotation.NameInMap("TrainingParamsJson")
    private java.util.Map<String, ?> trainingParamsJson;

    private RecipeTrainDetail(Builder builder) {
        this.command = builder.command;
        this.envs = builder.envs;
        this.image = builder.image;
        this.inferenceImage = builder.inferenceImage;
        this.inferenceParamsJson = builder.inferenceParamsJson;
        this.inferenceResource = builder.inferenceResource;
        this.inferenceResourceId = builder.inferenceResourceId;
        this.isDefaultDetail = builder.isDefaultDetail;
        this.model = builder.model;
        this.renderer = builder.renderer;
        this.runtimeMinutes = builder.runtimeMinutes;
        this.saveIntervalStepsDefault = builder.saveIntervalStepsDefault;
        this.trainResource = builder.trainResource;
        this.trainResourceId = builder.trainResourceId;
        this.trainerMode = builder.trainerMode;
        this.trainingParamsJson = builder.trainingParamsJson;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RecipeTrainDetail create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return command
     */
    public String getCommand() {
        return this.command;
    }

    /**
     * @return envs
     */
    public java.util.Map<String, String> getEnvs() {
        return this.envs;
    }

    /**
     * @return image
     */
    public String getImage() {
        return this.image;
    }

    /**
     * @return inferenceImage
     */
    public String getInferenceImage() {
        return this.inferenceImage;
    }

    /**
     * @return inferenceParamsJson
     */
    public java.util.Map<String, ?> getInferenceParamsJson() {
        return this.inferenceParamsJson;
    }

    /**
     * @return inferenceResource
     */
    public RecipeResource getInferenceResource() {
        return this.inferenceResource;
    }

    /**
     * @return inferenceResourceId
     */
    public Long getInferenceResourceId() {
        return this.inferenceResourceId;
    }

    /**
     * @return isDefaultDetail
     */
    public Boolean getIsDefaultDetail() {
        return this.isDefaultDetail;
    }

    /**
     * @return model
     */
    public String getModel() {
        return this.model;
    }

    /**
     * @return renderer
     */
    public String getRenderer() {
        return this.renderer;
    }

    /**
     * @return runtimeMinutes
     */
    public Integer getRuntimeMinutes() {
        return this.runtimeMinutes;
    }

    /**
     * @return saveIntervalStepsDefault
     */
    public Integer getSaveIntervalStepsDefault() {
        return this.saveIntervalStepsDefault;
    }

    /**
     * @return trainResource
     */
    public RecipeResource getTrainResource() {
        return this.trainResource;
    }

    /**
     * @return trainResourceId
     */
    public Long getTrainResourceId() {
        return this.trainResourceId;
    }

    /**
     * @return trainerMode
     */
    public String getTrainerMode() {
        return this.trainerMode;
    }

    /**
     * @return trainingParamsJson
     */
    public java.util.Map<String, ?> getTrainingParamsJson() {
        return this.trainingParamsJson;
    }

    public static final class Builder {
        private String command; 
        private java.util.Map<String, String> envs; 
        private String image; 
        private String inferenceImage; 
        private java.util.Map<String, ?> inferenceParamsJson; 
        private RecipeResource inferenceResource; 
        private Long inferenceResourceId; 
        private Boolean isDefaultDetail; 
        private String model; 
        private String renderer; 
        private Integer runtimeMinutes; 
        private Integer saveIntervalStepsDefault; 
        private RecipeResource trainResource; 
        private Long trainResourceId; 
        private String trainerMode; 
        private java.util.Map<String, ?> trainingParamsJson; 

        private Builder() {
        } 

        private Builder(RecipeTrainDetail model) {
            this.command = model.command;
            this.envs = model.envs;
            this.image = model.image;
            this.inferenceImage = model.inferenceImage;
            this.inferenceParamsJson = model.inferenceParamsJson;
            this.inferenceResource = model.inferenceResource;
            this.inferenceResourceId = model.inferenceResourceId;
            this.isDefaultDetail = model.isDefaultDetail;
            this.model = model.model;
            this.renderer = model.renderer;
            this.runtimeMinutes = model.runtimeMinutes;
            this.saveIntervalStepsDefault = model.saveIntervalStepsDefault;
            this.trainResource = model.trainResource;
            this.trainResourceId = model.trainResourceId;
            this.trainerMode = model.trainerMode;
            this.trainingParamsJson = model.trainingParamsJson;
        } 

        /**
         * <p>The training startup command in argv format. This parameter is optional. If left empty, the template does not specify a command, and the command is provided by pai.entrypoint in TrainingConfig or the string-type pai.entrypoint in TrainingParamsJson (module format) when the job is created. If all are missing, the job creation returns a 400 error: configuration.pai.entrypoint: nonempty argv required. When specified, it serves as the source of pai.entrypoint for the job. However, the string-type pai.entrypoint at the parameter level takes precedence (module format). In this case, the Command is stored but does not take effect. Templates in module format should be left empty instead of being filled with a placeholder command that is never executed.</p>
         * 
         * <strong>example:</strong>
         * <p>python -m verl.trainer.main_ppo</p>
         */
        public Builder command(String command) {
            this.command = command;
            return this;
        }

        /**
         * <p>The template environment variables, in map&lt;string,string&gt; format. When a job is created, these variables are merged with the Envs in the request by key. If a key exists in both, the value in the request takes precedence. Credentials are prohibited. Names starting with <em>PAI_PRIVATE_ENV</em> are rejected. Both the default value and an empty object indicate that the template does not set environment variables. Names reserved by the platform, such as HF_HOME, TMPDIR, and prefixes starting with RLS_, are not blocked during creation but are rejected during job creation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;PYTHONPATH&quot;:&quot;/workspace/verl&quot;}</p>
         */
        public Builder envs(java.util.Map<String, String> envs) {
            this.envs = envs;
            return this;
        }

        /**
         * <p>The training image. This parameter is optional. If left empty, the template does not specify an image, and the image is provided by JobSpecs[].Image when the job is created. If both are missing, the job creation returns a 400 error: JobSpecs.Image: must not be blank. When specified, the image must be pinned to a sha256 digest (name@sha256:&lt;64-character hexadecimal&gt;) or an explicit tag (name:tag). Bare image names with an implicit :latest tag are rejected.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/rls/verl@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * <p>The inference-side rollout image. When specified, it must be pinned to a sha256 digest (name@sha256:&lt;64-character hexadecimal&gt;) or an explicit tag (name:tag). This image is consumed only when TrainerMode is set to DisaggregateAsync to build the rollout pool. In other modes, it is stored but does not take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/rls/sglang@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        public Builder inferenceImage(String inferenceImage) {
            this.inferenceImage = inferenceImage;
            return this;
        }

        /**
         * <p>The default parameter layer for the inference-side framework, represented as a raw JSON object. It always participates in merging in all Train modes, although the rollout pool itself is built only in DisaggregateAsync mode. Keys with the same name override those in TrainingParamsJson, which is consistent with the priority of TrainingConfig &lt; RolloutConfig on the request side. In other modes, it is stored but does not take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;actor_rollout_ref.rollout.name&quot;:&quot;sglang&quot;,&quot;trainer.disaggregated.enable&quot;:true,&quot;trainer.disaggregated.mode&quot;:&quot;full&quot;,&quot;trainer.train_mode&quot;:&quot;rl_training&quot;}</p>
         */
        public Builder inferenceParamsJson(java.util.Map<String, ?> inferenceParamsJson) {
            this.inferenceParamsJson = inferenceParamsJson;
            return this;
        }

        /**
         * <p>The inference-side inline resource pool. You must specify either this parameter or InferenceResourceId. The resource must be of the inference type and is consumed only when TrainerMode is set to SeparateAsync. The specification shape is consistent with the training side, where pod_count in Specs represents the number of rollout replicas. It must not contain quota_id, as the quota is provided by CreateRLJob.ResourceId. When referencing an existing pool, the workspace scope and read permissions of the source Recipe must be met.</p>
         */
        public Builder inferenceResource(RecipeResource inferenceResource) {
            this.inferenceResource = inferenceResource;
            return this;
        }

        /**
         * <p>The ID of the referenced existing inference-side resource pool row. You must specify either this parameter or InferenceResource. This parameter is consumed only when TrainerMode is set to SeparateAsync. If the ID does not exist, a Recipe.InvalidParameter (400) error is returned, and the original resource type validation is maintained. The row must be reachable from the source Recipe of the current tenant and workspace or a public official source Recipe, and must pass both the current paidlc:CreateRecipe and the source paidlc:GetRecipe authentication. Any readable source for the same row is sufficient, and SourceRecipeId is not required.</p>
         * 
         * <strong>example:</strong>
         * <p>1002</p>
         */
        public Builder inferenceResourceId(Long inferenceResourceId) {
            this.inferenceResourceId = inferenceResourceId;
            return this;
        }

        /**
         * <p>Only platform callers can set this parameter to true, and they must still pass RAM authentication for the current WorkspaceId. Defaults published by custom recipes are limited to their respective workspaces. Defaults published by official presets are not bound to a user workspace and serve as a public official fallback. The inheritance mechanism first checks the default of the current workspace and then falls back to the public official default. If set to false, the record acts as a regular detail and does not participate in default inheritance. However, it can still be referenced by ID after passing read authentication for the source Recipe. Details in other empty workspaces are not automatically made public.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isDefaultDetail(Boolean isDefaultDetail) {
            this.isDefaultDetail = isDefaultDetail;
            return this;
        }

        /**
         * <p>The name of the model to which the child table belongs. If left empty, the Model of the main row is inherited.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen</p>
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * <p>The configuration renderer. Valid values: hydra. In the first phase, only hydra is implemented. If left empty, the default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>hydra</p>
         */
        public Builder renderer(String renderer) {
            this.renderer = renderer;
            return this;
        }

        /**
         * <p>The estimated runtime in minutes. The value must be greater than or equal to 0. Both 0 and the default value indicate that the template does not specify a runtime, and no upper limit is set for the job runtime. The platform does not provide a default value.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        public Builder runtimeMinutes(Integer runtimeMinutes) {
            this.runtimeMinutes = runtimeMinutes;
            return this;
        }

        /**
         * <p>The default checkpoint save interval in steps. The value must be greater than or equal to -1. A value of -1 indicates that checkpoints are not saved.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder saveIntervalStepsDefault(Integer saveIntervalStepsDefault) {
            this.saveIntervalStepsDefault = saveIntervalStepsDefault;
            return this;
        }

        /**
         * <p>The training-side inline resource pool. You must specify either this parameter or TrainResourceId. The inline resource must be of the train type. When referencing an existing pool, the workspace scope and read permissions of the source Recipe must be met.</p>
         */
        public Builder trainResource(RecipeResource trainResource) {
            this.trainResource = trainResource;
            return this;
        }

        /**
         * <p>The ID of the referenced existing training-side resource pool row. You must specify either this parameter or TrainResource. If the ID does not exist, a Recipe.InvalidParameter (400) error is returned, and the original resource type validation is maintained. The row must be reachable from the source Recipe of the current tenant and workspace or a public official source Recipe, and must pass both the current paidlc:CreateRecipe and the source paidlc:GetRecipe authentication. Any readable source for the same row is sufficient, and SourceRecipeId is not required.</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        public Builder trainResourceId(Long trainResourceId) {
            this.trainResourceId = trainResourceId;
            return this;
        }

        /**
         * <p>The training and inference execution mode. Valid values: ColocateSync and DisaggregateAsync. The legacy spellings Sync and ColocateAsync are normalized to ColocateSync, and SeparateAsync is normalized to DisaggregateAsync. For DisaggregateAsync, the rollout side is provided by InferenceImage and InferenceResource. This parameter is not mandatory when creating a template. If missing, it is attributed to RecipeId or JobSpecs based on actionability during job creation. This parameter is specified by the caller and is not overridden by the platform.</p>
         * 
         * <strong>example:</strong>
         * <p>ColocateSync</p>
         */
        public Builder trainerMode(String trainerMode) {
            this.trainerMode = trainerMode;
            return this;
        }

        /**
         * <p>The default parameter layer for the training-side framework, represented as a raw JSON object. As a default value layer, reserved key validation is not performed during creation. When specified, it must be a valid JSON object. If it does not contain paths and experiment names, the job creation request must provide these keys.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;algorithm.adv_estimator&quot;:&quot;gae&quot;,&quot;data.train_files&quot;:[&quot;/mnt/input/gsm8k/train.parquet&quot;]}</p>
         */
        public Builder trainingParamsJson(java.util.Map<String, ?> trainingParamsJson) {
            this.trainingParamsJson = trainingParamsJson;
            return this;
        }

        public RecipeTrainDetail build() {
            return new RecipeTrainDetail(this);
        } 

    } 

}
