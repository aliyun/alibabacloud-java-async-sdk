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
 * {@link RecipeEvalDetail} extends {@link TeaModel}
 *
 * <p>RecipeEvalDetail</p>
 */
public class RecipeEvalDetail extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Command")
    private String command;

    @com.aliyun.core.annotation.NameInMap("Envs")
    private java.util.Map<String, String> envs;

    @com.aliyun.core.annotation.NameInMap("Image")
    private String image;

    @com.aliyun.core.annotation.NameInMap("IsDefaultDetail")
    private Boolean isDefaultDetail;

    @com.aliyun.core.annotation.NameInMap("Model")
    private String model;

    @com.aliyun.core.annotation.NameInMap("ParamsJson")
    private java.util.Map<String, ?> paramsJson;

    @com.aliyun.core.annotation.NameInMap("Renderer")
    private String renderer;

    @com.aliyun.core.annotation.NameInMap("Resource")
    private RecipeResource resource;

    @com.aliyun.core.annotation.NameInMap("ResourceId")
    private Long resourceId;

    @com.aliyun.core.annotation.NameInMap("RuntimeMinutes")
    private Integer runtimeMinutes;

    private RecipeEvalDetail(Builder builder) {
        this.command = builder.command;
        this.envs = builder.envs;
        this.image = builder.image;
        this.isDefaultDetail = builder.isDefaultDetail;
        this.model = builder.model;
        this.paramsJson = builder.paramsJson;
        this.renderer = builder.renderer;
        this.resource = builder.resource;
        this.resourceId = builder.resourceId;
        this.runtimeMinutes = builder.runtimeMinutes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RecipeEvalDetail create() {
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
     * @return paramsJson
     */
    public java.util.Map<String, ?> getParamsJson() {
        return this.paramsJson;
    }

    /**
     * @return renderer
     */
    public String getRenderer() {
        return this.renderer;
    }

    /**
     * @return resource
     */
    public RecipeResource getResource() {
        return this.resource;
    }

    /**
     * @return resourceId
     */
    public Long getResourceId() {
        return this.resourceId;
    }

    /**
     * @return runtimeMinutes
     */
    public Integer getRuntimeMinutes() {
        return this.runtimeMinutes;
    }

    public static final class Builder {
        private String command; 
        private java.util.Map<String, String> envs; 
        private String image; 
        private Boolean isDefaultDetail; 
        private String model; 
        private java.util.Map<String, ?> paramsJson; 
        private String renderer; 
        private RecipeResource resource; 
        private Long resourceId; 
        private Integer runtimeMinutes; 

        private Builder() {
        } 

        private Builder(RecipeEvalDetail model) {
            this.command = model.command;
            this.envs = model.envs;
            this.image = model.image;
            this.isDefaultDetail = model.isDefaultDetail;
            this.model = model.model;
            this.paramsJson = model.paramsJson;
            this.renderer = model.renderer;
            this.resource = model.resource;
            this.resourceId = model.resourceId;
            this.runtimeMinutes = model.runtimeMinutes;
        } 

        /**
         * <p>评测启动命令（argv 形态）。选填：留空表示模板不表态，建作业时由调用方供给；参数层的字符串型 pai.entrypoint（模块形态）优先于本字段，此时 Command 存而不生效</p>
         * 
         * <strong>example:</strong>
         * <p>python -m verl.trainer.main_ppo val_only=true</p>
         */
        public Builder command(String command) {
            this.command = command;
            return this;
        }

        /**
         * <p>模板环境变量，map&lt;string,string&gt;；评测作业取本子表的值（与训练子表各自独立，因为两侧镜像不同）。建作业时与请求的 Envs 按 key 合并，同名以请求为准；禁止放入凭据，以 <em>PAI_PRIVATE_ENV</em> 开头的名字会被拒</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;PYTHONPATH&quot;:&quot;/opt/eval/verl&quot;}</p>
         */
        public Builder envs(java.util.Map<String, String> envs) {
            this.envs = envs;
            return this;
        }

        /**
         * <p>评测镜像。选填：留空表示模板不表态，建作业时由调用方供给。填写时必须固定到 sha256 摘要（name@sha256:&lt;64 位十六进制&gt;）或显式 tag（name:tag）；裸镜像名（隐式 :latest）会被拒绝</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/rls/verl@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        public Builder image(String image) {
            this.image = image;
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
         * <p>框架默认参数层，原始 JSON 对象；作为默认值层，创建时不做保留键校验，出现时必须是合法 JSON</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;data.val_files&quot;:[&quot;/mnt/input/gsm8k/test.parquet&quot;]}</p>
         */
        public Builder paramsJson(java.util.Map<String, ?> paramsJson) {
            this.paramsJson = paramsJson;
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
         * <p>内联资源池；与 ResourceId 二选一，内联资源必须为 eval 类型。引用既有池时须满足来源 Recipe 的工作空间范围和读取权限。</p>
         */
        public Builder resource(RecipeResource resource) {
            this.resource = resource;
            return this;
        }

        /**
         * <p>引用既有评测资源池行 ID；与 Resource 二选一，不存在返回 Recipe.InvalidParameter（400），原有资源类型校验保持。该行须从当前租户及工作空间的来源 Recipe 或公共官方来源 Recipe 到达，同时通过本次 paidlc:CreateRecipe 与来源 paidlc:GetRecipe 鉴权；同一行的任一可读来源即可，无需 SourceRecipeId。</p>
         * 
         * <strong>example:</strong>
         * <p>1002</p>
         */
        public Builder resourceId(Long resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * <p>预计运行时长（分钟），须 &gt;= 0；0 与缺省均表示模板不表态，作业不设运行时长上限（无平台默认值）</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder runtimeMinutes(Integer runtimeMinutes) {
            this.runtimeMinutes = runtimeMinutes;
            return this;
        }

        public RecipeEvalDetail build() {
            return new RecipeEvalDetail(this);
        } 

    } 

}
