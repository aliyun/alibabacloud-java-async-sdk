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
 * {@link AuthorizeSaseRequest} extends {@link RequestModel}
 *
 * <p>AuthorizeSaseRequest</p>
 */
public class AuthorizeSaseRequest extends Request {
    private AuthorizeSaseRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AuthorizeSaseRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<AuthorizeSaseRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(AuthorizeSaseRequest request) {
            super(request);
        } 

        @Override
        public AuthorizeSaseRequest build() {
            return new AuthorizeSaseRequest(this);
        } 

    } 

}
