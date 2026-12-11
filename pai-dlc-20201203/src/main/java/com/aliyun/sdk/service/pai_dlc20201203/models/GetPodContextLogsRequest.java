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
 * {@link GetPodContextLogsRequest} extends {@link RequestModel}
 *
 * <p>GetPodContextLogsRequest</p>
 */
public class GetPodContextLogsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("PodId")
    private String podId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackLines")
    private Integer backLines;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ForwardLines")
    private Integer forwardLines;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IgnoreTruncate")
    private Boolean ignoreTruncate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Token")
    private String token;

    private GetPodContextLogsRequest(Builder builder) {
        super(builder);
        this.jobId = builder.jobId;
        this.podId = builder.podId;
        this.backLines = builder.backLines;
        this.forwardLines = builder.forwardLines;
        this.id = builder.id;
        this.ignoreTruncate = builder.ignoreTruncate;
        this.token = builder.token;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPodContextLogsRequest create() {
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
     * @return backLines
     */
    public Integer getBackLines() {
        return this.backLines;
    }

    /**
     * @return forwardLines
     */
    public Integer getForwardLines() {
        return this.forwardLines;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return ignoreTruncate
     */
    public Boolean getIgnoreTruncate() {
        return this.ignoreTruncate;
    }

    /**
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    public static final class Builder extends Request.Builder<GetPodContextLogsRequest, Builder> {
        private String jobId; 
        private String podId; 
        private Integer backLines; 
        private Integer forwardLines; 
        private String id; 
        private Boolean ignoreTruncate; 
        private String token; 

        private Builder() {
            super();
        } 

        private Builder(GetPodContextLogsRequest request) {
            super(request);
            this.jobId = request.jobId;
            this.podId = request.podId;
            this.backLines = request.backLines;
            this.forwardLines = request.forwardLines;
            this.id = request.id;
            this.ignoreTruncate = request.ignoreTruncate;
            this.token = request.token;
        } 

        /**
         * <p>The ID of the job.</p>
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
         * <p>The ID of the node to which the log to be queried belongs.</p>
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
         * <p>The number of log entries to retrieve before the specified log entry. Default value: 25. The value must be in the range of [0, 100).</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        public Builder backLines(Integer backLines) {
            this.putQueryParameter("BackLines", backLines);
            this.backLines = backLines;
            return this;
        }

        /**
         * <p>The number of log entries to retrieve after the specified log entry. Default value: 100. The value must be in the range of [0, 100).</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        public Builder forwardLines(Integer forwardLines) {
            this.putQueryParameter("ForwardLines", forwardLines);
            this.forwardLines = forwardLines;
            return this;
        }

        /**
         * <p>The ID of the log.</p>
         * 
         * <strong>example:</strong>
         * <p>4|xxxxxx|x|x%xxxxxx-x</p>
         */
        public Builder id(String id) {
            this.putQueryParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>Specifies whether to ignore log truncation. If this parameter is set to false, single log entries that exceed a specific threshold are truncated in the response. If this parameter is set to true, no log entries are truncated, but the logs may be returned early.</p>
         */
        public Builder ignoreTruncate(Boolean ignoreTruncate) {
            this.putQueryParameter("IgnoreTruncate", ignoreTruncate);
            this.ignoreTruncate = ignoreTruncate;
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
        public GetPodContextLogsRequest build() {
            return new GetPodContextLogsRequest(this);
        } 

    } 

}
