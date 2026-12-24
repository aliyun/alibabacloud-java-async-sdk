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
 * {@link ContentPlan} extends {@link TeaModel}
 *
 * <p>ContentPlan</p>
 */
public class ContentPlan extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AdditionalRequirements")
    private String additionalRequirements;

    @com.aliyun.core.annotation.NameInMap("AnalysisTaskId")
    private String analysisTaskId;

    @com.aliyun.core.annotation.NameInMap("ConfigRevision")
    private Long configRevision;

    @com.aliyun.core.annotation.NameInMap("DeliveryMode")
    private String deliveryMode;

    @com.aliyun.core.annotation.NameInMap("DiagnosisCompletedAt")
    private Long diagnosisCompletedAt;

    @com.aliyun.core.annotation.NameInMap("DiagnosisTaskId")
    private String diagnosisTaskId;

    @com.aliyun.core.annotation.NameInMap("DiagnosisType")
    private String diagnosisType;

    @com.aliyun.core.annotation.NameInMap("EndDate")
    private String endDate;

    @com.aliyun.core.annotation.NameInMap("GenerationTaskId")
    private String generationTaskId;

    @com.aliyun.core.annotation.NameInMap("PlanId")
    private String planId;

    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private String projectId;

    @com.aliyun.core.annotation.NameInMap("PublishFrequency")
    private Integer publishFrequency;

    @com.aliyun.core.annotation.NameInMap("ReportConfigRevision")
    private Long reportConfigRevision;

    @com.aliyun.core.annotation.NameInMap("StartDate")
    private String startDate;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Summary")
    private String summary;

    @com.aliyun.core.annotation.NameInMap("SupersededBy")
    private String supersededBy;

    @com.aliyun.core.annotation.NameInMap("Timezone")
    private String timezone;

    @com.aliyun.core.annotation.NameInMap("WebsiteId")
    private String websiteId;

    @com.aliyun.core.annotation.NameInMap("Weekdays")
    private java.util.List<Integer> weekdays;

    private ContentPlan(Builder builder) {
        this.additionalRequirements = builder.additionalRequirements;
        this.analysisTaskId = builder.analysisTaskId;
        this.configRevision = builder.configRevision;
        this.deliveryMode = builder.deliveryMode;
        this.diagnosisCompletedAt = builder.diagnosisCompletedAt;
        this.diagnosisTaskId = builder.diagnosisTaskId;
        this.diagnosisType = builder.diagnosisType;
        this.endDate = builder.endDate;
        this.generationTaskId = builder.generationTaskId;
        this.planId = builder.planId;
        this.projectId = builder.projectId;
        this.publishFrequency = builder.publishFrequency;
        this.reportConfigRevision = builder.reportConfigRevision;
        this.startDate = builder.startDate;
        this.status = builder.status;
        this.summary = builder.summary;
        this.supersededBy = builder.supersededBy;
        this.timezone = builder.timezone;
        this.websiteId = builder.websiteId;
        this.weekdays = builder.weekdays;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ContentPlan create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return additionalRequirements
     */
    public String getAdditionalRequirements() {
        return this.additionalRequirements;
    }

    /**
     * @return analysisTaskId
     */
    public String getAnalysisTaskId() {
        return this.analysisTaskId;
    }

    /**
     * @return configRevision
     */
    public Long getConfigRevision() {
        return this.configRevision;
    }

    /**
     * @return deliveryMode
     */
    public String getDeliveryMode() {
        return this.deliveryMode;
    }

    /**
     * @return diagnosisCompletedAt
     */
    public Long getDiagnosisCompletedAt() {
        return this.diagnosisCompletedAt;
    }

    /**
     * @return diagnosisTaskId
     */
    public String getDiagnosisTaskId() {
        return this.diagnosisTaskId;
    }

    /**
     * @return diagnosisType
     */
    public String getDiagnosisType() {
        return this.diagnosisType;
    }

    /**
     * @return endDate
     */
    public String getEndDate() {
        return this.endDate;
    }

    /**
     * @return generationTaskId
     */
    public String getGenerationTaskId() {
        return this.generationTaskId;
    }

    /**
     * @return planId
     */
    public String getPlanId() {
        return this.planId;
    }

    /**
     * @return projectId
     */
    public String getProjectId() {
        return this.projectId;
    }

    /**
     * @return publishFrequency
     */
    public Integer getPublishFrequency() {
        return this.publishFrequency;
    }

    /**
     * @return reportConfigRevision
     */
    public Long getReportConfigRevision() {
        return this.reportConfigRevision;
    }

    /**
     * @return startDate
     */
    public String getStartDate() {
        return this.startDate;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return summary
     */
    public String getSummary() {
        return this.summary;
    }

    /**
     * @return supersededBy
     */
    public String getSupersededBy() {
        return this.supersededBy;
    }

    /**
     * @return timezone
     */
    public String getTimezone() {
        return this.timezone;
    }

    /**
     * @return websiteId
     */
    public String getWebsiteId() {
        return this.websiteId;
    }

    /**
     * @return weekdays
     */
    public java.util.List<Integer> getWeekdays() {
        return this.weekdays;
    }

    public static final class Builder {
        private String additionalRequirements; 
        private String analysisTaskId; 
        private Long configRevision; 
        private String deliveryMode; 
        private Long diagnosisCompletedAt; 
        private String diagnosisTaskId; 
        private String diagnosisType; 
        private String endDate; 
        private String generationTaskId; 
        private String planId; 
        private String projectId; 
        private Integer publishFrequency; 
        private Long reportConfigRevision; 
        private String startDate; 
        private String status; 
        private String summary; 
        private String supersededBy; 
        private String timezone; 
        private String websiteId; 
        private java.util.List<Integer> weekdays; 

        private Builder() {
        } 

        private Builder(ContentPlan model) {
            this.additionalRequirements = model.additionalRequirements;
            this.analysisTaskId = model.analysisTaskId;
            this.configRevision = model.configRevision;
            this.deliveryMode = model.deliveryMode;
            this.diagnosisCompletedAt = model.diagnosisCompletedAt;
            this.diagnosisTaskId = model.diagnosisTaskId;
            this.diagnosisType = model.diagnosisType;
            this.endDate = model.endDate;
            this.generationTaskId = model.generationTaskId;
            this.planId = model.planId;
            this.projectId = model.projectId;
            this.publishFrequency = model.publishFrequency;
            this.reportConfigRevision = model.reportConfigRevision;
            this.startDate = model.startDate;
            this.status = model.status;
            this.summary = model.summary;
            this.supersededBy = model.supersededBy;
            this.timezone = model.timezone;
            this.websiteId = model.websiteId;
            this.weekdays = model.weekdays;
        } 

        /**
         * AdditionalRequirements.
         */
        public Builder additionalRequirements(String additionalRequirements) {
            this.additionalRequirements = additionalRequirements;
            return this;
        }

        /**
         * AnalysisTaskId.
         */
        public Builder analysisTaskId(String analysisTaskId) {
            this.analysisTaskId = analysisTaskId;
            return this;
        }

        /**
         * ConfigRevision.
         */
        public Builder configRevision(Long configRevision) {
            this.configRevision = configRevision;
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
         * DiagnosisCompletedAt.
         */
        public Builder diagnosisCompletedAt(Long diagnosisCompletedAt) {
            this.diagnosisCompletedAt = diagnosisCompletedAt;
            return this;
        }

        /**
         * DiagnosisTaskId.
         */
        public Builder diagnosisTaskId(String diagnosisTaskId) {
            this.diagnosisTaskId = diagnosisTaskId;
            return this;
        }

        /**
         * DiagnosisType.
         */
        public Builder diagnosisType(String diagnosisType) {
            this.diagnosisType = diagnosisType;
            return this;
        }

        /**
         * EndDate.
         */
        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * GenerationTaskId.
         */
        public Builder generationTaskId(String generationTaskId) {
            this.generationTaskId = generationTaskId;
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
         * ProjectId.
         */
        public Builder projectId(String projectId) {
            this.projectId = projectId;
            return this;
        }

        /**
         * PublishFrequency.
         */
        public Builder publishFrequency(Integer publishFrequency) {
            this.publishFrequency = publishFrequency;
            return this;
        }

        /**
         * ReportConfigRevision.
         */
        public Builder reportConfigRevision(Long reportConfigRevision) {
            this.reportConfigRevision = reportConfigRevision;
            return this;
        }

        /**
         * StartDate.
         */
        public Builder startDate(String startDate) {
            this.startDate = startDate;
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
         * Summary.
         */
        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        /**
         * SupersededBy.
         */
        public Builder supersededBy(String supersededBy) {
            this.supersededBy = supersededBy;
            return this;
        }

        /**
         * Timezone.
         */
        public Builder timezone(String timezone) {
            this.timezone = timezone;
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
         * Weekdays.
         */
        public Builder weekdays(java.util.List<Integer> weekdays) {
            this.weekdays = weekdays;
            return this;
        }

        public ContentPlan build() {
            return new ContentPlan(this);
        } 

    } 

}
