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
 * {@link CreateCrossRegionReplicationRequest} extends {@link RequestModel}
 *
 * <p>CreateCrossRegionReplicationRequest</p>
 */
public class CreateCrossRegionReplicationRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("backupRegion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String backupRegion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private CreateCrossRegionReplicationRequest(Builder builder) {
        super(builder);
        this.backupRegion = builder.backupRegion;
        this.projectName = builder.projectName;
        this.region = builder.region;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCrossRegionReplicationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return backupRegion
     */
    public String getBackupRegion() {
        return this.backupRegion;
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

    public static final class Builder extends Request.Builder<CreateCrossRegionReplicationRequest, Builder> {
        private String backupRegion; 
        private String projectName; 
        private String region; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(CreateCrossRegionReplicationRequest request) {
            super(request);
            this.backupRegion = request.backupRegion;
            this.projectName = request.projectName;
            this.region = request.region;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The backup region ID. This parameter is required. Select an available destination region for the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder backupRegion(String backupRegion) {
            this.putBodyParameter("backupRegion", backupRegion);
            this.backupRegion = backupRegion;
            return this;
        }

        /**
         * <p>The name of the MaxCompute project that serves as the replication source. This parameter is required.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder projectName(String projectName) {
            this.putBodyParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The source region ID. This parameter is optional. The server preferentially uses the region where the default quota of the source project is located. If the project does not return this region, this parameter is used. If this parameter is also left empty, the region of the current request is used.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>The tenant ID. This parameter is optional. The server determines the tenant based on the caller identity. Specifying this parameter does not change the tenant to which the task belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000000</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public CreateCrossRegionReplicationRequest build() {
            return new CreateCrossRegionReplicationRequest(this);
        } 

    } 

}
