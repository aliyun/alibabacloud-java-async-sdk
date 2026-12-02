// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link DeleteVpcTunnelRequest} extends {@link RequestModel}
 *
 * <p>DeleteVpcTunnelRequest</p>
 */
public class DeleteVpcTunnelRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VpcTunnelId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long vpcTunnelId;

    private DeleteVpcTunnelRequest(Builder builder) {
        super(builder);
        this.vpcTunnelId = builder.vpcTunnelId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteVpcTunnelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return vpcTunnelId
     */
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

    public static final class Builder extends Request.Builder<DeleteVpcTunnelRequest, Builder> {
        private Long vpcTunnelId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteVpcTunnelRequest request) {
            super(request);
            this.vpcTunnelId = request.vpcTunnelId;
        } 

        /**
         * <p>The ID of the VPC tunnel. The tunnel must be in the active state, and its routes must not be referenced by DNS records or source address pools.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        public Builder vpcTunnelId(Long vpcTunnelId) {
            this.putQueryParameter("VpcTunnelId", vpcTunnelId);
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }

        @Override
        public DeleteVpcTunnelRequest build() {
            return new DeleteVpcTunnelRequest(this);
        } 

    } 

}
