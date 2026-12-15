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
 * {@link DisableNotifyStrategyResponseBody} extends {@link TeaModel}
 *
 * <p>DisableNotifyStrategyResponseBody</p>
 */
public class DisableNotifyStrategyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("notifyStrategyId")
    private String notifyStrategyId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private DisableNotifyStrategyResponseBody(Builder builder) {
        this.notifyStrategyId = builder.notifyStrategyId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DisableNotifyStrategyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return notifyStrategyId
     */
    public String getNotifyStrategyId() {
        return this.notifyStrategyId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String notifyStrategyId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DisableNotifyStrategyResponseBody model) {
            this.notifyStrategyId = model.notifyStrategyId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The UUID of the notification policy.</p>
         * 
         * <strong>example:</strong>
         * <p>12312-31-23-123-1-23123</p>
         */
        public Builder notifyStrategyId(String notifyStrategyId) {
            this.notifyStrategyId = notifyStrategyId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0CEC5375-C554-562B-A65F-*****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DisableNotifyStrategyResponseBody build() {
            return new DisableNotifyStrategyResponseBody(this);
        } 

    } 

}
