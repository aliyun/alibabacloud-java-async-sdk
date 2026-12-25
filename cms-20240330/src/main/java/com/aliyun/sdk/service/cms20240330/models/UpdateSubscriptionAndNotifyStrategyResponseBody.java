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
 * {@link UpdateSubscriptionAndNotifyStrategyResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateSubscriptionAndNotifyStrategyResponseBody</p>
 */
public class UpdateSubscriptionAndNotifyStrategyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("subscriptionAndNotifyStrategy")
    private SubscriptionAndNotifyStrategyForView subscriptionAndNotifyStrategy;

    private UpdateSubscriptionAndNotifyStrategyResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.subscriptionAndNotifyStrategy = builder.subscriptionAndNotifyStrategy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSubscriptionAndNotifyStrategyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return subscriptionAndNotifyStrategy
     */
    public SubscriptionAndNotifyStrategyForView getSubscriptionAndNotifyStrategy() {
        return this.subscriptionAndNotifyStrategy;
    }

    public static final class Builder {
        private String requestId; 
        private SubscriptionAndNotifyStrategyForView subscriptionAndNotifyStrategy; 

        private Builder() {
        } 

        private Builder(UpdateSubscriptionAndNotifyStrategyResponseBody model) {
            this.requestId = model.requestId;
            this.subscriptionAndNotifyStrategy = model.subscriptionAndNotifyStrategy;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>3F81A2C7-0D6E-5B24-8A93-71B6C20E419F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The updated subscription and notification policy.</p>
         */
        public Builder subscriptionAndNotifyStrategy(SubscriptionAndNotifyStrategyForView subscriptionAndNotifyStrategy) {
            this.subscriptionAndNotifyStrategy = subscriptionAndNotifyStrategy;
            return this;
        }

        public UpdateSubscriptionAndNotifyStrategyResponseBody build() {
            return new UpdateSubscriptionAndNotifyStrategyResponseBody(this);
        } 

    } 

}
