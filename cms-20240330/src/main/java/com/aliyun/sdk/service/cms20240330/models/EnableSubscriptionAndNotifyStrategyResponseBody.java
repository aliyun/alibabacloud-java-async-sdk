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
 * {@link EnableSubscriptionAndNotifyStrategyResponseBody} extends {@link TeaModel}
 *
 * <p>EnableSubscriptionAndNotifyStrategyResponseBody</p>
 */
public class EnableSubscriptionAndNotifyStrategyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("uuid")
    private String uuid;

    private EnableSubscriptionAndNotifyStrategyResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EnableSubscriptionAndNotifyStrategyResponseBody create() {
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
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder {
        private String requestId; 
        private Boolean success; 
        private String uuid; 

        private Builder() {
        } 

        private Builder(EnableSubscriptionAndNotifyStrategyResponseBody model) {
            this.requestId = model.requestId;
            this.success = model.success;
            this.uuid = model.uuid;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>a5197a2c-3b8e-41d6-9f2c-6a907f34b528</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the enable operation was successful. A value of <code>true</code> indicates success, and a value of <code>false</code> indicates failure.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The ID of the subscription and notification policy enabled in this request, which is the same as the <code>uuid</code> in the request path.</p>
         * 
         * <strong>example:</strong>
         * <p>4f9c63bd08da4ec4b6ee1df0a9b7c152</p>
         */
        public Builder uuid(String uuid) {
            this.uuid = uuid;
            return this;
        }

        public EnableSubscriptionAndNotifyStrategyResponseBody build() {
            return new EnableSubscriptionAndNotifyStrategyResponseBody(this);
        } 

    } 

}
