// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ebs20210730.models;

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
 * {@link ListDiskPoolsResponseBody} extends {@link TeaModel}
 *
 * <p>ListDiskPoolsResponseBody</p>
 */
public class ListDiskPoolsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DiskPools")
    private java.util.List<DiskPools> diskPools;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private ListDiskPoolsResponseBody(Builder builder) {
        this.diskPools = builder.diskPools;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDiskPoolsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return diskPools
     */
    public java.util.List<DiskPools> getDiskPools() {
        return this.diskPools;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<DiskPools> diskPools; 
        private Integer maxResults; 
        private String nextToken; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListDiskPoolsResponseBody model) {
            this.diskPools = model.diskPools;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of DiskPool instances.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder diskPools(java.util.List<DiskPools> diskPools) {
            this.diskPools = diskPools;
            return this;
        }

        /**
         * <p>The maximum number of results returned for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The query token. The value is the NextToken value returned by the previous API call.</p>
         * 
         * <strong>example:</strong>
         * <p>NextToken</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID. This ID is returned regardless of whether the API call is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>AAA478A0-BEE6-1D42-BEB6-A9CFEAD6****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListDiskPoolsResponseBody build() {
            return new ListDiskPoolsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDiskPoolsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDiskPoolsResponseBody</p>
     */
    public static class DiskPools extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AliUid")
        private String aliUid;

        @com.aliyun.core.annotation.NameInMap("AutoResizePolicy")
        private String autoResizePolicy;

        @com.aliyun.core.annotation.NameInMap("BpsPerGb")
        private Double bpsPerGb;

        @com.aliyun.core.annotation.NameInMap("CapacityGb")
        private Long capacityGb;

        @com.aliyun.core.annotation.NameInMap("CreateAt")
        private Long createAt;

        @com.aliyun.core.annotation.NameInMap("DeleteAt")
        private Long deleteAt;

        @com.aliyun.core.annotation.NameInMap("DeviceCreatedCount")
        private Long deviceCreatedCount;

        @com.aliyun.core.annotation.NameInMap("DeviceCreatedSizeGb")
        private Long deviceCreatedSizeGb;

        @com.aliyun.core.annotation.NameInMap("DeviceUsedSizeBytes")
        private Long deviceUsedSizeBytes;

        @com.aliyun.core.annotation.NameInMap("DiskCategory")
        private String diskCategory;

        @com.aliyun.core.annotation.NameInMap("DiskPoolId")
        private String diskPoolId;

        @com.aliyun.core.annotation.NameInMap("DiskPoolName")
        private String diskPoolName;

        @com.aliyun.core.annotation.NameInMap("EnableAutoExpand")
        private Boolean enableAutoExpand;

        @com.aliyun.core.annotation.NameInMap("EnableAutoShrink")
        private Boolean enableAutoShrink;

        @com.aliyun.core.annotation.NameInMap("LastResizeAt")
        private Long lastResizeAt;

        @com.aliyun.core.annotation.NameInMap("ModifyAt")
        private Long modifyAt;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("TypeChangedAt")
        private Long typeChangedAt;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private DiskPools(Builder builder) {
            this.aliUid = builder.aliUid;
            this.autoResizePolicy = builder.autoResizePolicy;
            this.bpsPerGb = builder.bpsPerGb;
            this.capacityGb = builder.capacityGb;
            this.createAt = builder.createAt;
            this.deleteAt = builder.deleteAt;
            this.deviceCreatedCount = builder.deviceCreatedCount;
            this.deviceCreatedSizeGb = builder.deviceCreatedSizeGb;
            this.deviceUsedSizeBytes = builder.deviceUsedSizeBytes;
            this.diskCategory = builder.diskCategory;
            this.diskPoolId = builder.diskPoolId;
            this.diskPoolName = builder.diskPoolName;
            this.enableAutoExpand = builder.enableAutoExpand;
            this.enableAutoShrink = builder.enableAutoShrink;
            this.lastResizeAt = builder.lastResizeAt;
            this.modifyAt = builder.modifyAt;
            this.regionId = builder.regionId;
            this.status = builder.status;
            this.type = builder.type;
            this.typeChangedAt = builder.typeChangedAt;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DiskPools create() {
            return builder().build();
        }

        /**
         * @return aliUid
         */
        public String getAliUid() {
            return this.aliUid;
        }

        /**
         * @return autoResizePolicy
         */
        public String getAutoResizePolicy() {
            return this.autoResizePolicy;
        }

        /**
         * @return bpsPerGb
         */
        public Double getBpsPerGb() {
            return this.bpsPerGb;
        }

        /**
         * @return capacityGb
         */
        public Long getCapacityGb() {
            return this.capacityGb;
        }

        /**
         * @return createAt
         */
        public Long getCreateAt() {
            return this.createAt;
        }

        /**
         * @return deleteAt
         */
        public Long getDeleteAt() {
            return this.deleteAt;
        }

        /**
         * @return deviceCreatedCount
         */
        public Long getDeviceCreatedCount() {
            return this.deviceCreatedCount;
        }

        /**
         * @return deviceCreatedSizeGb
         */
        public Long getDeviceCreatedSizeGb() {
            return this.deviceCreatedSizeGb;
        }

        /**
         * @return deviceUsedSizeBytes
         */
        public Long getDeviceUsedSizeBytes() {
            return this.deviceUsedSizeBytes;
        }

        /**
         * @return diskCategory
         */
        public String getDiskCategory() {
            return this.diskCategory;
        }

        /**
         * @return diskPoolId
         */
        public String getDiskPoolId() {
            return this.diskPoolId;
        }

        /**
         * @return diskPoolName
         */
        public String getDiskPoolName() {
            return this.diskPoolName;
        }

        /**
         * @return enableAutoExpand
         */
        public Boolean getEnableAutoExpand() {
            return this.enableAutoExpand;
        }

        /**
         * @return enableAutoShrink
         */
        public Boolean getEnableAutoShrink() {
            return this.enableAutoShrink;
        }

        /**
         * @return lastResizeAt
         */
        public Long getLastResizeAt() {
            return this.lastResizeAt;
        }

        /**
         * @return modifyAt
         */
        public Long getModifyAt() {
            return this.modifyAt;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return typeChangedAt
         */
        public Long getTypeChangedAt() {
            return this.typeChangedAt;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String aliUid; 
            private String autoResizePolicy; 
            private Double bpsPerGb; 
            private Long capacityGb; 
            private Long createAt; 
            private Long deleteAt; 
            private Long deviceCreatedCount; 
            private Long deviceCreatedSizeGb; 
            private Long deviceUsedSizeBytes; 
            private String diskCategory; 
            private String diskPoolId; 
            private String diskPoolName; 
            private Boolean enableAutoExpand; 
            private Boolean enableAutoShrink; 
            private Long lastResizeAt; 
            private Long modifyAt; 
            private String regionId; 
            private String status; 
            private String type; 
            private Long typeChangedAt; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(DiskPools model) {
                this.aliUid = model.aliUid;
                this.autoResizePolicy = model.autoResizePolicy;
                this.bpsPerGb = model.bpsPerGb;
                this.capacityGb = model.capacityGb;
                this.createAt = model.createAt;
                this.deleteAt = model.deleteAt;
                this.deviceCreatedCount = model.deviceCreatedCount;
                this.deviceCreatedSizeGb = model.deviceCreatedSizeGb;
                this.deviceUsedSizeBytes = model.deviceUsedSizeBytes;
                this.diskCategory = model.diskCategory;
                this.diskPoolId = model.diskPoolId;
                this.diskPoolName = model.diskPoolName;
                this.enableAutoExpand = model.enableAutoExpand;
                this.enableAutoShrink = model.enableAutoShrink;
                this.lastResizeAt = model.lastResizeAt;
                this.modifyAt = model.modifyAt;
                this.regionId = model.regionId;
                this.status = model.status;
                this.type = model.type;
                this.typeChangedAt = model.typeChangedAt;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The Alibaba Cloud account ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1295858888******</p>
             */
            public Builder aliUid(String aliUid) {
                this.aliUid = aliUid;
                return this;
            }

            /**
             * <p>The automatic expansion policy.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder autoResizePolicy(String autoResizePolicy) {
                this.autoResizePolicy = autoResizePolicy;
                return this;
            }

            /**
             * <p>The performance density, which is the throughput provisioned per GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>0.1</p>
             */
            public Builder bpsPerGb(Double bpsPerGb) {
                this.bpsPerGb = bpsPerGb;
                return this;
            }

            /**
             * <p>The capacity of the DiskPool in GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>10240</p>
             */
            public Builder capacityGb(Long capacityGb) {
                this.capacityGb = capacityGb;
                return this;
            }

            /**
             * <p>The creation timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1797584227</p>
             */
            public Builder createAt(Long createAt) {
                this.createAt = createAt;
                return this;
            }

            /**
             * <p>The release timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1797584227</p>
             */
            public Builder deleteAt(Long deleteAt) {
                this.deleteAt = deleteAt;
                return this;
            }

            /**
             * <p>The number of created cloud disks.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder deviceCreatedCount(Long deviceCreatedCount) {
                this.deviceCreatedCount = deviceCreatedCount;
                return this;
            }

            /**
             * <p>The total capacity of the created cloud disks.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder deviceCreatedSizeGb(Long deviceCreatedSizeGb) {
                this.deviceCreatedSizeGb = deviceCreatedSizeGb;
                return this;
            }

            /**
             * <p>Currently unused.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder deviceUsedSizeBytes(Long deviceUsedSizeBytes) {
                this.deviceUsedSizeBytes = deviceUsedSizeBytes;
                return this;
            }

            /**
             * <p>The cloud disk category. Valid values:</p>
             * <p>cloud_agentic_disk: Agentic Disk.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud_agentic_disk</p>
             */
            public Builder diskCategory(String diskCategory) {
                this.diskCategory = diskCategory;
                return this;
            }

            /**
             * <p>The ID of the DiskPool instance.</p>
             * 
             * <strong>example:</strong>
             * <p>dp-xxxx</p>
             */
            public Builder diskPoolId(String diskPoolId) {
                this.diskPoolId = diskPoolId;
                return this;
            }

            /**
             * <p>The name of the DiskPool.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder diskPoolName(String diskPoolName) {
                this.diskPoolName = diskPoolName;
                return this;
            }

            /**
             * <p>Specifies whether to enable automatic capacity expansion. Default value: true.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableAutoExpand(Boolean enableAutoExpand) {
                this.enableAutoExpand = enableAutoExpand;
                return this;
            }

            /**
             * <p>Specifies whether to enable automatic scale-in for the cluster. Default value: false. This parameter cannot be modified.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enableAutoShrink(Boolean enableAutoShrink) {
                this.enableAutoShrink = enableAutoShrink;
                return this;
            }

            /**
             * <p>The timestamp of the last expansion.</p>
             * 
             * <strong>example:</strong>
             * <p>1797584227</p>
             */
            public Builder lastResizeAt(Long lastResizeAt) {
                this.lastResizeAt = lastResizeAt;
                return this;
            }

            /**
             * <p>The modification timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1797584227</p>
             */
            public Builder modifyAt(Long modifyAt) {
                this.modifyAt = modifyAt;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The status of the DiskPool.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The DiskPool type. Valid values:</p>
             * <p>Standard: Basic. Default value: Standard.</p>
             * 
             * <strong>example:</strong>
             * <p>Standard</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The timestamp of the type change.</p>
             * 
             * <strong>example:</strong>
             * <p>1797584227</p>
             */
            public Builder typeChangedAt(Long typeChangedAt) {
                this.typeChangedAt = typeChangedAt;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai-f</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public DiskPools build() {
                return new DiskPools(this);
            } 

        } 

    }
}
