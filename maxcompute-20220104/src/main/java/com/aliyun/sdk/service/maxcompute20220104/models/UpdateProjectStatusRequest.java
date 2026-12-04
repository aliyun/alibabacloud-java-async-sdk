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
 * {@link UpdateProjectStatusRequest} extends {@link RequestModel}
 *
 * <p>UpdateProjectStatusRequest</p>
 */
public class UpdateProjectStatusRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private UpdateProjectStatusRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateProjectStatusRequest create() {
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
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<UpdateProjectStatusRequest, Builder> {
        private String projectName; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(UpdateProjectStatusRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.status = request.status;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The target status of the project. Set this parameter to READONLY to set the project to read-only. Set this parameter to AVAILABLE to restore a user-frozen project. If you specify FROZEN, the project is frozen by the user and the status is recorded as FROZEN_BY_USER. You cannot use this API operation to unfreeze a project that is frozen by the system.</p>
         * 
         * <strong>example:</strong>
         * <p>READONLY</p>
         */
        public Builder status(String status) {
            this.putBodyParameter("status", status);
            this.status = status;
            return this;
        }

        @Override
        public UpdateProjectStatusRequest build() {
            return new UpdateProjectStatusRequest(this);
        } 

    } 

}
