// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetSQLJobDiagnosisRequest} extends {@link RequestModel}
 *
 * <p>GetSQLJobDiagnosisRequest</p>
 */
public class GetSQLJobDiagnosisRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("jobInsightId")
    private String jobInsightId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("projectName")
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private GetSQLJobDiagnosisRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.jobInsightId = builder.jobInsightId;
        this.projectName = builder.projectName;
        this.region = builder.region;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSQLJobDiagnosisRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return jobInsightId
     */
    public String getJobInsightId() {
        return this.jobInsightId;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<GetSQLJobDiagnosisRequest, Builder> {
        private String instanceId; 
        private String jobInsightId; 
        private String projectName; 
        private String region; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(GetSQLJobDiagnosisRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.jobInsightId = request.jobInsightId;
            this.projectName = request.projectName;
            this.region = request.region;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The ID of the SQL job instance.</p>
         * 
         * <strong>example:</strong>
         * <p>20250101000000000g0000000001</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The real-time diagnostic task ID. If omitted, both projectName and instanceId must be provided.</p>
         * 
         * <strong>example:</strong>
         * <p>5f6db3ed-0331-30a1-b657-b64621d1eb15</p>
         */
        public Builder jobInsightId(String jobInsightId) {
            this.putQueryParameter("jobInsightId", jobInsightId);
            this.jobInsightId = jobInsightId;
            return this;
        }

        /**
         * <p>The name of the MaxCompute project to which the job instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_project</p>
         */
        public Builder projectName(String projectName) {
            this.putQueryParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The region ID. If omitted, the region where the current request is made is used.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>The tenant ID. If omitted, the tenant to which the current request belongs is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public GetSQLJobDiagnosisRequest build() {
            return new GetSQLJobDiagnosisRequest(this);
        } 

    } 

}
