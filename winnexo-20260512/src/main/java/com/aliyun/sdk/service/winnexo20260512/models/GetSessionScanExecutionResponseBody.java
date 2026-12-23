// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link GetSessionScanExecutionResponseBody} extends {@link TeaModel}
 *
 * <p>GetSessionScanExecutionResponseBody</p>
 */
public class GetSessionScanExecutionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("analysisType")
    private String analysisType;

    @com.aliyun.core.annotation.NameInMap("blockedReason")
    private String blockedReason;

    @com.aliyun.core.annotation.NameInMap("canContinue")
    private Boolean canContinue;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("countUnit")
    private String countUnit;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private String createdAt;

    @com.aliyun.core.annotation.NameInMap("definitionId")
    private String definitionId;

    @com.aliyun.core.annotation.NameInMap("definitionVersion")
    private Integer definitionVersion;

    @com.aliyun.core.annotation.NameInMap("dispatchStatus")
    private String dispatchStatus;

    @com.aliyun.core.annotation.NameInMap("endedAt")
    private String endedAt;

    @com.aliyun.core.annotation.NameInMap("executionMode")
    private String executionMode;

    @com.aliyun.core.annotation.NameInMap("failureReason")
    private String failureReason;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("progressPhase")
    private String progressPhase;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("resultType")
    private String resultType;

    @com.aliyun.core.annotation.NameInMap("scanNotice")
    private String scanNotice;

    @com.aliyun.core.annotation.NameInMap("scannedCount")
    private Integer scannedCount;

    @com.aliyun.core.annotation.NameInMap("scenario")
    private String scenario;

    @com.aliyun.core.annotation.NameInMap("startedAt")
    private String startedAt;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("taskKey")
    private String taskKey;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    @com.aliyun.core.annotation.NameInMap("triggerType")
    private String triggerType;

    @com.aliyun.core.annotation.NameInMap("windowEnd")
    private String windowEnd;

    @com.aliyun.core.annotation.NameInMap("windowStart")
    private String windowStart;

    private GetSessionScanExecutionResponseBody(Builder builder) {
        this.analysisType = builder.analysisType;
        this.blockedReason = builder.blockedReason;
        this.canContinue = builder.canContinue;
        this.code = builder.code;
        this.countUnit = builder.countUnit;
        this.createdAt = builder.createdAt;
        this.definitionId = builder.definitionId;
        this.definitionVersion = builder.definitionVersion;
        this.dispatchStatus = builder.dispatchStatus;
        this.endedAt = builder.endedAt;
        this.executionMode = builder.executionMode;
        this.failureReason = builder.failureReason;
        this.message = builder.message;
        this.name = builder.name;
        this.progressPhase = builder.progressPhase;
        this.requestId = builder.requestId;
        this.resultType = builder.resultType;
        this.scanNotice = builder.scanNotice;
        this.scannedCount = builder.scannedCount;
        this.scenario = builder.scenario;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.taskKey = builder.taskKey;
        this.totalCount = builder.totalCount;
        this.triggerType = builder.triggerType;
        this.windowEnd = builder.windowEnd;
        this.windowStart = builder.windowStart;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSessionScanExecutionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analysisType
     */
    public String getAnalysisType() {
        return this.analysisType;
    }

    /**
     * @return blockedReason
     */
    public String getBlockedReason() {
        return this.blockedReason;
    }

    /**
     * @return canContinue
     */
    public Boolean getCanContinue() {
        return this.canContinue;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return countUnit
     */
    public String getCountUnit() {
        return this.countUnit;
    }

    /**
     * @return createdAt
     */
    public String getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return definitionId
     */
    public String getDefinitionId() {
        return this.definitionId;
    }

    /**
     * @return definitionVersion
     */
    public Integer getDefinitionVersion() {
        return this.definitionVersion;
    }

    /**
     * @return dispatchStatus
     */
    public String getDispatchStatus() {
        return this.dispatchStatus;
    }

    /**
     * @return endedAt
     */
    public String getEndedAt() {
        return this.endedAt;
    }

    /**
     * @return executionMode
     */
    public String getExecutionMode() {
        return this.executionMode;
    }

    /**
     * @return failureReason
     */
    public String getFailureReason() {
        return this.failureReason;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return progressPhase
     */
    public String getProgressPhase() {
        return this.progressPhase;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resultType
     */
    public String getResultType() {
        return this.resultType;
    }

    /**
     * @return scanNotice
     */
    public String getScanNotice() {
        return this.scanNotice;
    }

    /**
     * @return scannedCount
     */
    public Integer getScannedCount() {
        return this.scannedCount;
    }

    /**
     * @return scenario
     */
    public String getScenario() {
        return this.scenario;
    }

    /**
     * @return startedAt
     */
    public String getStartedAt() {
        return this.startedAt;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return taskKey
     */
    public String getTaskKey() {
        return this.taskKey;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    /**
     * @return triggerType
     */
    public String getTriggerType() {
        return this.triggerType;
    }

    /**
     * @return windowEnd
     */
    public String getWindowEnd() {
        return this.windowEnd;
    }

    /**
     * @return windowStart
     */
    public String getWindowStart() {
        return this.windowStart;
    }

    public static final class Builder {
        private String analysisType; 
        private String blockedReason; 
        private Boolean canContinue; 
        private String code; 
        private String countUnit; 
        private String createdAt; 
        private String definitionId; 
        private Integer definitionVersion; 
        private String dispatchStatus; 
        private String endedAt; 
        private String executionMode; 
        private String failureReason; 
        private String message; 
        private String name; 
        private String progressPhase; 
        private String requestId; 
        private String resultType; 
        private String scanNotice; 
        private Integer scannedCount; 
        private String scenario; 
        private String startedAt; 
        private String status; 
        private String taskKey; 
        private Integer totalCount; 
        private String triggerType; 
        private String windowEnd; 
        private String windowStart; 

        private Builder() {
        } 

        private Builder(GetSessionScanExecutionResponseBody model) {
            this.analysisType = model.analysisType;
            this.blockedReason = model.blockedReason;
            this.canContinue = model.canContinue;
            this.code = model.code;
            this.countUnit = model.countUnit;
            this.createdAt = model.createdAt;
            this.definitionId = model.definitionId;
            this.definitionVersion = model.definitionVersion;
            this.dispatchStatus = model.dispatchStatus;
            this.endedAt = model.endedAt;
            this.executionMode = model.executionMode;
            this.failureReason = model.failureReason;
            this.message = model.message;
            this.name = model.name;
            this.progressPhase = model.progressPhase;
            this.requestId = model.requestId;
            this.resultType = model.resultType;
            this.scanNotice = model.scanNotice;
            this.scannedCount = model.scannedCount;
            this.scenario = model.scenario;
            this.startedAt = model.startedAt;
            this.status = model.status;
            this.taskKey = model.taskKey;
            this.totalCount = model.totalCount;
            this.triggerType = model.triggerType;
            this.windowEnd = model.windowEnd;
            this.windowStart = model.windowStart;
        } 

        /**
         * <p>The analysis type. Valid values: SEMANTIC (semantic optimization) and CUSTOM_ANALYSIS (custom analysis).</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM_ANALYSIS</p>
         */
        public Builder analysisType(String analysisType) {
            this.analysisType = analysisType;
            return this;
        }

        /**
         * <p>The identifier of the reason why the operation cannot be executed. This parameter is empty if the operation can be executed.</p>
         * 
         * <strong>example:</strong>
         * <p>ANALYSIS_RESULT_NOT_READY</p>
         */
        public Builder blockedReason(String blockedReason) {
            this.blockedReason = blockedReason;
            return this;
        }

        /**
         * <p>Specifies whether the current execution allows a new round of follow-up questions. This value is always false for semantic optimization.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder canContinue(Boolean canContinue) {
            this.canContinue = canContinue;
            return this;
        }

        /**
         * <p>The business status code. A value of 200 indicates success. A backend error code such as ERR.* or InvalidParameter.* indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The count unit. Valid values: TURN (Q&amp;A turn) and CONVERSATION (conversation).</p>
         * 
         * <strong>example:</strong>
         * <p>TURN</p>
         */
        public Builder countUnit(String countUnit) {
            this.countUnit = countUnit;
            return this;
        }

        /**
         * <p>The time when the record was created. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:00:00Z</p>
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The task definition ID, which is returned by the create operation or the task list. The value is a positive integer in text format.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder definitionId(String definitionId) {
            this.definitionId = definitionId;
            return this;
        }

        /**
         * <p>The task definition version used for the current execution.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder definitionVersion(Integer definitionVersion) {
            this.definitionVersion = definitionVersion;
            return this;
        }

        /**
         * <p>The scheduling and delivery status. The status changes asynchronously after the request is accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>SUBMITTED</p>
         */
        public Builder dispatchStatus(String dispatchStatus) {
            this.dispatchStatus = dispatchStatus;
            return this;
        }

        /**
         * <p>The execution end time. The time is displayed in UTC. This parameter is empty if the execution has not ended.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:01:00Z</p>
         */
        public Builder endedAt(String endedAt) {
            this.endedAt = endedAt;
            return this;
        }

        /**
         * <p>The execution mode. Valid values: MANUAL (manual) and SCHEDULED (scheduled).</p>
         * 
         * <strong>example:</strong>
         * <p>MANUAL</p>
         */
        public Builder executionMode(String executionMode) {
            this.executionMode = executionMode;
            return this;
        }

        /**
         * <p>The public failure reason. This parameter is empty if the execution is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Analysis materials are unavailable</p>
         */
        public Builder failureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }

        /**
         * <p>The error description. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The task name. The name must be 1 to 30 characters in length after leading and trailing spaces are removed.</p>
         * 
         * <strong>example:</strong>
         * <p>Weekly feedback analysis</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The current processing phase of the scan.</p>
         * 
         * <strong>example:</strong>
         * <p>ANALYSIS</p>
         */
        public Builder progressPhase(String progressPhase) {
            this.progressPhase = progressPhase;
            return this;
        }

        /**
         * <p>The request tracking ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The artifact type. Valid values: NONE (no artifact), SEMANTIC_SUGGESTIONS (suggestions), and ANALYSIS_CONVERSATION (analysis conversation).</p>
         * 
         * <strong>example:</strong>
         * <p>ANALYSIS_CONVERSATION</p>
         */
        public Builder resultType(String resultType) {
            this.resultType = resultType;
            return this;
        }

        /**
         * <p>The description of the scan coverage and skipped records.</p>
         * 
         * <strong>example:</strong>
         * <p>Skipped 1 unassociated Q&amp;A turn</p>
         */
        public Builder scanNotice(String scanNotice) {
            this.scanNotice = scanNotice;
            return this;
        }

        /**
         * <p>The number of scanned records. For the unit, see countUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder scannedCount(Integer scannedCount) {
            this.scannedCount = scannedCount;
            return this;
        }

        /**
         * <p>The analysis scenario. Valid values: GENERAL (general analysis, default), FEEDBACK (upvote and downvote analysis), and CREDIT (actual deduction analysis).</p>
         * 
         * <strong>example:</strong>
         * <p>FEEDBACK</p>
         */
        public Builder scenario(String scenario) {
            this.scenario = scenario;
            return this;
        }

        /**
         * <p>The actual start time. The time is displayed in UTC. This parameter is empty if the execution has not started.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:00:01Z</p>
         */
        public Builder startedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }

        /**
         * <p>The scan status. Valid values: QUEUED (queued), RUNNING (running), SUCCESS (successful), FAILED (failed), and CANCELLED (canceled).</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The execution ID of a scan, which is returned by the run operation or the execution record list.</p>
         * 
         * <strong>example:</strong>
         * <p>SCAN-20261214-0123456789ab</p>
         */
        public Builder taskKey(String taskKey) {
            this.taskKey = taskKey;
            return this;
        }

        /**
         * <p>The target number of records for the current scan. This parameter is empty if the number is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * <p>The trigger source of the current execution.</p>
         * 
         * <strong>example:</strong>
         * <p>MANUAL_START</p>
         */
        public Builder triggerType(String triggerType) {
            this.triggerType = triggerType;
            return this;
        }

        /**
         * <p>The end time of the current scan window, exclusive. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-13T00:00:00Z</p>
         */
        public Builder windowEnd(String windowEnd) {
            this.windowEnd = windowEnd;
            return this;
        }

        /**
         * <p>The start time of the current scan window, inclusive. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-12T00:00:00Z</p>
         */
        public Builder windowStart(String windowStart) {
            this.windowStart = windowStart;
            return this;
        }

        public GetSessionScanExecutionResponseBody build() {
            return new GetSessionScanExecutionResponseBody(this);
        } 

    } 

}
