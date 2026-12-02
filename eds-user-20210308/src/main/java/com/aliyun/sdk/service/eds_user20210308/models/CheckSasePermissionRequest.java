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
 * {@link CheckSasePermissionRequest} extends {@link RequestModel}
 *
 * <p>CheckSasePermissionRequest</p>
 */
public class CheckSasePermissionRequest extends Request {
    private CheckSasePermissionRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckSasePermissionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<CheckSasePermissionRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(CheckSasePermissionRequest request) {
            super(request);
        } 

        @Override
        public CheckSasePermissionRequest build() {
            return new CheckSasePermissionRequest(this);
        } 

    } 

}
