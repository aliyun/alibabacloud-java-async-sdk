// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link ThirdApp} extends {@link TeaModel}
 *
 * <p>ThirdApp</p>
 */
public class ThirdApp extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppKey")
    private String appKey;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("OidcSsoConfig")
    private OidcSsoConfig oidcSsoConfig;

    @com.aliyun.core.annotation.NameInMap("Secrets")
    private java.util.List<Secrets> secrets;

    private ThirdApp(Builder builder) {
        this.appKey = builder.appKey;
        this.name = builder.name;
        this.oidcSsoConfig = builder.oidcSsoConfig;
        this.secrets = builder.secrets;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ThirdApp create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appKey
     */
    public String getAppKey() {
        return this.appKey;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return oidcSsoConfig
     */
    public OidcSsoConfig getOidcSsoConfig() {
        return this.oidcSsoConfig;
    }

    /**
     * @return secrets
     */
    public java.util.List<Secrets> getSecrets() {
        return this.secrets;
    }

    public static final class Builder {
        private String appKey; 
        private String name; 
        private OidcSsoConfig oidcSsoConfig; 
        private java.util.List<Secrets> secrets; 

        private Builder() {
        } 

        private Builder(ThirdApp model) {
            this.appKey = model.appKey;
            this.name = model.name;
            this.oidcSsoConfig = model.oidcSsoConfig;
            this.secrets = model.secrets;
        } 

        /**
         * <p>The application ID.</p>
         * 
         * <strong>example:</strong>
         * <p>app-example</p>
         */
        public Builder appKey(String appKey) {
            this.appKey = appKey;
            return this;
        }

        /**
         * <p>The application name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample business application</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The OIDC configuration.</p>
         */
        public Builder oidcSsoConfig(OidcSsoConfig oidcSsoConfig) {
            this.oidcSsoConfig = oidcSsoConfig;
            return this;
        }

        /**
         * <p>The secrets.</p>
         */
        public Builder secrets(java.util.List<Secrets> secrets) {
            this.secrets = secrets;
            return this;
        }

        public ThirdApp build() {
            return new ThirdApp(this);
        } 

    } 

    /**
     * 
     * {@link ThirdApp} extends {@link TeaModel}
     *
     * <p>ThirdApp</p>
     */
    public static class Endpoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthorizationEndpoint")
        private String authorizationEndpoint;

        @com.aliyun.core.annotation.NameInMap("DiscoveryEndpoint")
        private String discoveryEndpoint;

        @com.aliyun.core.annotation.NameInMap("GuestAuthorizationEndpoint")
        private String guestAuthorizationEndpoint;

        @com.aliyun.core.annotation.NameInMap("Issuer")
        private String issuer;

        @com.aliyun.core.annotation.NameInMap("JwksEndpoint")
        private String jwksEndpoint;

        @com.aliyun.core.annotation.NameInMap("LogoutEndpoint")
        private String logoutEndpoint;

        @com.aliyun.core.annotation.NameInMap("RevokeEndpoint")
        private String revokeEndpoint;

        @com.aliyun.core.annotation.NameInMap("TokenEndpoint")
        private String tokenEndpoint;

        @com.aliyun.core.annotation.NameInMap("UserinfoEndpoint")
        private String userinfoEndpoint;

        private Endpoints(Builder builder) {
            this.authorizationEndpoint = builder.authorizationEndpoint;
            this.discoveryEndpoint = builder.discoveryEndpoint;
            this.guestAuthorizationEndpoint = builder.guestAuthorizationEndpoint;
            this.issuer = builder.issuer;
            this.jwksEndpoint = builder.jwksEndpoint;
            this.logoutEndpoint = builder.logoutEndpoint;
            this.revokeEndpoint = builder.revokeEndpoint;
            this.tokenEndpoint = builder.tokenEndpoint;
            this.userinfoEndpoint = builder.userinfoEndpoint;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Endpoints create() {
            return builder().build();
        }

        /**
         * @return authorizationEndpoint
         */
        public String getAuthorizationEndpoint() {
            return this.authorizationEndpoint;
        }

        /**
         * @return discoveryEndpoint
         */
        public String getDiscoveryEndpoint() {
            return this.discoveryEndpoint;
        }

        /**
         * @return guestAuthorizationEndpoint
         */
        public String getGuestAuthorizationEndpoint() {
            return this.guestAuthorizationEndpoint;
        }

        /**
         * @return issuer
         */
        public String getIssuer() {
            return this.issuer;
        }

        /**
         * @return jwksEndpoint
         */
        public String getJwksEndpoint() {
            return this.jwksEndpoint;
        }

        /**
         * @return logoutEndpoint
         */
        public String getLogoutEndpoint() {
            return this.logoutEndpoint;
        }

        /**
         * @return revokeEndpoint
         */
        public String getRevokeEndpoint() {
            return this.revokeEndpoint;
        }

        /**
         * @return tokenEndpoint
         */
        public String getTokenEndpoint() {
            return this.tokenEndpoint;
        }

        /**
         * @return userinfoEndpoint
         */
        public String getUserinfoEndpoint() {
            return this.userinfoEndpoint;
        }

        public static final class Builder {
            private String authorizationEndpoint; 
            private String discoveryEndpoint; 
            private String guestAuthorizationEndpoint; 
            private String issuer; 
            private String jwksEndpoint; 
            private String logoutEndpoint; 
            private String revokeEndpoint; 
            private String tokenEndpoint; 
            private String userinfoEndpoint; 

            private Builder() {
            } 

            private Builder(Endpoints model) {
                this.authorizationEndpoint = model.authorizationEndpoint;
                this.discoveryEndpoint = model.discoveryEndpoint;
                this.guestAuthorizationEndpoint = model.guestAuthorizationEndpoint;
                this.issuer = model.issuer;
                this.jwksEndpoint = model.jwksEndpoint;
                this.logoutEndpoint = model.logoutEndpoint;
                this.revokeEndpoint = model.revokeEndpoint;
                this.tokenEndpoint = model.tokenEndpoint;
                this.userinfoEndpoint = model.userinfoEndpoint;
            } 

            /**
             * <p>The authorization endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://eds-local.wuying.aliyuncs.com/login">https://eds-local.wuying.aliyuncs.com/login</a></p>
             */
            public Builder authorizationEndpoint(String authorizationEndpoint) {
                this.authorizationEndpoint = authorizationEndpoint;
                return this;
            }

            /**
             * <p>The discovery endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/app/app-example/oidc/.well-known/openid-configuration">https://example.com/app/app-example/oidc/.well-known/openid-configuration</a></p>
             */
            public Builder discoveryEndpoint(String discoveryEndpoint) {
                this.discoveryEndpoint = discoveryEndpoint;
                return this;
            }

            /**
             * <p>The guest authorization endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://eds-local.wuying.aliyuncs.com/authorize_native">https://eds-local.wuying.aliyuncs.com/authorize_native</a></p>
             */
            public Builder guestAuthorizationEndpoint(String guestAuthorizationEndpoint) {
                this.guestAuthorizationEndpoint = guestAuthorizationEndpoint;
                return this;
            }

            /**
             * <p>Issuer</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/app/login/app-example/oidc">https://example.com/app/login/app-example/oidc</a></p>
             */
            public Builder issuer(String issuer) {
                this.issuer = issuer;
                return this;
            }

            /**
             * <p>The signature public key endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/app/login/app-example/oidc/jwks">https://example.com/app/login/app-example/oidc/jwks</a></p>
             */
            public Builder jwksEndpoint(String jwksEndpoint) {
                this.jwksEndpoint = jwksEndpoint;
                return this;
            }

            /**
             * <p>The logout endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/app/login/app-example/oidc/logout">https://example.com/app/login/app-example/oidc/logout</a></p>
             */
            public Builder logoutEndpoint(String logoutEndpoint) {
                this.logoutEndpoint = logoutEndpoint;
                return this;
            }

            /**
             * <p>The revocation endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/app/login/app-example/oidc/revoke">https://example.com/app/login/app-example/oidc/revoke</a></p>
             */
            public Builder revokeEndpoint(String revokeEndpoint) {
                this.revokeEndpoint = revokeEndpoint;
                return this;
            }

            /**
             * <p>The token endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/app/login/app-example/oidc/token">https://example.com/app/login/app-example/oidc/token</a></p>
             */
            public Builder tokenEndpoint(String tokenEndpoint) {
                this.tokenEndpoint = tokenEndpoint;
                return this;
            }

            /**
             * <p>The user information endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/app/login/app-example/oidc/userinfo">https://example.com/app/login/app-example/oidc/userinfo</a></p>
             */
            public Builder userinfoEndpoint(String userinfoEndpoint) {
                this.userinfoEndpoint = userinfoEndpoint;
                return this;
            }

            public Endpoints build() {
                return new Endpoints(this);
            } 

        } 

    }
    /**
     * 
     * {@link ThirdApp} extends {@link TeaModel}
     *
     * <p>ThirdApp</p>
     */
    public static class OidcSsoConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessTokenEffectiveTime")
        private Integer accessTokenEffectiveTime;

        @com.aliyun.core.annotation.NameInMap("CodeEffectiveTime")
        private Integer codeEffectiveTime;

        @com.aliyun.core.annotation.NameInMap("EnableAuthLogin")
        private Boolean enableAuthLogin;

        @com.aliyun.core.annotation.NameInMap("Endpoints")
        private Endpoints endpoints;

        @com.aliyun.core.annotation.NameInMap("GrantScopes")
        private java.util.List<String> grantScopes;

        @com.aliyun.core.annotation.NameInMap("GrantTypes")
        private java.util.List<String> grantTypes;

        @com.aliyun.core.annotation.NameInMap("IdTokenAlgorithmType")
        private String idTokenAlgorithmType;

        @com.aliyun.core.annotation.NameInMap("IdTokenEffectiveTime")
        private Integer idTokenEffectiveTime;

        @com.aliyun.core.annotation.NameInMap("RedirectUris")
        private java.util.List<String> redirectUris;

        @com.aliyun.core.annotation.NameInMap("RefreshTokenEffective")
        private Integer refreshTokenEffective;

        private OidcSsoConfig(Builder builder) {
            this.accessTokenEffectiveTime = builder.accessTokenEffectiveTime;
            this.codeEffectiveTime = builder.codeEffectiveTime;
            this.enableAuthLogin = builder.enableAuthLogin;
            this.endpoints = builder.endpoints;
            this.grantScopes = builder.grantScopes;
            this.grantTypes = builder.grantTypes;
            this.idTokenAlgorithmType = builder.idTokenAlgorithmType;
            this.idTokenEffectiveTime = builder.idTokenEffectiveTime;
            this.redirectUris = builder.redirectUris;
            this.refreshTokenEffective = builder.refreshTokenEffective;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OidcSsoConfig create() {
            return builder().build();
        }

        /**
         * @return accessTokenEffectiveTime
         */
        public Integer getAccessTokenEffectiveTime() {
            return this.accessTokenEffectiveTime;
        }

        /**
         * @return codeEffectiveTime
         */
        public Integer getCodeEffectiveTime() {
            return this.codeEffectiveTime;
        }

        /**
         * @return enableAuthLogin
         */
        public Boolean getEnableAuthLogin() {
            return this.enableAuthLogin;
        }

        /**
         * @return endpoints
         */
        public Endpoints getEndpoints() {
            return this.endpoints;
        }

        /**
         * @return grantScopes
         */
        public java.util.List<String> getGrantScopes() {
            return this.grantScopes;
        }

        /**
         * @return grantTypes
         */
        public java.util.List<String> getGrantTypes() {
            return this.grantTypes;
        }

        /**
         * @return idTokenAlgorithmType
         */
        public String getIdTokenAlgorithmType() {
            return this.idTokenAlgorithmType;
        }

        /**
         * @return idTokenEffectiveTime
         */
        public Integer getIdTokenEffectiveTime() {
            return this.idTokenEffectiveTime;
        }

        /**
         * @return redirectUris
         */
        public java.util.List<String> getRedirectUris() {
            return this.redirectUris;
        }

        /**
         * @return refreshTokenEffective
         */
        public Integer getRefreshTokenEffective() {
            return this.refreshTokenEffective;
        }

        public static final class Builder {
            private Integer accessTokenEffectiveTime; 
            private Integer codeEffectiveTime; 
            private Boolean enableAuthLogin; 
            private Endpoints endpoints; 
            private java.util.List<String> grantScopes; 
            private java.util.List<String> grantTypes; 
            private String idTokenAlgorithmType; 
            private Integer idTokenEffectiveTime; 
            private java.util.List<String> redirectUris; 
            private Integer refreshTokenEffective; 

            private Builder() {
            } 

            private Builder(OidcSsoConfig model) {
                this.accessTokenEffectiveTime = model.accessTokenEffectiveTime;
                this.codeEffectiveTime = model.codeEffectiveTime;
                this.enableAuthLogin = model.enableAuthLogin;
                this.endpoints = model.endpoints;
                this.grantScopes = model.grantScopes;
                this.grantTypes = model.grantTypes;
                this.idTokenAlgorithmType = model.idTokenAlgorithmType;
                this.idTokenEffectiveTime = model.idTokenEffectiveTime;
                this.redirectUris = model.redirectUris;
                this.refreshTokenEffective = model.refreshTokenEffective;
            } 

            /**
             * <p>1</p>
             * 
             * <strong>example:</strong>
             * <p>1200</p>
             */
            public Builder accessTokenEffectiveTime(Integer accessTokenEffectiveTime) {
                this.accessTokenEffectiveTime = accessTokenEffectiveTime;
                return this;
            }

            /**
             * <p>1</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder codeEffectiveTime(Integer codeEffectiveTime) {
                this.codeEffectiveTime = codeEffectiveTime;
                return this;
            }

            /**
             * <p>Specifies whether authorization logon is enabled.</p>
             */
            public Builder enableAuthLogin(Boolean enableAuthLogin) {
                this.enableAuthLogin = enableAuthLogin;
                return this;
            }

            /**
             * <p>The domain name.</p>
             */
            public Builder endpoints(Endpoints endpoints) {
                this.endpoints = endpoints;
                return this;
            }

            /**
             * <p>The authorization.</p>
             */
            public Builder grantScopes(java.util.List<String> grantScopes) {
                this.grantScopes = grantScopes;
                return this;
            }

            /**
             * <p>The type.</p>
             */
            public Builder grantTypes(java.util.List<String> grantTypes) {
                this.grantTypes = grantTypes;
                return this;
            }

            /**
             * <p>The signature type.</p>
             * 
             * <strong>example:</strong>
             * <p>RSA-SHA256</p>
             */
            public Builder idTokenAlgorithmType(String idTokenAlgorithmType) {
                this.idTokenAlgorithmType = idTokenAlgorithmType;
                return this;
            }

            /**
             * <p>1</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder idTokenEffectiveTime(Integer idTokenEffectiveTime) {
                this.idTokenEffectiveTime = idTokenEffectiveTime;
                return this;
            }

            /**
             * <p>The URI whitelist.</p>
             */
            public Builder redirectUris(java.util.List<String> redirectUris) {
                this.redirectUris = redirectUris;
                return this;
            }

            /**
             * <p>1</p>
             * 
             * <strong>example:</strong>
             * <p>86400</p>
             */
            public Builder refreshTokenEffective(Integer refreshTokenEffective) {
                this.refreshTokenEffective = refreshTokenEffective;
                return this;
            }

            public OidcSsoConfig build() {
                return new OidcSsoConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ThirdApp} extends {@link TeaModel}
     *
     * <p>ThirdApp</p>
     */
    public static class Secrets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Enable")
        private Boolean enable;

        @com.aliyun.core.annotation.NameInMap("Secret")
        private String secret;

        private Secrets(Builder builder) {
            this.enable = builder.enable;
            this.secret = builder.secret;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Secrets create() {
            return builder().build();
        }

        /**
         * @return enable
         */
        public Boolean getEnable() {
            return this.enable;
        }

        /**
         * @return secret
         */
        public String getSecret() {
            return this.secret;
        }

        public static final class Builder {
            private Boolean enable; 
            private String secret; 

            private Builder() {
            } 

            private Builder(Secrets model) {
                this.enable = model.enable;
                this.secret = model.secret;
            } 

            /**
             * <p>Specifies whether the secret is enabled.</p>
             */
            public Builder enable(Boolean enable) {
                this.enable = enable;
                return this;
            }

            /**
             * <p>The ciphertext.</p>
             * 
             * <strong>example:</strong>
             * <p>A1b2C3d4E5f6G7****j0K1l2M3n4O5p6</p>
             */
            public Builder secret(String secret) {
                this.secret = secret;
                return this;
            }

            public Secrets build() {
                return new Secrets(this);
            } 

        } 

    }
}
