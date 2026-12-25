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
 * {@link RestartFileSharesRequest} extends {@link RequestModel}
 *
 * <p>RestartFileSharesRequest</p>
 */
public class RestartFileSharesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ShareProtocol")
    @com.aliyun.core.annotation.Validation(required = true)
    private String shareProtocol;

    private RestartFileSharesRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.securityToken = builder.securityToken;
        this.shareProtocol = builder.shareProtocol;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RestartFileSharesRequest create() {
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
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return shareProtocol
     */
    public String getShareProtocol() {
        return this.shareProtocol;
    }

    public static final class Builder extends Request.Builder<RestartFileSharesRequest, Builder> {
        private String gatewayId; 
        private String securityToken; 
        private String shareProtocol; 

        private Builder() {
            super();
        } 

        private Builder(RestartFileSharesRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.securityToken = request.securityToken;
            this.shareProtocol = request.shareProtocol;
        } 

        /**
         * <p>The gateway ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000eg44nmxbsfwbvq***</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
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
         * <p>The type of file sharing. Valid values:</p>
         * <ul>
         * <li><p>SMB</p>
         * </li>
         * <li><p>NFS</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>NFS</p>
         */
        public Builder shareProtocol(String shareProtocol) {
            this.putQueryParameter("ShareProtocol", shareProtocol);
            this.shareProtocol = shareProtocol;
            return this;
        }

        @Override
        public RestartFileSharesRequest build() {
            return new RestartFileSharesRequest(this);
        } 

    } 

}
