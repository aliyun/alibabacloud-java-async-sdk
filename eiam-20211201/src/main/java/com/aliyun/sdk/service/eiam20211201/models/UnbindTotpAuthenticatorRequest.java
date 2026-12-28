// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eiam20211201.models;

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
 * {@link UnbindTotpAuthenticatorRequest} extends {@link RequestModel}
 *
 * <p>UnbindTotpAuthenticatorRequest</p>
 */
public class UnbindTotpAuthenticatorRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TotpAuthenticatorId")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String totpAuthenticatorId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String userId;

    private UnbindTotpAuthenticatorRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.instanceId = builder.instanceId;
        this.totpAuthenticatorId = builder.totpAuthenticatorId;
        this.userId = builder.userId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UnbindTotpAuthenticatorRequest create() {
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
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return totpAuthenticatorId
     */
    public String getTotpAuthenticatorId() {
        return this.totpAuthenticatorId;
    }

    /**
     * @return userId
     */
    public String getUserId() {
        return this.userId;
    }

    public static final class Builder extends Request.Builder<UnbindTotpAuthenticatorRequest, Builder> {
        private String regionId; 
        private String instanceId; 
        private String totpAuthenticatorId; 
        private String userId; 

        private Builder() {
            super();
        } 

        private Builder(UnbindTotpAuthenticatorRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.instanceId = request.instanceId;
            this.totpAuthenticatorId = request.totpAuthenticatorId;
            this.userId = request.userId;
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
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The unique identifier of the OTP server. If this parameter is not specified, the default value is iauthn_totp (standard TOTP).</p>
         * 
         * <strong>example:</strong>
         * <p>iauthn_totp</p>
         */
        public Builder totpAuthenticatorId(String totpAuthenticatorId) {
            this.putQueryParameter("TotpAuthenticatorId", totpAuthenticatorId);
            this.totpAuthenticatorId = totpAuthenticatorId;
            return this;
        }

        /**
         * <p>UserID</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user_1asdfghjmnbcxxxxx</p>
         */
        public Builder userId(String userId) {
            this.putQueryParameter("UserId", userId);
            this.userId = userId;
            return this;
        }

        @Override
        public UnbindTotpAuthenticatorRequest build() {
            return new UnbindTotpAuthenticatorRequest(this);
        } 

    } 

}
