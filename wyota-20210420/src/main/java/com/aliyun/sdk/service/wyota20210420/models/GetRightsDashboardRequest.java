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
 * {@link GetRightsDashboardRequest} extends {@link RequestModel}
 *
 * <p>GetRightsDashboardRequest</p>
 */
public class GetRightsDashboardRequest extends Request {
    private GetRightsDashboardRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetRightsDashboardRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<GetRightsDashboardRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(GetRightsDashboardRequest request) {
            super(request);
        } 

        @Override
        public GetRightsDashboardRequest build() {
            return new GetRightsDashboardRequest(this);
        } 

    } 

}
