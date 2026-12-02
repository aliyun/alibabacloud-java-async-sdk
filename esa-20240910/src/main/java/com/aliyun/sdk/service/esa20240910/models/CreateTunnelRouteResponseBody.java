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
 * {@link CreateTunnelRouteResponseBody} extends {@link TeaModel}
 *
 * <p>CreateTunnelRouteResponseBody</p>
 */
public class CreateTunnelRouteResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("TunnelRouteId")
    private Long tunnelRouteId;

    private CreateTunnelRouteResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.tunnelRouteId = builder.tunnelRouteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateTunnelRouteResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tunnelRouteId
     */
    public Long getTunnelRouteId() {
        return this.tunnelRouteId;
    }

    public static final class Builder {
        private String requestId; 
        private String status; 
        private Long tunnelRouteId; 

        private Builder() {
        } 

        private Builder(CreateTunnelRouteResponseBody model) {
            this.requestId = model.requestId;
            this.status = model.status;
            this.tunnelRouteId = model.tunnelRouteId;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-1234-5678-9012-E1F2G3H4I5J6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The tunnel route status.</p>
         * 
         * <strong>example:</strong>
         * <p>init</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The tunnel route ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567891</p>
         */
        public Builder tunnelRouteId(Long tunnelRouteId) {
            this.tunnelRouteId = tunnelRouteId;
            return this;
        }

        public CreateTunnelRouteResponseBody build() {
            return new CreateTunnelRouteResponseBody(this);
        } 

    } 

}
