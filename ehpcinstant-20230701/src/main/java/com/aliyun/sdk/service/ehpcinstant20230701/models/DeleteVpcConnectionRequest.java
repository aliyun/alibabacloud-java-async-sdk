// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ehpcinstant20230701.models;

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
 * {@link DeleteVpcConnectionRequest} extends {@link RequestModel}
 *
 * <p>DeleteVpcConnectionRequest</p>
 */
public class DeleteVpcConnectionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VpcConnectionId")
    private String vpcConnectionId;

    private DeleteVpcConnectionRequest(Builder builder) {
        super(builder);
        this.vpcConnectionId = builder.vpcConnectionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteVpcConnectionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return vpcConnectionId
     */
    public String getVpcConnectionId() {
        return this.vpcConnectionId;
    }

    public static final class Builder extends Request.Builder<DeleteVpcConnectionRequest, Builder> {
        private String vpcConnectionId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteVpcConnectionRequest request) {
            super(request);
            this.vpcConnectionId = request.vpcConnectionId;
        } 

        /**
         * <p>The network connectivity ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vc-xxx</p>
         */
        public Builder vpcConnectionId(String vpcConnectionId) {
            this.putQueryParameter("VpcConnectionId", vpcConnectionId);
            this.vpcConnectionId = vpcConnectionId;
            return this;
        }

        @Override
        public DeleteVpcConnectionRequest build() {
            return new DeleteVpcConnectionRequest(this);
        } 

    } 

}
