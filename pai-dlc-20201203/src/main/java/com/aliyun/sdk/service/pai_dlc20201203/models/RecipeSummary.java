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
 * {@link RecipeSummary} extends {@link TeaModel}
 *
 * <p>RecipeSummary</p>
 */
public class RecipeSummary extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AlgorithmLabel")
    private java.util.List<String> algorithmLabel;

    @com.aliyun.core.annotation.NameInMap("Creator")
    private String creator;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("GmtCreateTime")
    private String gmtCreateTime;

    @com.aliyun.core.annotation.NameInMap("GmtModifyTime")
    private String gmtModifyTime;

    @com.aliyun.core.annotation.NameInMap("IsDefaultRecipe")
    private Boolean isDefaultRecipe;

    @com.aliyun.core.annotation.NameInMap("Model")
    private String model;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("OwnerType")
    private String ownerType;

    @com.aliyun.core.annotation.NameInMap("RecipeId")
    private String recipeId;

    @com.aliyun.core.annotation.NameInMap("RecipeType")
    private java.util.List<String> recipeType;

    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private RecipeSummary(Builder builder) {
        this.algorithmLabel = builder.algorithmLabel;
        this.creator = builder.creator;
        this.description = builder.description;
        this.gmtCreateTime = builder.gmtCreateTime;
        this.gmtModifyTime = builder.gmtModifyTime;
        this.isDefaultRecipe = builder.isDefaultRecipe;
        this.model = builder.model;
        this.name = builder.name;
        this.ownerType = builder.ownerType;
        this.recipeId = builder.recipeId;
        this.recipeType = builder.recipeType;
        this.source = builder.source;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RecipeSummary create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return algorithmLabel
     */
    public java.util.List<String> getAlgorithmLabel() {
        return this.algorithmLabel;
    }

    /**
     * @return creator
     */
    public String getCreator() {
        return this.creator;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return gmtCreateTime
     */
    public String getGmtCreateTime() {
        return this.gmtCreateTime;
    }

    /**
     * @return gmtModifyTime
     */
    public String getGmtModifyTime() {
        return this.gmtModifyTime;
    }

    /**
     * @return isDefaultRecipe
     */
    public Boolean getIsDefaultRecipe() {
        return this.isDefaultRecipe;
    }

    /**
     * @return model
     */
    public String getModel() {
        return this.model;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return ownerType
     */
    public String getOwnerType() {
        return this.ownerType;
    }

    /**
     * @return recipeId
     */
    public String getRecipeId() {
        return this.recipeId;
    }

    /**
     * @return recipeType
     */
    public java.util.List<String> getRecipeType() {
        return this.recipeType;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder {
        private java.util.List<String> algorithmLabel; 
        private String creator; 
        private String description; 
        private String gmtCreateTime; 
        private String gmtModifyTime; 
        private Boolean isDefaultRecipe; 
        private String model; 
        private String name; 
        private String ownerType; 
        private String recipeId; 
        private java.util.List<String> recipeType; 
        private String source; 
        private String workspaceId; 

        private Builder() {
        } 

        private Builder(RecipeSummary model) {
            this.algorithmLabel = model.algorithmLabel;
            this.creator = model.creator;
            this.description = model.description;
            this.gmtCreateTime = model.gmtCreateTime;
            this.gmtModifyTime = model.gmtModifyTime;
            this.isDefaultRecipe = model.isDefaultRecipe;
            this.model = model.model;
            this.name = model.name;
            this.ownerType = model.ownerType;
            this.recipeId = model.recipeId;
            this.recipeType = model.recipeType;
            this.source = model.source;
            this.workspaceId = model.workspaceId;
        } 

        /**
         * <p>算法标签列表</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;grpo&quot;]</p>
         */
        public Builder algorithmLabel(java.util.List<String> algorithmLabel) {
            this.algorithmLabel = algorithmLabel;
            return this;
        }

        /**
         * <p>创建者用户 ID，用于审计及 Owner=mine 过滤，不作为权限依据。</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        public Builder creator(String creator) {
            this.creator = creator;
            return this;
        }

        /**
         * <p>Recipe 描述</p>
         * 
         * <strong>example:</strong>
         * <p>GRPO training recipe for Qwen2.5-7B-Instruct</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>创建时间（UTC RFC 3339）</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-08T07:00:00Z</p>
         */
        public Builder gmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }

        /**
         * <p>修改时间（UTC RFC 3339）</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-08T09:30:00Z</p>
         */
        public Builder gmtModifyTime(String gmtModifyTime) {
            this.gmtModifyTime = gmtModifyTime;
            return this;
        }

        /**
         * <p>模型默认标记；列表可同时返回当前工作空间默认和公共官方默认。作业解析先使用当前工作空间默认，无匹配项再回退公共官方默认；所有读取仍须通过当前操作空间的 RAM 鉴权，其他空空间记录不因默认标记而公开。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isDefaultRecipe(Boolean isDefaultRecipe) {
            this.isDefaultRecipe = isDefaultRecipe;
            return this;
        }

        /**
         * <p>所属模型名</p>
         * 
         * <strong>example:</strong>
         * <p>qwen</p>
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * <p>Recipe 名称</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-grpo</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>由 Source 推导（preset→platform，custom→user）。只有 Source=preset、OwnerType=platform 且持久化 WorkspaceId 为空共同满足时才是公共官方预置；OwnerType 或空空间单独出现都不足以公开记录。</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        public Builder ownerType(String ownerType) {
            this.ownerType = ownerType;
            return this;
        }

        /**
         * <p>Recipe ID（恒返回）</p>
         * 
         * <strong>example:</strong>
         * <p>recipe-20260908-qwen-grpo</p>
         */
        public Builder recipeId(String recipeId) {
            this.recipeId = recipeId;
            return this;
        }

        /**
         * <p>Recipe 类型元素列表，取值 train / eval；[&quot;train&quot;] 训练、[&quot;eval&quot;] 独立评测、[&quot;train&quot;,&quot;eval&quot;] 两者兼具</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;train&quot;]</p>
         */
        public Builder recipeType(java.util.List<String> recipeType) {
            this.recipeType = recipeType;
            return this;
        }

        /**
         * <p>来源，取值：preset（平台预置）/ custom（用户创建）</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * <p>持久化归属空间：custom 返回实际工作空间，公共官方预置返回空字符串。公共官方预置须同时满足 Source=preset、OwnerType=platform、WorkspaceId 为空；其他空空间记录不会公开。访问官方项时使用当前请求空间的 RAM 权限。</p>
         * 
         * <strong>example:</strong>
         * <p>ws-20210126170216-mtl37ge7gkvdz</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        public RecipeSummary build() {
            return new RecipeSummary(this);
        } 

    } 

}
