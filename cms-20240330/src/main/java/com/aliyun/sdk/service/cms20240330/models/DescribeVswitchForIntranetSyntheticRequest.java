// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DescribeVswitchForIntranetSyntheticRequest} extends {@link RequestModel}
 *
 * <p>DescribeVswitchForIntranetSyntheticRequest</p>
 */
public class DescribeVswitchForIntranetSyntheticRequest extends Request {
    private DescribeVswitchForIntranetSyntheticRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeVswitchForIntranetSyntheticRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<DescribeVswitchForIntranetSyntheticRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(DescribeVswitchForIntranetSyntheticRequest request) {
            super(request);
        } 

        @Override
        public DescribeVswitchForIntranetSyntheticRequest build() {
            return new DescribeVswitchForIntranetSyntheticRequest(this);
        } 

    } 

}
