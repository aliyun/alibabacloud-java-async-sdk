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
 * {@link AddPoolEndpointServiceWhitelistUidsRequest} extends {@link RequestModel}
 *
 * <p>AddPoolEndpointServiceWhitelistUidsRequest</p>
 */
public class AddPoolEndpointServiceWhitelistUidsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointServiceWhitelistUids")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> endpointServiceWhitelistUids;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PoolId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String poolId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private AddPoolEndpointServiceWhitelistUidsRequest(Builder builder) {
        super(builder);
        this.endpointServiceWhitelistUids = builder.endpointServiceWhitelistUids;
        this.poolId = builder.poolId;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddPoolEndpointServiceWhitelistUidsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endpointServiceWhitelistUids
     */
    public java.util.List<String> getEndpointServiceWhitelistUids() {
        return this.endpointServiceWhitelistUids;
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

    public static final class Builder extends Request.Builder<AddPoolEndpointServiceWhitelistUidsRequest, Builder> {
        private java.util.List<String> endpointServiceWhitelistUids; 
        private String poolId; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(AddPoolEndpointServiceWhitelistUidsRequest request) {
            super(request);
            this.endpointServiceWhitelistUids = request.endpointServiceWhitelistUids;
            this.poolId = request.poolId;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The list of user account UIDs to add to the endpoint service whitelist. You can specify up to 19 UIDs, and the total number of UIDs in the whitelist cannot exceed 19 after you deduplicate and merge them. This operation uses append semantics (not overwrite): UIDs that are already in the whitelist are idempotently skipped. For cross-account access, add the UID of the target computing account. After the configuration takes effect, the user account can create an endpoint for this pool. The acceptance is returned via synchronization, and the actual effect converges through asynchronous orchestration.</p>
         * <p>This parameter is required.</p>
         */
        public Builder endpointServiceWhitelistUids(java.util.List<String> endpointServiceWhitelistUids) {
            this.putQueryParameter("EndpointServiceWhitelistUids", endpointServiceWhitelistUids);
            this.endpointServiceWhitelistUids = endpointServiceWhitelistUids;
            return this;
        }

        /**
         * <p>The ID of the pool to which you want to add the whitelist.</p>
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
         * <p>The region ID.</p>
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
        public AddPoolEndpointServiceWhitelistUidsRequest build() {
            return new AddPoolEndpointServiceWhitelistUidsRequest(this);
        } 

    } 

}
