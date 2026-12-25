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
 * {@link AddSharesToExpressSyncRequest} extends {@link RequestModel}
 *
 * <p>AddSharesToExpressSyncRequest</p>
 */
public class AddSharesToExpressSyncRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpressSyncId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String expressSyncId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayShares")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayShares;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private AddSharesToExpressSyncRequest(Builder builder) {
        super(builder);
        this.expressSyncId = builder.expressSyncId;
        this.gatewayShares = builder.gatewayShares;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddSharesToExpressSyncRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expressSyncId
     */
    public String getExpressSyncId() {
        return this.expressSyncId;
    }

    /**
     * @return gatewayShares
     */
    public String getGatewayShares() {
        return this.gatewayShares;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<AddSharesToExpressSyncRequest, Builder> {
        private String expressSyncId; 
        private String gatewayShares; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(AddSharesToExpressSyncRequest request) {
            super(request);
            this.expressSyncId = request.expressSyncId;
            this.gatewayShares = request.gatewayShares;
            this.securityToken = request.securityToken;
        } 

        /**
         * <p>The ID of the express synchronization group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sync-0001xv7je357xn8tr***</p>
         */
        public Builder expressSyncId(String expressSyncId) {
            this.putQueryParameter("ExpressSyncId", expressSyncId);
            this.expressSyncId = expressSyncId;
            return this;
        }

        /**
         * <p>The names of the gateway shares. You can add multiple shares. The value is in JSON format. Example: {&quot;GatewayId1&quot;:&quot;Share1,Share2&quot;,&quot;GatewayId2&quot;:&quot;Share1,Share2&quot;}.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;gw-000gwgp0j3jp8cb3t***&quot;:&quot;share1,share2&quot;,&quot;gw-0001b2otnkdzte62j***&quot;:&quot;weekly&quot;}</p>
         */
        public Builder gatewayShares(String gatewayShares) {
            this.putQueryParameter("GatewayShares", gatewayShares);
            this.gatewayShares = gatewayShares;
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

        @Override
        public AddSharesToExpressSyncRequest build() {
            return new AddSharesToExpressSyncRequest(this);
        } 

    } 

}
