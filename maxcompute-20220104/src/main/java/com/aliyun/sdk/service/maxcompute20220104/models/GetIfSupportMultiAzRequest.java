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
 * {@link GetIfSupportMultiAzRequest} extends {@link RequestModel}
 *
 * <p>GetIfSupportMultiAzRequest</p>
 */
public class GetIfSupportMultiAzRequest extends Request {
    private GetIfSupportMultiAzRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetIfSupportMultiAzRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<GetIfSupportMultiAzRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(GetIfSupportMultiAzRequest request) {
            super(request);
        } 

        @Override
        public GetIfSupportMultiAzRequest build() {
            return new GetIfSupportMultiAzRequest(this);
        } 

    } 

}
