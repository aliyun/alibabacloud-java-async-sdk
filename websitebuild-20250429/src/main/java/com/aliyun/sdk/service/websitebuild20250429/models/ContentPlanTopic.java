// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link ContentPlanTopic} extends {@link TeaModel}
 *
 * <p>ContentPlanTopic</p>
 */
public class ContentPlanTopic extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ArticleConversationId")
    private String articleConversationId;

    @com.aliyun.core.annotation.NameInMap("ArticleId")
    private String articleId;

    @com.aliyun.core.annotation.NameInMap("ArticleStatus")
    private String articleStatus;

    @com.aliyun.core.annotation.NameInMap("DeliveryMode")
    private String deliveryMode;

    @com.aliyun.core.annotation.NameInMap("DiagnosisReferences")
    private java.util.List<String> diagnosisReferences;

    @com.aliyun.core.annotation.NameInMap("Direction")
    private String direction;

    @com.aliyun.core.annotation.NameInMap("FailReason")
    private String failReason;

    @com.aliyun.core.annotation.NameInMap("NeedsAttention")
    private Boolean needsAttention;

    @com.aliyun.core.annotation.NameInMap("OriginType")
    private String originType;

    @com.aliyun.core.annotation.NameInMap("PlanId")
    private String planId;

    @com.aliyun.core.annotation.NameInMap("PlannedWebsiteId")
    private String plannedWebsiteId;

    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private String projectId;

    @com.aliyun.core.annotation.NameInMap("Rationale")
    private String rationale;

    @com.aliyun.core.annotation.NameInMap("RecommendedChannels")
    private java.util.List<String> recommendedChannels;

    @com.aliyun.core.annotation.NameInMap("ScheduledAt")
    private String scheduledAt;

    @com.aliyun.core.annotation.NameInMap("SkipReason")
    private String skipReason;

    @com.aliyun.core.annotation.NameInMap("SocialStatus")
    private String socialStatus;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    @com.aliyun.core.annotation.NameInMap("TopicId")
    private String topicId;

    @com.aliyun.core.annotation.NameInMap("WebsiteDraftId")
    private String websiteDraftId;

    @com.aliyun.core.annotation.NameInMap("WebsiteDraftVersion")
    private Long websiteDraftVersion;

    @com.aliyun.core.annotation.NameInMap("WebsiteId")
    private String websiteId;

    @com.aliyun.core.annotation.NameInMap("WebsiteStatus")
    private String websiteStatus;

    @com.aliyun.core.annotation.NameInMap("WritingDirection")
    private String writingDirection;

    private ContentPlanTopic(Builder builder) {
        this.articleConversationId = builder.articleConversationId;
        this.articleId = builder.articleId;
        this.articleStatus = builder.articleStatus;
        this.deliveryMode = builder.deliveryMode;
        this.diagnosisReferences = builder.diagnosisReferences;
        this.direction = builder.direction;
        this.failReason = builder.failReason;
        this.needsAttention = builder.needsAttention;
        this.originType = builder.originType;
        this.planId = builder.planId;
        this.plannedWebsiteId = builder.plannedWebsiteId;
        this.projectId = builder.projectId;
        this.rationale = builder.rationale;
        this.recommendedChannels = builder.recommendedChannels;
        this.scheduledAt = builder.scheduledAt;
        this.skipReason = builder.skipReason;
        this.socialStatus = builder.socialStatus;
        this.status = builder.status;
        this.title = builder.title;
        this.topicId = builder.topicId;
        this.websiteDraftId = builder.websiteDraftId;
        this.websiteDraftVersion = builder.websiteDraftVersion;
        this.websiteId = builder.websiteId;
        this.websiteStatus = builder.websiteStatus;
        this.writingDirection = builder.writingDirection;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ContentPlanTopic create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return articleConversationId
     */
    public String getArticleConversationId() {
        return this.articleConversationId;
    }

    /**
     * @return articleId
     */
    public String getArticleId() {
        return this.articleId;
    }

    /**
     * @return articleStatus
     */
    public String getArticleStatus() {
        return this.articleStatus;
    }

    /**
     * @return deliveryMode
     */
    public String getDeliveryMode() {
        return this.deliveryMode;
    }

    /**
     * @return diagnosisReferences
     */
    public java.util.List<String> getDiagnosisReferences() {
        return this.diagnosisReferences;
    }

    /**
     * @return direction
     */
    public String getDirection() {
        return this.direction;
    }

    /**
     * @return failReason
     */
    public String getFailReason() {
        return this.failReason;
    }

    /**
     * @return needsAttention
     */
    public Boolean getNeedsAttention() {
        return this.needsAttention;
    }

    /**
     * @return originType
     */
    public String getOriginType() {
        return this.originType;
    }

    /**
     * @return planId
     */
    public String getPlanId() {
        return this.planId;
    }

    /**
     * @return plannedWebsiteId
     */
    public String getPlannedWebsiteId() {
        return this.plannedWebsiteId;
    }

    /**
     * @return projectId
     */
    public String getProjectId() {
        return this.projectId;
    }

    /**
     * @return rationale
     */
    public String getRationale() {
        return this.rationale;
    }

    /**
     * @return recommendedChannels
     */
    public java.util.List<String> getRecommendedChannels() {
        return this.recommendedChannels;
    }

    /**
     * @return scheduledAt
     */
    public String getScheduledAt() {
        return this.scheduledAt;
    }

    /**
     * @return skipReason
     */
    public String getSkipReason() {
        return this.skipReason;
    }

    /**
     * @return socialStatus
     */
    public String getSocialStatus() {
        return this.socialStatus;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return topicId
     */
    public String getTopicId() {
        return this.topicId;
    }

    /**
     * @return websiteDraftId
     */
    public String getWebsiteDraftId() {
        return this.websiteDraftId;
    }

    /**
     * @return websiteDraftVersion
     */
    public Long getWebsiteDraftVersion() {
        return this.websiteDraftVersion;
    }

    /**
     * @return websiteId
     */
    public String getWebsiteId() {
        return this.websiteId;
    }

    /**
     * @return websiteStatus
     */
    public String getWebsiteStatus() {
        return this.websiteStatus;
    }

    /**
     * @return writingDirection
     */
    public String getWritingDirection() {
        return this.writingDirection;
    }

    public static final class Builder {
        private String articleConversationId; 
        private String articleId; 
        private String articleStatus; 
        private String deliveryMode; 
        private java.util.List<String> diagnosisReferences; 
        private String direction; 
        private String failReason; 
        private Boolean needsAttention; 
        private String originType; 
        private String planId; 
        private String plannedWebsiteId; 
        private String projectId; 
        private String rationale; 
        private java.util.List<String> recommendedChannels; 
        private String scheduledAt; 
        private String skipReason; 
        private String socialStatus; 
        private String status; 
        private String title; 
        private String topicId; 
        private String websiteDraftId; 
        private Long websiteDraftVersion; 
        private String websiteId; 
        private String websiteStatus; 
        private String writingDirection; 

        private Builder() {
        } 

        private Builder(ContentPlanTopic model) {
            this.articleConversationId = model.articleConversationId;
            this.articleId = model.articleId;
            this.articleStatus = model.articleStatus;
            this.deliveryMode = model.deliveryMode;
            this.diagnosisReferences = model.diagnosisReferences;
            this.direction = model.direction;
            this.failReason = model.failReason;
            this.needsAttention = model.needsAttention;
            this.originType = model.originType;
            this.planId = model.planId;
            this.plannedWebsiteId = model.plannedWebsiteId;
            this.projectId = model.projectId;
            this.rationale = model.rationale;
            this.recommendedChannels = model.recommendedChannels;
            this.scheduledAt = model.scheduledAt;
            this.skipReason = model.skipReason;
            this.socialStatus = model.socialStatus;
            this.status = model.status;
            this.title = model.title;
            this.topicId = model.topicId;
            this.websiteDraftId = model.websiteDraftId;
            this.websiteDraftVersion = model.websiteDraftVersion;
            this.websiteId = model.websiteId;
            this.websiteStatus = model.websiteStatus;
            this.writingDirection = model.writingDirection;
        } 

        /**
         * ArticleConversationId.
         */
        public Builder articleConversationId(String articleConversationId) {
            this.articleConversationId = articleConversationId;
            return this;
        }

        /**
         * ArticleId.
         */
        public Builder articleId(String articleId) {
            this.articleId = articleId;
            return this;
        }

        /**
         * ArticleStatus.
         */
        public Builder articleStatus(String articleStatus) {
            this.articleStatus = articleStatus;
            return this;
        }

        /**
         * DeliveryMode.
         */
        public Builder deliveryMode(String deliveryMode) {
            this.deliveryMode = deliveryMode;
            return this;
        }

        /**
         * DiagnosisReferences.
         */
        public Builder diagnosisReferences(java.util.List<String> diagnosisReferences) {
            this.diagnosisReferences = diagnosisReferences;
            return this;
        }

        /**
         * Direction.
         */
        public Builder direction(String direction) {
            this.direction = direction;
            return this;
        }

        /**
         * FailReason.
         */
        public Builder failReason(String failReason) {
            this.failReason = failReason;
            return this;
        }

        /**
         * NeedsAttention.
         */
        public Builder needsAttention(Boolean needsAttention) {
            this.needsAttention = needsAttention;
            return this;
        }

        /**
         * OriginType.
         */
        public Builder originType(String originType) {
            this.originType = originType;
            return this;
        }

        /**
         * PlanId.
         */
        public Builder planId(String planId) {
            this.planId = planId;
            return this;
        }

        /**
         * PlannedWebsiteId.
         */
        public Builder plannedWebsiteId(String plannedWebsiteId) {
            this.plannedWebsiteId = plannedWebsiteId;
            return this;
        }

        /**
         * ProjectId.
         */
        public Builder projectId(String projectId) {
            this.projectId = projectId;
            return this;
        }

        /**
         * Rationale.
         */
        public Builder rationale(String rationale) {
            this.rationale = rationale;
            return this;
        }

        /**
         * RecommendedChannels.
         */
        public Builder recommendedChannels(java.util.List<String> recommendedChannels) {
            this.recommendedChannels = recommendedChannels;
            return this;
        }

        /**
         * ScheduledAt.
         */
        public Builder scheduledAt(String scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }

        /**
         * SkipReason.
         */
        public Builder skipReason(String skipReason) {
            this.skipReason = skipReason;
            return this;
        }

        /**
         * SocialStatus.
         */
        public Builder socialStatus(String socialStatus) {
            this.socialStatus = socialStatus;
            return this;
        }

        /**
         * Status.
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Title.
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * TopicId.
         */
        public Builder topicId(String topicId) {
            this.topicId = topicId;
            return this;
        }

        /**
         * WebsiteDraftId.
         */
        public Builder websiteDraftId(String websiteDraftId) {
            this.websiteDraftId = websiteDraftId;
            return this;
        }

        /**
         * WebsiteDraftVersion.
         */
        public Builder websiteDraftVersion(Long websiteDraftVersion) {
            this.websiteDraftVersion = websiteDraftVersion;
            return this;
        }

        /**
         * WebsiteId.
         */
        public Builder websiteId(String websiteId) {
            this.websiteId = websiteId;
            return this;
        }

        /**
         * WebsiteStatus.
         */
        public Builder websiteStatus(String websiteStatus) {
            this.websiteStatus = websiteStatus;
            return this;
        }

        /**
         * WritingDirection.
         */
        public Builder writingDirection(String writingDirection) {
            this.writingDirection = writingDirection;
            return this;
        }

        public ContentPlanTopic build() {
            return new ContentPlanTopic(this);
        } 

    } 

}
