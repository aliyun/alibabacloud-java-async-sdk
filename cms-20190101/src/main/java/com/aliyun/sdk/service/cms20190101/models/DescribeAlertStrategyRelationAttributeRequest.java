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
 * {@link DescribeAlertStrategyRelationAttributeRequest} extends {@link RequestModel}
 *
 * <p>DescribeAlertStrategyRelationAttributeRequest</p>
 */
public class DescribeAlertStrategyRelationAttributeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlertName")
    private String alertName;

    private DescribeAlertStrategyRelationAttributeRequest(Builder builder) {
        super(builder);
        this.alertName = builder.alertName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAlertStrategyRelationAttributeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertName
     */
    public String getAlertName() {
        return this.alertName;
    }

    public static final class Builder extends Request.Builder<DescribeAlertStrategyRelationAttributeRequest, Builder> {
        private String alertName; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAlertStrategyRelationAttributeRequest request) {
            super(request);
            this.alertName = request.alertName;
        } 

        /**
         * <p>The name of the alert rule for which to query the association.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs-demo-cpu-001</p>
         */
        public Builder alertName(String alertName) {
            this.putQueryParameter("AlertName", alertName);
            this.alertName = alertName;
            return this;
        }

        @Override
        public DescribeAlertStrategyRelationAttributeRequest build() {
            return new DescribeAlertStrategyRelationAttributeRequest(this);
        } 

    } 

}
