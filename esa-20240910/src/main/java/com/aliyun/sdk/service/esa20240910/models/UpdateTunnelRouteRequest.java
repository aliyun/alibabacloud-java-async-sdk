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
 * {@link UpdateTunnelRouteRequest} extends {@link RequestModel}
 *
 * <p>UpdateTunnelRouteRequest</p>
 */
public class UpdateTunnelRouteRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 512)
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TunnelRouteId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long tunnelRouteId;

    private UpdateTunnelRouteRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.tunnelRouteId = builder.tunnelRouteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateTunnelRouteRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return tunnelRouteId
     */
    public Long getTunnelRouteId() {
        return this.tunnelRouteId;
    }

    public static final class Builder extends Request.Builder<UpdateTunnelRouteRequest, Builder> {
        private String description; 
        private Long tunnelRouteId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateTunnelRouteRequest request) {
            super(request);
            this.description = request.description;
            this.tunnelRouteId = request.tunnelRouteId;
        } 

        /**
         * <p>The description of the tunnel route. The description can be up to 512 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Production cluster</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The ID of the tunnel route. Both the route and its parent tunnel must be in the active state.</p>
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
        public UpdateTunnelRouteRequest build() {
            return new UpdateTunnelRouteRequest(this);
        } 

    } 

}
