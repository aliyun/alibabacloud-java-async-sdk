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
 * {@link RefreshSubUsersRequest} extends {@link RequestModel}
 *
 * <p>RefreshSubUsersRequest</p>
 */
public class RefreshSubUsersRequest extends Request {
    private RefreshSubUsersRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RefreshSubUsersRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<RefreshSubUsersRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(RefreshSubUsersRequest request) {
            super(request);
        } 

        @Override
        public RefreshSubUsersRequest build() {
            return new RefreshSubUsersRequest(this);
        } 

    } 

}
