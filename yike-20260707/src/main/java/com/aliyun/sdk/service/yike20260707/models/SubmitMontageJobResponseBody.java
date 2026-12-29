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
 * {@link SubmitMontageJobResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitMontageJobResponseBody</p>
 */
public class SubmitMontageJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private String projectId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private SubmitMontageJobResponseBody(Builder builder) {
        this.jobId = builder.jobId;
        this.projectId = builder.projectId;
        this.requestId = builder.requestId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitMontageJobResponseBody create() {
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
     * @return projectId
     */
    public String getProjectId() {
        return this.projectId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String jobId; 
        private String projectId; 
        private String requestId; 
        private String status; 

        private Builder() {
        } 

        private Builder(SubmitMontageJobResponseBody model) {
            this.jobId = model.jobId;
            this.projectId = model.projectId;
            this.requestId = model.requestId;
            this.status = model.status;
        } 

        /**
         * <p>The ID of the remix parent task.</p>
         * 
         * <strong>example:</strong>
         * <p>montage_7a91****b5c6</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The editing project ID.</p>
         * 
         * <strong>example:</strong>
         * <p>6f2d****42aa</p>
         */
        public Builder projectId(String projectId) {
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>E4C3****52F3</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status of the remix task.</p>
         * 
         * <strong>example:</strong>
         * <p>Queued</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public SubmitMontageJobResponseBody build() {
            return new SubmitMontageJobResponseBody(this);
        } 

    } 

}
