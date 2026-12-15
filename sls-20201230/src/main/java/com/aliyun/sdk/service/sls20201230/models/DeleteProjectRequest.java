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
 * {@link DeleteProjectRequest} extends {@link RequestModel}
 *
 * <p>DeleteProjectRequest</p>
 */
public class DeleteProjectRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("forceDelete")
    private Boolean forceDelete;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("moveToRecycleBin")
    private Boolean moveToRecycleBin;

    private DeleteProjectRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.forceDelete = builder.forceDelete;
        this.moveToRecycleBin = builder.moveToRecycleBin;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteProjectRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return forceDelete
     */
    public Boolean getForceDelete() {
        return this.forceDelete;
    }

    /**
     * @return moveToRecycleBin
     */
    public Boolean getMoveToRecycleBin() {
        return this.moveToRecycleBin;
    }

    public static final class Builder extends Request.Builder<DeleteProjectRequest, Builder> {
        private String project; 
        private Boolean forceDelete; 
        private Boolean moveToRecycleBin; 

        private Builder() {
            super();
        } 

        private Builder(DeleteProjectRequest request) {
            super(request);
            this.project = request.project;
            this.forceDelete = request.forceDelete;
            this.moveToRecycleBin = request.moveToRecycleBin;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-project-test</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>Specifies whether to force delete the project. If this parameter is set to true, the project bypasses the recycle bin and is permanently deleted, skipping the revoke process.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder forceDelete(Boolean forceDelete) {
            this.putQueryParameter("forceDelete", forceDelete);
            this.forceDelete = forceDelete;
            return this;
        }

        /**
         * <p>Specifies whether to move the project to the recycle bin.</p>
         */
        public Builder moveToRecycleBin(Boolean moveToRecycleBin) {
            this.putQueryParameter("moveToRecycleBin", moveToRecycleBin);
            this.moveToRecycleBin = moveToRecycleBin;
            return this;
        }

        @Override
        public DeleteProjectRequest build() {
            return new DeleteProjectRequest(this);
        } 

    } 

}
