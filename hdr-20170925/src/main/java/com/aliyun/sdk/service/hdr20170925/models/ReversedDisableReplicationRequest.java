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
 * {@link ReversedDisableReplicationRequest} extends {@link RequestModel}
 *
 * <p>ReversedDisableReplicationRequest</p>
 */
public class ReversedDisableReplicationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerId")
    private String serverId;

    private ReversedDisableReplicationRequest(Builder builder) {
        super(builder);
        this.securityToken = builder.securityToken;
        this.serverId = builder.serverId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReversedDisableReplicationRequest create() {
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

    public static final class Builder extends Request.Builder<ReversedDisableReplicationRequest, Builder> {
        private String securityToken; 
        private String serverId; 

        private Builder() {
            super();
        } 

        private Builder(ReversedDisableReplicationRequest request) {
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
         * <p>ID of the protected server.</p>
         * 
         * <strong>example:</strong>
         * <p>sr-000cm9ax8sh2i6pc16u9</p>
         */
        public Builder serverId(String serverId) {
            this.putQueryParameter("ServerId", serverId);
            this.serverId = serverId;
            return this;
        }

        @Override
        public ReversedDisableReplicationRequest build() {
            return new ReversedDisableReplicationRequest(this);
        } 

    } 

}
