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
 * {@link FetchOAuthAuthenticationTokenRequest} extends {@link RequestModel}
 *
 * <p>FetchOAuthAuthenticationTokenRequest</p>
 */
public class FetchOAuthAuthenticationTokenRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("instanceId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
    private String instanceId;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Authorization")
    @com.aliyun.core.annotation.Validation(required = true)
    private String authorization;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("credentialProviderIdentifier")
    @com.aliyun.core.annotation.Validation(required = true)
    private String credentialProviderIdentifier;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("customParameters")
    private java.util.Map<String, String> customParameters;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("forceAuthentication")
    private Boolean forceAuthentication;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("scope")
    private String scope;

    private FetchOAuthAuthenticationTokenRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.instanceId = builder.instanceId;
        this.authorization = builder.authorization;
        this.credentialProviderIdentifier = builder.credentialProviderIdentifier;
        this.customParameters = builder.customParameters;
        this.forceAuthentication = builder.forceAuthentication;
        this.scope = builder.scope;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FetchOAuthAuthenticationTokenRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return authorization
     */
    public String getAuthorization() {
        return this.authorization;
    }

    /**
     * @return credentialProviderIdentifier
     */
    public String getCredentialProviderIdentifier() {
        return this.credentialProviderIdentifier;
    }

    /**
     * @return customParameters
     */
    public java.util.Map<String, String> getCustomParameters() {
        return this.customParameters;
    }

    /**
     * @return forceAuthentication
     */
    public Boolean getForceAuthentication() {
        return this.forceAuthentication;
    }

    /**
     * @return scope
     */
    public String getScope() {
        return this.scope;
    }

    public static final class Builder extends Request.Builder<FetchOAuthAuthenticationTokenRequest, Builder> {
        private String regionId; 
        private String instanceId; 
        private String authorization; 
        private String credentialProviderIdentifier; 
        private java.util.Map<String, String> customParameters; 
        private Boolean forceAuthentication; 
        private String scope; 

        private Builder() {
            super();
        } 

        private Builder(FetchOAuthAuthenticationTokenRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.instanceId = request.instanceId;
            this.authorization = request.authorization;
            this.credentialProviderIdentifier = request.credentialProviderIdentifier;
            this.customParameters = request.customParameters;
            this.forceAuthentication = request.forceAuthentication;
            this.scope = request.scope;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.putPathParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The authentication information. The format is Bearer ${access_token}.</p>
         * <blockquote>
         * <p>Enter the access token issued by IDaaS.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Bearer xxxxxx</p>
         */
        public Builder authorization(String authorization) {
            this.putHeaderParameter("Authorization", authorization);
            this.authorization = authorization;
            return this;
        }

        /**
         * <p>The credential provider identifier.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test_example_identifier</p>
         */
        public Builder credentialProviderIdentifier(String credentialProviderIdentifier) {
            this.putBodyParameter("credentialProviderIdentifier", credentialProviderIdentifier);
            this.credentialProviderIdentifier = credentialProviderIdentifier;
            return this;
        }

        /**
         * <p>The custom key-value pairs that are appended to the OAuth authorization URL to pass additional parameters supported by the OAuth provider.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;access_type&quot;:&quot;offline&quot;,&quot;prompt&quot;:&quot;consent&quot;}</p>
         */
        public Builder customParameters(java.util.Map<String, String> customParameters) {
            this.putBodyParameter("customParameters", customParameters);
            this.customParameters = customParameters;
            return this;
        }

        /**
         * <p>Specifies whether to ignore existing valid tokens and force re-authorization. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder forceAuthentication(Boolean forceAuthentication) {
            this.putBodyParameter("forceAuthentication", forceAuthentication);
            this.forceAuthentication = forceAuthentication;
            return this;
        }

        /**
         * <p>The scope of the OAuth protocol.</p>
         * <blockquote>
         * <p>If you do not specify this parameter, the scope of the issued OAuth access token is the scope configured for the corresponding credential provider.</p>
         * </blockquote>
         * <blockquote>
         * <p>Notice: Multiple scope values are separated by spaces.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>example:test_01 example:test_02</p>
         */
        public Builder scope(String scope) {
            this.putBodyParameter("scope", scope);
            this.scope = scope;
            return this;
        }

        @Override
        public FetchOAuthAuthenticationTokenRequest build() {
            return new FetchOAuthAuthenticationTokenRequest(this);
        } 

    } 

}
