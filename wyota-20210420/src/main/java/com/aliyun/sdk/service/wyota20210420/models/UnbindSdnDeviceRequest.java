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
 * {@link UnbindSdnDeviceRequest} extends {@link RequestModel}
 *
 * <p>UnbindSdnDeviceRequest</p>
 */
public class UnbindSdnDeviceRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Uuid")
    private String uuid;

    private UnbindSdnDeviceRequest(Builder builder) {
        super(builder);
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UnbindSdnDeviceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<UnbindSdnDeviceRequest, Builder> {
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(UnbindSdnDeviceRequest request) {
            super(request);
            this.uuid = request.uuid;
        } 

        /**
         * <p>The device identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>04873D3898B51A7DF2455C1E1DC9****</p>
         */
        public Builder uuid(String uuid) {
            this.putBodyParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public UnbindSdnDeviceRequest build() {
            return new UnbindSdnDeviceRequest(this);
        } 

    } 

}
