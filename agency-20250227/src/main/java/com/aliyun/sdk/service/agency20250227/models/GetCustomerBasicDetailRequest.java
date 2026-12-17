// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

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
 * {@link GetCustomerBasicDetailRequest} extends {@link RequestModel}
 *
 * <p>GetCustomerBasicDetailRequest</p>
 */
public class GetCustomerBasicDetailRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer businessRelationType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerPk")
    @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
    private Long customerPk;

    private GetCustomerBasicDetailRequest(Builder builder) {
        super(builder);
        this.businessRelationType = builder.businessRelationType;
        this.customerPk = builder.customerPk;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCustomerBasicDetailRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessRelationType
     */
    public Integer getBusinessRelationType() {
        return this.businessRelationType;
    }

    /**
     * @return customerPk
     */
    public Long getCustomerPk() {
        return this.customerPk;
    }

    public static final class Builder extends Request.Builder<GetCustomerBasicDetailRequest, Builder> {
        private Integer businessRelationType; 
        private Long customerPk; 

        private Builder() {
            super();
        } 

        private Builder(GetCustomerBasicDetailRequest request) {
            super(request);
            this.businessRelationType = request.businessRelationType;
            this.customerPk = request.customerPk;
        } 

        /**
         * <p>The account association type. Valid values: 1: Cloud association. 2: MaaS association.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder businessRelationType(Integer businessRelationType) {
            this.putQueryParameter("BusinessRelationType", businessRelationType);
            this.businessRelationType = businessRelationType;
            return this;
        }

        /**
         * <p>The account ID (customer UID). It must be a positive number.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder customerPk(Long customerPk) {
            this.putQueryParameter("CustomerPk", customerPk);
            this.customerPk = customerPk;
            return this;
        }

        @Override
        public GetCustomerBasicDetailRequest build() {
            return new GetCustomerBasicDetailRequest(this);
        } 

    } 

}
