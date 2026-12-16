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
 * {@link GetPodPagedLogsRequest} extends {@link RequestModel}
 *
 * <p>GetPodPagedLogsRequest</p>
 */
public class GetPodPagedLogsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("PodId")
    private String podId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Containers")
    private String containers;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IgnoreTruncate")
    private Boolean ignoreTruncate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeyWords")
    private String keyWords;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxLines")
    private Integer maxLines;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Offset")
    private Integer offset;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PodUids")
    private String podUids;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Reverse")
    private Boolean reverse;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Token")
    private String token;

    private GetPodPagedLogsRequest(Builder builder) {
        super(builder);
        this.jobId = builder.jobId;
        this.podId = builder.podId;
        this.containers = builder.containers;
        this.endTime = builder.endTime;
        this.ignoreTruncate = builder.ignoreTruncate;
        this.keyWords = builder.keyWords;
        this.maxLines = builder.maxLines;
        this.offset = builder.offset;
        this.podUids = builder.podUids;
        this.reverse = builder.reverse;
        this.source = builder.source;
        this.startTime = builder.startTime;
        this.token = builder.token;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPodPagedLogsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return podId
     */
    public String getPodId() {
        return this.podId;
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
     * @return ignoreTruncate
     */
    public Boolean getIgnoreTruncate() {
        return this.ignoreTruncate;
    }

    /**
     * @return keyWords
     */
    public String getKeyWords() {
        return this.keyWords;
    }

    /**
     * @return maxLines
     */
    public Integer getMaxLines() {
        return this.maxLines;
    }

    /**
     * @return offset
     */
    public Integer getOffset() {
        return this.offset;
    }

    /**
     * @return podUids
     */
    public String getPodUids() {
        return this.podUids;
    }

    /**
     * @return reverse
     */
    public Boolean getReverse() {
        return this.reverse;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    public static final class Builder extends Request.Builder<GetPodPagedLogsRequest, Builder> {
        private String jobId; 
        private String podId; 
        private String containers; 
        private String endTime; 
        private Boolean ignoreTruncate; 
        private String keyWords; 
        private Integer maxLines; 
        private Integer offset; 
        private String podUids; 
        private Boolean reverse; 
        private String source; 
        private String startTime; 
        private String token; 

        private Builder() {
            super();
        } 

        private Builder(GetPodPagedLogsRequest request) {
            super(request);
            this.jobId = request.jobId;
            this.podId = request.podId;
            this.containers = request.containers;
            this.endTime = request.endTime;
            this.ignoreTruncate = request.ignoreTruncate;
            this.keyWords = request.keyWords;
            this.maxLines = request.maxLines;
            this.offset = request.offset;
            this.podUids = request.podUids;
            this.reverse = request.reverse;
            this.source = request.source;
            this.startTime = request.startTime;
            this.token = request.token;
        } 

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dlcxxxxxx</p>
         */
        public Builder jobId(String jobId) {
            this.putPathParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The ID of the task node to which the queried logs belong.</p>
         * 
         * <strong>example:</strong>
         * <p>dlcxxxxxx-master-0</p>
         */
        public Builder podId(String podId) {
            this.putPathParameter("PodId", podId);
            this.podId = podId;
            return this;
        }

        /**
         * <p>The names of the containers whose logs you want to filter. Separate multiple container names with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>pytorch,aimaster-worker</p>
         */
        public Builder containers(String containers) {
            this.putQueryParameter("Containers", containers);
            this.containers = containers;
            return this;
        }

        /**
         * <p>The end time of the time range for the query. Logs within the [StartTime, EndTime) range are queried. The time is in UTC. If the task is running, the default value is the current time. If the task has finished or stopped, the default value is the end time of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-09T16:00:00Z</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>Specifies whether to ignore log truncation. If you set this parameter to false, single log entries that exceed a specific length threshold are truncated in the response. If you set this parameter to true, no log entries are truncated, but the logs may be returned in advance.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder ignoreTruncate(Boolean ignoreTruncate) {
            this.putQueryParameter("IgnoreTruncate", ignoreTruncate);
            this.ignoreTruncate = ignoreTruncate;
            return this;
        }

        /**
         * <p>The search keyword. If this parameter is specified, only logs that contain the keyword are returned. By default, this parameter is left empty and all logs are retrieved. For more information about search rules, see <a href="https://www.alibabacloud.com/help/en/pai/view-training-jobs#2d60e12b946si">View task logs</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>Error</p>
         */
        public Builder keyWords(String keyWords) {
            this.putQueryParameter("KeyWords", keyWords);
            this.keyWords = keyWords;
            return this;
        }

        /**
         * <p>The number of log lines to return for the paging query of logs. Valid values: 0 to 500. Default value: 100. A larger value results in a longer response time. Recommended value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxLines(Integer maxLines) {
            this.putQueryParameter("MaxLines", maxLines);
            this.maxLines = maxLines;
            return this;
        }

        /**
         * <p>The offset for the paging query of logs. The starting value is 0. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder offset(Integer offset) {
            this.putQueryParameter("Offset", offset);
            this.offset = offset;
            return this;
        }

        /**
         * <p>The list of UIDs of historical nodes to be aggregated. If this parameter is left empty, the aggregated logs of the current pod and historical pods are queried by default. Separate multiple UIDs with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>5e4afefa-cc1e-49cf-bc87-xxxx,3ba4f9de-c4a8-45d3-972a-75645bxxxx</p>
         */
        public Builder podUids(String podUids) {
            this.putQueryParameter("PodUids", podUids);
            this.podUids = podUids;
            return this;
        }

        /**
         * <p>Specifies whether to search logs in reverse order. If you set this parameter to true, logs with an offset less than the specified value are searched, and the returned logs are sorted in reverse chronological order. If you set this parameter to false, logs are returned in normal chronological order.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder reverse(Boolean reverse) {
            this.putQueryParameter("Reverse", reverse);
            this.reverse = reverse;
            return this;
        }

        /**
         * <p>The log source. Valid values:</p>
         * <ul>
         * <li>stdout: Standard output. </li>
         * <li>stderr: Standard error.
         * If this parameter is left empty, logs from all sources are queried.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>stderr</p>
         */
        public Builder source(String source) {
            this.putQueryParameter("Source", source);
            this.source = source;
            return this;
        }

        /**
         * <p>The start time of the time range for the query. Logs within the [StartTime, EndTime) range are queried. If this parameter is left empty, the start time of the task is used by default.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-08T16:00:00Z</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The temporary token used for authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9*****</p>
         */
        public Builder token(String token) {
            this.putQueryParameter("Token", token);
            this.token = token;
            return this;
        }

        @Override
        public GetPodPagedLogsRequest build() {
            return new GetPodPagedLogsRequest(this);
        } 

    } 

}
