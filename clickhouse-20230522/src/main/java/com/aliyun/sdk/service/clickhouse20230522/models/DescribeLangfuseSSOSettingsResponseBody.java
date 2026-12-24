// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.clickhouse20230522.models;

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
 * {@link DescribeLangfuseSSOSettingsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeLangfuseSSOSettingsResponseBody</p>
 */
public class DescribeLangfuseSSOSettingsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeLangfuseSSOSettingsResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeLangfuseSSOSettingsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeLangfuseSSOSettingsResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>F5178C10-1407-4987-9133-DE4DC9119F75</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeLangfuseSSOSettingsResponseBody build() {
            return new DescribeLangfuseSSOSettingsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeLangfuseSSOSettingsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeLangfuseSSOSettingsResponseBody</p>
     */
    public static class SsoConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthAllowAccountLinking")
        private String authAllowAccountLinking;

        @com.aliyun.core.annotation.NameInMap("AuthChecks")
        private String authChecks;

        @com.aliyun.core.annotation.NameInMap("AuthDomainsWithSSOEnforcement")
        private String authDomainsWithSSOEnforcement;

        @com.aliyun.core.annotation.NameInMap("AuthType")
        private String authType;

        @com.aliyun.core.annotation.NameInMap("AuthUrl")
        private String authUrl;

        @com.aliyun.core.annotation.NameInMap("ClientAuthMethod")
        private String clientAuthMethod;

        @com.aliyun.core.annotation.NameInMap("ClientID")
        private String clientID;

        @com.aliyun.core.annotation.NameInMap("EmailClaim")
        private String emailClaim;

        @com.aliyun.core.annotation.NameInMap("EnableSSOAuth")
        private String enableSSOAuth;

        @com.aliyun.core.annotation.NameInMap("IdToken")
        private String idToken;

        @com.aliyun.core.annotation.NameInMap("Issuer")
        private String issuer;

        @com.aliyun.core.annotation.NameInMap("NameClaim")
        private String nameClaim;

        @com.aliyun.core.annotation.NameInMap("Scope")
        private String scope;

        @com.aliyun.core.annotation.NameInMap("SsoConfigId")
        private String ssoConfigId;

        @com.aliyun.core.annotation.NameInMap("SsoConfigName")
        private String ssoConfigName;

        @com.aliyun.core.annotation.NameInMap("SubClaim")
        private String subClaim;

        @com.aliyun.core.annotation.NameInMap("TokenUrl")
        private String tokenUrl;

        @com.aliyun.core.annotation.NameInMap("UserInfoUrl")
        private String userInfoUrl;

        private SsoConfigs(Builder builder) {
            this.authAllowAccountLinking = builder.authAllowAccountLinking;
            this.authChecks = builder.authChecks;
            this.authDomainsWithSSOEnforcement = builder.authDomainsWithSSOEnforcement;
            this.authType = builder.authType;
            this.authUrl = builder.authUrl;
            this.clientAuthMethod = builder.clientAuthMethod;
            this.clientID = builder.clientID;
            this.emailClaim = builder.emailClaim;
            this.enableSSOAuth = builder.enableSSOAuth;
            this.idToken = builder.idToken;
            this.issuer = builder.issuer;
            this.nameClaim = builder.nameClaim;
            this.scope = builder.scope;
            this.ssoConfigId = builder.ssoConfigId;
            this.ssoConfigName = builder.ssoConfigName;
            this.subClaim = builder.subClaim;
            this.tokenUrl = builder.tokenUrl;
            this.userInfoUrl = builder.userInfoUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SsoConfigs create() {
            return builder().build();
        }

        /**
         * @return authAllowAccountLinking
         */
        public String getAuthAllowAccountLinking() {
            return this.authAllowAccountLinking;
        }

        /**
         * @return authChecks
         */
        public String getAuthChecks() {
            return this.authChecks;
        }

        /**
         * @return authDomainsWithSSOEnforcement
         */
        public String getAuthDomainsWithSSOEnforcement() {
            return this.authDomainsWithSSOEnforcement;
        }

        /**
         * @return authType
         */
        public String getAuthType() {
            return this.authType;
        }

        /**
         * @return authUrl
         */
        public String getAuthUrl() {
            return this.authUrl;
        }

        /**
         * @return clientAuthMethod
         */
        public String getClientAuthMethod() {
            return this.clientAuthMethod;
        }

        /**
         * @return clientID
         */
        public String getClientID() {
            return this.clientID;
        }

        /**
         * @return emailClaim
         */
        public String getEmailClaim() {
            return this.emailClaim;
        }

        /**
         * @return enableSSOAuth
         */
        public String getEnableSSOAuth() {
            return this.enableSSOAuth;
        }

        /**
         * @return idToken
         */
        public String getIdToken() {
            return this.idToken;
        }

        /**
         * @return issuer
         */
        public String getIssuer() {
            return this.issuer;
        }

        /**
         * @return nameClaim
         */
        public String getNameClaim() {
            return this.nameClaim;
        }

        /**
         * @return scope
         */
        public String getScope() {
            return this.scope;
        }

        /**
         * @return ssoConfigId
         */
        public String getSsoConfigId() {
            return this.ssoConfigId;
        }

        /**
         * @return ssoConfigName
         */
        public String getSsoConfigName() {
            return this.ssoConfigName;
        }

        /**
         * @return subClaim
         */
        public String getSubClaim() {
            return this.subClaim;
        }

        /**
         * @return tokenUrl
         */
        public String getTokenUrl() {
            return this.tokenUrl;
        }

        /**
         * @return userInfoUrl
         */
        public String getUserInfoUrl() {
            return this.userInfoUrl;
        }

        public static final class Builder {
            private String authAllowAccountLinking; 
            private String authChecks; 
            private String authDomainsWithSSOEnforcement; 
            private String authType; 
            private String authUrl; 
            private String clientAuthMethod; 
            private String clientID; 
            private String emailClaim; 
            private String enableSSOAuth; 
            private String idToken; 
            private String issuer; 
            private String nameClaim; 
            private String scope; 
            private String ssoConfigId; 
            private String ssoConfigName; 
            private String subClaim; 
            private String tokenUrl; 
            private String userInfoUrl; 

            private Builder() {
            } 

            private Builder(SsoConfigs model) {
                this.authAllowAccountLinking = model.authAllowAccountLinking;
                this.authChecks = model.authChecks;
                this.authDomainsWithSSOEnforcement = model.authDomainsWithSSOEnforcement;
                this.authType = model.authType;
                this.authUrl = model.authUrl;
                this.clientAuthMethod = model.clientAuthMethod;
                this.clientID = model.clientID;
                this.emailClaim = model.emailClaim;
                this.enableSSOAuth = model.enableSSOAuth;
                this.idToken = model.idToken;
                this.issuer = model.issuer;
                this.nameClaim = model.nameClaim;
                this.scope = model.scope;
                this.ssoConfigId = model.ssoConfigId;
                this.ssoConfigName = model.ssoConfigName;
                this.subClaim = model.subClaim;
                this.tokenUrl = model.tokenUrl;
                this.userInfoUrl = model.userInfoUrl;
            } 

            /**
             * <p>Indicates whether accounts registered with the same email address through different methods can be merged into a single account.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder authAllowAccountLinking(String authAllowAccountLinking) {
                this.authAllowAccountLinking = authAllowAccountLinking;
                return this;
            }

            /**
             * <p>The authentication check parameter of the SSO configuration. Valid values: pkce, state, nonce, and none. Separate multiple values with commas (,).</p>
             * 
             * <strong>example:</strong>
             * <p>pkce,state</p>
             */
            public Builder authChecks(String authChecks) {
                this.authChecks = authChecks;
                return this;
            }

            /**
             * <p>The email address domains that require SSO logon. Separate multiple domains with commas (,).</p>
             * 
             * <strong>example:</strong>
             * <p>company1.com,company2.com</p>
             */
            public Builder authDomainsWithSSOEnforcement(String authDomainsWithSSOEnforcement) {
                this.authDomainsWithSSOEnforcement = authDomainsWithSSOEnforcement;
                return this;
            }

            /**
             * <p>The SSO authentication type. Valid values:</p>
             * <ul>
             * <li><strong>OIDC</strong></li>
             * <li><strong>OAUTH</strong></li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>OIDC</p>
             */
            public Builder authType(String authType) {
                this.authType = authType;
                return this;
            }

            /**
             * <p>The Auth URL parameter of the SSO configuration.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://0pmkjn****.com/authorize">https://0pmkjn****.com/authorize</a></p>
             */
            public Builder authUrl(String authUrl) {
                this.authUrl = authUrl;
                return this;
            }

            /**
             * <p>The client authentication method parameter of the SSO configuration. Valid values: client_secret_basic and client_secret_post.</p>
             * 
             * <strong>example:</strong>
             * <p>client_secret_basic</p>
             */
            public Builder clientAuthMethod(String clientAuthMethod) {
                this.clientAuthMethod = clientAuthMethod;
                return this;
            }

            /**
             * <p>The Client ID parameter of the SSO configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>24cf6d23*****</p>
             */
            public Builder clientID(String clientID) {
                this.clientID = clientID;
                return this;
            }

            /**
             * <p>The parameter in the response from the SSO endpoint used to retrieve the user&quot;s email address.</p>
             * 
             * <strong>example:</strong>
             * <p>email</p>
             */
            public Builder emailClaim(String emailClaim) {
                this.emailClaim = emailClaim;
                return this;
            }

            /**
             * <p>Indicates whether logon through this SSO configuration is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableSSOAuth(String enableSSOAuth) {
                this.enableSSOAuth = enableSSOAuth;
                return this;
            }

            /**
             * <p>Indicates whether the ID token is used. This parameter must be set to true for OIDC SSO logon.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder idToken(String idToken) {
                this.idToken = idToken;
                return this;
            }

            /**
             * <p>The Issuer URL parameter of the SSO configuration.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://0pmkjn****.com">https://0pmkjn****.com</a></p>
             */
            public Builder issuer(String issuer) {
                this.issuer = issuer;
                return this;
            }

            /**
             * <p>The parameter in the response from the SSO endpoint used to retrieve the username.</p>
             * 
             * <strong>example:</strong>
             * <p>name</p>
             */
            public Builder nameClaim(String nameClaim) {
                this.nameClaim = nameClaim;
                return this;
            }

            /**
             * <p>The scope parameter of the SSO configuration. Separate multiple values with spaces.</p>
             * 
             * <strong>example:</strong>
             * <p>openid email profile</p>
             */
            public Builder scope(String scope) {
                this.scope = scope;
                return this;
            }

            /**
             * <p>The ID of the SSO configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>sso_id</p>
             */
            public Builder ssoConfigId(String ssoConfigId) {
                this.ssoConfigId = ssoConfigId;
                return this;
            }

            /**
             * <p>The name of the SSO configuration. This name is displayed on the Langfuse UI logon page.</p>
             * 
             * <strong>example:</strong>
             * <p>SSO_Config_name</p>
             */
            public Builder ssoConfigName(String ssoConfigName) {
                this.ssoConfigName = ssoConfigName;
                return this;
            }

            /**
             * <p>The parameter in the response from the SSO endpoint used to retrieve the unique ID of the user.</p>
             * 
             * <strong>example:</strong>
             * <p>sub</p>
             */
            public Builder subClaim(String subClaim) {
                this.subClaim = subClaim;
                return this;
            }

            /**
             * <p>The Token URL parameter of the SSO configuration.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://0pmkjn****.com/token">https://0pmkjn****.com/token</a></p>
             */
            public Builder tokenUrl(String tokenUrl) {
                this.tokenUrl = tokenUrl;
                return this;
            }

            /**
             * <p>The User Info URL parameter of the SSO configuration.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://0pmkjn****.com/userinfo">https://0pmkjn****.com/userinfo</a></p>
             */
            public Builder userInfoUrl(String userInfoUrl) {
                this.userInfoUrl = userInfoUrl;
                return this;
            }

            public SsoConfigs build() {
                return new SsoConfigs(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeLangfuseSSOSettingsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeLangfuseSSOSettingsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SsoConfigs")
        private java.util.List<SsoConfigs> ssoConfigs;

        private Data(Builder builder) {
            this.ssoConfigs = builder.ssoConfigs;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return ssoConfigs
         */
        public java.util.List<SsoConfigs> getSsoConfigs() {
            return this.ssoConfigs;
        }

        public static final class Builder {
            private java.util.List<SsoConfigs> ssoConfigs; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.ssoConfigs = model.ssoConfigs;
            } 

            /**
             * <p>The list of SSO configurations.</p>
             */
            public Builder ssoConfigs(java.util.List<SsoConfigs> ssoConfigs) {
                this.ssoConfigs = ssoConfigs;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
