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
 * {@link BrandKnowledgeWebsiteTask} extends {@link TeaModel}
 *
 * <p>BrandKnowledgeWebsiteTask</p>
 */
public class BrandKnowledgeWebsiteTask extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Analysis")
    private BrandKnowledgeProfileAnalysis analysis;

    @com.aliyun.core.annotation.NameInMap("AnalysisStatus")
    private String analysisStatus;

    @com.aliyun.core.annotation.NameInMap("BrandName")
    private String brandName;

    @com.aliyun.core.annotation.NameInMap("CaptureScope")
    private String captureScope;

    @com.aliyun.core.annotation.NameInMap("DeadlineAt")
    private String deadlineAt;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("Evidence")
    private java.util.List<BrandKnowledgeProfileEvidence> evidence;

    @com.aliyun.core.annotation.NameInMap("IdentifierList")
    private java.util.List<String> identifierList;

    @com.aliyun.core.annotation.NameInMap("ImportStatus")
    private String importStatus;

    @com.aliyun.core.annotation.NameInMap("KnowledgeBaseId")
    private String knowledgeBaseId;

    @com.aliyun.core.annotation.NameInMap("LatestAnalysisStatus")
    private String latestAnalysisStatus;

    @com.aliyun.core.annotation.NameInMap("LatestFetchStatus")
    private String latestFetchStatus;

    @com.aliyun.core.annotation.NameInMap("LatestImportStatus")
    private String latestImportStatus;

    @com.aliyun.core.annotation.NameInMap("Pages")
    private java.util.List<BrandKnowledgeWebsitePage> pages;

    @com.aliyun.core.annotation.NameInMap("Phase")
    private String phase;

    @com.aliyun.core.annotation.NameInMap("PlatformFallback")
    private Boolean platformFallback;

    @com.aliyun.core.annotation.NameInMap("RefreshMaterialId")
    private String refreshMaterialId;

    @com.aliyun.core.annotation.NameInMap("ResearchJson")
    private String researchJson;

    @com.aliyun.core.annotation.NameInMap("ResearchReason")
    private String researchReason;

    @com.aliyun.core.annotation.NameInMap("ResearchStatus")
    private String researchStatus;

    @com.aliyun.core.annotation.NameInMap("SourceDomainType")
    private String sourceDomainType;

    @com.aliyun.core.annotation.NameInMap("SourceUrl")
    private String sourceUrl;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    private BrandKnowledgeWebsiteTask(Builder builder) {
        this.analysis = builder.analysis;
        this.analysisStatus = builder.analysisStatus;
        this.brandName = builder.brandName;
        this.captureScope = builder.captureScope;
        this.deadlineAt = builder.deadlineAt;
        this.description = builder.description;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.evidence = builder.evidence;
        this.identifierList = builder.identifierList;
        this.importStatus = builder.importStatus;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.latestAnalysisStatus = builder.latestAnalysisStatus;
        this.latestFetchStatus = builder.latestFetchStatus;
        this.latestImportStatus = builder.latestImportStatus;
        this.pages = builder.pages;
        this.phase = builder.phase;
        this.platformFallback = builder.platformFallback;
        this.refreshMaterialId = builder.refreshMaterialId;
        this.researchJson = builder.researchJson;
        this.researchReason = builder.researchReason;
        this.researchStatus = builder.researchStatus;
        this.sourceDomainType = builder.sourceDomainType;
        this.sourceUrl = builder.sourceUrl;
        this.status = builder.status;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BrandKnowledgeWebsiteTask create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analysis
     */
    public BrandKnowledgeProfileAnalysis getAnalysis() {
        return this.analysis;
    }

    /**
     * @return analysisStatus
     */
    public String getAnalysisStatus() {
        return this.analysisStatus;
    }

    /**
     * @return brandName
     */
    public String getBrandName() {
        return this.brandName;
    }

    /**
     * @return captureScope
     */
    public String getCaptureScope() {
        return this.captureScope;
    }

    /**
     * @return deadlineAt
     */
    public String getDeadlineAt() {
        return this.deadlineAt;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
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
     * @return evidence
     */
    public java.util.List<BrandKnowledgeProfileEvidence> getEvidence() {
        return this.evidence;
    }

    /**
     * @return identifierList
     */
    public java.util.List<String> getIdentifierList() {
        return this.identifierList;
    }

    /**
     * @return importStatus
     */
    public String getImportStatus() {
        return this.importStatus;
    }

    /**
     * @return knowledgeBaseId
     */
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    /**
     * @return latestAnalysisStatus
     */
    public String getLatestAnalysisStatus() {
        return this.latestAnalysisStatus;
    }

    /**
     * @return latestFetchStatus
     */
    public String getLatestFetchStatus() {
        return this.latestFetchStatus;
    }

    /**
     * @return latestImportStatus
     */
    public String getLatestImportStatus() {
        return this.latestImportStatus;
    }

    /**
     * @return pages
     */
    public java.util.List<BrandKnowledgeWebsitePage> getPages() {
        return this.pages;
    }

    /**
     * @return phase
     */
    public String getPhase() {
        return this.phase;
    }

    /**
     * @return platformFallback
     */
    public Boolean getPlatformFallback() {
        return this.platformFallback;
    }

    /**
     * @return refreshMaterialId
     */
    public String getRefreshMaterialId() {
        return this.refreshMaterialId;
    }

    /**
     * @return researchJson
     */
    public String getResearchJson() {
        return this.researchJson;
    }

    /**
     * @return researchReason
     */
    public String getResearchReason() {
        return this.researchReason;
    }

    /**
     * @return researchStatus
     */
    public String getResearchStatus() {
        return this.researchStatus;
    }

    /**
     * @return sourceDomainType
     */
    public String getSourceDomainType() {
        return this.sourceDomainType;
    }

    /**
     * @return sourceUrl
     */
    public String getSourceUrl() {
        return this.sourceUrl;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    public static final class Builder {
        private BrandKnowledgeProfileAnalysis analysis; 
        private String analysisStatus; 
        private String brandName; 
        private String captureScope; 
        private String deadlineAt; 
        private String description; 
        private String errorCode; 
        private String errorMessage; 
        private java.util.List<BrandKnowledgeProfileEvidence> evidence; 
        private java.util.List<String> identifierList; 
        private String importStatus; 
        private String knowledgeBaseId; 
        private String latestAnalysisStatus; 
        private String latestFetchStatus; 
        private String latestImportStatus; 
        private java.util.List<BrandKnowledgeWebsitePage> pages; 
        private String phase; 
        private Boolean platformFallback; 
        private String refreshMaterialId; 
        private String researchJson; 
        private String researchReason; 
        private String researchStatus; 
        private String sourceDomainType; 
        private String sourceUrl; 
        private String status; 
        private String taskId; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeWebsiteTask model) {
            this.analysis = model.analysis;
            this.analysisStatus = model.analysisStatus;
            this.brandName = model.brandName;
            this.captureScope = model.captureScope;
            this.deadlineAt = model.deadlineAt;
            this.description = model.description;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.evidence = model.evidence;
            this.identifierList = model.identifierList;
            this.importStatus = model.importStatus;
            this.knowledgeBaseId = model.knowledgeBaseId;
            this.latestAnalysisStatus = model.latestAnalysisStatus;
            this.latestFetchStatus = model.latestFetchStatus;
            this.latestImportStatus = model.latestImportStatus;
            this.pages = model.pages;
            this.phase = model.phase;
            this.platformFallback = model.platformFallback;
            this.refreshMaterialId = model.refreshMaterialId;
            this.researchJson = model.researchJson;
            this.researchReason = model.researchReason;
            this.researchStatus = model.researchStatus;
            this.sourceDomainType = model.sourceDomainType;
            this.sourceUrl = model.sourceUrl;
            this.status = model.status;
            this.taskId = model.taskId;
        } 

        /**
         * Analysis.
         */
        public Builder analysis(BrandKnowledgeProfileAnalysis analysis) {
            this.analysis = analysis;
            return this;
        }

        /**
         * AnalysisStatus.
         */
        public Builder analysisStatus(String analysisStatus) {
            this.analysisStatus = analysisStatus;
            return this;
        }

        /**
         * BrandName.
         */
        public Builder brandName(String brandName) {
            this.brandName = brandName;
            return this;
        }

        /**
         * CaptureScope.
         */
        public Builder captureScope(String captureScope) {
            this.captureScope = captureScope;
            return this;
        }

        /**
         * DeadlineAt.
         */
        public Builder deadlineAt(String deadlineAt) {
            this.deadlineAt = deadlineAt;
            return this;
        }

        /**
         * Description.
         */
        public Builder description(String description) {
            this.description = description;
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
         * Evidence.
         */
        public Builder evidence(java.util.List<BrandKnowledgeProfileEvidence> evidence) {
            this.evidence = evidence;
            return this;
        }

        /**
         * IdentifierList.
         */
        public Builder identifierList(java.util.List<String> identifierList) {
            this.identifierList = identifierList;
            return this;
        }

        /**
         * ImportStatus.
         */
        public Builder importStatus(String importStatus) {
            this.importStatus = importStatus;
            return this;
        }

        /**
         * KnowledgeBaseId.
         */
        public Builder knowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }

        /**
         * LatestAnalysisStatus.
         */
        public Builder latestAnalysisStatus(String latestAnalysisStatus) {
            this.latestAnalysisStatus = latestAnalysisStatus;
            return this;
        }

        /**
         * LatestFetchStatus.
         */
        public Builder latestFetchStatus(String latestFetchStatus) {
            this.latestFetchStatus = latestFetchStatus;
            return this;
        }

        /**
         * LatestImportStatus.
         */
        public Builder latestImportStatus(String latestImportStatus) {
            this.latestImportStatus = latestImportStatus;
            return this;
        }

        /**
         * Pages.
         */
        public Builder pages(java.util.List<BrandKnowledgeWebsitePage> pages) {
            this.pages = pages;
            return this;
        }

        /**
         * Phase.
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * PlatformFallback.
         */
        public Builder platformFallback(Boolean platformFallback) {
            this.platformFallback = platformFallback;
            return this;
        }

        /**
         * RefreshMaterialId.
         */
        public Builder refreshMaterialId(String refreshMaterialId) {
            this.refreshMaterialId = refreshMaterialId;
            return this;
        }

        /**
         * ResearchJson.
         */
        public Builder researchJson(String researchJson) {
            this.researchJson = researchJson;
            return this;
        }

        /**
         * ResearchReason.
         */
        public Builder researchReason(String researchReason) {
            this.researchReason = researchReason;
            return this;
        }

        /**
         * ResearchStatus.
         */
        public Builder researchStatus(String researchStatus) {
            this.researchStatus = researchStatus;
            return this;
        }

        /**
         * SourceDomainType.
         */
        public Builder sourceDomainType(String sourceDomainType) {
            this.sourceDomainType = sourceDomainType;
            return this;
        }

        /**
         * SourceUrl.
         */
        public Builder sourceUrl(String sourceUrl) {
            this.sourceUrl = sourceUrl;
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
         * TaskId.
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        public BrandKnowledgeWebsiteTask build() {
            return new BrandKnowledgeWebsiteTask(this);
        } 

    } 

}
