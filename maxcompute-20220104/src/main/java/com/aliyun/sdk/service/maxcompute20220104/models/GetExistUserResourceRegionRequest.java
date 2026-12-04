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
 * {@link GetExistUserResourceRegionRequest} extends {@link RequestModel}
 *
 * <p>GetExistUserResourceRegionRequest</p>
 */
public class GetExistUserResourceRegionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("billingMethod")
    private String billingMethod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    private GetExistUserResourceRegionRequest(Builder builder) {
        super(builder);
        this.billingMethod = builder.billingMethod;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetExistUserResourceRegionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return billingMethod
     */
    public String getBillingMethod() {
        return this.billingMethod;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<GetExistUserResourceRegionRequest, Builder> {
        private String billingMethod; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(GetExistUserResourceRegionRequest request) {
            super(request);
            this.billingMethod = request.billingMethod;
            this.regionId = request.regionId;
        } 

        /**
         * <p>Filters by billing method. Valid values: payasyougo for pay-as-you-go, and subscription for subscription.</p>
         * 
         * <strong>example:</strong>
         * <p>payasyougo</p>
         */
        public Builder billingMethod(String billingMethod) {
            this.putQueryParameter("billingMethod", billingMethod);
            this.billingMethod = billingMethod;
            return this;
        }

        /**
         * <p>The region ID used to filter user resources.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public GetExistUserResourceRegionRequest build() {
            return new GetExistUserResourceRegionRequest(this);
        } 

    } 

}
