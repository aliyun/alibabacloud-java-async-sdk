// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.kvcachestore20260617.models;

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
 * {@link CreatePoolResponseBody} extends {@link TeaModel}
 *
 * <p>CreatePoolResponseBody</p>
 */
public class CreatePoolResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("OrderId")
    private String orderId;

    @com.aliyun.core.annotation.NameInMap("PoolId")
    private String poolId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreatePoolResponseBody(Builder builder) {
        this.orderId = builder.orderId;
        this.poolId = builder.poolId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreatePoolResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return orderId
     */
    public String getOrderId() {
        return this.orderId;
    }

    /**
     * @return poolId
     */
    public String getPoolId() {
        return this.poolId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String orderId; 
        private String poolId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreatePoolResponseBody model) {
            this.orderId = model.orderId;
            this.poolId = model.poolId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The order ID in the Lingxiao sales domain. Production and deployment progress is subject to asynchronous processes. You can call GetPool to query the pool status.</p>
         * 
         * <strong>example:</strong>
         * <p>2026110400012345678</p>
         */
        public Builder orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        /**
         * <p>The ID of the created pool, in the g3p-xxxxxx format.</p>
         * 
         * <strong>example:</strong>
         * <p>kvcs-pool-xxx</p>
         */
        public Builder poolId(String poolId) {
            this.poolId = poolId;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>request-id-xxx</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreatePoolResponseBody build() {
            return new CreatePoolResponseBody(this);
        } 

    } 

}
