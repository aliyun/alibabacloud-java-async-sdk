// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ims20190815.models;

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
 * {@link CreateOIDCProviderRequest} extends {@link RequestModel}
 *
 * <p>CreateOIDCProviderRequest</p>
 */
public class CreateOIDCProviderRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientIds")
    private String clientIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomConditionClaims")
    private String customConditionClaims;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Fingerprints")
    private String fingerprints;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IssuanceLimitTime")
    private Long issuanceLimitTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IssuerUrl")
    private String issuerUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OIDCProviderName")
    private String OIDCProviderName;

    private CreateOIDCProviderRequest(Builder builder) {
        super(builder);
        this.clientIds = builder.clientIds;
        this.customConditionClaims = builder.customConditionClaims;
        this.description = builder.description;
        this.fingerprints = builder.fingerprints;
        this.issuanceLimitTime = builder.issuanceLimitTime;
        this.issuerUrl = builder.issuerUrl;
        this.OIDCProviderName = builder.OIDCProviderName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateOIDCProviderRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientIds
     */
    public String getClientIds() {
        return this.clientIds;
    }

    /**
     * @return customConditionClaims
     */
    public String getCustomConditionClaims() {
        return this.customConditionClaims;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return fingerprints
     */
    public String getFingerprints() {
        return this.fingerprints;
    }

    /**
     * @return issuanceLimitTime
     */
    public Long getIssuanceLimitTime() {
        return this.issuanceLimitTime;
    }

    /**
     * @return issuerUrl
     */
    public String getIssuerUrl() {
        return this.issuerUrl;
    }

    /**
     * @return OIDCProviderName
     */
    public String getOIDCProviderName() {
        return this.OIDCProviderName;
    }

    public static final class Builder extends Request.Builder<CreateOIDCProviderRequest, Builder> {
        private String clientIds; 
        private String customConditionClaims; 
        private String description; 
        private String fingerprints; 
        private Long issuanceLimitTime; 
        private String issuerUrl; 
        private String OIDCProviderName; 

        private Builder() {
            super();
        } 

        private Builder(CreateOIDCProviderRequest request) {
            super(request);
            this.clientIds = request.clientIds;
            this.customConditionClaims = request.customConditionClaims;
            this.description = request.description;
            this.fingerprints = request.fingerprints;
            this.issuanceLimitTime = request.issuanceLimitTime;
            this.issuerUrl = request.issuerUrl;
            this.OIDCProviderName = request.OIDCProviderName;
        } 

        /**
         * <p>The client IDs. The IDs are provided by the external IdP. Separate multiple client IDs with commas (,).</p>
         * <p>Format: A client ID can contain letters, digits, and special characters such as periods (.), hyphens (-), underscores (_), colons (:), and forward slashes (/). It cannot start with a special character.</p>
         * <p>Length: A single client ID can be up to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>498469743454717****</p>
         */
        public Builder clientIds(String clientIds) {
            this.putQueryParameter("ClientIds", clientIds);
            this.clientIds = clientIds;
            return this;
        }

        /**
         * <p>The custom claims that are used as conditions for the Resource Access Management (RAM) access policy during subsequent role assumption. The value is a JSON array. Each element contains the Name (claim name) and Format (claim format) fields. You can specify up to 10 claims, and the claim names must be unique.</p>
         * <p>Claim name: The name can contain letters, digits, and special characters such as periods (.), underscores (_), and hyphens (-). The name can be up to 128 characters in length. The following reserved names are not supported: iss, aud, sub, exp, iat, nbf, and nonce.</p>
         * <p>Claim format: Valid values: string and array.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Name&quot;:&quot;groups&quot;,&quot;Format&quot;:&quot;array&quot;},{&quot;Name&quot;:&quot;department&quot;,&quot;Format&quot;:&quot;string&quot;}]</p>
         */
        public Builder customConditionClaims(String customConditionClaims) {
            this.putQueryParameter("CustomConditionClaims", customConditionClaims);
            this.customConditionClaims = customConditionClaims;
            return this;
        }

        /**
         * <p>The description of the OIDC IdP.</p>
         * <p>Length: The description can be up to 256 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>This is an OIDC Provider.</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The verification fingerprints of the HTTPS CA certificate. The fingerprints are provided by the external IdP. Separate multiple fingerprints with commas (,).</p>
         * <p>Format: A fingerprint can contain only letters and digits.</p>
         * <p>Length: A single fingerprint can be up to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>902ef2deeb3c5b13ea4c3d5193629309e231****</p>
         */
        public Builder fingerprints(String fingerprints) {
            this.putQueryParameter("Fingerprints", fingerprints);
            this.fingerprints = fingerprints;
            return this;
        }

        /**
         * <p>The earliest allowed issuance time for the external IdP to issue an ID token. If the difference between the current time and the <code>iat</code> field in the ID token exceeds this value, the request is rejected.
         * Unit: hours. Valid values: 1 to 168.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        public Builder issuanceLimitTime(Long issuanceLimitTime) {
            this.putQueryParameter("IssuanceLimitTime", issuanceLimitTime);
            this.issuanceLimitTime = issuanceLimitTime;
            return this;
        }

        /**
         * <p>The issuer URL. The URL is provided by the external IdP and must be unique within the same Alibaba Cloud account.</p>
         * <p>Format: The URL must start with <code>https</code> and conform to the standard URL format. It cannot contain query parameters (identified by <code>?</code>), fragments (identified by <code>#</code>), or logon information (identified by <code>@</code>).</p>
         * <p>Length: The URL can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://xxxxxx.example.com">https://xxxxxx.example.com</a></p>
         */
        public Builder issuerUrl(String issuerUrl) {
            this.putQueryParameter("IssuerUrl", issuerUrl);
            this.issuerUrl = issuerUrl;
            return this;
        }

        /**
         * <p>The name of the OIDC IdP.</p>
         * <p>Format: The name can contain letters, digits, and special characters such as periods (.), hyphens (-), and underscores (_). It cannot start or end with a special character.</p>
         * <p>Length: The name can be up to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>TestOIDCProvider</p>
         */
        public Builder OIDCProviderName(String OIDCProviderName) {
            this.putQueryParameter("OIDCProviderName", OIDCProviderName);
            this.OIDCProviderName = OIDCProviderName;
            return this;
        }

        @Override
        public CreateOIDCProviderRequest build() {
            return new CreateOIDCProviderRequest(this);
        } 

    } 

}
