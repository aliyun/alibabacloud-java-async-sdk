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
 * {@link ListSessionScanExecutionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListSessionScanExecutionsResponseBody</p>
 */
public class ListSessionScanExecutionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("total")
    private Integer total;

    private ListSessionScanExecutionsResponseBody(Builder builder) {
        this.code = builder.code;
        this.items = builder.items;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSessionScanExecutionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String code; 
        private java.util.List<Items> items; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(ListSessionScanExecutionsResponseBody model) {
            this.code = model.code;
            this.items = model.items;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.total = model.total;
        } 

        /**
         * <p>The business status code. A value of 200 indicates success. If the request fails, a backend error code such as ERR.* or InvalidParameter.* is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The list of execution records.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;taskKey&quot;:&quot;SCAN-20261214-0123456789ab&quot;,&quot;name&quot;:&quot;Weekly feedback analysis&quot;,&quot;analysisType&quot;:&quot;CUSTOM_ANALYSIS&quot;,&quot;scenario&quot;:&quot;FEEDBACK&quot;,&quot;status&quot;:&quot;SUCCESS&quot;}]</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The error message. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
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
         * <p>The total number of records that are visible based on the current permissions and filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public ListSessionScanExecutionsResponseBody build() {
            return new ListSessionScanExecutionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSessionScanExecutionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSessionScanExecutionsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("analysisType")
        private String analysisType;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("definitionId")
        private String definitionId;

        @com.aliyun.core.annotation.NameInMap("dispatchStatus")
        private String dispatchStatus;

        @com.aliyun.core.annotation.NameInMap("endedAt")
        private String endedAt;

        @com.aliyun.core.annotation.NameInMap("executionMode")
        private String executionMode;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("scenario")
        private String scenario;

        @com.aliyun.core.annotation.NameInMap("startedAt")
        private String startedAt;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("taskKey")
        private String taskKey;

        @com.aliyun.core.annotation.NameInMap("triggerType")
        private String triggerType;

        @com.aliyun.core.annotation.NameInMap("windowEnd")
        private String windowEnd;

        @com.aliyun.core.annotation.NameInMap("windowStart")
        private String windowStart;

        private Items(Builder builder) {
            this.analysisType = builder.analysisType;
            this.createdAt = builder.createdAt;
            this.definitionId = builder.definitionId;
            this.dispatchStatus = builder.dispatchStatus;
            this.endedAt = builder.endedAt;
            this.executionMode = builder.executionMode;
            this.name = builder.name;
            this.scenario = builder.scenario;
            this.startedAt = builder.startedAt;
            this.status = builder.status;
            this.taskKey = builder.taskKey;
            this.triggerType = builder.triggerType;
            this.windowEnd = builder.windowEnd;
            this.windowStart = builder.windowStart;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return analysisType
         */
        public String getAnalysisType() {
            return this.analysisType;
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
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String createdAt; 
            private String definitionId; 
            private String dispatchStatus; 
            private String endedAt; 
            private String executionMode; 
            private String name; 
            private String scenario; 
            private String startedAt; 
            private String status; 
            private String taskKey; 
            private String triggerType; 
            private String windowEnd; 
            private String windowStart; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.analysisType = model.analysisType;
                this.createdAt = model.createdAt;
                this.definitionId = model.definitionId;
                this.dispatchStatus = model.dispatchStatus;
                this.endedAt = model.endedAt;
                this.executionMode = model.executionMode;
                this.name = model.name;
                this.scenario = model.scenario;
                this.startedAt = model.startedAt;
                this.status = model.status;
                this.taskKey = model.taskKey;
                this.triggerType = model.triggerType;
                this.windowEnd = model.windowEnd;
                this.windowStart = model.windowStart;
            } 

            /**
             * <p>The analysis type. Valid values: SEMANTIC for semantic optimization, and CUSTOM_ANALYSIS for custom analysis.</p>
             * 
             * <strong>example:</strong>
             * <p>CUSTOM_ANALYSIS</p>
             */
            public Builder analysisType(String analysisType) {
                this.analysisType = analysisType;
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
             * <p>The task definition ID, which is returned by the create operation or the task list. The value is a string representing a positive integer.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder definitionId(String definitionId) {
                this.definitionId = definitionId;
                return this;
            }

            /**
             * <p>The scheduling and delivery status. This status changes asynchronously after the task is accepted.</p>
             * 
             * <strong>example:</strong>
             * <p>SUBMITTED</p>
             */
            public Builder dispatchStatus(String dispatchStatus) {
                this.dispatchStatus = dispatchStatus;
                return this;
            }

            /**
             * <p>The execution end time. The time is displayed in UTC. This parameter is empty if the task has not ended.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-14T01:01:00Z</p>
             */
            public Builder endedAt(String endedAt) {
                this.endedAt = endedAt;
                return this;
            }

            /**
             * <p>The execution mode. Valid values: MANUAL for manual execution, and SCHEDULED for scheduled execution.</p>
             * 
             * <strong>example:</strong>
             * <p>MANUAL</p>
             */
            public Builder executionMode(String executionMode) {
                this.executionMode = executionMode;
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
             * <p>The analysis scenario. Valid values: GENERAL for general analysis (default), FEEDBACK for like and dislike analysis, and CREDIT for actual deduction analysis.</p>
             * 
             * <strong>example:</strong>
             * <p>FEEDBACK</p>
             */
            public Builder scenario(String scenario) {
                this.scenario = scenario;
                return this;
            }

            /**
             * <p>The actual start time. The time is displayed in UTC. This parameter is empty if the task has not started.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-14T01:00:01Z</p>
             */
            public Builder startedAt(String startedAt) {
                this.startedAt = startedAt;
                return this;
            }

            /**
             * <p>The scan status. Valid values: QUEUED for queued, RUNNING for running, SUCCESS for successful, FAILED for failed, and CANCELLED for canceled.</p>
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

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
