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
 * {@link GetTunnelRouteRequest} extends {@link RequestModel}
 *
 * <p>GetTunnelRouteRequest</p>
 */
public class GetTunnelRouteRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TunnelRouteId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long tunnelRouteId;

    private GetTunnelRouteRequest(Builder builder) {
        super(builder);
        this.tunnelRouteId = builder.tunnelRouteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTunnelRouteRequest create() {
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

    public static final class Builder extends Request.Builder<GetTunnelRouteRequest, Builder> {
        private Long tunnelRouteId; 

        private Builder() {
            super();
        } 

        private Builder(GetTunnelRouteRequest request) {
            super(request);
            this.tunnelRouteId = request.tunnelRouteId;
        } 

        /**
         * <p>The tunnel route ID.</p>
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
        public GetTunnelRouteRequest build() {
            return new GetTunnelRouteRequest(this);
        } 

    } 

}
