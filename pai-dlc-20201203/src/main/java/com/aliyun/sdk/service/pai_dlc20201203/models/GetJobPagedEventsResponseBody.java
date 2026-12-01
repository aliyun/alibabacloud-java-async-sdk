// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link GetJobPagedEventsResponseBody} extends {@link TeaModel}
 *
 * <p>GetJobPagedEventsResponseBody</p>
 */
public class GetJobPagedEventsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.NameInMap("Events")
    private java.util.List<EventInfo> events;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("LatestEventOffest")
    private Integer latestEventOffest;

    @com.aliyun.core.annotation.NameInMap("MaxLines")
    private Integer maxLines;

    @com.aliyun.core.annotation.NameInMap("Pods")
    private java.util.List<String> pods;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Reverse")
    private Boolean reverse;

    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.NameInMap("TotalEventsCount")
    private Integer totalEventsCount;

    private GetJobPagedEventsResponseBody(Builder builder) {
        this.endTime = builder.endTime;
        this.events = builder.events;
        this.jobId = builder.jobId;
        this.latestEventOffest = builder.latestEventOffest;
        this.maxLines = builder.maxLines;
        this.pods = builder.pods;
        this.requestId = builder.requestId;
        this.reverse = builder.reverse;
        this.startTime = builder.startTime;
        this.totalEventsCount = builder.totalEventsCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobPagedEventsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return events
     */
    public java.util.List<EventInfo> getEvents() {
        return this.events;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return latestEventOffest
     */
    public Integer getLatestEventOffest() {
        return this.latestEventOffest;
    }

    /**
     * @return maxLines
     */
    public Integer getMaxLines() {
        return this.maxLines;
    }

    /**
     * @return pods
     */
    public java.util.List<String> getPods() {
        return this.pods;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return reverse
     */
    public Boolean getReverse() {
        return this.reverse;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return totalEventsCount
     */
    public Integer getTotalEventsCount() {
        return this.totalEventsCount;
    }

    public static final class Builder {
        private String endTime; 
        private java.util.List<EventInfo> events; 
        private String jobId; 
        private Integer latestEventOffest; 
        private Integer maxLines; 
        private java.util.List<String> pods; 
        private String requestId; 
        private Boolean reverse; 
        private String startTime; 
        private Integer totalEventsCount; 

        private Builder() {
        } 

        private Builder(GetJobPagedEventsResponseBody model) {
            this.endTime = model.endTime;
            this.events = model.events;
            this.jobId = model.jobId;
            this.latestEventOffest = model.latestEventOffest;
            this.maxLines = model.maxLines;
            this.pods = model.pods;
            this.requestId = model.requestId;
            this.reverse = model.reverse;
            this.startTime = model.startTime;
            this.totalEventsCount = model.totalEventsCount;
        } 

        /**
         * <p>The end time of the current event query. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-11-08T18:00:00Z</p>
         */
        public Builder endTime(String endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The task events returned in the current query.</p>
         */
        public Builder events(java.util.List<EventInfo> events) {
            this.events = events;
            return this;
        }

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dlcxxxxxx</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The offset of the last event in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>109</p>
         */
        public Builder latestEventOffest(Integer latestEventOffest) {
            this.latestEventOffest = latestEventOffest;
            return this;
        }

        /**
         * <p>The number of events returned in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxLines(Integer maxLines) {
            this.maxLines = maxLines;
            return this;
        }

        /**
         * <p>The IDs of the requested pods.</p>
         */
        public Builder pods(java.util.List<String> pods) {
            this.pods = pods;
            return this;
        }

        /**
         * <p>The ID of the request. You can use the ID for troubleshooting and diagnostics.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the events are sorted in descending order. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The events are sorted in descending order.</li>
         * <li><strong>false</strong>: The events are sorted in ascending order.</li>
         * </ul>
         */
        public Builder reverse(Boolean reverse) {
            this.reverse = reverse;
            return this;
        }

        /**
         * <p>The start time of the current event query. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-11-08T16:00:00Z</p>
         */
        public Builder startTime(String startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The total number of events that match the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder totalEventsCount(Integer totalEventsCount) {
            this.totalEventsCount = totalEventsCount;
            return this;
        }

        public GetJobPagedEventsResponseBody build() {
            return new GetJobPagedEventsResponseBody(this);
        } 

    } 

}
