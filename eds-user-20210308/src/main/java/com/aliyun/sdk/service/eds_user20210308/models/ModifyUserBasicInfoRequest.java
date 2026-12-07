// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link ModifyUserBasicInfoRequest} extends {@link RequestModel}
 *
 * <p>ModifyUserBasicInfoRequest</p>
 */
public class ModifyUserBasicInfoRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Email")
    private String email;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndUserId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Phone")
    private String phone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RealNickName")
    private String realNickName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    private ModifyUserBasicInfoRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.email = builder.email;
        this.endUserId = builder.endUserId;
        this.phone = builder.phone;
        this.realNickName = builder.realNickName;
        this.remark = builder.remark;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyUserBasicInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return email
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * @return endUserId
     */
    public String getEndUserId() {
        return this.endUserId;
    }

    /**
     * @return phone
     */
    public String getPhone() {
        return this.phone;
    }

    /**
     * @return realNickName
     */
    public String getRealNickName() {
        return this.realNickName;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    public static final class Builder extends Request.Builder<ModifyUserBasicInfoRequest, Builder> {
        private String businessChannel; 
        private String email; 
        private String endUserId; 
        private String phone; 
        private String realNickName; 
        private String remark; 

        private Builder() {
            super();
        } 

        private Builder(ModifyUserBasicInfoRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.email = request.email;
            this.endUserId = request.endUserId;
            this.phone = request.phone;
            this.realNickName = request.realNickName;
            this.remark = request.remark;
        } 

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The email address of the convenience account.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:username@example.com">username@example.com</a></p>
         */
        public Builder email(String email) {
            this.putQueryParameter("Email", email);
            this.email = email;
            return this;
        }

        /**
         * <p>The username of the convenience account.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        public Builder endUserId(String endUserId) {
            this.putQueryParameter("EndUserId", endUserId);
            this.endUserId = endUserId;
            return this;
        }

        /**
         * <p>The phone number of the convenience account.</p>
         * 
         * <strong>example:</strong>
         * <p>1381111****</p>
         */
        public Builder phone(String phone) {
            this.putQueryParameter("Phone", phone);
            this.phone = phone;
            return this;
        }

        /**
         * <p>The actual nickname of the convenience account.</p>
         * 
         * <strong>example:</strong>
         * <p>John Doe</p>
         */
        public Builder realNickName(String realNickName) {
            this.putQueryParameter("RealNickName", realNickName);
            this.realNickName = realNickName;
            return this;
        }

        /**
         * <p>The remarks for the convenience account.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D department account</p>
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        @Override
        public ModifyUserBasicInfoRequest build() {
            return new ModifyUserBasicInfoRequest(this);
        } 

    } 

}
