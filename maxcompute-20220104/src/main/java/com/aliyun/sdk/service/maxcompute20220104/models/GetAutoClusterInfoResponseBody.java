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
 * {@link GetAutoClusterInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetAutoClusterInfoResponseBody</p>
 */
public class GetAutoClusterInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetAutoClusterInfoResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoClusterInfoResponseBody create() {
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
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAutoClusterInfoResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The result of querying the actual benefits of automatic clustering for the table.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidArgument</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the API request. You can provide this identifier when troubleshooting call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAutoClusterInfoResponseBody build() {
            return new GetAutoClusterInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAutoClusterInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetAutoClusterInfoResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("benefitJobCount")
        private Integer benefitJobCount;

        @com.aliyun.core.annotation.NameInMap("bucketNum")
        private Long bucketNum;

        @com.aliyun.core.annotation.NameInMap("clusterKey")
        private java.util.List<String> clusterKey;

        @com.aliyun.core.annotation.NameInMap("clusterType")
        private String clusterType;

        @com.aliyun.core.annotation.NameInMap("date")
        private String date;

        @com.aliyun.core.annotation.NameInMap("increasedWriteCu")
        @Deprecated
        private Double increasedWriteCu;

        @com.aliyun.core.annotation.NameInMap("increasedWriteShuffle")
        @Deprecated
        private Double increasedWriteShuffle;

        @com.aliyun.core.annotation.NameInMap("partition")
        private String partition;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("readInstanceList")
        @Deprecated
        private java.util.List<String> readInstanceList;

        @com.aliyun.core.annotation.NameInMap("savedCu")
        private Double savedCu;

        @com.aliyun.core.annotation.NameInMap("savedReadCu")
        @Deprecated
        private Double savedReadCu;

        @com.aliyun.core.annotation.NameInMap("savedReadShuffle")
        @Deprecated
        private Double savedReadShuffle;

        @com.aliyun.core.annotation.NameInMap("savedShuffle")
        private Double savedShuffle;

        @com.aliyun.core.annotation.NameInMap("savedTime")
        @Deprecated
        private Double savedTime;

        @com.aliyun.core.annotation.NameInMap("schema")
        private String schema;

        @com.aliyun.core.annotation.NameInMap("sortKey")
        private java.util.List<String> sortKey;

        @com.aliyun.core.annotation.NameInMap("suggestBucketNum")
        @Deprecated
        private Long suggestBucketNum;

        @com.aliyun.core.annotation.NameInMap("suggestClusterKey")
        @Deprecated
        private java.util.List<String> suggestClusterKey;

        @com.aliyun.core.annotation.NameInMap("suggestClusterType")
        @Deprecated
        private String suggestClusterType;

        @com.aliyun.core.annotation.NameInMap("suggestSortKey")
        @Deprecated
        private java.util.List<String> suggestSortKey;

        @com.aliyun.core.annotation.NameInMap("table")
        private String table;

        @com.aliyun.core.annotation.NameInMap("writeInstanceList")
        @Deprecated
        private java.util.List<String> writeInstanceList;

        private Data(Builder builder) {
            this.benefitJobCount = builder.benefitJobCount;
            this.bucketNum = builder.bucketNum;
            this.clusterKey = builder.clusterKey;
            this.clusterType = builder.clusterType;
            this.date = builder.date;
            this.increasedWriteCu = builder.increasedWriteCu;
            this.increasedWriteShuffle = builder.increasedWriteShuffle;
            this.partition = builder.partition;
            this.project = builder.project;
            this.readInstanceList = builder.readInstanceList;
            this.savedCu = builder.savedCu;
            this.savedReadCu = builder.savedReadCu;
            this.savedReadShuffle = builder.savedReadShuffle;
            this.savedShuffle = builder.savedShuffle;
            this.savedTime = builder.savedTime;
            this.schema = builder.schema;
            this.sortKey = builder.sortKey;
            this.suggestBucketNum = builder.suggestBucketNum;
            this.suggestClusterKey = builder.suggestClusterKey;
            this.suggestClusterType = builder.suggestClusterType;
            this.suggestSortKey = builder.suggestSortKey;
            this.table = builder.table;
            this.writeInstanceList = builder.writeInstanceList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return benefitJobCount
         */
        public Integer getBenefitJobCount() {
            return this.benefitJobCount;
        }

        /**
         * @return bucketNum
         */
        public Long getBucketNum() {
            return this.bucketNum;
        }

        /**
         * @return clusterKey
         */
        public java.util.List<String> getClusterKey() {
            return this.clusterKey;
        }

        /**
         * @return clusterType
         */
        public String getClusterType() {
            return this.clusterType;
        }

        /**
         * @return date
         */
        public String getDate() {
            return this.date;
        }

        /**
         * @return increasedWriteCu
         */
        public Double getIncreasedWriteCu() {
            return this.increasedWriteCu;
        }

        /**
         * @return increasedWriteShuffle
         */
        public Double getIncreasedWriteShuffle() {
            return this.increasedWriteShuffle;
        }

        /**
         * @return partition
         */
        public String getPartition() {
            return this.partition;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return readInstanceList
         */
        public java.util.List<String> getReadInstanceList() {
            return this.readInstanceList;
        }

        /**
         * @return savedCu
         */
        public Double getSavedCu() {
            return this.savedCu;
        }

        /**
         * @return savedReadCu
         */
        public Double getSavedReadCu() {
            return this.savedReadCu;
        }

        /**
         * @return savedReadShuffle
         */
        public Double getSavedReadShuffle() {
            return this.savedReadShuffle;
        }

        /**
         * @return savedShuffle
         */
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        /**
         * @return savedTime
         */
        public Double getSavedTime() {
            return this.savedTime;
        }

        /**
         * @return schema
         */
        public String getSchema() {
            return this.schema;
        }

        /**
         * @return sortKey
         */
        public java.util.List<String> getSortKey() {
            return this.sortKey;
        }

        /**
         * @return suggestBucketNum
         */
        public Long getSuggestBucketNum() {
            return this.suggestBucketNum;
        }

        /**
         * @return suggestClusterKey
         */
        public java.util.List<String> getSuggestClusterKey() {
            return this.suggestClusterKey;
        }

        /**
         * @return suggestClusterType
         */
        public String getSuggestClusterType() {
            return this.suggestClusterType;
        }

        /**
         * @return suggestSortKey
         */
        public java.util.List<String> getSuggestSortKey() {
            return this.suggestSortKey;
        }

        /**
         * @return table
         */
        public String getTable() {
            return this.table;
        }

        /**
         * @return writeInstanceList
         */
        public java.util.List<String> getWriteInstanceList() {
            return this.writeInstanceList;
        }

        public static final class Builder {
            private Integer benefitJobCount; 
            private Long bucketNum; 
            private java.util.List<String> clusterKey; 
            private String clusterType; 
            private String date; 
            private Double increasedWriteCu; 
            private Double increasedWriteShuffle; 
            private String partition; 
            private String project; 
            private java.util.List<String> readInstanceList; 
            private Double savedCu; 
            private Double savedReadCu; 
            private Double savedReadShuffle; 
            private Double savedShuffle; 
            private Double savedTime; 
            private String schema; 
            private java.util.List<String> sortKey; 
            private Long suggestBucketNum; 
            private java.util.List<String> suggestClusterKey; 
            private String suggestClusterType; 
            private java.util.List<String> suggestSortKey; 
            private String table; 
            private java.util.List<String> writeInstanceList; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.benefitJobCount = model.benefitJobCount;
                this.bucketNum = model.bucketNum;
                this.clusterKey = model.clusterKey;
                this.clusterType = model.clusterType;
                this.date = model.date;
                this.increasedWriteCu = model.increasedWriteCu;
                this.increasedWriteShuffle = model.increasedWriteShuffle;
                this.partition = model.partition;
                this.project = model.project;
                this.readInstanceList = model.readInstanceList;
                this.savedCu = model.savedCu;
                this.savedReadCu = model.savedReadCu;
                this.savedReadShuffle = model.savedReadShuffle;
                this.savedShuffle = model.savedShuffle;
                this.savedTime = model.savedTime;
                this.schema = model.schema;
                this.sortKey = model.sortKey;
                this.suggestBucketNum = model.suggestBucketNum;
                this.suggestClusterKey = model.suggestClusterKey;
                this.suggestClusterType = model.suggestClusterType;
                this.suggestSortKey = model.suggestSortKey;
                this.table = model.table;
                this.writeInstanceList = model.writeInstanceList;
            } 

            /**
             * <p>The number of jobs that benefited from automatic clustering in the benefit statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder benefitJobCount(Integer benefitJobCount) {
                this.benefitJobCount = benefitJobCount;
                return this;
            }

            /**
             * <p>The number of buckets in the cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>32</p>
             */
            public Builder bucketNum(Long bucketNum) {
                this.bucketNum = bucketNum;
                return this;
            }

            /**
             * <p>The list of cluster key column names.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;customer_id&quot;]</p>
             */
            public Builder clusterKey(java.util.List<String> clusterKey) {
                this.clusterKey = clusterKey;
                return this;
            }

            /**
             * <p>The clustering type. For example, hash indicates hash clustering.</p>
             * 
             * <strong>example:</strong>
             * <p>hash</p>
             */
            public Builder clusterType(String clusterType) {
                this.clusterType = clusterType;
                return this;
            }

            /**
             * <p>The date when the clustering configuration of the table was last adjusted, in the yyyyMMdd format.</p>
             * 
             * <strong>example:</strong>
             * <p>20251123</p>
             */
            public Builder date(String date) {
                this.date = date;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>2.5</p>
             */
            public Builder increasedWriteCu(Double increasedWriteCu) {
                this.increasedWriteCu = increasedWriteCu;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>4.5</p>
             */
            public Builder increasedWriteShuffle(Double increasedWriteShuffle) {
                this.increasedWriteShuffle = increasedWriteShuffle;
                return this;
            }

            /**
             * <p>The name of the partition column.</p>
             * 
             * <strong>example:</strong>
             * <p>ds</p>
             */
            public Builder partition(String partition) {
                this.partition = partition;
                return this;
            }

            /**
             * <p>The name of the MaxCompute project.</p>
             * 
             * <strong>example:</strong>
             * <p>analytics_prod</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it.</p>
             */
            public Builder readInstanceList(java.util.List<String> readInstanceList) {
                this.readInstanceList = readInstanceList;
                return this;
            }

            /**
             * <p>The amount of computing resources saved by automatic clustering, in CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>12.5</p>
             */
            public Builder savedCu(Double savedCu) {
                this.savedCu = savedCu;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>12.5</p>
             */
            public Builder savedReadCu(Double savedReadCu) {
                this.savedReadCu = savedReadCu;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>35.5</p>
             */
            public Builder savedReadShuffle(Double savedReadShuffle) {
                this.savedReadShuffle = savedReadShuffle;
                return this;
            }

            /**
             * <p>The volume of shuffle data saved by automatic clustering, in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>9.75</p>
             */
            public Builder savedShuffle(Double savedShuffle) {
                this.savedShuffle = savedShuffle;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>15.5</p>
             */
            public Builder savedTime(Double savedTime) {
                this.savedTime = savedTime;
                return this;
            }

            /**
             * <p>The name of the schema to which the table belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>sales</p>
             */
            public Builder schema(String schema) {
                this.schema = schema;
                return this;
            }

            /**
             * <p>The list of sort key column names within the cluster.</p>
             */
            public Builder sortKey(java.util.List<String> sortKey) {
                this.sortKey = sortKey;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>64</p>
             */
            public Builder suggestBucketNum(Long suggestBucketNum) {
                this.suggestBucketNum = suggestBucketNum;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it.</p>
             */
            public Builder suggestClusterKey(java.util.List<String> suggestClusterKey) {
                this.suggestClusterKey = suggestClusterKey;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>hash</p>
             */
            public Builder suggestClusterType(String suggestClusterType) {
                this.suggestClusterType = suggestClusterType;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it.</p>
             */
            public Builder suggestSortKey(java.util.List<String> suggestSortKey) {
                this.suggestSortKey = suggestSortKey;
                return this;
            }

            /**
             * <p>The name of the MaxCompute table.</p>
             * 
             * <strong>example:</strong>
             * <p>order_detail</p>
             */
            public Builder table(String table) {
                this.table = table;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it.</p>
             */
            public Builder writeInstanceList(java.util.List<String> writeInstanceList) {
                this.writeInstanceList = writeInstanceList;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
