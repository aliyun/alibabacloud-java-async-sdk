// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.drds20160506.models;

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
 * {@link OrderRefundRequest} extends {@link RequestModel}
 *
 * <p>OrderRefundRequest</p>
 */
public class OrderRefundRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("data")
    @com.aliyun.core.annotation.Validation(required = true)
    private String data;

    private OrderRefundRequest(Builder builder) {
        super(builder);
        this.data = builder.data;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OrderRefundRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public String getData() {
        return this.data;
    }

    public static final class Builder extends Request.Builder<OrderRefundRequest, Builder> {
        private String data; 

        private Builder() {
            super();
        } 

        private Builder(OrderRefundRequest request) {
            super(request);
            this.data = request.data;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder data(String data) {
            this.putQueryParameter("data", data);
            this.data = data;
            return this;
        }

        @Override
        public OrderRefundRequest build() {
            return new OrderRefundRequest(this);
        } 

    } 

}
