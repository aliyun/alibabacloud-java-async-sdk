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
 * {@link SessionResourceCredentialOptions} extends {@link TeaModel}
 *
 * <p>SessionResourceCredentialOptions</p>
 */
public class SessionResourceCredentialOptions extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("m2mOptions")
    private java.util.Map<String, ManagedIdentityOAuthOptions> m2mOptions;

    @com.aliyun.core.annotation.NameInMap("userFederationOptions")
    private java.util.Map<String, ManagedIdentityUserOAuthOptions> userFederationOptions;

    private SessionResourceCredentialOptions(Builder builder) {
        this.m2mOptions = builder.m2mOptions;
        this.userFederationOptions = builder.userFederationOptions;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SessionResourceCredentialOptions create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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

    public static final class Builder {
        private java.util.Map<String, ManagedIdentityOAuthOptions> m2mOptions; 
        private java.util.Map<String, ManagedIdentityUserOAuthOptions> userFederationOptions; 

        private Builder() {
        } 

        private Builder(SessionResourceCredentialOptions model) {
            this.m2mOptions = model.m2mOptions;
            this.userFederationOptions = model.userFederationOptions;
        } 

        /**
         * <p>Current effective, non-sensitive M2M OAuth options. An empty object means no additional options.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;example-m2m-provider&quot;:{&quot;scopes&quot;:[&quot;read&quot;],&quot;customParameters&quot;:{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D%7D%7D">https://api.example.com&quot;}}}</a></p>
         */
        public Builder m2mOptions(java.util.Map<String, ManagedIdentityOAuthOptions> m2mOptions) {
            this.m2mOptions = m2mOptions;
            return this;
        }

        /**
         * <p>Current effective, non-sensitive user-delegated OAuth options. An empty object means no additional options. User identity and tokens are never returned.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;example-user-provider&quot;:{&quot;scopes&quot;:[&quot;openid&quot;,&quot;profile&quot;],&quot;customParameters&quot;:{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D%7D%7D">https://api.example.com&quot;}}}</a></p>
         */
        public Builder userFederationOptions(java.util.Map<String, ManagedIdentityUserOAuthOptions> userFederationOptions) {
            this.userFederationOptions = userFederationOptions;
            return this;
        }

        public SessionResourceCredentialOptions build() {
            return new SessionResourceCredentialOptions(this);
        } 

    } 

}
