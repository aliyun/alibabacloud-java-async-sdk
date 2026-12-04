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
 * {@link GetStorageSuggestionEstimateInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetStorageSuggestionEstimateInfoResponseBody</p>
 */
public class GetStorageSuggestionEstimateInfoResponseBody extends TeaModel {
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

    private GetStorageSuggestionEstimateInfoResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStorageSuggestionEstimateInfoResponseBody create() {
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

        private Builder(GetStorageSuggestionEstimateInfoResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The estimation results for tables and partitions. If the calculation is in progress, the comment field is returned.</p>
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

        public GetStorageSuggestionEstimateInfoResponseBody build() {
            return new GetStorageSuggestionEstimateInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetStorageSuggestionEstimateInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetStorageSuggestionEstimateInfoResponseBody</p>
     */
    public static class StorageSuggestionInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("inputAmountCostPrice")
        private Double inputAmountCostPrice;

        @com.aliyun.core.annotation.NameInMap("inputAmountPrice")
        private Double inputAmountPrice;

        @com.aliyun.core.annotation.NameInMap("inputAmountSuggestedPrice")
        private Double inputAmountSuggestedPrice;

        @com.aliyun.core.annotation.NameInMap("lastAccessTime")
        private Long lastAccessTime;

        @com.aliyun.core.annotation.NameInMap("partition")
        private String partition;

        @com.aliyun.core.annotation.NameInMap("price")
        private Double price;

        @com.aliyun.core.annotation.NameInMap("priceUnit")
        private String priceUnit;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("savedPrice")
        private Double savedPrice;

        @com.aliyun.core.annotation.NameInMap("schema")
        private String schema;

        @com.aliyun.core.annotation.NameInMap("size")
        private Double size;

        @com.aliyun.core.annotation.NameInMap("suggestedPrice")
        private Double suggestedPrice;

        @com.aliyun.core.annotation.NameInMap("suggestedType")
        private String suggestedType;

        @com.aliyun.core.annotation.NameInMap("table")
        private String table;

        @com.aliyun.core.annotation.NameInMap("totalFrequency")
        private Long totalFrequency;

        @com.aliyun.core.annotation.NameInMap("totalInputAmount")
        private Double totalInputAmount;

        @com.aliyun.core.annotation.NameInMap("totalInputAmountUnit")
        private String totalInputAmountUnit;

        @com.aliyun.core.annotation.NameInMap("totalSavedPrice")
        private Double totalSavedPrice;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("unit")
        private String unit;

        private StorageSuggestionInfoList(Builder builder) {
            this.createTime = builder.createTime;
            this.inputAmountCostPrice = builder.inputAmountCostPrice;
            this.inputAmountPrice = builder.inputAmountPrice;
            this.inputAmountSuggestedPrice = builder.inputAmountSuggestedPrice;
            this.lastAccessTime = builder.lastAccessTime;
            this.partition = builder.partition;
            this.price = builder.price;
            this.priceUnit = builder.priceUnit;
            this.project = builder.project;
            this.savedPrice = builder.savedPrice;
            this.schema = builder.schema;
            this.size = builder.size;
            this.suggestedPrice = builder.suggestedPrice;
            this.suggestedType = builder.suggestedType;
            this.table = builder.table;
            this.totalFrequency = builder.totalFrequency;
            this.totalInputAmount = builder.totalInputAmount;
            this.totalInputAmountUnit = builder.totalInputAmountUnit;
            this.totalSavedPrice = builder.totalSavedPrice;
            this.type = builder.type;
            this.unit = builder.unit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StorageSuggestionInfoList create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return inputAmountCostPrice
         */
        public Double getInputAmountCostPrice() {
            return this.inputAmountCostPrice;
        }

        /**
         * @return inputAmountPrice
         */
        public Double getInputAmountPrice() {
            return this.inputAmountPrice;
        }

        /**
         * @return inputAmountSuggestedPrice
         */
        public Double getInputAmountSuggestedPrice() {
            return this.inputAmountSuggestedPrice;
        }

        /**
         * @return lastAccessTime
         */
        public Long getLastAccessTime() {
            return this.lastAccessTime;
        }

        /**
         * @return partition
         */
        public String getPartition() {
            return this.partition;
        }

        /**
         * @return price
         */
        public Double getPrice() {
            return this.price;
        }

        /**
         * @return priceUnit
         */
        public String getPriceUnit() {
            return this.priceUnit;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return savedPrice
         */
        public Double getSavedPrice() {
            return this.savedPrice;
        }

        /**
         * @return schema
         */
        public String getSchema() {
            return this.schema;
        }

        /**
         * @return size
         */
        public Double getSize() {
            return this.size;
        }

        /**
         * @return suggestedPrice
         */
        public Double getSuggestedPrice() {
            return this.suggestedPrice;
        }

        /**
         * @return suggestedType
         */
        public String getSuggestedType() {
            return this.suggestedType;
        }

        /**
         * @return table
         */
        public String getTable() {
            return this.table;
        }

        /**
         * @return totalFrequency
         */
        public Long getTotalFrequency() {
            return this.totalFrequency;
        }

        /**
         * @return totalInputAmount
         */
        public Double getTotalInputAmount() {
            return this.totalInputAmount;
        }

        /**
         * @return totalInputAmountUnit
         */
        public String getTotalInputAmountUnit() {
            return this.totalInputAmountUnit;
        }

        /**
         * @return totalSavedPrice
         */
        public Double getTotalSavedPrice() {
            return this.totalSavedPrice;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return unit
         */
        public String getUnit() {
            return this.unit;
        }

        public static final class Builder {
            private Long createTime; 
            private Double inputAmountCostPrice; 
            private Double inputAmountPrice; 
            private Double inputAmountSuggestedPrice; 
            private Long lastAccessTime; 
            private String partition; 
            private Double price; 
            private String priceUnit; 
            private String project; 
            private Double savedPrice; 
            private String schema; 
            private Double size; 
            private Double suggestedPrice; 
            private String suggestedType; 
            private String table; 
            private Long totalFrequency; 
            private Double totalInputAmount; 
            private String totalInputAmountUnit; 
            private Double totalSavedPrice; 
            private String type; 
            private String unit; 

            private Builder() {
            } 

            private Builder(StorageSuggestionInfoList model) {
                this.createTime = model.createTime;
                this.inputAmountCostPrice = model.inputAmountCostPrice;
                this.inputAmountPrice = model.inputAmountPrice;
                this.inputAmountSuggestedPrice = model.inputAmountSuggestedPrice;
                this.lastAccessTime = model.lastAccessTime;
                this.partition = model.partition;
                this.price = model.price;
                this.priceUnit = model.priceUnit;
                this.project = model.project;
                this.savedPrice = model.savedPrice;
                this.schema = model.schema;
                this.size = model.size;
                this.suggestedPrice = model.suggestedPrice;
                this.suggestedType = model.suggestedType;
                this.table = model.table;
                this.totalFrequency = model.totalFrequency;
                this.totalInputAmount = model.totalInputAmount;
                this.totalInputAmountUnit = model.totalInputAmountUnit;
                this.totalSavedPrice = model.totalSavedPrice;
                this.type = model.type;
                this.unit = model.unit;
            } 

            /**
             * <p>The creation time of the table or partition, represented as a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1764547200</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The difference in access cost caused by the plan change. The currency is specified by the priceUnit field.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder inputAmountCostPrice(Double inputAmountCostPrice) {
                this.inputAmountCostPrice = inputAmountCostPrice;
                return this;
            }

            /**
             * <p>The access cost under the current plan. The currency is specified by the priceUnit field.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder inputAmountPrice(Double inputAmountPrice) {
                this.inputAmountPrice = inputAmountPrice;
                return this;
            }

            /**
             * <p>The estimated access cost after the storage type is changed. The currency is specified by the priceUnit field.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder inputAmountSuggestedPrice(Double inputAmountSuggestedPrice) {
                this.inputAmountSuggestedPrice = inputAmountSuggestedPrice;
                return this;
            }

            /**
             * <p>The most recent recorded access time, represented as a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225600</p>
             */
            public Builder lastAccessTime(Long lastAccessTime) {
                this.lastAccessTime = lastAccessTime;
                return this;
            }

            /**
             * <p>The partition expression. This field may not be returned for table-level records.</p>
             * 
             * <strong>example:</strong>
             * <p>ds=20260101</p>
             */
            public Builder partition(String partition) {
                this.partition = partition;
                return this;
            }

            /**
             * <p>The current storage cost. The currency is specified by the priceUnit field.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder price(Double price) {
                this.price = price;
                return this;
            }

            /**
             * <p>The currency of the cost. RMB indicates Chinese yuan, and DOLLAR indicates US dollar.</p>
             * 
             * <strong>example:</strong>
             * <p>RMB</p>
             */
            public Builder priceUnit(String priceUnit) {
                this.priceUnit = priceUnit;
                return this;
            }

            /**
             * <p>The name of the MaxCompute project to which the table belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The estimated storage cost savings after the recommendation is applied. The currency is specified by the priceUnit field.</p>
             * 
             * <strong>example:</strong>
             * <p>35</p>
             */
            public Builder savedPrice(Double savedPrice) {
                this.savedPrice = savedPrice;
                return this;
            }

            /**
             * <p>The name of the schema to which the table belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder schema(String schema) {
                this.schema = schema;
                return this;
            }

            /**
             * <p>The current storage volume. The unit is specified by the unit field.</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder size(Double size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The estimated storage cost after the recommended plan is applied. The currency is specified by the priceUnit field.</p>
             * 
             * <strong>example:</strong>
             * <p>65</p>
             */
            public Builder suggestedPrice(Double suggestedPrice) {
                this.suggestedPrice = suggestedPrice;
                return this;
            }

            /**
             * <p>The recommended storage type. The valid values are the same as those of the type field.</p>
             * 
             * <strong>example:</strong>
             * <p>lowFreqStorage</p>
             */
            public Builder suggestedType(String suggestedType) {
                this.suggestedType = suggestedType;
                return this;
            }

            /**
             * <p>The table name.</p>
             * 
             * <strong>example:</strong>
             * <p>sales_detail</p>
             */
            public Builder table(String table) {
                this.table = table;
                return this;
            }

            /**
             * <p>The number of accesses within the statistical window.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder totalFrequency(Long totalFrequency) {
                this.totalFrequency = totalFrequency;
                return this;
            }

            /**
             * <p>The volume of accessed data within the statistical window. The unit is specified by the totalInputAmountUnit field.</p>
             * 
             * <strong>example:</strong>
             * <p>24</p>
             */
            public Builder totalInputAmount(Double totalInputAmount) {
                this.totalInputAmount = totalInputAmount;
                return this;
            }

            /**
             * <p>The unit of the accessed data volume.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder totalInputAmountUnit(String totalInputAmountUnit) {
                this.totalInputAmountUnit = totalInputAmountUnit;
                return this;
            }

            /**
             * <p>The estimated total cost savings after accounting for changes in both storage and access costs. The currency is specified by the priceUnit field.</p>
             * 
             * <strong>example:</strong>
             * <p>31</p>
             */
            public Builder totalSavedPrice(Double totalSavedPrice) {
                this.totalSavedPrice = totalSavedPrice;
                return this;
            }

            /**
             * <p>The current storage type. Valid values: standardStorage (standard storage), lowFreqStorage (infrequent access storage), and longTermStorage (long-term storage).</p>
             * 
             * <strong>example:</strong>
             * <p>standardStorage</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The unit of the current storage volume.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            public StorageSuggestionInfoList build() {
                return new StorageSuggestionInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetStorageSuggestionEstimateInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetStorageSuggestionEstimateInfoResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("date")
        private String date;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("storageSuggestionInfoList")
        private java.util.List<StorageSuggestionInfoList> storageSuggestionInfoList;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.comment = builder.comment;
            this.date = builder.date;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.storageSuggestionInfoList = builder.storageSuggestionInfoList;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return date
         */
        public String getDate() {
            return this.date;
        }

        /**
         * @return pageNumber
         */
        public Long getPageNumber() {
            return this.pageNumber;
        }

        /**
         * @return pageSize
         */
        public Long getPageSize() {
            return this.pageSize;
        }

        /**
         * @return storageSuggestionInfoList
         */
        public java.util.List<StorageSuggestionInfoList> getStorageSuggestionInfoList() {
            return this.storageSuggestionInfoList;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private String comment; 
            private String date; 
            private Long pageNumber; 
            private Long pageSize; 
            private java.util.List<StorageSuggestionInfoList> storageSuggestionInfoList; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.comment = model.comment;
                this.date = model.date;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.storageSuggestionInfoList = model.storageSuggestionInfoList;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The prompt returned when the estimation is not yet complete. After receiving this prompt, you can perform a parameter query later with the original parameters.</p>
             * 
             * <strong>example:</strong>
             * <p>Storage cost estimation in progress</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The date to which the estimation results belong, in the yyyyMMdd format.</p>
             * 
             * <strong>example:</strong>
             * <p>20260102</p>
             */
            public Builder date(String date) {
                this.date = date;
                return this;
            }

            /**
             * <p>The actual page number of the current query. Pages start from 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The page size used for the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The list of estimated storage and access costs for tables or partitions.</p>
             */
            public Builder storageSuggestionInfoList(java.util.List<StorageSuggestionInfoList> storageSuggestionInfoList) {
                this.storageSuggestionInfoList = storageSuggestionInfoList;
                return this;
            }

            /**
             * <p>The total number of records that meet the filtering conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
