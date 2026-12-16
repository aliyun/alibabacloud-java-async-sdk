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
 * {@link ChangeGatewaySpecRequest} extends {@link RequestModel}
 *
 * <p>ChangeGatewaySpecRequest</p>
 */
public class ChangeGatewaySpecRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("spec")
    @com.aliyun.core.annotation.Validation(required = true)
    private String spec;

    private ChangeGatewaySpecRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.spec = builder.spec;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChangeGatewaySpecRequest create() {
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
     * @return spec
     */
    public String getSpec() {
        return this.spec;
    }

    public static final class Builder extends Request.Builder<ChangeGatewaySpecRequest, Builder> {
        private String gatewayId; 
        private String spec; 

        private Builder() {
            super();
        } 

        private Builder(ChangeGatewaySpecRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.spec = request.spec;
        } 

        /**
         * <p>The ID of the authorized exclusive API gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-example</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putPathParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The target specification must be an exclusive API gateway specification available for the current site and billing method. The system determines whether to upgrade or downgrade based on the capacity difference between the current and target specifications.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>apigw.small.x2</p>
         */
        public Builder spec(String spec) {
            this.putBodyParameter("spec", spec);
            this.spec = spec;
            return this;
        }

        @Override
        public ChangeGatewaySpecRequest build() {
            return new ChangeGatewaySpecRequest(this);
        } 

    } 

}
