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
 * {@link UpdatePoolRequest} extends {@link RequestModel}
 *
 * <p>UpdatePoolRequest</p>
 */
public class UpdatePoolRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PoolId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String poolId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private UpdatePoolRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.name = builder.name;
        this.poolId = builder.poolId;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdatePoolRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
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

    public static final class Builder extends Request.Builder<UpdatePoolRequest, Builder> {
        private String description; 
        private String name; 
        private String poolId; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(UpdatePoolRequest request) {
            super(request);
            this.description = request.description;
            this.name = request.name;
            this.poolId = request.poolId;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The new description of the pool. If you do not specify this parameter, the description is not modified. The description must be 2 to 256 characters in length and cannot start with http:// or https://.</p>
         * 
         * <strong>example:</strong>
         * <p>newDescXXX</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The new name of the pool. If you do not specify this parameter, the name is not modified. The name must be 2 to 128 characters in length and can contain Unicode letters (such as English and Chinese characters) and digits. It can also contain colons (:), underscores (_), periods (.), and hyphens (-). It cannot start with http:// or https://.</p>
         * 
         * <strong>example:</strong>
         * <p>newNameXXX</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the pool to be modified.</p>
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
        public UpdatePoolRequest build() {
            return new UpdatePoolRequest(this);
        } 

    } 

}
