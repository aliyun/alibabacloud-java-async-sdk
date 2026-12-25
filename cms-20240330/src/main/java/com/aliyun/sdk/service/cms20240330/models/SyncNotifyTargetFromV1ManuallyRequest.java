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
 * {@link SyncNotifyTargetFromV1ManuallyRequest} extends {@link RequestModel}
 *
 * <p>SyncNotifyTargetFromV1ManuallyRequest</p>
 */
public class SyncNotifyTargetFromV1ManuallyRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    private SyncNotifyTargetFromV1ManuallyRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SyncNotifyTargetFromV1ManuallyRequest create() {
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

    public static final class Builder extends Request.Builder<SyncNotifyTargetFromV1ManuallyRequest, Builder> {
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(SyncNotifyTargetFromV1ManuallyRequest request) {
            super(request);
            this.regionId = request.regionId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public SyncNotifyTargetFromV1ManuallyRequest build() {
            return new SyncNotifyTargetFromV1ManuallyRequest(this);
        } 

    } 

}
