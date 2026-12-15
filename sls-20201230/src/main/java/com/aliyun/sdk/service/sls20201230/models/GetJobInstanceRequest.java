// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link GetJobInstanceRequest} extends {@link RequestModel}
 *
 * <p>GetJobInstanceRequest</p>
 */
public class GetJobInstanceRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("jobName")
    private String jobName;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("callerOwner")
    private String callerOwner;

    private GetJobInstanceRequest(Builder builder) {
        super(builder);
        this.jobName = builder.jobName;
        this.instanceId = builder.instanceId;
        this.project = builder.project;
        this.callerOwner = builder.callerOwner;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobName
     */
    public String getJobName() {
        return this.jobName;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return callerOwner
     */
    public String getCallerOwner() {
        return this.callerOwner;
    }

    public static final class Builder extends Request.Builder<GetJobInstanceRequest, Builder> {
        private String jobName; 
        private String instanceId; 
        private String project; 
        private String callerOwner; 

        private Builder() {
            super();
        } 

        private Builder(GetJobInstanceRequest request) {
            super(request);
            this.jobName = request.jobName;
            this.instanceId = request.instanceId;
            this.project = request.project;
            this.callerOwner = request.callerOwner;
        } 

        /**
         * <p>The job name.</p>
         * 
         * <strong>example:</strong>
         * <p>alps-exp-ite</p>
         */
        public Builder jobName(String jobName) {
            this.putPathParameter("jobName", jobName);
            this.jobName = jobName;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>467b2b2cb7de2a9-656946cb235f3-52f6f88</p>
         */
        public Builder instanceId(String instanceId) {
            this.putPathParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The project name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The owner of the job.</p>
         * 
         * <strong>example:</strong>
         * <p>12312</p>
         */
        public Builder callerOwner(String callerOwner) {
            this.putQueryParameter("callerOwner", callerOwner);
            this.callerOwner = callerOwner;
            return this;
        }

        @Override
        public GetJobInstanceRequest build() {
            return new GetJobInstanceRequest(this);
        } 

    } 

}
