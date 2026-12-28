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
 * {@link DescribeSecurityGroupForIntranetSyntheticRequest} extends {@link RequestModel}
 *
 * <p>DescribeSecurityGroupForIntranetSyntheticRequest</p>
 */
public class DescribeSecurityGroupForIntranetSyntheticRequest extends Request {
    private DescribeSecurityGroupForIntranetSyntheticRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSecurityGroupForIntranetSyntheticRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<DescribeSecurityGroupForIntranetSyntheticRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(DescribeSecurityGroupForIntranetSyntheticRequest request) {
            super(request);
        } 

        @Override
        public DescribeSecurityGroupForIntranetSyntheticRequest build() {
            return new DescribeSecurityGroupForIntranetSyntheticRequest(this);
        } 

    } 

}
