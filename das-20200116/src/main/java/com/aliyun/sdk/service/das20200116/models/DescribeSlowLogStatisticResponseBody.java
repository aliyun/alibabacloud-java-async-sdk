// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.das20200116.models;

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
 * {@link DescribeSlowLogStatisticResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSlowLogStatisticResponseBody</p>
 */
public class DescribeSlowLogStatisticResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private String success;

    private DescribeSlowLogStatisticResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSlowLogStatisticResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public String getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private String success; 

        private Builder() {
        } 

        private Builder(DescribeSlowLogStatisticResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned slow query log statistics.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The message returned for the request.</p>
         * <blockquote>
         * <p>If the request is successful, <strong>Successful</strong> is returned. If the request fails, an error message such as an error code is returned.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>52D540CF-C517-1F57-BB42-9035F96******</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The request is successful.</li>
         * <li><strong>false</strong>: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(String success) {
            this.success = success;
            return this;
        }

        public DescribeSlowLogStatisticResponseBody build() {
            return new DescribeSlowLogStatisticResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSlowLogStatisticResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogStatisticResponseBody</p>
     */
    public static class Item extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private java.util.List<Long> count;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private String nodeId;

        private Item(Builder builder) {
            this.count = builder.count;
            this.nodeId = builder.nodeId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Item create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public java.util.List<Long> getCount() {
            return this.count;
        }

        /**
         * @return nodeId
         */
        public String getNodeId() {
            return this.nodeId;
        }

        public static final class Builder {
            private java.util.List<Long> count; 
            private String nodeId; 

            private Builder() {
            } 

            private Builder(Item model) {
                this.count = model.count;
                this.nodeId = model.nodeId;
            } 

            /**
             * <p>The number of slow query logs.</p>
             */
            public Builder count(java.util.List<Long> count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>r-bp1s1m8hwzrm77kfvz-db-0</p>
             */
            public Builder nodeId(String nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            public Item build() {
                return new Item(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSlowLogStatisticResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogStatisticResponseBody</p>
     */
    public static class Histogram extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AvgLockTime")
        private java.util.List<Double> avgLockTime;

        @com.aliyun.core.annotation.NameInMap("AvgRowsExamined")
        private java.util.List<Double> avgRowsExamined;

        @com.aliyun.core.annotation.NameInMap("AvgRowsSent")
        private java.util.List<Double> avgRowsSent;

        @com.aliyun.core.annotation.NameInMap("AvgRt")
        private java.util.List<Double> avgRt;

        @com.aliyun.core.annotation.NameInMap("Count")
        private java.util.List<Long> count;

        @com.aliyun.core.annotation.NameInMap("Item")
        private java.util.List<Item> item;

        @com.aliyun.core.annotation.NameInMap("LockTime")
        private java.util.List<Double> lockTime;

        @com.aliyun.core.annotation.NameInMap("MaxLockTime")
        private java.util.List<Double> maxLockTime;

        @com.aliyun.core.annotation.NameInMap("MaxRowsExamined")
        private java.util.List<Long> maxRowsExamined;

        @com.aliyun.core.annotation.NameInMap("MaxRowsSent")
        private java.util.List<Long> maxRowsSent;

        @com.aliyun.core.annotation.NameInMap("MaxRt")
        private java.util.List<Double> maxRt;

        @com.aliyun.core.annotation.NameInMap("RowsExamined")
        private java.util.List<Long> rowsExamined;

        @com.aliyun.core.annotation.NameInMap("RowsSent")
        private java.util.List<Long> rowsSent;

        @com.aliyun.core.annotation.NameInMap("Rt")
        private java.util.List<Double> rt;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Long total;

        @com.aliyun.core.annotation.NameInMap("Ts")
        private java.util.List<Long> ts;

        @com.aliyun.core.annotation.NameInMap("TsEnd")
        private java.util.List<Long> tsEnd;

        private Histogram(Builder builder) {
            this.avgLockTime = builder.avgLockTime;
            this.avgRowsExamined = builder.avgRowsExamined;
            this.avgRowsSent = builder.avgRowsSent;
            this.avgRt = builder.avgRt;
            this.count = builder.count;
            this.item = builder.item;
            this.lockTime = builder.lockTime;
            this.maxLockTime = builder.maxLockTime;
            this.maxRowsExamined = builder.maxRowsExamined;
            this.maxRowsSent = builder.maxRowsSent;
            this.maxRt = builder.maxRt;
            this.rowsExamined = builder.rowsExamined;
            this.rowsSent = builder.rowsSent;
            this.rt = builder.rt;
            this.total = builder.total;
            this.ts = builder.ts;
            this.tsEnd = builder.tsEnd;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Histogram create() {
            return builder().build();
        }

        /**
         * @return avgLockTime
         */
        public java.util.List<Double> getAvgLockTime() {
            return this.avgLockTime;
        }

        /**
         * @return avgRowsExamined
         */
        public java.util.List<Double> getAvgRowsExamined() {
            return this.avgRowsExamined;
        }

        /**
         * @return avgRowsSent
         */
        public java.util.List<Double> getAvgRowsSent() {
            return this.avgRowsSent;
        }

        /**
         * @return avgRt
         */
        public java.util.List<Double> getAvgRt() {
            return this.avgRt;
        }

        /**
         * @return count
         */
        public java.util.List<Long> getCount() {
            return this.count;
        }

        /**
         * @return item
         */
        public java.util.List<Item> getItem() {
            return this.item;
        }

        /**
         * @return lockTime
         */
        public java.util.List<Double> getLockTime() {
            return this.lockTime;
        }

        /**
         * @return maxLockTime
         */
        public java.util.List<Double> getMaxLockTime() {
            return this.maxLockTime;
        }

        /**
         * @return maxRowsExamined
         */
        public java.util.List<Long> getMaxRowsExamined() {
            return this.maxRowsExamined;
        }

        /**
         * @return maxRowsSent
         */
        public java.util.List<Long> getMaxRowsSent() {
            return this.maxRowsSent;
        }

        /**
         * @return maxRt
         */
        public java.util.List<Double> getMaxRt() {
            return this.maxRt;
        }

        /**
         * @return rowsExamined
         */
        public java.util.List<Long> getRowsExamined() {
            return this.rowsExamined;
        }

        /**
         * @return rowsSent
         */
        public java.util.List<Long> getRowsSent() {
            return this.rowsSent;
        }

        /**
         * @return rt
         */
        public java.util.List<Double> getRt() {
            return this.rt;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        /**
         * @return ts
         */
        public java.util.List<Long> getTs() {
            return this.ts;
        }

        /**
         * @return tsEnd
         */
        public java.util.List<Long> getTsEnd() {
            return this.tsEnd;
        }

        public static final class Builder {
            private java.util.List<Double> avgLockTime; 
            private java.util.List<Double> avgRowsExamined; 
            private java.util.List<Double> avgRowsSent; 
            private java.util.List<Double> avgRt; 
            private java.util.List<Long> count; 
            private java.util.List<Item> item; 
            private java.util.List<Double> lockTime; 
            private java.util.List<Double> maxLockTime; 
            private java.util.List<Long> maxRowsExamined; 
            private java.util.List<Long> maxRowsSent; 
            private java.util.List<Double> maxRt; 
            private java.util.List<Long> rowsExamined; 
            private java.util.List<Long> rowsSent; 
            private java.util.List<Double> rt; 
            private Long total; 
            private java.util.List<Long> ts; 
            private java.util.List<Long> tsEnd; 

            private Builder() {
            } 

            private Builder(Histogram model) {
                this.avgLockTime = model.avgLockTime;
                this.avgRowsExamined = model.avgRowsExamined;
                this.avgRowsSent = model.avgRowsSent;
                this.avgRt = model.avgRt;
                this.count = model.count;
                this.item = model.item;
                this.lockTime = model.lockTime;
                this.maxLockTime = model.maxLockTime;
                this.maxRowsExamined = model.maxRowsExamined;
                this.maxRowsSent = model.maxRowsSent;
                this.maxRt = model.maxRt;
                this.rowsExamined = model.rowsExamined;
                this.rowsSent = model.rowsSent;
                this.rt = model.rt;
                this.total = model.total;
                this.ts = model.ts;
                this.tsEnd = model.tsEnd;
            } 

            /**
             * <p>The average lock wait time in seconds.</p>
             */
            public Builder avgLockTime(java.util.List<Double> avgLockTime) {
                this.avgLockTime = avgLockTime;
                return this;
            }

            /**
             * <p>The average number of scanned rows.</p>
             */
            public Builder avgRowsExamined(java.util.List<Double> avgRowsExamined) {
                this.avgRowsExamined = avgRowsExamined;
                return this;
            }

            /**
             * <p>The average number of returned rows.</p>
             */
            public Builder avgRowsSent(java.util.List<Double> avgRowsSent) {
                this.avgRowsSent = avgRowsSent;
                return this;
            }

            /**
             * <p>The average execution duration.</p>
             */
            public Builder avgRt(java.util.List<Double> avgRt) {
                this.avgRt = avgRt;
                return this;
            }

            /**
             * <p>The number of slow query logs.</p>
             */
            public Builder count(java.util.List<Long> count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The task state.</p>
             */
            public Builder item(java.util.List<Item> item) {
                this.item = item;
                return this;
            }

            /**
             * <p>The lock wait time in milliseconds.</p>
             */
            public Builder lockTime(java.util.List<Double> lockTime) {
                this.lockTime = lockTime;
                return this;
            }

            /**
             * <p>The maximum lock wait time in seconds.</p>
             */
            public Builder maxLockTime(java.util.List<Double> maxLockTime) {
                this.maxLockTime = maxLockTime;
                return this;
            }

            /**
             * <p>The maximum number of scanned rows.</p>
             */
            public Builder maxRowsExamined(java.util.List<Long> maxRowsExamined) {
                this.maxRowsExamined = maxRowsExamined;
                return this;
            }

            /**
             * <p>The maximum number of returned rows.</p>
             */
            public Builder maxRowsSent(java.util.List<Long> maxRowsSent) {
                this.maxRowsSent = maxRowsSent;
                return this;
            }

            /**
             * <p>The maximum response time in milliseconds.</p>
             */
            public Builder maxRt(java.util.List<Double> maxRt) {
                this.maxRt = maxRt;
                return this;
            }

            /**
             * <p>The total number of scanned rows.</p>
             * <blockquote>
             * <p>This field is supported by the following databases: ApsaraDB RDS for MySQL, ApsaraDB RDS for PostgreSQL, and PolarDB for MySQL.</p>
             * </blockquote>
             */
            public Builder rowsExamined(java.util.List<Long> rowsExamined) {
                this.rowsExamined = rowsExamined;
                return this;
            }

            /**
             * <p>The number of returned rows.</p>
             */
            public Builder rowsSent(java.util.List<Long> rowsSent) {
                this.rowsSent = rowsSent;
                return this;
            }

            /**
             * <p>The execution duration in seconds.</p>
             */
            public Builder rt(java.util.List<Double> rt) {
                this.rt = rt;
                return this;
            }

            /**
             * <p>The total number of queried records.</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            /**
             * <p>The execution timestamp.</p>
             */
            public Builder ts(java.util.List<Long> ts) {
                this.ts = ts;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong></p>
             */
            public Builder tsEnd(java.util.List<Long> tsEnd) {
                this.tsEnd = tsEnd;
                return this;
            }

            public Histogram build() {
                return new Histogram(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSlowLogStatisticResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogStatisticResponseBody</p>
     */
    public static class SqlTag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comments")
        private String comments;

        @com.aliyun.core.annotation.NameInMap("SqlId")
        private String sqlId;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private String tags;

        private SqlTag(Builder builder) {
            this.comments = builder.comments;
            this.sqlId = builder.sqlId;
            this.tags = builder.tags;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SqlTag create() {
            return builder().build();
        }

        /**
         * @return comments
         */
        public String getComments() {
            return this.comments;
        }

        /**
         * @return sqlId
         */
        public String getSqlId() {
            return this.sqlId;
        }

        /**
         * @return tags
         */
        public String getTags() {
            return this.tags;
        }

        public static final class Builder {
            private String comments; 
            private String sqlId; 
            private String tags; 

            private Builder() {
            } 

            private Builder(SqlTag model) {
                this.comments = model.comments;
                this.sqlId = model.sqlId;
                this.tags = model.tags;
            } 

            /**
             * <p>The comment.</p>
             * <p>The comment must be 1 to 300 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>DBA archiving</p>
             */
            public Builder comments(String comments) {
                this.comments = comments;
                return this;
            }

            /**
             * <p>The SQL statement ID.</p>
             * 
             * <strong>example:</strong>
             * <p>a3931d8c3a9315dd5ed016d71cf*****</p>
             */
            public Builder sqlId(String sqlId) {
                this.sqlId = sqlId;
                return this;
            }

            /**
             * <p>The comma-separated tags.</p>
             * 
             * <strong>example:</strong>
             * <p>DAS_IN_PLAN</p>
             */
            public Builder tags(String tags) {
                this.tags = tags;
                return this;
            }

            public SqlTag build() {
                return new SqlTag(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSlowLogStatisticResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogStatisticResponseBody</p>
     */
    public static class Trend extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private Long timestamp;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Object value;

        private Trend(Builder builder) {
            this.timestamp = builder.timestamp;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Trend create() {
            return builder().build();
        }

        /**
         * @return timestamp
         */
        public Long getTimestamp() {
            return this.timestamp;
        }

        /**
         * @return value
         */
        public Object getValue() {
            return this.value;
        }

        public static final class Builder {
            private Long timestamp; 
            private Object value; 

            private Builder() {
            } 

            private Builder(Trend model) {
                this.timestamp = model.timestamp;
                this.value = model.value;
            } 

            /**
             * <p>The execution time. The time is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1723775362</p>
             */
            public Builder timestamp(Long timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The value of the filter parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>tf-testacc-oos-parameter</p>
             */
            public Builder value(Object value) {
                this.value = value;
                return this;
            }

            public Trend build() {
                return new Trend(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSlowLogStatisticResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogStatisticResponseBody</p>
     */
    public static class Logs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountName")
        private String accountName;

        @com.aliyun.core.annotation.NameInMap("App")
        private String app;

        @com.aliyun.core.annotation.NameInMap("AvgCPUTime")
        private Double avgCPUTime;

        @com.aliyun.core.annotation.NameInMap("AvgCPUTimeSeconds")
        private Double avgCPUTimeSeconds;

        @com.aliyun.core.annotation.NameInMap("AvgDocExamined")
        private Double avgDocExamined;

        @com.aliyun.core.annotation.NameInMap("AvgFrows")
        private Double avgFrows;

        @com.aliyun.core.annotation.NameInMap("AvgIOWrites")
        private Double avgIOWrites;

        @com.aliyun.core.annotation.NameInMap("AvgKeysExamined")
        private Double avgKeysExamined;

        @com.aliyun.core.annotation.NameInMap("AvgLastRowsCountAffected")
        private Double avgLastRowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("AvgLockTime")
        private Double avgLockTime;

        @com.aliyun.core.annotation.NameInMap("AvgLockTimeSeconds")
        private Double avgLockTimeSeconds;

        @com.aliyun.core.annotation.NameInMap("AvgLogicalIOReads")
        private Double avgLogicalIOReads;

        @com.aliyun.core.annotation.NameInMap("AvgPhysicalIOReads")
        private Double avgPhysicalIOReads;

        @com.aliyun.core.annotation.NameInMap("AvgQueryTime")
        private Double avgQueryTime;

        @com.aliyun.core.annotation.NameInMap("AvgQueryTimeSeconds")
        private Double avgQueryTimeSeconds;

        @com.aliyun.core.annotation.NameInMap("AvgRequestSize")
        private Double avgRequestSize;

        @com.aliyun.core.annotation.NameInMap("AvgResponseSize")
        private Double avgResponseSize;

        @com.aliyun.core.annotation.NameInMap("AvgReturnNum")
        private Double avgReturnNum;

        @com.aliyun.core.annotation.NameInMap("AvgRows")
        private Double avgRows;

        @com.aliyun.core.annotation.NameInMap("AvgRowsCountAffected")
        private Double avgRowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("AvgRowsExamined")
        private Double avgRowsExamined;

        @com.aliyun.core.annotation.NameInMap("AvgRowsSent")
        private Double avgRowsSent;

        @com.aliyun.core.annotation.NameInMap("AvgRt")
        private Double avgRt;

        @com.aliyun.core.annotation.NameInMap("AvgScnt")
        private Double avgScnt;

        @com.aliyun.core.annotation.NameInMap("CPUTime")
        private Double CPUTime;

        @com.aliyun.core.annotation.NameInMap("CPUTimeSeconds")
        private Double CPUTimeSeconds;

        @com.aliyun.core.annotation.NameInMap("ClientIp")
        private String clientIp;

        @com.aliyun.core.annotation.NameInMap("Cmd")
        private String cmd;

        @com.aliyun.core.annotation.NameInMap("Command")
        private String command;

        @com.aliyun.core.annotation.NameInMap("Count")
        private Long count;

        @com.aliyun.core.annotation.NameInMap("CountRate")
        private Double countRate;

        @com.aliyun.core.annotation.NameInMap("DBName")
        private String DBName;

        @com.aliyun.core.annotation.NameInMap("Database")
        private String database;

        @com.aliyun.core.annotation.NameInMap("DbId")
        private String dbId;

        @com.aliyun.core.annotation.NameInMap("DbInstanceName")
        private String dbInstanceName;

        @com.aliyun.core.annotation.NameInMap("DocExamined")
        private Long docExamined;

        @com.aliyun.core.annotation.NameInMap("DocsExamined")
        private Long docsExamined;

        @com.aliyun.core.annotation.NameInMap("Frows")
        private Long frows;

        @com.aliyun.core.annotation.NameInMap("Histogram")
        private Histogram histogram;

        @com.aliyun.core.annotation.NameInMap("HostAddress")
        private String hostAddress;

        @com.aliyun.core.annotation.NameInMap("HostInsId")
        private String hostInsId;

        @com.aliyun.core.annotation.NameInMap("IOWrites")
        private Long IOWrites;

        @com.aliyun.core.annotation.NameInMap("InsName")
        private String insName;

        @com.aliyun.core.annotation.NameInMap("InsRole")
        private String insRole;

        @com.aliyun.core.annotation.NameInMap("KeysExamined")
        private Long keysExamined;

        @com.aliyun.core.annotation.NameInMap("LastRowsCountAffected")
        private Long lastRowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("LockTime")
        private Double lockTime;

        @com.aliyun.core.annotation.NameInMap("LockTimeSeconds")
        private Double lockTimeSeconds;

        @com.aliyun.core.annotation.NameInMap("LogicalIOReads")
        private Long logicalIOReads;

        @com.aliyun.core.annotation.NameInMap("MaxCPUTime")
        private Double maxCPUTime;

        @com.aliyun.core.annotation.NameInMap("MaxCPUTimeSeconds")
        private Double maxCPUTimeSeconds;

        @com.aliyun.core.annotation.NameInMap("MaxDocExamined")
        private Long maxDocExamined;

        @com.aliyun.core.annotation.NameInMap("MaxFrows")
        private Long maxFrows;

        @com.aliyun.core.annotation.NameInMap("MaxIOWrites")
        private Long maxIOWrites;

        @com.aliyun.core.annotation.NameInMap("MaxKeysExamined")
        private Long maxKeysExamined;

        @com.aliyun.core.annotation.NameInMap("MaxLastRowsCountAffected")
        private Long maxLastRowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("MaxLockTime")
        private Double maxLockTime;

        @com.aliyun.core.annotation.NameInMap("MaxLockTimeSeconds")
        private Double maxLockTimeSeconds;

        @com.aliyun.core.annotation.NameInMap("MaxLogicalIOReads")
        private Long maxLogicalIOReads;

        @com.aliyun.core.annotation.NameInMap("MaxPhysicalIOReads")
        private Long maxPhysicalIOReads;

        @com.aliyun.core.annotation.NameInMap("MaxQueryTime")
        private Double maxQueryTime;

        @com.aliyun.core.annotation.NameInMap("MaxQueryTimeSeconds")
        private Double maxQueryTimeSeconds;

        @com.aliyun.core.annotation.NameInMap("MaxRequestSize")
        private Double maxRequestSize;

        @com.aliyun.core.annotation.NameInMap("MaxResponseSize")
        private Double maxResponseSize;

        @com.aliyun.core.annotation.NameInMap("MaxReturnNum")
        private Long maxReturnNum;

        @com.aliyun.core.annotation.NameInMap("MaxRows")
        private Long maxRows;

        @com.aliyun.core.annotation.NameInMap("MaxRowsCountAffected")
        private Long maxRowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("MaxRowsExamined")
        private Long maxRowsExamined;

        @com.aliyun.core.annotation.NameInMap("MaxRowsSent")
        private Long maxRowsSent;

        @com.aliyun.core.annotation.NameInMap("MaxRt")
        private Double maxRt;

        @com.aliyun.core.annotation.NameInMap("MaxScnt")
        private Long maxScnt;

        @com.aliyun.core.annotation.NameInMap("Namespace")
        private String namespace;

        @com.aliyun.core.annotation.NameInMap("NodeType")
        private String nodeType;

        @com.aliyun.core.annotation.NameInMap("OpType")
        private String opType;

        @com.aliyun.core.annotation.NameInMap("OriginAlias")
        private String originAlias;

        @com.aliyun.core.annotation.NameInMap("PhysicalIOReads")
        private Long physicalIOReads;

        @com.aliyun.core.annotation.NameInMap("Psql")
        private String psql;

        @com.aliyun.core.annotation.NameInMap("QueryId")
        private String queryId;

        @com.aliyun.core.annotation.NameInMap("QueryStartTime")
        private String queryStartTime;

        @com.aliyun.core.annotation.NameInMap("QueryTime")
        private Long queryTime;

        @com.aliyun.core.annotation.NameInMap("QueryTimeRate")
        private Double queryTimeRate;

        @com.aliyun.core.annotation.NameInMap("QueryTimeSeconds")
        private Double queryTimeSeconds;

        @com.aliyun.core.annotation.NameInMap("ReturnItemNumbers")
        private String returnItemNumbers;

        @com.aliyun.core.annotation.NameInMap("ReturnNum")
        private Long returnNum;

        @com.aliyun.core.annotation.NameInMap("Rows")
        private Long rows;

        @com.aliyun.core.annotation.NameInMap("RowsCountAffected")
        private Long rowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("RowsExamined")
        private Long rowsExamined;

        @com.aliyun.core.annotation.NameInMap("RowsSent")
        private Long rowsSent;

        @com.aliyun.core.annotation.NameInMap("RuleId")
        private String ruleId;

        @com.aliyun.core.annotation.NameInMap("SQLText")
        private String SQLText;

        @com.aliyun.core.annotation.NameInMap("Scheme")
        private String scheme;

        @com.aliyun.core.annotation.NameInMap("Scnt")
        private Long scnt;

        @com.aliyun.core.annotation.NameInMap("SqlId")
        private String sqlId;

        @com.aliyun.core.annotation.NameInMap("SqlTag")
        private SqlTag sqlTag;

        @com.aliyun.core.annotation.NameInMap("SqlType")
        private String sqlType;

        @com.aliyun.core.annotation.NameInMap("SubInstanceId")
        private String subInstanceId;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        @com.aliyun.core.annotation.NameInMap("ThreadId")
        private String threadId;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private Long timestamp;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        @com.aliyun.core.annotation.NameInMap("Trend")
        private java.util.List<Trend> trend;

        @com.aliyun.core.annotation.NameInMap("User")
        private String user;

        private Logs(Builder builder) {
            this.accountName = builder.accountName;
            this.app = builder.app;
            this.avgCPUTime = builder.avgCPUTime;
            this.avgCPUTimeSeconds = builder.avgCPUTimeSeconds;
            this.avgDocExamined = builder.avgDocExamined;
            this.avgFrows = builder.avgFrows;
            this.avgIOWrites = builder.avgIOWrites;
            this.avgKeysExamined = builder.avgKeysExamined;
            this.avgLastRowsCountAffected = builder.avgLastRowsCountAffected;
            this.avgLockTime = builder.avgLockTime;
            this.avgLockTimeSeconds = builder.avgLockTimeSeconds;
            this.avgLogicalIOReads = builder.avgLogicalIOReads;
            this.avgPhysicalIOReads = builder.avgPhysicalIOReads;
            this.avgQueryTime = builder.avgQueryTime;
            this.avgQueryTimeSeconds = builder.avgQueryTimeSeconds;
            this.avgRequestSize = builder.avgRequestSize;
            this.avgResponseSize = builder.avgResponseSize;
            this.avgReturnNum = builder.avgReturnNum;
            this.avgRows = builder.avgRows;
            this.avgRowsCountAffected = builder.avgRowsCountAffected;
            this.avgRowsExamined = builder.avgRowsExamined;
            this.avgRowsSent = builder.avgRowsSent;
            this.avgRt = builder.avgRt;
            this.avgScnt = builder.avgScnt;
            this.CPUTime = builder.CPUTime;
            this.CPUTimeSeconds = builder.CPUTimeSeconds;
            this.clientIp = builder.clientIp;
            this.cmd = builder.cmd;
            this.command = builder.command;
            this.count = builder.count;
            this.countRate = builder.countRate;
            this.DBName = builder.DBName;
            this.database = builder.database;
            this.dbId = builder.dbId;
            this.dbInstanceName = builder.dbInstanceName;
            this.docExamined = builder.docExamined;
            this.docsExamined = builder.docsExamined;
            this.frows = builder.frows;
            this.histogram = builder.histogram;
            this.hostAddress = builder.hostAddress;
            this.hostInsId = builder.hostInsId;
            this.IOWrites = builder.IOWrites;
            this.insName = builder.insName;
            this.insRole = builder.insRole;
            this.keysExamined = builder.keysExamined;
            this.lastRowsCountAffected = builder.lastRowsCountAffected;
            this.lockTime = builder.lockTime;
            this.lockTimeSeconds = builder.lockTimeSeconds;
            this.logicalIOReads = builder.logicalIOReads;
            this.maxCPUTime = builder.maxCPUTime;
            this.maxCPUTimeSeconds = builder.maxCPUTimeSeconds;
            this.maxDocExamined = builder.maxDocExamined;
            this.maxFrows = builder.maxFrows;
            this.maxIOWrites = builder.maxIOWrites;
            this.maxKeysExamined = builder.maxKeysExamined;
            this.maxLastRowsCountAffected = builder.maxLastRowsCountAffected;
            this.maxLockTime = builder.maxLockTime;
            this.maxLockTimeSeconds = builder.maxLockTimeSeconds;
            this.maxLogicalIOReads = builder.maxLogicalIOReads;
            this.maxPhysicalIOReads = builder.maxPhysicalIOReads;
            this.maxQueryTime = builder.maxQueryTime;
            this.maxQueryTimeSeconds = builder.maxQueryTimeSeconds;
            this.maxRequestSize = builder.maxRequestSize;
            this.maxResponseSize = builder.maxResponseSize;
            this.maxReturnNum = builder.maxReturnNum;
            this.maxRows = builder.maxRows;
            this.maxRowsCountAffected = builder.maxRowsCountAffected;
            this.maxRowsExamined = builder.maxRowsExamined;
            this.maxRowsSent = builder.maxRowsSent;
            this.maxRt = builder.maxRt;
            this.maxScnt = builder.maxScnt;
            this.namespace = builder.namespace;
            this.nodeType = builder.nodeType;
            this.opType = builder.opType;
            this.originAlias = builder.originAlias;
            this.physicalIOReads = builder.physicalIOReads;
            this.psql = builder.psql;
            this.queryId = builder.queryId;
            this.queryStartTime = builder.queryStartTime;
            this.queryTime = builder.queryTime;
            this.queryTimeRate = builder.queryTimeRate;
            this.queryTimeSeconds = builder.queryTimeSeconds;
            this.returnItemNumbers = builder.returnItemNumbers;
            this.returnNum = builder.returnNum;
            this.rows = builder.rows;
            this.rowsCountAffected = builder.rowsCountAffected;
            this.rowsExamined = builder.rowsExamined;
            this.rowsSent = builder.rowsSent;
            this.ruleId = builder.ruleId;
            this.SQLText = builder.SQLText;
            this.scheme = builder.scheme;
            this.scnt = builder.scnt;
            this.sqlId = builder.sqlId;
            this.sqlTag = builder.sqlTag;
            this.sqlType = builder.sqlType;
            this.subInstanceId = builder.subInstanceId;
            this.tableName = builder.tableName;
            this.threadId = builder.threadId;
            this.timestamp = builder.timestamp;
            this.totalCount = builder.totalCount;
            this.trend = builder.trend;
            this.user = builder.user;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Logs create() {
            return builder().build();
        }

        /**
         * @return accountName
         */
        public String getAccountName() {
            return this.accountName;
        }

        /**
         * @return app
         */
        public String getApp() {
            return this.app;
        }

        /**
         * @return avgCPUTime
         */
        public Double getAvgCPUTime() {
            return this.avgCPUTime;
        }

        /**
         * @return avgCPUTimeSeconds
         */
        public Double getAvgCPUTimeSeconds() {
            return this.avgCPUTimeSeconds;
        }

        /**
         * @return avgDocExamined
         */
        public Double getAvgDocExamined() {
            return this.avgDocExamined;
        }

        /**
         * @return avgFrows
         */
        public Double getAvgFrows() {
            return this.avgFrows;
        }

        /**
         * @return avgIOWrites
         */
        public Double getAvgIOWrites() {
            return this.avgIOWrites;
        }

        /**
         * @return avgKeysExamined
         */
        public Double getAvgKeysExamined() {
            return this.avgKeysExamined;
        }

        /**
         * @return avgLastRowsCountAffected
         */
        public Double getAvgLastRowsCountAffected() {
            return this.avgLastRowsCountAffected;
        }

        /**
         * @return avgLockTime
         */
        public Double getAvgLockTime() {
            return this.avgLockTime;
        }

        /**
         * @return avgLockTimeSeconds
         */
        public Double getAvgLockTimeSeconds() {
            return this.avgLockTimeSeconds;
        }

        /**
         * @return avgLogicalIOReads
         */
        public Double getAvgLogicalIOReads() {
            return this.avgLogicalIOReads;
        }

        /**
         * @return avgPhysicalIOReads
         */
        public Double getAvgPhysicalIOReads() {
            return this.avgPhysicalIOReads;
        }

        /**
         * @return avgQueryTime
         */
        public Double getAvgQueryTime() {
            return this.avgQueryTime;
        }

        /**
         * @return avgQueryTimeSeconds
         */
        public Double getAvgQueryTimeSeconds() {
            return this.avgQueryTimeSeconds;
        }

        /**
         * @return avgRequestSize
         */
        public Double getAvgRequestSize() {
            return this.avgRequestSize;
        }

        /**
         * @return avgResponseSize
         */
        public Double getAvgResponseSize() {
            return this.avgResponseSize;
        }

        /**
         * @return avgReturnNum
         */
        public Double getAvgReturnNum() {
            return this.avgReturnNum;
        }

        /**
         * @return avgRows
         */
        public Double getAvgRows() {
            return this.avgRows;
        }

        /**
         * @return avgRowsCountAffected
         */
        public Double getAvgRowsCountAffected() {
            return this.avgRowsCountAffected;
        }

        /**
         * @return avgRowsExamined
         */
        public Double getAvgRowsExamined() {
            return this.avgRowsExamined;
        }

        /**
         * @return avgRowsSent
         */
        public Double getAvgRowsSent() {
            return this.avgRowsSent;
        }

        /**
         * @return avgRt
         */
        public Double getAvgRt() {
            return this.avgRt;
        }

        /**
         * @return avgScnt
         */
        public Double getAvgScnt() {
            return this.avgScnt;
        }

        /**
         * @return CPUTime
         */
        public Double getCPUTime() {
            return this.CPUTime;
        }

        /**
         * @return CPUTimeSeconds
         */
        public Double getCPUTimeSeconds() {
            return this.CPUTimeSeconds;
        }

        /**
         * @return clientIp
         */
        public String getClientIp() {
            return this.clientIp;
        }

        /**
         * @return cmd
         */
        public String getCmd() {
            return this.cmd;
        }

        /**
         * @return command
         */
        public String getCommand() {
            return this.command;
        }

        /**
         * @return count
         */
        public Long getCount() {
            return this.count;
        }

        /**
         * @return countRate
         */
        public Double getCountRate() {
            return this.countRate;
        }

        /**
         * @return DBName
         */
        public String getDBName() {
            return this.DBName;
        }

        /**
         * @return database
         */
        public String getDatabase() {
            return this.database;
        }

        /**
         * @return dbId
         */
        public String getDbId() {
            return this.dbId;
        }

        /**
         * @return dbInstanceName
         */
        public String getDbInstanceName() {
            return this.dbInstanceName;
        }

        /**
         * @return docExamined
         */
        public Long getDocExamined() {
            return this.docExamined;
        }

        /**
         * @return docsExamined
         */
        public Long getDocsExamined() {
            return this.docsExamined;
        }

        /**
         * @return frows
         */
        public Long getFrows() {
            return this.frows;
        }

        /**
         * @return histogram
         */
        public Histogram getHistogram() {
            return this.histogram;
        }

        /**
         * @return hostAddress
         */
        public String getHostAddress() {
            return this.hostAddress;
        }

        /**
         * @return hostInsId
         */
        public String getHostInsId() {
            return this.hostInsId;
        }

        /**
         * @return IOWrites
         */
        public Long getIOWrites() {
            return this.IOWrites;
        }

        /**
         * @return insName
         */
        public String getInsName() {
            return this.insName;
        }

        /**
         * @return insRole
         */
        public String getInsRole() {
            return this.insRole;
        }

        /**
         * @return keysExamined
         */
        public Long getKeysExamined() {
            return this.keysExamined;
        }

        /**
         * @return lastRowsCountAffected
         */
        public Long getLastRowsCountAffected() {
            return this.lastRowsCountAffected;
        }

        /**
         * @return lockTime
         */
        public Double getLockTime() {
            return this.lockTime;
        }

        /**
         * @return lockTimeSeconds
         */
        public Double getLockTimeSeconds() {
            return this.lockTimeSeconds;
        }

        /**
         * @return logicalIOReads
         */
        public Long getLogicalIOReads() {
            return this.logicalIOReads;
        }

        /**
         * @return maxCPUTime
         */
        public Double getMaxCPUTime() {
            return this.maxCPUTime;
        }

        /**
         * @return maxCPUTimeSeconds
         */
        public Double getMaxCPUTimeSeconds() {
            return this.maxCPUTimeSeconds;
        }

        /**
         * @return maxDocExamined
         */
        public Long getMaxDocExamined() {
            return this.maxDocExamined;
        }

        /**
         * @return maxFrows
         */
        public Long getMaxFrows() {
            return this.maxFrows;
        }

        /**
         * @return maxIOWrites
         */
        public Long getMaxIOWrites() {
            return this.maxIOWrites;
        }

        /**
         * @return maxKeysExamined
         */
        public Long getMaxKeysExamined() {
            return this.maxKeysExamined;
        }

        /**
         * @return maxLastRowsCountAffected
         */
        public Long getMaxLastRowsCountAffected() {
            return this.maxLastRowsCountAffected;
        }

        /**
         * @return maxLockTime
         */
        public Double getMaxLockTime() {
            return this.maxLockTime;
        }

        /**
         * @return maxLockTimeSeconds
         */
        public Double getMaxLockTimeSeconds() {
            return this.maxLockTimeSeconds;
        }

        /**
         * @return maxLogicalIOReads
         */
        public Long getMaxLogicalIOReads() {
            return this.maxLogicalIOReads;
        }

        /**
         * @return maxPhysicalIOReads
         */
        public Long getMaxPhysicalIOReads() {
            return this.maxPhysicalIOReads;
        }

        /**
         * @return maxQueryTime
         */
        public Double getMaxQueryTime() {
            return this.maxQueryTime;
        }

        /**
         * @return maxQueryTimeSeconds
         */
        public Double getMaxQueryTimeSeconds() {
            return this.maxQueryTimeSeconds;
        }

        /**
         * @return maxRequestSize
         */
        public Double getMaxRequestSize() {
            return this.maxRequestSize;
        }

        /**
         * @return maxResponseSize
         */
        public Double getMaxResponseSize() {
            return this.maxResponseSize;
        }

        /**
         * @return maxReturnNum
         */
        public Long getMaxReturnNum() {
            return this.maxReturnNum;
        }

        /**
         * @return maxRows
         */
        public Long getMaxRows() {
            return this.maxRows;
        }

        /**
         * @return maxRowsCountAffected
         */
        public Long getMaxRowsCountAffected() {
            return this.maxRowsCountAffected;
        }

        /**
         * @return maxRowsExamined
         */
        public Long getMaxRowsExamined() {
            return this.maxRowsExamined;
        }

        /**
         * @return maxRowsSent
         */
        public Long getMaxRowsSent() {
            return this.maxRowsSent;
        }

        /**
         * @return maxRt
         */
        public Double getMaxRt() {
            return this.maxRt;
        }

        /**
         * @return maxScnt
         */
        public Long getMaxScnt() {
            return this.maxScnt;
        }

        /**
         * @return namespace
         */
        public String getNamespace() {
            return this.namespace;
        }

        /**
         * @return nodeType
         */
        public String getNodeType() {
            return this.nodeType;
        }

        /**
         * @return opType
         */
        public String getOpType() {
            return this.opType;
        }

        /**
         * @return originAlias
         */
        public String getOriginAlias() {
            return this.originAlias;
        }

        /**
         * @return physicalIOReads
         */
        public Long getPhysicalIOReads() {
            return this.physicalIOReads;
        }

        /**
         * @return psql
         */
        public String getPsql() {
            return this.psql;
        }

        /**
         * @return queryId
         */
        public String getQueryId() {
            return this.queryId;
        }

        /**
         * @return queryStartTime
         */
        public String getQueryStartTime() {
            return this.queryStartTime;
        }

        /**
         * @return queryTime
         */
        public Long getQueryTime() {
            return this.queryTime;
        }

        /**
         * @return queryTimeRate
         */
        public Double getQueryTimeRate() {
            return this.queryTimeRate;
        }

        /**
         * @return queryTimeSeconds
         */
        public Double getQueryTimeSeconds() {
            return this.queryTimeSeconds;
        }

        /**
         * @return returnItemNumbers
         */
        public String getReturnItemNumbers() {
            return this.returnItemNumbers;
        }

        /**
         * @return returnNum
         */
        public Long getReturnNum() {
            return this.returnNum;
        }

        /**
         * @return rows
         */
        public Long getRows() {
            return this.rows;
        }

        /**
         * @return rowsCountAffected
         */
        public Long getRowsCountAffected() {
            return this.rowsCountAffected;
        }

        /**
         * @return rowsExamined
         */
        public Long getRowsExamined() {
            return this.rowsExamined;
        }

        /**
         * @return rowsSent
         */
        public Long getRowsSent() {
            return this.rowsSent;
        }

        /**
         * @return ruleId
         */
        public String getRuleId() {
            return this.ruleId;
        }

        /**
         * @return SQLText
         */
        public String getSQLText() {
            return this.SQLText;
        }

        /**
         * @return scheme
         */
        public String getScheme() {
            return this.scheme;
        }

        /**
         * @return scnt
         */
        public Long getScnt() {
            return this.scnt;
        }

        /**
         * @return sqlId
         */
        public String getSqlId() {
            return this.sqlId;
        }

        /**
         * @return sqlTag
         */
        public SqlTag getSqlTag() {
            return this.sqlTag;
        }

        /**
         * @return sqlType
         */
        public String getSqlType() {
            return this.sqlType;
        }

        /**
         * @return subInstanceId
         */
        public String getSubInstanceId() {
            return this.subInstanceId;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        /**
         * @return threadId
         */
        public String getThreadId() {
            return this.threadId;
        }

        /**
         * @return timestamp
         */
        public Long getTimestamp() {
            return this.timestamp;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        /**
         * @return trend
         */
        public java.util.List<Trend> getTrend() {
            return this.trend;
        }

        /**
         * @return user
         */
        public String getUser() {
            return this.user;
        }

        public static final class Builder {
            private String accountName; 
            private String app; 
            private Double avgCPUTime; 
            private Double avgCPUTimeSeconds; 
            private Double avgDocExamined; 
            private Double avgFrows; 
            private Double avgIOWrites; 
            private Double avgKeysExamined; 
            private Double avgLastRowsCountAffected; 
            private Double avgLockTime; 
            private Double avgLockTimeSeconds; 
            private Double avgLogicalIOReads; 
            private Double avgPhysicalIOReads; 
            private Double avgQueryTime; 
            private Double avgQueryTimeSeconds; 
            private Double avgRequestSize; 
            private Double avgResponseSize; 
            private Double avgReturnNum; 
            private Double avgRows; 
            private Double avgRowsCountAffected; 
            private Double avgRowsExamined; 
            private Double avgRowsSent; 
            private Double avgRt; 
            private Double avgScnt; 
            private Double CPUTime; 
            private Double CPUTimeSeconds; 
            private String clientIp; 
            private String cmd; 
            private String command; 
            private Long count; 
            private Double countRate; 
            private String DBName; 
            private String database; 
            private String dbId; 
            private String dbInstanceName; 
            private Long docExamined; 
            private Long docsExamined; 
            private Long frows; 
            private Histogram histogram; 
            private String hostAddress; 
            private String hostInsId; 
            private Long IOWrites; 
            private String insName; 
            private String insRole; 
            private Long keysExamined; 
            private Long lastRowsCountAffected; 
            private Double lockTime; 
            private Double lockTimeSeconds; 
            private Long logicalIOReads; 
            private Double maxCPUTime; 
            private Double maxCPUTimeSeconds; 
            private Long maxDocExamined; 
            private Long maxFrows; 
            private Long maxIOWrites; 
            private Long maxKeysExamined; 
            private Long maxLastRowsCountAffected; 
            private Double maxLockTime; 
            private Double maxLockTimeSeconds; 
            private Long maxLogicalIOReads; 
            private Long maxPhysicalIOReads; 
            private Double maxQueryTime; 
            private Double maxQueryTimeSeconds; 
            private Double maxRequestSize; 
            private Double maxResponseSize; 
            private Long maxReturnNum; 
            private Long maxRows; 
            private Long maxRowsCountAffected; 
            private Long maxRowsExamined; 
            private Long maxRowsSent; 
            private Double maxRt; 
            private Long maxScnt; 
            private String namespace; 
            private String nodeType; 
            private String opType; 
            private String originAlias; 
            private Long physicalIOReads; 
            private String psql; 
            private String queryId; 
            private String queryStartTime; 
            private Long queryTime; 
            private Double queryTimeRate; 
            private Double queryTimeSeconds; 
            private String returnItemNumbers; 
            private Long returnNum; 
            private Long rows; 
            private Long rowsCountAffected; 
            private Long rowsExamined; 
            private Long rowsSent; 
            private String ruleId; 
            private String SQLText; 
            private String scheme; 
            private Long scnt; 
            private String sqlId; 
            private SqlTag sqlTag; 
            private String sqlType; 
            private String subInstanceId; 
            private String tableName; 
            private String threadId; 
            private Long timestamp; 
            private Long totalCount; 
            private java.util.List<Trend> trend; 
            private String user; 

            private Builder() {
            } 

            private Builder(Logs model) {
                this.accountName = model.accountName;
                this.app = model.app;
                this.avgCPUTime = model.avgCPUTime;
                this.avgCPUTimeSeconds = model.avgCPUTimeSeconds;
                this.avgDocExamined = model.avgDocExamined;
                this.avgFrows = model.avgFrows;
                this.avgIOWrites = model.avgIOWrites;
                this.avgKeysExamined = model.avgKeysExamined;
                this.avgLastRowsCountAffected = model.avgLastRowsCountAffected;
                this.avgLockTime = model.avgLockTime;
                this.avgLockTimeSeconds = model.avgLockTimeSeconds;
                this.avgLogicalIOReads = model.avgLogicalIOReads;
                this.avgPhysicalIOReads = model.avgPhysicalIOReads;
                this.avgQueryTime = model.avgQueryTime;
                this.avgQueryTimeSeconds = model.avgQueryTimeSeconds;
                this.avgRequestSize = model.avgRequestSize;
                this.avgResponseSize = model.avgResponseSize;
                this.avgReturnNum = model.avgReturnNum;
                this.avgRows = model.avgRows;
                this.avgRowsCountAffected = model.avgRowsCountAffected;
                this.avgRowsExamined = model.avgRowsExamined;
                this.avgRowsSent = model.avgRowsSent;
                this.avgRt = model.avgRt;
                this.avgScnt = model.avgScnt;
                this.CPUTime = model.CPUTime;
                this.CPUTimeSeconds = model.CPUTimeSeconds;
                this.clientIp = model.clientIp;
                this.cmd = model.cmd;
                this.command = model.command;
                this.count = model.count;
                this.countRate = model.countRate;
                this.DBName = model.DBName;
                this.database = model.database;
                this.dbId = model.dbId;
                this.dbInstanceName = model.dbInstanceName;
                this.docExamined = model.docExamined;
                this.docsExamined = model.docsExamined;
                this.frows = model.frows;
                this.histogram = model.histogram;
                this.hostAddress = model.hostAddress;
                this.hostInsId = model.hostInsId;
                this.IOWrites = model.IOWrites;
                this.insName = model.insName;
                this.insRole = model.insRole;
                this.keysExamined = model.keysExamined;
                this.lastRowsCountAffected = model.lastRowsCountAffected;
                this.lockTime = model.lockTime;
                this.lockTimeSeconds = model.lockTimeSeconds;
                this.logicalIOReads = model.logicalIOReads;
                this.maxCPUTime = model.maxCPUTime;
                this.maxCPUTimeSeconds = model.maxCPUTimeSeconds;
                this.maxDocExamined = model.maxDocExamined;
                this.maxFrows = model.maxFrows;
                this.maxIOWrites = model.maxIOWrites;
                this.maxKeysExamined = model.maxKeysExamined;
                this.maxLastRowsCountAffected = model.maxLastRowsCountAffected;
                this.maxLockTime = model.maxLockTime;
                this.maxLockTimeSeconds = model.maxLockTimeSeconds;
                this.maxLogicalIOReads = model.maxLogicalIOReads;
                this.maxPhysicalIOReads = model.maxPhysicalIOReads;
                this.maxQueryTime = model.maxQueryTime;
                this.maxQueryTimeSeconds = model.maxQueryTimeSeconds;
                this.maxRequestSize = model.maxRequestSize;
                this.maxResponseSize = model.maxResponseSize;
                this.maxReturnNum = model.maxReturnNum;
                this.maxRows = model.maxRows;
                this.maxRowsCountAffected = model.maxRowsCountAffected;
                this.maxRowsExamined = model.maxRowsExamined;
                this.maxRowsSent = model.maxRowsSent;
                this.maxRt = model.maxRt;
                this.maxScnt = model.maxScnt;
                this.namespace = model.namespace;
                this.nodeType = model.nodeType;
                this.opType = model.opType;
                this.originAlias = model.originAlias;
                this.physicalIOReads = model.physicalIOReads;
                this.psql = model.psql;
                this.queryId = model.queryId;
                this.queryStartTime = model.queryStartTime;
                this.queryTime = model.queryTime;
                this.queryTimeRate = model.queryTimeRate;
                this.queryTimeSeconds = model.queryTimeSeconds;
                this.returnItemNumbers = model.returnItemNumbers;
                this.returnNum = model.returnNum;
                this.rows = model.rows;
                this.rowsCountAffected = model.rowsCountAffected;
                this.rowsExamined = model.rowsExamined;
                this.rowsSent = model.rowsSent;
                this.ruleId = model.ruleId;
                this.SQLText = model.SQLText;
                this.scheme = model.scheme;
                this.scnt = model.scnt;
                this.sqlId = model.sqlId;
                this.sqlTag = model.sqlTag;
                this.sqlType = model.sqlType;
                this.subInstanceId = model.subInstanceId;
                this.tableName = model.tableName;
                this.threadId = model.threadId;
                this.timestamp = model.timestamp;
                this.totalCount = model.totalCount;
                this.trend = model.trend;
                this.user = model.user;
            } 

            /**
             * <p>The database account.</p>
             * 
             * <strong>example:</strong>
             * <p>edu_admin</p>
             */
            public Builder accountName(String accountName) {
                this.accountName = accountName;
                return this;
            }

            /**
             * <p>The application identifier. It is derived from the ali-das comment at the end of the SQL statement in the slow query log and is supported only by MySQL and PolarDB for MySQL engines.</p>
             * 
             * <strong>example:</strong>
             * <p>hdm-app</p>
             */
            public Builder app(String app) {
                this.app = app;
                return this;
            }

            /**
             * <p>The average CPU time, in milliseconds.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder avgCPUTime(Double avgCPUTime) {
                this.avgCPUTime = avgCPUTime;
                return this;
            }

            /**
             * <p>The average CPU query time, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>456</p>
             */
            public Builder avgCPUTimeSeconds(Double avgCPUTimeSeconds) {
                this.avgCPUTimeSeconds = avgCPUTimeSeconds;
                return this;
            }

            /**
             * <p>The average number of documents scanned.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>10000</p>
             */
            public Builder avgDocExamined(Double avgDocExamined) {
                this.avgDocExamined = avgDocExamined;
                return this;
            }

            /**
             * <p>The average number of fetched rows.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder avgFrows(Double avgFrows) {
                this.avgFrows = avgFrows;
                return this;
            }

            /**
             * <p>The average number of I/O writes.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder avgIOWrites(Double avgIOWrites) {
                this.avgIOWrites = avgIOWrites;
                return this;
            }

            /**
             * <p>The average number of index entries scanned.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>20000</p>
             */
            public Builder avgKeysExamined(Double avgKeysExamined) {
                this.avgKeysExamined = avgKeysExamined;
                return this;
            }

            /**
             * <p>The average number of rows affected by the last statement.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder avgLastRowsCountAffected(Double avgLastRowsCountAffected) {
                this.avgLastRowsCountAffected = avgLastRowsCountAffected;
                return this;
            }

            /**
             * <p>The average lock wait time, in milliseconds.</p>
             * <blockquote>
             * <p>Supported only by MySQL and PostgreSQL instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder avgLockTime(Double avgLockTime) {
                this.avgLockTime = avgLockTime;
                return this;
            }

            /**
             * <p>The average lock wait time in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0.0</p>
             */
            public Builder avgLockTimeSeconds(Double avgLockTimeSeconds) {
                this.avgLockTimeSeconds = avgLockTimeSeconds;
                return this;
            }

            /**
             * <p>The average number of logical reads.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder avgLogicalIOReads(Double avgLogicalIOReads) {
                this.avgLogicalIOReads = avgLogicalIOReads;
                return this;
            }

            /**
             * <p>The average number of physical reads.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder avgPhysicalIOReads(Double avgPhysicalIOReads) {
                this.avgPhysicalIOReads = avgPhysicalIOReads;
                return this;
            }

            /**
             * <p>The average query time in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder avgQueryTime(Double avgQueryTime) {
                this.avgQueryTime = avgQueryTime;
                return this;
            }

            /**
             * <p>The average query duration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>6.211</p>
             */
            public Builder avgQueryTimeSeconds(Double avgQueryTimeSeconds) {
                this.avgQueryTimeSeconds = avgQueryTimeSeconds;
                return this;
            }

            /**
             * <p>The average size of the request, in bytes. This parameter is valid only for Redis.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder avgRequestSize(Double avgRequestSize) {
                this.avgRequestSize = avgRequestSize;
                return this;
            }

            /**
             * <p>The average response size, in bytes. This parameter is valid only for Redis.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder avgResponseSize(Double avgResponseSize) {
                this.avgResponseSize = avgResponseSize;
                return this;
            }

            /**
             * <p>The average number of returned rows.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder avgReturnNum(Double avgReturnNum) {
                this.avgReturnNum = avgReturnNum;
                return this;
            }

            /**
             * <p>The average number of rows.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder avgRows(Double avgRows) {
                this.avgRows = avgRows;
                return this;
            }

            /**
             * <p>The average number of affected rows.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder avgRowsCountAffected(Double avgRowsCountAffected) {
                this.avgRowsCountAffected = avgRowsCountAffected;
                return this;
            }

            /**
             * <p>The average number of scanned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>53421.0</p>
             */
            public Builder avgRowsExamined(Double avgRowsExamined) {
                this.avgRowsExamined = avgRowsExamined;
                return this;
            }

            /**
             * <p>The average number of returned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>2.0</p>
             */
            public Builder avgRowsSent(Double avgRowsSent) {
                this.avgRowsSent = avgRowsSent;
                return this;
            }

            /**
             * <p>The average execution duration.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder avgRt(Double avgRt) {
                this.avgRt = avgRt;
                return this;
            }

            /**
             * <p>The average number of requests.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder avgScnt(Double avgScnt) {
                this.avgScnt = avgScnt;
                return this;
            }

            /**
             * <p>The CPU time, in milliseconds.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder CPUTime(Double CPUTime) {
                this.CPUTime = CPUTime;
                return this;
            }

            /**
             * <p>The CPU query time, in seconds.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>456</p>
             */
            public Builder CPUTimeSeconds(Double CPUTimeSeconds) {
                this.CPUTimeSeconds = CPUTimeSeconds;
                return this;
            }

            /**
             * <p>The IP address of the client in the query.</p>
             * 
             * <strong>example:</strong>
             * <p>10.57.84.109</p>
             */
            public Builder clientIp(String clientIp) {
                this.clientIp = clientIp;
                return this;
            }

            /**
             * <p>The executed command. This parameter is valid only for Redis.</p>
             * 
             * <strong>example:</strong>
             * <p>systemctl restart nginx.service</p>
             */
            public Builder cmd(String cmd) {
                this.cmd = cmd;
                return this;
            }

            /**
             * <p>The slow query statement.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for Tair (Redis OSS-compatible) database instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>SELECT b?.id,b?.t?,b?.id,b?.t? FROM testtb? b? JOIN testtb? b? ON b?.id=b?.id WHERE b?.t? LIKE ? ORDER BY b?.t? DESC</p>
             */
            public Builder command(String command) {
                this.command = command;
                return this;
            }

            /**
             * <p>The number of elements in the key.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder count(Long count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The proportion of executions.</p>
             * 
             * <strong>example:</strong>
             * <p>0.2034</p>
             */
            public Builder countRate(Double countRate) {
                this.countRate = countRate;
                return this;
            }

            /**
             * <p>The name of the database.</p>
             * 
             * <strong>example:</strong>
             * <p>member_score</p>
             */
            public Builder DBName(String DBName) {
                this.DBName = DBName;
                return this;
            }

            /**
             * <p>The database name.</p>
             * 
             * <strong>example:</strong>
             * <p>work-wechat-api</p>
             */
            public Builder database(String database) {
                this.database = database;
                return this;
            }

            /**
             * <p>The database ID. This parameter is valid only for Redis.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder dbId(String dbId) {
                this.dbId = dbId;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder dbInstanceName(String dbInstanceName) {
                this.dbInstanceName = dbInstanceName;
                return this;
            }

            /**
             * <p>The number of documents scanned.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>2000000</p>
             */
            public Builder docExamined(Long docExamined) {
                this.docExamined = docExamined;
                return this;
            }

            /**
             * <p>The number of documents scanned when the MongoDB operation was executed.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder docsExamined(Long docsExamined) {
                this.docsExamined = docsExamined;
                return this;
            }

            /**
             * <p>The number of rows fetched by the compute node (CN) of a PolarDB-X 2.0 instance.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for PolarDB-X 2.0 database instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder frows(Long frows) {
                this.frows = frows;
                return this;
            }

            /**
             * <p>The trend chart data. This parameter is assigned a value only when <code>doFillTrend=true</code> is explicitly passed in the filters. We recommend that you do not use this parameter.</p>
             */
            public Builder histogram(Histogram histogram) {
                this.histogram = histogram;
                return this;
            }

            /**
             * <p>The IP address of the client.</p>
             * 
             * <strong>example:</strong>
             * <p>172.23.142.178</p>
             */
            public Builder hostAddress(String hostAddress) {
                this.hostAddress = hostAddress;
                return this;
            }

            /**
             * <p>The ID of the host instance.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>mongo-abc123456</p>
             */
            public Builder hostInsId(String hostInsId) {
                this.hostInsId = hostInsId;
                return this;
            }

            /**
             * <p>The number of I/O writes.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder IOWrites(Long IOWrites) {
                this.IOWrites = IOWrites;
                return this;
            }

            /**
             * <p>The name of the shard.</p>
             * 
             * <strong>example:</strong>
             * <p>rm-uf6zix1z2jh1y6fe5</p>
             */
            public Builder insName(String insName) {
                this.insName = insName;
                return this;
            }

            /**
             * <p>The role of the instance.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>__system</p>
             */
            public Builder insRole(String insRole) {
                this.insRole = insRole;
                return this;
            }

            /**
             * <p>The number of index entries scanned in MongoDB.</p>
             * 
             * <strong>example:</strong>
             * <p>20000</p>
             */
            public Builder keysExamined(Long keysExamined) {
                this.keysExamined = keysExamined;
                return this;
            }

            /**
             * <p>The number of rows affected by the last statement.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder lastRowsCountAffected(Long lastRowsCountAffected) {
                this.lastRowsCountAffected = lastRowsCountAffected;
                return this;
            }

            /**
             * <p>The lock wait time, in milliseconds.</p>
             * <blockquote>
             * <p>Supported only by MySQL and PostgreSQL instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder lockTime(Double lockTime) {
                this.lockTime = lockTime;
                return this;
            }

            /**
             * <p>The lock wait time, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0.0</p>
             */
            public Builder lockTimeSeconds(Double lockTimeSeconds) {
                this.lockTimeSeconds = lockTimeSeconds;
                return this;
            }

            /**
             * <p>The number of logical reads.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder logicalIOReads(Long logicalIOReads) {
                this.logicalIOReads = logicalIOReads;
                return this;
            }

            /**
             * <p>The maximum CPU time, in milliseconds.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder maxCPUTime(Double maxCPUTime) {
                this.maxCPUTime = maxCPUTime;
                return this;
            }

            /**
             * <p>The maximum CPU query time, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>456</p>
             */
            public Builder maxCPUTimeSeconds(Double maxCPUTimeSeconds) {
                this.maxCPUTimeSeconds = maxCPUTimeSeconds;
                return this;
            }

            /**
             * <p>The maximum number of documents scanned.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000000</p>
             */
            public Builder maxDocExamined(Long maxDocExamined) {
                this.maxDocExamined = maxDocExamined;
                return this;
            }

            /**
             * <p>The maximum number of fetched rows.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxFrows(Long maxFrows) {
                this.maxFrows = maxFrows;
                return this;
            }

            /**
             * <p>The maximum number of I/O writes.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder maxIOWrites(Long maxIOWrites) {
                this.maxIOWrites = maxIOWrites;
                return this;
            }

            /**
             * <p>The maximum number of index entries scanned.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>2000000</p>
             */
            public Builder maxKeysExamined(Long maxKeysExamined) {
                this.maxKeysExamined = maxKeysExamined;
                return this;
            }

            /**
             * <p>The maximum number of rows affected by the last statement.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder maxLastRowsCountAffected(Long maxLastRowsCountAffected) {
                this.maxLastRowsCountAffected = maxLastRowsCountAffected;
                return this;
            }

            /**
             * <p>The maximum lock wait time in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder maxLockTime(Double maxLockTime) {
                this.maxLockTime = maxLockTime;
                return this;
            }

            /**
             * <p>The maximum lock wait time in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0.0</p>
             */
            public Builder maxLockTimeSeconds(Double maxLockTimeSeconds) {
                this.maxLockTimeSeconds = maxLockTimeSeconds;
                return this;
            }

            /**
             * <p>The maximum number of logical reads.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder maxLogicalIOReads(Long maxLogicalIOReads) {
                this.maxLogicalIOReads = maxLogicalIOReads;
                return this;
            }

            /**
             * <p>The maximum number of physical reads.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder maxPhysicalIOReads(Long maxPhysicalIOReads) {
                this.maxPhysicalIOReads = maxPhysicalIOReads;
                return this;
            }

            /**
             * <p>The maximum query time in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder maxQueryTime(Double maxQueryTime) {
                this.maxQueryTime = maxQueryTime;
                return this;
            }

            /**
             * <p>The maximum query duration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>14.402</p>
             */
            public Builder maxQueryTimeSeconds(Double maxQueryTimeSeconds) {
                this.maxQueryTimeSeconds = maxQueryTimeSeconds;
                return this;
            }

            /**
             * <p>The maximum size of the request, in bytes. This parameter is valid only for Redis.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder maxRequestSize(Double maxRequestSize) {
                this.maxRequestSize = maxRequestSize;
                return this;
            }

            /**
             * <p>The maximum response size, in bytes. This parameter is valid only for Redis.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder maxResponseSize(Double maxResponseSize) {
                this.maxResponseSize = maxResponseSize;
                return this;
            }

            /**
             * <p>The maximum number of returned rows.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maxReturnNum(Long maxReturnNum) {
                this.maxReturnNum = maxReturnNum;
                return this;
            }

            /**
             * <p>The maximum number of rows.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxRows(Long maxRows) {
                this.maxRows = maxRows;
                return this;
            }

            /**
             * <p>The maximum number of affected rows.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder maxRowsCountAffected(Long maxRowsCountAffected) {
                this.maxRowsCountAffected = maxRowsCountAffected;
                return this;
            }

            /**
             * <p>The maximum number of scanned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>318613</p>
             */
            public Builder maxRowsExamined(Long maxRowsExamined) {
                this.maxRowsExamined = maxRowsExamined;
                return this;
            }

            /**
             * <p>The maximum number of returned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>256</p>
             */
            public Builder maxRowsSent(Long maxRowsSent) {
                this.maxRowsSent = maxRowsSent;
                return this;
            }

            /**
             * <p>The maximum execution duration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder maxRt(Double maxRt) {
                this.maxRt = maxRt;
                return this;
            }

            /**
             * <p>The maximum number of requests.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxScnt(Long maxScnt) {
                this.maxScnt = maxScnt;
                return this;
            }

            /**
             * <p>The namespace.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>database.collection</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            /**
             * <p>The node type.</p>
             * <blockquote>
             * <p>This field is currently supported by ApsaraDB for MongoDB and Tair (Redis OSS-compatible) instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>DLNode</p>
             */
            public Builder nodeType(String nodeType) {
                this.nodeType = nodeType;
                return this;
            }

            /**
             * <p>The operation type.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>Insert</p>
             */
            public Builder opType(String opType) {
                this.opType = opType;
                return this;
            }

            /**
             * <p>The source alias.</p>
             * 
             * <strong>example:</strong>
             * <p>order-1</p>
             */
            public Builder originAlias(String originAlias) {
                this.originAlias = originAlias;
                return this;
            }

            /**
             * <p>The number of physical reads.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder physicalIOReads(Long physicalIOReads) {
                this.physicalIOReads = physicalIOReads;
                return this;
            }

            /**
             * <p>The SQL template.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT b?.id,b?.t?,b?.id,b?.t? FROM testtb? b? JOIN testtb? b? ON b?.id=b?.id WHERE b?.t? LIKE ? ORDER BY b?.id DESC</p>
             */
            public Builder psql(String psql) {
                this.psql = psql;
                return this;
            }

            /**
             * <p>The query ID.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>sq-1pzcdMwRb</p>
             */
            public Builder queryId(String queryId) {
                this.queryId = queryId;
                return this;
            }

            /**
             * <p>The time when the query started. Format: yyyy-MM-dd hh:mm:ss (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>2024-12-25T03:00:00Z</p>
             */
            public Builder queryStartTime(String queryStartTime) {
                this.queryStartTime = queryStartTime;
                return this;
            }

            /**
             * <p>The query execution time threshold, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>89813</p>
             */
            public Builder queryTime(Long queryTime) {
                this.queryTime = queryTime;
                return this;
            }

            /**
             * <p>The proportion of query time.</p>
             * 
             * <strong>example:</strong>
             * <p>0.1018</p>
             */
            public Builder queryTimeRate(Double queryTimeRate) {
                this.queryTimeRate = queryTimeRate;
                return this;
            }

            /**
             * <p>The query duration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>25.472</p>
             */
            public Builder queryTimeSeconds(Double queryTimeSeconds) {
                this.queryTimeSeconds = queryTimeSeconds;
                return this;
            }

            /**
             * <p>The number of returned items.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder returnItemNumbers(String returnItemNumbers) {
                this.returnItemNumbers = returnItemNumbers;
                return this;
            }

            /**
             * <p>The number of returned rows.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder returnNum(Long returnNum) {
                this.returnNum = returnNum;
                return this;
            }

            /**
             * <p>The total number of rows updated or returned by the compute node of a PolarDB-X 2.0 database instance.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for PolarDB-X 2.0 database instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>105</p>
             */
            public Builder rows(Long rows) {
                this.rows = rows;
                return this;
            }

            /**
             * <p>The number of affected rows.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder rowsCountAffected(Long rowsCountAffected) {
                this.rowsCountAffected = rowsCountAffected;
                return this;
            }

            /**
             * <p>The total number of scanned rows.</p>
             * <blockquote>
             * <p>This field is supported by the following databases: ApsaraDB RDS for MySQL, ApsaraDB RDS for PostgreSQL, and PolarDB for MySQL.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>2444081</p>
             */
            public Builder rowsExamined(Long rowsExamined) {
                this.rowsExamined = rowsExamined;
                return this;
            }

            /**
             * <p>The number of returned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>772</p>
             */
            public Builder rowsSent(Long rowsSent) {
                this.rowsSent = rowsSent;
                return this;
            }

            /**
             * <p>The rule ID. For more information, see <a href="https://help.aliyun.com/document_detail/290038.html">Query Governance</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>181**47</p>
             */
            public Builder ruleId(String ruleId) {
                this.ruleId = ruleId;
                return this;
            }

            /**
             * <p>The details of the SQL statement.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT &quot;Hello, World!&quot; FROM DUAL</p>
             */
            public Builder SQLText(String SQLText) {
                this.SQLText = SQLText;
                return this;
            }

            /**
             * <p>The protocol, such as HTTP or HTTPS.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder scheme(String scheme) {
                this.scheme = scheme;
                return this;
            }

            /**
             * <p>The number of requests sent from the compute node (CN) to the data node (DN) in a PolarDB-X 2.0 instance.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for PolarDB-X 2.0 database instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder scnt(Long scnt) {
                this.scnt = scnt;
                return this;
            }

            /**
             * <p>The SQL statement ID.</p>
             * 
             * <strong>example:</strong>
             * <p>2dca88762ec6b3812504ab8a4b******</p>
             */
            public Builder sqlId(String sqlId) {
                this.sqlId = sqlId;
                return this;
            }

            /**
             * <p>The tag.</p>
             */
            public Builder sqlTag(SqlTag sqlTag) {
                this.sqlTag = sqlTag;
                return this;
            }

            /**
             * <p>The type of the SQL statement.</p>
             * 
             * <strong>example:</strong>
             * <p>LOGIN</p>
             */
            public Builder sqlType(String sqlType) {
                this.sqlType = sqlType;
                return this;
            }

            /**
             * <p>The sub-instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>r-8vba51c588ba3a94</p>
             */
            public Builder subInstanceId(String subInstanceId) {
                this.subInstanceId = subInstanceId;
                return this;
            }

            /**
             * <p>The name of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>users\nifconfig\n</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * <p>The thread ID. This parameter is available only for PolarDB for MySQL.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder threadId(String threadId) {
                this.threadId = threadId;
                return this;
            }

            /**
             * <p>The execution time. The time is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1708568930</p>
             */
            public Builder timestamp(Long timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The total number of records. This parameter is valid only for the Redis engine.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            /**
             * <p>The slow log trends.</p>
             */
            public Builder trend(java.util.List<Trend> trend) {
                this.trend = trend;
                return this;
            }

            /**
             * <p>The user.</p>
             * 
             * <strong>example:</strong>
             * <p>user-1</p>
             */
            public Builder user(String user) {
                this.user = user;
                return this;
            }

            public Logs build() {
                return new Logs(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSlowLogStatisticResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogStatisticResponseBody</p>
     */
    public static class DataData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DbInstanceId")
        private Long dbInstanceId;

        @com.aliyun.core.annotation.NameInMap("DbInstanceName")
        private String dbInstanceName;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("ItemsNumbers")
        private Long itemsNumbers;

        @com.aliyun.core.annotation.NameInMap("Logs")
        private java.util.List<Logs> logs;

        @com.aliyun.core.annotation.NameInMap("MaxRecordsPerPage")
        private Integer maxRecordsPerPage;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private String nodeId;

        @com.aliyun.core.annotation.NameInMap("PageNumbers")
        private Integer pageNumbers;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("TotalRecords")
        private Long totalRecords;

        private DataData(Builder builder) {
            this.dbInstanceId = builder.dbInstanceId;
            this.dbInstanceName = builder.dbInstanceName;
            this.endTime = builder.endTime;
            this.itemsNumbers = builder.itemsNumbers;
            this.logs = builder.logs;
            this.maxRecordsPerPage = builder.maxRecordsPerPage;
            this.nodeId = builder.nodeId;
            this.pageNumbers = builder.pageNumbers;
            this.startTime = builder.startTime;
            this.totalRecords = builder.totalRecords;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataData create() {
            return builder().build();
        }

        /**
         * @return dbInstanceId
         */
        public Long getDbInstanceId() {
            return this.dbInstanceId;
        }

        /**
         * @return dbInstanceName
         */
        public String getDbInstanceName() {
            return this.dbInstanceName;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return itemsNumbers
         */
        public Long getItemsNumbers() {
            return this.itemsNumbers;
        }

        /**
         * @return logs
         */
        public java.util.List<Logs> getLogs() {
            return this.logs;
        }

        /**
         * @return maxRecordsPerPage
         */
        public Integer getMaxRecordsPerPage() {
            return this.maxRecordsPerPage;
        }

        /**
         * @return nodeId
         */
        public String getNodeId() {
            return this.nodeId;
        }

        /**
         * @return pageNumbers
         */
        public Integer getPageNumbers() {
            return this.pageNumbers;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        /**
         * @return totalRecords
         */
        public Long getTotalRecords() {
            return this.totalRecords;
        }

        public static final class Builder {
            private Long dbInstanceId; 
            private String dbInstanceName; 
            private String endTime; 
            private Long itemsNumbers; 
            private java.util.List<Logs> logs; 
            private Integer maxRecordsPerPage; 
            private String nodeId; 
            private Integer pageNumbers; 
            private String startTime; 
            private Long totalRecords; 

            private Builder() {
            } 

            private Builder(DataData model) {
                this.dbInstanceId = model.dbInstanceId;
                this.dbInstanceName = model.dbInstanceName;
                this.endTime = model.endTime;
                this.itemsNumbers = model.itemsNumbers;
                this.logs = model.logs;
                this.maxRecordsPerPage = model.maxRecordsPerPage;
                this.nodeId = model.nodeId;
                this.pageNumbers = model.pageNumbers;
                this.startTime = model.startTime;
                this.totalRecords = model.totalRecords;
            } 

            /**
             * <p>The numeric ID of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder dbInstanceId(Long dbInstanceId) {
                this.dbInstanceId = dbInstanceId;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder dbInstanceName(String dbInstanceName) {
                this.dbInstanceName = dbInstanceName;
                return this;
            }

            /**
             * <p>The end time of the query task. The time is a UNIX timestamp in milliseconds.</p>
             * <blockquote>
             * <p>The end time of the query task must be later than the start time.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>2024-08-08T02:15:00Z</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The number of items in the log list on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder itemsNumbers(Long itemsNumbers) {
                this.itemsNumbers = itemsNumbers;
                return this;
            }

            /**
             * <p>The name of the operation object.</p>
             */
            public Builder logs(java.util.List<Logs> logs) {
                this.logs = logs;
                return this;
            }

            /**
             * <p>The maximum number of records per page for the paging query. Valid values: 5 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxRecordsPerPage(Integer maxRecordsPerPage) {
                this.maxRecordsPerPage = maxRecordsPerPage;
                return this;
            }

            /**
             * <p>The node ID.</p>
             * <p>For an ApsaraDB for MongoDB instance, you can specify a node for storage analysis by using this parameter. You can call the <a href="https://help.aliyun.com/document_detail/123802.html">DescribeRoleZoneInfo</a> operation to query the details of each node in the ApsaraDB for MongoDB instance.</p>
             * <ul>
             * <li>If you specify the <strong>InsName</strong> (node ID) of the destination node, such as <code>d-bp1872fa24d5****</code>, the operation analyzes the corresponding hidden node.</li>
             * <li>If you specify the <code>InsName#RoleId</code> of the destination node, such as <code>d-bp1872fa24d5****#299****5</code>, the operation analyzes the specified node.</li>
             * </ul>
             * <blockquote>
             * <p>Notice: For an ApsaraDB for MongoDB replica set instance, if you do not specify this parameter, the operation analyzes the only hidden node by default. For an ApsaraDB for MongoDB sharded cluster instance, specify this parameter to analyze the destination node.</notice></p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>pi-wz99g5rn7w1x8h0sf</p>
             */
            public Builder nodeId(String nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>The page number for the paging query. Pages start from 1. Default value: 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumbers(Integer pageNumbers) {
                this.pageNumbers = pageNumbers;
                return this;
            }

            /**
             * <p>The start time. The time is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-10-08T02:01:00Z</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The total number of records.</p>
             * 
             * <strong>example:</strong>
             * <p>13</p>
             */
            public Builder totalRecords(Long totalRecords) {
                this.totalRecords = totalRecords;
                return this;
            }

            public DataData build() {
                return new DataData(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSlowLogStatisticResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogStatisticResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Data")
        private DataData data;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private Integer errorCode;

        @com.aliyun.core.annotation.NameInMap("IsFinish")
        private Boolean isFinish;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("RequestKey")
        private String requestKey;

        @com.aliyun.core.annotation.NameInMap("ResultId")
        private String resultId;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private Long timestamp;

        private Data(Builder builder) {
            this.data = builder.data;
            this.errorCode = builder.errorCode;
            this.isFinish = builder.isFinish;
            this.message = builder.message;
            this.requestKey = builder.requestKey;
            this.resultId = builder.resultId;
            this.state = builder.state;
            this.timestamp = builder.timestamp;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public DataData getData() {
            return this.data;
        }

        /**
         * @return errorCode
         */
        public Integer getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return isFinish
         */
        public Boolean getIsFinish() {
            return this.isFinish;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return requestKey
         */
        public String getRequestKey() {
            return this.requestKey;
        }

        /**
         * @return resultId
         */
        public String getResultId() {
            return this.resultId;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return timestamp
         */
        public Long getTimestamp() {
            return this.timestamp;
        }

        public static final class Builder {
            private DataData data; 
            private Integer errorCode; 
            private Boolean isFinish; 
            private String message; 
            private String requestKey; 
            private String resultId; 
            private String state; 
            private Long timestamp; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.data = model.data;
                this.errorCode = model.errorCode;
                this.isFinish = model.isFinish;
                this.message = model.message;
                this.requestKey = model.requestKey;
                this.resultId = model.resultId;
                this.state = model.state;
                this.timestamp = model.timestamp;
            } 

            /**
             * <p>The data.</p>
             */
            public Builder data(DataData data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The error code.</p>
             * 
             * <strong>example:</strong>
             * <p>10910</p>
             */
            public Builder errorCode(Integer errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>Indicates whether the task is completed.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isFinish(Boolean isFinish) {
                this.isFinish = isFinish;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>Successful</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The key of the request parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>123456789</p>
             */
            public Builder requestKey(String requestKey) {
                this.requestKey = requestKey;
                return this;
            }

            /**
             * <p>The result ID.</p>
             * 
             * <strong>example:</strong>
             * <p>async__665ee69612f1627c7fd9f3c85075****</p>
             */
            public Builder resultId(String resultId) {
                this.resultId = resultId;
                return this;
            }

            /**
             * <p>The current state. Valid values:</p>
             * <ul>
             * <li><p><strong>RUNNING</strong>: The task is running.</p>
             * </li>
             * <li><p><strong>SUCCESS</strong>: The task is successful.</p>
             * </li>
             * <li><p><strong>FAIL</strong>: The task fails.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The request time. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1735104224250</p>
             */
            public Builder timestamp(Long timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
