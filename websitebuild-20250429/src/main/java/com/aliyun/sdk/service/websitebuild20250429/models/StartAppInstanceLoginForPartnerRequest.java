// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link StartAppInstanceLoginForPartnerRequest} extends {@link RequestModel}
 *
 * <p>StartAppInstanceLoginForPartnerRequest</p>
 */
public class StartAppInstanceLoginForPartnerRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String appId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BrowserBinding")
    private String browserBinding;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContractVersion")
    private String contractVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Identifier")
    private java.util.Map<String, String> identifier;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoginAttemptId")
    private String loginAttemptId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private StartAppInstanceLoginForPartnerRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.appId = builder.appId;
        this.bizId = builder.bizId;
        this.browserBinding = builder.browserBinding;
        this.clientToken = builder.clientToken;
        this.contractVersion = builder.contractVersion;
        this.identifier = builder.identifier;
        this.loginAttemptId = builder.loginAttemptId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StartAppInstanceLoginForPartnerRequest create() {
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
     * @return appId
     */
    public String getAppId() {
        return this.appId;
    }

    /**
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return browserBinding
     */
    public String getBrowserBinding() {
        return this.browserBinding;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return contractVersion
     */
    public String getContractVersion() {
        return this.contractVersion;
    }

    /**
     * @return identifier
     */
    public java.util.Map<String, String> getIdentifier() {
        return this.identifier;
    }

    /**
     * @return loginAttemptId
     */
    public String getLoginAttemptId() {
        return this.loginAttemptId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<StartAppInstanceLoginForPartnerRequest, Builder> {
        private String regionId; 
        private String appId; 
        private String bizId; 
        private String browserBinding; 
        private String clientToken; 
        private String contractVersion; 
        private java.util.Map<String, String> identifier; 
        private String loginAttemptId; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(StartAppInstanceLoginForPartnerRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.appId = request.appId;
            this.bizId = request.bizId;
            this.browserBinding = request.browserBinding;
            this.clientToken = request.clientToken;
            this.contractVersion = request.contractVersion;
            this.identifier = request.identifier;
            this.loginAttemptId = request.loginAttemptId;
            this.type = request.type;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Required. The partner application ID bound to the BizId in the current environment.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>app-example-001</p>
         */
        public Builder appId(String appId) {
            this.putQueryParameter("AppId", appId);
            this.appId = appId;
            return this;
        }

        /**
         * <p>Required. The Wanxiaozhi business instance ID. It must be 1 to 128 characters in length and can contain letters, digits, underscores, periods, colons, and hyphens.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261206090000000001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>Required for v2 and omitted in legacy mode. The browser binding random value generated with 22 to 128 letters, digits, underscores, or hyphens. Keep it consistent within the same flow.</p>
         * 
         * <strong>example:</strong>
         * <p>dVJnaWNpZXRoLUwyNVpxdlZZZHhZQVVxYWFlSVZnZFo</p>
         */
        public Builder browserBinding(String browserBinding) {
            this.putQueryParameter("BrowserBinding", browserBinding);
            this.browserBinding = browserBinding;
            return this;
        }

        /**
         * <p>Required. The idempotency token generated by the caller. It must be non-empty and up to 128 characters in length. Reuse it for retries of the same operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>eab81c47-7808-4f45-b7a5-f9eea1627fed</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Optional. The contract version. Pass the string 2 to use flow mode, or omit it to use the legacy challenge mode. Other values are invalid.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder contractVersion(String contractVersion) {
            this.putQueryParameter("ContractVersion", contractVersion);
            this.contractVersion = contractVersion;
            return this;
        }

        /**
         * <p>Required in legacy mode and omitted in v2. The identifier. It contains only PhoneNumber, whose value is an 11-digit phone number in the Chinese mainland and can include the +86 prefix.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;PhoneNumber&quot;:&quot;13800000000&quot;}</p>
         */
        public Builder identifier(java.util.Map<String, String> identifier) {
            String identifierShrink = shrink(identifier, "Identifier", "json");
            this.putQueryParameter("Identifier", identifierShrink);
            this.identifier = identifier;
            return this;
        }

        /**
         * <p>Required in legacy mode and omitted in v2. The logon attempt ID. It must be kept consistent between Start and Verify, be non-empty, and be up to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>login-attempt-20261206-001</p>
         */
        public Builder loginAttemptId(String loginAttemptId) {
            this.putQueryParameter("LoginAttemptId", loginAttemptId);
            this.loginAttemptId = loginAttemptId;
            return this;
        }

        /**
         * <p>Required in legacy mode and omitted in v2. The type. Currently, only PHONE_OTP is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>PHONE_OTP</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public StartAppInstanceLoginForPartnerRequest build() {
            return new StartAppInstanceLoginForPartnerRequest(this);
        } 

    } 

}
