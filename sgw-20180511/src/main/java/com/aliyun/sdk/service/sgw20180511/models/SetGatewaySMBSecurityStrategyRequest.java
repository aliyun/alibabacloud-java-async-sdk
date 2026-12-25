// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link SetGatewaySMBSecurityStrategyRequest} extends {@link RequestModel}
 *
 * <p>SetGatewaySMBSecurityStrategyRequest</p>
 */
public class SetGatewaySMBSecurityStrategyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityStrategy")
    private String securityStrategy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmbEncryptStrategy")
    private String smbEncryptStrategy;

    private SetGatewaySMBSecurityStrategyRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.securityStrategy = builder.securityStrategy;
        this.securityToken = builder.securityToken;
        this.smbEncryptStrategy = builder.smbEncryptStrategy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetGatewaySMBSecurityStrategyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return securityStrategy
     */
    public String getSecurityStrategy() {
        return this.securityStrategy;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return smbEncryptStrategy
     */
    public String getSmbEncryptStrategy() {
        return this.smbEncryptStrategy;
    }

    public static final class Builder extends Request.Builder<SetGatewaySMBSecurityStrategyRequest, Builder> {
        private String gatewayId; 
        private String securityStrategy; 
        private String securityToken; 
        private String smbEncryptStrategy; 

        private Builder() {
            super();
        } 

        private Builder(SetGatewaySMBSecurityStrategyRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.securityStrategy = request.securityStrategy;
            this.securityToken = request.securityToken;
            this.smbEncryptStrategy = request.smbEncryptStrategy;
        } 

        /**
         * <p>The ID of the gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-0001xv7je3580031***</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The security level. Valid values:</p>
         * <ul>
         * <li>ClientNegotiated: client negotiation</li>
         * <li>EnforceSigning: enforced signing</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>EnforceSigning</p>
         */
        public Builder securityStrategy(String securityStrategy) {
            this.putQueryParameter("SecurityStrategy", securityStrategy);
            this.securityStrategy = securityStrategy;
            return this;
        }

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        /**
         * <p>The SMB encryption level. Valid values:</p>
         * <ul>
         * <li>ClientNegotiated: client negotiation</li>
         * <li>EnforceEncryption: enforced encryption (AES-128-CCM)</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>EnforceEncryption</p>
         */
        public Builder smbEncryptStrategy(String smbEncryptStrategy) {
            this.putQueryParameter("SmbEncryptStrategy", smbEncryptStrategy);
            this.smbEncryptStrategy = smbEncryptStrategy;
            return this;
        }

        @Override
        public SetGatewaySMBSecurityStrategyRequest build() {
            return new SetGatewaySMBSecurityStrategyRequest(this);
        } 

    } 

}
