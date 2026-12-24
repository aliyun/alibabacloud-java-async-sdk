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
 * {@link CreateSessionNetworkConfig} extends {@link TeaModel}
 *
 * <p>CreateSessionNetworkConfig</p>
 */
public class CreateSessionNetworkConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("allowOut")
    private java.util.List<String> allowOut;

    @com.aliyun.core.annotation.NameInMap("allowPublicTraffic")
    private Boolean allowPublicTraffic;

    @com.aliyun.core.annotation.NameInMap("denyOut")
    private java.util.List<String> denyOut;

    @com.aliyun.core.annotation.NameInMap("managedIdentity")
    private CreateSessionManagedIdentityConfig managedIdentity;

    @com.aliyun.core.annotation.NameInMap("maskRequestHost")
    private String maskRequestHost;

    @com.aliyun.core.annotation.NameInMap("resourceCredentialOptions")
    private SessionResourceCredentialOptions resourceCredentialOptions;

    @com.aliyun.core.annotation.NameInMap("rules")
    private java.util.Map<String, java.util.List<SessionNetworkRule>> rules;

    private CreateSessionNetworkConfig(Builder builder) {
        this.allowOut = builder.allowOut;
        this.allowPublicTraffic = builder.allowPublicTraffic;
        this.denyOut = builder.denyOut;
        this.managedIdentity = builder.managedIdentity;
        this.maskRequestHost = builder.maskRequestHost;
        this.resourceCredentialOptions = builder.resourceCredentialOptions;
        this.rules = builder.rules;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionNetworkConfig create() {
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
     * @return allowPublicTraffic
     */
    public Boolean getAllowPublicTraffic() {
        return this.allowPublicTraffic;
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
    public CreateSessionManagedIdentityConfig getManagedIdentity() {
        return this.managedIdentity;
    }

    /**
     * @return maskRequestHost
     */
    public String getMaskRequestHost() {
        return this.maskRequestHost;
    }

    /**
     * @return resourceCredentialOptions
     */
    public SessionResourceCredentialOptions getResourceCredentialOptions() {
        return this.resourceCredentialOptions;
    }

    /**
     * @return rules
     */
    public java.util.Map<String, java.util.List<SessionNetworkRule>> getRules() {
        return this.rules;
    }

    public static final class Builder {
        private java.util.List<String> allowOut; 
        private Boolean allowPublicTraffic; 
        private java.util.List<String> denyOut; 
        private CreateSessionManagedIdentityConfig managedIdentity; 
        private String maskRequestHost; 
        private SessionResourceCredentialOptions resourceCredentialOptions; 
        private java.util.Map<String, java.util.List<SessionNetworkRule>> rules; 

        private Builder() {
        } 

        private Builder(CreateSessionNetworkConfig model) {
            this.allowOut = model.allowOut;
            this.allowPublicTraffic = model.allowPublicTraffic;
            this.denyOut = model.denyOut;
            this.managedIdentity = model.managedIdentity;
            this.maskRequestHost = model.maskRequestHost;
            this.resourceCredentialOptions = model.resourceCredentialOptions;
            this.rules = model.rules;
        } 

        /**
         * <p>Allowed outbound destinations. Entries may be IP addresses, CIDR blocks, exact domains, or domains with a left-most wildcard label such as *.example.com. Allow rules take precedence over deny rules.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;api.example.com&quot;,&quot;10.0.0.0/8&quot;]</p>
         */
        public Builder allowOut(java.util.List<String> allowOut) {
            this.allowOut = allowOut;
            return this;
        }

        /**
         * <p>Specifies whether unauthenticated public traffic is allowed on the session ingress path. This parameter can only be set during creation. If omitted, the server default is used.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder allowPublicTraffic(Boolean allowPublicTraffic) {
            this.allowPublicTraffic = allowPublicTraffic;
            return this;
        }

        /**
         * <p>Denied outbound destinations. Entries accept the same IP, CIDR, and domain formats as allowOut. A matching allow rule takes precedence over a deny rule.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;blocked.example.com&quot;,&quot;192.168.0.0/16&quot;]</p>
         */
        public Builder denyOut(java.util.List<String> denyOut) {
            this.denyOut = denyOut;
            return this;
        }

        /**
         * <p>Managed identity configuration supplied at session creation, including the workload identity, signing settings, and optional OAuth configuration. This declaration is not echoed in Session responses.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workloadIdentityName&quot;:&quot;example-workload&quot;,&quot;role&quot;:{&quot;failStrategy&quot;:&quot;Block&quot;,&quot;domains&quot;:[&quot;*.aliyuncs.com&quot;]}}</p>
         */
        public Builder managedIdentity(CreateSessionManagedIdentityConfig managedIdentity) {
            this.managedIdentity = managedIdentity;
            return this;
        }

        /**
         * <p>The literal Host header value used when forwarding incoming requests to the sandbox. This parameter can only be set during creation. If omitted or left empty, the Host header remains unchanged. Variable placeholders are not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>app.example.com</p>
         */
        public Builder maskRequestHost(String maskRequestHost) {
            this.maskRequestHost = maskRequestHost;
            return this;
        }

        /**
         * <p>Current effective, non-sensitive OAuth options returned by Session read APIs. This field is read-only.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;m2mOptions&quot;:{&quot;example-m2m-provider&quot;:{&quot;scopes&quot;:[&quot;read&quot;]}},&quot;userFederationOptions&quot;:{}}</p>
         */
        public Builder resourceCredentialOptions(SessionResourceCredentialOptions resourceCredentialOptions) {
            this.resourceCredentialOptions = resourceCredentialOptions;
            return this;
        }

        /**
         * <p>The request transformation rules configured for exact target hosts. It supports transform.headers and transform.headerValueReplacements.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;api.example.com&quot;:[{&quot;transform&quot;:{&quot;headers&quot;:{&quot;X-Example&quot;:&quot;example-value&quot;}}}]}</p>
         */
        public Builder rules(java.util.Map<String, java.util.List<SessionNetworkRule>> rules) {
            this.rules = rules;
            return this;
        }

        public CreateSessionNetworkConfig build() {
            return new CreateSessionNetworkConfig(this);
        } 

    } 

}
