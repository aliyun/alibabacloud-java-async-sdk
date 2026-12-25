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
 * {@link WorkspaceGroupTask} extends {@link TeaModel}
 *
 * <p>WorkspaceGroupTask</p>
 */
public class WorkspaceGroupTask extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("attempts")
    private Integer attempts;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private String createdAt;

    @com.aliyun.core.annotation.NameInMap("errorType")
    private String errorType;

    @com.aliyun.core.annotation.NameInMap("phase")
    private String phase;

    @com.aliyun.core.annotation.NameInMap("processedCount")
    private Long processedCount;

    @com.aliyun.core.annotation.NameInMap("retryAt")
    private String retryAt;

    @com.aliyun.core.annotation.NameInMap("supersededBy")
    private String supersededBy;

    @com.aliyun.core.annotation.NameInMap("targetVersion")
    private Long targetVersion;

    @com.aliyun.core.annotation.NameInMap("taskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private String updatedAt;

    private WorkspaceGroupTask(Builder builder) {
        this.attempts = builder.attempts;
        this.createdAt = builder.createdAt;
        this.errorType = builder.errorType;
        this.phase = builder.phase;
        this.processedCount = builder.processedCount;
        this.retryAt = builder.retryAt;
        this.supersededBy = builder.supersededBy;
        this.targetVersion = builder.targetVersion;
        this.taskId = builder.taskId;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static WorkspaceGroupTask create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attempts
     */
    public Integer getAttempts() {
        return this.attempts;
    }

    /**
     * @return createdAt
     */
    public String getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return errorType
     */
    public String getErrorType() {
        return this.errorType;
    }

    /**
     * @return phase
     */
    public String getPhase() {
        return this.phase;
    }

    /**
     * @return processedCount
     */
    public Long getProcessedCount() {
        return this.processedCount;
    }

    /**
     * @return retryAt
     */
    public String getRetryAt() {
        return this.retryAt;
    }

    /**
     * @return supersededBy
     */
    public String getSupersededBy() {
        return this.supersededBy;
    }

    /**
     * @return targetVersion
     */
    public Long getTargetVersion() {
        return this.targetVersion;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return updatedAt
     */
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public static final class Builder {
        private Integer attempts; 
        private String createdAt; 
        private String errorType; 
        private String phase; 
        private Long processedCount; 
        private String retryAt; 
        private String supersededBy; 
        private Long targetVersion; 
        private String taskId; 
        private String updatedAt; 

        private Builder() {
        } 

        private Builder(WorkspaceGroupTask model) {
            this.attempts = model.attempts;
            this.createdAt = model.createdAt;
            this.errorType = model.errorType;
            this.phase = model.phase;
            this.processedCount = model.processedCount;
            this.retryAt = model.retryAt;
            this.supersededBy = model.supersededBy;
            this.targetVersion = model.targetVersion;
            this.taskId = model.taskId;
            this.updatedAt = model.updatedAt;
        } 

        /**
         * <p>已经认领执行的次数。</p>
         */
        public Builder attempts(Integer attempts) {
            this.attempts = attempts;
            return this;
        }

        /**
         * <p>UTC ISO 8601 时间。</p>
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>安全的错误分类，不包含凭证或原始云端错误。</p>
         */
        public Builder errorType(String errorType) {
            this.errorType = errorType;
            return this;
        }

        /**
         * <p>PENDING、COMPILING、PUBLISHING、WAITING_ACTIVATION、SCANNING、VERIFYING、MEMBERSHIP_SUCCEEDED 或 SUPERSEDED；排队不表示已打标。</p>
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * <p>已保存检查点对应的处理数量；不是精确百分比。</p>
         */
        public Builder processedCount(Long processedCount) {
            this.processedCount = processedCount;
            return this;
        }

        /**
         * <p>UTC ISO 8601 时间；为空表示没有安排延迟重试。</p>
         */
        public Builder retryAt(String retryAt) {
            this.retryAt = retryAt;
            return this;
        }

        /**
         * <p>本任务被新版本替代后的任务 UUID。</p>
         */
        public Builder supersededBy(String supersededBy) {
            this.supersededBy = supersededBy;
            return this;
        }

        /**
         * <p>本任务期望执行的规则版本。</p>
         */
        public Builder targetVersion(Long targetVersion) {
            this.targetVersion = targetVersion;
            return this;
        }

        /**
         * <p>持久化任务 UUID。</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>UTC ISO 8601 时间。</p>
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public WorkspaceGroupTask build() {
            return new WorkspaceGroupTask(this);
        } 

    } 

}
