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
 * {@link OpenBdrcAgentServiceRequest} extends {@link RequestModel}
 *
 * <p>OpenBdrcAgentServiceRequest</p>
 */
public class OpenBdrcAgentServiceRequest extends Request {
    private OpenBdrcAgentServiceRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OpenBdrcAgentServiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<OpenBdrcAgentServiceRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(OpenBdrcAgentServiceRequest request) {
            super(request);
        } 

        @Override
        public OpenBdrcAgentServiceRequest build() {
            return new OpenBdrcAgentServiceRequest(this);
        } 

    } 

}
