// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link GetTenantPasswordStrategyRequest} extends {@link RequestModel}
 *
 * <p>GetTenantPasswordStrategyRequest</p>
 */
public class GetTenantPasswordStrategyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    private GetTenantPasswordStrategyRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTenantPasswordStrategyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public static final class Builder extends Request.Builder<GetTenantPasswordStrategyRequest, Builder> {
        private String businessChannel; 

        private Builder() {
            super();
        } 

        private Builder(GetTenantPasswordStrategyRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
        } 

        /**
         * <p>The business channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        @Override
        public GetTenantPasswordStrategyRequest build() {
            return new GetTenantPasswordStrategyRequest(this);
        } 

    } 

}
