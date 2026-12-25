// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ObserveGroupDetail} extends {@link TeaModel}
 *
 * <p>ObserveGroupDetail</p>
 */
public class ObserveGroupDetail extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("aliUid")
    private String aliUid;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("discoverRules")
    private java.util.List<ObserveGroupDiscoverRule> discoverRules;

    @com.aliyun.core.annotation.NameInMap("entitySummaries")
    private java.util.List<EntitySummaries> entitySummaries;

    @com.aliyun.core.annotation.NameInMap("extraInfo")
    private String extraInfo;

    @com.aliyun.core.annotation.NameInMap("favorited")
    private Boolean favorited;

    @com.aliyun.core.annotation.NameInMap("groupId")
    private String groupId;

    @com.aliyun.core.annotation.NameInMap("groupKind")
    private String groupKind;

    @com.aliyun.core.annotation.NameInMap("groupName")
    private String groupName;

    @com.aliyun.core.annotation.NameInMap("groupType")
    private String groupType;

    @com.aliyun.core.annotation.NameInMap("modifyTime")
    private String modifyTime;

    @com.aliyun.core.annotation.NameInMap("ogEntityInfoEnabled")
    private Boolean ogEntityInfoEnabled;

    @com.aliyun.core.annotation.NameInMap("ogEntityInfoPromInstances")
    private java.util.List<ObserveGroupPromInstance> ogEntityInfoPromInstances;

    @com.aliyun.core.annotation.NameInMap("originGroupId")
    private String originGroupId;

    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("ruleCounts")
    private java.util.List<ObserveGroupRuleCount> ruleCounts;

    @com.aliyun.core.annotation.NameInMap("sourceOrigin")
    private String sourceOrigin;

    @com.aliyun.core.annotation.NameInMap("sourceReadOnly")
    private Boolean sourceReadOnly;

    @com.aliyun.core.annotation.NameInMap("tags")
    private java.util.List<Tags> tags;

    @com.aliyun.core.annotation.NameInMap("workspaceId")
    private String workspaceId;

    private ObserveGroupDetail(Builder builder) {
        this.aliUid = builder.aliUid;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.discoverRules = builder.discoverRules;
        this.entitySummaries = builder.entitySummaries;
        this.extraInfo = builder.extraInfo;
        this.favorited = builder.favorited;
        this.groupId = builder.groupId;
        this.groupKind = builder.groupKind;
        this.groupName = builder.groupName;
        this.groupType = builder.groupType;
        this.modifyTime = builder.modifyTime;
        this.ogEntityInfoEnabled = builder.ogEntityInfoEnabled;
        this.ogEntityInfoPromInstances = builder.ogEntityInfoPromInstances;
        this.originGroupId = builder.originGroupId;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.ruleCounts = builder.ruleCounts;
        this.sourceOrigin = builder.sourceOrigin;
        this.sourceReadOnly = builder.sourceReadOnly;
        this.tags = builder.tags;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ObserveGroupDetail create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aliUid
     */
    public String getAliUid() {
        return this.aliUid;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return discoverRules
     */
    public java.util.List<ObserveGroupDiscoverRule> getDiscoverRules() {
        return this.discoverRules;
    }

    /**
     * @return entitySummaries
     */
    public java.util.List<EntitySummaries> getEntitySummaries() {
        return this.entitySummaries;
    }

    /**
     * @return extraInfo
     */
    public String getExtraInfo() {
        return this.extraInfo;
    }

    /**
     * @return favorited
     */
    public Boolean getFavorited() {
        return this.favorited;
    }

    /**
     * @return groupId
     */
    public String getGroupId() {
        return this.groupId;
    }

    /**
     * @return groupKind
     */
    public String getGroupKind() {
        return this.groupKind;
    }

    /**
     * @return groupName
     */
    public String getGroupName() {
        return this.groupName;
    }

    /**
     * @return groupType
     */
    public String getGroupType() {
        return this.groupType;
    }

    /**
     * @return modifyTime
     */
    public String getModifyTime() {
        return this.modifyTime;
    }

    /**
     * @return ogEntityInfoEnabled
     */
    public Boolean getOgEntityInfoEnabled() {
        return this.ogEntityInfoEnabled;
    }

    /**
     * @return ogEntityInfoPromInstances
     */
    public java.util.List<ObserveGroupPromInstance> getOgEntityInfoPromInstances() {
        return this.ogEntityInfoPromInstances;
    }

    /**
     * @return originGroupId
     */
    public String getOriginGroupId() {
        return this.originGroupId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return ruleCounts
     */
    public java.util.List<ObserveGroupRuleCount> getRuleCounts() {
        return this.ruleCounts;
    }

    /**
     * @return sourceOrigin
     */
    public String getSourceOrigin() {
        return this.sourceOrigin;
    }

    /**
     * @return sourceReadOnly
     */
    public Boolean getSourceReadOnly() {
        return this.sourceReadOnly;
    }

    /**
     * @return tags
     */
    public java.util.List<Tags> getTags() {
        return this.tags;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder {
        private String aliUid; 
        private String createTime; 
        private String description; 
        private java.util.List<ObserveGroupDiscoverRule> discoverRules; 
        private java.util.List<EntitySummaries> entitySummaries; 
        private String extraInfo; 
        private Boolean favorited; 
        private String groupId; 
        private String groupKind; 
        private String groupName; 
        private String groupType; 
        private String modifyTime; 
        private Boolean ogEntityInfoEnabled; 
        private java.util.List<ObserveGroupPromInstance> ogEntityInfoPromInstances; 
        private String originGroupId; 
        private String regionId; 
        private String resourceGroupId; 
        private java.util.List<ObserveGroupRuleCount> ruleCounts; 
        private String sourceOrigin; 
        private Boolean sourceReadOnly; 
        private java.util.List<Tags> tags; 
        private String workspaceId; 

        private Builder() {
        } 

        private Builder(ObserveGroupDetail model) {
            this.aliUid = model.aliUid;
            this.createTime = model.createTime;
            this.description = model.description;
            this.discoverRules = model.discoverRules;
            this.entitySummaries = model.entitySummaries;
            this.extraInfo = model.extraInfo;
            this.favorited = model.favorited;
            this.groupId = model.groupId;
            this.groupKind = model.groupKind;
            this.groupName = model.groupName;
            this.groupType = model.groupType;
            this.modifyTime = model.modifyTime;
            this.ogEntityInfoEnabled = model.ogEntityInfoEnabled;
            this.ogEntityInfoPromInstances = model.ogEntityInfoPromInstances;
            this.originGroupId = model.originGroupId;
            this.regionId = model.regionId;
            this.resourceGroupId = model.resourceGroupId;
            this.ruleCounts = model.ruleCounts;
            this.sourceOrigin = model.sourceOrigin;
            this.sourceReadOnly = model.sourceReadOnly;
            this.tags = model.tags;
            this.workspaceId = model.workspaceId;
        } 

        /**
         * <p>分组归属的阿里云主账号 UID。</p>
         */
        public Builder aliUid(String aliUid) {
            this.aliUid = aliUid;
            return this;
        }

        /**
         * <p>创建时间，UTC 格式 yyyy-MM-ddTHH:mm:ssZ。</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>观测分组描述（业务用途说明）。</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>实体发现规则列表，定义分组自动匹配哪些实体。</p>
         */
        public Builder discoverRules(java.util.List<ObserveGroupDiscoverRule> discoverRules) {
            this.discoverRules = discoverRules;
            return this;
        }

        /**
         * <p>分组内实体按类型的统计。</p>
         */
        public Builder entitySummaries(java.util.List<EntitySummaries> entitySummaries) {
            this.entitySummaries = entitySummaries;
            return this;
        }

        /**
         * <p>扩展信息（JSON 字符串，承载告警模板/联系人组/暂停策略等）。</p>
         */
        public Builder extraInfo(String extraInfo) {
            this.extraInfo = extraInfo;
            return this;
        }

        /**
         * <p>当前用户是否已关注该分组。</p>
         */
        public Builder favorited(Boolean favorited) {
            this.favorited = favorited;
            return this;
        }

        /**
         * groupId.
         */
        public Builder groupId(String groupId) {
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>og 为旧版观测分组（默认）；wog 为仅在所属 workspace Entity Store 内生效的观测分组。创建后不可变。</p>
         */
        public Builder groupKind(String groupKind) {
            this.groupKind = groupKind;
            return this;
        }

        /**
         * <p>观测分组名称（同 workspace 下唯一）。</p>
         */
        public Builder groupName(String groupName) {
            this.groupName = groupName;
            return this;
        }

        /**
         * <p>观测分组类型。</p>
         */
        public Builder groupType(String groupType) {
            this.groupType = groupType;
            return this;
        }

        /**
         * <p>最后修改时间，UTC 格式 yyyy-MM-ddTHH:mm:ssZ。资源任意属性变更时自动更新。</p>
         */
        public Builder modifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }

        /**
         * <p>是否开启 og_entity_info 指标输出。开启后数据面会把本分组归属写入目标 Prometheus 实例。</p>
         */
        public Builder ogEntityInfoEnabled(Boolean ogEntityInfoEnabled) {
            this.ogEntityInfoEnabled = ogEntityInfoEnabled;
            return this;
        }

        /**
         * <p>写入 og_entity_info 的 Prometheus 实例集合，包含系统自动识别(system)和用户自定义(custom)两类来源。</p>
         */
        public Builder ogEntityInfoPromInstances(java.util.List<ObserveGroupPromInstance> ogEntityInfoPromInstances) {
            this.ogEntityInfoPromInstances = ogEntityInfoPromInstances;
            return this;
        }

        /**
         * <p>仅 synced_from_1_0 时填值，存 1.0 应用分组的 product_group.id。</p>
         */
        public Builder originGroupId(String originGroupId) {
            this.originGroupId = originGroupId;
            return this;
        }

        /**
         * <p>分组所属地域 ID。</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>阿里云资源组 ID。</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>各纳管规则的主实体、关联子实体及总数。</p>
         */
        public Builder ruleCounts(java.util.List<ObserveGroupRuleCount> ruleCounts) {
            this.ruleCounts = ruleCounts;
            return this;
        }

        /**
         * <p>数据来源：native_2_0（2.0 原生）/ synced_from_1_0（从 1.0 应用分组同步）。</p>
         */
        public Builder sourceOrigin(String sourceOrigin) {
            this.sourceOrigin = sourceOrigin;
            return this;
        }

        /**
         * <p>源云监控 1.0 分组是否已持久只读，true 时目标 2.0 分组可独立维护。</p>
         */
        public Builder sourceReadOnly(Boolean sourceReadOnly) {
            this.sourceReadOnly = sourceReadOnly;
            return this;
        }

        /**
         * <p>资源标签（阿里云标准标签），键值对数组。</p>
         */
        public Builder tags(java.util.List<Tags> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * <p>分组归属的 workspace ID（workspace 级归属，创建后不可变）。</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        public ObserveGroupDetail build() {
            return new ObserveGroupDetail(this);
        } 

    } 

    /**
     * 
     * {@link ObserveGroupDetail} extends {@link TeaModel}
     *
     * <p>ObserveGroupDetail</p>
     */
    public static class EntitySummaries extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("entityCategory")
        private String entityCategory;

        @com.aliyun.core.annotation.NameInMap("entityCount")
        private Integer entityCount;

        @com.aliyun.core.annotation.NameInMap("entityDomain")
        private String entityDomain;

        @com.aliyun.core.annotation.NameInMap("entityType")
        private String entityType;

        @com.aliyun.core.annotation.NameInMap("mainCount")
        private Long mainCount;

        @com.aliyun.core.annotation.NameInMap("relatedCount")
        private Long relatedCount;

        private EntitySummaries(Builder builder) {
            this.entityCategory = builder.entityCategory;
            this.entityCount = builder.entityCount;
            this.entityDomain = builder.entityDomain;
            this.entityType = builder.entityType;
            this.mainCount = builder.mainCount;
            this.relatedCount = builder.relatedCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EntitySummaries create() {
            return builder().build();
        }

        /**
         * @return entityCategory
         */
        public String getEntityCategory() {
            return this.entityCategory;
        }

        /**
         * @return entityCount
         */
        public Integer getEntityCount() {
            return this.entityCount;
        }

        /**
         * @return entityDomain
         */
        public String getEntityDomain() {
            return this.entityDomain;
        }

        /**
         * @return entityType
         */
        public String getEntityType() {
            return this.entityType;
        }

        /**
         * @return mainCount
         */
        public Long getMainCount() {
            return this.mainCount;
        }

        /**
         * @return relatedCount
         */
        public Long getRelatedCount() {
            return this.relatedCount;
        }

        public static final class Builder {
            private String entityCategory; 
            private Integer entityCount; 
            private String entityDomain; 
            private String entityType; 
            private Long mainCount; 
            private Long relatedCount; 

            private Builder() {
            } 

            private Builder(EntitySummaries model) {
                this.entityCategory = model.entityCategory;
                this.entityCount = model.entityCount;
                this.entityDomain = model.entityDomain;
                this.entityType = model.entityType;
                this.mainCount = model.mainCount;
                this.relatedCount = model.relatedCount;
            } 

            /**
             * <p>实体分类。</p>
             */
            public Builder entityCategory(String entityCategory) {
                this.entityCategory = entityCategory;
                return this;
            }

            /**
             * <p>实体数量。</p>
             */
            public Builder entityCount(Integer entityCount) {
                this.entityCount = entityCount;
                return this;
            }

            /**
             * <p>实体域。</p>
             */
            public Builder entityDomain(String entityDomain) {
                this.entityDomain = entityDomain;
                return this;
            }

            /**
             * <p>实体类型。</p>
             */
            public Builder entityType(String entityType) {
                this.entityType = entityType;
                return this;
            }

            /**
             * <p>该类型主实体数量。</p>
             */
            public Builder mainCount(Long mainCount) {
                this.mainCount = mainCount;
                return this;
            }

            /**
             * <p>该类型关联子实体数量。</p>
             */
            public Builder relatedCount(Long relatedCount) {
                this.relatedCount = relatedCount;
                return this;
            }

            public EntitySummaries build() {
                return new EntitySummaries(this);
            } 

        } 

    }
    /**
     * 
     * {@link ObserveGroupDetail} extends {@link TeaModel}
     *
     * <p>ObserveGroupDetail</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("tagKey")
        private String tagKey;

        @com.aliyun.core.annotation.NameInMap("tagValue")
        private String tagValue;

        private Tags(Builder builder) {
            this.tagKey = builder.tagKey;
            this.tagValue = builder.tagValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return tagKey
         */
        public String getTagKey() {
            return this.tagKey;
        }

        /**
         * @return tagValue
         */
        public String getTagValue() {
            return this.tagValue;
        }

        public static final class Builder {
            private String tagKey; 
            private String tagValue; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.tagKey = model.tagKey;
                this.tagValue = model.tagValue;
            } 

            /**
             * <p>标签键。</p>
             */
            public Builder tagKey(String tagKey) {
                this.tagKey = tagKey;
                return this;
            }

            /**
             * <p>标签值。</p>
             */
            public Builder tagValue(String tagValue) {
                this.tagValue = tagValue;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
}
