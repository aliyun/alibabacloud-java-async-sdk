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
 * {@link ListAutoClusterSuggestionByProjectResponseBody} extends {@link TeaModel}
 *
 * <p>ListAutoClusterSuggestionByProjectResponseBody</p>
 */
public class ListAutoClusterSuggestionByProjectResponseBody extends TeaModel {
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

    private ListAutoClusterSuggestionByProjectResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAutoClusterSuggestionByProjectResponseBody create() {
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

        private Builder(ListAutoClusterSuggestionByProjectResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The auto-clustering recommendations for the project.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned if the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidArgument</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned if the request fails.</p>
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
         * <p>The ID of the request. You can use the ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAutoClusterSuggestionByProjectResponseBody build() {
            return new ListAutoClusterSuggestionByProjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAutoClusterSuggestionByProjectResponseBody} extends {@link TeaModel}
     *
     * <p>ListAutoClusterSuggestionByProjectResponseBody</p>
     */
    public static class AutoClusterList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("benefitJobCount")
        @Deprecated
        private Integer benefitJobCount;

        @com.aliyun.core.annotation.NameInMap("bucketNum")
        private Long bucketNum;

        @com.aliyun.core.annotation.NameInMap("clusterKey")
        private java.util.List<String> clusterKey;

        @com.aliyun.core.annotation.NameInMap("clusterType")
        private String clusterType;

        @com.aliyun.core.annotation.NameInMap("date")
        private String date;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("savedCu")
        @Deprecated
        private Double savedCu;

        @com.aliyun.core.annotation.NameInMap("savedShuffle")
        private Double savedShuffle;

        @com.aliyun.core.annotation.NameInMap("savedTime")
        @Deprecated
        private Double savedTime;

        @com.aliyun.core.annotation.NameInMap("schema")
        private String schema;

        @com.aliyun.core.annotation.NameInMap("score")
        private Integer score;

        @com.aliyun.core.annotation.NameInMap("sortKey")
        private java.util.List<String> sortKey;

        @com.aliyun.core.annotation.NameInMap("table")
        private String table;

        private AutoClusterList(Builder builder) {
            this.benefitJobCount = builder.benefitJobCount;
            this.bucketNum = builder.bucketNum;
            this.clusterKey = builder.clusterKey;
            this.clusterType = builder.clusterType;
            this.date = builder.date;
            this.project = builder.project;
            this.savedCu = builder.savedCu;
            this.savedShuffle = builder.savedShuffle;
            this.savedTime = builder.savedTime;
            this.schema = builder.schema;
            this.score = builder.score;
            this.sortKey = builder.sortKey;
            this.table = builder.table;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AutoClusterList create() {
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
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return savedCu
         */
        public Double getSavedCu() {
            return this.savedCu;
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
         * @return score
         */
        public Integer getScore() {
            return this.score;
        }

        /**
         * @return sortKey
         */
        public java.util.List<String> getSortKey() {
            return this.sortKey;
        }

        /**
         * @return table
         */
        public String getTable() {
            return this.table;
        }

        public static final class Builder {
            private Integer benefitJobCount; 
            private Long bucketNum; 
            private java.util.List<String> clusterKey; 
            private String clusterType; 
            private String date; 
            private String project; 
            private Double savedCu; 
            private Double savedShuffle; 
            private Double savedTime; 
            private String schema; 
            private Integer score; 
            private java.util.List<String> sortKey; 
            private String table; 

            private Builder() {
            } 

            private Builder(AutoClusterList model) {
                this.benefitJobCount = model.benefitJobCount;
                this.bucketNum = model.bucketNum;
                this.clusterKey = model.clusterKey;
                this.clusterType = model.clusterType;
                this.date = model.date;
                this.project = model.project;
                this.savedCu = model.savedCu;
                this.savedShuffle = model.savedShuffle;
                this.savedTime = model.savedTime;
                this.schema = model.schema;
                this.score = model.score;
                this.sortKey = model.sortKey;
                this.table = model.table;
            } 

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>24</p>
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
             */
            public Builder clusterKey(java.util.List<String> clusterKey) {
                this.clusterKey = clusterKey;
                return this;
            }

            /**
             * <p>The recommended clustering type. A value of hash indicates hash clustering.</p>
             * 
             * <strong>example:</strong>
             * <p>hash</p>
             */
            public Builder clusterType(String clusterType) {
                this.clusterType = clusterType;
                return this;
            }

            /**
             * <p>The observation interval used to generate the recommendation. The returned value starts with the number of observation days.</p>
             * 
             * <strong>example:</strong>
             * <p>14 days in 20261001 - 20261014</p>
             */
            public Builder date(String date) {
                this.date = date;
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
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>8.5</p>
             */
            public Builder savedCu(Double savedCu) {
                this.savedCu = savedCu;
                return this;
            }

            /**
             * <p>The estimated net savings in shuffle data volume, in GB. This value is calculated by subtracting the increase on the write side from the savings on the read side.</p>
             * 
             * <strong>example:</strong>
             * <p>9.75</p>
             */
            public Builder savedShuffle(Double savedShuffle) {
                this.savedShuffle = savedShuffle;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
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
             * <p>The recommendation score. The base score is 5. Points are deducted based on related jobs and observation data. A higher score indicates a higher priority for review.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder score(Integer score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The list of sort column names in the cluster.</p>
             */
            public Builder sortKey(java.util.List<String> sortKey) {
                this.sortKey = sortKey;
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

            public AutoClusterList build() {
                return new AutoClusterList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAutoClusterSuggestionByProjectResponseBody} extends {@link TeaModel}
     *
     * <p>ListAutoClusterSuggestionByProjectResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("autoClusterList")
        private java.util.List<AutoClusterList> autoClusterList;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.autoClusterList = builder.autoClusterList;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return autoClusterList
         */
        public java.util.List<AutoClusterList> getAutoClusterList() {
            return this.autoClusterList;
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
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<AutoClusterList> autoClusterList; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.autoClusterList = model.autoClusterList;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of auto-clustering records on the current page.</p>
             */
            public Builder autoClusterList(java.util.List<AutoClusterList> autoClusterList) {
                this.autoClusterList = autoClusterList;
                return this;
            }

            /**
             * <p>The page number. Pages start from page 1. Default value: 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of entries per page. Default value: 10.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of records that match the current query conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>32</p>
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
