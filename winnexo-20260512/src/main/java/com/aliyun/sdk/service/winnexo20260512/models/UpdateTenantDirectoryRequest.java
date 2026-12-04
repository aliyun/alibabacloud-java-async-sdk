// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link UpdateTenantDirectoryRequest} extends {@link RequestModel}
 *
 * <p>UpdateTenantDirectoryRequest</p>
 */
public class UpdateTenantDirectoryRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("changeRecordEnabled")
    private Boolean changeRecordEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("directoryId")
    private String directoryId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ooVisibilityMode")
    private String ooVisibilityMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("operatingObjectNames")
    private java.util.List<String> operatingObjectNames;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("parentId")
    private Long parentId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("path")
    private String path;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private UpdateTenantDirectoryRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.changeRecordEnabled = builder.changeRecordEnabled;
        this.description = builder.description;
        this.directoryId = builder.directoryId;
        this.name = builder.name;
        this.ooVisibilityMode = builder.ooVisibilityMode;
        this.operatingObjectNames = builder.operatingObjectNames;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.parentId = builder.parentId;
        this.path = builder.path;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateTenantDirectoryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appToken
     */
    public String getAppToken() {
        return this.appToken;
    }

    /**
     * @return changeRecordEnabled
     */
    public Boolean getChangeRecordEnabled() {
        return this.changeRecordEnabled;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return directoryId
     */
    public String getDirectoryId() {
        return this.directoryId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return ooVisibilityMode
     */
    public String getOoVisibilityMode() {
        return this.ooVisibilityMode;
    }

    /**
     * @return operatingObjectNames
     */
    public java.util.List<String> getOperatingObjectNames() {
        return this.operatingObjectNames;
    }

    /**
     * @return opsUserCode
     */
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    /**
     * @return opsUserId
     */
    public String getOpsUserId() {
        return this.opsUserId;
    }

    /**
     * @return parentId
     */
    public Long getParentId() {
        return this.parentId;
    }

    /**
     * @return path
     */
    public String getPath() {
        return this.path;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<UpdateTenantDirectoryRequest, Builder> {
        private String appToken; 
        private Boolean changeRecordEnabled; 
        private String description; 
        private String directoryId; 
        private String name; 
        private String ooVisibilityMode; 
        private java.util.List<String> operatingObjectNames; 
        private String opsUserCode; 
        private String opsUserId; 
        private Long parentId; 
        private String path; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateTenantDirectoryRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.changeRecordEnabled = request.changeRecordEnabled;
            this.description = request.description;
            this.directoryId = request.directoryId;
            this.name = request.name;
            this.ooVisibilityMode = request.ooVisibilityMode;
            this.operatingObjectNames = request.operatingObjectNames;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.parentId = request.parentId;
            this.path = request.path;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The platform application credential. Pass this parameter when using the application proxy mode, and specify the operator by using opsUserId or opsUserCode based on the application configuration. Do not use real credentials in logs or public examples.</p>
         * 
         * <strong>example:</strong>
         * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
         */
        public Builder appToken(String appToken) {
            this.putQueryParameter("appToken", appToken);
            this.appToken = appToken;
            return this;
        }

        /**
         * <p>Specifies whether to generate AI version summaries for subsequent content updates. Valid values: true: enabled. false: disabled. If this parameter is omitted or set to null, the configuration is not modified. Disabling this feature does not delete existing summaries. This parameter is supported only for standard enterprise knowledge base root directories.</p>
         */
        public Builder changeRecordEnabled(Boolean changeRecordEnabled) {
            this.putBodyParameter("changeRecordEnabled", changeRecordEnabled);
            this.changeRecordEnabled = changeRecordEnabled;
            return this;
        }

        /**
         * <p>The new directory description. If this parameter is omitted or set to null, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>Team product materials and operation guides</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The business ID of the enterprise knowledge base directory for the current tenant. This is not an internal primary key. When digital employee associations or version summary configurations are included, the target must be a standard enterprise knowledge base root directory.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-example</p>
         */
        public Builder directoryId(String directoryId) {
            this.putBodyParameter("directoryId", directoryId);
            this.directoryId = directoryId;
            return this;
        }

        /**
         * <p>The new directory name. The name can be up to 256 characters in length. If this parameter is omitted or set to null, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>Product Knowledge Base</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The digital employee association mode. Valid values: ALL: indicates that the directory is visible to all digital employees, and operatingObjectNames can only be omitted, set to null, or set to an empty array. SPECIFIED: indicates that the directory is associated based on a list, and operatingObjectNames must be explicitly provided. An empty array indicates that no employees are associated. If this parameter is omitted or set to null, the association configuration is not modified. This parameter is supported only for standard enterprise knowledge base root directories.</p>
         * 
         * <strong>example:</strong>
         * <p>SPECIFIED</p>
         */
        public Builder ooVisibilityMode(String ooVisibilityMode) {
            this.putBodyParameter("ooVisibilityMode", ooVisibilityMode);
            this.ooVisibilityMode = ooVisibilityMode;
            return this;
        }

        /**
         * <p>The list of internal names of the specified associated digital employees. This parameter must be used together with ooVisibilityMode. This parameter is required when ooVisibilityMode is set to SPECIFIED. An empty array indicates that all associations are cleared. When ooVisibilityMode is set to ALL, this parameter can only be omitted, set to null, or set to an empty array. A maximum of 100 items are allowed. Each item must be 1 to 256 characters in length after leading and trailing spaces are removed. The server validates that the employees exist and are available in the current tenant, and fully replaces the associations after deduplication.</p>
         */
        public Builder operatingObjectNames(java.util.List<String> operatingObjectNames) {
            String operatingObjectNamesShrink = shrink(operatingObjectNames, "operatingObjectNames", "json");
            this.putBodyParameter("operatingObjectNames", operatingObjectNamesShrink);
            this.operatingObjectNames = operatingObjectNames;
            return this;
        }

        /**
         * <p>The unique code of the proxied user within the tenant. This parameter is used only when the identity mapping mode of the application credential is source_uid. You cannot use this parameter to bypass tenant or knowledge base permission validation.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        public Builder opsUserCode(String opsUserCode) {
            this.putQueryParameter("opsUserCode", opsUserCode);
            this.opsUserCode = opsUserCode;
            return this;
        }

        /**
         * <p>The ID of the proxied WINNEXO platform user. This parameter is used only when the identity mapping mode of the application credential is winnexo_uid. You cannot use this parameter to bypass tenant or knowledge base permission validation.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder opsUserId(String opsUserId) {
            this.putQueryParameter("opsUserId", opsUserId);
            this.opsUserId = opsUserId;
            return this;
        }

        /**
         * <p>The internal primary key of the new parent folder. If this parameter is omitted or set to null, the original parent folder is retained. If a non-null value is passed, knowledge base management permissions on the knowledge base to which the target parent folder belongs are required. This parameter cannot be committed together with digital employee associate or version summary configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        public Builder parentId(Long parentId) {
            this.putBodyParameter("parentId", parentId);
            this.parentId = parentId;
            return this;
        }

        /**
         * <p>The new directory path. If this parameter is omitted or set to null, a new path is not explicitly specified and is processed by the directory service.</p>
         * 
         * <strong>example:</strong>
         * <p>/Product Knowledge Base</p>
         */
        public Builder path(String path) {
            this.putBodyParameter("path", path);
            this.path = path;
            return this;
        }

        /**
         * <p>The ID of the target tenant. This parameter is used for tenant routing in public requests. The server authentication chain validates access permissions based on this parameter. You cannot use this parameter to access unauthorized tenants.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public UpdateTenantDirectoryRequest build() {
            return new UpdateTenantDirectoryRequest(this);
        } 

    } 

}
