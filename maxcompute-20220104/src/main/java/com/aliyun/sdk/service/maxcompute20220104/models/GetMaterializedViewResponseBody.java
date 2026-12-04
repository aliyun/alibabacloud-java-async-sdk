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
 * {@link GetMaterializedViewResponseBody} extends {@link TeaModel}
 *
 * <p>GetMaterializedViewResponseBody</p>
 */
public class GetMaterializedViewResponseBody extends TeaModel {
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

    private GetMaterializedViewResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMaterializedViewResponseBody create() {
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

        private Builder(GetMaterializedViewResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details and benefits of the materialized view.</p>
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

        public GetMaterializedViewResponseBody build() {
            return new GetMaterializedViewResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMaterializedViewResponseBody} extends {@link TeaModel}
     *
     * <p>GetMaterializedViewResponseBody</p>
     */
    public static class RefreshHistory extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("instId")
        private String instId;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("status")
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
             * <p>The end time of the refresh, represented as a Unix timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1795132800</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The instance ID of the refresh job.</p>
             * 
             * <strong>example:</strong>
             * <p>20261120000000000g1a2b3c4</p>
             */
            public Builder instId(String instId) {
                this.instId = instId;
                return this;
            }

            /**
             * <p>The start time of the refresh, represented as a Unix timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1795132800</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The execution status of the refresh job.</p>
             * 
             * <strong>example:</strong>
             * <p>Success</p>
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
     * {@link GetMaterializedViewResponseBody} extends {@link TeaModel}
     *
     * <p>GetMaterializedViewResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("enableAutoRefresh")
        private Boolean enableAutoRefresh;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("isPartitioned")
        private Boolean isPartitioned;

        @com.aliyun.core.annotation.NameInMap("lastDDLTime")
        private Long lastDDLTime;

        @com.aliyun.core.annotation.NameInMap("lastModifyTime")
        private Long lastModifyTime;

        @com.aliyun.core.annotation.NameInMap("lastRefreshBeginTime")
        private Long lastRefreshBeginTime;

        @com.aliyun.core.annotation.NameInMap("lastRefreshEndTime")
        private Long lastRefreshEndTime;

        @com.aliyun.core.annotation.NameInMap("lifeCycle")
        private String lifeCycle;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("query")
        private String query;

        @com.aliyun.core.annotation.NameInMap("refreshCron")
        private String refreshCron;

        @com.aliyun.core.annotation.NameInMap("refreshHistory")
        private java.util.List<RefreshHistory> refreshHistory;

        @com.aliyun.core.annotation.NameInMap("refreshIntervalMinutes")
        private Long refreshIntervalMinutes;

        @com.aliyun.core.annotation.NameInMap("rowCount")
        private Long rowCount;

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
        private Long size;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("usedCount")
        private Long usedCount;

        @com.aliyun.core.annotation.NameInMap("usedCountLastDay")
        private Long usedCountLastDay;

        private Data(Builder builder) {
            this.createTime = builder.createTime;
            this.enableAutoRefresh = builder.enableAutoRefresh;
            this.id = builder.id;
            this.isPartitioned = builder.isPartitioned;
            this.lastDDLTime = builder.lastDDLTime;
            this.lastModifyTime = builder.lastModifyTime;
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
            this.rowCount = builder.rowCount;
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

        public static Data create() {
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
         * @return isPartitioned
         */
        public Boolean getIsPartitioned() {
            return this.isPartitioned;
        }

        /**
         * @return lastDDLTime
         */
        public Long getLastDDLTime() {
            return this.lastDDLTime;
        }

        /**
         * @return lastModifyTime
         */
        public Long getLastModifyTime() {
            return this.lastModifyTime;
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
         * @return rowCount
         */
        public Long getRowCount() {
            return this.rowCount;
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
            private Boolean isPartitioned; 
            private Long lastDDLTime; 
            private Long lastModifyTime; 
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
            private Long rowCount; 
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

            private Builder(Data model) {
                this.createTime = model.createTime;
                this.enableAutoRefresh = model.enableAutoRefresh;
                this.id = model.id;
                this.isPartitioned = model.isPartitioned;
                this.lastDDLTime = model.lastDDLTime;
                this.lastModifyTime = model.lastModifyTime;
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
                this.rowCount = model.rowCount;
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
             * <p>The creation time of the materialized view, represented as a Unix timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1795132800000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>Indicates whether automatic refresh is enabled.</p>
             */
            public Builder enableAutoRefresh(Boolean enableAutoRefresh) {
                this.enableAutoRefresh = enableAutoRefresh;
                return this;
            }

            /**
             * <p>The recommendation identifier corresponding to the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>a7b1d9e0f43c25a8</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Indicates whether the materialized view is a partitioned table.</p>
             */
            public Builder isPartitioned(Boolean isPartitioned) {
                this.isPartitioned = isPartitioned;
                return this;
            }

            /**
             * <p>The most recent modification time of the materialized view table schema, represented as a Unix timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1795132800000</p>
             */
            public Builder lastDDLTime(Long lastDDLTime) {
                this.lastDDLTime = lastDDLTime;
                return this;
            }

            /**
             * <p>The most recent modification time of the materialized view data, represented as a Unix timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1795132800000</p>
             */
            public Builder lastModifyTime(Long lastModifyTime) {
                this.lastModifyTime = lastModifyTime;
                return this;
            }

            /**
             * <p>The start time of the most recent refresh, represented as a Unix timestamp in seconds. The value is 0 if no refresh record exists.</p>
             * 
             * <strong>example:</strong>
             * <p>1795132800</p>
             */
            public Builder lastRefreshBeginTime(Long lastRefreshBeginTime) {
                this.lastRefreshBeginTime = lastRefreshBeginTime;
                return this;
            }

            /**
             * <p>The end time of the most recent refresh, represented as a Unix timestamp in seconds. The value is 0 if no refresh record exists.</p>
             * 
             * <strong>example:</strong>
             * <p>1795132800</p>
             */
            public Builder lastRefreshEndTime(Long lastRefreshEndTime) {
                this.lastRefreshEndTime = lastRefreshEndTime;
                return this;
            }

            /**
             * <p>The lifecycle of the materialized view, in days.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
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
             * <p>The query statement in the definition of the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT sales_date, SUM(amount) AS amount FROM sales GROUP BY sales_date</p>
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            /**
             * <p>The cron expression for automatic refresh.</p>
             * 
             * <strong>example:</strong>
             * <p>0 0 * * * ?</p>
             */
            public Builder refreshCron(String refreshCron) {
                this.refreshCron = refreshCron;
                return this;
            }

            /**
             * <p>The refresh history of the materialized view.</p>
             */
            public Builder refreshHistory(java.util.List<RefreshHistory> refreshHistory) {
                this.refreshHistory = refreshHistory;
                return this;
            }

            /**
             * <p>The automatic refresh interval, in minutes.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder refreshIntervalMinutes(Long refreshIntervalMinutes) {
                this.refreshIntervalMinutes = refreshIntervalMinutes;
                return this;
            }

            /**
             * <p>The number of rows recorded in the view. This field is omitted if no statistical result is available.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder rowCount(Long rowCount) {
                this.rowCount = rowCount;
                return this;
            }

            /**
             * <p>The cumulative amount of saved calculations, calculated by multiplying the scan volume by the complexity.</p>
             * 
             * <strong>example:</strong>
             * <p>5368709120</p>
             */
            public Builder savedCalculation(Long savedCalculation) {
                this.savedCalculation = savedCalculation;
                return this;
            }

            /**
             * <p>The amount of saved calculations on the previous statistical day, calculated by multiplying the scan volume by the complexity.</p>
             * 
             * <strong>example:</strong>
             * <p>1073741824</p>
             */
            public Builder savedCalculationLastDay(Long savedCalculationLastDay) {
                this.savedCalculationLastDay = savedCalculationLastDay;
                return this;
            }

            /**
             * <p>The cumulative saved compute resource usage, measured in CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>14.5</p>
             */
            public Builder savedCu(Double savedCu) {
                this.savedCu = savedCu;
                return this;
            }

            /**
             * <p>The saved compute resource usage on the previous statistical day, measured in CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>2.8</p>
             */
            public Builder savedCuLastDay(Double savedCuLastDay) {
                this.savedCuLastDay = savedCuLastDay;
                return this;
            }

            /**
             * <p>The cumulative job computing time saved, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>4800</p>
             */
            public Builder savedTime(Long savedTime) {
                this.savedTime = savedTime;
                return this;
            }

            /**
             * <p>The job computing time saved on the previous statistical day, in seconds.</p>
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
             * <p>The storage space occupied by the materialized view, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The creation status. Valid values: CREATED: Created. CREATING: Creating. NOT_CREATE: Not created. UNKNOWN: Unknown.</p>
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

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
