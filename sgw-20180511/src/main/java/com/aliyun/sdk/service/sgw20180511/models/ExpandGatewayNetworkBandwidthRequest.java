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
 * {@link ExpandGatewayNetworkBandwidthRequest} extends {@link RequestModel}
 *
 * <p>ExpandGatewayNetworkBandwidthRequest</p>
 */
public class ExpandGatewayNetworkBandwidthRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NewNetworkBandwidth")
    private Integer newNetworkBandwidth;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private ExpandGatewayNetworkBandwidthRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.newNetworkBandwidth = builder.newNetworkBandwidth;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExpandGatewayNetworkBandwidthRequest create() {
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
     * @return newNetworkBandwidth
     */
    public Integer getNewNetworkBandwidth() {
        return this.newNetworkBandwidth;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<ExpandGatewayNetworkBandwidthRequest, Builder> {
        private String gatewayId; 
        private Integer newNetworkBandwidth; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(ExpandGatewayNetworkBandwidthRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.newNetworkBandwidth = request.newNetworkBandwidth;
            this.securityToken = request.securityToken;
        } 

        /**
         * <p>The ID of the gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000eg44nmxbsfwbv****</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The new network bandwidth. Unit: Mbit/s. Valid values: a value that is greater than the current bandwidth up to 200.</p>
         * <blockquote>
         * <ul>
         * <li>This parameter is required.</li>
         * <li>The peak bandwidth is for reference only and does not indicate a service level agreement (SLA). It specifies the upper limit of the bandwidth.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder newNetworkBandwidth(Integer newNetworkBandwidth) {
            this.putQueryParameter("NewNetworkBandwidth", newNetworkBandwidth);
            this.newNetworkBandwidth = newNetworkBandwidth;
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

        @Override
        public ExpandGatewayNetworkBandwidthRequest build() {
            return new ExpandGatewayNetworkBandwidthRequest(this);
        } 

    } 

}
