// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListTablePartitionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListTablePartitionsResponseBody</p>
 */
public class ListTablePartitionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListTablePartitionsResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTablePartitionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListTablePartitionsResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The table partitions and pagination information for the current page.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request. You can use this ID to query request logs and troubleshoot exceptions.</p>
         * 
         * <strong>example:</strong>
         * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListTablePartitionsResponseBody build() {
            return new ListTablePartitionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListTablePartitionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListTablePartitionsResponseBody</p>
     */
    public static class Partitions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("creationTime")
        private Long creationTime;

        @com.aliyun.core.annotation.NameInMap("lastAccessTime")
        private Long lastAccessTime;

        @com.aliyun.core.annotation.NameInMap("lastDDLTime")
        private Long lastDDLTime;

        @com.aliyun.core.annotation.NameInMap("lastModifiedTime")
        private Long lastModifiedTime;

        @com.aliyun.core.annotation.NameInMap("partitionSpec")
        private String partitionSpec;

        @com.aliyun.core.annotation.NameInMap("physicalSize")
        private Long physicalSize;

        @com.aliyun.core.annotation.NameInMap("size")
        private Long size;

        private Partitions(Builder builder) {
            this.creationTime = builder.creationTime;
            this.lastAccessTime = builder.lastAccessTime;
            this.lastDDLTime = builder.lastDDLTime;
            this.lastModifiedTime = builder.lastModifiedTime;
            this.partitionSpec = builder.partitionSpec;
            this.physicalSize = builder.physicalSize;
            this.size = builder.size;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Partitions create() {
            return builder().build();
        }

        /**
         * @return creationTime
         */
        public Long getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return lastAccessTime
         */
        public Long getLastAccessTime() {
            return this.lastAccessTime;
        }

        /**
         * @return lastDDLTime
         */
        public Long getLastDDLTime() {
            return this.lastDDLTime;
        }

        /**
         * @return lastModifiedTime
         */
        public Long getLastModifiedTime() {
            return this.lastModifiedTime;
        }

        /**
         * @return partitionSpec
         */
        public String getPartitionSpec() {
            return this.partitionSpec;
        }

        /**
         * @return physicalSize
         */
        public Long getPhysicalSize() {
            return this.physicalSize;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        public static final class Builder {
            private Long creationTime; 
            private Long lastAccessTime; 
            private Long lastDDLTime; 
            private Long lastModifiedTime; 
            private String partitionSpec; 
            private Long physicalSize; 
            private Long size; 

            private Builder() {
            } 

            private Builder(Partitions model) {
                this.creationTime = model.creationTime;
                this.lastAccessTime = model.lastAccessTime;
                this.lastDDLTime = model.lastDDLTime;
                this.lastModifiedTime = model.lastModifiedTime;
                this.partitionSpec = model.partitionSpec;
                this.physicalSize = model.physicalSize;
                this.size = model.size;
            } 

            /**
             * <p>The creation time of the partition. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1793520000000</p>
             */
            public Builder creationTime(Long creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The last access time of the partition data. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1793520000000</p>
             */
            public Builder lastAccessTime(Long lastAccessTime) {
                this.lastAccessTime = lastAccessTime;
                return this;
            }

            /**
             * <p>The last modification time of the partition metadata. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1793520000000</p>
             */
            public Builder lastDDLTime(Long lastDDLTime) {
                this.lastDDLTime = lastDDLTime;
                return this;
            }

            /**
             * <p>The last modification time of the partition data. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1793520000000</p>
             */
            public Builder lastModifiedTime(Long lastModifiedTime) {
                this.lastModifiedTime = lastModifiedTime;
                return this;
            }

            /**
             * <p>The partition specification.</p>
             * 
             * <strong>example:</strong>
             * <p>ds=20261101</p>
             */
            public Builder partitionSpec(String partitionSpec) {
                this.partitionSpec = partitionSpec;
                return this;
            }

            /**
             * <p>The physical storage size of the partition, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder physicalSize(Long physicalSize) {
                this.physicalSize = physicalSize;
                return this;
            }

            /**
             * <p>The logical data size of the partition, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            public Partitions build() {
                return new Partitions(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTablePartitionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListTablePartitionsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("marker")
        private String marker;

        @com.aliyun.core.annotation.NameInMap("maxItem")
        private Integer maxItem;

        @com.aliyun.core.annotation.NameInMap("partitions")
        private java.util.List<Partitions> partitions;

        private Data(Builder builder) {
            this.marker = builder.marker;
            this.maxItem = builder.maxItem;
            this.partitions = builder.partitions;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return marker
         */
        public String getMarker() {
            return this.marker;
        }

        /**
         * @return maxItem
         */
        public Integer getMaxItem() {
            return this.maxItem;
        }

        /**
         * @return partitions
         */
        public java.util.List<Partitions> getPartitions() {
            return this.partitions;
        }

        public static final class Builder {
            private String marker; 
            private Integer maxItem; 
            private java.util.List<Partitions> partitions; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.marker = model.marker;
                this.maxItem = model.maxItem;
                this.partitions = model.partitions;
            } 

            /**
             * <p>The pagination cursor for the next page. An empty value indicates that there are no more pages for the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>example_next_marker</p>
             */
            public Builder marker(String marker) {
                this.marker = marker;
                return this;
            }

            /**
             * <p>The number of entries returned on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxItem(Integer maxItem) {
                this.maxItem = maxItem;
                return this;
            }

            /**
             * <p>The list of partitions on the current page.</p>
             */
            public Builder partitions(java.util.List<Partitions> partitions) {
                this.partitions = partitions;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
