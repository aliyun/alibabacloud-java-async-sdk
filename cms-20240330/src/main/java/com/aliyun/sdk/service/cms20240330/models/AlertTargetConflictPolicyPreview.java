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
 * {@link AlertTargetConflictPolicyPreview} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictPolicyPreview</p>
 */
public class AlertTargetConflictPolicyPreview extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("action")
    private String action;

    @com.aliyun.core.annotation.NameInMap("desiredCandidateRefs")
    private java.util.List<String> desiredCandidateRefs;

    @com.aliyun.core.annotation.NameInMap("desiredSource")
    private String desiredSource;

    @com.aliyun.core.annotation.NameInMap("fallbackPolicy")
    private String fallbackPolicy;

    @com.aliyun.core.annotation.NameInMap("fallbackUsed")
    private Boolean fallbackUsed;

    @com.aliyun.core.annotation.NameInMap("objectKey")
    private String objectKey;

    @com.aliyun.core.annotation.NameInMap("objectType")
    private String objectType;

    @com.aliyun.core.annotation.NameInMap("observedAt")
    private String observedAt;

    @com.aliyun.core.annotation.NameInMap("preferredSource")
    private String preferredSource;

    @com.aliyun.core.annotation.NameInMap("qualityWarning")
    private String qualityWarning;

    @com.aliyun.core.annotation.NameInMap("reason")
    private String reason;

    @com.aliyun.core.annotation.NameInMap("retainedCandidateRefs")
    private java.util.List<String> retainedCandidateRefs;

    @com.aliyun.core.annotation.NameInMap("retainedSource")
    private String retainedSource;

    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    private AlertTargetConflictPolicyPreview(Builder builder) {
        this.action = builder.action;
        this.desiredCandidateRefs = builder.desiredCandidateRefs;
        this.desiredSource = builder.desiredSource;
        this.fallbackPolicy = builder.fallbackPolicy;
        this.fallbackUsed = builder.fallbackUsed;
        this.objectKey = builder.objectKey;
        this.objectType = builder.objectType;
        this.observedAt = builder.observedAt;
        this.preferredSource = builder.preferredSource;
        this.qualityWarning = builder.qualityWarning;
        this.reason = builder.reason;
        this.retainedCandidateRefs = builder.retainedCandidateRefs;
        this.retainedSource = builder.retainedSource;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictPolicyPreview create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return action
     */
    public String getAction() {
        return this.action;
    }

    /**
     * @return desiredCandidateRefs
     */
    public java.util.List<String> getDesiredCandidateRefs() {
        return this.desiredCandidateRefs;
    }

    /**
     * @return desiredSource
     */
    public String getDesiredSource() {
        return this.desiredSource;
    }

    /**
     * @return fallbackPolicy
     */
    public String getFallbackPolicy() {
        return this.fallbackPolicy;
    }

    /**
     * @return fallbackUsed
     */
    public Boolean getFallbackUsed() {
        return this.fallbackUsed;
    }

    /**
     * @return objectKey
     */
    public String getObjectKey() {
        return this.objectKey;
    }

    /**
     * @return objectType
     */
    public String getObjectType() {
        return this.objectType;
    }

    /**
     * @return observedAt
     */
    public String getObservedAt() {
        return this.observedAt;
    }

    /**
     * @return preferredSource
     */
    public String getPreferredSource() {
        return this.preferredSource;
    }

    /**
     * @return qualityWarning
     */
    public String getQualityWarning() {
        return this.qualityWarning;
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    /**
     * @return retainedCandidateRefs
     */
    public java.util.List<String> getRetainedCandidateRefs() {
        return this.retainedCandidateRefs;
    }

    /**
     * @return retainedSource
     */
    public String getRetainedSource() {
        return this.retainedSource;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    public static final class Builder {
        private String action; 
        private java.util.List<String> desiredCandidateRefs; 
        private String desiredSource; 
        private String fallbackPolicy; 
        private Boolean fallbackUsed; 
        private String objectKey; 
        private String objectType; 
        private String observedAt; 
        private String preferredSource; 
        private String qualityWarning; 
        private String reason; 
        private java.util.List<String> retainedCandidateRefs; 
        private String retainedSource; 
        private String state; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictPolicyPreview model) {
            this.action = model.action;
            this.desiredCandidateRefs = model.desiredCandidateRefs;
            this.desiredSource = model.desiredSource;
            this.fallbackPolicy = model.fallbackPolicy;
            this.fallbackUsed = model.fallbackUsed;
            this.objectKey = model.objectKey;
            this.objectType = model.objectType;
            this.observedAt = model.observedAt;
            this.preferredSource = model.preferredSource;
            this.qualityWarning = model.qualityWarning;
            this.reason = model.reason;
            this.retainedCandidateRefs = model.retainedCandidateRefs;
            this.retainedSource = model.retainedSource;
            this.state = model.state;
        } 

        /**
         * <p>CREATE_OBS、UPDATE_OBS、KEEP_OBS、REQUIRES_REVIEW；未能确定动作时为 null。类型不可修改的已批准分支为 KEEP_OBS，并附 TYPE_IMMUTABLE_KEEP_OBS 警告。</p>
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * <p>真实字符串数组，完整保留期望配置的等价候选引用，绑定当前版本同一对象；未能确定时允许 null，不字符串化、不以实际保留引用替代。</p>
         */
        public Builder desiredCandidateRefs(java.util.List<String> desiredCandidateRefs) {
            this.desiredCandidateRefs = desiredCandidateRefs;
            return this;
        }

        /**
         * <p>可确定的期望配置来源 CMS、ARMS、OBS；用于与内容等价不写、类型约束保留 OBS 的实际结果区分，未确定时为 null。</p>
         */
        public Builder desiredSource(String desiredSource) {
            this.desiredSource = desiredSource;
            return this;
        }

        /**
         * <p>使用回退时为 KEEP_LATEST；未回退为 null，不补默认值掩盖未决。</p>
         */
        public Builder fallbackPolicy(String fallbackPolicy) {
            this.fallbackPolicy = fallbackPolicy;
            return this;
        }

        /**
         * <p>布尔值，仅完整输入确认首选来源缺失才为 true；首选存在但矛盾、解析失败或不可写不能当作缺失回退。</p>
         */
        public Builder fallbackUsed(Boolean fallbackUsed) {
            this.fallbackUsed = fallbackUsed;
            return this;
        }

        /**
         * <p>当前结果中的不透明目标身份键，与原 List/Get 的对象关联；不是裸标识、物理行 ID 或授权凭据。</p>
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * <p>CONTACT、CONTACT_GROUP、ALERT_ROBOT、WEBHOOK；不包含排班，同标识不同类型或 custom 为独立身份。</p>
         */
        public Builder objectType(String objectType) {
            this.objectType = objectType;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；本身份最后完整评估时间，切换策略不更新该时间。</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>首选策略对应 CMS、ARMS 或 OBS；KEEP_LATEST 无单一首选或无法确定时为 null，不把 CMS 源枚举改为 CMS1.0。</p>
         */
        public Builder preferredSource(String preferredSource) {
            this.preferredSource = preferredSource;
            return this;
        }

        /**
         * <p>安全警告码，例如 CONFIG_QUALITY、TYPE_IMMUTABLE_KEEP_OBS；无警告为 null。策略可确定保留不代表质量已解决。</p>
         */
        public Builder qualityWarning(String qualityWarning) {
            this.qualityWarning = qualityWarning;
            return this;
        }

        /**
         * <p>后端保存的安全决策码，例如 PREFERRED_SOURCE_PRESENT、PREFERRED_SOURCE_ABSENT、CONTENT_EQUAL、DIRECT_ROBOT_PREFERRED、SAME_SOURCE_DIFFERENCE、SAME_SOURCE_TIME_AMBIGUOUS、RESULT_REDETECTION_REQUIRED。不在页面复制策略算法。</p>
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * <p>真实字符串数组，保留所有等价原点，引用必须属于当前结果同一对象候选集。无法确定时允许 null；空数组不表示删除成功，不转为 JSON 字符串。</p>
         */
        public Builder retainedCandidateRefs(java.util.List<String> retainedCandidateRefs) {
            this.retainedCandidateRefs = retainedCandidateRefs;
            return this;
        }

        /**
         * <p>CMS、ARMS、OBS；KEEP_OBS 指向实际保持不写的 OBS。表示配置来源而非物理权威表，无法确定时为 null。</p>
         */
        public Builder retainedSource(String retainedSource) {
            this.retainedSource = retainedSource;
            return this;
        }

        /**
         * <p>AVAILABLE：该条决策可准确表达；UNAVAILABLE：依据缺失或候选未决，不任选第一条；NOT_ENABLED：能力未启用。AVAILABLE 不代表整户迁移或 VERIFY 通过。</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public AlertTargetConflictPolicyPreview build() {
            return new AlertTargetConflictPolicyPreview(this);
        } 

    } 

}
