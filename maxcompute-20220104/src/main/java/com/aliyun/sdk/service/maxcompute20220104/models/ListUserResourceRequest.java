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
 * {@link ListUserResourceRequest} extends {@link RequestModel}
 *
 * <p>ListUserResourceRequest</p>
 */
public class ListUserResourceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("billingMethod")
    private String billingMethod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    private ListUserResourceRequest(Builder builder) {
        super(builder);
        this.billingMethod = builder.billingMethod;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListUserResourceRequest create() {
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

    public static final class Builder extends Request.Builder<ListUserResourceRequest, Builder> {
        private String billingMethod; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(ListUserResourceRequest request) {
            super(request);
            this.billingMethod = request.billingMethod;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The billing method used for filtering. Valid values:</p>
         * <ul>
         * <li>payasyougo: pay-as-you-go</li>
         * <li>subscription: subscription</li>
         * </ul>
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
         * <p>The ID of the region where the resource resides.</p>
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
        public ListUserResourceRequest build() {
            return new ListUserResourceRequest(this);
        } 

    } 

}
