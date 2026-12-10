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
 * {@link RemoveClientIdFromOIDCProviderResponseBody} extends {@link TeaModel}
 *
 * <p>RemoveClientIdFromOIDCProviderResponseBody</p>
 */
public class RemoveClientIdFromOIDCProviderResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("OIDCProvider")
    private OIDCProvider OIDCProvider;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private RemoveClientIdFromOIDCProviderResponseBody(Builder builder) {
        this.OIDCProvider = builder.OIDCProvider;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveClientIdFromOIDCProviderResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return OIDCProvider
     */
    public OIDCProvider getOIDCProvider() {
        return this.OIDCProvider;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private OIDCProvider OIDCProvider; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(RemoveClientIdFromOIDCProviderResponseBody model) {
            this.OIDCProvider = model.OIDCProvider;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The OIDC IdP information.</p>
         */
        public Builder OIDCProvider(OIDCProvider OIDCProvider) {
            this.OIDCProvider = OIDCProvider;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>EC9A8F3B-AFA5-5C8F-999D-F97BC7CF1FC5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public RemoveClientIdFromOIDCProviderResponseBody build() {
            return new RemoveClientIdFromOIDCProviderResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link RemoveClientIdFromOIDCProviderResponseBody} extends {@link TeaModel}
     *
     * <p>RemoveClientIdFromOIDCProviderResponseBody</p>
     */
    public static class OIDCProvider extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Arn")
        private String arn;

        @com.aliyun.core.annotation.NameInMap("ClientIds")
        private String clientIds;

        @com.aliyun.core.annotation.NameInMap("CreateDate")
        private String createDate;

        @com.aliyun.core.annotation.NameInMap("CustomConditionClaims")
        private String customConditionClaims;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Fingerprints")
        private String fingerprints;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("IssuanceLimitTime")
        private Long issuanceLimitTime;

        @com.aliyun.core.annotation.NameInMap("IssuerUrl")
        private String issuerUrl;

        @com.aliyun.core.annotation.NameInMap("OIDCProviderName")
        private String OIDCProviderName;

        @com.aliyun.core.annotation.NameInMap("UpdateDate")
        private String updateDate;

        private OIDCProvider(Builder builder) {
            this.arn = builder.arn;
            this.clientIds = builder.clientIds;
            this.createDate = builder.createDate;
            this.customConditionClaims = builder.customConditionClaims;
            this.description = builder.description;
            this.fingerprints = builder.fingerprints;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.issuanceLimitTime = builder.issuanceLimitTime;
            this.issuerUrl = builder.issuerUrl;
            this.OIDCProviderName = builder.OIDCProviderName;
            this.updateDate = builder.updateDate;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OIDCProvider create() {
            return builder().build();
        }

        /**
         * @return arn
         */
        public String getArn() {
            return this.arn;
        }

        /**
         * @return clientIds
         */
        public String getClientIds() {
            return this.clientIds;
        }

        /**
         * @return createDate
         */
        public String getCreateDate() {
            return this.createDate;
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
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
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

        /**
         * @return updateDate
         */
        public String getUpdateDate() {
            return this.updateDate;
        }

        public static final class Builder {
            private String arn; 
            private String clientIds; 
            private String createDate; 
            private String customConditionClaims; 
            private String description; 
            private String fingerprints; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long issuanceLimitTime; 
            private String issuerUrl; 
            private String OIDCProviderName; 
            private String updateDate; 

            private Builder() {
            } 

            private Builder(OIDCProvider model) {
                this.arn = model.arn;
                this.clientIds = model.clientIds;
                this.createDate = model.createDate;
                this.customConditionClaims = model.customConditionClaims;
                this.description = model.description;
                this.fingerprints = model.fingerprints;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.issuanceLimitTime = model.issuanceLimitTime;
                this.issuerUrl = model.issuerUrl;
                this.OIDCProviderName = model.OIDCProviderName;
                this.updateDate = model.updateDate;
            } 

            /**
             * <p>The ARN of the OIDC IdP.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::177242285274****:oidc-provider/TestOIDCProvider</p>
             */
            public Builder arn(String arn) {
                this.arn = arn;
                return this;
            }

            /**
             * <p>The client IDs. Multiple client IDs are separated by commas (,).</p>
             * 
             * <strong>example:</strong>
             * <p>598469743454717****</p>
             */
            public Builder clientIds(String clientIds) {
                this.clientIds = clientIds;
                return this;
            }

            /**
             * <p>The creation time in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-11-11T06:56:03Z</p>
             */
            public Builder createDate(String createDate) {
                this.createDate = createDate;
                return this;
            }

            /**
             * <p>The custom claims specified as conditions for the RAM access policy during subsequent role assumption. The value is a JSON array. Each element contains the Name (claim name) and Format (claim format, valid values: string and array) fields. You can specify up to 10 claims, and the claim names must be unique.</p>
             * <p>Claim name: The name can contain letters, digits, and the following special characters: <code>._-</code>. The name can be up to 128 characters in length. The following reserved names are not supported: iss, aud, sub, exp, iat, nbf, and nonce.</p>
             * <p>Claim format: The format can be a string (string) or a string array (array).</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;Name&quot;:&quot;groups&quot;,&quot;Format&quot;:&quot;array&quot;},{&quot;Name&quot;:&quot;department&quot;,&quot;Format&quot;:&quot;string&quot;}]</p>
             */
            public Builder customConditionClaims(String customConditionClaims) {
                this.customConditionClaims = customConditionClaims;
                return this;
            }

            /**
             * <p>The description of the OIDC IdP.</p>
             * 
             * <strong>example:</strong>
             * <p>This is a new OIDC Provider.</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The verification fingerprints of the HTTPS CA certificate. Multiple fingerprints are separated by commas (,).</p>
             * 
             * <strong>example:</strong>
             * <p>902ef2deeb3c5b13ea4c3d5193629309e231****</p>
             */
            public Builder fingerprints(String fingerprints) {
                this.fingerprints = fingerprints;
                return this;
            }

            /**
             * <p>The creation timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1636613763000</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The update timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1636706309000</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The earliest issuance time allowed for an external IdP to issue an ID token. If the time difference between the <code>iat</code> field in the ID token and the current time is greater than this value, the request is rejected.
             * Unit: hours. Valid values: 1 to 168.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder issuanceLimitTime(Long issuanceLimitTime) {
                this.issuanceLimitTime = issuanceLimitTime;
                return this;
            }

            /**
             * <p>The issuer URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://xxxxxx.example.com">https://xxxxxx.example.com</a></p>
             */
            public Builder issuerUrl(String issuerUrl) {
                this.issuerUrl = issuerUrl;
                return this;
            }

            /**
             * <p>The name of the OIDC IdP.</p>
             * 
             * <strong>example:</strong>
             * <p>TestOIDCProvider</p>
             */
            public Builder OIDCProviderName(String OIDCProviderName) {
                this.OIDCProviderName = OIDCProviderName;
                return this;
            }

            /**
             * <p>The update time in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-11-12T08:38:29Z</p>
             */
            public Builder updateDate(String updateDate) {
                this.updateDate = updateDate;
                return this;
            }

            public OIDCProvider build() {
                return new OIDCProvider(this);
            } 

        } 

    }
}
