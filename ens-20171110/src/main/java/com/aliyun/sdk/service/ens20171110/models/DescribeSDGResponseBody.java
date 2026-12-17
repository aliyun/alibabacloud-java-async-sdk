// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ens20171110.models;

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
 * {@link DescribeSDGResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSDGResponseBody</p>
 */
public class DescribeSDGResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SDGs")
    private java.util.List<SDGs> SDGs;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeSDGResponseBody(Builder builder) {
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.SDGs = builder.SDGs;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSDGResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return SDGs
     */
    public java.util.List<SDGs> getSDGs() {
        return this.SDGs;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private java.util.List<SDGs> SDGs; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeSDGResponseBody model) {
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.SDGs = model.SDGs;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>F3B261DD-3858-4D3C-877D-303ADF374600</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of SDG information.</p>
         */
        public Builder SDGs(java.util.List<SDGs> SDGs) {
            this.SDGs = SDGs;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>49</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeSDGResponseBody build() {
            return new DescribeSDGResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSDGResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSDGResponseBody</p>
     */
    public static class AvaliableRegionIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("SnapshotId")
        private String snapshotId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private AvaliableRegionIds(Builder builder) {
            this.creationTime = builder.creationTime;
            this.regionId = builder.regionId;
            this.snapshotId = builder.snapshotId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AvaliableRegionIds create() {
            return builder().build();
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return snapshotId
         */
        public String getSnapshotId() {
            return this.snapshotId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String creationTime; 
            private String regionId; 
            private String snapshotId; 
            private String status; 

            private Builder() {
            } 

            private Builder(AvaliableRegionIds model) {
                this.creationTime = model.creationTime;
                this.regionId = model.regionId;
                this.snapshotId = model.snapshotId;
                this.status = model.status;
            } 

            /**
             * <p>The time when the SDG was created in the edge zone. Format: yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-02-27 15:13:26</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The edge zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-26</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The snapshot ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sp-517qu0tgznrg622he7nf4wd7n</p>
             */
            public Builder snapshotId(String snapshotId) {
                this.snapshotId = snapshotId;
                return this;
            }

            /**
             * <p>The status of the SDG in the edge zone. Valid values:</p>
             * <ul>
             * <li><strong>sdg_making</strong>: Creating.</li>
             * <li><strong>sdg_saving</strong>: Saving.</li>
             * <li><strong>sdg_copying</strong>: Synchronizing across edge zones.</li>
             * <li><strong>failed</strong>: Creation failed.</li>
             * <li><strong>success</strong>: Creation succeeded.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public AvaliableRegionIds build() {
                return new AvaliableRegionIds(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSDGResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSDGResponseBody</p>
     */
    public static class PreloadInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("DiskType")
        private String diskType;

        @com.aliyun.core.annotation.NameInMap("Namespace")
        private String namespace;

        @com.aliyun.core.annotation.NameInMap("RedundantNum")
        private Integer redundantNum;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        private PreloadInfos(Builder builder) {
            this.creationTime = builder.creationTime;
            this.diskType = builder.diskType;
            this.namespace = builder.namespace;
            this.redundantNum = builder.redundantNum;
            this.regionId = builder.regionId;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PreloadInfos create() {
            return builder().build();
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return diskType
         */
        public String getDiskType() {
            return this.diskType;
        }

        /**
         * @return namespace
         */
        public String getNamespace() {
            return this.namespace;
        }

        /**
         * @return redundantNum
         */
        public Integer getRedundantNum() {
            return this.redundantNum;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String creationTime; 
            private String diskType; 
            private String namespace; 
            private Integer redundantNum; 
            private String regionId; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(PreloadInfos model) {
                this.creationTime = model.creationTime;
                this.diskType = model.diskType;
                this.namespace = model.namespace;
                this.redundantNum = model.redundantNum;
                this.regionId = model.regionId;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The creation time. The time follows the ISO 8601 standard and is displayed in UTC. Format: yyyy-MM-ddTHH:mm:ssZ.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-02-16T06:18:40Z</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The disk type of the redundant shared disk.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder diskType(String diskType) {
                this.diskType = diskType;
                return this;
            }

            /**
             * <p>The namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>test-20000</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            /**
             * <p>The number of redundant copies for fast response to shared disk mounting.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder redundantNum(Integer redundantNum) {
                this.redundantNum = redundantNum;
                return this;
            }

            /**
             * <p>The edge zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The time of the latest status update. Format: yyyy-MM-ddTHH:mmZ (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>2021-01-22T08:17Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public PreloadInfos build() {
                return new PreloadInfos(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSDGResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSDGResponseBody</p>
     */
    public static class SDGs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AvaliableRegionIds")
        private java.util.List<AvaliableRegionIds> avaliableRegionIds;

        @com.aliyun.core.annotation.NameInMap("BillingCycle")
        private String billingCycle;

        @com.aliyun.core.annotation.NameInMap("BillingType")
        private String billingType;

        @com.aliyun.core.annotation.NameInMap("CreationDiskType")
        private String creationDiskType;

        @com.aliyun.core.annotation.NameInMap("CreationInstanceId")
        private String creationInstanceId;

        @com.aliyun.core.annotation.NameInMap("CreationRegionId")
        private String creationRegionId;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("ParentSDGId")
        private String parentSDGId;

        @com.aliyun.core.annotation.NameInMap("PerformanceLevel")
        private String performanceLevel;

        @com.aliyun.core.annotation.NameInMap("PreloadInfos")
        private java.util.List<PreloadInfos> preloadInfos;

        @com.aliyun.core.annotation.NameInMap("SDGId")
        private String SDGId;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Long size;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        private SDGs(Builder builder) {
            this.avaliableRegionIds = builder.avaliableRegionIds;
            this.billingCycle = builder.billingCycle;
            this.billingType = builder.billingType;
            this.creationDiskType = builder.creationDiskType;
            this.creationInstanceId = builder.creationInstanceId;
            this.creationRegionId = builder.creationRegionId;
            this.creationTime = builder.creationTime;
            this.description = builder.description;
            this.parentSDGId = builder.parentSDGId;
            this.performanceLevel = builder.performanceLevel;
            this.preloadInfos = builder.preloadInfos;
            this.SDGId = builder.SDGId;
            this.size = builder.size;
            this.status = builder.status;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SDGs create() {
            return builder().build();
        }

        /**
         * @return avaliableRegionIds
         */
        public java.util.List<AvaliableRegionIds> getAvaliableRegionIds() {
            return this.avaliableRegionIds;
        }

        /**
         * @return billingCycle
         */
        public String getBillingCycle() {
            return this.billingCycle;
        }

        /**
         * @return billingType
         */
        public String getBillingType() {
            return this.billingType;
        }

        /**
         * @return creationDiskType
         */
        public String getCreationDiskType() {
            return this.creationDiskType;
        }

        /**
         * @return creationInstanceId
         */
        public String getCreationInstanceId() {
            return this.creationInstanceId;
        }

        /**
         * @return creationRegionId
         */
        public String getCreationRegionId() {
            return this.creationRegionId;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return parentSDGId
         */
        public String getParentSDGId() {
            return this.parentSDGId;
        }

        /**
         * @return performanceLevel
         */
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        /**
         * @return preloadInfos
         */
        public java.util.List<PreloadInfos> getPreloadInfos() {
            return this.preloadInfos;
        }

        /**
         * @return SDGId
         */
        public String getSDGId() {
            return this.SDGId;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private java.util.List<AvaliableRegionIds> avaliableRegionIds; 
            private String billingCycle; 
            private String billingType; 
            private String creationDiskType; 
            private String creationInstanceId; 
            private String creationRegionId; 
            private String creationTime; 
            private String description; 
            private String parentSDGId; 
            private String performanceLevel; 
            private java.util.List<PreloadInfos> preloadInfos; 
            private String SDGId; 
            private Long size; 
            private String status; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(SDGs model) {
                this.avaliableRegionIds = model.avaliableRegionIds;
                this.billingCycle = model.billingCycle;
                this.billingType = model.billingType;
                this.creationDiskType = model.creationDiskType;
                this.creationInstanceId = model.creationInstanceId;
                this.creationRegionId = model.creationRegionId;
                this.creationTime = model.creationTime;
                this.description = model.description;
                this.parentSDGId = model.parentSDGId;
                this.performanceLevel = model.performanceLevel;
                this.preloadInfos = model.preloadInfos;
                this.SDGId = model.SDGId;
                this.size = model.size;
                this.status = model.status;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The list of edge zones where the SDG has snapshots.</p>
             */
            public Builder avaliableRegionIds(java.util.List<AvaliableRegionIds> avaliableRegionIds) {
                this.avaliableRegionIds = avaliableRegionIds;
                return this;
            }

            /**
             * <p>The billing cycle of the shared disk.</p>
             * 
             * <strong>example:</strong>
             * <p>Day</p>
             */
            public Builder billingCycle(String billingCycle) {
                this.billingCycle = billingCycle;
                return this;
            }

            /**
             * <p>The billing method.</p>
             * 
             * <strong>example:</strong>
             * <p>Open</p>
             */
            public Builder billingType(String billingType) {
                this.billingType = billingType;
                return this;
            }

            /**
             * <p>The disk type of the base disk used to create the SDG.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder creationDiskType(String creationDiskType) {
                this.creationDiskType = creationDiskType;
                return this;
            }

            /**
             * <p>The instance ID used to create the SDG.</p>
             * 
             * <strong>example:</strong>
             * <p>aic-5x20dyeos****</p>
             */
            public Builder creationInstanceId(String creationInstanceId) {
                this.creationInstanceId = creationInstanceId;
                return this;
            }

            /**
             * <p>The ID of the edge zone where the SDG was created.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-26</p>
             */
            public Builder creationRegionId(String creationRegionId) {
                this.creationRegionId = creationRegionId;
                return this;
            }

            /**
             * <p>The time when the SDG was first created. Format: yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-02-27 15:07:21</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The description of the SDG.</p>
             * 
             * <strong>example:</strong>
             * <p>Test SDG</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the source SDG for incremental creation, which is the <strong>FromSDGId</strong> passed when calling <a href="https://help.aliyun.com/document_detail/608128.html">CreateSDG</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>sdg-xxxxx</p>
             */
            public Builder parentSDGId(String parentSDGId) {
                this.parentSDGId = parentSDGId;
                return this;
            }

            /**
             * <p>The sharing ratio of the SDG.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder performanceLevel(String performanceLevel) {
                this.performanceLevel = performanceLevel;
                return this;
            }

            /**
             * <p>The preload configuration information.</p>
             */
            public Builder preloadInfos(java.util.List<PreloadInfos> preloadInfos) {
                this.preloadInfos = preloadInfos;
                return this;
            }

            /**
             * <p>The ID of the SDG.</p>
             * 
             * <strong>example:</strong>
             * <p>sdg-30e1fdba7196bc****</p>
             */
            public Builder SDGId(String SDGId) {
                this.SDGId = SDGId;
                return this;
            }

            /**
             * <p>The size of the SDG. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The creation status of the SDG. Valid values:</p>
             * <ul>
             * <li><strong>sdg_making</strong>: Creating.</li>
             * <li><strong>sdg_saving</strong>: Saving.</li>
             * <li><strong>failed</strong>: Creation failed.</li>
             * <li><strong>success</strong>: Creation succeeded.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The time when the SDG was last updated. Format: yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-02-27 16:04:39</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public SDGs build() {
                return new SDGs(this);
            } 

        } 

    }
}
