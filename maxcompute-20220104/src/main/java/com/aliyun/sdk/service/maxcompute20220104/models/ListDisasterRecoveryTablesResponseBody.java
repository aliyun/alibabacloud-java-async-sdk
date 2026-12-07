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
 * {@link ListDisasterRecoveryTablesResponseBody} extends {@link TeaModel}
 *
 * <p>ListDisasterRecoveryTablesResponseBody</p>
 */
public class ListDisasterRecoveryTablesResponseBody extends TeaModel {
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

    private ListDisasterRecoveryTablesResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDisasterRecoveryTablesResponseBody create() {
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

        private Builder(ListDisasterRecoveryTablesResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The query results of zone-disaster recovery tables in the project.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This parameter is empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>NO_PERMISSION</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message. This parameter is empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Access denied.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code in the response body. This parameter is empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListDisasterRecoveryTablesResponseBody build() {
            return new ListDisasterRecoveryTablesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDisasterRecoveryTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDisasterRecoveryTablesResponseBody</p>
     */
    public static class DisasterRecoveriesTables extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("azStatus")
        private java.util.Map<String, Float> azStatus;

        @com.aliyun.core.annotation.NameInMap("dataSize")
        private Long dataSize;

        @com.aliyun.core.annotation.NameInMap("id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("isPartitioned")
        private Boolean isPartitioned;

        @com.aliyun.core.annotation.NameInMap("lastModifiedTime")
        private Long lastModifiedTime;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("schemaName")
        private String schemaName;

        @com.aliyun.core.annotation.NameInMap("tableName")
        private String tableName;

        private DisasterRecoveriesTables(Builder builder) {
            this.azStatus = builder.azStatus;
            this.dataSize = builder.dataSize;
            this.id = builder.id;
            this.isPartitioned = builder.isPartitioned;
            this.lastModifiedTime = builder.lastModifiedTime;
            this.projectName = builder.projectName;
            this.region = builder.region;
            this.schemaName = builder.schemaName;
            this.tableName = builder.tableName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DisasterRecoveriesTables create() {
            return builder().build();
        }

        /**
         * @return azStatus
         */
        public java.util.Map<String, Float> getAzStatus() {
            return this.azStatus;
        }

        /**
         * @return dataSize
         */
        public Long getDataSize() {
            return this.dataSize;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return isPartitioned
         */
        public Boolean getIsPartitioned() {
            return this.isPartitioned;
        }

        /**
         * @return lastModifiedTime
         */
        public Long getLastModifiedTime() {
            return this.lastModifiedTime;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return schemaName
         */
        public String getSchemaName() {
            return this.schemaName;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        public static final class Builder {
            private java.util.Map<String, Float> azStatus; 
            private Long dataSize; 
            private Long id; 
            private Boolean isPartitioned; 
            private Long lastModifiedTime; 
            private String projectName; 
            private String region; 
            private String schemaName; 
            private String tableName; 

            private Builder() {
            } 

            private Builder(DisasterRecoveriesTables model) {
                this.azStatus = model.azStatus;
                this.dataSize = model.dataSize;
                this.id = model.id;
                this.isPartitioned = model.isPartitioned;
                this.lastModifiedTime = model.lastModifiedTime;
                this.projectName = model.projectName;
                this.region = model.region;
                this.schemaName = model.schemaName;
                this.tableName = model.tableName;
            } 

            /**
             * <p>The key is the zone ID, and the value is the disaster recovery coverage percentage of the table. For partitioned tables, this value is calculated based on the proportion of partitions included in the statistics that meet the disaster recovery storage conditions. For non-partitioned tables, the value is 0 or 100. The same percentage is returned for the same table across all configured zones.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cn-hangzhou-h&quot;:75.0,&quot;cn-hangzhou-i&quot;:75.0}</p>
             */
            public Builder azStatus(java.util.Map<String, Float> azStatus) {
                this.azStatus = azStatus;
                return this;
            }

            /**
             * <p>The logical data size of the table, in bytes. For partitioned tables, this value is the sum of the data sizes of the partitions included in the statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder dataSize(Long dataSize) {
                this.dataSize = dataSize;
                return this;
            }

            /**
             * <p>This field is not returned by the current API operation.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Specifies whether the table is a partitioned table.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPartitioned(Boolean isPartitioned) {
                this.isPartitioned = isPartitioned;
                return this;
            }

            /**
             * <p>The last modification time, represented as a UNIX timestamp in milliseconds. For partitioned tables, this value is the most recent modification time among the partitions included in the statistics. If the time is missing, 0 is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>1735689600000</p>
             */
            public Builder lastModifiedTime(Long lastModifiedTime) {
                this.lastModifiedTime = lastModifiedTime;
                return this;
            }

            /**
             * <p>The name of the project to which the table belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>demo_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>This field is not returned by the current API operation.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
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
             * <p>The name of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>sales_detail</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            public DisasterRecoveriesTables build() {
                return new DisasterRecoveriesTables(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDisasterRecoveryTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDisasterRecoveryTablesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("disasterRecoveriesTables")
        private java.util.List<DisasterRecoveriesTables> disasterRecoveriesTables;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.disasterRecoveriesTables = builder.disasterRecoveriesTables;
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
         * @return disasterRecoveriesTables
         */
        public java.util.List<DisasterRecoveriesTables> getDisasterRecoveriesTables() {
            return this.disasterRecoveriesTables;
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
            private java.util.List<DisasterRecoveriesTables> disasterRecoveriesTables; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.disasterRecoveriesTables = model.disasterRecoveriesTables;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of tables on the current page. If no records exist on the current page, the list is [] and the pagination fields are omitted in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder disasterRecoveriesTables(java.util.List<DisasterRecoveriesTables> disasterRecoveriesTables) {
                this.disasterRecoveriesTables = disasterRecoveriesTables;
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
             * <p>The actual page size.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of tables that meet the filtering conditions.</p>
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
