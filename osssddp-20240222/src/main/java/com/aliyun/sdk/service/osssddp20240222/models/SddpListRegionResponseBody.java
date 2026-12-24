// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpListRegionResponseBody} extends {@link TeaModel}
 *
 * <p>SddpListRegionResponseBody</p>
 */
public class SddpListRegionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RegionList")
    private java.util.List<RegionList> regionList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SddpListRegionResponseBody(Builder builder) {
        this.regionList = builder.regionList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpListRegionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionList
     */
    public java.util.List<RegionList> getRegionList() {
        return this.regionList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<RegionList> regionList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SddpListRegionResponseBody model) {
            this.regionList = model.regionList;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of regions that contain synchronized OSS buckets.</p>
         */
        public Builder regionList(java.util.List<RegionList> regionList) {
            this.regionList = regionList;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SddpListRegionResponseBody build() {
            return new SddpListRegionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpListRegionResponseBody} extends {@link TeaModel}
     *
     * <p>SddpListRegionResponseBody</p>
     */
    public static class RegionList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BucketCount")
        private Long bucketCount;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("RegionName")
        private String regionName;

        private RegionList(Builder builder) {
            this.bucketCount = builder.bucketCount;
            this.regionId = builder.regionId;
            this.regionName = builder.regionName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RegionList create() {
            return builder().build();
        }

        /**
         * @return bucketCount
         */
        public Long getBucketCount() {
            return this.bucketCount;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return regionName
         */
        public String getRegionName() {
            return this.regionName;
        }

        public static final class Builder {
            private Long bucketCount; 
            private String regionId; 
            private String regionName; 

            private Builder() {
            } 

            private Builder(RegionList model) {
                this.bucketCount = model.bucketCount;
                this.regionId = model.regionId;
                this.regionName = model.regionName;
            } 

            /**
             * <p>The number of synchronized buckets in the region.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder bucketCount(Long bucketCount) {
                this.bucketCount = bucketCount;
                return this;
            }

            /**
             * <p>The OSS region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The OSS region name.</p>
             * 
             * <strong>example:</strong>
             * <p>China (Hangzhou)</p>
             */
            public Builder regionName(String regionName) {
                this.regionName = regionName;
                return this;
            }

            public RegionList build() {
                return new RegionList(this);
            } 

        } 

    }
}
