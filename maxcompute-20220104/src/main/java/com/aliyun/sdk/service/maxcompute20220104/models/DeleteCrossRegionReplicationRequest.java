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
 * {@link DeleteCrossRegionReplicationRequest} extends {@link RequestModel}
 *
 * <p>DeleteCrossRegionReplicationRequest</p>
 */
public class DeleteCrossRegionReplicationRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private DeleteCrossRegionReplicationRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteCrossRegionReplicationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<DeleteCrossRegionReplicationRequest, Builder> {
        private String projectName; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteCrossRegionReplicationRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The name of the source project from which the cross-region replication task is to be deleted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>Optional. The server determines the tenant based on the caller identity. Specifying this parameter does not change the tenant to which the operation belongs.</p>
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
        public DeleteCrossRegionReplicationRequest build() {
            return new DeleteCrossRegionReplicationRequest(this);
        } 

    } 

}
