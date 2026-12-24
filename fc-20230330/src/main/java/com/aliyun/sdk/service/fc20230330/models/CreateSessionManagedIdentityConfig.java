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
 * {@link CreateSessionManagedIdentityConfig} extends {@link TeaModel}
 *
 * <p>CreateSessionManagedIdentityConfig</p>
 */
public class CreateSessionManagedIdentityConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("oauth")
    private CreateSessionManagedIdentityOAuthConfig oauth;

    @com.aliyun.core.annotation.NameInMap("role")
    private CreateSessionManagedIdentityRoleConfig role;

    @com.aliyun.core.annotation.NameInMap("workloadIdentityName")
    private String workloadIdentityName;

    private CreateSessionManagedIdentityConfig(Builder builder) {
        this.oauth = builder.oauth;
        this.role = builder.role;
        this.workloadIdentityName = builder.workloadIdentityName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionManagedIdentityConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return oauth
     */
    public CreateSessionManagedIdentityOAuthConfig getOauth() {
        return this.oauth;
    }

    /**
     * @return role
     */
    public CreateSessionManagedIdentityRoleConfig getRole() {
        return this.role;
    }

    /**
     * @return workloadIdentityName
     */
    public String getWorkloadIdentityName() {
        return this.workloadIdentityName;
    }

    public static final class Builder {
        private CreateSessionManagedIdentityOAuthConfig oauth; 
        private CreateSessionManagedIdentityRoleConfig role; 
        private String workloadIdentityName; 

        private Builder() {
        } 

        private Builder(CreateSessionManagedIdentityConfig model) {
            this.oauth = model.oauth;
            this.role = model.role;
            this.workloadIdentityName = model.workloadIdentityName;
        } 

        /**
         * <p>OAuth resource credential settings for the managed identity, including M2M and user-delegated OAuth options and the user identity used for user-delegated flows.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;m2mOptions&quot;:{&quot;example-m2m-provider&quot;:{&quot;scopes&quot;:[&quot;read&quot;],&quot;customParameters&quot;:{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D%7D%7D%7D">https://api.example.com&quot;}}}}</a></p>
         */
        public Builder oauth(CreateSessionManagedIdentityOAuthConfig oauth) {
            this.oauth = oauth;
            return this;
        }

        /**
         * <p>Role settings for temporary credentials. Omitted or null uses the default settings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;failStrategy&quot;:&quot;Block&quot;,&quot;domains&quot;:[&quot;*.aliyuncs.com&quot;]}</p>
         */
        public Builder role(CreateSessionManagedIdentityRoleConfig role) {
            this.role = role;
            return this;
        }

        /**
         * <p>The workload identity name used to obtain temporary credentials.</p>
         * 
         * <strong>example:</strong>
         * <p>example-workload</p>
         */
        public Builder workloadIdentityName(String workloadIdentityName) {
            this.workloadIdentityName = workloadIdentityName;
            return this;
        }

        public CreateSessionManagedIdentityConfig build() {
            return new CreateSessionManagedIdentityConfig(this);
        } 

    } 

}
