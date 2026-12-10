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
 * {@link ListMaterializedViewsResponseBody} extends {@link TeaModel}
 *
 * <p>ListMaterializedViewsResponseBody</p>
 */
public class ListMaterializedViewsResponseBody extends TeaModel {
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

    private ListMaterializedViewsResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListMaterializedViewsResponseBody create() {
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

        private Builder(ListMaterializedViewsResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of materialized views and pagination information.</p>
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

        public ListMaterializedViewsResponseBody build() {
            return new ListMaterializedViewsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListMaterializedViewsResponseBody} extends {@link TeaModel}
     *
     * <p>ListMaterializedViewsResponseBody</p>
     */
    public static class RefreshHistory extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endTime")
        @Deprecated
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("instId")
        @Deprecated
        private String instId;

        @com.aliyun.core.annotation.NameInMap("startTime")
        @Deprecated
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("status")
        @Deprecated
        private String status;

        private RefreshHistory(Builder builder) {
            this.endTime = builder.endTime;
            this.instId = builder.instId;
            this.startTime = builder.startTime;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RefreshHistory create() {
            return builder().build();
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return instId
         */
        public String getInstId() {
            return this.instId;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Long endTime; 
            private String instId; 
            private Long startTime; 
            private String status; 

            private Builder() {
            } 

            private Builder(RefreshHistory model) {
                this.endTime = model.endTime;
                this.instId = model.instId;
                this.startTime = model.startTime;
                this.status = model.status;
            } 

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder instId(String instId) {
                this.instId = instId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public RefreshHistory build() {
                return new RefreshHistory(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListMaterializedViewsResponseBody} extends {@link TeaModel}
     *
     * <p>ListMaterializedViewsResponseBody</p>
     */
    public static class MaterializedViewList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("enableAutoRefresh")
        @Deprecated
        private Boolean enableAutoRefresh;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("lastRefreshBeginTime")
        @Deprecated
        private Long lastRefreshBeginTime;

        @com.aliyun.core.annotation.NameInMap("lastRefreshEndTime")
        @Deprecated
        private Long lastRefreshEndTime;

        @com.aliyun.core.annotation.NameInMap("lifeCycle")
        @Deprecated
        private String lifeCycle;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("query")
        @Deprecated
        private String query;

        @com.aliyun.core.annotation.NameInMap("refreshCron")
        @Deprecated
        private String refreshCron;

        @com.aliyun.core.annotation.NameInMap("refreshHistory")
        @Deprecated
        private java.util.List<RefreshHistory> refreshHistory;

        @com.aliyun.core.annotation.NameInMap("refreshIntervalMinutes")
        @Deprecated
        private Long refreshIntervalMinutes;

        @com.aliyun.core.annotation.NameInMap("savedCalculation")
        private Long savedCalculation;

        @com.aliyun.core.annotation.NameInMap("savedCalculationLastDay")
        private Long savedCalculationLastDay;

        @com.aliyun.core.annotation.NameInMap("savedCu")
        private Double savedCu;

        @com.aliyun.core.annotation.NameInMap("savedCuLastDay")
        private Double savedCuLastDay;

        @com.aliyun.core.annotation.NameInMap("savedTime")
        private Long savedTime;

        @com.aliyun.core.annotation.NameInMap("savedTimeLastDay")
        private Long savedTimeLastDay;

        @com.aliyun.core.annotation.NameInMap("schema")
        private String schema;

        @com.aliyun.core.annotation.NameInMap("size")
        @Deprecated
        private Long size;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("usedCount")
        private Long usedCount;

        @com.aliyun.core.annotation.NameInMap("usedCountLastDay")
        private Long usedCountLastDay;

        private MaterializedViewList(Builder builder) {
            this.createTime = builder.createTime;
            this.enableAutoRefresh = builder.enableAutoRefresh;
            this.id = builder.id;
            this.lastRefreshBeginTime = builder.lastRefreshBeginTime;
            this.lastRefreshEndTime = builder.lastRefreshEndTime;
            this.lifeCycle = builder.lifeCycle;
            this.name = builder.name;
            this.owner = builder.owner;
            this.project = builder.project;
            this.query = builder.query;
            this.refreshCron = builder.refreshCron;
            this.refreshHistory = builder.refreshHistory;
            this.refreshIntervalMinutes = builder.refreshIntervalMinutes;
            this.savedCalculation = builder.savedCalculation;
            this.savedCalculationLastDay = builder.savedCalculationLastDay;
            this.savedCu = builder.savedCu;
            this.savedCuLastDay = builder.savedCuLastDay;
            this.savedTime = builder.savedTime;
            this.savedTimeLastDay = builder.savedTimeLastDay;
            this.schema = builder.schema;
            this.size = builder.size;
            this.status = builder.status;
            this.usedCount = builder.usedCount;
            this.usedCountLastDay = builder.usedCountLastDay;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MaterializedViewList create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return enableAutoRefresh
         */
        public Boolean getEnableAutoRefresh() {
            return this.enableAutoRefresh;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastRefreshBeginTime
         */
        public Long getLastRefreshBeginTime() {
            return this.lastRefreshBeginTime;
        }

        /**
         * @return lastRefreshEndTime
         */
        public Long getLastRefreshEndTime() {
            return this.lastRefreshEndTime;
        }

        /**
         * @return lifeCycle
         */
        public String getLifeCycle() {
            return this.lifeCycle;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return query
         */
        public String getQuery() {
            return this.query;
        }

        /**
         * @return refreshCron
         */
        public String getRefreshCron() {
            return this.refreshCron;
        }

        /**
         * @return refreshHistory
         */
        public java.util.List<RefreshHistory> getRefreshHistory() {
            return this.refreshHistory;
        }

        /**
         * @return refreshIntervalMinutes
         */
        public Long getRefreshIntervalMinutes() {
            return this.refreshIntervalMinutes;
        }

        /**
         * @return savedCalculation
         */
        public Long getSavedCalculation() {
            return this.savedCalculation;
        }

        /**
         * @return savedCalculationLastDay
         */
        public Long getSavedCalculationLastDay() {
            return this.savedCalculationLastDay;
        }

        /**
         * @return savedCu
         */
        public Double getSavedCu() {
            return this.savedCu;
        }

        /**
         * @return savedCuLastDay
         */
        public Double getSavedCuLastDay() {
            return this.savedCuLastDay;
        }

        /**
         * @return savedTime
         */
        public Long getSavedTime() {
            return this.savedTime;
        }

        /**
         * @return savedTimeLastDay
         */
        public Long getSavedTimeLastDay() {
            return this.savedTimeLastDay;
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
         * @return usedCount
         */
        public Long getUsedCount() {
            return this.usedCount;
        }

        /**
         * @return usedCountLastDay
         */
        public Long getUsedCountLastDay() {
            return this.usedCountLastDay;
        }

        public static final class Builder {
            private Long createTime; 
            private Boolean enableAutoRefresh; 
            private String id; 
            private Long lastRefreshBeginTime; 
            private Long lastRefreshEndTime; 
            private String lifeCycle; 
            private String name; 
            private String owner; 
            private String project; 
            private String query; 
            private String refreshCron; 
            private java.util.List<RefreshHistory> refreshHistory; 
            private Long refreshIntervalMinutes; 
            private Long savedCalculation; 
            private Long savedCalculationLastDay; 
            private Double savedCu; 
            private Double savedCuLastDay; 
            private Long savedTime; 
            private Long savedTimeLastDay; 
            private String schema; 
            private Long size; 
            private String status; 
            private Long usedCount; 
            private Long usedCountLastDay; 

            private Builder() {
            } 

            private Builder(MaterializedViewList model) {
                this.createTime = model.createTime;
                this.enableAutoRefresh = model.enableAutoRefresh;
                this.id = model.id;
                this.lastRefreshBeginTime = model.lastRefreshBeginTime;
                this.lastRefreshEndTime = model.lastRefreshEndTime;
                this.lifeCycle = model.lifeCycle;
                this.name = model.name;
                this.owner = model.owner;
                this.project = model.project;
                this.query = model.query;
                this.refreshCron = model.refreshCron;
                this.refreshHistory = model.refreshHistory;
                this.refreshIntervalMinutes = model.refreshIntervalMinutes;
                this.savedCalculation = model.savedCalculation;
                this.savedCalculationLastDay = model.savedCalculationLastDay;
                this.savedCu = model.savedCu;
                this.savedCuLastDay = model.savedCuLastDay;
                this.savedTime = model.savedTime;
                this.savedTimeLastDay = model.savedTimeLastDay;
                this.schema = model.schema;
                this.size = model.size;
                this.status = model.status;
                this.usedCount = model.usedCount;
                this.usedCountLastDay = model.usedCountLastDay;
            } 

            /**
             * <p>The creation time of the materialized view. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1795132800000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             */
            public Builder enableAutoRefresh(Boolean enableAutoRefresh) {
                this.enableAutoRefresh = enableAutoRefresh;
                return this;
            }

            /**
             * <p>The recommendation ID corresponding to the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>a7b1d9e0f43c25a8</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder lastRefreshBeginTime(Long lastRefreshBeginTime) {
                this.lastRefreshBeginTime = lastRefreshBeginTime;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder lastRefreshEndTime(Long lastRefreshEndTime) {
                this.lastRefreshEndTime = lastRefreshEndTime;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder lifeCycle(String lifeCycle) {
                this.lifeCycle = lifeCycle;
                return this;
            }

            /**
             * <p>The name of the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>mv_sales_daily</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The owner of the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>example_owner</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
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
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder refreshCron(String refreshCron) {
                this.refreshCron = refreshCron;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             */
            public Builder refreshHistory(java.util.List<RefreshHistory> refreshHistory) {
                this.refreshHistory = refreshHistory;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder refreshIntervalMinutes(Long refreshIntervalMinutes) {
                this.refreshIntervalMinutes = refreshIntervalMinutes;
                return this;
            }

            /**
             * <p>The cumulative saved computing volume, which is calculated by multiplying the scanned data volume by the complexity.</p>
             * 
             * <strong>example:</strong>
             * <p>5368709120</p>
             */
            public Builder savedCalculation(Long savedCalculation) {
                this.savedCalculation = savedCalculation;
                return this;
            }

            /**
             * <p>The saved computing volume on the previous statistical day, which is calculated by multiplying the scanned data volume by the complexity.</p>
             * 
             * <strong>example:</strong>
             * <p>1073741824</p>
             */
            public Builder savedCalculationLastDay(Long savedCalculationLastDay) {
                this.savedCalculationLastDay = savedCalculationLastDay;
                return this;
            }

            /**
             * <p>The cumulative saved compute resource usage. Unit: CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>14.5</p>
             */
            public Builder savedCu(Double savedCu) {
                this.savedCu = savedCu;
                return this;
            }

            /**
             * <p>The saved compute resource usage on the previous statistical day. Unit: CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>2.8</p>
             */
            public Builder savedCuLastDay(Double savedCuLastDay) {
                this.savedCuLastDay = savedCuLastDay;
                return this;
            }

            /**
             * <p>The cumulative saved computing duration of jobs. Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>4800</p>
             */
            public Builder savedTime(Long savedTime) {
                this.savedTime = savedTime;
                return this;
            }

            /**
             * <p>The saved computing duration of jobs on the previous statistical day. Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>900</p>
             */
            public Builder savedTimeLastDay(Long savedTimeLastDay) {
                this.savedTimeLastDay = savedTimeLastDay;
                return this;
            }

            /**
             * <p>The name of the schema to which the materialized view belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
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
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The creation status. Valid values: CREATED (created), CREATING (being created), NOT_CREATE (not created), and UNKNOWN (unknown).</p>
             * 
             * <strong>example:</strong>
             * <p>CREATED</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The cumulative number of times the materialized view has been used by jobs.</p>
             * 
             * <strong>example:</strong>
             * <p>36</p>
             */
            public Builder usedCount(Long usedCount) {
                this.usedCount = usedCount;
                return this;
            }

            /**
             * <p>The number of times the materialized view was used by jobs on the previous statistical day.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder usedCountLastDay(Long usedCountLastDay) {
                this.usedCountLastDay = usedCountLastDay;
                return this;
            }

            public MaterializedViewList build() {
                return new MaterializedViewList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListMaterializedViewsResponseBody} extends {@link TeaModel}
     *
     * <p>ListMaterializedViewsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("materializedViewList")
        private java.util.List<MaterializedViewList> materializedViewList;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.materializedViewList = builder.materializedViewList;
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
         * @return materializedViewList
         */
        public java.util.List<MaterializedViewList> getMaterializedViewList() {
            return this.materializedViewList;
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
            private java.util.List<MaterializedViewList> materializedViewList; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.materializedViewList = model.materializedViewList;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The materialized views that meet the query conditions and their benefits.</p>
             */
            public Builder materializedViewList(java.util.List<MaterializedViewList> materializedViewList) {
                this.materializedViewList = materializedViewList;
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
             * <p>The total number of records that meet the conditions.</p>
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
