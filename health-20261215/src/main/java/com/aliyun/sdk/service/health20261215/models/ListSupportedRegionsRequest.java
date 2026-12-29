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
 * {@link ListSupportedRegionsRequest} extends {@link RequestModel}
 *
 * <p>ListSupportedRegionsRequest</p>
 */
public class ListSupportedRegionsRequest extends Request {
    private ListSupportedRegionsRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSupportedRegionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<ListSupportedRegionsRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(ListSupportedRegionsRequest request) {
            super(request);
        } 

        @Override
        public ListSupportedRegionsRequest build() {
            return new ListSupportedRegionsRequest(this);
        } 

    } 

}
