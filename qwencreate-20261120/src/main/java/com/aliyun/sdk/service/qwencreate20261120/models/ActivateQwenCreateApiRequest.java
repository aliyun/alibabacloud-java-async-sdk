// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwencreate20261120.models;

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
 * {@link ActivateQwenCreateApiRequest} extends {@link RequestModel}
 *
 * <p>ActivateQwenCreateApiRequest</p>
 */
public class ActivateQwenCreateApiRequest extends Request {
    private ActivateQwenCreateApiRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ActivateQwenCreateApiRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<ActivateQwenCreateApiRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(ActivateQwenCreateApiRequest request) {
            super(request);
        } 

        @Override
        public ActivateQwenCreateApiRequest build() {
            return new ActivateQwenCreateApiRequest(this);
        } 

    } 

}
