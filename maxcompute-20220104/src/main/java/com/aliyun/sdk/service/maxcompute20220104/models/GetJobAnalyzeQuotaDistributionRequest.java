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
 * {@link GetJobAnalyzeQuotaDistributionRequest} extends {@link RequestModel}
 *
 * <p>GetJobAnalyzeQuotaDistributionRequest</p>
 */
public class GetJobAnalyzeQuotaDistributionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("quotaNickname")
    @com.aliyun.core.annotation.Validation(required = true)
    private String quotaNickname;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("timestamp")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long timestamp;

    private GetJobAnalyzeQuotaDistributionRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.project = builder.project;
        this.quotaNickname = builder.quotaNickname;
        this.region = builder.region;
        this.tenantId = builder.tenantId;
        this.timestamp = builder.timestamp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobAnalyzeQuotaDistributionRequest create() {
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
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return quotaNickname
     */
    public String getQuotaNickname() {
        return this.quotaNickname;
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

    /**
     * @return timestamp
     */
    public Long getTimestamp() {
        return this.timestamp;
    }

    public static final class Builder extends Request.Builder<GetJobAnalyzeQuotaDistributionRequest, Builder> {
        private String instanceId; 
        private String project; 
        private String quotaNickname; 
        private String region; 
        private String tenantId; 
        private Long timestamp; 

        private Builder() {
            super();
        } 

        private Builder(GetJobAnalyzeQuotaDistributionRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.project = request.project;
            this.quotaNickname = request.quotaNickname;
            this.region = request.region;
            this.tenantId = request.tenantId;
            this.timestamp = request.timestamp;
        } 

        /**
         * instanceId.
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * project.
         */
        public Builder project(String project) {
            this.putQueryParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder quotaNickname(String quotaNickname) {
            this.putQueryParameter("quotaNickname", quotaNickname);
            this.quotaNickname = quotaNickname;
            return this;
        }

        /**
         * region.
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
            return this;
        }

        /**
         * tenantId.
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder timestamp(Long timestamp) {
            this.putQueryParameter("timestamp", timestamp);
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public GetJobAnalyzeQuotaDistributionRequest build() {
            return new GetJobAnalyzeQuotaDistributionRequest(this);
        } 

    } 

}
