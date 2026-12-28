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
 * {@link ListRcaTasksResponseBody} extends {@link TeaModel}
 *
 * <p>ListRcaTasksResponseBody</p>
 */
public class ListRcaTasksResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("taskList")
    private java.util.List<TaskList> taskList;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListRcaTasksResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.taskList = builder.taskList;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListRcaTasksResponseBody create() {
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
     * @return taskList
     */
    public java.util.List<TaskList> getTaskList() {
        return this.taskList;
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
        private java.util.List<TaskList> taskList; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListRcaTasksResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.taskList = model.taskList;
            this.total = model.total;
        } 

        /**
         * <p>The maxResults Settings value returned for the current paged query when paging is used. If you query a single node by taskId, 1 is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination cursor for the next page. If a value is returned, pass it as the nextToken parameter in the next request.</p>
         * 
         * <strong>example:</strong>
         * <p>cmNhLXBhZ2UtMi1zYW1wbGU=</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>3FA85F64-5717-4562-B3FC-2C963F66AFA6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of root cause analysis tasks returned in the current query. Each element represents a task.</p>
         */
        public Builder taskList(java.util.List<TaskList> taskList) {
            this.taskList = taskList;
            return this;
        }

        /**
         * <p>The total number of tasks that meet the query conditions. If you query a task by taskId and the task is found, the value 1 is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListRcaTasksResponseBody build() {
            return new ListRcaTasksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListRcaTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListRcaTasksResponseBody</p>
     */
    public static class TaskList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("alertId")
        private String alertId;

        @com.aliyun.core.annotation.NameInMap("analysisResult")
        private String analysisResult;

        @com.aliyun.core.annotation.NameInMap("digitalEmployeeName")
        private String digitalEmployeeName;

        @com.aliyun.core.annotation.NameInMap("errorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("incidentUuid")
        private String incidentUuid;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("taskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("threadId")
        private String threadId;

        @com.aliyun.core.annotation.NameInMap("time")
        private Long time;

        @com.aliyun.core.annotation.NameInMap("triggerSource")
        private String triggerSource;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private TaskList(Builder builder) {
            this.alertId = builder.alertId;
            this.analysisResult = builder.analysisResult;
            this.digitalEmployeeName = builder.digitalEmployeeName;
            this.errorMessage = builder.errorMessage;
            this.incidentUuid = builder.incidentUuid;
            this.regionId = builder.regionId;
            this.status = builder.status;
            this.taskId = builder.taskId;
            this.threadId = builder.threadId;
            this.time = builder.time;
            this.triggerSource = builder.triggerSource;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TaskList create() {
            return builder().build();
        }

        /**
         * @return alertId
         */
        public String getAlertId() {
            return this.alertId;
        }

        /**
         * @return analysisResult
         */
        public String getAnalysisResult() {
            return this.analysisResult;
        }

        /**
         * @return digitalEmployeeName
         */
        public String getDigitalEmployeeName() {
            return this.digitalEmployeeName;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return incidentUuid
         */
        public String getIncidentUuid() {
            return this.incidentUuid;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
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
         * @return time
         */
        public Long getTime() {
            return this.time;
        }

        /**
         * @return triggerSource
         */
        public String getTriggerSource() {
            return this.triggerSource;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private String alertId; 
            private String analysisResult; 
            private String digitalEmployeeName; 
            private String errorMessage; 
            private String incidentUuid; 
            private String regionId; 
            private String status; 
            private String taskId; 
            private String threadId; 
            private Long time; 
            private String triggerSource; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(TaskList model) {
                this.alertId = model.alertId;
                this.analysisResult = model.analysisResult;
                this.digitalEmployeeName = model.digitalEmployeeName;
                this.errorMessage = model.errorMessage;
                this.incidentUuid = model.incidentUuid;
                this.regionId = model.regionId;
                this.status = model.status;
                this.taskId = model.taskId;
                this.threadId = model.threadId;
                this.time = model.time;
                this.triggerSource = model.triggerSource;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The alert identifier associated with the task that is directly triggered by an alert. The format is alert rule ID:alert flow ID. This field is empty in incident scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>71f046c8-5e2b-4d93-8a1c-c457957a8f0c:6a9c1ce2d8f54a83b073e9d44f</p>
             */
            public Builder alertId(String alertId) {
                this.alertId = alertId;
                return this;
            }

            /**
             * <p>The summary of the root cause analysis results, returned as a JSON string. The hasDiagnosisReport field indicates whether a diagnostic report is included. The notificationContent field is returned when text is available, and the content is the diagnostic report or analysis text.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;version&quot;:1,&quot;hasDiagnosisReport&quot;:false,&quot;notificationContent&quot;:&quot;Alert context check completed.&quot;}</p>
             */
            public Builder analysisResult(String analysisResult) {
                this.analysisResult = analysisResult;
                return this;
            }

            /**
             * <p>The name of the digital employee that executes the root cause analysis task.</p>
             * 
             * <strong>example:</strong>
             * <p>apsara-ops</p>
             */
            public Builder digitalEmployeeName(String digitalEmployeeName) {
                this.digitalEmployeeName = digitalEmployeeName;
                return this;
            }

            /**
             * <p>The error message recorded when the root cause analysis task fails.</p>
             * 
             * <strong>example:</strong>
             * <p>RCA analysis timed out: The task ran for 21 minutes, exceeding the maximum duration of 20 minutes. Try analyzing again</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The incident identifier associated with the task. For tasks directly triggered by alerts, the associated identifier is in the format of alert-<alert rule ID>:<alert flow ID>.</p>
             * 
             * <strong>example:</strong>
             * <p>alert-71f046c8-5e2b-4d93-8a1c-c457957a8f0c:6a9c1ce2d8f54a83b073e9d44f</p>
             */
            public Builder incidentUuid(String incidentUuid) {
                this.incidentUuid = incidentUuid;
                return this;
            }

            /**
             * <p>The region ID of the root cause analysis task.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The status of the root cause analysis task. Valid values:</p>
             * <ul>
             * <li>pending: The task is pending.</li>
             * <li>analyzing: The task is being analyzed.</li>
             * <li>completed: The task is completed.</li>
             * <li>failed: The task failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>failed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the root cause analysis task. You can use this value as the taskId request parameter to query the task.</p>
             * 
             * <strong>example:</strong>
             * <p>8c61dd4f-3a27-4d54-b2a7-329b33d2617c</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The ID of the session used by the digital employee to perform root cause analysis.</p>
             * 
             * <strong>example:</strong>
             * <p>thread-ab12cd-e3f45a6b7c8d9</p>
             */
            public Builder threadId(String threadId) {
                this.threadId = threadId;
                return this;
            }

            /**
             * <p>The time when the task was created. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1797559200000</p>
             */
            public Builder time(Long time) {
                this.time = time;
                return this;
            }

            /**
             * <p>The trigger method of the task. Valid values:</p>
             * <ul>
             * <li>manual: The task is manually triggered.</li>
             * <li>auto: The task is automatically triggered.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>auto</p>
             */
            public Builder triggerSource(String triggerSource) {
                this.triggerSource = triggerSource;
                return this;
            }

            /**
             * <p>The name of the workspace to which the root cause analysis task belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>test-workspace</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public TaskList build() {
                return new TaskList(this);
            } 

        } 

    }
}
