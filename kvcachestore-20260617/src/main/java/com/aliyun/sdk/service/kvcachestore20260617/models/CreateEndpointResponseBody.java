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
 * {@link CreateEndpointResponseBody} extends {@link TeaModel}
 *
 * <p>CreateEndpointResponseBody</p>
 */
public class CreateEndpointResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PoolId")
    private String poolId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private CreateEndpointResponseBody(Builder builder) {
        this.poolId = builder.poolId;
        this.requestId = builder.requestId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateEndpointResponseBody create() {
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

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String poolId; 
        private String requestId; 
        private String status; 

        private Builder() {
        } 

        private Builder(CreateEndpointResponseBody model) {
            this.poolId = model.poolId;
            this.requestId = model.requestId;
            this.status = model.status;
        } 

        /**
         * <p>Pool ID</p>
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

        /**
         * <p>The status of the endpoint after the request is accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>Creating</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public CreateEndpointResponseBody build() {
            return new CreateEndpointResponseBody(this);
        } 

    } 

}
