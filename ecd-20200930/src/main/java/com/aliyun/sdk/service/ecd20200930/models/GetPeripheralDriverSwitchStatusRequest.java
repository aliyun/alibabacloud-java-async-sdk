// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link GetPeripheralDriverSwitchStatusRequest} extends {@link RequestModel}
 *
 * <p>GetPeripheralDriverSwitchStatusRequest</p>
 */
public class GetPeripheralDriverSwitchStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DriverOwnerType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String driverOwnerType;

    private GetPeripheralDriverSwitchStatusRequest(Builder builder) {
        super(builder);
        this.driverOwnerType = builder.driverOwnerType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPeripheralDriverSwitchStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return driverOwnerType
     */
    public String getDriverOwnerType() {
        return this.driverOwnerType;
    }

    public static final class Builder extends Request.Builder<GetPeripheralDriverSwitchStatusRequest, Builder> {
        private String driverOwnerType; 

        private Builder() {
            super();
        } 

        private Builder(GetPeripheralDriverSwitchStatusRequest request) {
            super(request);
            this.driverOwnerType = request.driverOwnerType;
        } 

        /**
         * <p>The ownership type of the peripheral driver to query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WUYING</p>
         */
        public Builder driverOwnerType(String driverOwnerType) {
            this.putQueryParameter("DriverOwnerType", driverOwnerType);
            this.driverOwnerType = driverOwnerType;
            return this;
        }

        @Override
        public GetPeripheralDriverSwitchStatusRequest build() {
            return new GetPeripheralDriverSwitchStatusRequest(this);
        } 

    } 

}
