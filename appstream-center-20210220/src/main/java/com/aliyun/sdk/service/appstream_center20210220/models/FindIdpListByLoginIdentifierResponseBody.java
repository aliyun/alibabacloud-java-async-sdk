// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210220.models;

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
 * {@link FindIdpListByLoginIdentifierResponseBody} extends {@link TeaModel}
 *
 * <p>FindIdpListByLoginIdentifierResponseBody</p>
 */
public class FindIdpListByLoginIdentifierResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("IdpInfos")
    private java.util.List<IdpInfos> idpInfos;

    @com.aliyun.core.annotation.NameInMap("OfficeSiteInfo")
    private OfficeSiteInfo officeSiteInfo;

    @com.aliyun.core.annotation.NameInMap("PopRegionConfig")
    private java.util.Map<String, String> popRegionConfig;

    @com.aliyun.core.annotation.NameInMap("ProfileRegion")
    private String profileRegion;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TenantAliasInfo")
    private TenantAliasInfo tenantAliasInfo;

    private FindIdpListByLoginIdentifierResponseBody(Builder builder) {
        this.idpInfos = builder.idpInfos;
        this.officeSiteInfo = builder.officeSiteInfo;
        this.popRegionConfig = builder.popRegionConfig;
        this.profileRegion = builder.profileRegion;
        this.requestId = builder.requestId;
        this.tenantAliasInfo = builder.tenantAliasInfo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FindIdpListByLoginIdentifierResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return idpInfos
     */
    public java.util.List<IdpInfos> getIdpInfos() {
        return this.idpInfos;
    }

    /**
     * @return officeSiteInfo
     */
    public OfficeSiteInfo getOfficeSiteInfo() {
        return this.officeSiteInfo;
    }

    /**
     * @return popRegionConfig
     */
    public java.util.Map<String, String> getPopRegionConfig() {
        return this.popRegionConfig;
    }

    /**
     * @return profileRegion
     */
    public String getProfileRegion() {
        return this.profileRegion;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return tenantAliasInfo
     */
    public TenantAliasInfo getTenantAliasInfo() {
        return this.tenantAliasInfo;
    }

    public static final class Builder {
        private java.util.List<IdpInfos> idpInfos; 
        private OfficeSiteInfo officeSiteInfo; 
        private java.util.Map<String, String> popRegionConfig; 
        private String profileRegion; 
        private String requestId; 
        private TenantAliasInfo tenantAliasInfo; 

        private Builder() {
        } 

        private Builder(FindIdpListByLoginIdentifierResponseBody model) {
            this.idpInfos = model.idpInfos;
            this.officeSiteInfo = model.officeSiteInfo;
            this.popRegionConfig = model.popRegionConfig;
            this.profileRegion = model.profileRegion;
            this.requestId = model.requestId;
            this.tenantAliasInfo = model.tenantAliasInfo;
        } 

        /**
         * <p>The identity provider information.</p>
         */
        public Builder idpInfos(java.util.List<IdpInfos> idpInfos) {
            this.idpInfos = idpInfos;
            return this;
        }

        /**
         * <p>The queried office network information.</p>
         */
        public Builder officeSiteInfo(OfficeSiteInfo officeSiteInfo) {
            this.officeSiteInfo = officeSiteInfo;
            return this;
        }

        /**
         * <p>The central service request URL, used for service high availability scenarios.</p>
         */
        public Builder popRegionConfig(java.util.Map<String, String> popRegionConfig) {
            this.popRegionConfig = popRegionConfig;
            return this;
        }

        /**
         * <p>The site to which the account belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn_hangzhou</p>
         */
        public Builder profileRegion(String profileRegion) {
            this.profileRegion = profileRegion;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>AD2D0761-1FE5-549D-B169-D3F8D19C****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The enterprise identifier information.</p>
         */
        public Builder tenantAliasInfo(TenantAliasInfo tenantAliasInfo) {
            this.tenantAliasInfo = tenantAliasInfo;
            return this;
        }

        public FindIdpListByLoginIdentifierResponseBody build() {
            return new FindIdpListByLoginIdentifierResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link FindIdpListByLoginIdentifierResponseBody} extends {@link TeaModel}
     *
     * <p>FindIdpListByLoginIdentifierResponseBody</p>
     */
    public static class IdpInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountType")
        private String accountType;

        @com.aliyun.core.annotation.NameInMap("Cookies")
        private String cookies;

        @com.aliyun.core.annotation.NameInMap("IdpId")
        private String idpId;

        @com.aliyun.core.annotation.NameInMap("IdpName")
        private String idpName;

        @com.aliyun.core.annotation.NameInMap("IdpNameEN")
        private String idpNameEN;

        @com.aliyun.core.annotation.NameInMap("IdpProvider")
        private String idpProvider;

        @com.aliyun.core.annotation.NameInMap("JumpSwitch")
        private String jumpSwitch;

        @com.aliyun.core.annotation.NameInMap("SsoProtocol")
        private String ssoProtocol;

        @com.aliyun.core.annotation.NameInMap("SsoServiceUrl")
        private String ssoServiceUrl;

        private IdpInfos(Builder builder) {
            this.accountType = builder.accountType;
            this.cookies = builder.cookies;
            this.idpId = builder.idpId;
            this.idpName = builder.idpName;
            this.idpNameEN = builder.idpNameEN;
            this.idpProvider = builder.idpProvider;
            this.jumpSwitch = builder.jumpSwitch;
            this.ssoProtocol = builder.ssoProtocol;
            this.ssoServiceUrl = builder.ssoServiceUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IdpInfos create() {
            return builder().build();
        }

        /**
         * @return accountType
         */
        public String getAccountType() {
            return this.accountType;
        }

        /**
         * @return cookies
         */
        public String getCookies() {
            return this.cookies;
        }

        /**
         * @return idpId
         */
        public String getIdpId() {
            return this.idpId;
        }

        /**
         * @return idpName
         */
        public String getIdpName() {
            return this.idpName;
        }

        /**
         * @return idpNameEN
         */
        public String getIdpNameEN() {
            return this.idpNameEN;
        }

        /**
         * @return idpProvider
         */
        public String getIdpProvider() {
            return this.idpProvider;
        }

        /**
         * @return jumpSwitch
         */
        public String getJumpSwitch() {
            return this.jumpSwitch;
        }

        /**
         * @return ssoProtocol
         */
        public String getSsoProtocol() {
            return this.ssoProtocol;
        }

        /**
         * @return ssoServiceUrl
         */
        public String getSsoServiceUrl() {
            return this.ssoServiceUrl;
        }

        public static final class Builder {
            private String accountType; 
            private String cookies; 
            private String idpId; 
            private String idpName; 
            private String idpNameEN; 
            private String idpProvider; 
            private String jumpSwitch; 
            private String ssoProtocol; 
            private String ssoServiceUrl; 

            private Builder() {
            } 

            private Builder(IdpInfos model) {
                this.accountType = model.accountType;
                this.cookies = model.cookies;
                this.idpId = model.idpId;
                this.idpName = model.idpName;
                this.idpNameEN = model.idpNameEN;
                this.idpProvider = model.idpProvider;
                this.jumpSwitch = model.jumpSwitch;
                this.ssoProtocol = model.ssoProtocol;
                this.ssoServiceUrl = model.ssoServiceUrl;
            } 

            /**
             * <p>The account type.</p>
             * 
             * <strong>example:</strong>
             * <p>simple</p>
             */
            public Builder accountType(String accountType) {
                this.accountType = accountType;
                return this;
            }

            /**
             * <p>The cookies that the client needs to write to the application to implement in-app single sign-on by using cookies.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder cookies(String cookies) {
                this.cookies = cookies;
                return this;
            }

            /**
             * <p>The configuration ID of the identity provider to which the user belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>idp-hlyexfvwert9m8****</p>
             */
            public Builder idpId(String idpId) {
                this.idpId = idpId;
                return this;
            }

            /**
             * <p>The name of the user identity provider.</p>
             * 
             * <strong>example:</strong>
             * <p>DingTalk</p>
             */
            public Builder idpName(String idpName) {
                this.idpName = idpName;
                return this;
            }

            /**
             * <p>The English name.</p>
             * 
             * <strong>example:</strong>
             * <p>wy-simple</p>
             */
            public Builder idpNameEN(String idpNameEN) {
                this.idpNameEN = idpNameEN;
                return this;
            }

            /**
             * <p>The resource provider to which the application belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>DingTalk</p>
             */
            public Builder idpProvider(String idpProvider) {
                this.idpProvider = idpProvider;
                return this;
            }

            /**
             * <p>Specifies whether to redirect to the browser for logon.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder jumpSwitch(String jumpSwitch) {
                this.jumpSwitch = jumpSwitch;
                return this;
            }

            /**
             * <p>The SSO protocol type.</p>
             * 
             * <strong>example:</strong>
             * <p>SAML</p>
             */
            public Builder ssoProtocol(String ssoProtocol) {
                this.ssoProtocol = ssoProtocol;
                return this;
            }

            /**
             * <p>The SSO service URL.</p>
             */
            public Builder ssoServiceUrl(String ssoServiceUrl) {
                this.ssoServiceUrl = ssoServiceUrl;
                return this;
            }

            public IdpInfos build() {
                return new IdpInfos(this);
            } 

        } 

    }
    /**
     * 
     * {@link FindIdpListByLoginIdentifierResponseBody} extends {@link TeaModel}
     *
     * <p>FindIdpListByLoginIdentifierResponseBody</p>
     */
    public static class OfficeSiteInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessType")
        private String accessType;

        @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
        private String officeSiteId;

        @com.aliyun.core.annotation.NameInMap("PreferVpcAccess")
        private Boolean preferVpcAccess;

        @com.aliyun.core.annotation.NameInMap("ProviderId")
        private String providerId;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("SsoServiceUrl")
        private String ssoServiceUrl;

        @com.aliyun.core.annotation.NameInMap("VpcAccessAddress")
        private String vpcAccessAddress;

        private OfficeSiteInfo(Builder builder) {
            this.accessType = builder.accessType;
            this.officeSiteId = builder.officeSiteId;
            this.preferVpcAccess = builder.preferVpcAccess;
            this.providerId = builder.providerId;
            this.regionId = builder.regionId;
            this.ssoServiceUrl = builder.ssoServiceUrl;
            this.vpcAccessAddress = builder.vpcAccessAddress;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OfficeSiteInfo create() {
            return builder().build();
        }

        /**
         * @return accessType
         */
        public String getAccessType() {
            return this.accessType;
        }

        /**
         * @return officeSiteId
         */
        public String getOfficeSiteId() {
            return this.officeSiteId;
        }

        /**
         * @return preferVpcAccess
         */
        public Boolean getPreferVpcAccess() {
            return this.preferVpcAccess;
        }

        /**
         * @return providerId
         */
        public String getProviderId() {
            return this.providerId;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return ssoServiceUrl
         */
        public String getSsoServiceUrl() {
            return this.ssoServiceUrl;
        }

        /**
         * @return vpcAccessAddress
         */
        public String getVpcAccessAddress() {
            return this.vpcAccessAddress;
        }

        public static final class Builder {
            private String accessType; 
            private String officeSiteId; 
            private Boolean preferVpcAccess; 
            private String providerId; 
            private String regionId; 
            private String ssoServiceUrl; 
            private String vpcAccessAddress; 

            private Builder() {
            } 

            private Builder(OfficeSiteInfo model) {
                this.accessType = model.accessType;
                this.officeSiteId = model.officeSiteId;
                this.preferVpcAccess = model.preferVpcAccess;
                this.providerId = model.providerId;
                this.regionId = model.regionId;
                this.ssoServiceUrl = model.ssoServiceUrl;
                this.vpcAccessAddress = model.vpcAccessAddress;
            } 

            /**
             * <p>The allowed network connectivity for the client.</p>
             * 
             * <strong>example:</strong>
             * <p>INTERNET</p>
             */
            public Builder accessType(String accessType) {
                this.accessType = accessType;
                return this;
            }

            /**
             * <p>The office network ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai+dir-448204****</p>
             */
            public Builder officeSiteId(String officeSiteId) {
                this.officeSiteId = officeSiteId;
                return this;
            }

            /**
             * <p>Specifies whether to prefer VPC access.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder preferVpcAccess(Boolean preferVpcAccess) {
                this.preferVpcAccess = preferVpcAccess;
                return this;
            }

            /**
             * <p>The BID of the account to which the office network belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>26842</p>
             */
            public Builder providerId(String providerId) {
                this.providerId = providerId;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The SSO service URL.</p>
             */
            public Builder ssoServiceUrl(String ssoServiceUrl) {
                this.ssoServiceUrl = ssoServiceUrl;
                return this;
            }

            /**
             * <p>The VPC access address.</p>
             * 
             * <strong>example:</strong>
             * <p>db.example.com</p>
             */
            public Builder vpcAccessAddress(String vpcAccessAddress) {
                this.vpcAccessAddress = vpcAccessAddress;
                return this;
            }

            public OfficeSiteInfo build() {
                return new OfficeSiteInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link FindIdpListByLoginIdentifierResponseBody} extends {@link TeaModel}
     *
     * <p>FindIdpListByLoginIdentifierResponseBody</p>
     */
    public static class TenantAliasInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessType")
        private String accessType;

        @com.aliyun.core.annotation.NameInMap("IsLoginByCipherParam")
        private String isLoginByCipherParam;

        @com.aliyun.core.annotation.NameInMap("PreferVpcAccess")
        private Boolean preferVpcAccess;

        @com.aliyun.core.annotation.NameInMap("TenantAlias")
        private String tenantAlias;

        @com.aliyun.core.annotation.NameInMap("VpcAccessAddress")
        private String vpcAccessAddress;

        private TenantAliasInfo(Builder builder) {
            this.accessType = builder.accessType;
            this.isLoginByCipherParam = builder.isLoginByCipherParam;
            this.preferVpcAccess = builder.preferVpcAccess;
            this.tenantAlias = builder.tenantAlias;
            this.vpcAccessAddress = builder.vpcAccessAddress;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TenantAliasInfo create() {
            return builder().build();
        }

        /**
         * @return accessType
         */
        public String getAccessType() {
            return this.accessType;
        }

        /**
         * @return isLoginByCipherParam
         */
        public String getIsLoginByCipherParam() {
            return this.isLoginByCipherParam;
        }

        /**
         * @return preferVpcAccess
         */
        public Boolean getPreferVpcAccess() {
            return this.preferVpcAccess;
        }

        /**
         * @return tenantAlias
         */
        public String getTenantAlias() {
            return this.tenantAlias;
        }

        /**
         * @return vpcAccessAddress
         */
        public String getVpcAccessAddress() {
            return this.vpcAccessAddress;
        }

        public static final class Builder {
            private String accessType; 
            private String isLoginByCipherParam; 
            private Boolean preferVpcAccess; 
            private String tenantAlias; 
            private String vpcAccessAddress; 

            private Builder() {
            } 

            private Builder(TenantAliasInfo model) {
                this.accessType = model.accessType;
                this.isLoginByCipherParam = model.isLoginByCipherParam;
                this.preferVpcAccess = model.preferVpcAccess;
                this.tenantAlias = model.tenantAlias;
                this.vpcAccessAddress = model.vpcAccessAddress;
            } 

            /**
             * <p>The allowed network connectivity for the client.</p>
             * 
             * <strong>example:</strong>
             * <p>INTERNET</p>
             */
            public Builder accessType(String accessType) {
                this.accessType = accessType;
                return this;
            }

            /**
             * <p>Specifies whether to use ciphertext parameters for logon.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isLoginByCipherParam(String isLoginByCipherParam) {
                this.isLoginByCipherParam = isLoginByCipherParam;
                return this;
            }

            /**
             * <p>Specifies whether to prefer VPC access.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder preferVpcAccess(Boolean preferVpcAccess) {
                this.preferVpcAccess = preferVpcAccess;
                return this;
            }

            /**
             * <p>The enterprise identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>Or09****</p>
             */
            public Builder tenantAlias(String tenantAlias) {
                this.tenantAlias = tenantAlias;
                return this;
            }

            /**
             * <p>The VPC access address.</p>
             * 
             * <strong>example:</strong>
             * <p>client.example.com</p>
             */
            public Builder vpcAccessAddress(String vpcAccessAddress) {
                this.vpcAccessAddress = vpcAccessAddress;
                return this;
            }

            public TenantAliasInfo build() {
                return new TenantAliasInfo(this);
            } 

        } 

    }
}
