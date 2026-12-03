// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dypnsapi20170525.models;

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
 * {@link CheckSmsVerifyCodeRequest} extends {@link RequestModel}
 *
 * <p>CheckSmsVerifyCodeRequest</p>
 */
public class CheckSmsVerifyCodeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CaseAuthPolicy")
    private Long caseAuthPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CountryCode")
    private String countryCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutId")
    private String outId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private String phoneNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SchemeName")
    private String schemeName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VerifyCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String verifyCode;

    private CheckSmsVerifyCodeRequest(Builder builder) {
        super(builder);
        this.caseAuthPolicy = builder.caseAuthPolicy;
        this.countryCode = builder.countryCode;
        this.outId = builder.outId;
        this.phoneNumber = builder.phoneNumber;
        this.schemeName = builder.schemeName;
        this.verifyCode = builder.verifyCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckSmsVerifyCodeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return caseAuthPolicy
     */
    public Long getCaseAuthPolicy() {
        return this.caseAuthPolicy;
    }

    /**
     * @return countryCode
     */
    public String getCountryCode() {
        return this.countryCode;
    }

    /**
     * @return outId
     */
    public String getOutId() {
        return this.outId;
    }

    /**
     * @return phoneNumber
     */
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    /**
     * @return schemeName
     */
    public String getSchemeName() {
        return this.schemeName;
    }

    /**
     * @return verifyCode
     */
    public String getVerifyCode() {
        return this.verifyCode;
    }

    public static final class Builder extends Request.Builder<CheckSmsVerifyCodeRequest, Builder> {
        private Long caseAuthPolicy; 
        private String countryCode; 
        private String outId; 
        private String phoneNumber; 
        private String schemeName; 
        private String verifyCode; 

        private Builder() {
            super();
        } 

        private Builder(CheckSmsVerifyCodeRequest request) {
            super(request);
            this.caseAuthPolicy = request.caseAuthPolicy;
            this.countryCode = request.countryCode;
            this.outId = request.outId;
            this.phoneNumber = request.phoneNumber;
            this.schemeName = request.schemeName;
            this.verifyCode = request.verifyCode;
        } 

        /**
         * <p>The case sensitivity policy for verifying the verification code. Valid values:</p>
         * <ul>
         * <li>1: Case-insensitive.</li>
         * <li>2: Case-sensitive.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder caseAuthPolicy(Long caseAuthPolicy) {
            this.putQueryParameter("CaseAuthPolicy", caseAuthPolicy);
            this.caseAuthPolicy = caseAuthPolicy;
            return this;
        }

        /**
         * <p>The country code of the phone number. Default value: 86.</p>
         * 
         * <strong>example:</strong>
         * <p>86</p>
         */
        public Builder countryCode(String countryCode) {
            this.putQueryParameter("CountryCode", countryCode);
            this.countryCode = countryCode;
            return this;
        }

        /**
         * <p>The external serial number.</p>
         * 
         * <strong>example:</strong>
         * <p>12123231</p>
         */
        public Builder outId(String outId) {
            this.putQueryParameter("OutId", outId);
            this.outId = outId;
            return this;
        }

        /**
         * <p>The phone number.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>186****0000</p>
         */
        public Builder phoneNumber(String phoneNumber) {
            this.putQueryParameter("PhoneNumber", phoneNumber);
            this.phoneNumber = phoneNumber;
            return this;
        }

        /**
         * <p>The scheme name. If you do not specify this parameter, the default value &quot;Default Scheme&quot; is used. The value can be up to 20 characters in length.</p>
         * <blockquote>
         * <p>Notice: If the scheme name specified in the send API is not empty, ensure that this parameter is not empty and matches the scheme name in the send API.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Test scheme</p>
         */
        public Builder schemeName(String schemeName) {
            this.putQueryParameter("SchemeName", schemeName);
            this.schemeName = schemeName;
            return this;
        }

        /**
         * <p>The verification code.</p>
         * <blockquote>
         * <ul>
         * <li>The TemplateParam field of the SendSmsVerifyCode API can be configured in two ways:</li>
         * <li><ul>
         * <li>{&quot;code&quot;:&quot;##code##&quot;,&quot;min&quot;:&quot;5&quot;}</li>
         * </ul>
         * </li>
         * <li><ul>
         * <li>{&quot;code&quot;:&quot;123456&quot;,&quot;min&quot;:&quot;5&quot;}</li>
         * </ul>
         * </li>
         * <li>{&quot;code&quot;:&quot;##code##&quot;,&quot;min&quot;:&quot;5&quot;}: The verification code is dynamically generated by the API, and the Alibaba Cloud API can complete the verification.</li>
         * <li>{&quot;code&quot;:&quot;123456&quot;,&quot;min&quot;:&quot;5&quot;}: The verification code is configured by the user and is not dynamically generated by the API. The Alibaba Cloud API cannot verify it.</li>
         * <li>Pass the corresponding verification code based on your actual situation.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1231</p>
         */
        public Builder verifyCode(String verifyCode) {
            this.putQueryParameter("VerifyCode", verifyCode);
            this.verifyCode = verifyCode;
            return this;
        }

        @Override
        public CheckSmsVerifyCodeRequest build() {
            return new CheckSmsVerifyCodeRequest(this);
        } 

    } 

}
