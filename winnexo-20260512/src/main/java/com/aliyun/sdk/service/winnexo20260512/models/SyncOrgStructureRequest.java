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
 * {@link SyncOrgStructureRequest} extends {@link RequestModel}
 *
 * <p>SyncOrgStructureRequest</p>
 */
public class SyncOrgStructureRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("corpId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String corpId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("departments")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Departments> departments;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("members")
    private java.util.List<Members> members;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("platformType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String platformType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ssoSettingsId")
    private String ssoSettingsId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("syncMembers")
    private Boolean syncMembers;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private SyncOrgStructureRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.corpId = builder.corpId;
        this.departments = builder.departments;
        this.members = builder.members;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.platformType = builder.platformType;
        this.ssoSettingsId = builder.ssoSettingsId;
        this.syncMembers = builder.syncMembers;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SyncOrgStructureRequest create() {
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
     * @return corpId
     */
    public String getCorpId() {
        return this.corpId;
    }

    /**
     * @return departments
     */
    public java.util.List<Departments> getDepartments() {
        return this.departments;
    }

    /**
     * @return members
     */
    public java.util.List<Members> getMembers() {
        return this.members;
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
     * @return platformType
     */
    public String getPlatformType() {
        return this.platformType;
    }

    /**
     * @return ssoSettingsId
     */
    public String getSsoSettingsId() {
        return this.ssoSettingsId;
    }

    /**
     * @return syncMembers
     */
    public Boolean getSyncMembers() {
        return this.syncMembers;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<SyncOrgStructureRequest, Builder> {
        private String appToken; 
        private String corpId; 
        private java.util.List<Departments> departments; 
        private java.util.List<Members> members; 
        private String opsUserCode; 
        private String opsUserId; 
        private String platformType; 
        private String ssoSettingsId; 
        private Boolean syncMembers; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(SyncOrgStructureRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.corpId = request.corpId;
            this.departments = request.departments;
            this.members = request.members;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.platformType = request.platformType;
            this.ssoSettingsId = request.ssoSettingsId;
            this.syncMembers = request.syncMembers;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The platform application token issued by the console. If specified, the operation is performed as the user identified by opsUserId or opsUserCode.</p>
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
         * <p>The enterprise identifier. The value must be the same as the corpId returned by listAvailableConfigs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>exampleCorpId</p>
         */
        public Builder corpId(String corpId) {
            this.putBodyParameter("corpId", corpId);
            this.corpId = corpId;
            return this;
        }

        /**
         * <p>The list of departments. The list must contain at least one root department.</p>
         * <p>This parameter is required.</p>
         */
        public Builder departments(java.util.List<Departments> departments) {
            String departmentsShrink = shrink(departments, "departments", "json");
            this.putBodyParameter("departments", departmentsShrink);
            this.departments = departments;
            return this;
        }

        /**
         * <p>The list of members. This parameter is required when syncMembers is set to true.</p>
         */
        public Builder members(java.util.List<Members> members) {
            String membersShrink = shrink(members, "members", "json");
            this.putBodyParameter("members", membersShrink);
            this.members = members;
            return this;
        }

        /**
         * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). You must specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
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
         * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). You must specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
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
         * <p>The platform type. Valid values: saml, oauth2, and custom.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>saml</p>
         */
        public Builder platformType(String platformType) {
            this.putBodyParameter("platformType", platformType);
            this.platformType = platformType;
            return this;
        }

        /**
         * <p>The SSO configuration ID. This parameter is optional for SAML and OAuth2. If not specified, it is automatically derived based on corpId. If multiple IdPs use the same corpId, you must explicitly specify this parameter. Otherwise, an AMBIGUOUS error is returned. This parameter is not required for custom.</p>
         * 
         * <strong>example:</strong>
         * <p>exampleSsoSettingsId</p>
         */
        public Builder ssoSettingsId(String ssoSettingsId) {
            this.putBodyParameter("ssoSettingsId", ssoSettingsId);
            this.ssoSettingsId = ssoSettingsId;
            return this;
        }

        /**
         * <p>Specifies whether to synchronize member relationships. This parameter is forcibly set to false in custom mode.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder syncMembers(Boolean syncMembers) {
            this.putBodyParameter("syncMembers", syncMembers);
            this.syncMembers = syncMembers;
            return this;
        }

        /**
         * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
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
        public SyncOrgStructureRequest build() {
            return new SyncOrgStructureRequest(this);
        } 

    } 

    /**
     * 
     * {@link SyncOrgStructureRequest} extends {@link TeaModel}
     *
     * <p>SyncOrgStructureRequest</p>
     */
    public static class Departments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deptId")
        private String deptId;

        @com.aliyun.core.annotation.NameInMap("deptName")
        private String deptName;

        @com.aliyun.core.annotation.NameInMap("order")
        private Long order;

        @com.aliyun.core.annotation.NameInMap("parentDeptId")
        private String parentDeptId;

        private Departments(Builder builder) {
            this.deptId = builder.deptId;
            this.deptName = builder.deptName;
            this.order = builder.order;
            this.parentDeptId = builder.parentDeptId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Departments create() {
            return builder().build();
        }

        /**
         * @return deptId
         */
        public String getDeptId() {
            return this.deptId;
        }

        /**
         * @return deptName
         */
        public String getDeptName() {
            return this.deptName;
        }

        /**
         * @return order
         */
        public Long getOrder() {
            return this.order;
        }

        /**
         * @return parentDeptId
         */
        public String getParentDeptId() {
            return this.parentDeptId;
        }

        public static final class Builder {
            private String deptId; 
            private String deptName; 
            private Long order; 
            private String parentDeptId; 

            private Builder() {
            } 

            private Builder(Departments model) {
                this.deptId = model.deptId;
                this.deptName = model.deptName;
                this.order = model.order;
                this.parentDeptId = model.parentDeptId;
            } 

            /**
             * <p>The department ID. This is an external identifier, and the client must ensure its uniqueness.</p>
             * 
             * <strong>example:</strong>
             * <p>exampleDeptId</p>
             */
            public Builder deptId(String deptId) {
                this.deptId = deptId;
                return this;
            }

            /**
             * <p>The department name.</p>
             * 
             * <strong>example:</strong>
             * <p>string_value</p>
             */
            public Builder deptName(String deptName) {
                this.deptName = deptName;
                return this;
            }

            /**
             * <p>The sort order. A smaller value indicates a higher priority.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder order(Long order) {
                this.order = order;
                return this;
            }

            /**
             * <p>The parent department ID. A value of null indicates a level-1 or root department.</p>
             * 
             * <strong>example:</strong>
             * <p>exampleParentDeptId</p>
             */
            public Builder parentDeptId(String parentDeptId) {
                this.parentDeptId = parentDeptId;
                return this;
            }

            public Departments build() {
                return new Departments(this);
            } 

        } 

    }
    /**
     * 
     * {@link SyncOrgStructureRequest} extends {@link TeaModel}
     *
     * <p>SyncOrgStructureRequest</p>
     */
    public static class Members extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accountId")
        private String accountId;

        @com.aliyun.core.annotation.NameInMap("deptId")
        private String deptId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private Members(Builder builder) {
            this.accountId = builder.accountId;
            this.deptId = builder.deptId;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Members create() {
            return builder().build();
        }

        /**
         * @return accountId
         */
        public String getAccountId() {
            return this.accountId;
        }

        /**
         * @return deptId
         */
        public String getDeptId() {
            return this.deptId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String accountId; 
            private String deptId; 
            private String name; 

            private Builder() {
            } 

            private Builder(Members model) {
                this.accountId = model.accountId;
                this.deptId = model.deptId;
                this.name = model.name;
            } 

            /**
             * <p>The user identifier. In SAML scenarios, this is the email address or UPN, and it must match rbj_user_account.account_id.</p>
             * 
             * <strong>example:</strong>
             * <p>exampleAccountId</p>
             */
            public Builder accountId(String accountId) {
                this.accountId = accountId;
                return this;
            }

            /**
             * <p>The ID of the department to which the member belongs. The value must correspond to a deptId in departments.</p>
             * 
             * <strong>example:</strong>
             * <p>exampleDeptId</p>
             */
            public Builder deptId(String deptId) {
                this.deptId = deptId;
                return this;
            }

            /**
             * <p>The user name. This parameter is optional and used for display purposes.</p>
             * 
             * <strong>example:</strong>
             * <p>SampleName.pdf</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Members build() {
                return new Members(this);
            } 

        } 

    }
}
