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
 * {@link ContentPlanGenerationTask} extends {@link TeaModel}
 *
 * <p>ContentPlanGenerationTask</p>
 */
public class ContentPlanGenerationTask extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Analysis")
    private Analysis analysis;

    @com.aliyun.core.annotation.NameInMap("AnalysisTaskId")
    private String analysisTaskId;

    @com.aliyun.core.annotation.NameInMap("ConfigRevision")
    private Long configRevision;

    @com.aliyun.core.annotation.NameInMap("DiagnosisTaskId")
    private String diagnosisTaskId;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("PlanId")
    private String planId;

    @com.aliyun.core.annotation.NameInMap("Progress")
    private Integer progress;

    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private String projectId;

    @com.aliyun.core.annotation.NameInMap("ReportConfigRevision")
    private Long reportConfigRevision;

    @com.aliyun.core.annotation.NameInMap("StaleConfig")
    private Boolean staleConfig;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("SubmittedAt")
    private Long submittedAt;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("TaskType")
    private String taskType;

    @com.aliyun.core.annotation.NameInMap("UpdatedAt")
    private Long updatedAt;

    private ContentPlanGenerationTask(Builder builder) {
        this.analysis = builder.analysis;
        this.analysisTaskId = builder.analysisTaskId;
        this.configRevision = builder.configRevision;
        this.diagnosisTaskId = builder.diagnosisTaskId;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.planId = builder.planId;
        this.progress = builder.progress;
        this.projectId = builder.projectId;
        this.reportConfigRevision = builder.reportConfigRevision;
        this.staleConfig = builder.staleConfig;
        this.status = builder.status;
        this.submittedAt = builder.submittedAt;
        this.taskId = builder.taskId;
        this.taskType = builder.taskType;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ContentPlanGenerationTask create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analysis
     */
    public Analysis getAnalysis() {
        return this.analysis;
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
     * @return diagnosisTaskId
     */
    public String getDiagnosisTaskId() {
        return this.diagnosisTaskId;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return planId
     */
    public String getPlanId() {
        return this.planId;
    }

    /**
     * @return progress
     */
    public Integer getProgress() {
        return this.progress;
    }

    /**
     * @return projectId
     */
    public String getProjectId() {
        return this.projectId;
    }

    /**
     * @return reportConfigRevision
     */
    public Long getReportConfigRevision() {
        return this.reportConfigRevision;
    }

    /**
     * @return staleConfig
     */
    public Boolean getStaleConfig() {
        return this.staleConfig;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return submittedAt
     */
    public Long getSubmittedAt() {
        return this.submittedAt;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return taskType
     */
    public String getTaskType() {
        return this.taskType;
    }

    /**
     * @return updatedAt
     */
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public static final class Builder {
        private Analysis analysis; 
        private String analysisTaskId; 
        private Long configRevision; 
        private String diagnosisTaskId; 
        private String errorCode; 
        private String errorMessage; 
        private String planId; 
        private Integer progress; 
        private String projectId; 
        private Long reportConfigRevision; 
        private Boolean staleConfig; 
        private String status; 
        private Long submittedAt; 
        private String taskId; 
        private String taskType; 
        private Long updatedAt; 

        private Builder() {
        } 

        private Builder(ContentPlanGenerationTask model) {
            this.analysis = model.analysis;
            this.analysisTaskId = model.analysisTaskId;
            this.configRevision = model.configRevision;
            this.diagnosisTaskId = model.diagnosisTaskId;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.planId = model.planId;
            this.progress = model.progress;
            this.projectId = model.projectId;
            this.reportConfigRevision = model.reportConfigRevision;
            this.staleConfig = model.staleConfig;
            this.status = model.status;
            this.submittedAt = model.submittedAt;
            this.taskId = model.taskId;
            this.taskType = model.taskType;
            this.updatedAt = model.updatedAt;
        } 

        /**
         * Analysis.
         */
        public Builder analysis(Analysis analysis) {
            this.analysis = analysis;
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
         * DiagnosisTaskId.
         */
        public Builder diagnosisTaskId(String diagnosisTaskId) {
            this.diagnosisTaskId = diagnosisTaskId;
            return this;
        }

        /**
         * ErrorCode.
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * ErrorMessage.
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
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
         * Progress.
         */
        public Builder progress(Integer progress) {
            this.progress = progress;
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
         * ReportConfigRevision.
         */
        public Builder reportConfigRevision(Long reportConfigRevision) {
            this.reportConfigRevision = reportConfigRevision;
            return this;
        }

        /**
         * StaleConfig.
         */
        public Builder staleConfig(Boolean staleConfig) {
            this.staleConfig = staleConfig;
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
         * SubmittedAt.
         */
        public Builder submittedAt(Long submittedAt) {
            this.submittedAt = submittedAt;
            return this;
        }

        /**
         * TaskId.
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * TaskType.
         */
        public Builder taskType(String taskType) {
            this.taskType = taskType;
            return this;
        }

        /**
         * UpdatedAt.
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public ContentPlanGenerationTask build() {
            return new ContentPlanGenerationTask(this);
        } 

    } 

    /**
     * 
     * {@link ContentPlanGenerationTask} extends {@link TeaModel}
     *
     * <p>ContentPlanGenerationTask</p>
     */
    public static class Modules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("KeyQuestions")
        private java.util.List<String> keyQuestions;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private Modules(Builder builder) {
            this.content = builder.content;
            this.keyQuestions = builder.keyQuestions;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Modules create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return keyQuestions
         */
        public java.util.List<String> getKeyQuestions() {
            return this.keyQuestions;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String content; 
            private java.util.List<String> keyQuestions; 
            private String title; 

            private Builder() {
            } 

            private Builder(Modules model) {
                this.content = model.content;
                this.keyQuestions = model.keyQuestions;
                this.title = model.title;
            } 

            /**
             * Content.
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * KeyQuestions.
             */
            public Builder keyQuestions(java.util.List<String> keyQuestions) {
                this.keyQuestions = keyQuestions;
                return this;
            }

            /**
             * Title.
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public Modules build() {
                return new Modules(this);
            } 

        } 

    }
    /**
     * 
     * {@link ContentPlanGenerationTask} extends {@link TeaModel}
     *
     * <p>ContentPlanGenerationTask</p>
     */
    public static class Analysis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Modules")
        private java.util.List<Modules> modules;

        @com.aliyun.core.annotation.NameInMap("ReferenceWritingNotes")
        private java.util.List<String> referenceWritingNotes;

        @com.aliyun.core.annotation.NameInMap("Summary")
        private String summary;

        private Analysis(Builder builder) {
            this.modules = builder.modules;
            this.referenceWritingNotes = builder.referenceWritingNotes;
            this.summary = builder.summary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Analysis create() {
            return builder().build();
        }

        /**
         * @return modules
         */
        public java.util.List<Modules> getModules() {
            return this.modules;
        }

        /**
         * @return referenceWritingNotes
         */
        public java.util.List<String> getReferenceWritingNotes() {
            return this.referenceWritingNotes;
        }

        /**
         * @return summary
         */
        public String getSummary() {
            return this.summary;
        }

        public static final class Builder {
            private java.util.List<Modules> modules; 
            private java.util.List<String> referenceWritingNotes; 
            private String summary; 

            private Builder() {
            } 

            private Builder(Analysis model) {
                this.modules = model.modules;
                this.referenceWritingNotes = model.referenceWritingNotes;
                this.summary = model.summary;
            } 

            /**
             * Modules.
             */
            public Builder modules(java.util.List<Modules> modules) {
                this.modules = modules;
                return this;
            }

            /**
             * ReferenceWritingNotes.
             */
            public Builder referenceWritingNotes(java.util.List<String> referenceWritingNotes) {
                this.referenceWritingNotes = referenceWritingNotes;
                return this;
            }

            /**
             * Summary.
             */
            public Builder summary(String summary) {
                this.summary = summary;
                return this;
            }

            public Analysis build() {
                return new Analysis(this);
            } 

        } 

    }
}
