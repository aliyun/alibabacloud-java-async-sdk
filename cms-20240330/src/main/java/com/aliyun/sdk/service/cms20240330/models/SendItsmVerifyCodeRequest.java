// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link SendItsmVerifyCodeRequest} extends {@link RequestModel}
 *
 * <p>SendItsmVerifyCodeRequest</p>
 */
public class SendItsmVerifyCodeRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("contactId")
    private String contactId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("phone")
    private String phone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("phoneCode")
    private String phoneCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("session")
    private String session;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private SendItsmVerifyCodeRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.contactId = builder.contactId;
        this.phone = builder.phone;
        this.phoneCode = builder.phoneCode;
        this.session = builder.session;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendItsmVerifyCodeRequest create() {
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
     * @return contactId
     */
    public String getContactId() {
        return this.contactId;
    }

    /**
     * @return phone
     */
    public String getPhone() {
        return this.phone;
    }

    /**
     * @return phoneCode
     */
    public String getPhoneCode() {
        return this.phoneCode;
    }

    /**
     * @return session
     */
    public String getSession() {
        return this.session;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<SendItsmVerifyCodeRequest, Builder> {
        private String regionId; 
        private String contactId; 
        private String phone; 
        private String phoneCode; 
        private String session; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(SendItsmVerifyCodeRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.contactId = request.contactId;
            this.phone = request.phone;
            this.phoneCode = request.phoneCode;
            this.session = request.session;
            this.workspace = request.workspace;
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
         * <p>The ID of the contact who receives the verification code. When the verification code is sent by this ID, it is sent to the mobile phone number registered for the contact.</p>
         * 
         * <strong>example:</strong>
         * <p>72f1c6e4-2b35-4d90-8fa1-eca70b439d26</p>
         */
        public Builder contactId(String contactId) {
            this.putQueryParameter("contactId", contactId);
            this.contactId = contactId;
            return this;
        }

        /**
         * <p>The mobile phone number used to receive the verification code in the H5 process. The number must match the registered and verified number of the contact. You can specify the country or region code by using <code>phoneCode</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>138****0000</p>
         */
        public Builder phone(String phone) {
            this.putQueryParameter("phone", phone);
            this.phone = phone;
            return this;
        }

        /**
         * <p>The country code of the phone number, such as 86, 852, or 65. If this parameter is not specified or is set to 86, the number is considered a number in the Chinese mainland. If the value is not 86, the downstream service concatenates the number in the 00<country code><phone number> format.</p>
         * 
         * <strong>example:</strong>
         * <p>86</p>
         */
        public Builder phoneCode(String phoneCode) {
            this.putQueryParameter("phoneCode", phoneCode);
            this.phoneCode = phoneCode;
            return this;
        }

        /**
         * <p>The H5 session token for ITSM. When sending a verification code by mobile phone number through an H5 session, pass this parameter together with <code>phone</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>[REDACTED JWT]</p>
         */
        public Builder session(String session) {
            this.putQueryParameter("session", session);
            this.session = session;
            return this;
        }

        /**
         * <p>The name of the CloudMonitor workspace used when sending the verification code by contact ID. The H5 process uses the workspace in the session.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-1234567890123456-cn-hangzhou</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public SendItsmVerifyCodeRequest build() {
            return new SendItsmVerifyCodeRequest(this);
        } 

    } 

}
