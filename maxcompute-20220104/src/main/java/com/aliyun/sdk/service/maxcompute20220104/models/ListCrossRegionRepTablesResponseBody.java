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
 * {@link ListCrossRegionRepTablesResponseBody} extends {@link TeaModel}
 *
 * <p>ListCrossRegionRepTablesResponseBody</p>
 */
public class ListCrossRegionRepTablesResponseBody extends TeaModel {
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

    private ListCrossRegionRepTablesResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCrossRegionRepTablesResponseBody create() {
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

        private Builder(ListCrossRegionRepTablesResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The query result, which includes the table replication details on the current page. If matching replication tasks are found, pagination information is also returned.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the request fails. For example, if the page number is less than 1, ILLEGAL_ARGUMENT is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>ILLEGAL_ARGUMENT</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>pageNumber should be bigger than 0</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code of the request. A value of 200 indicates that the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can provide this value for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListCrossRegionRepTablesResponseBody build() {
            return new ListCrossRegionRepTablesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListCrossRegionRepTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListCrossRegionRepTablesResponseBody</p>
     */
    public static class CrossRegionRepTables extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("backupDataVersionTime")
        private String backupDataVersionTime;

        @com.aliyun.core.annotation.NameInMap("consistentPartitionCnt")
        private Integer consistentPartitionCnt;

        @com.aliyun.core.annotation.NameInMap("delay")
        private Long delay;

        @com.aliyun.core.annotation.NameInMap("isConsistent")
        private Boolean isConsistent;

        @com.aliyun.core.annotation.NameInMap("isPartitioned")
        private Boolean isPartitioned;

        @com.aliyun.core.annotation.NameInMap("partitionCnt")
        private Integer partitionCnt;

        @com.aliyun.core.annotation.NameInMap("primaryDataVersionTime")
        private String primaryDataVersionTime;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("schemaName")
        private String schemaName;

        @com.aliyun.core.annotation.NameInMap("tableId")
        private String tableId;

        @com.aliyun.core.annotation.NameInMap("tableName")
        private String tableName;

        private CrossRegionRepTables(Builder builder) {
            this.backupDataVersionTime = builder.backupDataVersionTime;
            this.consistentPartitionCnt = builder.consistentPartitionCnt;
            this.delay = builder.delay;
            this.isConsistent = builder.isConsistent;
            this.isPartitioned = builder.isPartitioned;
            this.partitionCnt = builder.partitionCnt;
            this.primaryDataVersionTime = builder.primaryDataVersionTime;
            this.projectName = builder.projectName;
            this.schemaName = builder.schemaName;
            this.tableId = builder.tableId;
            this.tableName = builder.tableName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CrossRegionRepTables create() {
            return builder().build();
        }

        /**
         * @return backupDataVersionTime
         */
        public String getBackupDataVersionTime() {
            return this.backupDataVersionTime;
        }

        /**
         * @return consistentPartitionCnt
         */
        public Integer getConsistentPartitionCnt() {
            return this.consistentPartitionCnt;
        }

        /**
         * @return delay
         */
        public Long getDelay() {
            return this.delay;
        }

        /**
         * @return isConsistent
         */
        public Boolean getIsConsistent() {
            return this.isConsistent;
        }

        /**
         * @return isPartitioned
         */
        public Boolean getIsPartitioned() {
            return this.isPartitioned;
        }

        /**
         * @return partitionCnt
         */
        public Integer getPartitionCnt() {
            return this.partitionCnt;
        }

        /**
         * @return primaryDataVersionTime
         */
        public String getPrimaryDataVersionTime() {
            return this.primaryDataVersionTime;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return schemaName
         */
        public String getSchemaName() {
            return this.schemaName;
        }

        /**
         * @return tableId
         */
        public String getTableId() {
            return this.tableId;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        public static final class Builder {
            private String backupDataVersionTime; 
            private Integer consistentPartitionCnt; 
            private Long delay; 
            private Boolean isConsistent; 
            private Boolean isPartitioned; 
            private Integer partitionCnt; 
            private String primaryDataVersionTime; 
            private String projectName; 
            private String schemaName; 
            private String tableId; 
            private String tableName; 

            private Builder() {
            } 

            private Builder(CrossRegionRepTables model) {
                this.backupDataVersionTime = model.backupDataVersionTime;
                this.consistentPartitionCnt = model.consistentPartitionCnt;
                this.delay = model.delay;
                this.isConsistent = model.isConsistent;
                this.isPartitioned = model.isPartitioned;
                this.partitionCnt = model.partitionCnt;
                this.primaryDataVersionTime = model.primaryDataVersionTime;
                this.projectName = model.projectName;
                this.schemaName = model.schemaName;
                this.tableId = model.tableId;
                this.tableName = model.tableName;
            } 

            /**
             * <p>The data version time in the backup region. For partitioned tables with partition statistics, the backup version time of the same partition mentioned above is used. The format is yyyy-MM-dd HH:mm:ss, and the time zone is UTC+8.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-03 16:19:30</p>
             */
            public Builder backupDataVersionTime(String backupDataVersionTime) {
                this.backupDataVersionTime = backupDataVersionTime;
                return this;
            }

            /**
             * <p>The number of partitions with identical primary and secondary data versions among the partitions involved in the statistics. This field applies to partitioned tables.</p>
             * 
             * <strong>example:</strong>
             * <p>11</p>
             */
            public Builder consistentPartitionCnt(Integer consistentPartitionCnt) {
                this.consistentPartitionCnt = consistentPartitionCnt;
                return this;
            }

            /**
             * <p>The difference between the data version time in the primary region and the corresponding backup version time, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>30000</p>
             */
            public Builder delay(Long delay) {
                this.delay = delay;
                return this;
            }

            /**
             * <p>Indicates whether the primary and secondary data versions are consistent. For non-partitioned tables, the primary and secondary versions of the table are compared. For partitioned tables, true is returned only when partition statistics are obtained and all partitions involved in the statistics are consistent.</p>
             */
            public Builder isConsistent(Boolean isConsistent) {
                this.isConsistent = isConsistent;
                return this;
            }

            /**
             * <p>Indicates whether the table is a partitioned table. Valid values:</p>
             * <ul>
             * <li>true: The table is a partitioned table.</li>
             * <li>false: The table is a non-partitioned table.</li>
             * </ul>
             */
            public Builder isPartitioned(Boolean isPartitioned) {
                this.isPartitioned = isPartitioned;
                return this;
            }

            /**
             * <p>The number of partitions involved in consistency statistics. Only partitions whose data versions can be read on both the primary and secondary sides are counted. This field applies to partitioned tables.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder partitionCnt(Integer partitionCnt) {
                this.partitionCnt = partitionCnt;
                return this;
            }

            /**
             * <p>The data version time in the primary region. For partitioned tables with partition statistics, the latest primary region version time among the partitions involved in the statistics is used. The format is yyyy-MM-dd HH:mm:ss, and the time zone is UTC+8.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-03 16:20:00</p>
             */
            public Builder primaryDataVersionTime(String primaryDataVersionTime) {
                this.primaryDataVersionTime = primaryDataVersionTime;
                return this;
            }

            /**
             * <p>The name of the MaxCompute project that serves as the replication source.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The name of the schema to which the table belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder schemaName(String schemaName) {
                this.schemaName = schemaName;
                return this;
            }

            /**
             * <p>The table ID. This field is not returned in the current API implementation.</p>
             * 
             * <strong>example:</strong>
             * <p>tableId-xxx</p>
             */
            public Builder tableId(String tableId) {
                this.tableId = tableId;
                return this;
            }

            /**
             * <p>The name of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>sales_detail</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            public CrossRegionRepTables build() {
                return new CrossRegionRepTables(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCrossRegionRepTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListCrossRegionRepTablesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("crossRegionRepTables")
        private java.util.List<CrossRegionRepTables> crossRegionRepTables;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.crossRegionRepTables = builder.crossRegionRepTables;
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
         * @return crossRegionRepTables
         */
        public java.util.List<CrossRegionRepTables> getCrossRegionRepTables() {
            return this.crossRegionRepTables;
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
            private java.util.List<CrossRegionRepTables> crossRegionRepTables; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.crossRegionRepTables = model.crossRegionRepTables;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of table replication details on the current page. If no matching replication tasks are found or no matching tables exist on the current page, an empty list is returned.</p>
             */
            public Builder crossRegionRepTables(java.util.List<CrossRegionRepTables> crossRegionRepTables) {
                this.crossRegionRepTables = crossRegionRepTables;
                return this;
            }

            /**
             * <p>The page number used for the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The actual maximum number of entries per page used for the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of internal tables that match the query conditions. Only tables that have a cluster storage path are counted.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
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
