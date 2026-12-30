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
 * {@link UpdateGatewayFeatureRequest} extends {@link RequestModel}
 *
 * <p>UpdateGatewayFeatureRequest</p>
 */
public class UpdateGatewayFeatureRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("value")
    private String value;

    private UpdateGatewayFeatureRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.name = builder.name;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateGatewayFeatureRequest create() {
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
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return value
     */
    public String getValue() {
        return this.value;
    }

    public static final class Builder extends Request.Builder<UpdateGatewayFeatureRequest, Builder> {
        private String gatewayId; 
        private String name; 
        private String value; 

        private Builder() {
            super();
        } 

        private Builder(UpdateGatewayFeatureRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.name = request.name;
            this.value = request.value;
        } 

        /**
         * <p>The ID of the gateway to update.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-cq2avtllh****</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putPathParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The feature name. You can use model-card-default-currency to set the default reference currency for newly created model cards only when the GetGateway operation for the AI gateway returns true for modelCardDualCurrencyPricingEnabled.</p>
         * 
         * <strong>example:</strong>
         * <p>enable-gzip</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The configuration value. The model-card-default-currency parameter supports CNY or USD. After it is set, it only affects subsequently created model cards.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;true&quot;</p>
         */
        public Builder value(String value) {
            this.putBodyParameter("value", value);
            this.value = value;
            return this;
        }

        @Override
        public UpdateGatewayFeatureRequest build() {
            return new UpdateGatewayFeatureRequest(this);
        } 

    } 

}
