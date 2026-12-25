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
 * {@link DeleteNotifyStrategyResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteNotifyStrategyResponseBody</p>
 */
public class DeleteNotifyStrategyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("notifyStrategyId")
    private String notifyStrategyId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private DeleteNotifyStrategyResponseBody(Builder builder) {
        this.notifyStrategyId = builder.notifyStrategyId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteNotifyStrategyResponseBody create() {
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

        private Builder(DeleteNotifyStrategyResponseBody model) {
            this.notifyStrategyId = model.notifyStrategyId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the notification policy returned upon successful deletion. The value is the same as the notifyStrategyId request parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>5c3a1e8078364b4f9d11c9a2e041b782</p>
         */
        public Builder notifyStrategyId(String notifyStrategyId) {
            this.notifyStrategyId = notifyStrategyId;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>01A1CF20-34D7-1C52-9B6E-42C7E5A83D10</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DeleteNotifyStrategyResponseBody build() {
            return new DeleteNotifyStrategyResponseBody(this);
        } 

    } 

}
