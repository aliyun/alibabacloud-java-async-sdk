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
 * {@link ListNetworkLinksRequest} extends {@link RequestModel}
 *
 * <p>ListNetworkLinksRequest</p>
 */
public class ListNetworkLinksRequest extends Request {
    private ListNetworkLinksRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListNetworkLinksRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<ListNetworkLinksRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(ListNetworkLinksRequest request) {
            super(request);
        } 

        @Override
        public ListNetworkLinksRequest build() {
            return new ListNetworkLinksRequest(this);
        } 

    } 

}
