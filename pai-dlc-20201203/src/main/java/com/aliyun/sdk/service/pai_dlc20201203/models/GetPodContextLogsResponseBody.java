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
 * {@link GetPodContextLogsResponseBody} extends {@link TeaModel}
 *
 * <p>GetPodContextLogsResponseBody</p>
 */
public class GetPodContextLogsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("Logs")
    private java.util.List<LogInfo> logs;

    @com.aliyun.core.annotation.NameInMap("PodId")
    private String podId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetPodContextLogsResponseBody(Builder builder) {
        this.jobId = builder.jobId;
        this.logs = builder.logs;
        this.podId = builder.podId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPodContextLogsResponseBody create() {
        return builder().build();
    }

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
     * @return logs
     */
    public java.util.List<LogInfo> getLogs() {
        return this.logs;
    }

    /**
     * @return podId
     */
    public String getPodId() {
        return this.podId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String jobId; 
        private java.util.List<LogInfo> logs; 
        private String podId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetPodContextLogsResponseBody model) {
            this.jobId = model.jobId;
            this.logs = model.logs;
            this.podId = model.podId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the job.</p>
         * 
         * <strong>example:</strong>
         * <p>dlcxxxxxx</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The list of DLC job logs returned by this query.</p>
         */
        public Builder logs(java.util.List<LogInfo> logs) {
            this.logs = logs;
            return this;
        }

        /**
         * <p>The ID of the task node to which the log to be queried belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>dlcxxxxxx-master-0</p>
         */
        public Builder podId(String podId) {
            this.podId = podId;
            return this;
        }

        /**
         * <p>The ID of the request, which is used for diagnostics and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetPodContextLogsResponseBody build() {
            return new GetPodContextLogsResponseBody(this);
        } 

    } 

}
