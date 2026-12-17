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
 * {@link GetAiGenerationWithSuperResolutionJobRequest} extends {@link RequestModel}
 *
 * <p>GetAiGenerationWithSuperResolutionJobRequest</p>
 */
public class GetAiGenerationWithSuperResolutionJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64, minLength = 1)
    private String jobId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TeamId")
    private String teamId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("YikeLang")
    private String yikeLang;

    private GetAiGenerationWithSuperResolutionJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.jobId = builder.jobId;
        this.teamId = builder.teamId;
        this.yikeLang = builder.yikeLang;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAiGenerationWithSuperResolutionJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return teamId
     */
    public String getTeamId() {
        return this.teamId;
    }

    /**
     * @return yikeLang
     */
    public String getYikeLang() {
        return this.yikeLang;
    }

    public static final class Builder extends Request.Builder<GetAiGenerationWithSuperResolutionJobRequest, Builder> {
        private String regionId; 
        private String jobId; 
        private String teamId; 
        private String yikeLang; 

        private Builder() {
            super();
        } 

        private Builder(GetAiGenerationWithSuperResolutionJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.jobId = request.jobId;
            this.teamId = request.teamId;
            this.yikeLang = request.yikeLang;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the task returned by calling SubmitAiGenerationWithSuperResolutionJob. The ID must be 1 to 64 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agsr_548b051341e04d39833554ff55f0fceb</p>
         */
        public Builder jobId(String jobId) {
            this.putQueryParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The ID of the team to which the query scope belongs. Only teams under the current account are supported. If this parameter is omitted, the default team is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456_default</p>
         */
        public Builder teamId(String teamId) {
            this.putQueryParameter("TeamId", teamId);
            this.teamId = teamId;
            return this;
        }

        /**
         * <p>The prompt language used when a request error occurs. Valid values: zh-CN (Simplified Chinese) and en-US (English). Default value: zh-CN. The ErrorMessage returned when a task fails is in English.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        public Builder yikeLang(String yikeLang) {
            this.putQueryParameter("YikeLang", yikeLang);
            this.yikeLang = yikeLang;
            return this;
        }

        @Override
        public GetAiGenerationWithSuperResolutionJobRequest build() {
            return new GetAiGenerationWithSuperResolutionJobRequest(this);
        } 

    } 

}
