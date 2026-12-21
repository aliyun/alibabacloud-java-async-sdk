// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloudauth_intl20220809.models;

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
 * {@link AddressVerifyProRequest} extends {@link RequestModel}
 *
 * <p>AddressVerifyProRequest</p>
 */
public class AddressVerifyProRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AllowedCountry")
    private String allowedCountry;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DeviceToken")
    private String deviceToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProductCode")
    private String productCode;

    private AddressVerifyProRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.allowedCountry = builder.allowedCountry;
        this.deviceToken = builder.deviceToken;
        this.productCode = builder.productCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddressVerifyProRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return allowedCountry
     */
    public String getAllowedCountry() {
        return this.allowedCountry;
    }

    /**
     * @return deviceToken
     */
    public String getDeviceToken() {
        return this.deviceToken;
    }

    /**
     * @return productCode
     */
    public String getProductCode() {
        return this.productCode;
    }

    public static final class Builder extends Request.Builder<AddressVerifyProRequest, Builder> {
        private String regionId; 
        private String allowedCountry; 
        private String deviceToken; 
        private String productCode; 

        private Builder() {
            super();
        } 

        private Builder(AddressVerifyProRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.allowedCountry = request.allowedCountry;
            this.deviceToken = request.deviceToken;
            this.productCode = request.productCode;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The list of allowed countries and regions. Only PHL (Philippines) is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>PHL</p>
         */
        public Builder allowedCountry(String allowedCountry) {
            this.putBodyParameter("AllowedCountry", allowedCountry);
            this.allowedCountry = allowedCountry;
            return this;
        }

        /**
         * <p>The device token collected by the client SDK.</p>
         * 
         * <strong>example:</strong>
         * <p>Tk9SSUQuMS*****************ZDNmNWY5NzQxOW1o</p>
         */
        public Builder deviceToken(String deviceToken) {
            this.putBodyParameter("DeviceToken", deviceToken);
            this.deviceToken = deviceToken;
            return this;
        }

        /**
         * <p>The product solution to be integrated. Valid values: ADD_VERIFY_PRO.</p>
         * 
         * <strong>example:</strong>
         * <p>ADD_VERIFY_PRO</p>
         */
        public Builder productCode(String productCode) {
            this.putBodyParameter("ProductCode", productCode);
            this.productCode = productCode;
            return this;
        }

        @Override
        public AddressVerifyProRequest build() {
            return new AddressVerifyProRequest(this);
        } 

    } 

}
