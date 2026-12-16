// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link GetCrossCloudImportPipelineRunRequest} extends {@link RequestModel}
 *
 * <p>GetCrossCloudImportPipelineRunRequest</p>
 */
public class GetCrossCloudImportPipelineRunRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ImportPipelineRunId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String importPipelineRunId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private GetCrossCloudImportPipelineRunRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.importPipelineRunId = builder.importPipelineRunId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCrossCloudImportPipelineRunRequest create() {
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
     * @return importPipelineRunId
     */
    public String getImportPipelineRunId() {
        return this.importPipelineRunId;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<GetCrossCloudImportPipelineRunRequest, Builder> {
        private String regionId; 
        private String importPipelineRunId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(GetCrossCloudImportPipelineRunRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.importPipelineRunId = request.importPipelineRunId;
            this.projectId = request.projectId;
        } 

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the import pipeline run in the destination workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>d4ac6c7f-bd3a-42a9-8ed1-c17efa3ef656</p>
         */
        public Builder importPipelineRunId(String importPipelineRunId) {
            this.putBodyParameter("ImportPipelineRunId", importPipelineRunId);
            this.importPipelineRunId = importPipelineRunId;
            return this;
        }

        /**
         * <p>The ID of the destination workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20000</p>
         */
        public Builder projectId(Long projectId) {
            this.putBodyParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public GetCrossCloudImportPipelineRunRequest build() {
            return new GetCrossCloudImportPipelineRunRequest(this);
        } 

    } 

}
