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
 * {@link ModifyUserPasswordExpireDaysRequest} extends {@link RequestModel}
 *
 * <p>ModifyUserPasswordExpireDaysRequest</p>
 */
public class ModifyUserPasswordExpireDaysRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EndUserIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> endUserIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PasswordExpireDays")
    private Integer passwordExpireDays;

    private ModifyUserPasswordExpireDaysRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.endUserIds = builder.endUserIds;
        this.passwordExpireDays = builder.passwordExpireDays;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyUserPasswordExpireDaysRequest create() {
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
     * @return endUserIds
     */
    public java.util.List<String> getEndUserIds() {
        return this.endUserIds;
    }

    /**
     * @return passwordExpireDays
     */
    public Integer getPasswordExpireDays() {
        return this.passwordExpireDays;
    }

    public static final class Builder extends Request.Builder<ModifyUserPasswordExpireDaysRequest, Builder> {
        private String businessChannel; 
        private java.util.List<String> endUserIds; 
        private Integer passwordExpireDays; 

        private Builder() {
            super();
        } 

        private Builder(ModifyUserPasswordExpireDaysRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.endUserIds = request.endUserIds;
            this.passwordExpireDays = request.passwordExpireDays;
        } 

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putBodyParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The list of usernames for which to set the password expiration period.</p>
         * <p>This parameter is required.</p>
         */
        public Builder endUserIds(java.util.List<String> endUserIds) {
            this.putBodyParameter("EndUserIds", endUserIds);
            this.endUserIds = endUserIds;
            return this;
        }

        /**
         * <p>The password expiration period for the user, in days.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder passwordExpireDays(Integer passwordExpireDays) {
            this.putBodyParameter("PasswordExpireDays", passwordExpireDays);
            this.passwordExpireDays = passwordExpireDays;
            return this;
        }

        @Override
        public ModifyUserPasswordExpireDaysRequest build() {
            return new ModifyUserPasswordExpireDaysRequest(this);
        } 

    } 

}
