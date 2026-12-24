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
         * <p>本次运行所执行的分析名称。</p>
         * 
         * <strong>example:</strong>
         * <p>daily_overlap_stats</p>
         */
        public Builder analysisName(String analysisName) {
            this.analysisName = analysisName;
            return this;
        }

        /**
         * <p>启动运行时冻结的各引用资产版本与 Paimon Snapshot ID，仅 GetCleanRoomRun 返回。</p>
         */
        public Builder assets(java.util.List<CleanRoomRunAsset> assets) {
            this.assets = assets;
            return this;
        }

        /**
         * <p>本次运行所属 Clean Room 的 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>cr-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder cleanRoomId(String cleanRoomId) {
            this.cleanRoomId = cleanRoomId;
            return this;
        }

        /**
         * <p>本次运行冻结的分析代码 64 位小写十六进制 SHA-256 校验值。</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        public Builder contentSha256(String contentSha256) {
            this.contentSha256 = contentSha256;
            return this;
        }

        /**
         * <p>运行记录提交时间，Unix 毫秒时间戳。</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>运行失败时的脱敏错误摘要（最长 2048 个字符），运行未失败时为空。</p>
         * 
         * <strong>example:</strong>
         * <p>Output table overlap_summary exceeded maxRows limit 10000.</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>运行进入终态（SUCCEEDED 或 FAILED）的时间，Unix 毫秒时间戳，未结束时为空。</p>
         * 
         * <strong>example:</strong>
         * <p>1735689720000</p>
         */
        public Builder finishedAt(Long finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }

        /**
         * <p>本次运行产生的输出表状态与交付信息，仅 GetCleanRoomRun 返回。</p>
         */
        public Builder outputs(java.util.List<CleanRoomRunOutput> outputs) {
            this.outputs = outputs;
            return this;
        }

        /**
         * <p>本次运行解析生效的参数键值映射（包含显式传入值及补齐的默认值）。</p>
         */
        public Builder parameters(java.util.Map<String, String> parameters) {
            this.parameters = parameters;
            return this;
        }

        /**
         * <p>本次运行所执行的已批准分析版本号。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder revision(Integer revision) {
            this.revision = revision;
            return this;
        }

        /**
         * <p>运行唯一标识，由服务端生成，格式为 crr- 加 UUID。</p>
         * 
         * <strong>example:</strong>
         * <p>crr-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder runId(String runId) {
            this.runId = runId;
            return this;
        }

        /**
         * <p>发起本次运行的参与方别名。</p>
         * 
         * <strong>example:</strong>
         * <p>partner_a</p>
         */
        public Builder runnerAlias(String runnerAlias) {
            this.runnerAlias = runnerAlias;
            return this;
        }

        /**
         * <p>本次运行使用的计算运行时类型，当前取值：MANAGED_SANDBOX。</p>
         * 
         * <strong>example:</strong>
         * <p>MANAGED_SANDBOX</p>
         */
        public Builder runtimeType(String runtimeType) {
            this.runtimeType = runtimeType;
            return this;
        }

        /**
         * <p>运行时开始执行作业的时间，Unix 毫秒时间戳，尚未开始时为空。</p>
         * 
         * <strong>example:</strong>
         * <p>1735689615000</p>
         */
        public Builder startedAt(Long startedAt) {
            this.startedAt = startedAt;
            return this;
        }

        /**
         * <p>当前执行状态，取值：PENDING（待调度）、DISPATCHING（派发中）、RUNNING（运行中）、SUCCEEDED（成功）、FAILED（失败）。</p>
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
