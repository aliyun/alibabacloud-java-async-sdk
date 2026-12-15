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
 * {@link GetNotifyStrategyResponseBody} extends {@link TeaModel}
 *
 * <p>GetNotifyStrategyResponseBody</p>
 */
public class GetNotifyStrategyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("notifyStrategy")
    private NotifyStrategyForView notifyStrategy;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetNotifyStrategyResponseBody(Builder builder) {
        this.notifyStrategy = builder.notifyStrategy;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetNotifyStrategyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return notifyStrategy
     */
    public NotifyStrategyForView getNotifyStrategy() {
        return this.notifyStrategy;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private NotifyStrategyForView notifyStrategy; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetNotifyStrategyResponseBody model) {
            this.notifyStrategy = model.notifyStrategy;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The request body.</p>
         */
        public Builder notifyStrategy(NotifyStrategyForView notifyStrategy) {
            this.notifyStrategy = notifyStrategy;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>0B9377D9-C56B-5C2E-A8A4-************</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetNotifyStrategyResponseBody build() {
            return new GetNotifyStrategyResponseBody(this);
        } 

    } 

}
