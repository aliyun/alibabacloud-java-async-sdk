// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link ChangeGatewayChargeTypeRequest} extends {@link RequestModel}
 *
 * <p>ChangeGatewayChargeTypeRequest</p>
 */
public class ChangeGatewayChargeTypeRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("chargeType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String chargeType;

    private ChangeGatewayChargeTypeRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.chargeType = builder.chargeType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChangeGatewayChargeTypeRequest create() {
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
     * @return chargeType
     */
    public String getChargeType() {
        return this.chargeType;
    }

    public static final class Builder extends Request.Builder<ChangeGatewayChargeTypeRequest, Builder> {
        private String gatewayId; 
        private String chargeType; 

        private Builder() {
            super();
        } 

        private Builder(ChangeGatewayChargeTypeRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.chargeType = request.chargeType;
        } 

        /**
         * <p>The ID of the gateway whose billing method you want to convert.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-xxx</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putPathParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The target billing method. Only PREPAY is supported. The subscription is fixed for one month and auto-renewal is disabled.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PREPAY</p>
         */
        public Builder chargeType(String chargeType) {
            this.putBodyParameter("chargeType", chargeType);
            this.chargeType = chargeType;
            return this;
        }

        @Override
        public ChangeGatewayChargeTypeRequest build() {
            return new ChangeGatewayChargeTypeRequest(this);
        } 

    } 

}
