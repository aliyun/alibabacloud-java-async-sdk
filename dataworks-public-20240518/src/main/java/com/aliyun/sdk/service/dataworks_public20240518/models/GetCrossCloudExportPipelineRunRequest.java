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
 * {@link GetCrossCloudExportPipelineRunRequest} extends {@link RequestModel}
 *
 * <p>GetCrossCloudExportPipelineRunRequest</p>
 */
public class GetCrossCloudExportPipelineRunRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExportPipelineRunId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String exportPipelineRunId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private GetCrossCloudExportPipelineRunRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.exportPipelineRunId = builder.exportPipelineRunId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCrossCloudExportPipelineRunRequest create() {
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
     * @return exportPipelineRunId
     */
    public String getExportPipelineRunId() {
        return this.exportPipelineRunId;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<GetCrossCloudExportPipelineRunRequest, Builder> {
        private String regionId; 
        private String exportPipelineRunId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(GetCrossCloudExportPipelineRunRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.exportPipelineRunId = request.exportPipelineRunId;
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
         * <p>The ID of the export run in the source workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>91bcd889-589a-4b97-94d0-5ec2c204b47c</p>
         */
        public Builder exportPipelineRunId(String exportPipelineRunId) {
            this.putBodyParameter("ExportPipelineRunId", exportPipelineRunId);
            this.exportPipelineRunId = exportPipelineRunId;
            return this;
        }

        /**
         * <p>The ID of the source workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder projectId(Long projectId) {
            this.putBodyParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public GetCrossCloudExportPipelineRunRequest build() {
            return new GetCrossCloudExportPipelineRunRequest(this);
        } 

    } 

}
