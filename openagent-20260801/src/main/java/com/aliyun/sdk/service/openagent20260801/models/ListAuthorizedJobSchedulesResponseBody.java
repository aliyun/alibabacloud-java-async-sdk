// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.openagent20260801.models;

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
 * {@link ListAuthorizedJobSchedulesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAuthorizedJobSchedulesResponseBody</p>
 */
public class ListAuthorizedJobSchedulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private ListAuthorizedJobSchedulesResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAuthorizedJobSchedulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListAuthorizedJobSchedulesResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The paginated list of scheduled tasks for which you have artifact viewing permissions.</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The business error code. This field is not returned when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParameter</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The HTTP status code. This field is not returned when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message. This field is not returned when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>The request parameters are invalid</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID, which is used to locate and troubleshoot issues.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. A value of true indicates success.</p>
         * <p>This parameter is required.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListAuthorizedJobSchedulesResponseBody build() {
            return new ListAuthorizedJobSchedulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAuthorizedJobSchedulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAuthorizedJobSchedulesResponseBody</p>
     */
    public static class JobSchedules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("jobScheduleId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String jobScheduleId;

        @com.aliyun.core.annotation.NameInMap("jobScheduleName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String jobScheduleName;

        @com.aliyun.core.annotation.NameInMap("scheduleExpression")
        @com.aliyun.core.annotation.Validation(required = true)
        private String scheduleExpression;

        @com.aliyun.core.annotation.NameInMap("scheduleType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String scheduleType;

        @com.aliyun.core.annotation.NameInMap("startTime")
        @com.aliyun.core.annotation.Validation(required = true)
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        private JobSchedules(Builder builder) {
            this.jobScheduleId = builder.jobScheduleId;
            this.jobScheduleName = builder.jobScheduleName;
            this.scheduleExpression = builder.scheduleExpression;
            this.scheduleType = builder.scheduleType;
            this.startTime = builder.startTime;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JobSchedules create() {
            return builder().build();
        }

        /**
         * @return jobScheduleId
         */
        public String getJobScheduleId() {
            return this.jobScheduleId;
        }

        /**
         * @return jobScheduleName
         */
        public String getJobScheduleName() {
            return this.jobScheduleName;
        }

        /**
         * @return scheduleExpression
         */
        public String getScheduleExpression() {
            return this.scheduleExpression;
        }

        /**
         * @return scheduleType
         */
        public String getScheduleType() {
            return this.scheduleType;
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

        public static final class Builder {
            private String jobScheduleId; 
            private String jobScheduleName; 
            private String scheduleExpression; 
            private String scheduleType; 
            private String startTime; 
            private String status; 

            private Builder() {
            } 

            private Builder(JobSchedules model) {
                this.jobScheduleId = model.jobScheduleId;
                this.jobScheduleName = model.jobScheduleName;
                this.scheduleExpression = model.scheduleExpression;
                this.scheduleType = model.scheduleType;
                this.startTime = model.startTime;
                this.status = model.status;
            } 

            /**
             * <p>The ID of the scheduled task. You can pass this ID to ListJobScheduleArtifacts to query the list of artifacts under this task.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>st_0123456789abcdef0123456789abcdef</p>
             */
            public Builder jobScheduleId(String jobScheduleId) {
                this.jobScheduleId = jobScheduleId;
                return this;
            }

            /**
             * <p>The current name of the scheduled task.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Daily cloud resource inspection</p>
             */
            public Builder jobScheduleName(String jobScheduleName) {
                this.jobScheduleName = jobScheduleName;
                return this;
            }

            /**
             * <p>The current scheduling expression of the scheduled task, such as a Cron expression, rate(...), or at(...).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>0 0 9 * * ?</p>
             */
            public Builder scheduleExpression(String scheduleExpression) {
                this.scheduleExpression = scheduleExpression;
                return this;
            }

            /**
             * <p>The scheduling type. Valid values: CRON (Cron expression scheduling), RATE (fixed-interval scheduling), and AT (one-time trigger scheduling).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>CRON</p>
             */
            public Builder scheduleType(String scheduleType) {
                this.scheduleType = scheduleType;
                return this;
            }

            /**
             * <p>The start time when the schedule takes effect, in ISO 8601 format with a time zone. If no start time is configured, null is returned.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01T09:00:00+08:00</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The enablement status of the scheduled task. Valid values:</p>
             * <ul>
             * <li>Enabled: The task is enabled.</li>
             * <li>Disabled: The task is disabled.
             * Enabled and disabled tasks are returned as long as they have valid artifacts.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public JobSchedules build() {
                return new JobSchedules(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAuthorizedJobSchedulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAuthorizedJobSchedulesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("jobSchedules")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<JobSchedules> jobSchedules;

        @com.aliyun.core.annotation.NameInMap("maxResults")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("nextToken")
        @com.aliyun.core.annotation.Validation(required = true)
        private String nextToken;

        private Data(Builder builder) {
            this.jobSchedules = builder.jobSchedules;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return jobSchedules
         */
        public java.util.List<JobSchedules> getJobSchedules() {
            return this.jobSchedules;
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

        public static final class Builder {
            private java.util.List<JobSchedules> jobSchedules; 
            private Integer maxResults; 
            private String nextToken; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.jobSchedules = model.jobSchedules;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
            } 

            /**
             * <p>The list of scheduled tasks for which you have artifact viewing permissions and that have valid artifacts.</p>
             * <p>This parameter is required.</p>
             */
            public Builder jobSchedules(java.util.List<JobSchedules> jobSchedules) {
                this.jobSchedules = jobSchedules;
                return this;
            }

            /**
             * <p>The maximum number of entries per page that takes effect for this query.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>The pagination cursor for the next page. If the last page is reached or the result is empty, null is returned.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>eyJ2IjoyLCJpZCI6MTIzNDV9</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
