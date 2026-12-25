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
 * {@link RecipeResource} extends {@link TeaModel}
 *
 * <p>RecipeResource</p>
 */
public class RecipeResource extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ResourceType")
    private String resourceType;

    @com.aliyun.core.annotation.NameInMap("Specs")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<RecipeSpec> specs;

    private RecipeResource(Builder builder) {
        this.resourceType = builder.resourceType;
        this.specs = builder.specs;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RecipeResource create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    /**
     * @return specs
     */
    public java.util.List<RecipeSpec> getSpecs() {
        return this.specs;
    }

    public static final class Builder {
        private String resourceType; 
        private java.util.List<RecipeSpec> specs; 

        private Builder() {
        } 

        private Builder(RecipeResource model) {
            this.resourceType = model.resourceType;
            this.specs = model.specs;
        } 

        /**
         * <p>资源池类型，取值：train / eval / inference；留空则由存储层按所属槽位默认，训练子表的 TrainResource 必须为 train、InferenceResource 必须为 inference，评测子表的资源必须为 eval，不允许跨类型共享</p>
         * 
         * <strong>example:</strong>
         * <p>train</p>
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <p>资源规格 JSON 数组，采用 CustomJob 资源形状（扁平的 pod_count / ecs_spec / cpu / memory / gpu / gpu_type / shared_memory / quota_id）；原样透传，必填。当前由 Recipe 启动 RLJob 的路径只消费单个 train 规格、单一配额且不支持 ecs_spec，多规格 / 多配额 / ecs_spec 需待 RLJob 侧开放</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;PodCount&quot;:1,&quot;CPU&quot;:&quot;4&quot;,&quot;Memory&quot;:&quot;8Gi&quot;,&quot;GPU&quot;:&quot;1&quot;,&quot;GPUType&quot;:&quot;A100&quot;,&quot;QuotaId&quot;:&quot;quotag2uo09dyp40&quot;}]</p>
         */
        public Builder specs(java.util.List<RecipeSpec> specs) {
            this.specs = specs;
            return this;
        }

        public RecipeResource build() {
            return new RecipeResource(this);
        } 

    } 

}
