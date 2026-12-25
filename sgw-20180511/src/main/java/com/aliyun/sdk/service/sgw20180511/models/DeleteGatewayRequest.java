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
 * {@link DeleteGatewayRequest} extends {@link RequestModel}
 *
 * <p>DeleteGatewayRequest</p>
 */
public class DeleteGatewayRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReasonDetail")
    private String reasonDetail;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReasonType")
    private String reasonType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private DeleteGatewayRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.reasonDetail = builder.reasonDetail;
        this.reasonType = builder.reasonType;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteGatewayRequest create() {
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
     * @return reasonDetail
     */
    public String getReasonDetail() {
        return this.reasonDetail;
    }

    /**
     * @return reasonType
     */
    public String getReasonType() {
        return this.reasonType;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<DeleteGatewayRequest, Builder> {
        private String gatewayId; 
        private String reasonDetail; 
        private String reasonType; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(DeleteGatewayRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.reasonDetail = request.reasonDetail;
            this.reasonType = request.reasonType;
            this.securityToken = request.securityToken;
        } 

        /**
         * <p>The gateway ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-0001xv7je3580031****</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The detailed reason for deleting the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>Gateway testing completed, no longer needed</p>
         */
        public Builder reasonDetail(String reasonDetail) {
            this.putQueryParameter("ReasonDetail", reasonDetail);
            this.reasonDetail = reasonDetail;
            return this;
        }

        /**
         * <p>The reason for deleting the gateway. Valid values:</p>
         * <ul>
         * <li>REASON1: The gateway costs are too high.</li>
         * <li>REASON2: The gateway was used for testing and is no longer needed.</li>
         * <li>REASON3: The features or performance of the gateway do not meet business requirements.</li>
         * <li>REASON4: You want to request new features for the gateway.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>REASON2</p>
         */
        public Builder reasonType(String reasonType) {
            this.putQueryParameter("ReasonType", reasonType);
            this.reasonType = reasonType;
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
        public DeleteGatewayRequest build() {
            return new DeleteGatewayRequest(this);
        } 

    } 

}
