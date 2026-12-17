// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022.models;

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
 * {@link SubmitAiGenerationWithSuperResolutionJobResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitAiGenerationWithSuperResolutionJobResponseBody</p>
 */
public class SubmitAiGenerationWithSuperResolutionJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private SubmitAiGenerationWithSuperResolutionJobResponseBody(Builder builder) {
        this.jobId = builder.jobId;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitAiGenerationWithSuperResolutionJobResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String jobId; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(SubmitAiGenerationWithSuperResolutionJobResponseBody model) {
            this.jobId = model.jobId;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The ID of the accepted job, which is used to query the progress and results.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agsr_548b051341e04d39833554ff55f0fceb</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>6D3E1B7C-E307-5C00-A184-DFD5BC0EA564</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. To view the execution result of the job, check the job status.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public SubmitAiGenerationWithSuperResolutionJobResponseBody build() {
            return new SubmitAiGenerationWithSuperResolutionJobResponseBody(this);
        } 

    } 

}
