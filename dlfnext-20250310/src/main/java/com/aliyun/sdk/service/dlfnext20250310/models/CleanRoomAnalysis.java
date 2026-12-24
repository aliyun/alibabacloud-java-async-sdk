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
         * <p>分析唯一标识，由服务端生成，格式为 cra- 加 UUID。</p>
         * 
         * <strong>example:</strong>
         * <p>cra-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder analysisId(String analysisId) {
            this.analysisId = analysisId;
            return this;
        }

        /**
         * <p>最新版本的审批状态，取值：PENDING_REVIEW（待审批）、APPROVED（已批准）、REJECTED（已拒绝）、SUPERSEDED（已被新版本取代）。</p>
         * 
         * <strong>example:</strong>
         * <p>APPROVED</p>
         */
        public Builder approvalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }

        /**
         * <p>分析所属 Clean Room 的 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>cr-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder cleanRoomId(String cleanRoomId) {
            this.cleanRoomId = cleanRoomId;
            return this;
        }

        /**
         * <p>最新版本的分析代码内容（敏感字段），仅 GetCleanRoomAnalysis 返回。</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT a.city, COUNT(*) AS cnt FROM partner_a.users a JOIN partner_b.orders b ON a.uid = b.uid GROUP BY a.city</p>
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * <p>最新版本分析代码内容的 64 位小写十六进制 SHA-256 校验值。</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        public Builder contentSha256(String contentSha256) {
            this.contentSha256 = contentSha256;
            return this;
        }

        /**
         * <p>分析创建时间，Unix 毫秒时间戳。</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>创建该分析的调用方主体 ARN。</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:root</p>
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * <p>当前最新修订版本号，从 1 开始递增，最多 10 个版本。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder latestRevision(Integer latestRevision) {
            this.latestRevision = latestRevision;
            return this;
        }

        /**
         * <p>分析名称，在同一 Clean Room 内唯一，匹配 [A-Za-z][A-Za-z0-9_]{0,127}。</p>
         * 
         * <strong>example:</strong>
         * <p>daily_overlap_stats</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>最新版本声明的输出表定义，SQL 分析必须且仅声明 1 张输出表。</p>
         */
        public Builder outputs(java.util.List<CleanRoomAnalysisOutput> outputs) {
            this.outputs = outputs;
            return this;
        }

        /**
         * <p>最新版本声明的可传入运行时参数定义，最多 50 个。</p>
         */
        public Builder parameters(java.util.List<CleanRoomAnalysisParameter> parameters) {
            this.parameters = parameters;
            return this;
        }

        /**
         * <p>最新版本代码读取的资产列表，每项格式为 &lt;参与方别名&gt;.&lt;资产别名&gt;。</p>
         */
        public Builder referencedAssets(java.util.List<String> referencedAssets) {
            this.referencedAssets = referencedAssets;
            return this;
        }

        /**
         * <p>最新版本收到的各参与方审批记录列表，仅 GetCleanRoomAnalysis 返回。</p>
         */
        public Builder reviews(java.util.List<CleanRoomReview> reviews) {
            this.reviews = reviews;
            return this;
        }

        /**
         * <p>最新版本允许发起运行的唯一参与方别名。</p>
         * 
         * <strong>example:</strong>
         * <p>partner_a</p>
         */
        public Builder runnerAlias(String runnerAlias) {
            this.runnerAlias = runnerAlias;
            return this;
        }

        /**
         * <p>最新版本指定的计算运行时类型，当前取值：MANAGED_SANDBOX。</p>
         * 
         * <strong>example:</strong>
         * <p>MANAGED_SANDBOX</p>
         */
        public Builder runtimeType(String runtimeType) {
            this.runtimeType = runtimeType;
            return this;
        }

        /**
         * <p>分析语言类型，当前取值：SQL。</p>
         * 
         * <strong>example:</strong>
         * <p>SQL</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>分析最近一次更新时间，Unix 毫秒时间戳。</p>
         * 
         * <strong>example:</strong>
         * <p>1735693200000</p>
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>最近一次更新该分析的调用方主体 ARN。</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:root</p>
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
            return this;
        }

        /**
         * <p>创建该分析的参与方别名。</p>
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
