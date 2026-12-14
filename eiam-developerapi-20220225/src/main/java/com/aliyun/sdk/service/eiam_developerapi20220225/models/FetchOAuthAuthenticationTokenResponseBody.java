// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eiam_developerapi20220225.models;

import com.aliyun.sdk.gateway.eiam.dev.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.eiam.dev.models.*;

/**
 * 
 * {@link FetchOAuthAuthenticationTokenResponseBody} extends {@link TeaModel}
 *
 * <p>FetchOAuthAuthenticationTokenResponseBody</p>
 */
public class FetchOAuthAuthenticationTokenResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("authenticationTokenId")
    private String authenticationTokenId;

    @com.aliyun.core.annotation.NameInMap("authenticationTokenType")
    private String authenticationTokenType;

    @com.aliyun.core.annotation.NameInMap("consumerId")
    private String consumerId;

    @com.aliyun.core.annotation.NameInMap("consumerType")
    private String consumerType;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("creatorId")
    private String creatorId;

    @com.aliyun.core.annotation.NameInMap("creatorType")
    private String creatorType;

    @com.aliyun.core.annotation.NameInMap("credentialProviderId")
    private String credentialProviderId;

    @com.aliyun.core.annotation.NameInMap("expirationTime")
    private Long expirationTime;

    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("oauthAccessTokenContent")
    private OauthAccessTokenContent oauthAccessTokenContent;

    @com.aliyun.core.annotation.NameInMap("oauthAuthorizationSession")
    private OauthAuthorizationSession oauthAuthorizationSession;

    @com.aliyun.core.annotation.NameInMap("revoked")
    private Boolean revoked;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private Long updateTime;

    private FetchOAuthAuthenticationTokenResponseBody(Builder builder) {
        this.authenticationTokenId = builder.authenticationTokenId;
        this.authenticationTokenType = builder.authenticationTokenType;
        this.consumerId = builder.consumerId;
        this.consumerType = builder.consumerType;
        this.createTime = builder.createTime;
        this.creatorId = builder.creatorId;
        this.creatorType = builder.creatorType;
        this.credentialProviderId = builder.credentialProviderId;
        this.expirationTime = builder.expirationTime;
        this.instanceId = builder.instanceId;
        this.oauthAccessTokenContent = builder.oauthAccessTokenContent;
        this.oauthAuthorizationSession = builder.oauthAuthorizationSession;
        this.revoked = builder.revoked;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FetchOAuthAuthenticationTokenResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authenticationTokenId
     */
    public String getAuthenticationTokenId() {
        return this.authenticationTokenId;
    }

    /**
     * @return authenticationTokenType
     */
    public String getAuthenticationTokenType() {
        return this.authenticationTokenType;
    }

    /**
     * @return consumerId
     */
    public String getConsumerId() {
        return this.consumerId;
    }

    /**
     * @return consumerType
     */
    public String getConsumerType() {
        return this.consumerType;
    }

    /**
     * @return createTime
     */
    public Long getCreateTime() {
        return this.createTime;
    }

    /**
     * @return creatorId
     */
    public String getCreatorId() {
        return this.creatorId;
    }

    /**
     * @return creatorType
     */
    public String getCreatorType() {
        return this.creatorType;
    }

    /**
     * @return credentialProviderId
     */
    public String getCredentialProviderId() {
        return this.credentialProviderId;
    }

    /**
     * @return expirationTime
     */
    public Long getExpirationTime() {
        return this.expirationTime;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return oauthAccessTokenContent
     */
    public OauthAccessTokenContent getOauthAccessTokenContent() {
        return this.oauthAccessTokenContent;
    }

    /**
     * @return oauthAuthorizationSession
     */
    public OauthAuthorizationSession getOauthAuthorizationSession() {
        return this.oauthAuthorizationSession;
    }

    /**
     * @return revoked
     */
    public Boolean getRevoked() {
        return this.revoked;
    }

    /**
     * @return updateTime
     */
    public Long getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private String authenticationTokenId; 
        private String authenticationTokenType; 
        private String consumerId; 
        private String consumerType; 
        private Long createTime; 
        private String creatorId; 
        private String creatorType; 
        private String credentialProviderId; 
        private Long expirationTime; 
        private String instanceId; 
        private OauthAccessTokenContent oauthAccessTokenContent; 
        private OauthAuthorizationSession oauthAuthorizationSession; 
        private Boolean revoked; 
        private Long updateTime; 

        private Builder() {
        } 

        private Builder(FetchOAuthAuthenticationTokenResponseBody model) {
            this.authenticationTokenId = model.authenticationTokenId;
            this.authenticationTokenType = model.authenticationTokenType;
            this.consumerId = model.consumerId;
            this.consumerType = model.consumerType;
            this.createTime = model.createTime;
            this.creatorId = model.creatorId;
            this.creatorType = model.creatorType;
            this.credentialProviderId = model.credentialProviderId;
            this.expirationTime = model.expirationTime;
            this.instanceId = model.instanceId;
            this.oauthAccessTokenContent = model.oauthAccessTokenContent;
            this.oauthAuthorizationSession = model.oauthAuthorizationSession;
            this.revoked = model.revoked;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The authentication token ID.</p>
         * 
         * <strong>example:</strong>
         * <p>atntkn_01kqflm0sxxx8nmdc1cb5dskxxxxx</p>
         */
        public Builder authenticationTokenId(String authenticationTokenId) {
            this.authenticationTokenId = authenticationTokenId;
            return this;
        }

        /**
         * <p>The authentication token type.</p>
         * <blockquote>
         * <p>The value is fixed as <code>oauth_access_token</code>, which indicates an OAuth access token.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>oauth_access_token</p>
         */
        public Builder authenticationTokenType(String authenticationTokenType) {
            this.authenticationTokenType = authenticationTokenType;
            return this;
        }

        /**
         * <p>The consumer ID of the authentication token.</p>
         * 
         * <strong>example:</strong>
         * <p>app_ngtkgrrxxxxktg5eao6z4xxxxx</p>
         */
        public Builder consumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }

        /**
         * <p>The consumer type of the authentication token.</p>
         * 
         * <strong>example:</strong>
         * <p>application</p>
         */
        public Builder consumerType(String consumerType) {
            this.consumerType = consumerType;
            return this;
        }

        /**
         * <p>The time when the authentication token was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1649830225000</p>
         */
        public Builder createTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The creator ID of the authentication token.</p>
         * 
         * <strong>example:</strong>
         * <p>app_ngtkgrrxxxxktg5eao6z4xxxxx</p>
         */
        public Builder creatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }

        /**
         * <p>The creator type of the authentication token.</p>
         * 
         * <strong>example:</strong>
         * <p>application</p>
         */
        public Builder creatorType(String creatorType) {
            this.creatorType = creatorType;
            return this;
        }

        /**
         * <p>The credential provider ID.</p>
         * 
         * <strong>example:</strong>
         * <p>atp_01kr2cmj5gxxx4fvmls2e93dxxxxx</p>
         */
        public Builder credentialProviderId(String credentialProviderId) {
            this.credentialProviderId = credentialProviderId;
            return this;
        }

        /**
         * <p>The expiration time of the authentication token. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1772693568000</p>
         */
        public Builder expirationTime(Long expirationTime) {
            this.expirationTime = expirationTime;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The content of the OAuth access token.</p>
         */
        public Builder oauthAccessTokenContent(OauthAccessTokenContent oauthAccessTokenContent) {
            this.oauthAccessTokenContent = oauthAccessTokenContent;
            return this;
        }

        /**
         * <p>The authorization session of the OAuth user_federation flow. This parameter is returned during the initial authorization or when user interaction is required.</p>
         */
        public Builder oauthAuthorizationSession(OauthAuthorizationSession oauthAuthorizationSession) {
            this.oauthAuthorizationSession = oauthAuthorizationSession;
            return this;
        }

        /**
         * <p>Indicates whether the authentication token is revoked.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder revoked(Boolean revoked) {
            this.revoked = revoked;
            return this;
        }

        /**
         * <p>The time when the authentication token was updated. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1649830225000</p>
         */
        public Builder updateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public FetchOAuthAuthenticationTokenResponseBody build() {
            return new FetchOAuthAuthenticationTokenResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link FetchOAuthAuthenticationTokenResponseBody} extends {@link TeaModel}
     *
     * <p>FetchOAuthAuthenticationTokenResponseBody</p>
     */
    public static class OauthAccessTokenContent extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessTokenValue")
        private String accessTokenValue;

        @com.aliyun.core.annotation.NameInMap("scope")
        private String scope;

        @com.aliyun.core.annotation.NameInMap("tokenType")
        private String tokenType;

        private OauthAccessTokenContent(Builder builder) {
            this.accessTokenValue = builder.accessTokenValue;
            this.scope = builder.scope;
            this.tokenType = builder.tokenType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OauthAccessTokenContent create() {
            return builder().build();
        }

        /**
         * @return accessTokenValue
         */
        public String getAccessTokenValue() {
            return this.accessTokenValue;
        }

        /**
         * @return scope
         */
        public String getScope() {
            return this.scope;
        }

        /**
         * @return tokenType
         */
        public String getTokenType() {
            return this.tokenType;
        }

        public static final class Builder {
            private String accessTokenValue; 
            private String scope; 
            private String tokenType; 

            private Builder() {
            } 

            private Builder(OauthAccessTokenContent model) {
                this.accessTokenValue = model.accessTokenValue;
                this.scope = model.scope;
                this.tokenType = model.tokenType;
            } 

            /**
             * <p>The access_token field in the token endpoint response of the OAuth protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>DgEBAGP2xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
             */
            public Builder accessTokenValue(String accessTokenValue) {
                this.accessTokenValue = accessTokenValue;
                return this;
            }

            /**
             * <p>The scope field in the token endpoint response of the OAuth protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>example:test_01 example:test_02</p>
             */
            public Builder scope(String scope) {
                this.scope = scope;
                return this;
            }

            /**
             * <p>The token_type field in the token endpoint response of the OAuth protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>Bearer</p>
             */
            public Builder tokenType(String tokenType) {
                this.tokenType = tokenType;
                return this;
            }

            public OauthAccessTokenContent build() {
                return new OauthAccessTokenContent(this);
            } 

        } 

    }
    /**
     * 
     * {@link FetchOAuthAuthenticationTokenResponseBody} extends {@link TeaModel}
     *
     * <p>FetchOAuthAuthenticationTokenResponseBody</p>
     */
    public static class OauthAuthorizationSession extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("authorizationUrl")
        private String authorizationUrl;

        @com.aliyun.core.annotation.NameInMap("sessionId")
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("sessionStatus")
        private String sessionStatus;

        @com.aliyun.core.annotation.NameInMap("sessionUri")
        private String sessionUri;

        private OauthAuthorizationSession(Builder builder) {
            this.authorizationUrl = builder.authorizationUrl;
            this.sessionId = builder.sessionId;
            this.sessionStatus = builder.sessionStatus;
            this.sessionUri = builder.sessionUri;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OauthAuthorizationSession create() {
            return builder().build();
        }

        /**
         * @return authorizationUrl
         */
        public String getAuthorizationUrl() {
            return this.authorizationUrl;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return sessionStatus
         */
        public String getSessionStatus() {
            return this.sessionStatus;
        }

        /**
         * @return sessionUri
         */
        public String getSessionUri() {
            return this.sessionUri;
        }

        public static final class Builder {
            private String authorizationUrl; 
            private String sessionId; 
            private String sessionStatus; 
            private String sessionUri; 

            private Builder() {
            } 

            private Builder(OauthAuthorizationSession model) {
                this.authorizationUrl = model.authorizationUrl;
                this.sessionId = model.sessionId;
                this.sessionStatus = model.sessionStatus;
                this.sessionUri = model.sessionUri;
            } 

            /**
             * <p>The user authorization URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://login.dingtalk.com/oauth2/auth?client_id=">https://login.dingtalk.com/oauth2/auth?client_id=</a>...</p>
             */
            public Builder authorizationUrl(String authorizationUrl) {
                this.authorizationUrl = authorizationUrl;
                return this;
            }

            /**
             * <p>The authorization session ID.</p>
             * 
             * <strong>example:</strong>
             * <p>atpoas_01l6losojlojbbv01adsq56xxxxx</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>The authorization session status.</p>
             * 
             * <strong>example:</strong>
             * <p>pending</p>
             */
            public Builder sessionStatus(String sessionStatus) {
                this.sessionStatus = sessionStatus;
                return this;
            }

            /**
             * <p>The authorization session URI.</p>
             * 
             * <strong>example:</strong>
             * <p>urn:ietf:params:oauth:request_uri:atpoas_01l6ljnvrpc5niakl3gj3amxxxxxx</p>
             */
            public Builder sessionUri(String sessionUri) {
                this.sessionUri = sessionUri;
                return this;
            }

            public OauthAuthorizationSession build() {
                return new OauthAuthorizationSession(this);
            } 

        } 

    }
}
