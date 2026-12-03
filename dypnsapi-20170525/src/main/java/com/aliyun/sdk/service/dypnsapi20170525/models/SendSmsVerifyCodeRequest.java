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
 * {@link SendSmsVerifyCodeRequest} extends {@link RequestModel}
 *
 * <p>SendSmsVerifyCodeRequest</p>
 */
public class SendSmsVerifyCodeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoRetry")
    private Long autoRetry;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CodeLength")
    private Long codeLength;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CodeType")
    private Long codeType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CountryCode")
    private String countryCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DuplicatePolicy")
    private Long duplicatePolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Interval")
    private Long interval;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutId")
    private String outId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private String phoneNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReturnVerifyCode")
    private Boolean returnVerifyCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SchemeName")
    private String schemeName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmsUpExtendCode")
    private String smsUpExtendCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateParam")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateParam;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ValidTime")
    private Long validTime;

    private SendSmsVerifyCodeRequest(Builder builder) {
        super(builder);
        this.autoRetry = builder.autoRetry;
        this.codeLength = builder.codeLength;
        this.codeType = builder.codeType;
        this.countryCode = builder.countryCode;
        this.duplicatePolicy = builder.duplicatePolicy;
        this.interval = builder.interval;
        this.outId = builder.outId;
        this.ownerId = builder.ownerId;
        this.phoneNumber = builder.phoneNumber;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.returnVerifyCode = builder.returnVerifyCode;
        this.schemeName = builder.schemeName;
        this.signName = builder.signName;
        this.smsUpExtendCode = builder.smsUpExtendCode;
        this.templateCode = builder.templateCode;
        this.templateParam = builder.templateParam;
        this.validTime = builder.validTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendSmsVerifyCodeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoRetry
     */
    public Long getAutoRetry() {
        return this.autoRetry;
    }

    /**
     * @return codeLength
     */
    public Long getCodeLength() {
        return this.codeLength;
    }

    /**
     * @return codeType
     */
    public Long getCodeType() {
        return this.codeType;
    }

    /**
     * @return countryCode
     */
    public String getCountryCode() {
        return this.countryCode;
    }

    /**
     * @return duplicatePolicy
     */
    public Long getDuplicatePolicy() {
        return this.duplicatePolicy;
    }

    /**
     * @return interval
     */
    public Long getInterval() {
        return this.interval;
    }

    /**
     * @return outId
     */
    public String getOutId() {
        return this.outId;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return phoneNumber
     */
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return returnVerifyCode
     */
    public Boolean getReturnVerifyCode() {
        return this.returnVerifyCode;
    }

    /**
     * @return schemeName
     */
    public String getSchemeName() {
        return this.schemeName;
    }

    /**
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    /**
     * @return smsUpExtendCode
     */
    public String getSmsUpExtendCode() {
        return this.smsUpExtendCode;
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
    }

    /**
     * @return templateParam
     */
    public String getTemplateParam() {
        return this.templateParam;
    }

    /**
     * @return validTime
     */
    public Long getValidTime() {
        return this.validTime;
    }

    public static final class Builder extends Request.Builder<SendSmsVerifyCodeRequest, Builder> {
        private Long autoRetry; 
        private Long codeLength; 
        private Long codeType; 
        private String countryCode; 
        private Long duplicatePolicy; 
        private Long interval; 
        private String outId; 
        private Long ownerId; 
        private String phoneNumber; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private Boolean returnVerifyCode; 
        private String schemeName; 
        private String signName; 
        private String smsUpExtendCode; 
        private String templateCode; 
        private String templateParam; 
        private Long validTime; 

        private Builder() {
            super();
        } 

        private Builder(SendSmsVerifyCodeRequest request) {
            super(request);
            this.autoRetry = request.autoRetry;
            this.codeLength = request.codeLength;
            this.codeType = request.codeType;
            this.countryCode = request.countryCode;
            this.duplicatePolicy = request.duplicatePolicy;
            this.interval = request.interval;
            this.outId = request.outId;
            this.ownerId = request.ownerId;
            this.phoneNumber = request.phoneNumber;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.returnVerifyCode = request.returnVerifyCode;
            this.schemeName = request.schemeName;
            this.signName = request.signName;
            this.smsUpExtendCode = request.smsUpExtendCode;
            this.templateCode = request.templateCode;
            this.templateParam = request.templateParam;
            this.validTime = request.validTime;
        } 

        /**
         * <p>Specifies whether to automatically replace the signature and retry. This feature is enabled by default. Valid values:</p>
         * <ul>
         * <li><p>1: Enable automatic retry. After this feature is enabled, if the carrier returns a clear failure status within the validity period of the verification code, Alibaba Cloud tries to use other methods to send the verification code to improve the delivery success rate. Other methods include but are not limited to retrying through other carriers and replacing the signature.</p>
         * </li>
         * <li><p>0: Disable automatic retry.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder autoRetry(Long autoRetry) {
            this.putQueryParameter("AutoRetry", autoRetry);
            this.autoRetry = autoRetry;
            return this;
        }

        /**
         * <p>The length of the verification code. Valid values: 4 to 8. Default value: 4.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder codeLength(Long codeLength) {
            this.putQueryParameter("CodeLength", codeLength);
            this.codeLength = codeLength;
            return this;
        }

        /**
         * <p>The type of the generated verification code. This parameter is required when a placeholder is passed for the TemplateParam parameter. The system generates the verification code based on the specified rule. Valid values:</p>
         * <ul>
         * <li>1: Digits only (default).</li>
         * <li>2: Uppercase letters only.</li>
         * <li>3: Lowercase letters only.</li>
         * <li>4: Mixed uppercase and lowercase letters.</li>
         * <li>5: Mixed digits and uppercase letters.</li>
         * <li>6: Mixed digits and lowercase letters.</li>
         * <li>7: Mixed digits, uppercase letters, and lowercase letters.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder codeType(Long codeType) {
            this.putQueryParameter("CodeType", codeType);
            this.codeType = codeType;
            return this;
        }

        /**
         * <p>The country code of the phone number. Default value: 86. Currently, only domestic phone numbers are supported.</p>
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
         * <p>The verification rule that specifies how to handle old verification codes when duplicate verification codes are sent to the same phone number in the same scenario within the validity period. Valid values:</p>
         * <ul>
         * <li><p>1: Overwrite (default). The old verification code becomes invalid.</p>
         * </li>
         * <li><p>2: Retain. Multiple verification codes remain valid and can be verified within their validity periods.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder duplicatePolicy(Long duplicatePolicy) {
            this.putQueryParameter("DuplicatePolicy", duplicatePolicy);
            this.duplicatePolicy = duplicatePolicy;
            return this;
        }

        /**
         * <p>The time interval for sending verification codes. Unit: seconds. This parameter is used for frequency control. Default value: 60.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder interval(Long interval) {
            this.putQueryParameter("Interval", interval);
            this.interval = interval;
            return this;
        }

        /**
         * <p>The external serial number.</p>
         * 
         * <strong>example:</strong>
         * <p>External serial number (pass-through)</p>
         */
        public Builder outId(String outId) {
            this.putQueryParameter("OutId", outId);
            this.outId = outId;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The phone number of the SMS recipient.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>130****0000</p>
         */
        public Builder phoneNumber(String phoneNumber) {
            this.putQueryParameter("PhoneNumber", phoneNumber);
            this.phoneNumber = phoneNumber;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>Specifies whether to return the verification code. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Return the verification code.</li>
         * <li><strong>false</strong>: Do not return the verification code.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder returnVerifyCode(Boolean returnVerifyCode) {
            this.putQueryParameter("ReturnVerifyCode", returnVerifyCode);
            this.returnVerifyCode = returnVerifyCode;
            return this;
        }

        /**
         * <p>The scheme name. If you do not specify this parameter, the default value &quot;Default Scheme&quot; is used. The name can be up to 20 characters in length.</p>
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
         * <p>The signature name. Custom signatures are not supported. Use a complimentary signature provided by the system. You can select the signature to be delivered on the <a href="https://dypns.console.aliyun.com/smsCertParamsConfig/sign">Complimentary Signature Configuration</a> page.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Hengchuanglianzhong</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The extension code for upstream SMS messages. Upstream SMS messages are sent to communication service providers to customize services, complete queries, or handle business operations. These messages are charged based on the standard SMS rates of carriers.</p>
         * <blockquote>
         * <p>The extension code is automatically generated by the system when a signature is created and cannot be manually specified. Ignore this field unless you have special requirements. To use this field, contact your account manager.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1213123</p>
         */
        public Builder smsUpExtendCode(String smsUpExtendCode) {
            this.putQueryParameter("SmsUpExtendCode", smsUpExtendCode);
            this.smsUpExtendCode = smsUpExtendCode;
            return this;
        }

        /**
         * <p>The SMS template code. If you select a complimentary signature for the <code>SignName</code> parameter, you must use a complimentary template to send the SMS. You can select a template that suits your business scenario on the <a href="https://dypns.console.aliyun.com/smsCertParamsConfig/template">Complimentary Template Configuration</a> page.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>100001</p>
         */
        public Builder templateCode(String templateCode) {
            this.putQueryParameter("TemplateCode", templateCode);
            this.templateCode = templateCode;
            return this;
        }

        /**
         * <p>The SMS template parameters. You can pass values for the verification code position in two ways:</p>
         * <ul>
         * <li>Use &quot;##code##&quot; as a placeholder and specify the verification code generation rule by using the CodeType parameter.</li>
         * <li>Pass a specific verification code value to send it directly to the recipient.</li>
         * </ul>
         * <p>Example: If the template content is &quot;Your verification code is ${code}. It is valid for ${min} minutes. Do not disclose it to others.&quot;.
         * <notice>Replace code in the preceding text with the actual parameter name in your applied verification code template.</notice></p>
         * <ul>
         * <li><p>You can pass <code>{&quot;code&quot;:&quot;##code##&quot;,&quot;min&quot;:&quot;5&quot;}</code> for this field to let the system generate a verification code based on the rule.</p>
         * </li>
         * <li><p>Alternatively, you can pass a specific verification code value such as <code>{&quot;code&quot;:&quot;123456&quot;,&quot;min&quot;:&quot;5&quot;}</code>.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>For <code>{&quot;code&quot;:&quot;##code##&quot;,&quot;min&quot;:&quot;5&quot;}</code>, the verification code is dynamically generated by the API and can be verified by Alibaba Cloud API operations.</li>
         * <li>For <code>{&quot;code&quot;:&quot;123456&quot;,&quot;min&quot;:&quot;5&quot;}</code>, the verification code is configured by the user and not dynamically generated by the API. Alibaba Cloud API operations cannot verify it.</li>
         * </ul>
         * </blockquote>
         * <blockquote>
         * <ul>
         * <li>If you need to include line breaks in the JSON string, handle them according to the standard JSON protocol.</li>
         * <li>For template variable specifications, refer to <a href="https://help.aliyun.com/document_detail/108253.html">SMS template specifications</a>.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;code&quot;:&quot;##code##&quot;,&quot;min&quot;:&quot;5&quot;}</p>
         */
        public Builder templateParam(String templateParam) {
            this.putQueryParameter("TemplateParam", templateParam);
            this.templateParam = templateParam;
            return this;
        }

        /**
         * <p>The validity period of the verification code. Unit: seconds. Default value: 300.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        public Builder validTime(Long validTime) {
            this.putQueryParameter("ValidTime", validTime);
            this.validTime = validTime;
            return this;
        }

        @Override
        public SendSmsVerifyCodeRequest build() {
            return new SendSmsVerifyCodeRequest(this);
        } 

    } 

}
