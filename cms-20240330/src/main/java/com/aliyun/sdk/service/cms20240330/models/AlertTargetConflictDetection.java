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
         * <p>The time when the detection succeeded or failed, in ISO 8601 format with time zone. This field is empty while the detection is running.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:02:07+08:00</p>
         */
        public Builder completedAt(String completedAt) {
            this.completedAt = completedAt;
            return this;
        }

        /**
         * <p>The opaque identifier of the most recent detection. This is not a credential for querying arbitrary historical tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>det-20261117-0001</p>
         */
        public Builder detectionId(String detectionId) {
            this.detectionId = detectionId;
            return this;
        }

        /**
         * <p>The number of evaluations. The same identity can be evaluated multiple times, so this value does not equal the final number of deduplicated objects.</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        public Builder evaluatedCount(Long evaluatedCount) {
            this.evaluatedCount = evaluatedCount;
            return this;
        }

        /**
         * <p>The sanitized failure description. When a failure occurs, a security code and a general description are returned. This does not include SQL statements, raw configurations, credentials, or parsed causes. This field can be empty for other states.</p>
         */
        public Builder failure(AlertTargetConflictFailure failure) {
            this.failure = failure;
            return this;
        }

        /**
         * <p>The detection phase. Valid values:</p>
         * <ul>
         * <li>READ_AND_COMPARE: Read and compare.</li>
         * <li>FINALIZE: Freeze results and summarize.</li>
         * <li>PUBLISH: Atomic publishing.
         * This field can be empty when the detection is queued.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PUBLISH</p>
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * <p>The progress count of processed source rows. This is not the total number of independent objects and cannot be used to calculate an exact percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        public Builder processedRows(Long processedRows) {
            this.processedRows = processedRows;
            return this;
        }

        /**
         * <p>The time when the detection was persistently accepted, in ISO 8601 format with time zone. This does not indicate that reading has started.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:00:02+08:00</p>
         */
        public Builder queuedAt(String queuedAt) {
            this.queuedAt = queuedAt;
            return this;
        }

        /**
         * <p>The time when reading was completed, in ISO 8601 format with time zone. This field is empty if reading is not completed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:02:07+08:00</p>
         */
        public Builder readCompletedAt(String readCompletedAt) {
            this.readCompletedAt = readCompletedAt;
            return this;
        }

        /**
         * <p>The time when reading started, in ISO 8601 format with time zone. This is not the account-wide consistency snapshot time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:00:02+08:00</p>
         */
        public Builder readStartedAt(String readStartedAt) {
            this.readStartedAt = readStartedAt;
            return this;
        }

        /**
         * <p>The time when the detection started, in ISO 8601 format with time zone. This field is empty if the detection has not started.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:00:02+08:00</p>
         */
        public Builder startedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }

        /**
         * <p>The detection status. Valid values:</p>
         * <ul>
         * <li>QUEUED: Persistently accepted.</li>
         * <li>RUNNING: Detection in progress.</li>
         * <li>SUCCESS: Full detection and successful publishing. This does not indicate the absence of conflicts.</li>
         * <li>FAILED: Detection failed. The previous successful result remains unchanged.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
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
