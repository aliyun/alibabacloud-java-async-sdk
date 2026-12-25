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
         * <p>训练启动命令（argv 形态）。选填：留空表示模板不表态，建作业时由 TrainingConfig 的 pai.entrypoint 或 TrainingParamsJson 里的字符串型 pai.entrypoint（模块形态）供给，全都缺则建作业返回 400 configuration.pai.entrypoint: nonempty argv required。填写时它是作业的 pai.entrypoint 来源，但参数层的字符串型 pai.entrypoint 优先（模块形态），此时 Command 存而不生效——模块形态的模板应当留空而不是填一个永远不执行的占位命令</p>
         * 
         * <strong>example:</strong>
         * <p>python -m verl.trainer.main_ppo</p>
         */
        public Builder command(String command) {
            this.command = command;
            return this;
        }

        /**
         * <p>模板环境变量，map&lt;string,string&gt;；建作业时与请求的 Envs 按 key 合并，同名以请求为准。禁止放入凭据；以 <em>PAI_PRIVATE_ENV</em> 开头的名字会被拒。缺省与传空对象均表示模板不设环境变量；平台占用的名字（如 HF_HOME、TMPDIR、RLS_ 前缀）不在创建时拦，但会在建作业时被拒</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;PYTHONPATH&quot;:&quot;/workspace/verl&quot;}</p>
         */
        public Builder envs(java.util.Map<String, String> envs) {
            this.envs = envs;
            return this;
        }

        /**
         * <p>训练镜像。选填：留空表示模板不表态，建作业时由 JobSpecs[].Image 供给，两者都缺则建作业返回 400 JobSpecs.Image: must not be blank。填写时必须固定到 sha256 摘要（name@sha256:&lt;64 位十六进制&gt;）或显式 tag（name:tag）；裸镜像名（隐式 :latest）会被拒绝</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/rls/verl@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * <p>推理侧（rollout）镜像，出现时必须固定到 sha256 摘要（name@sha256:&lt;64 位十六进制&gt;）或显式 tag（name:tag）；仅 TrainerMode=DisaggregateAsync 时消费（构建 rollout 池），其余形态下存而不生效</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/rls/sglang@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        public Builder inferenceImage(String inferenceImage) {
            this.inferenceImage = inferenceImage;
            return this;
        }

        /**
         * <p>推理侧框架默认参数层，原始 JSON 对象；在所有 Train 模式下恒参与合并（rollout 池本身仍只在 DisaggregateAsync 下构建），同名键压过 TrainingParamsJson（与请求侧 TrainingConfig &lt; RolloutConfig 的优先级一致），其余形态下存而不生效</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;actor_rollout_ref.rollout.name&quot;:&quot;sglang&quot;,&quot;trainer.disaggregated.enable&quot;:true,&quot;trainer.disaggregated.mode&quot;:&quot;full&quot;,&quot;trainer.train_mode&quot;:&quot;rl_training&quot;}</p>
         */
        public Builder inferenceParamsJson(java.util.Map<String, ?> inferenceParamsJson) {
            this.inferenceParamsJson = inferenceParamsJson;
            return this;
        }

        /**
         * <p>推理侧内联资源池；与 InferenceResourceId 二选一，必须为 inference 类型，仅 TrainerMode=SeparateAsync 时消费。规格形状与训练侧一致（Specs 的 pod_count 为 rollout 副本数），不得携带 quota_id，配额由 CreateRLJob.ResourceId 供给；引用既有池时须满足来源 Recipe 的工作空间范围和读取权限。</p>
         */
        public Builder inferenceResource(RecipeResource inferenceResource) {
            this.inferenceResource = inferenceResource;
            return this;
        }

        /**
         * <p>引用既有推理侧资源池行 ID；与 InferenceResource 二选一，仅 TrainerMode=SeparateAsync 时消费，不存在返回 Recipe.InvalidParameter（400），原有资源类型校验保持。该行须从当前租户及工作空间的来源 Recipe 或公共官方来源 Recipe 到达，同时通过本次 paidlc:CreateRecipe 与来源 paidlc:GetRecipe 鉴权；同一行的任一可读来源即可，无需 SourceRecipeId。</p>
         * 
         * <strong>example:</strong>
         * <p>1002</p>
         */
        public Builder inferenceResourceId(Long inferenceResourceId) {
            this.inferenceResourceId = inferenceResourceId;
            return this;
        }

        /**
         * <p>仅平台调用方可置 true，且仍须通过本次 WorkspaceId 的 RAM 鉴权。custom 发布的默认限其工作空间；官方 preset 发布的默认不绑定用户空间，作为公共官方回退。继承先查当前空间默认，再回退公共官方默认。false 为普通明细，不参加默认继承，但通过来源 Recipe 的读取鉴权后仍可按 ID 引用；其他空空间明细不会自动公开。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isDefaultDetail(Boolean isDefaultDetail) {
            this.isDefaultDetail = isDefaultDetail;
            return this;
        }

        /**
         * <p>子表所属模型名；留空则继承主行 Model</p>
         * 
         * <strong>example:</strong>
         * <p>qwen</p>
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * <p>配置渲染器，取值：hydra；一期仅实现 hydra，留空即默认</p>
         * 
         * <strong>example:</strong>
         * <p>hydra</p>
         */
        public Builder renderer(String renderer) {
            this.renderer = renderer;
            return this;
        }

        /**
         * <p>预计运行时长（分钟），须 &gt;= 0；0 与缺省均表示模板不表态，作业不设运行时长上限（无平台默认值）</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        public Builder runtimeMinutes(Integer runtimeMinutes) {
            this.runtimeMinutes = runtimeMinutes;
            return this;
        }

        /**
         * <p>默认 checkpoint 保存间隔步数，须 &gt;= -1；-1 表示不保存</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder saveIntervalStepsDefault(Integer saveIntervalStepsDefault) {
            this.saveIntervalStepsDefault = saveIntervalStepsDefault;
            return this;
        }

        /**
         * <p>训练侧内联资源池；与 TrainResourceId 二选一，内联资源必须为 train 类型。引用既有池时须满足来源 Recipe 的工作空间范围和读取权限。</p>
         */
        public Builder trainResource(RecipeResource trainResource) {
            this.trainResource = trainResource;
            return this;
        }

        /**
         * <p>引用既有训练侧资源池行 ID；与 TrainResource 二选一，不存在返回 Recipe.InvalidParameter（400），原有资源类型校验保持。该行须从当前租户及工作空间的来源 Recipe 或公共官方来源 Recipe 到达，同时通过本次 paidlc:CreateRecipe 与来源 paidlc:GetRecipe 鉴权；同一行的任一可读来源即可，无需 SourceRecipeId。</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        public Builder trainResourceId(Long trainResourceId) {
            this.trainResourceId = trainResourceId;
            return this;
        }

        /**
         * <p>训推执行形态，取值：ColocateSync / DisaggregateAsync（旧拼写 Sync、ColocateAsync 归一为 ColocateSync，SeparateAsync 归一为 DisaggregateAsync）；DisaggregateAsync 的 rollout 侧由 InferenceImage + InferenceResource 供给，创建模板时不强制填写，缺失会在建作业时按可行动性归因到 RecipeId 或 JobSpecs。由调用方给定，平台不覆盖</p>
         * 
         * <strong>example:</strong>
         * <p>ColocateSync</p>
         */
        public Builder trainerMode(String trainerMode) {
            this.trainerMode = trainerMode;
            return this;
        }

        /**
         * <p>训练侧框架默认参数层，原始 JSON 对象；作为默认值层，创建时不做保留键校验，出现时必须是合法 JSON 对象。不含路径与实验名时，建作业的请求需自带这些键</p>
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
