// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DescribeMetricUnitListRequest} extends {@link RequestModel}
 *
 * <p>DescribeMetricUnitListRequest</p>
 */
public class DescribeMetricUnitListRequest extends Request {
    private DescribeMetricUnitListRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeMetricUnitListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<DescribeMetricUnitListRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(DescribeMetricUnitListRequest request) {
            super(request);
        } 

        @Override
        public DescribeMetricUnitListRequest build() {
            return new DescribeMetricUnitListRequest(this);
        } 

    } 

}
