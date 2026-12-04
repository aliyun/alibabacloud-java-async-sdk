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
 * {@link ListAutoMvByProjectResponseBody} extends {@link TeaModel}
 *
 * <p>ListAutoMvByProjectResponseBody</p>
 */
public class ListAutoMvByProjectResponseBody extends TeaModel {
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

    private ListAutoMvByProjectResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAutoMvByProjectResponseBody create() {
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

        private Builder(ListAutoMvByProjectResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of automatic materialized view benefits and the pagination information.</p>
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
         * <p>The unique identifier of the API request. Provide this identifier when troubleshooting call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAutoMvByProjectResponseBody build() {
            return new ListAutoMvByProjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAutoMvByProjectResponseBody} extends {@link TeaModel}
     *
     * <p>ListAutoMvByProjectResponseBody</p>
     */
    public static class AutoMvInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("costStorage")
        private Double costStorage;

        @com.aliyun.core.annotation.NameInMap("costStorageUnit")
        private String costStorageUnit;

        @com.aliyun.core.annotation.NameInMap("count")
        private Long count;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("mv")
        private String mv;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("savedCalculation")
        private Double savedCalculation;

        @com.aliyun.core.annotation.NameInMap("savedCalculationUnit")
        private String savedCalculationUnit;

        @com.aliyun.core.annotation.NameInMap("savedCu")
        private Double savedCu;

        @com.aliyun.core.annotation.NameInMap("savedTime")
        private Double savedTime;

        @com.aliyun.core.annotation.NameInMap("schema")
        private String schema;

        private AutoMvInfoList(Builder builder) {
            this.costStorage = builder.costStorage;
            this.costStorageUnit = builder.costStorageUnit;
            this.count = builder.count;
            this.createTime = builder.createTime;
            this.mv = builder.mv;
            this.project = builder.project;
            this.savedCalculation = builder.savedCalculation;
            this.savedCalculationUnit = builder.savedCalculationUnit;
            this.savedCu = builder.savedCu;
            this.savedTime = builder.savedTime;
            this.schema = builder.schema;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AutoMvInfoList create() {
            return builder().build();
        }

        /**
         * @return costStorage
         */
        public Double getCostStorage() {
            return this.costStorage;
        }

        /**
         * @return costStorageUnit
         */
        public String getCostStorageUnit() {
            return this.costStorageUnit;
        }

        /**
         * @return count
         */
        public Long getCount() {
            return this.count;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return mv
         */
        public String getMv() {
            return this.mv;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return savedCalculation
         */
        public Double getSavedCalculation() {
            return this.savedCalculation;
        }

        /**
         * @return savedCalculationUnit
         */
        public String getSavedCalculationUnit() {
            return this.savedCalculationUnit;
        }

        /**
         * @return savedCu
         */
        public Double getSavedCu() {
            return this.savedCu;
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

        public static final class Builder {
            private Double costStorage; 
            private String costStorageUnit; 
            private Long count; 
            private Long createTime; 
            private String mv; 
            private String project; 
            private Double savedCalculation; 
            private String savedCalculationUnit; 
            private Double savedCu; 
            private Double savedTime; 
            private String schema; 

            private Builder() {
            } 

            private Builder(AutoMvInfoList model) {
                this.costStorage = model.costStorage;
                this.costStorageUnit = model.costStorageUnit;
                this.count = model.count;
                this.createTime = model.createTime;
                this.mv = model.mv;
                this.project = model.project;
                this.savedCalculation = model.savedCalculation;
                this.savedCalculationUnit = model.savedCalculationUnit;
                this.savedCu = model.savedCu;
                this.savedTime = model.savedTime;
                this.schema = model.schema;
            } 

            /**
             * <p>The amount of storage occupied by the view. The unit is specified by costStorageUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder costStorage(Double costStorage) {
                this.costStorage = costStorage;
                return this;
            }

            /**
             * <p>The unit of the storage occupied by the view.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder costStorageUnit(String costStorageUnit) {
                this.costStorageUnit = costStorageUnit;
                return this;
            }

            /**
             * <p>The number of times the automatic materialized view is used to accelerate jobs.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder count(Long count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The time when the view was created. The value is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1764547200</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The name of the automatic materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>mv_sales_daily</p>
             */
            public Builder mv(String mv) {
                this.mv = mv;
                return this;
            }

            /**
             * <p>The name of the MaxCompute project.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The amount of computation data saved. The unit is specified by savedCalculationUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>180</p>
             */
            public Builder savedCalculation(Double savedCalculation) {
                this.savedCalculation = savedCalculation;
                return this;
            }

            /**
             * <p>The unit of the saved computation data.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder savedCalculationUnit(String savedCalculationUnit) {
                this.savedCalculationUnit = savedCalculationUnit;
                return this;
            }

            /**
             * <p>The amount of compute resources saved by using the automatic materialized view. Unit: CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>23.5</p>
             */
            public Builder savedCu(Double savedCu) {
                this.savedCu = savedCu;
                return this;
            }

            /**
             * <p>The job computation time saved. Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>4800</p>
             */
            public Builder savedTime(Double savedTime) {
                this.savedTime = savedTime;
                return this;
            }

            /**
             * <p>The name of the schema to which the view belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder schema(String schema) {
                this.schema = schema;
                return this;
            }

            public AutoMvInfoList build() {
                return new AutoMvInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAutoMvByProjectResponseBody} extends {@link TeaModel}
     *
     * <p>ListAutoMvByProjectResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("autoMvInfoList")
        private java.util.List<AutoMvInfoList> autoMvInfoList;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.autoMvInfoList = builder.autoMvInfoList;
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
         * @return autoMvInfoList
         */
        public java.util.List<AutoMvInfoList> getAutoMvInfoList() {
            return this.autoMvInfoList;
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
            private java.util.List<AutoMvInfoList> autoMvInfoList; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.autoMvInfoList = model.autoMvInfoList;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The benefit records of automatic materialized views that meet the query conditions.</p>
             */
            public Builder autoMvInfoList(java.util.List<AutoMvInfoList> autoMvInfoList) {
                this.autoMvInfoList = autoMvInfoList;
                return this;
            }

            /**
             * <p>The page number of the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of entries per page in the current query.</p>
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
