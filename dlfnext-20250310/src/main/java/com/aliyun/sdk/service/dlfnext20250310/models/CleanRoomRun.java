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
 * {@link CleanRoomRun} extends {@link TeaModel}
 *
 * <p>CleanRoomRun</p>
 */
public class CleanRoomRun extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("analysisName")
    private String analysisName;

    @com.aliyun.core.annotation.NameInMap("assets")
    private java.util.List<CleanRoomRunAsset> assets;

    @com.aliyun.core.annotation.NameInMap("cleanRoomId")
    private String cleanRoomId;

    @com.aliyun.core.annotation.NameInMap("contentSha256")
    private String contentSha256;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("errorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("finishedAt")
    private Long finishedAt;

    @com.aliyun.core.annotation.NameInMap("outputs")
    private java.util.List<CleanRoomRunOutput> outputs;

    @com.aliyun.core.annotation.NameInMap("parameters")
    private java.util.Map<String, String> parameters;

    @com.aliyun.core.annotation.NameInMap("revision")
    private Integer revision;

    @com.aliyun.core.annotation.NameInMap("runId")
    private String runId;

    @com.aliyun.core.annotation.NameInMap("runnerAlias")
    private String runnerAlias;

    @com.aliyun.core.annotation.NameInMap("runtimeType")
    private String runtimeType;

    @com.aliyun.core.annotation.NameInMap("startedAt")
    private Long startedAt;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private CleanRoomRun(Builder builder) {
        this.analysisName = builder.analysisName;
        this.assets = builder.assets;
        this.cleanRoomId = builder.cleanRoomId;
        this.contentSha256 = builder.contentSha256;
        this.createdAt = builder.createdAt;
        this.errorMessage = builder.errorMessage;
        this.finishedAt = builder.finishedAt;
        this.outputs = builder.outputs;
        this.parameters = builder.parameters;
        this.revision = builder.revision;
        this.runId = builder.runId;
        this.runnerAlias = builder.runnerAlias;
        this.runtimeType = builder.runtimeType;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomRun create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analysisName
     */
    public String getAnalysisName() {
        return this.analysisName;
    }

    /**
     * @return assets
     */
    public java.util.List<CleanRoomRunAsset> getAssets() {
        return this.assets;
    }

    /**
     * @return cleanRoomId
     */
    public String getCleanRoomId() {
        return this.cleanRoomId;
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
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return finishedAt
     */
    public Long getFinishedAt() {
        return this.finishedAt;
    }

    /**
     * @return outputs
     */
    public java.util.List<CleanRoomRunOutput> getOutputs() {
        return this.outputs;
    }

    /**
     * @return parameters
     */
    public java.util.Map<String, String> getParameters() {
        return this.parameters;
    }

    /**
     * @return revision
     */
    public Integer getRevision() {
        return this.revision;
    }

    /**
     * @return runId
     */
    public String getRunId() {
        return this.runId;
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
     * @return startedAt
     */
    public Long getStartedAt() {
        return this.startedAt;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String analysisName; 
        private java.util.List<CleanRoomRunAsset> assets; 
        private String cleanRoomId; 
        private String contentSha256; 
        private Long createdAt; 
        private String errorMessage; 
        private Long finishedAt; 
        private java.util.List<CleanRoomRunOutput> outputs; 
        private java.util.Map<String, String> parameters; 
        private Integer revision; 
        private String runId; 
        private String runnerAlias; 
        private String runtimeType; 
        private Long startedAt; 
        private String status; 

        private Builder() {
        } 

        private Builder(CleanRoomRun model) {
            this.analysisName = model.analysisName;
            this.assets = model.assets;
            this.cleanRoomId = model.cleanRoomId;
            this.contentSha256 = model.contentSha256;
            this.createdAt = model.createdAt;
            this.errorMessage = model.errorMessage;
            this.finishedAt = model.finishedAt;
            this.outputs = model.outputs;
            this.parameters = model.parameters;
            this.revision = model.revision;
            this.runId = model.runId;
            this.runnerAlias = model.runnerAlias;
            this.runtimeType = model.runtimeType;
            this.startedAt = model.startedAt;
            this.status = model.status;
        } 

        /**
         * <p>The name of the analysis executed in this run.</p>
         * 
         * <strong>example:</strong>
         * <p>daily_overlap_stats</p>
         */
        public Builder analysisName(String analysisName) {
            this.analysisName = analysisName;
            return this;
        }

        /**
         * <p>The versions of referenced assets and Paimon snapshot IDs frozen when the runtime starts. This is returned only by GetCleanRoomRun.</p>
         */
        public Builder assets(java.util.List<CleanRoomRunAsset> assets) {
            this.assets = assets;
            return this;
        }

        /**
         * <p>The ID of the Clean Room to which this run belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cr-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder cleanRoomId(String cleanRoomId) {
            this.cleanRoomId = cleanRoomId;
            return this;
        }

        /**
         * <p>The 64-character lowercase hexadecimal SHA-256 checksum of the frozen analysis code for this run.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        public Builder contentSha256(String contentSha256) {
            this.contentSha256 = contentSha256;
            return this;
        }

        /**
         * <p>The time when the run record was submitted. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The desensitized error summary when the run fails, up to 2,048 characters in length. This field is empty if the run does not fail.</p>
         * 
         * <strong>example:</strong>
         * <p>Output table overlap_summary exceeded maxRows limit 10000.</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The time when the run entered a terminal state (SUCCEEDED or FAILED). The value is a UNIX timestamp in milliseconds. This field is empty if the run has not finished.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689720000</p>
         */
        public Builder finishedAt(Long finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }

        /**
         * <p>The status and delivery information of the output tables generated by this run. This is returned only by GetCleanRoomRun.</p>
         */
        public Builder outputs(java.util.List<CleanRoomRunOutput> outputs) {
            this.outputs = outputs;
            return this;
        }

        /**
         * <p>The key-value mapping of parameters parsed and applied for this run, including explicitly passed values and populated default values.</p>
         */
        public Builder parameters(java.util.Map<String, String> parameters) {
            this.parameters = parameters;
            return this;
        }

        /**
         * <p>The version number of the approved analysis executed in this run.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder revision(Integer revision) {
            this.revision = revision;
            return this;
        }

        /**
         * <p>The unique identifier of the run, generated by the server in the format of crr- followed by a UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>crr-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder runId(String runId) {
            this.runId = runId;
            return this;
        }

        /**
         * <p>The alias of the participant that initiated this run.</p>
         * 
         * <strong>example:</strong>
         * <p>partner_a</p>
         */
        public Builder runnerAlias(String runnerAlias) {
            this.runnerAlias = runnerAlias;
            return this;
        }

        /**
         * <p>The type of compute runtime used for this run. Valid values: MANAGED_SANDBOX.</p>
         * 
         * <strong>example:</strong>
         * <p>MANAGED_SANDBOX</p>
         */
        public Builder runtimeType(String runtimeType) {
            this.runtimeType = runtimeType;
            return this;
        }

        /**
         * <p>The time when the runtime started executing the job. The value is a UNIX timestamp in milliseconds. This field is empty if the execution has not started.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689615000</p>
         */
        public Builder startedAt(Long startedAt) {
            this.startedAt = startedAt;
            return this;
        }

        /**
         * <p>The current execution status. Valid values: PENDING (pending scheduling), DISPATCHING (dispatching), RUNNING (running), SUCCEEDED (succeeded), and FAILED (failed).</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCEEDED</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public CleanRoomRun build() {
            return new CleanRoomRun(this);
        } 

    } 

}
