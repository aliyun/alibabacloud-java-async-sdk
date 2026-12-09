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
 * {@link GetJobPagedLogsResponseBody} extends {@link TeaModel}
 *
 * <p>GetJobPagedLogsResponseBody</p>
 */
public class GetJobPagedLogsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ContainerInfo")
    private ContainerInfo containerInfo;

    @com.aliyun.core.annotation.NameInMap("Containers")
    private String containers;

    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("LatestLogOffset")
    private Integer latestLogOffset;

    @com.aliyun.core.annotation.NameInMap("Logs")
    private java.util.List<LogInfo> logs;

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

    @com.aliyun.core.annotation.NameInMap("TotalLogsCount")
    private Integer totalLogsCount;

    private GetJobPagedLogsResponseBody(Builder builder) {
        this.containerInfo = builder.containerInfo;
        this.containers = builder.containers;
        this.endTime = builder.endTime;
        this.jobId = builder.jobId;
        this.latestLogOffset = builder.latestLogOffset;
        this.logs = builder.logs;
        this.maxLines = builder.maxLines;
        this.pods = builder.pods;
        this.requestId = builder.requestId;
        this.reverse = builder.reverse;
        this.startTime = builder.startTime;
        this.totalLogsCount = builder.totalLogsCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobPagedLogsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return containerInfo
     */
    public ContainerInfo getContainerInfo() {
        return this.containerInfo;
    }

    /**
     * @return containers
     */
    public String getContainers() {
        return this.containers;
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return latestLogOffset
     */
    public Integer getLatestLogOffset() {
        return this.latestLogOffset;
    }

    /**
     * @return logs
     */
    public java.util.List<LogInfo> getLogs() {
        return this.logs;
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
     * @return totalLogsCount
     */
    public Integer getTotalLogsCount() {
        return this.totalLogsCount;
    }

    public static final class Builder {
        private ContainerInfo containerInfo; 
        private String containers; 
        private String endTime; 
        private String jobId; 
        private Integer latestLogOffset; 
        private java.util.List<LogInfo> logs; 
        private Integer maxLines; 
        private java.util.List<String> pods; 
        private String requestId; 
        private Boolean reverse; 
        private String startTime; 
        private Integer totalLogsCount; 

        private Builder() {
        } 

        private Builder(GetJobPagedLogsResponseBody model) {
            this.containerInfo = model.containerInfo;
            this.containers = model.containers;
            this.endTime = model.endTime;
            this.jobId = model.jobId;
            this.latestLogOffset = model.latestLogOffset;
            this.logs = model.logs;
            this.maxLines = model.maxLines;
            this.pods = model.pods;
            this.requestId = model.requestId;
            this.reverse = model.reverse;
            this.startTime = model.startTime;
            this.totalLogsCount = model.totalLogsCount;
        } 

        /**
         * <p>The information about the containers that may be involved in the node.</p>
         */
        public Builder containerInfo(ContainerInfo containerInfo) {
            this.containerInfo = containerInfo;
            return this;
        }

        /**
         * <p>The names of the containers whose logs are filtered. Separate multiple container names with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>pytorch,aimaster-worker</p>
         */
        public Builder containers(String containers) {
            this.containers = containers;
            return this;
        }

        /**
         * <p>The end time of the current log query. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-08-29T6:20:27Z</p>
         */
        public Builder endTime(String endTime) {
            this.endTime = endTime;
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
         * <p>The offset of the last log entry in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>109</p>
         */
        public Builder latestLogOffset(Integer latestLogOffset) {
            this.latestLogOffset = latestLogOffset;
            return this;
        }

        /**
         * <p>The list of DLC job logs returned in this query.</p>
         */
        public Builder logs(java.util.List<LogInfo> logs) {
            this.logs = logs;
            return this;
        }

        /**
         * <p>The number of log entries returned in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxLines(Integer maxLines) {
            this.maxLines = maxLines;
            return this;
        }

        /**
         * <p>The list of requested pod IDs.</p>
         */
        public Builder pods(java.util.List<String> pods) {
            this.pods = pods;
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
         * <p>Specifies whether the logs are sorted in descending order. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The logs are sorted in descending order.</li>
         * <li><strong>false</strong>: The logs are sorted in ascending order.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder reverse(Boolean reverse) {
            this.reverse = reverse;
            return this;
        }

        /**
         * <p>The start time of the aggregated logs. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-08-29T4:20:27Z</p>
         */
        public Builder startTime(String startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The total number of aggregated log entries that match the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder totalLogsCount(Integer totalLogsCount) {
            this.totalLogsCount = totalLogsCount;
            return this;
        }

        public GetJobPagedLogsResponseBody build() {
            return new GetJobPagedLogsResponseBody(this);
        } 

    } 

}
