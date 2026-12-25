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
 * {@link RemoveSharesFromExpressSyncRequest} extends {@link RequestModel}
 *
 * <p>RemoveSharesFromExpressSyncRequest</p>
 */
public class RemoveSharesFromExpressSyncRequest extends Request {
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

    private RemoveSharesFromExpressSyncRequest(Builder builder) {
        super(builder);
        this.expressSyncId = builder.expressSyncId;
        this.gatewayShares = builder.gatewayShares;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveSharesFromExpressSyncRequest create() {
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

    public static final class Builder extends Request.Builder<RemoveSharesFromExpressSyncRequest, Builder> {
        private String expressSyncId; 
        private String gatewayShares; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(RemoveSharesFromExpressSyncRequest request) {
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
         * <p>The names of the gateway shares. You can delete multiple shares. The JSON format is:</p>
         * <ul>
         * <li>{&quot;Gateway ID 1&quot;:&quot;Share 1,Share 2&quot;,&quot;Gateway ID 2&quot;:&quot;Share 1,Share 2&quot;}</li>
         * </ul>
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
        public RemoveSharesFromExpressSyncRequest build() {
            return new RemoveSharesFromExpressSyncRequest(this);
        } 

    } 

}
