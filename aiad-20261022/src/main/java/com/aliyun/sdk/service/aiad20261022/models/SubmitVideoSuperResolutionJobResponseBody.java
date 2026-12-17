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
 * {@link SubmitVideoSuperResolutionJobResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitVideoSuperResolutionJobResponseBody</p>
 */
public class SubmitVideoSuperResolutionJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private SubmitVideoSuperResolutionJobResponseBody(Builder builder) {
        this.jobId = builder.jobId;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitVideoSuperResolutionJobResponseBody create() {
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

        private Builder(SubmitVideoSuperResolutionJobResponseBody model) {
            this.jobId = model.jobId;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The ID of the accepted task. You can use this ID to call GetVideoSuperResolutionJob to query the processing result.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vsr_6219895b81ce472a93d28a7466ffa24e</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2DD31858-D49A-5BBE-ABE6-D220ADF7B36C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. The value is true if the request is successful.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public SubmitVideoSuperResolutionJobResponseBody build() {
            return new SubmitVideoSuperResolutionJobResponseBody(this);
        } 

    } 

}
