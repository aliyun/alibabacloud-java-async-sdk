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
 * {@link UpdateSessionNetworkConfig} extends {@link TeaModel}
 *
 * <p>UpdateSessionNetworkConfig</p>
 */
public class UpdateSessionNetworkConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("allowOut")
    private java.util.List<String> allowOut;

    @com.aliyun.core.annotation.NameInMap("denyOut")
    private java.util.List<String> denyOut;

    @com.aliyun.core.annotation.NameInMap("managedIdentity")
    private UpdateSessionManagedIdentityConfig managedIdentity;

    @com.aliyun.core.annotation.NameInMap("rules")
    private java.util.Map<String, java.util.List<SessionNetworkRule>> rules;

    private UpdateSessionNetworkConfig(Builder builder) {
        this.allowOut = builder.allowOut;
        this.denyOut = builder.denyOut;
        this.managedIdentity = builder.managedIdentity;
        this.rules = builder.rules;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSessionNetworkConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allowOut
     */
    public java.util.List<String> getAllowOut() {
        return this.allowOut;
    }

    /**
     * @return denyOut
     */
    public java.util.List<String> getDenyOut() {
        return this.denyOut;
    }

    /**
     * @return managedIdentity
     */
    public UpdateSessionManagedIdentityConfig getManagedIdentity() {
        return this.managedIdentity;
    }

    /**
     * @return rules
     */
    public java.util.Map<String, java.util.List<SessionNetworkRule>> getRules() {
        return this.rules;
    }

    public static final class Builder {
        private java.util.List<String> allowOut; 
        private java.util.List<String> denyOut; 
        private UpdateSessionManagedIdentityConfig managedIdentity; 
        private java.util.Map<String, java.util.List<SessionNetworkRule>> rules; 

        private Builder() {
        } 

        private Builder(UpdateSessionNetworkConfig model) {
            this.allowOut = model.allowOut;
            this.denyOut = model.denyOut;
            this.managedIdentity = model.managedIdentity;
            this.rules = model.rules;
        } 

        /**
         * <p>Allowed outbound destinations. Entries may be IP addresses, CIDR blocks, exact domains, or domains with a left-most wildcard label such as *.example.com. Allow rules take precedence over deny rules.</p>
         */
        public Builder allowOut(java.util.List<String> allowOut) {
            this.allowOut = allowOut;
            return this;
        }

        /**
         * <p>Denied outbound destinations. Entries accept the same IP, CIDR, and domain formats as allowOut. A matching allow rule takes precedence over a deny rule.</p>
         */
        public Builder denyOut(java.util.List<String> denyOut) {
            this.denyOut = denyOut;
            return this;
        }

        /**
         * <p>Updates OAuth provider options and user identity for an existing managed identity. Supports m2mOptions, userFederationOptions, userToken and userId through oauth. Workload identity name and role settings cannot be updated.</p>
         */
        public Builder managedIdentity(UpdateSessionManagedIdentityConfig managedIdentity) {
            this.managedIdentity = managedIdentity;
            return this;
        }

        /**
         * <p>The request transform rules configured by exact target host. If omitted, existing rules are retained. An empty object clears the rules, and a non-empty object replaces them entirely. Null is not supported. transform.headers and transform.headerValueReplacements are supported.</p>
         */
        public Builder rules(java.util.Map<String, java.util.List<SessionNetworkRule>> rules) {
            this.rules = rules;
            return this;
        }

        public UpdateSessionNetworkConfig build() {
            return new UpdateSessionNetworkConfig(this);
        } 

    } 

}
