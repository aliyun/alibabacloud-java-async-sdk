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
 * {@link DeleteTunnelRouteRequest} extends {@link RequestModel}
 *
 * <p>DeleteTunnelRouteRequest</p>
 */
public class DeleteTunnelRouteRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TunnelRouteId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long tunnelRouteId;

    private DeleteTunnelRouteRequest(Builder builder) {
        super(builder);
        this.tunnelRouteId = builder.tunnelRouteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteTunnelRouteRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return tunnelRouteId
     */
    public Long getTunnelRouteId() {
        return this.tunnelRouteId;
    }

    public static final class Builder extends Request.Builder<DeleteTunnelRouteRequest, Builder> {
        private Long tunnelRouteId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteTunnelRouteRequest request) {
            super(request);
            this.tunnelRouteId = request.tunnelRouteId;
        } 

        /**
         * <p>The ID of the tunnel route. Both the route and its parent tunnel must be in the active state, and the route must not be referenced.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567891</p>
         */
        public Builder tunnelRouteId(Long tunnelRouteId) {
            this.putQueryParameter("TunnelRouteId", tunnelRouteId);
            this.tunnelRouteId = tunnelRouteId;
            return this;
        }

        @Override
        public DeleteTunnelRouteRequest build() {
            return new DeleteTunnelRouteRequest(this);
        } 

    } 

}
