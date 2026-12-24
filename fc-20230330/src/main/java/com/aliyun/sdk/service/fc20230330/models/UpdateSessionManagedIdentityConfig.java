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
 * {@link UpdateSessionManagedIdentityConfig} extends {@link TeaModel}
 *
 * <p>UpdateSessionManagedIdentityConfig</p>
 */
public class UpdateSessionManagedIdentityConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("oauth")
    private UpdateSessionManagedIdentityOAuthConfig oauth;

    private UpdateSessionManagedIdentityConfig(Builder builder) {
        this.oauth = builder.oauth;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSessionManagedIdentityConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return oauth
     */
    public UpdateSessionManagedIdentityOAuthConfig getOauth() {
        return this.oauth;
    }

    public static final class Builder {
        private UpdateSessionManagedIdentityOAuthConfig oauth; 

        private Builder() {
        } 

        private Builder(UpdateSessionManagedIdentityConfig model) {
            this.oauth = model.oauth;
        } 

        /**
         * <p>The OAuth provider option tables and user identity to update. Omitted tables retain their current values. Empty objects clear them. Non-empty objects replace the corresponding table.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;m2mOptions&quot;:{},&quot;userId&quot;:&quot;user-12345&quot;}</p>
         */
        public Builder oauth(UpdateSessionManagedIdentityOAuthConfig oauth) {
            this.oauth = oauth;
            return this;
        }

        public UpdateSessionManagedIdentityConfig build() {
            return new UpdateSessionManagedIdentityConfig(this);
        } 

    } 

}
