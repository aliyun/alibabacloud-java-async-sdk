// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link DescribeStorageBundlesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeStorageBundlesResponseBody</p>
 */
public class DescribeStorageBundlesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("StorageBundles")
    private StorageBundles storageBundles;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeStorageBundlesResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.storageBundles = builder.storageBundles;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeStorageBundlesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
     * @return storageBundles
     */
    public StorageBundles getStorageBundles() {
        return this.storageBundles;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private StorageBundles storageBundles; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeStorageBundlesResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.storageBundles = model.storageBundles;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The status code. A status code of 200 indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The description of the request result.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number of the gateway cluster list.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries returned on each page.</p>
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
         * <p>1EB4639B-0812-4F2D-AB78-194E67645E357</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * StorageBundles.
         */
        public Builder storageBundles(StorageBundles storageBundles) {
            this.storageBundles = storageBundles;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of gateway clusters.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeStorageBundlesResponseBody build() {
            return new DescribeStorageBundlesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeStorageBundlesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeStorageBundlesResponseBody</p>
     */
    public static class StorageBundle extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BackendBucketRegionId")
        private String backendBucketRegionId;

        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private Long createdTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("StorageBundleId")
        private String storageBundleId;

        private StorageBundle(Builder builder) {
            this.backendBucketRegionId = builder.backendBucketRegionId;
            this.createdTime = builder.createdTime;
            this.description = builder.description;
            this.name = builder.name;
            this.storageBundleId = builder.storageBundleId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StorageBundle create() {
            return builder().build();
        }

        /**
         * @return backendBucketRegionId
         */
        public String getBackendBucketRegionId() {
            return this.backendBucketRegionId;
        }

        /**
         * @return createdTime
         */
        public Long getCreatedTime() {
            return this.createdTime;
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
         * @return storageBundleId
         */
        public String getStorageBundleId() {
            return this.storageBundleId;
        }

        public static final class Builder {
            private String backendBucketRegionId; 
            private Long createdTime; 
            private String description; 
            private String name; 
            private String storageBundleId; 

            private Builder() {
            } 

            private Builder(StorageBundle model) {
                this.backendBucketRegionId = model.backendBucketRegionId;
                this.createdTime = model.createdTime;
                this.description = model.description;
                this.name = model.name;
                this.storageBundleId = model.storageBundleId;
            } 

            /**
             * BackendBucketRegionId.
             */
            public Builder backendBucketRegionId(String backendBucketRegionId) {
                this.backendBucketRegionId = backendBucketRegionId;
                return this;
            }

            /**
             * CreatedTime.
             */
            public Builder createdTime(Long createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * StorageBundleId.
             */
            public Builder storageBundleId(String storageBundleId) {
                this.storageBundleId = storageBundleId;
                return this;
            }

            public StorageBundle build() {
                return new StorageBundle(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeStorageBundlesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeStorageBundlesResponseBody</p>
     */
    public static class StorageBundles extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("StorageBundle")
        private java.util.List<StorageBundle> storageBundle;

        private StorageBundles(Builder builder) {
            this.storageBundle = builder.storageBundle;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StorageBundles create() {
            return builder().build();
        }

        /**
         * @return storageBundle
         */
        public java.util.List<StorageBundle> getStorageBundle() {
            return this.storageBundle;
        }

        public static final class Builder {
            private java.util.List<StorageBundle> storageBundle; 

            private Builder() {
            } 

            private Builder(StorageBundles model) {
                this.storageBundle = model.storageBundle;
            } 

            /**
             * StorageBundle.
             */
            public Builder storageBundle(java.util.List<StorageBundle> storageBundle) {
                this.storageBundle = storageBundle;
                return this;
            }

            public StorageBundles build() {
                return new StorageBundles(this);
            } 

        } 

    }
}
