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
 * {@link VerifySmsCodeRequest} extends {@link RequestModel}
 *
 * <p>VerifySmsCodeRequest</p>
 */
public class VerifySmsCodeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private String phoneNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmsCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String smsCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmsToken")
    @com.aliyun.core.annotation.Validation(required = true)
    private String smsToken;

    private VerifySmsCodeRequest(Builder builder) {
        super(builder);
        this.phoneNumber = builder.phoneNumber;
        this.smsCode = builder.smsCode;
        this.smsToken = builder.smsToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static VerifySmsCodeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return phoneNumber
     */
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    /**
     * @return smsCode
     */
    public String getSmsCode() {
        return this.smsCode;
    }

    /**
     * @return smsToken
     */
    public String getSmsToken() {
        return this.smsToken;
    }

    public static final class Builder extends Request.Builder<VerifySmsCodeRequest, Builder> {
        private String phoneNumber; 
        private String smsCode; 
        private String smsToken; 

        private Builder() {
            super();
        } 

        private Builder(VerifySmsCodeRequest request) {
            super(request);
            this.phoneNumber = request.phoneNumber;
            this.smsCode = request.smsCode;
            this.smsToken = request.smsToken;
        } 

        /**
         * <p>The mobile phone number. This parameter is returned when the SMS verification code is obtained.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1321111****</p>
         */
        public Builder phoneNumber(String phoneNumber) {
            this.putQueryParameter("PhoneNumber", phoneNumber);
            this.phoneNumber = phoneNumber;
            return this;
        }

        /**
         * <p>The verification code.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12****</p>
         */
        public Builder smsCode(String smsCode) {
            this.putQueryParameter("SmsCode", smsCode);
            this.smsCode = smsCode;
            return this;
        }

        /**
         * <p>The SMS token.
         * When you successfully call the operation for sending verification codes in the SMS verification code SDK, the end user receives an SMS verification code, and the SDK returns an SmsToken for SMS verification code validation. For Android clients, call the sendVerifyCode operation to send the verification code. For iOS clients, call the sendVerifyCodeWithTimeout operation to send the verification code. For more information, see <a href="https://help.aliyun.com/document_detail/400434.html">Integration overview</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sddsbvdbvjd****</p>
         */
        public Builder smsToken(String smsToken) {
            this.putQueryParameter("SmsToken", smsToken);
            this.smsToken = smsToken;
            return this;
        }

        @Override
        public VerifySmsCodeRequest build() {
            return new VerifySmsCodeRequest(this);
        } 

    } 

}
