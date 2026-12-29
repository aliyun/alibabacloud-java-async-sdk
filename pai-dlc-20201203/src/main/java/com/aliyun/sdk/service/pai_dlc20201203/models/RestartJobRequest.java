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
 * {@link RestartJobRequest} extends {@link RequestModel}
 *
 * <p>RestartJobRequest</p>
 */
public class RestartJobRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Reason")
    private String reason;

    private RestartJobRequest(Builder builder) {
        super(builder);
        this.jobId = builder.jobId;
        this.reason = builder.reason;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RestartJobRequest create() {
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
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    public static final class Builder extends Request.Builder<RestartJobRequest, Builder> {
        private String jobId; 
        private String reason; 

        private Builder() {
            super();
        } 

        private Builder(RestartJobRequest request) {
            super(request);
            this.jobId = request.jobId;
            this.reason = request.reason;
        } 

        /**
         * <p>The job ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dlc-20210126170216-mtl37ge7gkvdz</p>
         */
        public Builder jobId(String jobId) {
            this.putBodyParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The reason for the restart.</p>
         * 
         * <strong>example:</strong>
         * <p>Suspected node failure, manual restart</p>
         */
        public Builder reason(String reason) {
            this.putBodyParameter("Reason", reason);
            this.reason = reason;
            return this;
        }

        @Override
        public RestartJobRequest build() {
            return new RestartJobRequest(this);
        } 

    } 

}
