// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link RLJobItem} extends {@link TeaModel}
 *
 * <p>RLJobItem</p>
 */
public class RLJobItem extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Algorithm")
    private String algorithm;

    @com.aliyun.core.annotation.NameInMap("DisplayName")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("GmtCreateTime")
    private String gmtCreateTime;

    @com.aliyun.core.annotation.NameInMap("GmtFinishTime")
    private String gmtFinishTime;

    @com.aliyun.core.annotation.NameInMap("GmtRunningTime")
    private String gmtRunningTime;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("JobType")
    private String jobType;

    @com.aliyun.core.annotation.NameInMap("Models")
    private java.util.List<RLJobModelConfig> models;

    @com.aliyun.core.annotation.NameInMap("ReasonCode")
    private String reasonCode;

    @com.aliyun.core.annotation.NameInMap("ReasonMessage")
    private String reasonMessage;

    @com.aliyun.core.annotation.NameInMap("ResourceId")
    private String resourceId;

    @com.aliyun.core.annotation.NameInMap("Settings")
    private RLJobSettings settings;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("SubStatus")
    private String subStatus;

    @com.aliyun.core.annotation.NameInMap("TrainerMode")
    private String trainerMode;

    @com.aliyun.core.annotation.NameInMap("UserId")
    private String userId;

    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private RLJobItem(Builder builder) {
        this.algorithm = builder.algorithm;
        this.displayName = builder.displayName;
        this.gmtCreateTime = builder.gmtCreateTime;
        this.gmtFinishTime = builder.gmtFinishTime;
        this.gmtRunningTime = builder.gmtRunningTime;
        this.jobId = builder.jobId;
        this.jobType = builder.jobType;
        this.models = builder.models;
        this.reasonCode = builder.reasonCode;
        this.reasonMessage = builder.reasonMessage;
        this.resourceId = builder.resourceId;
        this.settings = builder.settings;
        this.status = builder.status;
        this.subStatus = builder.subStatus;
        this.trainerMode = builder.trainerMode;
        this.userId = builder.userId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RLJobItem create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return algorithm
     */
    public String getAlgorithm() {
        return this.algorithm;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return gmtCreateTime
     */
    public String getGmtCreateTime() {
        return this.gmtCreateTime;
    }

    /**
     * @return gmtFinishTime
     */
    public String getGmtFinishTime() {
        return this.gmtFinishTime;
    }

    /**
     * @return gmtRunningTime
     */
    public String getGmtRunningTime() {
        return this.gmtRunningTime;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return jobType
     */
    public String getJobType() {
        return this.jobType;
    }

    /**
     * @return models
     */
    public java.util.List<RLJobModelConfig> getModels() {
        return this.models;
    }

    /**
     * @return reasonCode
     */
    public String getReasonCode() {
        return this.reasonCode;
    }

    /**
     * @return reasonMessage
     */
    public String getReasonMessage() {
        return this.reasonMessage;
    }

    /**
     * @return resourceId
     */
    public String getResourceId() {
        return this.resourceId;
    }

    /**
     * @return settings
     */
    public RLJobSettings getSettings() {
        return this.settings;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return subStatus
     */
    public String getSubStatus() {
        return this.subStatus;
    }

    /**
     * @return trainerMode
     */
    public String getTrainerMode() {
        return this.trainerMode;
    }

    /**
     * @return userId
     */
    public String getUserId() {
        return this.userId;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder {
        private String algorithm; 
        private String displayName; 
        private String gmtCreateTime; 
        private String gmtFinishTime; 
        private String gmtRunningTime; 
        private String jobId; 
        private String jobType; 
        private java.util.List<RLJobModelConfig> models; 
        private String reasonCode; 
        private String reasonMessage; 
        private String resourceId; 
        private RLJobSettings settings; 
        private String status; 
        private String subStatus; 
        private String trainerMode; 
        private String userId; 
        private String workspaceId; 

        private Builder() {
        } 

        private Builder(RLJobItem model) {
            this.algorithm = model.algorithm;
            this.displayName = model.displayName;
            this.gmtCreateTime = model.gmtCreateTime;
            this.gmtFinishTime = model.gmtFinishTime;
            this.gmtRunningTime = model.gmtRunningTime;
            this.jobId = model.jobId;
            this.jobType = model.jobType;
            this.models = model.models;
            this.reasonCode = model.reasonCode;
            this.reasonMessage = model.reasonMessage;
            this.resourceId = model.resourceId;
            this.settings = model.settings;
            this.status = model.status;
            this.subStatus = model.subStatus;
            this.trainerMode = model.trainerMode;
            this.userId = model.userId;
            this.workspaceId = model.workspaceId;
        } 

        /**
         * <p>算法</p>
         * 
         * <strong>example:</strong>
         * <p>grpo</p>
         */
        public Builder algorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }

        /**
         * <p>显示名</p>
         * 
         * <strong>example:</strong>
         * <p>swebench-lite-grpo-qwen27b</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>创建时间（UTC RFC 3339）</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-08T07:00:00Z</p>
         */
        public Builder gmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }

        /**
         * <p>结束时间（UTC RFC 3339）。与 DLC GetJob 一致：优先使用作业结束时间，缺失时使用停止时间；两者均缺失时不返回。排序使用同一取值规则。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-08T09:30:00Z</p>
         */
        public Builder gmtFinishTime(String gmtFinishTime) {
            this.gmtFinishTime = gmtFinishTime;
            return this;
        }

        /**
         * <p>开始运行时间（UTC RFC 3339）</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-08T07:05:00Z</p>
         */
        public Builder gmtRunningTime(String gmtRunningTime) {
            this.gmtRunningTime = gmtRunningTime;
            return this;
        }

        /**
         * <p>RLJob ID（必填，恒返回）</p>
         * 
         * <strong>example:</strong>
         * <p>dlc5yfk7eyg95lac</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>作业类型：Train</p>
         * 
         * <strong>example:</strong>
         * <p>Train</p>
         */
        public Builder jobType(String jobType) {
            this.jobType = jobType;
            return this;
        }

        /**
         * <p>作业关联的模型名称与容器内路径。</p>
         */
        public Builder models(java.util.List<RLJobModelConfig> models) {
            this.models = models;
            return this;
        }

        /**
         * <p>原因码；独立字段，不得从 ReasonMessage 文本解析</p>
         * 
         * <strong>example:</strong>
         * <p>JobStoppedByUser</p>
         */
        public Builder reasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }

        /**
         * <p>原因描述</p>
         * 
         * <strong>example:</strong>
         * <p>Job is stopped by user.</p>
         */
        public Builder reasonMessage(String reasonMessage) {
            this.reasonMessage = reasonMessage;
            return this;
        }

        /**
         * <p>当前作业记录中持久化的作业级资源组/配额 ID，与 DLC GetJob 和 GetRLJob 一致，不是原始请求值。即使执行快照不可读，也从作业记录返回。</p>
         * 
         * <strong>example:</strong>
         * <p>dlc-quota</p>
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * <p>采用已支持的 DLC JobSettings 字段子集。列表仅返回 Settings.Tags 中的当前作业标签；完整配置请使用 GetRLJob。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Tags&quot;:{&quot;rls.scene&quot;:&quot;code-rl&quot;}}</p>
         */
        public Builder settings(RLJobSettings settings) {
            this.settings = settings;
            return this;
        }

        /**
         * <p>作业状态；与 DLC ValidJobStatus 同词表：Creating / Queuing / Running / Stopping / Succeeded / Failed / Stopped</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>子状态，例如 Evaluating / WritingResults / EarlyStopped / Validating / Deleting / Archived</p>
         * 
         * <strong>example:</strong>
         * <p>Evaluating</p>
         */
        public Builder subStatus(String subStatus) {
            this.subStatus = subStatus;
            return this;
        }

        /**
         * <p>作业生效的训练与采样执行模式，ColocateSync 或 DisaggregateAsync。</p>
         * 
         * <strong>example:</strong>
         * <p>ColocateSync</p>
         */
        public Builder trainerMode(String trainerMode) {
            this.trainerMode = trainerMode;
            return this;
        }

        /**
         * <p>提交作业的用户 ID，与 DLC 的 UserId 含义一致。</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        /**
         * <p>工作空间 ID</p>
         * 
         * <strong>example:</strong>
         * <p>ws-20210126170216-mtl37ge7gkvdz</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        public RLJobItem build() {
            return new RLJobItem(this);
        } 

    } 

}
