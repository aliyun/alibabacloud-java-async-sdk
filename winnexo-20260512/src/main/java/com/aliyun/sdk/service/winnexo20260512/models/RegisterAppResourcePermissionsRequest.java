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
 * {@link RegisterAppResourcePermissionsRequest} extends {@link RequestModel}
 *
 * <p>RegisterAppResourcePermissionsRequest</p>
 */
public class RegisterAppResourcePermissionsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("items")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("resourceTenantId")
    private String resourceTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private RegisterAppResourcePermissionsRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.items = builder.items;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.resourceTenantId = builder.resourceTenantId;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RegisterAppResourcePermissionsRequest create() {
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
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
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
     * @return resourceTenantId
     */
    public String getResourceTenantId() {
        return this.resourceTenantId;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<RegisterAppResourcePermissionsRequest, Builder> {
        private String appToken; 
        private java.util.List<Items> items; 
        private String opsUserCode; 
        private String opsUserId; 
        private String resourceTenantId; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(RegisterAppResourcePermissionsRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.items = request.items;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.resourceTenantId = request.resourceTenantId;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The platform application token issued by the console. If specified, the operation is executed as the user specified by opsUserId or opsUserCode.</p>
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
         * <p>The batch authorization item.</p>
         * <p>This parameter is required.</p>
         */
        public Builder items(java.util.List<Items> items) {
            String itemsShrink = shrink(items, "items", "json");
            this.putBodyParameter("items", itemsShrink);
            this.items = items;
            return this;
        }

        /**
         * <p>The proxy user code, which is unique within the tenant. This parameter is used only when the application credential is configured as source_uid.</p>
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
         * <p>The proxy user ID, which is the WINNEXO platform user ID. This parameter is used only when the application credential is configured as winnexo_uid.</p>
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
         * <p>The batch authorization item.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder resourceTenantId(String resourceTenantId) {
            this.putBodyParameter("resourceTenantId", resourceTenantId);
            this.resourceTenantId = resourceTenantId;
            return this;
        }

        /**
         * <p>The ID of the tenant to which the resource belongs. If omitted, the current tenant of the caller is used.</p>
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
        public RegisterAppResourcePermissionsRequest build() {
            return new RegisterAppResourcePermissionsRequest(this);
        } 

    } 

    /**
     * 
     * {@link RegisterAppResourcePermissionsRequest} extends {@link TeaModel}
     *
     * <p>RegisterAppResourcePermissionsRequest</p>
     */
    public static class Grantees extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("granteeId")
        private String granteeId;

        @com.aliyun.core.annotation.NameInMap("granteeTenantId")
        private String granteeTenantId;

        @com.aliyun.core.annotation.NameInMap("granteeType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String granteeType;

        private Grantees(Builder builder) {
            this.granteeId = builder.granteeId;
            this.granteeTenantId = builder.granteeTenantId;
            this.granteeType = builder.granteeType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Grantees create() {
            return builder().build();
        }

        /**
         * @return granteeId
         */
        public String getGranteeId() {
            return this.granteeId;
        }

        /**
         * @return granteeTenantId
         */
        public String getGranteeTenantId() {
            return this.granteeTenantId;
        }

        /**
         * @return granteeType
         */
        public String getGranteeType() {
            return this.granteeType;
        }

        public static final class Builder {
            private String granteeId; 
            private String granteeTenantId; 
            private String granteeType; 

            private Builder() {
            } 

            private Builder(Grantees model) {
                this.granteeId = model.granteeId;
                this.granteeTenantId = model.granteeTenantId;
                this.granteeType = model.granteeType;
            } 

            /**
             * <p>The principal ID. This parameter is omitted for ALL_USERS.</p>
             * 
             * <strong>example:</strong>
             * <p>10086</p>
             */
            public Builder granteeId(String granteeId) {
                this.granteeId = granteeId;
                return this;
            }

            /**
             * <p>The tenant to which the cross-tenant user belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10000</p>
             */
            public Builder granteeTenantId(String granteeTenantId) {
                this.granteeTenantId = granteeTenantId;
                return this;
            }

            /**
             * <p>The principal type.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>USER</p>
             */
            public Builder granteeType(String granteeType) {
                this.granteeType = granteeType;
                return this;
            }

            public Grantees build() {
                return new Grantees(this);
            } 

        } 

    }
    /**
     * 
     * {@link RegisterAppResourcePermissionsRequest} extends {@link TeaModel}
     *
     * <p>RegisterAppResourcePermissionsRequest</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("expireAt")
        private String expireAt;

        @com.aliyun.core.annotation.NameInMap("grantees")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Grantees> grantees;

        @com.aliyun.core.annotation.NameInMap("permissions")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> permissions;

        @com.aliyun.core.annotation.NameInMap("resourceKey")
        @com.aliyun.core.annotation.Validation(required = true)
        private String resourceKey;

        @com.aliyun.core.annotation.NameInMap("resourceType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String resourceType;

        private Items(Builder builder) {
            this.expireAt = builder.expireAt;
            this.grantees = builder.grantees;
            this.permissions = builder.permissions;
            this.resourceKey = builder.resourceKey;
            this.resourceType = builder.resourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return expireAt
         */
        public String getExpireAt() {
            return this.expireAt;
        }

        /**
         * @return grantees
         */
        public java.util.List<Grantees> getGrantees() {
            return this.grantees;
        }

        /**
         * @return permissions
         */
        public java.util.List<String> getPermissions() {
            return this.permissions;
        }

        /**
         * @return resourceKey
         */
        public String getResourceKey() {
            return this.resourceKey;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        public static final class Builder {
            private String expireAt; 
            private java.util.List<Grantees> grantees; 
            private java.util.List<String> permissions; 
            private String resourceKey; 
            private String resourceType; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.expireAt = model.expireAt;
                this.grantees = model.grantees;
                this.permissions = model.permissions;
                this.resourceKey = model.resourceKey;
                this.resourceType = model.resourceType;
            } 

            /**
             * <p>The expiration time with time zone. If omitted, the permissions never expire.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-31T23:59:59+08:00</p>
             */
            public Builder expireAt(String expireAt) {
                this.expireAt = expireAt;
                return this;
            }

            /**
             * <p>The authorized principals.</p>
             * <p>This parameter is required.</p>
             */
            public Builder grantees(java.util.List<Grantees> grantees) {
                this.grantees = grantees;
                return this;
            }

            /**
             * <p>The granted permissions.</p>
             * <p>This parameter is required.</p>
             */
            public Builder permissions(java.util.List<String> permissions) {
                this.permissions = permissions;
                return this;
            }

            /**
             * <p>The dot-separated resource key with the application key as the first segment.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>app.demo.resource_1</p>
             */
            public Builder resourceKey(String resourceKey) {
                this.resourceKey = resourceKey;
                return this;
            }

            /**
             * <p>The resource type. Set the value to APP_RESOURCE.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>APP_RESOURCE</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
