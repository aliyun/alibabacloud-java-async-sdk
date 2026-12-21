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
 * {@link GetModelConcurrencyLimitRequest} extends {@link RequestModel}
 *
 * <p>GetModelConcurrencyLimitRequest</p>
 */
public class GetModelConcurrencyLimitRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("modelId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String modelId;

    private GetModelConcurrencyLimitRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.modelId = builder.modelId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetModelConcurrencyLimitRequest create() {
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
     * @return modelId
     */
    public String getModelId() {
        return this.modelId;
    }

    public static final class Builder extends Request.Builder<GetModelConcurrencyLimitRequest, Builder> {
        private String gatewayId; 
        private String modelId; 

        private Builder() {
            super();
        } 

        private Builder(GetModelConcurrencyLimitRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.modelId = request.modelId;
        } 

        /**
         * <p>The instance ID of the dedicated AI gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-example01</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putPathParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The physical model card ID (starting with mc- or msc-) or the logical model ID (starting with vm-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-example01</p>
         */
        public Builder modelId(String modelId) {
            this.putPathParameter("modelId", modelId);
            this.modelId = modelId;
            return this;
        }

        @Override
        public GetModelConcurrencyLimitRequest build() {
            return new GetModelConcurrencyLimitRequest(this);
        } 

    } 

}
