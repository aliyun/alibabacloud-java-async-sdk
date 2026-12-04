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
 * {@link ListResourcePackageRequest} extends {@link RequestModel}
 *
 * <p>ListResourcePackageRequest</p>
 */
public class ListResourcePackageRequest extends Request {
    private ListResourcePackageRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListResourcePackageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<ListResourcePackageRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(ListResourcePackageRequest request) {
            super(request);
        } 

        @Override
        public ListResourcePackageRequest build() {
            return new ListResourcePackageRequest(this);
        } 

    } 

}
