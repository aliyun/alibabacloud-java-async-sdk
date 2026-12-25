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
 * {@link SyncNotifyTargetFromV1Request} extends {@link RequestModel}
 *
 * <p>SyncNotifyTargetFromV1Request</p>
 */
public class SyncNotifyTargetFromV1Request extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("mergeStrategy")
    private String mergeStrategy;

    private SyncNotifyTargetFromV1Request(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.mergeStrategy = builder.mergeStrategy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SyncNotifyTargetFromV1Request create() {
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

    /**
     * @return mergeStrategy
     */
    public String getMergeStrategy() {
        return this.mergeStrategy;
    }

    public static final class Builder extends Request.Builder<SyncNotifyTargetFromV1Request, Builder> {
        private String regionId; 
        private String mergeStrategy; 

        private Builder() {
            super();
        } 

        private Builder(SyncNotifyTargetFromV1Request request) {
            super(request);
            this.regionId = request.regionId;
            this.mergeStrategy = request.mergeStrategy;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The merge strategy used when synchronizing notification recipients. Valid values:</p>
         * <ul>
         * <li><code>MERGE_BY_ID</code>: Merges by identifier. Webhooks are merged by a combination of identifier and type.</li>
         * <li><code>MERGE_BY_NAME</code>: Merges by the preceding rules first, and then by name.</li>
         * </ul>
         * <p>Default value: <code>MERGE_BY_ID</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>MERGE_BY_ID</p>
         */
        public Builder mergeStrategy(String mergeStrategy) {
            this.putQueryParameter("mergeStrategy", mergeStrategy);
            this.mergeStrategy = mergeStrategy;
            return this;
        }

        @Override
        public SyncNotifyTargetFromV1Request build() {
            return new SyncNotifyTargetFromV1Request(this);
        } 

    } 

}
