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
 * {@link AlertTargetConflictDetection} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictDetection</p>
 */
public class AlertTargetConflictDetection extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("completedAt")
    private String completedAt;

    @com.aliyun.core.annotation.NameInMap("detectionId")
    private String detectionId;

    @com.aliyun.core.annotation.NameInMap("evaluatedCount")
    private Long evaluatedCount;

    @com.aliyun.core.annotation.NameInMap("failure")
    private AlertTargetConflictFailure failure;

    @com.aliyun.core.annotation.NameInMap("phase")
    private String phase;

    @com.aliyun.core.annotation.NameInMap("processedRows")
    private Long processedRows;

    @com.aliyun.core.annotation.NameInMap("queuedAt")
    private String queuedAt;

    @com.aliyun.core.annotation.NameInMap("readCompletedAt")
    private String readCompletedAt;

    @com.aliyun.core.annotation.NameInMap("readStartedAt")
    private String readStartedAt;

    @com.aliyun.core.annotation.NameInMap("startedAt")
    private String startedAt;

    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    private AlertTargetConflictDetection(Builder builder) {
        this.completedAt = builder.completedAt;
        this.detectionId = builder.detectionId;
        this.evaluatedCount = builder.evaluatedCount;
        this.failure = builder.failure;
        this.phase = builder.phase;
        this.processedRows = builder.processedRows;
        this.queuedAt = builder.queuedAt;
        this.readCompletedAt = builder.readCompletedAt;
        this.readStartedAt = builder.readStartedAt;
        this.startedAt = builder.startedAt;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictDetection create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return completedAt
     */
    public String getCompletedAt() {
        return this.completedAt;
    }

    /**
     * @return detectionId
     */
    public String getDetectionId() {
        return this.detectionId;
    }

    /**
     * @return evaluatedCount
     */
    public Long getEvaluatedCount() {
        return this.evaluatedCount;
    }

    /**
     * @return failure
     */
    public AlertTargetConflictFailure getFailure() {
        return this.failure;
    }

    /**
     * @return phase
     */
    public String getPhase() {
        return this.phase;
    }

    /**
     * @return processedRows
     */
    public Long getProcessedRows() {
        return this.processedRows;
    }

    /**
     * @return queuedAt
     */
    public String getQueuedAt() {
        return this.queuedAt;
    }

    /**
     * @return readCompletedAt
     */
    public String getReadCompletedAt() {
        return this.readCompletedAt;
    }

    /**
     * @return readStartedAt
     */
    public String getReadStartedAt() {
        return this.readStartedAt;
    }

    /**
     * @return startedAt
     */
    public String getStartedAt() {
        return this.startedAt;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    public static final class Builder {
        private String completedAt; 
        private String detectionId; 
        private Long evaluatedCount; 
        private AlertTargetConflictFailure failure; 
        private String phase; 
        private Long processedRows; 
        private String queuedAt; 
        private String readCompletedAt; 
        private String readStartedAt; 
        private String startedAt; 
        private String state; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictDetection model) {
            this.completedAt = model.completedAt;
            this.detectionId = model.detectionId;
            this.evaluatedCount = model.evaluatedCount;
            this.failure = model.failure;
            this.phase = model.phase;
            this.processedRows = model.processedRows;
            this.queuedAt = model.queuedAt;
            this.readCompletedAt = model.readCompletedAt;
            this.readStartedAt = model.readStartedAt;
            this.startedAt = model.startedAt;
            this.state = model.state;
        } 

        /**
         * <p>ISO 8601 格式，包含时区；检测成功或失败的结束时间，运行中为空。</p>
         */
        public Builder completedAt(String completedAt) {
            this.completedAt = completedAt;
            return this;
        }

        /**
         * <p>最近一次检测的不透明标识，不是查询任意历史任务的凭据。</p>
         */
        public Builder detectionId(String detectionId) {
            this.detectionId = detectionId;
            return this;
        }

        /**
         * <p>允许同一身份被重复评估，不等于最终去重对象数。</p>
         */
        public Builder evaluatedCount(Long evaluatedCount) {
            this.evaluatedCount = evaluatedCount;
            return this;
        }

        /**
         * <p>失败时返回安全码和通用说明；不包含 SQL、原始配置、凭证或解析 cause，其他状态可为空。</p>
         */
        public Builder failure(AlertTargetConflictFailure failure) {
            this.failure = failure;
            return this;
        }

        /**
         * <p>READ_AND_COMPARE：读取与比较；FINALIZE：冻结结果并汇总；PUBLISH：原子发布。排队时可为空。</p>
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * <p>进度计数，不是独立对象总量，不用于计算精确百分比。</p>
         */
        public Builder processedRows(Long processedRows) {
            this.processedRows = processedRows;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；表示持久接纳时间，不表示已开始读取。</p>
         */
        public Builder queuedAt(String queuedAt) {
            this.queuedAt = queuedAt;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；读取未完成时为空。</p>
         */
        public Builder readCompletedAt(String readCompletedAt) {
            this.readCompletedAt = readCompletedAt;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；不是整户一致性快照时间。</p>
         */
        public Builder readStartedAt(String readStartedAt) {
            this.readStartedAt = readStartedAt;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；尚未开始时为空。</p>
         */
        public Builder startedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }

        /**
         * <p>QUEUED：已持久接纳；RUNNING：检测中；SUCCESS：完整检测并发布成功，不表示无冲突；FAILED：检测失败，上次成功结果保持不变。</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public AlertTargetConflictDetection build() {
            return new AlertTargetConflictDetection(this);
        } 

    } 

}
