// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link ConfigSetCancelRelationFromAddressRequest} extends {@link RequestModel}
 *
 * <p>ConfigSetCancelRelationFromAddressRequest</p>
 */
public class ConfigSetCancelRelationFromAddressRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FromAddress")
    private String fromAddress;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    private ConfigSetCancelRelationFromAddressRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.fromAddress = builder.fromAddress;
        this.id = builder.id;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ConfigSetCancelRelationFromAddressRequest create() {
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
     * @return fromAddress
     */
    public String getFromAddress() {
        return this.fromAddress;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    public static final class Builder extends Request.Builder<ConfigSetCancelRelationFromAddressRequest, Builder> {
        private String regionId; 
        private String fromAddress; 
        private String id; 

        private Builder() {
            super();
        } 

        private Builder(ConfigSetCancelRelationFromAddressRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.fromAddress = request.fromAddress;
            this.id = request.id;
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
         * <p>The sender address. Required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:test@example.com">test@example.com</a></p>
         */
        public Builder fromAddress(String fromAddress) {
            this.putQueryParameter("FromAddress", fromAddress);
            this.fromAddress = fromAddress;
            return this;
        }

        /**
         * <p>The ID of the configuration set. Required.</p>
         * 
         * <strong>example:</strong>
         * <p>a3xxxfee-f95e-459c-a15e-fd5xxxxxx1ba</p>
         */
        public Builder id(String id) {
            this.putQueryParameter("Id", id);
            this.id = id;
            return this;
        }

        @Override
        public ConfigSetCancelRelationFromAddressRequest build() {
            return new ConfigSetCancelRelationFromAddressRequest(this);
        } 

    } 

}
