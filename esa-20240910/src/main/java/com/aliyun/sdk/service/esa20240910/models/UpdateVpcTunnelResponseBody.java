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
 * {@link UpdateVpcTunnelResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateVpcTunnelResponseBody</p>
 */
public class UpdateVpcTunnelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("VpcTunnelId")
    private Long vpcTunnelId;

    private UpdateVpcTunnelResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.vpcTunnelId = builder.vpcTunnelId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateVpcTunnelResponseBody create() {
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
     * @return vpcTunnelId
     */
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

    public static final class Builder {
        private String requestId; 
        private String status; 
        private Long vpcTunnelId; 

        private Builder() {
        } 

        private Builder(UpdateVpcTunnelResponseBody model) {
            this.requestId = model.requestId;
            this.status = model.status;
            this.vpcTunnelId = model.vpcTunnelId;
        } 

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-1234-5678-9012-E1F2G3H4I5J6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status of the VPC tunnel.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The ID of the VPC tunnel.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        public Builder vpcTunnelId(Long vpcTunnelId) {
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }

        public UpdateVpcTunnelResponseBody build() {
            return new UpdateVpcTunnelResponseBody(this);
        } 

    } 

}
