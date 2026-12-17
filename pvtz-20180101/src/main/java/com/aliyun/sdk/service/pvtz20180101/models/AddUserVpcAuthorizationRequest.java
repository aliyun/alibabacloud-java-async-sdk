// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pvtz20180101.models;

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
 * {@link AddUserVpcAuthorizationRequest} extends {@link RequestModel}
 *
 * <p>AddUserVpcAuthorizationRequest</p>
 */
public class AddUserVpcAuthorizationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthChannel")
    private String authChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthCode")
    private String authCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthType")
    private String authType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthorizedUserId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long authorizedUserId;

    private AddUserVpcAuthorizationRequest(Builder builder) {
        super(builder);
        this.authChannel = builder.authChannel;
        this.authCode = builder.authCode;
        this.authType = builder.authType;
        this.authorizedUserId = builder.authorizedUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddUserVpcAuthorizationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authChannel
     */
    public String getAuthChannel() {
        return this.authChannel;
    }

    /**
     * @return authCode
     */
    public String getAuthCode() {
        return this.authCode;
    }

    /**
     * @return authType
     */
    public String getAuthType() {
        return this.authType;
    }

    /**
     * @return authorizedUserId
     */
    public Long getAuthorizedUserId() {
        return this.authorizedUserId;
    }

    public static final class Builder extends Request.Builder<AddUserVpcAuthorizationRequest, Builder> {
        private String authChannel; 
        private String authCode; 
        private String authType; 
        private Long authorizedUserId; 

        private Builder() {
            super();
        } 

        private Builder(AddUserVpcAuthorizationRequest request) {
            super(request);
            this.authChannel = request.authChannel;
            this.authCode = request.authCode;
            this.authType = request.authType;
            this.authorizedUserId = request.authorizedUserId;
        } 

        /**
         * <p>The authorization channel. Valid values:</p>
         * <ul>
         * <li>AUTH_CODE: verification code authorization.</li>
         * <li>RESOURCE_DIRECTORY: resource directory authorization.</li>
         * </ul>
         * <p>Default value: AUTH_CODE.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTH_CODE</p>
         */
        public Builder authChannel(String authChannel) {
            this.putQueryParameter("AuthChannel", authChannel);
            this.authChannel = authChannel;
            return this;
        }

        /**
         * <p>The verification code.</p>
         * <blockquote>
         * <ul>
         * <li>If AuthChannel is empty or set to AUTH_CODE, specify the verification code.  </li>
         * <li>In other cases, specify a random 6-digit number, such as 123456.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder authCode(String authCode) {
            this.putQueryParameter("AuthCode", authCode);
            this.authCode = authCode;
            return this;
        }

        /**
         * <p>The authorization type. Valid values:</p>
         * <ul>
         * <li>NORMAL: normal authorization.</li>
         * <li>CLOUD_PRODUCT: cloud product authorization.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        public Builder authType(String authType) {
            this.putQueryParameter("AuthType", authType);
            this.authType = authType;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud account that owns the authorized resource.</p>
         * <blockquote>
         * <p>Cross-account authorization only supports Alibaba Cloud accounts (primary accounts) and does not support RAM users. Only accounts within the same site can be associated, such as between Alibaba Cloud China Website (<a href="http://www.aliyun.com">www.aliyun.com</a>) accounts or between Alibaba Cloud International Website (<a href="http://www.alibabacloud.com">www.alibabacloud.com</a>) accounts. Cross-site association is not supported, such as between a China Website account and an International Website account.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>141339776561****</p>
         */
        public Builder authorizedUserId(Long authorizedUserId) {
            this.putQueryParameter("AuthorizedUserId", authorizedUserId);
            this.authorizedUserId = authorizedUserId;
            return this;
        }

        @Override
        public AddUserVpcAuthorizationRequest build() {
            return new AddUserVpcAuthorizationRequest(this);
        } 

    } 

}
