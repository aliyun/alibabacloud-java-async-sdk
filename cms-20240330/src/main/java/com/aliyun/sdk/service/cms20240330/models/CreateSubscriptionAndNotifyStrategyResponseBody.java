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
 * {@link CreateSubscriptionAndNotifyStrategyResponseBody} extends {@link TeaModel}
 *
 * <p>CreateSubscriptionAndNotifyStrategyResponseBody</p>
 */
public class CreateSubscriptionAndNotifyStrategyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("subscriptionAndNotifyStrategy")
    private SubscriptionAndNotifyStrategyForModify subscriptionAndNotifyStrategy;

    private CreateSubscriptionAndNotifyStrategyResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.subscriptionAndNotifyStrategy = builder.subscriptionAndNotifyStrategy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSubscriptionAndNotifyStrategyResponseBody create() {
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
    public SubscriptionAndNotifyStrategyForModify getSubscriptionAndNotifyStrategy() {
        return this.subscriptionAndNotifyStrategy;
    }

    public static final class Builder {
        private String requestId; 
        private SubscriptionAndNotifyStrategyForModify subscriptionAndNotifyStrategy; 

        private Builder() {
        } 

        private Builder(CreateSubscriptionAndNotifyStrategyResponseBody model) {
            this.requestId = model.requestId;
            this.subscriptionAndNotifyStrategy = model.subscriptionAndNotifyStrategy;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>7d0c0a2e-3b41-4f86-9c12-5a67b8d290e3</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The created subscription and notification policy.</p>
         */
        public Builder subscriptionAndNotifyStrategy(SubscriptionAndNotifyStrategyForModify subscriptionAndNotifyStrategy) {
            this.subscriptionAndNotifyStrategy = subscriptionAndNotifyStrategy;
            return this;
        }

        public CreateSubscriptionAndNotifyStrategyResponseBody build() {
            return new CreateSubscriptionAndNotifyStrategyResponseBody(this);
        } 

    } 

}
