// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link SetLocationInfoRequest} extends {@link RequestModel}
 *
 * <p>SetLocationInfoRequest</p>
 */
public class SetLocationInfoRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LocationInfo")
    private String locationInfo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SerialNumber")
    private String serialNumber;

    private SetLocationInfoRequest(Builder builder) {
        super(builder);
        this.locationInfo = builder.locationInfo;
        this.serialNumber = builder.serialNumber;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetLocationInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return locationInfo
     */
    public String getLocationInfo() {
        return this.locationInfo;
    }

    /**
     * @return serialNumber
     */
    public String getSerialNumber() {
        return this.serialNumber;
    }

    public static final class Builder extends Request.Builder<SetLocationInfoRequest, Builder> {
        private String locationInfo; 
        private String serialNumber; 

        private Builder() {
            super();
        } 

        private Builder(SetLocationInfoRequest request) {
            super(request);
            this.locationInfo = request.locationInfo;
            this.serialNumber = request.serialNumber;
        } 

        /**
         * <p>The location remark set for the terminal.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou</p>
         */
        public Builder locationInfo(String locationInfo) {
            this.putBodyParameter("LocationInfo", locationInfo);
            this.locationInfo = locationInfo;
            return this;
        }

        /**
         * <p>The serial number of the hardware terminal for which to set the location remark.</p>
         * 
         * <strong>example:</strong>
         * <p>ODN49YQCPQYC****</p>
         */
        public Builder serialNumber(String serialNumber) {
            this.putBodyParameter("SerialNumber", serialNumber);
            this.serialNumber = serialNumber;
            return this;
        }

        @Override
        public SetLocationInfoRequest build() {
            return new SetLocationInfoRequest(this);
        } 

    } 

}
