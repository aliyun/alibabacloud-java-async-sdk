// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link CleanRoomAnalysis} extends {@link TeaModel}
 *
 * <p>CleanRoomAnalysis</p>
 */
public class CleanRoomAnalysis extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("analysisId")
    private String analysisId;

    @com.aliyun.core.annotation.NameInMap("approvalStatus")
    private String approvalStatus;

    @com.aliyun.core.annotation.NameInMap("cleanRoomId")
    private String cleanRoomId;

    @com.aliyun.core.annotation.NameInMap("content")
    private String content;

    @com.aliyun.core.annotation.NameInMap("contentSha256")
    private String contentSha256;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("createdBy")
    private String createdBy;

    @com.aliyun.core.annotation.NameInMap("latestRevision")
    private Integer latestRevision;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("outputs")
    private java.util.List<CleanRoomAnalysisOutput> outputs;

    @com.aliyun.core.annotation.NameInMap("parameters")
    private java.util.List<CleanRoomAnalysisParameter> parameters;

    @com.aliyun.core.annotation.NameInMap("referencedAssets")
    private java.util.List<String> referencedAssets;

    @com.aliyun.core.annotation.NameInMap("reviews")
    private java.util.List<CleanRoomReview> reviews;

    @com.aliyun.core.annotation.NameInMap("runnerAlias")
    private String runnerAlias;

    @com.aliyun.core.annotation.NameInMap("runtimeType")
    private String runtimeType;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private Long updatedAt;

    @com.aliyun.core.annotation.NameInMap("updatedBy")
    private String updatedBy;

    @com.aliyun.core.annotation.NameInMap("uploaderAlias")
    private String uploaderAlias;

    private CleanRoomAnalysis(Builder builder) {
        this.analysisId = builder.analysisId;
        this.approvalStatus = builder.approvalStatus;
        this.cleanRoomId = builder.cleanRoomId;
        this.content = builder.content;
        this.contentSha256 = builder.contentSha256;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.latestRevision = builder.latestRevision;
        this.name = builder.name;
        this.outputs = builder.outputs;
        this.parameters = builder.parameters;
        this.referencedAssets = builder.referencedAssets;
        this.reviews = builder.reviews;
        this.runnerAlias = builder.runnerAlias;
        this.runtimeType = builder.runtimeType;
        this.type = builder.type;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.uploaderAlias = builder.uploaderAlias;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomAnalysis create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analysisId
     */
    public String getAnalysisId() {
        return this.analysisId;
    }

    /**
     * @return approvalStatus
     */
    public String getApprovalStatus() {
        return this.approvalStatus;
    }

    /**
     * @return cleanRoomId
     */
    public String getCleanRoomId() {
        return this.cleanRoomId;
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return contentSha256
     */
    public String getContentSha256() {
        return this.contentSha256;
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return createdBy
     */
    public String getCreatedBy() {
        return this.createdBy;
    }

    /**
     * @return latestRevision
     */
    public Integer getLatestRevision() {
        return this.latestRevision;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return outputs
     */
    public java.util.List<CleanRoomAnalysisOutput> getOutputs() {
        return this.outputs;
    }

    /**
     * @return parameters
     */
    public java.util.List<CleanRoomAnalysisParameter> getParameters() {
        return this.parameters;
    }

    /**
     * @return referencedAssets
     */
    public java.util.List<String> getReferencedAssets() {
        return this.referencedAssets;
    }

    /**
     * @return reviews
     */
    public java.util.List<CleanRoomReview> getReviews() {
        return this.reviews;
    }

    /**
     * @return runnerAlias
     */
    public String getRunnerAlias() {
        return this.runnerAlias;
    }

    /**
     * @return runtimeType
     */
    public String getRuntimeType() {
        return this.runtimeType;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return updatedAt
     */
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    /**
     * @return updatedBy
     */
    public String getUpdatedBy() {
        return this.updatedBy;
    }

    /**
     * @return uploaderAlias
     */
    public String getUploaderAlias() {
        return this.uploaderAlias;
    }

    public static final class Builder {
        private String analysisId; 
        private String approvalStatus; 
        private String cleanRoomId; 
        private String content; 
        private String contentSha256; 
        private Long createdAt; 
        private String createdBy; 
        private Integer latestRevision; 
        private String name; 
        private java.util.List<CleanRoomAnalysisOutput> outputs; 
        private java.util.List<CleanRoomAnalysisParameter> parameters; 
        private java.util.List<String> referencedAssets; 
        private java.util.List<CleanRoomReview> reviews; 
        private String runnerAlias; 
        private String runtimeType; 
        private String type; 
        private Long updatedAt; 
        private String updatedBy; 
        private String uploaderAlias; 

        private Builder() {
        } 

        private Builder(CleanRoomAnalysis model) {
            this.analysisId = model.analysisId;
            this.approvalStatus = model.approvalStatus;
            this.cleanRoomId = model.cleanRoomId;
            this.content = model.content;
            this.contentSha256 = model.contentSha256;
            this.createdAt = model.createdAt;
            this.createdBy = model.createdBy;
            this.latestRevision = model.latestRevision;
            this.name = model.name;
            this.outputs = model.outputs;
            this.parameters = model.parameters;
            this.referencedAssets = model.referencedAssets;
            this.reviews = model.reviews;
            this.runnerAlias = model.runnerAlias;
            this.runtimeType = model.runtimeType;
            this.type = model.type;
            this.updatedAt = model.updatedAt;
            this.updatedBy = model.updatedBy;
            this.uploaderAlias = model.uploaderAlias;
        } 

        /**
         * <p>The unique identifier of the analysis, which is generated by the server in the format of cra- followed by a UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>cra-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder analysisId(String analysisId) {
            this.analysisId = analysisId;
            return this;
        }

        /**
         * <p>The approval status of the latest version. Valid values:</p>
         * <ul>
         * <li>PENDING_REVIEW: pending review</li>
         * <li>APPROVED: approved</li>
         * <li>REJECTED: rejected</li>
         * <li>SUPERSEDED: superseded by a new version</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>APPROVED</p>
         */
        public Builder approvalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }

        /**
         * <p>The ID of the clean room to which the analysis belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cr-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder cleanRoomId(String cleanRoomId) {
            this.cleanRoomId = cleanRoomId;
            return this;
        }

        /**
         * <p>The analysis code content of the latest version. This is a sensitive field and is returned only by GetCleanRoomAnalysis.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT a.city, COUNT(*) AS cnt FROM partner_a.users a JOIN partner_b.orders b ON a.uid = b.uid GROUP BY a.city</p>
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The 64-character lowercase hexadecimal SHA-256 checksum of the analysis code content in the latest version.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        public Builder contentSha256(String contentSha256) {
            this.contentSha256 = contentSha256;
            return this;
        }

        /**
         * <p>The time when the analysis was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The ARN of the caller principal that created the analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:root</p>
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * <p>The latest revision version number. It starts from 1 and increments up to a maximum of 10 versions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder latestRevision(Integer latestRevision) {
            this.latestRevision = latestRevision;
            return this;
        }

        /**
         * <p>The name of the analysis. It must be unique within the same clean room and match the regular expression [A-Za-z][A-Za-z0-9_]{0,127}.</p>
         * 
         * <strong>example:</strong>
         * <p>daily_overlap_stats</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The definitions of output tables declared in the latest version. For SQL analysis, exactly one output table must be declared.</p>
         */
        public Builder outputs(java.util.List<CleanRoomAnalysisOutput> outputs) {
            this.outputs = outputs;
            return this;
        }

        /**
         * <p>The definitions of runtime parameters that can be passed in, as declared in the latest version. A maximum of 50 parameters are supported.</p>
         */
        public Builder parameters(java.util.List<CleanRoomAnalysisParameter> parameters) {
            this.parameters = parameters;
            return this;
        }

        /**
         * <p>The list of assets read by the code in the latest version. Each item is in the format of <participant alias>.<asset alias>.</p>
         */
        public Builder referencedAssets(java.util.List<String> referencedAssets) {
            this.referencedAssets = referencedAssets;
            return this;
        }

        /**
         * <p>The list of approval records received from each participant for the latest version. This is returned only by GetCleanRoomAnalysis.</p>
         */
        public Builder reviews(java.util.List<CleanRoomReview> reviews) {
            this.reviews = reviews;
            return this;
        }

        /**
         * <p>The alias of the unique participant allowed to initiate the execution in the latest version.</p>
         * 
         * <strong>example:</strong>
         * <p>partner_a</p>
         */
        public Builder runnerAlias(String runnerAlias) {
            this.runnerAlias = runnerAlias;
            return this;
        }

        /**
         * <p>The compute runtime type specified in the latest version. Valid values: MANAGED_SANDBOX.</p>
         * 
         * <strong>example:</strong>
         * <p>MANAGED_SANDBOX</p>
         */
        public Builder runtimeType(String runtimeType) {
            this.runtimeType = runtimeType;
            return this;
        }

        /**
         * <p>The language type of the analysis. Valid values: SQL.</p>
         * 
         * <strong>example:</strong>
         * <p>SQL</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The time when the analysis was last updated. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735693200000</p>
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>The ARN of the caller principal that last updated the analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:root</p>
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
            return this;
        }

        /**
         * <p>The alias of the participant that created the analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>partner_a</p>
         */
        public Builder uploaderAlias(String uploaderAlias) {
            this.uploaderAlias = uploaderAlias;
            return this;
        }

        public CleanRoomAnalysis build() {
            return new CleanRoomAnalysis(this);
        } 

    } 

}
