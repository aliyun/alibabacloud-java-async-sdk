// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListEndpointByRegionRequest} extends {@link RequestModel}
 *
 * <p>ListEndpointByRegionRequest</p>
 */
public class ListEndpointByRegionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    private ListEndpointByRegionRequest(Builder builder) {
        super(builder);
        this.region = builder.region;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEndpointByRegionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    public static final class Builder extends Request.Builder<ListEndpointByRegionRequest, Builder> {
        private String region; 

        private Builder() {
            super();
        } 

        private Builder(ListEndpointByRegionRequest request) {
            super(request);
            this.region = request.region;
        } 

        /**
         * <p>The ID of the MaxCompute region to query. If omitted, the region in the request context is used.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
            return this;
        }

        @Override
        public ListEndpointByRegionRequest build() {
            return new ListEndpointByRegionRequest(this);
        } 

    } 

}
