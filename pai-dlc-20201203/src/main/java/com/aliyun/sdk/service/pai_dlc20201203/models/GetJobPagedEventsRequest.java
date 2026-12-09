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
 * {@link GetJobPagedEventsRequest} extends {@link RequestModel}
 *
 * <p>GetJobPagedEventsRequest</p>
 */
public class GetJobPagedEventsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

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
    @com.aliyun.core.annotation.NameInMap("Pods")
    private String pods;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Reverse")
    private Boolean reverse;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Token")
    private String token;

    private GetJobPagedEventsRequest(Builder builder) {
        super(builder);
        this.jobId = builder.jobId;
        this.endTime = builder.endTime;
        this.keyWords = builder.keyWords;
        this.maxLines = builder.maxLines;
        this.offset = builder.offset;
        this.pods = builder.pods;
        this.reverse = builder.reverse;
        this.startTime = builder.startTime;
        this.token = builder.token;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobPagedEventsRequest create() {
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
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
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
     * @return pods
     */
    public String getPods() {
        return this.pods;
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
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    public static final class Builder extends Request.Builder<GetJobPagedEventsRequest, Builder> {
        private String jobId; 
        private String endTime; 
        private String keyWords; 
        private Integer maxLines; 
        private Integer offset; 
        private String pods; 
        private Boolean reverse; 
        private String startTime; 
        private String token; 

        private Builder() {
            super();
        } 

        private Builder(GetJobPagedEventsRequest request) {
            super(request);
            this.jobId = request.jobId;
            this.endTime = request.endTime;
            this.keyWords = request.keyWords;
            this.maxLines = request.maxLines;
            this.offset = request.offset;
            this.pods = request.pods;
            this.reverse = request.reverse;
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
         * <p>The end time of the time range for the query. Events within the [StartTime, EndTime) interval are queried. The time is in UTC. If the job is running, the default value is the current time. If the job has finished or stopped, the default value is the end time of the job.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-11-08T18:00:00Z</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The search keyword. If this parameter is not empty, the searched events are returned. If this parameter is left empty, all events are returned.</p>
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
         * <p>The maximum number of events to return.</p>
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
         * <p>The offset for paging events. The starting value is 0. Default value: 0.</p>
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
         * <p>The IDs of the job pods to query. Separate multiple pod IDs with commas (,). If this parameter is left empty, events of all nodes are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>dlcxxxxxxx-master-0,dlcxxxxxxx-worker-0</p>
         */
        public Builder pods(String pods) {
            this.putQueryParameter("Pods", pods);
            this.pods = pods;
            return this;
        }

        /**
         * <p>Specifies whether to search logs in reverse order. If this parameter is set to true, logs with an offset less than the specified offset are searched, and the returned logs are sorted in reverse chronological order. If this parameter is set to false, logs are returned in normal order.</p>
         */
        public Builder reverse(Boolean reverse) {
            this.putQueryParameter("Reverse", reverse);
            this.reverse = reverse;
            return this;
        }

        /**
         * <p>The start time of the time range for the query. Events within the [StartTime, EndTime) interval are queried. If this parameter is left empty, the start time of the job is used by default.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-11-08T16:00:00Z</p>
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
        public GetJobPagedEventsRequest build() {
            return new GetJobPagedEventsRequest(this);
        } 

    } 

}
