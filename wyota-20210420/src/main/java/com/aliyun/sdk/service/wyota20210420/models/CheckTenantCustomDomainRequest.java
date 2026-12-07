// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link CheckTenantCustomDomainRequest} extends {@link RequestModel}
 *
 * <p>CheckTenantCustomDomainRequest</p>
 */
public class CheckTenantCustomDomainRequest extends Request {
    private CheckTenantCustomDomainRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckTenantCustomDomainRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<CheckTenantCustomDomainRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(CheckTenantCustomDomainRequest request) {
            super(request);
        } 

        @Override
        public CheckTenantCustomDomainRequest build() {
            return new CheckTenantCustomDomainRequest(this);
        } 

    } 

}
