// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20220616.models;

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
 * {@link ListRdUsersRequest} extends {@link RequestModel}
 *
 * <p>ListRdUsersRequest</p>
 */
public class ListRdUsersRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    private ListRdUsersRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListRdUsersRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<ListRdUsersRequest, Builder> {
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(ListRdUsersRequest request) {
            super(request);
            this.regionId = request.regionId;
        } 

        /**
         * <p>The region of the data management center for Threat Analysis. Select the region of the data management center based on the region where your assets reside. Valid values:</p>
         * <ul>
         * <li>cn-hangzhou: Assets reside in the Chinese mainland and Hong Kong (China).</li>
         * <li>ap-southeast-1: Assets reside in regions outside China.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public ListRdUsersRequest build() {
            return new ListRdUsersRequest(this);
        } 

    } 

}
