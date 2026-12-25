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
 * {@link DeletePoolResponseBody} extends {@link TeaModel}
 *
 * <p>DeletePoolResponseBody</p>
 */
public class DeletePoolResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PoolId")
    private String poolId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DeletePoolResponseBody(Builder builder) {
        this.poolId = builder.poolId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeletePoolResponseBody create() {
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

        private Builder(DeletePoolResponseBody model) {
            this.poolId = model.poolId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Deleted Pool ID</p>
         * 
         * <strong>example:</strong>
         * <p>kvcs-pool-xxx</p>
         */
        public Builder poolId(String poolId) {
            this.poolId = poolId;
            return this;
        }

        /**
         * <p>Request ID</p>
         * 
         * <strong>example:</strong>
         * <p>request-id-xxx</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DeletePoolResponseBody build() {
            return new DeletePoolResponseBody(this);
        } 

    } 

}
