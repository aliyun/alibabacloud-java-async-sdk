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
 * {@link UpdateOIDCProviderRequest} extends {@link RequestModel}
 *
 * <p>UpdateOIDCProviderRequest</p>
 */
public class UpdateOIDCProviderRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientIds")
    private String clientIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomConditionClaims")
    private String customConditionClaims;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IssuanceLimitTime")
    private Long issuanceLimitTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NewDescription")
    private String newDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OIDCProviderName")
    private String OIDCProviderName;

    private UpdateOIDCProviderRequest(Builder builder) {
        super(builder);
        this.clientIds = builder.clientIds;
        this.customConditionClaims = builder.customConditionClaims;
        this.issuanceLimitTime = builder.issuanceLimitTime;
        this.newDescription = builder.newDescription;
        this.OIDCProviderName = builder.OIDCProviderName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateOIDCProviderRequest create() {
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
     * @return issuanceLimitTime
     */
    public Long getIssuanceLimitTime() {
        return this.issuanceLimitTime;
    }

    /**
     * @return newDescription
     */
    public String getNewDescription() {
        return this.newDescription;
    }

    /**
     * @return OIDCProviderName
     */
    public String getOIDCProviderName() {
        return this.OIDCProviderName;
    }

    public static final class Builder extends Request.Builder<UpdateOIDCProviderRequest, Builder> {
        private String clientIds; 
        private String customConditionClaims; 
        private Long issuanceLimitTime; 
        private String newDescription; 
        private String OIDCProviderName; 

        private Builder() {
            super();
        } 

        private Builder(UpdateOIDCProviderRequest request) {
            super(request);
            this.clientIds = request.clientIds;
            this.customConditionClaims = request.customConditionClaims;
            this.issuanceLimitTime = request.issuanceLimitTime;
            this.newDescription = request.newDescription;
            this.OIDCProviderName = request.OIDCProviderName;
        } 

        /**
         * <p>The client IDs. Separate multiple client IDs with commas (,).</p>
         * <p>Format: The client ID can contain letters, digits, and the following special characters: <code>.-_:/</code>. It cannot start with a special character.</p>
         * <p>Length: A single client ID can be up to 128 characters in length.</p>
         * <blockquote>
         * <p>If you specify this parameter, all existing client IDs of the OIDC IdP are replaced. To add or delete a single client ID, use AddClientIdToOIDCProvider or RemoveClientIdFromOIDCProvider. For more information, see <a href="https://help.aliyun.com/document_detail/332057.html">AddClientIdToOIDCProvider</a> or <a href="https://help.aliyun.com/document_detail/332058.html">RemoveClientIdFromOIDCProvider</a>.</p>
         * </blockquote>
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
         * <p>The custom claims used as conditions for the RAM access policy during subsequent role assumption. The value is a JSON array. Each element contains the Name (claim name) and Format (claim format) fields. Valid values for Format: string and array. You can specify up to 10 claims, and the claim names must be unique.</p>
         * <p>Claim name: The name can contain letters, digits, and the special characters <code>.</code>, <code>_</code>, and <code>-</code>. The name can be up to 128 characters in length. The following reserved names are not supported: iss, aud, sub, exp, iat, nbf, and nonce.</p>
         * <p>Claim format: Valid values are string and array.</p>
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
         * <p>The earliest allowed issuance time for ID tokens issued by the external IdP. If the time elapsed since the value of the <code>iat</code> field in the ID token exceeds this value, the request is rejected.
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
         * <p>The description of the OIDC IdP.</p>
         * <p>Length: The description can be up to 256 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a new OIDC Provider.</p>
         */
        public Builder newDescription(String newDescription) {
            this.putQueryParameter("NewDescription", newDescription);
            this.newDescription = newDescription;
            return this;
        }

        /**
         * <p>The name of the OIDC IdP.</p>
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
        public UpdateOIDCProviderRequest build() {
            return new UpdateOIDCProviderRequest(this);
        } 

    } 

}
