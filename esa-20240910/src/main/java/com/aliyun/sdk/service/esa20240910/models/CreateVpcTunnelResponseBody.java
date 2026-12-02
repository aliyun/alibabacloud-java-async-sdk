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
 * {@link CreateVpcTunnelResponseBody} extends {@link TeaModel}
 *
 * <p>CreateVpcTunnelResponseBody</p>
 */
public class CreateVpcTunnelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("TunnelRouteIds")
    private java.util.List<Long> tunnelRouteIds;

    @com.aliyun.core.annotation.NameInMap("VpcTunnelId")
    private Long vpcTunnelId;

    private CreateVpcTunnelResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.tunnelRouteIds = builder.tunnelRouteIds;
        this.vpcTunnelId = builder.vpcTunnelId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateVpcTunnelResponseBody create() {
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
     * @return tunnelRouteIds
     */
    public java.util.List<Long> getTunnelRouteIds() {
        return this.tunnelRouteIds;
    }

    /**
     * @return vpcTunnelId
     */
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

    public static final class Builder {
        private String requestId; 
        private String status; 
        private java.util.List<Long> tunnelRouteIds; 
        private Long vpcTunnelId; 

        private Builder() {
        } 

        private Builder(CreateVpcTunnelResponseBody model) {
            this.requestId = model.requestId;
            this.status = model.status;
            this.tunnelRouteIds = model.tunnelRouteIds;
            this.vpcTunnelId = model.vpcTunnelId;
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
         * <p>The VPC tunnel status.</p>
         * 
         * <strong>example:</strong>
         * <p>init</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The list of tunnel route IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[1234567891]</p>
         */
        public Builder tunnelRouteIds(java.util.List<Long> tunnelRouteIds) {
            this.tunnelRouteIds = tunnelRouteIds;
            return this;
        }

        /**
         * <p>The VPC tunnel ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        public Builder vpcTunnelId(Long vpcTunnelId) {
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }

        public CreateVpcTunnelResponseBody build() {
            return new CreateVpcTunnelResponseBody(this);
        } 

    } 

}
