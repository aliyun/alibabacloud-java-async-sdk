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
 * {@link ListMvRecommendationsByProjectResponseBody} extends {@link TeaModel}
 *
 * <p>ListMvRecommendationsByProjectResponseBody</p>
 */
public class ListMvRecommendationsByProjectResponseBody extends TeaModel {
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

    private ListMvRecommendationsByProjectResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListMvRecommendationsByProjectResponseBody create() {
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

        private Builder(ListMvRecommendationsByProjectResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The recommendation list and pagination information for the specified project.</p>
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
         * <p>The unique ID of the API request. You can provide this ID to troubleshoot API call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListMvRecommendationsByProjectResponseBody build() {
            return new ListMvRecommendationsByProjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListMvRecommendationsByProjectResponseBody} extends {@link TeaModel}
     *
     * <p>ListMvRecommendationsByProjectResponseBody</p>
     */
    public static class MvRecommendationList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("abstractInfo")
        private String abstractInfo;

        @com.aliyun.core.annotation.NameInMap("calculations")
        private Long calculations;

        @com.aliyun.core.annotation.NameInMap("complexity")
        private Double complexity;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("isCreated")
        private Boolean isCreated;

        @com.aliyun.core.annotation.NameInMap("level")
        private Integer level;

        @com.aliyun.core.annotation.NameInMap("projectLocated")
        private String projectLocated;

        @com.aliyun.core.annotation.NameInMap("projects")
        private java.util.List<String> projects;

        @com.aliyun.core.annotation.NameInMap("query")
        private String query;

        @com.aliyun.core.annotation.NameInMap("recommendDate")
        private String recommendDate;

        @com.aliyun.core.annotation.NameInMap("scanSize")
        private Long scanSize;

        @com.aliyun.core.annotation.NameInMap("score")
        private Long score;

        @com.aliyun.core.annotation.NameInMap("tables")
        private java.util.List<String> tables;

        @com.aliyun.core.annotation.NameInMap("tenantId")
        private String tenantId;

        @com.aliyun.core.annotation.NameInMap("types")
        private java.util.List<String> types;

        @com.aliyun.core.annotation.NameInMap("usedInstanceCount")
        private Long usedInstanceCount;

        private MvRecommendationList(Builder builder) {
            this.abstractInfo = builder.abstractInfo;
            this.calculations = builder.calculations;
            this.complexity = builder.complexity;
            this.id = builder.id;
            this.isCreated = builder.isCreated;
            this.level = builder.level;
            this.projectLocated = builder.projectLocated;
            this.projects = builder.projects;
            this.query = builder.query;
            this.recommendDate = builder.recommendDate;
            this.scanSize = builder.scanSize;
            this.score = builder.score;
            this.tables = builder.tables;
            this.tenantId = builder.tenantId;
            this.types = builder.types;
            this.usedInstanceCount = builder.usedInstanceCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MvRecommendationList create() {
            return builder().build();
        }

        /**
         * @return abstractInfo
         */
        public String getAbstractInfo() {
            return this.abstractInfo;
        }

        /**
         * @return calculations
         */
        public Long getCalculations() {
            return this.calculations;
        }

        /**
         * @return complexity
         */
        public Double getComplexity() {
            return this.complexity;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return isCreated
         */
        public Boolean getIsCreated() {
            return this.isCreated;
        }

        /**
         * @return level
         */
        public Integer getLevel() {
            return this.level;
        }

        /**
         * @return projectLocated
         */
        public String getProjectLocated() {
            return this.projectLocated;
        }

        /**
         * @return projects
         */
        public java.util.List<String> getProjects() {
            return this.projects;
        }

        /**
         * @return query
         */
        public String getQuery() {
            return this.query;
        }

        /**
         * @return recommendDate
         */
        public String getRecommendDate() {
            return this.recommendDate;
        }

        /**
         * @return scanSize
         */
        public Long getScanSize() {
            return this.scanSize;
        }

        /**
         * @return score
         */
        public Long getScore() {
            return this.score;
        }

        /**
         * @return tables
         */
        public java.util.List<String> getTables() {
            return this.tables;
        }

        /**
         * @return tenantId
         */
        public String getTenantId() {
            return this.tenantId;
        }

        /**
         * @return types
         */
        public java.util.List<String> getTypes() {
            return this.types;
        }

        /**
         * @return usedInstanceCount
         */
        public Long getUsedInstanceCount() {
            return this.usedInstanceCount;
        }

        public static final class Builder {
            private String abstractInfo; 
            private Long calculations; 
            private Double complexity; 
            private String id; 
            private Boolean isCreated; 
            private Integer level; 
            private String projectLocated; 
            private java.util.List<String> projects; 
            private String query; 
            private String recommendDate; 
            private Long scanSize; 
            private Long score; 
            private java.util.List<String> tables; 
            private String tenantId; 
            private java.util.List<String> types; 
            private Long usedInstanceCount; 

            private Builder() {
            } 

            private Builder(MvRecommendationList model) {
                this.abstractInfo = model.abstractInfo;
                this.calculations = model.calculations;
                this.complexity = model.complexity;
                this.id = model.id;
                this.isCreated = model.isCreated;
                this.level = model.level;
                this.projectLocated = model.projectLocated;
                this.projects = model.projects;
                this.query = model.query;
                this.recommendDate = model.recommendDate;
                this.scanSize = model.scanSize;
                this.score = model.score;
                this.tables = model.tables;
                this.tenantId = model.tenantId;
                this.types = model.types;
                this.usedInstanceCount = model.usedInstanceCount;
            } 

            /**
             * <p>The summary of the recommended query.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarize sales by sales date</p>
             */
            public Builder abstractInfo(String abstractInfo) {
                this.abstractInfo = abstractInfo;
                return this;
            }

            /**
             * <p>The estimated computing resources required to create the materialized view. This value is calculated by multiplying the scan size by the complexity.</p>
             * 
             * <strong>example:</strong>
             * <p>1610612736</p>
             */
            public Builder calculations(Long calculations) {
                this.calculations = calculations;
                return this;
            }

            /**
             * <p>The computational complexity coefficient of the recommended query.</p>
             * 
             * <strong>example:</strong>
             * <p>1.5</p>
             */
            public Builder complexity(Double complexity) {
                this.complexity = complexity;
                return this;
            }

            /**
             * <p>The ID of the materialized view recommendation. You can obtain the ID from the recommendation list.</p>
             * 
             * <strong>example:</strong>
             * <p>a7b1d9e0f43c25a8</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Indicates whether the materialized view corresponding to the recommendation has been created. This parameter is returned only when a creation record exists.</p>
             */
            public Builder isCreated(Boolean isCreated) {
                this.isCreated = isCreated;
                return this;
            }

            /**
             * <p>The recommendation level. You can use this level for sorting.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder level(Integer level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The project where the created materialized view resides. This parameter is returned only when a creation record exists.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder projectLocated(String projectLocated) {
                this.projectLocated = projectLocated;
                return this;
            }

            /**
             * <p>The list of projects involved in the recommendation.</p>
             */
            public Builder projects(java.util.List<String> projects) {
                this.projects = projects;
                return this;
            }

            /**
             * <p>The query statement recommended for creating the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT sales_date, SUM(amount) AS amount FROM sales GROUP BY sales_date</p>
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            /**
             * <p>The date of the recommendation analysis. The format is yyyyMMdd.</p>
             * 
             * <strong>example:</strong>
             * <p>20261120</p>
             */
            public Builder recommendDate(String recommendDate) {
                this.recommendDate = recommendDate;
                return this;
            }

            /**
             * <p>The estimated amount of data to be scanned when the recommended materialized view is created. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1073741824</p>
             */
            public Builder scanSize(Long scanSize) {
                this.scanSize = scanSize;
                return this;
            }

            /**
             * <p>The recommendation score. You can use this score for sorting.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder score(Long score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The list of source tables involved in the recommended query.</p>
             */
            public Builder tables(java.util.List<String> tables) {
                this.tables = tables;
                return this;
            }

            /**
             * <p>The ID of the MaxCompute tenant to which the recommendation belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder tenantId(String tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The list of operation types included in the recommended query.</p>
             */
            public Builder types(java.util.List<String> types) {
                this.types = types;
                return this;
            }

            /**
             * <p>The estimated number of job instances that can benefit from the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder usedInstanceCount(Long usedInstanceCount) {
                this.usedInstanceCount = usedInstanceCount;
                return this;
            }

            public MvRecommendationList build() {
                return new MvRecommendationList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListMvRecommendationsByProjectResponseBody} extends {@link TeaModel}
     *
     * <p>ListMvRecommendationsByProjectResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mvRecommendationList")
        private java.util.List<MvRecommendationList> mvRecommendationList;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.mvRecommendationList = builder.mvRecommendationList;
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
         * @return mvRecommendationList
         */
        public java.util.List<MvRecommendationList> getMvRecommendationList() {
            return this.mvRecommendationList;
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
            private java.util.List<MvRecommendationList> mvRecommendationList; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.mvRecommendationList = model.mvRecommendationList;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The materialized view recommendations that meet the query conditions.</p>
             */
            public Builder mvRecommendationList(java.util.List<MvRecommendationList> mvRecommendationList) {
                this.mvRecommendationList = mvRecommendationList;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of records that meet the query conditions.</p>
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
