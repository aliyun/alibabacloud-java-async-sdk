// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ossagent20260622.models;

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
 * {@link GetCreditsUsageRequest} extends {@link RequestModel}
 *
 * <p>GetCreditsUsageRequest</p>
 */
public class GetCreditsUsageRequest extends Request {
    private GetCreditsUsageRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCreditsUsageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<GetCreditsUsageRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(GetCreditsUsageRequest request) {
            super(request);
        } 

        @Override
        public GetCreditsUsageRequest build() {
            return new GetCreditsUsageRequest(this);
        } 

    } 

}
