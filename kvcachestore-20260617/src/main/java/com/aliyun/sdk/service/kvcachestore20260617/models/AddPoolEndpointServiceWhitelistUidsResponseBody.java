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
 * {@link AddPoolEndpointServiceWhitelistUidsResponseBody} extends {@link TeaModel}
 *
 * <p>AddPoolEndpointServiceWhitelistUidsResponseBody</p>
 */
public class AddPoolEndpointServiceWhitelistUidsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PoolId")
    private String poolId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private AddPoolEndpointServiceWhitelistUidsResponseBody(Builder builder) {
        this.poolId = builder.poolId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddPoolEndpointServiceWhitelistUidsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
        private String poolId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(AddPoolEndpointServiceWhitelistUidsResponseBody model) {
            this.poolId = model.poolId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the pool to which the whitelist is added.</p>
         * 
         * <strong>example:</strong>
         * <p>kvcs-pool-xxx</p>
         */
        public Builder poolId(String poolId) {
            this.poolId = poolId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>request-id-xxx</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public AddPoolEndpointServiceWhitelistUidsResponseBody build() {
            return new AddPoolEndpointServiceWhitelistUidsResponseBody(this);
        } 

    } 

}
