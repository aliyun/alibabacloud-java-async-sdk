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
 * {@link CreateSessionManagedIdentityRoleConfig} extends {@link TeaModel}
 *
 * <p>CreateSessionManagedIdentityRoleConfig</p>
 */
public class CreateSessionManagedIdentityRoleConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("domains")
    private java.util.List<String> domains;

    @com.aliyun.core.annotation.NameInMap("failStrategy")
    private String failStrategy;

    @com.aliyun.core.annotation.NameInMap("sessionPolicy")
    private String sessionPolicy;

    private CreateSessionManagedIdentityRoleConfig(Builder builder) {
        this.domains = builder.domains;
        this.failStrategy = builder.failStrategy;
        this.sessionPolicy = builder.sessionPolicy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionManagedIdentityRoleConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domains
     */
    public java.util.List<String> getDomains() {
        return this.domains;
    }

    /**
     * @return failStrategy
     */
    public String getFailStrategy() {
        return this.failStrategy;
    }

    /**
     * @return sessionPolicy
     */
    public String getSessionPolicy() {
        return this.sessionPolicy;
    }

    public static final class Builder {
        private java.util.List<String> domains; 
        private String failStrategy; 
        private String sessionPolicy; 

        private Builder() {
        } 

        private Builder(CreateSessionManagedIdentityRoleConfig model) {
            this.domains = model.domains;
            this.failStrategy = model.failStrategy;
            this.sessionPolicy = model.sessionPolicy;
        } 

        /**
         * <p>The domains eligible for request signing. If omitted or set to null, the platform defaults are used. An empty array disables managed identity signing. Exact domains and wildcard suffixes such as *.aliyuncs.com are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;*.aliyuncs.com&quot;]</p>
         */
        public Builder domains(java.util.List<String> domains) {
            this.domains = domains;
            return this;
        }

        /**
         * <p>The behavior when managed identity credentials cannot be obtained. Valid values: Block and Allow.</p>
         * 
         * <strong>example:</strong>
         * <p>Block</p>
         */
        public Builder failStrategy(String failStrategy) {
            this.failStrategy = failStrategy;
            return this;
        }

        /**
         * <p>A JSON object string that further restricts the temporary credentials.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Version&quot;:&quot;1&quot;,&quot;Statement&quot;:[{&quot;Effect&quot;:&quot;Allow&quot;,&quot;Action&quot;:[&quot;oss:GetObject&quot;],&quot;Resource&quot;:[&quot;acs:oss:<em>:</em>:example-bucket/*&quot;]}]}</p>
         */
        public Builder sessionPolicy(String sessionPolicy) {
            this.sessionPolicy = sessionPolicy;
            return this;
        }

        public CreateSessionManagedIdentityRoleConfig build() {
            return new CreateSessionManagedIdentityRoleConfig(this);
        } 

    } 

}
