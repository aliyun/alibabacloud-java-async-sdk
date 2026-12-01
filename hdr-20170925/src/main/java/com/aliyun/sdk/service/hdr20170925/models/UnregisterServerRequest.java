// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link UnregisterServerRequest} extends {@link RequestModel}
 *
 * <p>UnregisterServerRequest</p>
 */
public class UnregisterServerRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serverId;

    private UnregisterServerRequest(Builder builder) {
        super(builder);
        this.securityToken = builder.securityToken;
        this.serverId = builder.serverId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UnregisterServerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return serverId
     */
    public String getServerId() {
        return this.serverId;
    }

    public static final class Builder extends Request.Builder<UnregisterServerRequest, Builder> {
        private String securityToken; 
        private String serverId; 

        private Builder() {
            super();
        } 

        private Builder(UnregisterServerRequest request) {
            super(request);
            this.securityToken = request.securityToken;
            this.serverId = request.serverId;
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
         * <p>The ID of the protected server.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sr-000jf20efavec47ucq5g</p>
         */
        public Builder serverId(String serverId) {
            this.putQueryParameter("ServerId", serverId);
            this.serverId = serverId;
            return this;
        }

        @Override
        public UnregisterServerRequest build() {
            return new UnregisterServerRequest(this);
        } 

    } 

}
