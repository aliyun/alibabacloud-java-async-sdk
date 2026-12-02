// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiworkspace20210204.models;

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
 * {@link GetPermissionRequest} extends {@link RequestModel}
 *
 * <p>GetPermissionRequest</p>
 */
public class GetPermissionRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("PermissionCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String permissionCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Accessibility")
    private String accessibility;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallerAccessKeyId")
    private String callerAccessKeyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallerSecurityToken")
    private String callerSecurityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallerType")
    private String callerType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallerUid")
    private String callerUid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Creator")
    private String creator;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Labels")
    private java.util.Map<String, ?> labels;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Option")
    private String option;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Resource")
    private String resource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private GetPermissionRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.permissionCode = builder.permissionCode;
        this.accessibility = builder.accessibility;
        this.callerAccessKeyId = builder.callerAccessKeyId;
        this.callerSecurityToken = builder.callerSecurityToken;
        this.callerType = builder.callerType;
        this.callerUid = builder.callerUid;
        this.creator = builder.creator;
        this.labels = builder.labels;
        this.option = builder.option;
        this.resource = builder.resource;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPermissionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return permissionCode
     */
    public String getPermissionCode() {
        return this.permissionCode;
    }

    /**
     * @return accessibility
     */
    public String getAccessibility() {
        return this.accessibility;
    }

    /**
     * @return callerAccessKeyId
     */
    public String getCallerAccessKeyId() {
        return this.callerAccessKeyId;
    }

    /**
     * @return callerSecurityToken
     */
    public String getCallerSecurityToken() {
        return this.callerSecurityToken;
    }

    /**
     * @return callerType
     */
    public String getCallerType() {
        return this.callerType;
    }

    /**
     * @return callerUid
     */
    public String getCallerUid() {
        return this.callerUid;
    }

    /**
     * @return creator
     */
    public String getCreator() {
        return this.creator;
    }

    /**
     * @return labels
     */
    public java.util.Map<String, ?> getLabels() {
        return this.labels;
    }

    /**
     * @return option
     */
    public String getOption() {
        return this.option;
    }

    /**
     * @return resource
     */
    public String getResource() {
        return this.resource;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<GetPermissionRequest, Builder> {
        private String workspaceId; 
        private String permissionCode; 
        private String accessibility; 
        private String callerAccessKeyId; 
        private String callerSecurityToken; 
        private String callerType; 
        private String callerUid; 
        private String creator; 
        private java.util.Map<String, ?> labels; 
        private String option; 
        private String resource; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(GetPermissionRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.permissionCode = request.permissionCode;
            this.accessibility = request.accessibility;
            this.callerAccessKeyId = request.callerAccessKeyId;
            this.callerSecurityToken = request.callerSecurityToken;
            this.callerType = request.callerType;
            this.callerUid = request.callerUid;
            this.creator = request.creator;
            this.labels = request.labels;
            this.option = request.option;
            this.resource = request.resource;
            this.securityToken = request.securityToken;
        } 

        /**
         * <p>The workspace ID. For more information about how to obtain the workspace ID, see <a href="https://help.aliyun.com/document_detail/449124.html">ListWorkspaces</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The name of the permission. The name must be unique within a region. For more information about permissions, see <a href="https://help.aliyun.com/document_detail/2840449.html">Appendix: Roles and permissions</a>. For more information about how to obtain the permission name, see <a href="https://help.aliyun.com/document_detail/449132.html">ListPermissions</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PaiDLC:GetTensorboard</p>
         */
        public Builder permissionCode(String permissionCode) {
            this.putPathParameter("PermissionCode", permissionCode);
            this.permissionCode = permissionCode;
            return this;
        }

        /**
         * <p>The access type. Valid values:</p>
         * <ul>
         * <li>PUBLIC: All members of the current workspace can access the instance.</li>
         * <li>PRIVATE: Only the creator can access the instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder accessibility(String accessibility) {
            this.putQueryParameter("Accessibility", accessibility);
            this.accessibility = accessibility;
            return this;
        }

        /**
         * <p>The AccessKey ID of the caller.</p>
         * 
         * <strong>example:</strong>
         * <p>STS.7kSgAcasuEWQ5FsaoxZXiO0****gSLCA7kSgAcA6UEWQJFsAOX7xIO</p>
         */
        public Builder callerAccessKeyId(String callerAccessKeyId) {
            this.putQueryParameter("CallerAccessKeyId", callerAccessKeyId);
            this.callerAccessKeyId = callerAccessKeyId;
            return this;
        }

        /**
         * <p>The security token of the caller.</p>
         * 
         * <strong>example:</strong>
         * <p>BN******=</p>
         */
        public Builder callerSecurityToken(String callerSecurityToken) {
            this.putQueryParameter("CallerSecurityToken", callerSecurityToken);
            this.callerSecurityToken = callerSecurityToken;
            return this;
        }

        /**
         * <p>The type of the caller.</p>
         * 
         * <strong>example:</strong>
         * <p>sub</p>
         */
        public Builder callerType(String callerType) {
            this.putQueryParameter("CallerType", callerType);
            this.callerType = callerType;
            return this;
        }

        /**
         * <p>The user ID of the caller.</p>
         * 
         * <strong>example:</strong>
         * <p>175820559832225071</p>
         */
        public Builder callerUid(String callerUid) {
            this.putQueryParameter("CallerUid", callerUid);
            this.callerUid = callerUid;
            return this;
        }

        /**
         * <p>The Alibaba Cloud account UID of the creator of the workspace permission.</p>
         * 
         * <strong>example:</strong>
         * <p>17915******4216</p>
         */
        public Builder creator(String creator) {
            this.putQueryParameter("Creator", creator);
            this.creator = creator;
            return this;
        }

        /**
         * <p>The labels.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Key&quot;: &quot;system.chipType&quot;,&quot;Value&quot;: &quot;GPU&quot;}</p>
         */
        public Builder labels(java.util.Map<String, ?> labels) {
            String labelsShrink = shrink(labels, "Labels", "json");
            this.putQueryParameter("Labels", labelsShrink);
            this.labels = labels;
            return this;
        }

        /**
         * <p>The optional configurations. Separate multiple configurations with commas (,). Valid values:</p>
         * <ul>
         * <li>ResourceEmpty: The resource is empty. If Resource is not set, it is empty.</li>
         * <li>DisableRam: RAM checks are not performed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ResourceEmpty,DisableRam</p>
         */
        public Builder option(String option) {
            this.putQueryParameter("Option", option);
            this.option = option;
            return this;
        }

        /**
         * <p>The resource.</p>
         * 
         * <strong>example:</strong>
         * <p>job/dlc-ksd******s12</p>
         */
        public Builder resource(String resource) {
            this.putQueryParameter("Resource", resource);
            this.resource = resource;
            return this;
        }

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        @Override
        public GetPermissionRequest build() {
            return new GetPermissionRequest(this);
        } 

    } 

}
