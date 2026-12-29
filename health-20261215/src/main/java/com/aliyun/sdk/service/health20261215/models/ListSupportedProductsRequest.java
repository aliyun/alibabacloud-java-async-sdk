// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.health20261215.models;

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
 * {@link ListSupportedProductsRequest} extends {@link RequestModel}
 *
 * <p>ListSupportedProductsRequest</p>
 */
public class ListSupportedProductsRequest extends Request {
    private ListSupportedProductsRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSupportedProductsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<ListSupportedProductsRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(ListSupportedProductsRequest request) {
            super(request);
        } 

        @Override
        public ListSupportedProductsRequest build() {
            return new ListSupportedProductsRequest(this);
        } 

    } 

}
