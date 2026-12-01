// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.servicemesh20200111.models;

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
 * {@link GrantUserPermissionsRequest} extends {@link RequestModel}
 *
 * <p>GrantUserPermissionsRequest</p>
 */
public class GrantUserPermissionsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Permissions")
    private String permissions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SubAccountUserId")
    private String subAccountUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SubAccountUserIds")
    private java.util.List<String> subAccountUserIds;

    private GrantUserPermissionsRequest(Builder builder) {
        super(builder);
        this.permissions = builder.permissions;
        this.subAccountUserId = builder.subAccountUserId;
        this.subAccountUserIds = builder.subAccountUserIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GrantUserPermissionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return permissions
     */
    public String getPermissions() {
        return this.permissions;
    }

    /**
     * @return subAccountUserId
     */
    public String getSubAccountUserId() {
        return this.subAccountUserId;
    }

    /**
     * @return subAccountUserIds
     */
    public java.util.List<String> getSubAccountUserIds() {
        return this.subAccountUserIds;
    }

    public static final class Builder extends Request.Builder<GrantUserPermissionsRequest, Builder> {
        private String permissions; 
        private String subAccountUserId; 
        private java.util.List<String> subAccountUserIds; 

        private Builder() {
            super();
        } 

        private Builder(GrantUserPermissionsRequest request) {
            super(request);
            this.permissions = request.permissions;
            this.subAccountUserId = request.subAccountUserId;
            this.subAccountUserIds = request.subAccountUserIds;
        } 

        /**
         * <p>The list of permissions. The value is a JSON array string. You must pass all permissions. To add a permission, add an item to the list. To delete a permission, remove the item from the list. The following list describes the fields in the example value:</p>
         * <ul>
         * <li><p><code>IsCustom</code>: A required parameter. The value is fixed to <code>true</code>.</p>
         * </li>
         * <li><p><code>Cluster</code>: The ID of the service mesh instance.</p>
         * </li>
         * <li><p><code>RoleName</code>: The name of the permission. Valid values: <code>istio-admin</code>, <code>istio-ops</code>, and <code>istio-readonly</code>. These values correspond to the administrator, mesh resource administrator, and read-only permissions, respectively.</p>
         * </li>
         * <li><p><code>IsRamRole</code>: The entity to which the permissions are granted. Set the value to <code>true</code> if the entity is a RAM role. Otherwise, set the value to <code>false</code>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;IsCustom&quot;:true,&quot;RoleName&quot;:&quot;istio-ops&quot;,&quot;Cluster&quot;:&quot;c57b848115458460583a4260cb713****&quot;,&quot;RoleType&quot;:&quot;custom&quot;,&quot;IsRamRole&quot;:false},{&quot;IsCustom&quot;:true,&quot;RoleName&quot;:&quot;istio-ops&quot;,&quot;Cluster&quot;:&quot;c4ec191f4e12145c09286ea3e2b8f****&quot;,&quot;RoleType&quot;:&quot;custom&quot;,&quot;IsRamRole&quot;:false}]</p>
         */
        public Builder permissions(String permissions) {
            this.putBodyParameter("Permissions", permissions);
            this.permissions = permissions;
            return this;
        }

        /**
         * <p>The ID of the RAM user or RAM role.</p>
         * 
         * <strong>example:</strong>
         * <p>27852573609480****</p>
         */
        public Builder subAccountUserId(String subAccountUserId) {
            this.putBodyParameter("SubAccountUserId", subAccountUserId);
            this.subAccountUserId = subAccountUserId;
            return this;
        }

        /**
         * <p>A list of RAM user or RAM role IDs. You can grant permissions to multiple users at a time.</p>
         */
        public Builder subAccountUserIds(java.util.List<String> subAccountUserIds) {
            String subAccountUserIdsShrink = shrink(subAccountUserIds, "SubAccountUserIds", "json");
            this.putBodyParameter("SubAccountUserIds", subAccountUserIdsShrink);
            this.subAccountUserIds = subAccountUserIds;
            return this;
        }

        @Override
        public GrantUserPermissionsRequest build() {
            return new GrantUserPermissionsRequest(this);
        } 

    } 

}
