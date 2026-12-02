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
 * {@link UpdatePeripheralDriverSwitchStatusRequest} extends {@link RequestModel}
 *
 * <p>UpdatePeripheralDriverSwitchStatusRequest</p>
 */
public class UpdatePeripheralDriverSwitchStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DriverOwnerType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String driverOwnerType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    @com.aliyun.core.annotation.Validation(required = true)
    private String status;

    private UpdatePeripheralDriverSwitchStatusRequest(Builder builder) {
        super(builder);
        this.driverOwnerType = builder.driverOwnerType;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdatePeripheralDriverSwitchStatusRequest create() {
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

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<UpdatePeripheralDriverSwitchStatusRequest, Builder> {
        private String driverOwnerType; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(UpdatePeripheralDriverSwitchStatusRequest request) {
            super(request);
            this.driverOwnerType = request.driverOwnerType;
            this.status = request.status;
        } 

        /**
         * <p>The driver ownership type for which to set the peripheral driver enabling status.</p>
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

        /**
         * <p>The enabling status of the peripheral driver. Valid values:</p>
         * <ul>
         * <li>ENABLED: Enabled.</li>
         * <li>DISABLED: Disabled.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ENABLED</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public UpdatePeripheralDriverSwitchStatusRequest build() {
            return new UpdatePeripheralDriverSwitchStatusRequest(this);
        } 

    } 

}
