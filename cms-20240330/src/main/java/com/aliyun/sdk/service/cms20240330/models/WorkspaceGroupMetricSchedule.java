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
 * {@link WorkspaceGroupMetricSchedule} extends {@link TeaModel}
 *
 * <p>WorkspaceGroupMetricSchedule</p>
 */
public class WorkspaceGroupMetricSchedule extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("attempts")
    private Integer attempts;

    @com.aliyun.core.annotation.NameInMap("desiredVersion")
    private Long desiredVersion;

    @com.aliyun.core.annotation.NameInMap("errorType")
    private String errorType;

    @com.aliyun.core.annotation.NameInMap("lastRoundFinishedAt")
    private String lastRoundFinishedAt;

    @com.aliyun.core.annotation.NameInMap("nextDueAt")
    private String nextDueAt;

    @com.aliyun.core.annotation.NameInMap("processedCount")
    private Long processedCount;

    @com.aliyun.core.annotation.NameInMap("roundVersion")
    private Long roundVersion;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private String updatedAt;

    private WorkspaceGroupMetricSchedule(Builder builder) {
        this.attempts = builder.attempts;
        this.desiredVersion = builder.desiredVersion;
        this.errorType = builder.errorType;
        this.lastRoundFinishedAt = builder.lastRoundFinishedAt;
        this.nextDueAt = builder.nextDueAt;
        this.processedCount = builder.processedCount;
        this.roundVersion = builder.roundVersion;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static WorkspaceGroupMetricSchedule create() {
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
     * @return desiredVersion
     */
    public Long getDesiredVersion() {
        return this.desiredVersion;
    }

    /**
     * @return errorType
     */
    public String getErrorType() {
        return this.errorType;
    }

    /**
     * @return lastRoundFinishedAt
     */
    public String getLastRoundFinishedAt() {
        return this.lastRoundFinishedAt;
    }

    /**
     * @return nextDueAt
     */
    public String getNextDueAt() {
        return this.nextDueAt;
    }

    /**
     * @return processedCount
     */
    public Long getProcessedCount() {
        return this.processedCount;
    }

    /**
     * @return roundVersion
     */
    public Long getRoundVersion() {
        return this.roundVersion;
    }

    /**
     * @return updatedAt
     */
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public static final class Builder {
        private Integer attempts; 
        private Long desiredVersion; 
        private String errorType; 
        private String lastRoundFinishedAt; 
        private String nextDueAt; 
        private Long processedCount; 
        private Long roundVersion; 
        private String updatedAt; 

        private Builder() {
        } 

        private Builder(WorkspaceGroupMetricSchedule model) {
            this.attempts = model.attempts;
            this.desiredVersion = model.desiredVersion;
            this.errorType = model.errorType;
            this.lastRoundFinishedAt = model.lastRoundFinishedAt;
            this.nextDueAt = model.nextDueAt;
            this.processedCount = model.processedCount;
            this.roundVersion = model.roundVersion;
            this.updatedAt = model.updatedAt;
        } 

        /**
         * <p>当前轮次的认领次数。</p>
         */
        public Builder attempts(Integer attempts) {
            this.attempts = attempts;
            return this;
        }

        /**
         * <p>最近一次指标配置或成员完成通知版本。</p>
         */
        public Builder desiredVersion(Long desiredVersion) {
            this.desiredVersion = desiredVersion;
            return this;
        }

        /**
         * <p>安全的错误分类，不含原始异常。</p>
         */
        public Builder errorType(String errorType) {
            this.errorType = errorType;
            return this;
        }

        /**
         * <p>UTC ISO 8601 时间；不代表目标发送成功。</p>
         */
        public Builder lastRoundFinishedAt(String lastRoundFinishedAt) {
            this.lastRoundFinishedAt = lastRoundFinishedAt;
            return this;
        }

        /**
         * <p>UTC ISO 8601 时间；为空表示未安排周期执行。</p>
         */
        public Builder nextDueAt(String nextDueAt) {
            this.nextDueAt = nextDueAt;
            return this;
        }

        /**
         * <p>已保存的处理计数，不是精确进度百分比。</p>
         */
        public Builder processedCount(Long processedCount) {
            this.processedCount = processedCount;
            return this;
        }

        /**
         * <p>当前调度轮次消费的通知版本。</p>
         */
        public Builder roundVersion(Long roundVersion) {
            this.roundVersion = roundVersion;
            return this;
        }

        /**
         * <p>UTC ISO 8601 时间。</p>
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public WorkspaceGroupMetricSchedule build() {
            return new WorkspaceGroupMetricSchedule(this);
        } 

    } 

}
