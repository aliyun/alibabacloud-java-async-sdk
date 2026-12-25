// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link UpdateWorkspaceUserRequest} extends {@link RequestModel}
 *
 * <p>UpdateWorkspaceUserRequest</p>
 */
public class UpdateWorkspaceUserRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DmsUserId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dmsUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoleIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String workspaceId;

    private UpdateWorkspaceUserRequest(Builder builder) {
        super(builder);
        this.dmsUserId = builder.dmsUserId;
        this.roleIds = builder.roleIds;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateWorkspaceUserRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dmsUserId
     */
    public String getDmsUserId() {
        return this.dmsUserId;
    }

    /**
     * @return roleIds
     */
    public String getRoleIds() {
        return this.roleIds;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<UpdateWorkspaceUserRequest, Builder> {
        private String dmsUserId; 
        private String roleIds; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateWorkspaceUserRequest request) {
            super(request);
            this.dmsUserId = request.dmsUserId;
            this.roleIds = request.roleIds;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The DMS user ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123***</p>
         */
        public Builder dmsUserId(String dmsUserId) {
            this.putQueryParameter("DmsUserId", dmsUserId);
            this.dmsUserId = dmsUserId;
            return this;
        }

        /**
         * <p>The IDs of multiple workspace roles, separated by commas. If this parameter is specified, it takes precedence.</p>
         * <blockquote>
         * <p>Notice: roleId and roleIds cannot both be empty.</notice></p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>11,12</p>
         */
        public Builder roleIds(String roleIds) {
            this.putQueryParameter("RoleIds", roleIds);
            this.roleIds = roleIds;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12****</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public UpdateWorkspaceUserRequest build() {
            return new UpdateWorkspaceUserRequest(this);
        } 

    } 

}
