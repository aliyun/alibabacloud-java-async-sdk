// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.openagent20260801.models;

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
 * {@link GetJobWorkspaceFileUrlRequest} extends {@link RequestModel}
 *
 * <p>GetJobWorkspaceFileUrlRequest</p>
 */
public class GetJobWorkspaceFileUrlRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("jobScheduleId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobScheduleId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("jobExecutionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobExecutionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("path")
    @com.aliyun.core.annotation.Validation(required = true)
    private String path;

    private GetJobWorkspaceFileUrlRequest(Builder builder) {
        super(builder);
        this.jobScheduleId = builder.jobScheduleId;
        this.jobExecutionId = builder.jobExecutionId;
        this.path = builder.path;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobWorkspaceFileUrlRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobScheduleId
     */
    public String getJobScheduleId() {
        return this.jobScheduleId;
    }

    /**
     * @return jobExecutionId
     */
    public String getJobExecutionId() {
        return this.jobExecutionId;
    }

    /**
     * @return path
     */
    public String getPath() {
        return this.path;
    }

    public static final class Builder extends Request.Builder<GetJobWorkspaceFileUrlRequest, Builder> {
        private String jobScheduleId; 
        private String jobExecutionId; 
        private String path; 

        private Builder() {
            super();
        } 

        private Builder(GetJobWorkspaceFileUrlRequest request) {
            super(request);
            this.jobScheduleId = request.jobScheduleId;
            this.jobExecutionId = request.jobExecutionId;
            this.path = request.path;
        } 

        /**
         * <p>The ID of the scheduled job.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>st_0123456789abcdef0123456789abcdef</p>
         */
        public Builder jobScheduleId(String jobScheduleId) {
            this.putPathParameter("jobScheduleId", jobScheduleId);
            this.jobScheduleId = jobScheduleId;
            return this;
        }

        /**
         * <p>The ID of the scheduled job execution instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ste_0123456789abcdef0123456789abcdef</p>
         */
        public Builder jobExecutionId(String jobExecutionId) {
            this.putPathParameter("jobExecutionId", jobExecutionId);
            this.jobExecutionId = jobExecutionId;
            return this;
        }

        /**
         * <p>The relative path of the artifact file to be downloaded in the workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>output/report.md</p>
         */
        public Builder path(String path) {
            this.putQueryParameter("path", path);
            this.path = path;
            return this;
        }

        @Override
        public GetJobWorkspaceFileUrlRequest build() {
            return new GetJobWorkspaceFileUrlRequest(this);
        } 

    } 

}
