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
 * {@link DeletePoolRequest} extends {@link RequestModel}
 *
 * <p>DeletePoolRequest</p>
 */
public class DeletePoolRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PoolId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String poolId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private DeletePoolRequest(Builder builder) {
        super(builder);
        this.poolId = builder.poolId;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeletePoolRequest create() {
        return builder().build();
    }

@Override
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
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<DeletePoolRequest, Builder> {
        private String poolId; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(DeletePoolRequest request) {
            super(request);
            this.poolId = request.poolId;
            this.regionId = request.regionId;
        } 

        /**
         * <p>Pool ID to be deleted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>kvcs-pool-xxx</p>
         */
        public Builder poolId(String poolId) {
            this.putQueryParameter("PoolId", poolId);
            this.poolId = poolId;
            return this;
        }

        /**
         * <p>Region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public DeletePoolRequest build() {
            return new DeletePoolRequest(this);
        } 

    } 

}
