// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.foasconsole20211028.models;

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
 * {@link OpenFlinkAiServiceRequest} extends {@link RequestModel}
 *
 * <p>OpenFlinkAiServiceRequest</p>
 */
public class OpenFlinkAiServiceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BillingMode")
    private String billingMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    @com.aliyun.core.annotation.Validation(required = true)
    private String region;

    private OpenFlinkAiServiceRequest(Builder builder) {
        super(builder);
        this.billingMode = builder.billingMode;
        this.region = builder.region;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OpenFlinkAiServiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return billingMode
     */
    public String getBillingMode() {
        return this.billingMode;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    public static final class Builder extends Request.Builder<OpenFlinkAiServiceRequest, Builder> {
        private String billingMode; 
        private String region; 

        private Builder() {
            super();
        } 

        private Builder(OpenFlinkAiServiceRequest request) {
            super(request);
            this.billingMode = request.billingMode;
            this.region = request.region;
        } 

        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li><p>POSTPAID: pay-as-you-go by token.</p>
         * </li>
         * <li><p>POSTPAID_CREDIT: pay-as-you-go by credit.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>POSTPAID_CREDIT</p>
         */
        public Builder billingMode(String billingMode) {
            this.putQueryParameter("BillingMode", billingMode);
            this.billingMode = billingMode;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("Region", region);
            this.region = region;
            return this;
        }

        @Override
        public OpenFlinkAiServiceRequest build() {
            return new OpenFlinkAiServiceRequest(this);
        } 

    } 

}
