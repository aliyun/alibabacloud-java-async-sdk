// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.yike20260707.models;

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
 * {@link SubmitAIAppJobResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitAIAppJobResponseBody</p>
 */
public class SubmitAIAppJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("HistoryPending")
    private Boolean historyPending;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RunId")
    private String runId;

    private SubmitAIAppJobResponseBody(Builder builder) {
        this.historyPending = builder.historyPending;
        this.jobId = builder.jobId;
        this.requestId = builder.requestId;
        this.runId = builder.runId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitAIAppJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return historyPending
     */
    public Boolean getHistoryPending() {
        return this.historyPending;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return runId
     */
    public String getRunId() {
        return this.runId;
    }

    public static final class Builder {
        private Boolean historyPending; 
        private String jobId; 
        private String requestId; 
        private String runId; 

        private Builder() {
        } 

        private Builder(SubmitAIAppJobResponseBody model) {
            this.historyPending = model.historyPending;
            this.jobId = model.jobId;
            this.requestId = model.requestId;
            this.runId = model.runId;
        } 

        /**
         * <p>Indicates whether the history is pending write-back.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder historyPending(Boolean historyPending) {
            this.historyPending = historyPending;
            return this;
        }

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>68ca759e798b40b4903b255*******</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong><strong>11-DB8D-4A9A-875B-275798</strong></strong></strong></p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The node run record identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>job-example</p>
         */
        public Builder runId(String runId) {
            this.runId = runId;
            return this;
        }

        public SubmitAIAppJobResponseBody build() {
            return new SubmitAIAppJobResponseBody(this);
        } 

    } 

}
