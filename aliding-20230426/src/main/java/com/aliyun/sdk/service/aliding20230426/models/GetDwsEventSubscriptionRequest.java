// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aliding20230426.models;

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
 * {@link GetDwsEventSubscriptionRequest} extends {@link RequestModel}
 *
 * <p>GetDwsEventSubscriptionRequest</p>
 */
public class GetDwsEventSubscriptionRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("subscriptionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String subscriptionId;

    private GetDwsEventSubscriptionRequest(Builder builder) {
        super(builder);
        this.subscriptionId = builder.subscriptionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDwsEventSubscriptionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return subscriptionId
     */
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public static final class Builder extends Request.Builder<GetDwsEventSubscriptionRequest, Builder> {
        private String subscriptionId; 

        private Builder() {
            super();
        } 

        private Builder(GetDwsEventSubscriptionRequest request) {
            super(request);
            this.subscriptionId = request.subscriptionId;
        } 

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>asub_7c8b6e4f574c40acb1be73580cb29041</p>
         */
        public Builder subscriptionId(String subscriptionId) {
            this.putBodyParameter("subscriptionId", subscriptionId);
            this.subscriptionId = subscriptionId;
            return this;
        }

        @Override
        public GetDwsEventSubscriptionRequest build() {
            return new GetDwsEventSubscriptionRequest(this);
        } 

    } 

}
