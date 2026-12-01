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
 * {@link GetPodPagedEventsResponseBody} extends {@link TeaModel}
 *
 * <p>GetPodPagedEventsResponseBody</p>
 */
public class GetPodPagedEventsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.NameInMap("Events")
    private java.util.List<EventInfo> events;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("LatestEventOffset")
    private Integer latestEventOffset;

    @com.aliyun.core.annotation.NameInMap("MaxLines")
    private Integer maxLines;

    @com.aliyun.core.annotation.NameInMap("PodId")
    private String podId;

    @com.aliyun.core.annotation.NameInMap("PodUids")
    private java.util.List<String> podUids;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Reverse")
    private Boolean reverse;

    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.NameInMap("TotalEventsCount")
    private Integer totalEventsCount;

    private GetPodPagedEventsResponseBody(Builder builder) {
        this.endTime = builder.endTime;
        this.events = builder.events;
        this.jobId = builder.jobId;
        this.latestEventOffset = builder.latestEventOffset;
        this.maxLines = builder.maxLines;
        this.podId = builder.podId;
        this.podUids = builder.podUids;
        this.requestId = builder.requestId;
        this.reverse = builder.reverse;
        this.startTime = builder.startTime;
        this.totalEventsCount = builder.totalEventsCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPodPagedEventsResponseBody create() {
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
     * @return latestEventOffset
     */
    public Integer getLatestEventOffset() {
        return this.latestEventOffset;
    }

    /**
     * @return maxLines
     */
    public Integer getMaxLines() {
        return this.maxLines;
    }

    /**
     * @return podId
     */
    public String getPodId() {
        return this.podId;
    }

    /**
     * @return podUids
     */
    public java.util.List<String> getPodUids() {
        return this.podUids;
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
        private Integer latestEventOffset; 
        private Integer maxLines; 
        private String podId; 
        private java.util.List<String> podUids; 
        private String requestId; 
        private Boolean reverse; 
        private String startTime; 
        private Integer totalEventsCount; 

        private Builder() {
        } 

        private Builder(GetPodPagedEventsResponseBody model) {
            this.endTime = model.endTime;
            this.events = model.events;
            this.jobId = model.jobId;
            this.latestEventOffset = model.latestEventOffset;
            this.maxLines = model.maxLines;
            this.podId = model.podId;
            this.podUids = model.podUids;
            this.requestId = model.requestId;
            this.reverse = model.reverse;
            this.startTime = model.startTime;
            this.totalEventsCount = model.totalEventsCount;
        } 

        /**
         * <p>The end time of the event query. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-11-08T18:00:00Z</p>
         */
        public Builder endTime(String endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The list of job events returned in this query.</p>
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
         * <p>The offset of the last event in this query.</p>
         * 
         * <strong>example:</strong>
         * <p>109</p>
         */
        public Builder latestEventOffset(Integer latestEventOffset) {
            this.latestEventOffset = latestEventOffset;
            return this;
        }

        /**
         * <p>The number of events returned in this query.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxLines(Integer maxLines) {
            this.maxLines = maxLines;
            return this;
        }

        /**
         * <p>The ID of the job node to which the events to be queried belong.</p>
         * 
         * <strong>example:</strong>
         * <p>dlcxxxxxx-master-0</p>
         */
        public Builder podId(String podId) {
            this.podId = podId;
            return this;
        }

        /**
         * <p>The list of pod UIDs in the request.</p>
         */
        public Builder podUids(java.util.List<String> podUids) {
            this.podUids = podUids;
            return this;
        }

        /**
         * <p>The request ID, which is used for diagnostics and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Specifies whether to sort events in descending order. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Sorts events in descending order.</li>
         * <li><strong>false</strong>: Sorts events in ascending order.</li>
         * </ul>
         */
        public Builder reverse(Boolean reverse) {
            this.reverse = reverse;
            return this;
        }

        /**
         * <p>The start time of the event query. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-11-08T16:00:00Z</p>
         */
        public Builder startTime(String startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The total number of events that match this query.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder totalEventsCount(Integer totalEventsCount) {
            this.totalEventsCount = totalEventsCount;
            return this;
        }

        public GetPodPagedEventsResponseBody build() {
            return new GetPodPagedEventsResponseBody(this);
        } 

    } 

}
