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
 * {@link DescribeBoundRamUsersRequest} extends {@link RequestModel}
 *
 * <p>DescribeBoundRamUsersRequest</p>
 */
public class DescribeBoundRamUsersRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    private DescribeBoundRamUsersRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeBoundRamUsersRequest create() {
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

    public static final class Builder extends Request.Builder<DescribeBoundRamUsersRequest, Builder> {
        private String businessChannel; 

        private Builder() {
            super();
        } 

        private Builder(DescribeBoundRamUsersRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
        } 

        /**
         * <p>The channel.</p>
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
        public DescribeBoundRamUsersRequest build() {
            return new DescribeBoundRamUsersRequest(this);
        } 

    } 

}
