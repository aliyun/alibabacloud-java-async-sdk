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
 * {@link UpdateVpcTunnelRequest} extends {@link RequestModel}
 *
 * <p>UpdateVpcTunnelRequest</p>
 */
public class UpdateVpcTunnelRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 512)
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VpcTunnelId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long vpcTunnelId;

    private UpdateVpcTunnelRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.vpcTunnelId = builder.vpcTunnelId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateVpcTunnelRequest create() {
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
     * @return vpcTunnelId
     */
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

    public static final class Builder extends Request.Builder<UpdateVpcTunnelRequest, Builder> {
        private String description; 
        private Long vpcTunnelId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateVpcTunnelRequest request) {
            super(request);
            this.description = request.description;
            this.vpcTunnelId = request.vpcTunnelId;
        } 

        /**
         * <p>The description of the VPC tunnel. The description can be up to 512 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Office VPC back-to-origin tunnel</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The ID of the VPC tunnel.</p>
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
        public UpdateVpcTunnelRequest build() {
            return new UpdateVpcTunnelRequest(this);
        } 

    } 

}
