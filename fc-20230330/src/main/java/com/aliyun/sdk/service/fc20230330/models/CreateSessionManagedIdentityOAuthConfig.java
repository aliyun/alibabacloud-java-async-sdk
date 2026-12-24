// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.fc20230330.models;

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
 * {@link CreateSessionManagedIdentityOAuthConfig} extends {@link TeaModel}
 *
 * <p>CreateSessionManagedIdentityOAuthConfig</p>
 */
public class CreateSessionManagedIdentityOAuthConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("authorizationContext")
    private ManagedIdentityOAuthAuthorizationContext authorizationContext;

    @com.aliyun.core.annotation.NameInMap("m2mOptions")
    private java.util.Map<String, ManagedIdentityOAuthOptions> m2mOptions;

    @com.aliyun.core.annotation.NameInMap("userFederationOptions")
    private java.util.Map<String, ManagedIdentityUserOAuthOptions> userFederationOptions;

    @com.aliyun.core.annotation.NameInMap("userId")
    private String userId;

    @com.aliyun.core.annotation.NameInMap("userToken")
    private String userToken;

    private CreateSessionManagedIdentityOAuthConfig(Builder builder) {
        this.authorizationContext = builder.authorizationContext;
        this.m2mOptions = builder.m2mOptions;
        this.userFederationOptions = builder.userFederationOptions;
        this.userId = builder.userId;
        this.userToken = builder.userToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionManagedIdentityOAuthConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authorizationContext
     */
    public ManagedIdentityOAuthAuthorizationContext getAuthorizationContext() {
        return this.authorizationContext;
    }

    /**
     * @return m2mOptions
     */
    public java.util.Map<String, ManagedIdentityOAuthOptions> getM2mOptions() {
        return this.m2mOptions;
    }

    /**
     * @return userFederationOptions
     */
    public java.util.Map<String, ManagedIdentityUserOAuthOptions> getUserFederationOptions() {
        return this.userFederationOptions;
    }

    /**
     * @return userId
     */
    public String getUserId() {
        return this.userId;
    }

    /**
     * @return userToken
     */
    public String getUserToken() {
        return this.userToken;
    }

    public static final class Builder {
        private ManagedIdentityOAuthAuthorizationContext authorizationContext; 
        private java.util.Map<String, ManagedIdentityOAuthOptions> m2mOptions; 
        private java.util.Map<String, ManagedIdentityUserOAuthOptions> userFederationOptions; 
        private String userId; 
        private String userToken; 

        private Builder() {
        } 

        private Builder(CreateSessionManagedIdentityOAuthConfig model) {
            this.authorizationContext = model.authorizationContext;
            this.m2mOptions = model.m2mOptions;
            this.userFederationOptions = model.userFederationOptions;
            this.userId = model.userId;
            this.userToken = model.userToken;
        } 

        /**
         * <p>The optional request-only authorization context for user-delegated OAuth with session binding enabled. Omit or pass null when not supplied. An empty object is invalid. It is not persisted or returned by read APIs. If user authorization is required, creation fails without creating a session and returns all required authorization URLs. Complete authorization before retrying.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;callbackUrl&quot;:&quot;<a href="https://customer.example.com/oauth/callback%22,%22state%22:%22example-state-7c318db61db44ea1%22%7D">https://customer.example.com/oauth/callback&quot;,&quot;state&quot;:&quot;example-state-7c318db61db44ea1&quot;}</a></p>
         */
        public Builder authorizationContext(ManagedIdentityOAuthAuthorizationContext authorizationContext) {
            this.authorizationContext = authorizationContext;
            return this;
        }

        /**
         * <p>Per-provider M2M (2LO) OAuth options keyed by resource credential provider name. Each entry configures the scopes and customParameters passed to the provider.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;example-m2m-provider&quot;:{&quot;scopes&quot;:[&quot;read&quot;],&quot;customParameters&quot;:{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D%7D%7D">https://api.example.com&quot;}}}</a></p>
         */
        public Builder m2mOptions(java.util.Map<String, ManagedIdentityOAuthOptions> m2mOptions) {
            this.m2mOptions = m2mOptions;
            return this;
        }

        /**
         * <p>Per-provider user-delegated (USER_FEDERATION / 3LO) OAuth options keyed by resource credential provider name. Each entry configures the scopes and customParameters passed to the provider.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;example-user-provider&quot;:{&quot;scopes&quot;:[&quot;openid&quot;,&quot;profile&quot;],&quot;customParameters&quot;:{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D%7D%7D">https://api.example.com&quot;}}}</a></p>
         */
        public Builder userFederationOptions(java.util.Map<String, ManagedIdentityUserOAuthOptions> userFederationOptions) {
            this.userFederationOptions = userFederationOptions;
            return this;
        }

        /**
         * <p>The authenticated customer backend&quot;s stable, case-sensitive user ID. Mutually exclusive with userToken. Never returned by Session read APIs.</p>
         * 
         * <strong>example:</strong>
         * <p>user-12345</p>
         */
        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        /**
         * <p>The user JWT without a Bearer prefix. It is mutually exclusive with userId. It is never returned by session read APIs. The example shows the JWT format only. Use a valid JWT from the configured identity provider.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJ1c2VyLTEyMzQ1In0.ZXhhbXBsZS1zaWduYXR1cmU</p>
         */
        public Builder userToken(String userToken) {
            this.userToken = userToken;
            return this;
        }

        public CreateSessionManagedIdentityOAuthConfig build() {
            return new CreateSessionManagedIdentityOAuthConfig(this);
        } 

    } 

}
