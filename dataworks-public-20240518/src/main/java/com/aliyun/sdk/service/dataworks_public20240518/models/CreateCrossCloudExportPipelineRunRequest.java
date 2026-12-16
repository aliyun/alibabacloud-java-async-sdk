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
 * {@link CreateCrossCloudExportPipelineRunRequest} extends {@link RequestModel}
 *
 * <p>CreateCrossCloudExportPipelineRunRequest</p>
 */
public class CreateCrossCloudExportPipelineRunRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DeploymentEnvironmentId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long deploymentEnvironmentId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ObjectIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> objectIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private CreateCrossCloudExportPipelineRunRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.deploymentEnvironmentId = builder.deploymentEnvironmentId;
        this.description = builder.description;
        this.name = builder.name;
        this.objectIds = builder.objectIds;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCrossCloudExportPipelineRunRequest create() {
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
     * @return deploymentEnvironmentId
     */
    public Long getDeploymentEnvironmentId() {
        return this.deploymentEnvironmentId;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return objectIds
     */
    public java.util.List<String> getObjectIds() {
        return this.objectIds;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<CreateCrossCloudExportPipelineRunRequest, Builder> {
        private String regionId; 
        private Long deploymentEnvironmentId; 
        private String description; 
        private String name; 
        private java.util.List<String> objectIds; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(CreateCrossCloudExportPipelineRunRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.deploymentEnvironmentId = request.deploymentEnvironmentId;
            this.description = request.description;
            this.name = request.name;
            this.objectIds = request.objectIds;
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
         * <p>The cross-cloud deployment environment ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        public Builder deploymentEnvironmentId(Long deploymentEnvironmentId) {
            this.putBodyParameter("DeploymentEnvironmentId", deploymentEnvironmentId);
            this.deploymentEnvironmentId = deploymentEnvironmentId;
            return this;
        }

        /**
         * <p>The release notes.</p>
         * 
         * <strong>example:</strong>
         * <p>Export premium statistics</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the deployment package.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SIT to UAT</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The IDs of the top-level objects in the source workspace to be published. You can specify 1 to 100 IDs at a time. Each ID must contain non-whitespace characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;8600000000000000001&quot;]</p>
         */
        public Builder objectIds(java.util.List<String> objectIds) {
            String objectIdsShrink = shrink(objectIds, "ObjectIds", "json");
            this.putBodyParameter("ObjectIds", objectIdsShrink);
            this.objectIds = objectIds;
            return this;
        }

        /**
         * <p>The source workspace ID.</p>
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
        public CreateCrossCloudExportPipelineRunRequest build() {
            return new CreateCrossCloudExportPipelineRunRequest(this);
        } 

    } 

}
