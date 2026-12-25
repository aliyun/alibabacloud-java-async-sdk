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
 * {@link RecipeEvalDetailView} extends {@link TeaModel}
 *
 * <p>RecipeEvalDetailView</p>
 */
public class RecipeEvalDetailView extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Command")
    private String command;

    @com.aliyun.core.annotation.NameInMap("DetailId")
    private Long detailId;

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
    private RecipeResourceView resource;

    @com.aliyun.core.annotation.NameInMap("RuntimeMinutes")
    private Integer runtimeMinutes;

    private RecipeEvalDetailView(Builder builder) {
        this.command = builder.command;
        this.detailId = builder.detailId;
        this.envs = builder.envs;
        this.image = builder.image;
        this.isDefaultDetail = builder.isDefaultDetail;
        this.model = builder.model;
        this.paramsJson = builder.paramsJson;
        this.renderer = builder.renderer;
        this.resource = builder.resource;
        this.runtimeMinutes = builder.runtimeMinutes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RecipeEvalDetailView create() {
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
     * @return detailId
     */
    public Long getDetailId() {
        return this.detailId;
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
    public RecipeResourceView getResource() {
        return this.resource;
    }

    /**
     * @return runtimeMinutes
     */
    public Integer getRuntimeMinutes() {
        return this.runtimeMinutes;
    }

    public static final class Builder {
        private String command; 
        private Long detailId; 
        private java.util.Map<String, String> envs; 
        private String image; 
        private Boolean isDefaultDetail; 
        private String model; 
        private java.util.Map<String, ?> paramsJson; 
        private String renderer; 
        private RecipeResourceView resource; 
        private Integer runtimeMinutes; 

        private Builder() {
        } 

        private Builder(RecipeEvalDetailView model) {
            this.command = model.command;
            this.detailId = model.detailId;
            this.envs = model.envs;
            this.image = model.image;
            this.isDefaultDetail = model.isDefaultDetail;
            this.model = model.model;
            this.paramsJson = model.paramsJson;
            this.renderer = model.renderer;
            this.resource = model.resource;
            this.runtimeMinutes = model.runtimeMinutes;
        } 

        /**
         * <p>评测启动命令</p>
         * 
         * <strong>example:</strong>
         * <p>python -m verl.trainer.main_ppo val_only=true</p>
         */
        public Builder command(String command) {
            this.command = command;
            return this;
        }

        /**
         * <p>评测子表行 ID，恒为具体解析出的行</p>
         * 
         * <strong>example:</strong>
         * <p>3001</p>
         */
        public Builder detailId(Long detailId) {
            this.detailId = detailId;
            return this;
        }

        /**
         * <p>评测子表的模板环境变量，map&lt;string,string&gt;，含值全量回显（不脱敏）；因此模板内不得存放凭据。Mode=Eval 的作业取本子表的值，与训练子表各自独立</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;PYTHONPATH&quot;:&quot;/opt/eval/verl&quot;}</p>
         */
        public Builder envs(java.util.Map<String, String> envs) {
            this.envs = envs;
            return this;
        }

        /**
         * <p>评测镜像，digest 固定</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/rls/verl@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * <p>是否由平台显式发布为共享默认评测子表。解析先查当前工作空间默认，再回退官方预置发布的公共默认。false 为私有明细；其他空空间明细不会自动作为公共默认。继承仍需当前操作工作空间 RAM 权限。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isDefaultDetail(Boolean isDefaultDetail) {
            this.isDefaultDetail = isDefaultDetail;
            return this;
        }

        /**
         * <p>子表所属模型名</p>
         * 
         * <strong>example:</strong>
         * <p>qwen</p>
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * <p>框架默认参数层，原始 JSON 对象回显</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;data.val_files&quot;:[&quot;/mnt/input/gsm8k/test.parquet&quot;]}</p>
         */
        public Builder paramsJson(java.util.Map<String, ?> paramsJson) {
            this.paramsJson = paramsJson;
            return this;
        }

        /**
         * <p>配置渲染器，取值：hydra</p>
         * 
         * <strong>example:</strong>
         * <p>hydra</p>
         */
        public Builder renderer(String renderer) {
            this.renderer = renderer;
            return this;
        }

        /**
         * <p>已解析的评测资源池</p>
         */
        public Builder resource(RecipeResourceView resource) {
            this.resource = resource;
            return this;
        }

        /**
         * <p>预计运行时长（分钟）；0 表示模板不表态，作业不设运行时长上限</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder runtimeMinutes(Integer runtimeMinutes) {
            this.runtimeMinutes = runtimeMinutes;
            return this;
        }

        public RecipeEvalDetailView build() {
            return new RecipeEvalDetailView(this);
        } 

    } 

}
