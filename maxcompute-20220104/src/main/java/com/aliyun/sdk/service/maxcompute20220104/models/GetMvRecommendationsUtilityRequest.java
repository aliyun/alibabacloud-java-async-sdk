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
 * {@link GetMvRecommendationsUtilityRequest} extends {@link RequestModel}
 *
 * <p>GetMvRecommendationsUtilityRequest</p>
 */
public class GetMvRecommendationsUtilityRequest extends Request {
    private GetMvRecommendationsUtilityRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMvRecommendationsUtilityRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<GetMvRecommendationsUtilityRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(GetMvRecommendationsUtilityRequest request) {
            super(request);
        } 

        @Override
        public GetMvRecommendationsUtilityRequest build() {
            return new GetMvRecommendationsUtilityRequest(this);
        } 

    } 

}
