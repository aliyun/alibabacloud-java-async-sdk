// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeMonitorAccountInfoRequest} extends {@link RequestModel}
 *
 * <p>DescribeMonitorAccountInfoRequest</p>
 */
public class DescribeMonitorAccountInfoRequest extends Request {
    private DescribeMonitorAccountInfoRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeMonitorAccountInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<DescribeMonitorAccountInfoRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(DescribeMonitorAccountInfoRequest request) {
            super(request);
        } 

        @Override
        public DescribeMonitorAccountInfoRequest build() {
            return new DescribeMonitorAccountInfoRequest(this);
        } 

    } 

}
