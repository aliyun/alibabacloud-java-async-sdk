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
 * {@link ManagedIdentityUserOAuthOptions} extends {@link TeaModel}
 *
 * <p>ManagedIdentityUserOAuthOptions</p>
 */
public class ManagedIdentityUserOAuthOptions extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("customParameters")
    private java.util.Map<String, ?> customParameters;

    @com.aliyun.core.annotation.NameInMap("scopes")
    private java.util.List<String> scopes;

    private ManagedIdentityUserOAuthOptions(Builder builder) {
        this.customParameters = builder.customParameters;
        this.scopes = builder.scopes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ManagedIdentityUserOAuthOptions create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return customParameters
     */
    public java.util.Map<String, ?> getCustomParameters() {
        return this.customParameters;
    }

    /**
     * @return scopes
     */
    public java.util.List<String> getScopes() {
        return this.scopes;
    }

    public static final class Builder {
        private java.util.Map<String, ?> customParameters; 
        private java.util.List<String> scopes; 

        private Builder() {
        } 

        private Builder(ManagedIdentityUserOAuthOptions model) {
            this.customParameters = model.customParameters;
            this.scopes = model.scopes;
        } 

        /**
         * <p>Additional non-sensitive parameters passed to the OAuth provider, keyed by parameter name. Supported names and value types are defined by the provider.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D">https://api.example.com&quot;}</a></p>
         */
        public Builder customParameters(java.util.Map<String, ?> customParameters) {
            this.customParameters = customParameters;
            return this;
        }

        /**
         * <p>OAuth scopes requested from this provider. Scope names and supported combinations are defined by the provider.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;openid&quot;,&quot;profile&quot;]</p>
         */
        public Builder scopes(java.util.List<String> scopes) {
            this.scopes = scopes;
            return this;
        }

        public ManagedIdentityUserOAuthOptions build() {
            return new ManagedIdentityUserOAuthOptions(this);
        } 

    } 

}
