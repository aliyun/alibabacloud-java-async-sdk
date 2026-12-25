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
 * {@link VerifyItsmOperatorRequest} extends {@link RequestModel}
 *
 * <p>VerifyItsmOperatorRequest</p>
 */
public class VerifyItsmOperatorRequest extends Request {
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

    private VerifyItsmOperatorRequest(Builder builder) {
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

    public static VerifyItsmOperatorRequest create() {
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

    public static final class Builder extends Request.Builder<VerifyItsmOperatorRequest, Builder> {
        private String regionId; 
        private String contactId; 
        private String phone; 
        private String phoneCode; 
        private String session; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(VerifyItsmOperatorRequest request) {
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
         * contactId.
         */
        public Builder contactId(String contactId) {
            this.putQueryParameter("contactId", contactId);
            this.contactId = contactId;
            return this;
        }

        /**
         * phone.
         */
        public Builder phone(String phone) {
            this.putQueryParameter("phone", phone);
            this.phone = phone;
            return this;
        }

        /**
         * phoneCode.
         */
        public Builder phoneCode(String phoneCode) {
            this.putQueryParameter("phoneCode", phoneCode);
            this.phoneCode = phoneCode;
            return this;
        }

        /**
         * session.
         */
        public Builder session(String session) {
            this.putQueryParameter("session", session);
            this.session = session;
            return this;
        }

        /**
         * workspace.
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public VerifyItsmOperatorRequest build() {
            return new VerifyItsmOperatorRequest(this);
        } 

    } 

}
