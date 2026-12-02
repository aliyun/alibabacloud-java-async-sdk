// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link SendTestVerificationRequest} extends {@link RequestModel}
 *
 * <p>SendTestVerificationRequest</p>
 */
public class SendTestVerificationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Phone")
    private String phone;

    private SendTestVerificationRequest(Builder builder) {
        super(builder);
        this.phone = builder.phone;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendTestVerificationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return phone
     */
    public String getPhone() {
        return this.phone;
    }

    public static final class Builder extends Request.Builder<SendTestVerificationRequest, Builder> {
        private String phone; 

        private Builder() {
            super();
        } 

        private Builder(SendTestVerificationRequest request) {
            super(request);
            this.phone = request.phone;
        } 

        /**
         * <p>The phone number to receive the SMS message.</p>
         * 
         * <strong>example:</strong>
         * <p>1390000****</p>
         */
        public Builder phone(String phone) {
            this.putQueryParameter("Phone", phone);
            this.phone = phone;
            return this;
        }

        @Override
        public SendTestVerificationRequest build() {
            return new SendTestVerificationRequest(this);
        } 

    } 

}
