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
 * {@link DescribeIntranetRegionsRequest} extends {@link RequestModel}
 *
 * <p>DescribeIntranetRegionsRequest</p>
 */
public class DescribeIntranetRegionsRequest extends Request {
    private DescribeIntranetRegionsRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeIntranetRegionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<DescribeIntranetRegionsRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(DescribeIntranetRegionsRequest request) {
            super(request);
        } 

        @Override
        public DescribeIntranetRegionsRequest build() {
            return new DescribeIntranetRegionsRequest(this);
        } 

    } 

}
