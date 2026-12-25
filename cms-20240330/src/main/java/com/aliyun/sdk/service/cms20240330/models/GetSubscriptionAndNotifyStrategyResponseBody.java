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
 * {@link GetSubscriptionAndNotifyStrategyResponseBody} extends {@link TeaModel}
 *
 * <p>GetSubscriptionAndNotifyStrategyResponseBody</p>
 */
public class GetSubscriptionAndNotifyStrategyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("subscriptionAndNotifyStrategy")
    private SubscriptionAndNotifyStrategyForView subscriptionAndNotifyStrategy;

    private GetSubscriptionAndNotifyStrategyResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.subscriptionAndNotifyStrategy = builder.subscriptionAndNotifyStrategy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSubscriptionAndNotifyStrategyResponseBody create() {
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

        private Builder(GetSubscriptionAndNotifyStrategyResponseBody model) {
            this.requestId = model.requestId;
            this.subscriptionAndNotifyStrategy = model.subscriptionAndNotifyStrategy;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>1A2B3C4D-5E6F-4A7B-8C9D-0E1F2A3B4C5D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The details of the subscription and notification policy, including the basic information of the policy and the associated subscription and notification configurations.</p>
         */
        public Builder subscriptionAndNotifyStrategy(SubscriptionAndNotifyStrategyForView subscriptionAndNotifyStrategy) {
            this.subscriptionAndNotifyStrategy = subscriptionAndNotifyStrategy;
            return this;
        }

        public GetSubscriptionAndNotifyStrategyResponseBody build() {
            return new GetSubscriptionAndNotifyStrategyResponseBody(this);
        } 

    } 

}
