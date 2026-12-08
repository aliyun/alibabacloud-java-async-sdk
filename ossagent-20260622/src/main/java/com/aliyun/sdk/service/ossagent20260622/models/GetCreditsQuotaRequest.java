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
 * {@link GetCreditsQuotaRequest} extends {@link RequestModel}
 *
 * <p>GetCreditsQuotaRequest</p>
 */
public class GetCreditsQuotaRequest extends Request {
    private GetCreditsQuotaRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCreditsQuotaRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<GetCreditsQuotaRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(GetCreditsQuotaRequest request) {
            super(request);
        } 

        @Override
        public GetCreditsQuotaRequest build() {
            return new GetCreditsQuotaRequest(this);
        } 

    } 

}
