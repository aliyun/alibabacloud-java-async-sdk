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
 * {@link ListTasksResponseBody} extends {@link TeaModel}
 *
 * <p>ListTasksResponseBody</p>
 */
public class ListTasksResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("statusCounts")
    private StatusCounts statusCounts;

    @com.aliyun.core.annotation.NameInMap("tasks")
    private java.util.List<Tasks> tasks;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListTasksResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.statusCounts = builder.statusCounts;
        this.tasks = builder.tasks;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTasksResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return statusCounts
     */
    public StatusCounts getStatusCounts() {
        return this.statusCounts;
    }

    /**
     * @return tasks
     */
    public java.util.List<Tasks> getTasks() {
        return this.tasks;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private StatusCounts statusCounts; 
        private java.util.List<Tasks> tasks; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListTasksResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.statusCounts = model.statusCounts;
            this.tasks = model.tasks;
            this.total = model.total;
        } 

        /**
         * <p>The maximum number of tasks returned per page in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. An empty string indicates that no more pages are available. To query the next page, pass this value as is to the nextToken parameter in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>cmF3LW90cy1uZXh0LXRva2Vu</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the API request, which is used to locate the request.</p>
         * 
         * <strong>example:</strong>
         * <p>test-request-id</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The number of tasks that match the filter conditions, counted by status, covering all pages of the matched results.</p>
         */
        public Builder statusCounts(StatusCounts statusCounts) {
            this.statusCounts = statusCounts;
            return this;
        }

        /**
         * <p>The list of execution tasks on the current page, sorted by trigger time in descending order.</p>
         */
        public Builder tasks(java.util.List<Tasks> tasks) {
            this.tasks = tasks;
            return this;
        }

        /**
         * <p>The total number of tasks that meet the filter conditions, covering all pages of the matched results.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListTasksResponseBody build() {
            return new ListTasksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListTasksResponseBody</p>
     */
    public static class StatusCounts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cancelled")
        private Long cancelled;

        @com.aliyun.core.annotation.NameInMap("completed")
        private Long completed;

        @com.aliyun.core.annotation.NameInMap("failed")
        private Long failed;

        @com.aliyun.core.annotation.NameInMap("ready")
        private Long ready;

        @com.aliyun.core.annotation.NameInMap("running")
        private Long running;

        @com.aliyun.core.annotation.NameInMap("suspended")
        private Long suspended;

        @com.aliyun.core.annotation.NameInMap("timeout")
        private Long timeout;

        private StatusCounts(Builder builder) {
            this.cancelled = builder.cancelled;
            this.completed = builder.completed;
            this.failed = builder.failed;
            this.ready = builder.ready;
            this.running = builder.running;
            this.suspended = builder.suspended;
            this.timeout = builder.timeout;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StatusCounts create() {
            return builder().build();
        }

        /**
         * @return cancelled
         */
        public Long getCancelled() {
            return this.cancelled;
        }

        /**
         * @return completed
         */
        public Long getCompleted() {
            return this.completed;
        }

        /**
         * @return failed
         */
        public Long getFailed() {
            return this.failed;
        }

        /**
         * @return ready
         */
        public Long getReady() {
            return this.ready;
        }

        /**
         * @return running
         */
        public Long getRunning() {
            return this.running;
        }

        /**
         * @return suspended
         */
        public Long getSuspended() {
            return this.suspended;
        }

        /**
         * @return timeout
         */
        public Long getTimeout() {
            return this.timeout;
        }

        public static final class Builder {
            private Long cancelled; 
            private Long completed; 
            private Long failed; 
            private Long ready; 
            private Long running; 
            private Long suspended; 
            private Long timeout; 

            private Builder() {
            } 

            private Builder(StatusCounts model) {
                this.cancelled = model.cancelled;
                this.completed = model.completed;
                this.failed = model.failed;
                this.ready = model.ready;
                this.running = model.running;
                this.suspended = model.suspended;
                this.timeout = model.timeout;
            } 

            /**
             * <p>The number of tasks that match the filter conditions and are in the cancelled status.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder cancelled(Long cancelled) {
                this.cancelled = cancelled;
                return this;
            }

            /**
             * <p>The number of tasks that match the filter conditions and are in the completed status.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder completed(Long completed) {
                this.completed = completed;
                return this;
            }

            /**
             * <p>The number of tasks that match the filter conditions and are in the failed status.</p>
             * 
             * <strong>example:</strong>
             * <p>25</p>
             */
            public Builder failed(Long failed) {
                this.failed = failed;
                return this;
            }

            /**
             * <p>The number of tasks that match the filter conditions and are in the ready status.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder ready(Long ready) {
                this.ready = ready;
                return this;
            }

            /**
             * <p>The number of tasks that match the filter conditions and are in the running status.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder running(Long running) {
                this.running = running;
                return this;
            }

            /**
             * <p>The number of tasks that match the filter conditions and are in the suspended status.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder suspended(Long suspended) {
                this.suspended = suspended;
                return this;
            }

            /**
             * <p>The number of tasks that match the filter conditions and are in the timeout status.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder timeout(Long timeout) {
                this.timeout = timeout;
                return this;
            }

            public StatusCounts build() {
                return new StatusCounts(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListTasksResponseBody</p>
     */
    public static class Tasks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("artifacts")
        private String artifacts;

        @com.aliyun.core.annotation.NameInMap("blueprintId")
        private String blueprintId;

        @com.aliyun.core.annotation.NameInMap("blueprintType")
        private String blueprintType;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("errorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("missionName")
        private String missionName;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("taskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("threadId")
        private String threadId;

        @com.aliyun.core.annotation.NameInMap("title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("triggerTime")
        private String triggerTime;

        private Tasks(Builder builder) {
            this.artifacts = builder.artifacts;
            this.blueprintId = builder.blueprintId;
            this.blueprintType = builder.blueprintType;
            this.endTime = builder.endTime;
            this.errorMessage = builder.errorMessage;
            this.missionName = builder.missionName;
            this.region = builder.region;
            this.startTime = builder.startTime;
            this.status = builder.status;
            this.taskId = builder.taskId;
            this.threadId = builder.threadId;
            this.title = builder.title;
            this.triggerTime = builder.triggerTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tasks create() {
            return builder().build();
        }

        /**
         * @return artifacts
         */
        public String getArtifacts() {
            return this.artifacts;
        }

        /**
         * @return blueprintId
         */
        public String getBlueprintId() {
            return this.blueprintId;
        }

        /**
         * @return blueprintType
         */
        public String getBlueprintType() {
            return this.blueprintType;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return missionName
         */
        public String getMissionName() {
            return this.missionName;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return threadId
         */
        public String getThreadId() {
            return this.threadId;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        /**
         * @return triggerTime
         */
        public String getTriggerTime() {
            return this.triggerTime;
        }

        public static final class Builder {
            private String artifacts; 
            private String blueprintId; 
            private String blueprintType; 
            private String endTime; 
            private String errorMessage; 
            private String missionName; 
            private String region; 
            private String startTime; 
            private String status; 
            private String taskId; 
            private String threadId; 
            private String title; 
            private String triggerTime; 

            private Builder() {
            } 

            private Builder(Tasks model) {
                this.artifacts = model.artifacts;
                this.blueprintId = model.blueprintId;
                this.blueprintType = model.blueprintType;
                this.endTime = model.endTime;
                this.errorMessage = model.errorMessage;
                this.missionName = model.missionName;
                this.region = model.region;
                this.startTime = model.startTime;
                this.status = model.status;
                this.taskId = model.taskId;
                this.threadId = model.threadId;
                this.title = model.title;
                this.triggerTime = model.triggerTime;
            } 

            /**
             * <p>The artifact information of the task, returned as a string.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder artifacts(String artifacts) {
                this.artifacts = artifacts;
                return this;
            }

            /**
             * <p>The ID of the blueprint corresponding to the task.</p>
             * 
             * <strong>example:</strong>
             * <p>ca</p>
             */
            public Builder blueprintId(String blueprintId) {
                this.blueprintId = blueprintId;
                return this;
            }

            /**
             * <p>The type of the blueprint corresponding to the task. Valid values: <code>cron</code> (Cron scheduling), <code>calendar</code> (calendar scheduling), and <code>event</code> (event triggering).</p>
             * 
             * <strong>example:</strong>
             * <p>calendar</p>
             */
            public Builder blueprintType(String blueprintType) {
                this.blueprintType = blueprintType;
                return this;
            }

            /**
             * <p>The time when the task finished execution, in ISO 8601 format.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-20T01:02:10Z</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The execution error message of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>Task execution failed</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The name of the mission to which the task belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>test-mission</p>
             */
            public Builder missionName(String missionName) {
                this.missionName = missionName;
                return this;
            }

            /**
             * <p>The region ID in the task record.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The time when the task started execution, in ISO 8601 format.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-20T01:00:05Z</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The current status of the task. Common values include <code>ready</code> (pending), <code>running</code> (running), <code>completed</code> (completed), <code>failed</code> (failed), <code>cancelled</code> (cancelled), <code>timeout</code> (timed out), and <code>suspended</code> (suspended).</p>
             * 
             * <strong>example:</strong>
             * <p>failed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the execution task, which is used to identify the task.</p>
             * 
             * <strong>example:</strong>
             * <p>q7_3m18p04b62957nr3180d462hcv9k</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The ID of the session associated with the task.</p>
             * 
             * <strong>example:</strong>
             * <p>thread-t951g0-2lh8stq6</p>
             */
            public Builder threadId(String threadId) {
                this.threadId = threadId;
                return this;
            }

            /**
             * <p>The title of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>Daily health check</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The time when the task was triggered, returned in ISO 8601 format in UTC.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-20T01:00:00Z</p>
             */
            public Builder triggerTime(String triggerTime) {
                this.triggerTime = triggerTime;
                return this;
            }

            public Tasks build() {
                return new Tasks(this);
            } 

        } 

    }
}
