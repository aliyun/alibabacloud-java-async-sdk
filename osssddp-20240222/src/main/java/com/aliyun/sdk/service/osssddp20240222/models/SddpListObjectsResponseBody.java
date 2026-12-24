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
 * {@link SddpListObjectsResponseBody} extends {@link TeaModel}
 *
 * <p>SddpListObjectsResponseBody</p>
 */
public class SddpListObjectsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Truncated")
    private Boolean truncated;

    private SddpListObjectsResponseBody(Builder builder) {
        this.currentPage = builder.currentPage;
        this.items = builder.items;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.truncated = builder.truncated;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpListObjectsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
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
     * @return truncated
     */
    public Boolean getTruncated() {
        return this.truncated;
    }

    public static final class Builder {
        private Integer currentPage; 
        private java.util.List<Items> items; 
        private Integer pageSize; 
        private String requestId; 
        private Boolean truncated; 

        private Builder() {
        } 

        private Builder(SddpListObjectsResponseBody model) {
            this.currentPage = model.currentPage;
            this.items = model.items;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.truncated = model.truncated;
        } 

        /**
         * <p>The page number of the returned page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The OSS object recognition results on the current page.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The number of records per page used for the current pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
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

        /**
         * <p>Indicates whether there is a next page under the current filter conditions. A value of true indicates that more data is available, and a value of false indicates that the last page is returned.</p>
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
            return this;
        }

        public SddpListObjectsResponseBody build() {
            return new SddpListObjectsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpListObjectsResponseBody} extends {@link TeaModel}
     *
     * <p>SddpListObjectsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BucketName")
        private String bucketName;

        @com.aliyun.core.annotation.NameInMap("FileCategoryCode")
        private Long fileCategoryCode;

        @com.aliyun.core.annotation.NameInMap("FileCategoryName")
        private String fileCategoryName;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastScanTime")
        private Long lastScanTime;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("RiskLevelId")
        private Long riskLevelId;

        @com.aliyun.core.annotation.NameInMap("RuleCount")
        private Long ruleCount;

        @com.aliyun.core.annotation.NameInMap("SensitiveCount")
        private Long sensitiveCount;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Long size;

        private Items(Builder builder) {
            this.bucketName = builder.bucketName;
            this.fileCategoryCode = builder.fileCategoryCode;
            this.fileCategoryName = builder.fileCategoryName;
            this.id = builder.id;
            this.lastScanTime = builder.lastScanTime;
            this.name = builder.name;
            this.regionId = builder.regionId;
            this.riskLevelId = builder.riskLevelId;
            this.ruleCount = builder.ruleCount;
            this.sensitiveCount = builder.sensitiveCount;
            this.size = builder.size;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return bucketName
         */
        public String getBucketName() {
            return this.bucketName;
        }

        /**
         * @return fileCategoryCode
         */
        public Long getFileCategoryCode() {
            return this.fileCategoryCode;
        }

        /**
         * @return fileCategoryName
         */
        public String getFileCategoryName() {
            return this.fileCategoryName;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastScanTime
         */
        public Long getLastScanTime() {
            return this.lastScanTime;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return riskLevelId
         */
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        /**
         * @return ruleCount
         */
        public Long getRuleCount() {
            return this.ruleCount;
        }

        /**
         * @return sensitiveCount
         */
        public Long getSensitiveCount() {
            return this.sensitiveCount;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        public static final class Builder {
            private String bucketName; 
            private Long fileCategoryCode; 
            private String fileCategoryName; 
            private String id; 
            private Long lastScanTime; 
            private String name; 
            private String regionId; 
            private Long riskLevelId; 
            private Long ruleCount; 
            private Long sensitiveCount; 
            private Long size; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.bucketName = model.bucketName;
                this.fileCategoryCode = model.fileCategoryCode;
                this.fileCategoryName = model.fileCategoryName;
                this.id = model.id;
                this.lastScanTime = model.lastScanTime;
                this.name = model.name;
                this.regionId = model.regionId;
                this.riskLevelId = model.riskLevelId;
                this.ruleCount = model.ruleCount;
                this.sensitiveCount = model.sensitiveCount;
                this.size = model.size;
            } 

            /**
             * <p>The name of the OSS bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>example-archive</p>
             */
            public Builder bucketName(String bucketName) {
                this.bucketName = bucketName;
                return this;
            }

            /**
             * <p>The file category code. You can call the SddpListFileCategories operation to obtain it.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder fileCategoryCode(Long fileCategoryCode) {
                this.fileCategoryCode = fileCategoryCode;
                return this;
            }

            /**
             * <p>The name of the file category.</p>
             * 
             * <strong>example:</strong>
             * <p>Document</p>
             */
            public Builder fileCategoryName(String fileCategoryName) {
                this.fileCategoryName = fileCategoryName;
                return this;
            }

            /**
             * <p>The object identifier, which is the same as Name.</p>
             * 
             * <strong>example:</strong>
             * <p>reports/2026/summary.pdf</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The latest scan time of the object, which is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1797552000000</p>
             */
            public Builder lastScanTime(Long lastScanTime) {
                this.lastScanTime = lastScanTime;
                return this;
            }

            /**
             * <p>The full name of the object, which is the object key. It includes the directory prefix and is case-sensitive.</p>
             * 
             * <strong>example:</strong>
             * <p>reports/2026/summary.pdf</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the OSS region.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The risk level of the object recognition result. ID <code>1</code> corresponds to <code>S0</code>, and IDs <code>2</code> to <code>11</code> correspond to <code>S1</code> to <code>S10</code> in sequence. A larger number indicates a higher risk level.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder riskLevelId(Long riskLevelId) {
                this.riskLevelId = riskLevelId;
                return this;
            }

            /**
             * <p>The number of recognition rules hit by the object.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder ruleCount(Long ruleCount) {
                this.ruleCount = ruleCount;
                return this;
            }

            /**
             * <p>The number of sensitive data entries hit in the object.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder sensitiveCount(Long sensitiveCount) {
                this.sensitiveCount = sensitiveCount;
                return this;
            }

            /**
             * <p>The size of the object, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
