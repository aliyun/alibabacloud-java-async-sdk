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
 * {@link VerifyAppInstanceLoginForPartnerRequest} extends {@link RequestModel}
 *
 * <p>VerifyAppInstanceLoginForPartnerRequest</p>
 */
public class VerifyAppInstanceLoginForPartnerRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("ChallengeId")
    private String challengeId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContractVersion")
    private String contractVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedGeneration")
    private Integer expectedGeneration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FlowId")
    private String flowId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Input")
    private java.util.Map<String, String> input;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoginAttemptId")
    private String loginAttemptId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Method")
    private String method;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Proof")
    private java.util.Map<String, String> proof;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remember")
    private Boolean remember;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Step")
    private String step;

    private VerifyAppInstanceLoginForPartnerRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.appId = builder.appId;
        this.bizId = builder.bizId;
        this.browserBinding = builder.browserBinding;
        this.challengeId = builder.challengeId;
        this.clientToken = builder.clientToken;
        this.contractVersion = builder.contractVersion;
        this.expectedGeneration = builder.expectedGeneration;
        this.flowId = builder.flowId;
        this.input = builder.input;
        this.loginAttemptId = builder.loginAttemptId;
        this.method = builder.method;
        this.proof = builder.proof;
        this.remember = builder.remember;
        this.step = builder.step;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static VerifyAppInstanceLoginForPartnerRequest create() {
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
     * @return challengeId
     */
    public String getChallengeId() {
        return this.challengeId;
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
     * @return expectedGeneration
     */
    public Integer getExpectedGeneration() {
        return this.expectedGeneration;
    }

    /**
     * @return flowId
     */
    public String getFlowId() {
        return this.flowId;
    }

    /**
     * @return input
     */
    public java.util.Map<String, String> getInput() {
        return this.input;
    }

    /**
     * @return loginAttemptId
     */
    public String getLoginAttemptId() {
        return this.loginAttemptId;
    }

    /**
     * @return method
     */
    public String getMethod() {
        return this.method;
    }

    /**
     * @return proof
     */
    public java.util.Map<String, String> getProof() {
        return this.proof;
    }

    /**
     * @return remember
     */
    public Boolean getRemember() {
        return this.remember;
    }

    /**
     * @return step
     */
    public String getStep() {
        return this.step;
    }

    public static final class Builder extends Request.Builder<VerifyAppInstanceLoginForPartnerRequest, Builder> {
        private String regionId; 
        private String appId; 
        private String bizId; 
        private String browserBinding; 
        private String challengeId; 
        private String clientToken; 
        private String contractVersion; 
        private Integer expectedGeneration; 
        private String flowId; 
        private java.util.Map<String, String> input; 
        private String loginAttemptId; 
        private String method; 
        private java.util.Map<String, String> proof; 
        private Boolean remember; 
        private String step; 

        private Builder() {
            super();
        } 

        private Builder(VerifyAppInstanceLoginForPartnerRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.appId = request.appId;
            this.bizId = request.bizId;
            this.browserBinding = request.browserBinding;
            this.challengeId = request.challengeId;
            this.clientToken = request.clientToken;
            this.contractVersion = request.contractVersion;
            this.expectedGeneration = request.expectedGeneration;
            this.flowId = request.flowId;
            this.input = request.input;
            this.loginAttemptId = request.loginAttemptId;
            this.method = request.method;
            this.proof = request.proof;
            this.remember = request.remember;
            this.step = request.step;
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
         * <p>Required. The ID of the partner application that is bound to the BizId in the current environment.</p>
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
         * <p>Required. The ID of the Chatbot business instance. The ID must be 1 to 128 characters in length and can contain letters, digits, underscores (_), periods (.), colons (:), and hyphens (-).</p>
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
         * <p>Required for v2, and omitted in the legacy mode. The browser binding random value generated by using 22 to 128 letters, digits, underscores (_), or hyphens (-). Keep this value consistent within the same flow.</p>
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
         * <p>Required for the legacy mode, and omitted in v2. The challenge ID in lowercase UUID format returned by the Start operation.</p>
         * 
         * <strong>example:</strong>
         * <p>3ef1fb5b-ddcf-4050-b3e2-294cc8fa4538</p>
         */
        public Builder challengeId(String challengeId) {
            this.putQueryParameter("ChallengeId", challengeId);
            this.challengeId = challengeId;
            return this;
        }

        /**
         * <p>Required. The idempotency token generated by the caller. It cannot be empty and can be up to 128 characters in length. Retain this token for retries of the same operation.</p>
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
         * <p>Optional. The contract version. Set this parameter to the string &quot;2&quot; to use the flow mode. If this parameter is omitted, the legacy challenge mode is used. Other values are invalid.</p>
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
         * <p>Required for v2, and omitted in the legacy mode. The non-negative integer passed back from Flow.Next.Generation. Set this parameter to 0 for the first time.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder expectedGeneration(Integer expectedGeneration) {
            this.putQueryParameter("ExpectedGeneration", expectedGeneration);
            this.expectedGeneration = expectedGeneration;
            return this;
        }

        /**
         * <p>Required for v2, and omitted in the legacy mode. The flow ID in lowercase UUID format returned by the Start operation.</p>
         * 
         * <strong>example:</strong>
         * <p>3ef1fb5b-ddcf-4050-b3e2-294cc8fa4538</p>
         */
        public Builder flowId(String flowId) {
            this.putQueryParameter("FlowId", flowId);
            this.flowId = flowId;
            return this;
        }

        /**
         * <p>Required for v2. The input. This parameter only contains IdentifierType=PHONE and Identifier (a mobile phone number in the Chinese mainland, which can include +86). When verifying the code, also pass Code, which is a 6-digit string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;IdentifierType&quot;:&quot;PHONE&quot;,&quot;Identifier&quot;:&quot;13800000000&quot;,&quot;Code&quot;:&quot;012345&quot;}</p>
         */
        public Builder input(java.util.Map<String, String> input) {
            String inputShrink = shrink(input, "Input", "json");
            this.putQueryParameter("Input", inputShrink);
            this.input = input;
            return this;
        }

        /**
         * <p>Required for the legacy mode, and omitted in v2. The logon attempt ID. This ID must be kept consistent between the Start and Verify operations. It cannot be empty and can be up to 128 characters in length.</p>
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
         * <p>Required for v2, and omitted in the legacy mode. The method. Set this parameter to code.</p>
         * 
         * <strong>example:</strong>
         * <p>code</p>
         */
        public Builder method(String method) {
            this.putQueryParameter("Method", method);
            this.method = method;
            return this;
        }

        /**
         * <p>Required for the legacy mode, and omitted in v2. The proof. This parameter only contains Code, which is a 6-digit string with leading zeros retained.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Code&quot;:&quot;012345&quot;}</p>
         */
        public Builder proof(java.util.Map<String, String> proof) {
            String proofShrink = shrink(proof, "Proof", "json");
            this.putQueryParameter("Proof", proofShrink);
            this.proof = proof;
            return this;
        }

        /**
         * <p>Optional only for the VERIFY_CODE step in v2, and defaults to false. Required for the legacy mode. Specifies whether to request a session extension. Set this parameter to true to request an extension. The actual expiration time is subject to ExpiresAt.</p>
         */
        public Builder remember(Boolean remember) {
            this.putQueryParameter("Remember", remember);
            this.remember = remember;
            return this;
        }

        /**
         * <p>Required for v2, and omitted in the legacy mode. The step. Set this parameter to SEND_CODE, RESEND_CODE, or VERIFY_CODE based on the next step prompt.</p>
         * 
         * <strong>example:</strong>
         * <p>VERIFY_CODE</p>
         */
        public Builder step(String step) {
            this.putQueryParameter("Step", step);
            this.step = step;
            return this;
        }

        @Override
        public VerifyAppInstanceLoginForPartnerRequest build() {
            return new VerifyAppInstanceLoginForPartnerRequest(this);
        } 

    } 

}
