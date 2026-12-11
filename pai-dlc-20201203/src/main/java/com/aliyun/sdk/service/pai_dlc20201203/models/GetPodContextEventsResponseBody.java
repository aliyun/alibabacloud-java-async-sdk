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
 * {@link GetPodContextEventsResponseBody} extends {@link TeaModel}
 *
 * <p>GetPodContextEventsResponseBody</p>
 */
public class GetPodContextEventsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Events")
    private java.util.List<EventInfo> events;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("PodId")
    private String podId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetPodContextEventsResponseBody(Builder builder) {
        this.events = builder.events;
        this.jobId = builder.jobId;
        this.podId = builder.podId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPodContextEventsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
        private java.util.List<EventInfo> events; 
        private String jobId; 
        private String podId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetPodContextEventsResponseBody model) {
            this.events = model.events;
            this.jobId = model.jobId;
            this.podId = model.podId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of context events retrieved in this query.</p>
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
         * <p>The ID of the task node to which the queried event belongs.</p>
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

        public GetPodContextEventsResponseBody build() {
            return new GetPodContextEventsResponseBody(this);
        } 

    } 

}
