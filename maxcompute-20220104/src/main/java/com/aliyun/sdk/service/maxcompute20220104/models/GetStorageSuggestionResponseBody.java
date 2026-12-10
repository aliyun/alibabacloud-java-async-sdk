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
 * {@link GetStorageSuggestionResponseBody} extends {@link TeaModel}
 *
 * <p>GetStorageSuggestionResponseBody</p>
 */
public class GetStorageSuggestionResponseBody extends TeaModel {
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

    private GetStorageSuggestionResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStorageSuggestionResponseBody create() {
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

        private Builder(GetStorageSuggestionResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The project-level tiered storage suggestions and pagination information.</p>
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
         * <p>The unique identifier of the API request. Provide this identifier when troubleshooting API calls.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetStorageSuggestionResponseBody build() {
            return new GetStorageSuggestionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetStorageSuggestionResponseBody} extends {@link TeaModel}
     *
     * <p>GetStorageSuggestionResponseBody</p>
     */
    public static class StorageSuggestionInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        @Deprecated
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("lastAccessTime")
        @Deprecated
        private Long lastAccessTime;

        @com.aliyun.core.annotation.NameInMap("partition")
        @Deprecated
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
        @Deprecated
        private String schema;

        @com.aliyun.core.annotation.NameInMap("size")
        @Deprecated
        private Double size;

        @com.aliyun.core.annotation.NameInMap("suggestedPrice")
        private Double suggestedPrice;

        @com.aliyun.core.annotation.NameInMap("suggestedType")
        @Deprecated
        private String suggestedType;

        @com.aliyun.core.annotation.NameInMap("table")
        @Deprecated
        private String table;

        @com.aliyun.core.annotation.NameInMap("type")
        @Deprecated
        private String type;

        @com.aliyun.core.annotation.NameInMap("unit")
        @Deprecated
        private String unit;

        private StorageSuggestionInfoList(Builder builder) {
            this.createTime = builder.createTime;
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
            private String type; 
            private String unit; 

            private Builder() {
            } 

            private Builder(StorageSuggestionInfoList model) {
                this.createTime = model.createTime;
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
                this.type = model.type;
                this.unit = model.unit;
            } 

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder lastAccessTime(Long lastAccessTime) {
                this.lastAccessTime = lastAccessTime;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder partition(String partition) {
                this.partition = partition;
                return this;
            }

            /**
             * <p>The current storage cost. The currency is specified by priceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder price(Double price) {
                this.price = price;
                return this;
            }

            /**
             * <p>The currency of the cost. RMB indicates Chinese yuan, and DOLLAR indicates US dollars.</p>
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
             * <p>The estimated storage cost saved after the suggestion is applied. The currency is specified by priceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>35</p>
             */
            public Builder savedPrice(Double savedPrice) {
                this.savedPrice = savedPrice;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder schema(String schema) {
                this.schema = schema;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder size(Double size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The estimated storage cost after the suggested plan is applied. The currency is specified by priceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>65</p>
             */
            public Builder suggestedPrice(Double suggestedPrice) {
                this.suggestedPrice = suggestedPrice;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder suggestedType(String suggestedType) {
                this.suggestedType = suggestedType;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder table(String table) {
                this.table = table;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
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
     * {@link GetStorageSuggestionResponseBody} extends {@link TeaModel}
     *
     * <p>GetStorageSuggestionResponseBody</p>
     */
    public static class Data extends TeaModel {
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
            private String date; 
            private Long pageNumber; 
            private Long pageSize; 
            private java.util.List<StorageSuggestionInfoList> storageSuggestionInfoList; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.date = model.date;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.storageSuggestionInfoList = model.storageSuggestionInfoList;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The date corresponding to the statistical data, in the yyyyMMdd format.</p>
             * 
             * <strong>example:</strong>
             * <p>20260101</p>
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
             * <p>The list of suggestions aggregated by project. Each record corresponds to a project.</p>
             */
            public Builder storageSuggestionInfoList(java.util.List<StorageSuggestionInfoList> storageSuggestionInfoList) {
                this.storageSuggestionInfoList = storageSuggestionInfoList;
                return this;
            }

            /**
             * <p>The total number of records that meet the filter conditions.</p>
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
