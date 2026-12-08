// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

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
 * {@link GetBdrcAgentServiceRequest} extends {@link RequestModel}
 *
 * <p>GetBdrcAgentServiceRequest</p>
 */
public class GetBdrcAgentServiceRequest extends Request {
    private GetBdrcAgentServiceRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetBdrcAgentServiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<GetBdrcAgentServiceRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(GetBdrcAgentServiceRequest request) {
            super(request);
        } 

        @Override
        public GetBdrcAgentServiceRequest build() {
            return new GetBdrcAgentServiceRequest(this);
        } 

    } 

}
