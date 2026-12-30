// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link GrantResourcePermissionRequest} extends {@link RequestModel}
 *
 * <p>GrantResourcePermissionRequest</p>
 */
public class GrantResourcePermissionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GrantCommand")
    @com.aliyun.core.annotation.Validation(required = true)
    private GrantCommand grantCommand;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    private GrantResourcePermissionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.grantCommand = builder.grantCommand;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GrantResourcePermissionRequest create() {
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
     * @return grantCommand
     */
    public GrantCommand getGrantCommand() {
        return this.grantCommand;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    public static final class Builder extends Request.Builder<GrantResourcePermissionRequest, Builder> {
        private String regionId; 
        private GrantCommand grantCommand; 
        private Long opTenantId; 
        private String opUserId; 

        private Builder() {
            super();
        } 

        private Builder(GrantResourcePermissionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.grantCommand = request.grantCommand;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The grant request.</p>
         * <p>This parameter is required.</p>
         */
        public Builder grantCommand(GrantCommand grantCommand) {
            String grantCommandShrink = shrink(grantCommand, "GrantCommand", "json");
            this.putBodyParameter("GrantCommand", grantCommandShrink);
            this.grantCommand = grantCommand;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The operator ID.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        @Override
        public GrantResourcePermissionRequest build() {
            return new GrantResourcePermissionRequest(this);
        } 

    } 

    /**
     * 
     * {@link GrantResourcePermissionRequest} extends {@link TeaModel}
     *
     * <p>GrantResourcePermissionRequest</p>
     */
    public static class ResourceList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ResourceEnv")
        private String resourceEnv;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        private ResourceList(Builder builder) {
            this.resourceEnv = builder.resourceEnv;
            this.resourceId = builder.resourceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResourceList create() {
            return builder().build();
        }

        /**
         * @return resourceEnv
         */
        public String getResourceEnv() {
            return this.resourceEnv;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        public static final class Builder {
            private String resourceEnv; 
            private String resourceId; 

            private Builder() {
            } 

            private Builder(ResourceList model) {
                this.resourceEnv = model.resourceEnv;
                this.resourceId = model.resourceId;
            } 

            /**
             * <p>The authorization environment for the current project or data block. Valid values: DEV and PROD. This field takes precedence over GrantCommand.ResourceEnv. For example, if DEV is specified at the request level and PROD is specified for a specific resource item, the item is authorized in the PROD environment. To grant both DEV and PROD permissions for the same project or block, include two identical ResourceIds in ResourceList and specify DEV and PROD for each. Example: <code>{&quot;ResourceId&quot;:&quot;20001&quot;,&quot;ResourceEnv&quot;:&quot;PROD&quot;}</code> authorizes the item in the PROD environment.</p>
             * 
             * <strong>example:</strong>
             * <p>DEV</p>
             */
            public Builder resourceEnv(String resourceEnv) {
                this.resourceEnv = resourceEnv;
                return this;
            }

            /**
             * <p>The resource ID.</p>
             * 
             * <strong>example:</strong>
             * <p>hadoop.300000806.data_distill.behavior_gameinfor_01</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            public ResourceList build() {
                return new ResourceList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GrantResourcePermissionRequest} extends {@link TeaModel}
     *
     * <p>GrantResourcePermissionRequest</p>
     */
    public static class GrantCommand extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountType")
        private String accountType;

        @com.aliyun.core.annotation.NameInMap("AuthScope")
        private String authScope;

        @com.aliyun.core.annotation.NameInMap("EffectiveEnd")
        private String effectiveEnd;

        @com.aliyun.core.annotation.NameInMap("OperateList")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> operateList;

        @com.aliyun.core.annotation.NameInMap("Reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("ResourceEnv")
        private String resourceEnv;

        @com.aliyun.core.annotation.NameInMap("ResourceList")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<ResourceList> resourceList;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("UserIdList")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> userIdList;

        private GrantCommand(Builder builder) {
            this.accountType = builder.accountType;
            this.authScope = builder.authScope;
            this.effectiveEnd = builder.effectiveEnd;
            this.operateList = builder.operateList;
            this.reason = builder.reason;
            this.resourceEnv = builder.resourceEnv;
            this.resourceList = builder.resourceList;
            this.resourceType = builder.resourceType;
            this.userIdList = builder.userIdList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GrantCommand create() {
            return builder().build();
        }

        /**
         * @return accountType
         */
        public String getAccountType() {
            return this.accountType;
        }

        /**
         * @return authScope
         */
        public String getAuthScope() {
            return this.authScope;
        }

        /**
         * @return effectiveEnd
         */
        public String getEffectiveEnd() {
            return this.effectiveEnd;
        }

        /**
         * @return operateList
         */
        public java.util.List<String> getOperateList() {
            return this.operateList;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return resourceEnv
         */
        public String getResourceEnv() {
            return this.resourceEnv;
        }

        /**
         * @return resourceList
         */
        public java.util.List<ResourceList> getResourceList() {
            return this.resourceList;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        /**
         * @return userIdList
         */
        public java.util.List<String> getUserIdList() {
            return this.userIdList;
        }

        public static final class Builder {
            private String accountType; 
            private String authScope; 
            private String effectiveEnd; 
            private java.util.List<String> operateList; 
            private String reason; 
            private String resourceEnv; 
            private java.util.List<ResourceList> resourceList; 
            private String resourceType; 
            private java.util.List<String> userIdList; 

            private Builder() {
            } 

            private Builder(GrantCommand model) {
                this.accountType = model.accountType;
                this.authScope = model.authScope;
                this.effectiveEnd = model.effectiveEnd;
                this.operateList = model.operateList;
                this.reason = model.reason;
                this.resourceEnv = model.resourceEnv;
                this.resourceList = model.resourceList;
                this.resourceType = model.resourceType;
                this.userIdList = model.userIdList;
            } 

            /**
             * <p>Specifies the account type for the entire UserIdList. Valid values: PERSONAL for individual accounts, USER_GROUP for user groups, and PRODUCE for production accounts. If omitted, the server identifies individual and production accounts one by one. When granting permissions to a user group, you must explicitly pass USER_GROUP. For full-scope authorization, you can omit this field or pass PRODUCE, and the server will still verify the actual account type for each ID. Example: <code>&quot;PRODUCE&quot;</code> corresponds to a production account, <code>&quot;USER_GROUP&quot;</code> corresponds to a user group, and <code>&quot;PERSONAL&quot;</code> corresponds to an individual account.</p>
             * 
             * <strong>example:</strong>
             * <p>PRODUCE</p>
             */
            public Builder accountType(String accountType) {
                this.accountType = accountType;
                return this;
            }

            /**
             * <p>If omitted, permissions are granted based on the specific resources listed in ResourceList. For single-engine tenants, you can pass projectAllTable to grant permissions on all tables in the selected environment of the project, or pass bizUnitAllLogicTable to grant permissions on all logical tables in the selected environment of the data block. Both full-scope authorizations require that every ID in UserIdList corresponds to a real production account. If any account does not meet this requirement, the entire batch is rejected. Example: <code>&quot;projectAllTable&quot;</code> grants full-scope permissions for the project, <code>&quot;bizUnitAllLogicTable&quot;</code> grants full-scope permissions for the block, and this field can be omitted when authorizing only a single table.</p>
             * 
             * <strong>example:</strong>
             * <p>projectAllTable</p>
             */
            public Builder authScope(String authScope) {
                this.authScope = authScope;
                return this;
            }

            /**
             * <p>The expiration timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1717343597000</p>
             */
            public Builder effectiveEnd(String effectiveEnd) {
                this.effectiveEnd = effectiveEnd;
                return this;
            }

            /**
             * <p>The operation type.</p>
             * <p>This parameter is required.</p>
             */
            public Builder operateList(java.util.List<String> operateList) {
                this.operateList = operateList;
                return this;
            }

            /**
             * <p>The reason for authorization.</p>
             * 
             * <strong>example:</strong>
             * <p>Required for business data analytics</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The request-level default environment for full-scope authorization of a project or block. Valid values: DEV for the development environment and PROD for the production environment. Each resource item prioritizes its own ResourceEnv. If omitted at the item level, this field is used. If omitted in both places, PROD is used. Example: <code>&quot;DEV&quot;</code> authorizes resources without item-specific environments to the development environment, and <code>&quot;PROD&quot;</code> authorizes them to the production environment.</p>
             * 
             * <strong>example:</strong>
             * <p>PROD</p>
             */
            public Builder resourceEnv(String resourceEnv) {
                this.resourceEnv = resourceEnv;
                return this;
            }

            /**
             * <p>The resources.</p>
             * <p>This parameter is required.</p>
             */
            public Builder resourceList(java.util.List<ResourceList> resourceList) {
                this.resourceList = resourceList;
                return this;
            }

            /**
             * <p>The resource type.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>PHYSICAL_TABLE</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The users pending authorization.</p>
             * <p>This parameter is required.</p>
             */
            public Builder userIdList(java.util.List<String> userIdList) {
                this.userIdList = userIdList;
                return this;
            }

            public GrantCommand build() {
                return new GrantCommand(this);
            } 

        } 

    }
}
