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
 * {@link CreateSessionScanTaskResponseBody} extends {@link TeaModel}
 *
 * <p>CreateSessionScanTaskResponseBody</p>
 */
public class CreateSessionScanTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("blockedReason")
    private String blockedReason;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("definitionId")
    private String definitionId;

    @com.aliyun.core.annotation.NameInMap("execution")
    private Execution execution;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("nextRunAt")
    private String nextRunAt;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("scheduleEnabled")
    private Boolean scheduleEnabled;

    @com.aliyun.core.annotation.NameInMap("version")
    private Integer version;

    private CreateSessionScanTaskResponseBody(Builder builder) {
        this.blockedReason = builder.blockedReason;
        this.code = builder.code;
        this.definitionId = builder.definitionId;
        this.execution = builder.execution;
        this.message = builder.message;
        this.nextRunAt = builder.nextRunAt;
        this.requestId = builder.requestId;
        this.scheduleEnabled = builder.scheduleEnabled;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionScanTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return blockedReason
     */
    public String getBlockedReason() {
        return this.blockedReason;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return definitionId
     */
    public String getDefinitionId() {
        return this.definitionId;
    }

    /**
     * @return execution
     */
    public Execution getExecution() {
        return this.execution;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return nextRunAt
     */
    public String getNextRunAt() {
        return this.nextRunAt;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return scheduleEnabled
     */
    public Boolean getScheduleEnabled() {
        return this.scheduleEnabled;
    }

    /**
     * @return version
     */
    public Integer getVersion() {
        return this.version;
    }

    public static final class Builder {
        private String blockedReason; 
        private String code; 
        private String definitionId; 
        private Execution execution; 
        private String message; 
        private String nextRunAt; 
        private String requestId; 
        private Boolean scheduleEnabled; 
        private Integer version; 

        private Builder() {
        } 

        private Builder(CreateSessionScanTaskResponseBody model) {
            this.blockedReason = model.blockedReason;
            this.code = model.code;
            this.definitionId = model.definitionId;
            this.execution = model.execution;
            this.message = model.message;
            this.nextRunAt = model.nextRunAt;
            this.requestId = model.requestId;
            this.scheduleEnabled = model.scheduleEnabled;
            this.version = model.version;
        } 

        /**
         * <p>The identifier of the reason why the current operation cannot be performed. This field is empty when the operation is allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>ANALYSIS_RESULT_NOT_READY</p>
         */
        public Builder blockedReason(String blockedReason) {
            this.blockedReason = blockedReason;
            return this;
        }

        /**
         * <p>The business status code. A value of 200 indicates success. A failure returns a backend error code, such as ERR.* or InvalidParameter.*.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The task definition ID. This ID is returned by the create or list tasks operation and is a positive integer in string format.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder definitionId(String definitionId) {
            this.definitionId = definitionId;
            return this;
        }

        /**
         * <p>The initial execution information returned when the task is created and run immediately.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;taskKey&quot;:&quot;SCAN-20261214-0123456789ab&quot;,&quot;status&quot;:&quot;SUCCESS&quot;,&quot;dispatchStatus&quot;:&quot;SUBMITTED&quot;}</p>
         */
        public Builder execution(Execution execution) {
            this.execution = execution;
            return this;
        }

        /**
         * <p>The error description. This field is empty when the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The next scheduled execution time in UTC. This field is empty when the schedule is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-21T01:00:00Z</p>
         */
        public Builder nextRunAt(String nextRunAt) {
            this.nextRunAt = nextRunAt;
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
         * <p>Indicates whether the schedule is enabled. Scheduled executions are not triggered when the schedule is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder scheduleEnabled(Boolean scheduleEnabled) {
            this.scheduleEnabled = scheduleEnabled;
            return this;
        }

        /**
         * <p>The current task version. Pass the version number returned by the most recent query when you update the task.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder version(Integer version) {
            this.version = version;
            return this;
        }

        public CreateSessionScanTaskResponseBody build() {
            return new CreateSessionScanTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateSessionScanTaskResponseBody} extends {@link TeaModel}
     *
     * <p>CreateSessionScanTaskResponseBody</p>
     */
    public static class Execution extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dispatchStatus")
        private String dispatchStatus;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("taskKey")
        private String taskKey;

        private Execution(Builder builder) {
            this.dispatchStatus = builder.dispatchStatus;
            this.status = builder.status;
            this.taskKey = builder.taskKey;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Execution create() {
            return builder().build();
        }

        /**
         * @return dispatchStatus
         */
        public String getDispatchStatus() {
            return this.dispatchStatus;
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

        public static final class Builder {
            private String dispatchStatus; 
            private String status; 
            private String taskKey; 

            private Builder() {
            } 

            private Builder(Execution model) {
                this.dispatchStatus = model.dispatchStatus;
                this.status = model.status;
                this.taskKey = model.taskKey;
            } 

            /**
             * <p>The scheduling and delivery status. This status changes asynchronously after the request is accepted.</p>
             * 
             * <strong>example:</strong>
             * <p>SUBMITTED</p>
             */
            public Builder dispatchStatus(String dispatchStatus) {
                this.dispatchStatus = dispatchStatus;
                return this;
            }

            /**
             * <p>The scan status. Valid values:</p>
             * <ul>
             * <li>QUEUED: The scan is queued.</li>
             * <li>RUNNING: The scan is running.</li>
             * <li>SUCCESS: The scan is successful.</li>
             * <li>FAILED: The scan failed.</li>
             * <li>CANCELLED: The scan is canceled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The execution ID of a scan. This ID is returned by the run operation or the execution record list.</p>
             * 
             * <strong>example:</strong>
             * <p>SCAN-20261214-0123456789ab</p>
             */
            public Builder taskKey(String taskKey) {
                this.taskKey = taskKey;
                return this;
            }

            public Execution build() {
                return new Execution(this);
            } 

        } 

    }
}
