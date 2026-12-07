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
 * {@link DescribeSlowLogHistogramAsyncResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSlowLogHistogramAsyncResponseBody</p>
 */
public class DescribeSlowLogHistogramAsyncResponseBody extends TeaModel {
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

    private DescribeSlowLogHistogramAsyncResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSlowLogHistogramAsyncResponseBody create() {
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

        private Builder(DescribeSlowLogHistogramAsyncResponseBody model) {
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
         * <p>The returned histogram data for slow query log statistics.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The message returned.</p>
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
         * <p>B6D17591-B48B-4D31-9CD6-9B9796B2****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The request was successful.</li>
         * <li><strong>false</strong>: The request failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(String success) {
            this.success = success;
            return this;
        }

        public DescribeSlowLogHistogramAsyncResponseBody build() {
            return new DescribeSlowLogHistogramAsyncResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSlowLogHistogramAsyncResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogHistogramAsyncResponseBody</p>
     */
    public static class InsItems extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private java.util.List<Long> count;

        @com.aliyun.core.annotation.NameInMap("InsId")
        private String insId;

        @com.aliyun.core.annotation.NameInMap("InsRole")
        private String insRole;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        private InsItems(Builder builder) {
            this.count = builder.count;
            this.insId = builder.insId;
            this.insRole = builder.insRole;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InsItems create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public java.util.List<Long> getCount() {
            return this.count;
        }

        /**
         * @return insId
         */
        public String getInsId() {
            return this.insId;
        }

        /**
         * @return insRole
         */
        public String getInsRole() {
            return this.insRole;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<Long> count; 
            private String insId; 
            private String insRole; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(InsItems model) {
                this.count = model.count;
                this.insId = model.insId;
                this.insRole = model.insRole;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of executions.</p>
             */
            public Builder count(java.util.List<Long> count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The instance role ID.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>2492</p>
             */
            public Builder insId(String insId) {
                this.insId = insId;
                return this;
            }

            /**
             * <p>The instance role.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>userAdmin</p>
             */
            public Builder insRole(String insRole) {
                this.insRole = insRole;
                return this;
            }

            /**
             * <p>The number of slow query logs on the physical node.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public InsItems build() {
                return new InsItems(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSlowLogHistogramAsyncResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogHistogramAsyncResponseBody</p>
     */
    public static class Item extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private java.util.List<Long> count;

        @com.aliyun.core.annotation.NameInMap("InsItems")
        private java.util.List<InsItems> insItems;

        @com.aliyun.core.annotation.NameInMap("InsRole")
        private String insRole;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private String nodeId;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        private Item(Builder builder) {
            this.count = builder.count;
            this.insItems = builder.insItems;
            this.insRole = builder.insRole;
            this.nodeId = builder.nodeId;
            this.totalCount = builder.totalCount;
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
         * @return insItems
         */
        public java.util.List<InsItems> getInsItems() {
            return this.insItems;
        }

        /**
         * @return insRole
         */
        public String getInsRole() {
            return this.insRole;
        }

        /**
         * @return nodeId
         */
        public String getNodeId() {
            return this.nodeId;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<Long> count; 
            private java.util.List<InsItems> insItems; 
            private String insRole; 
            private String nodeId; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Item model) {
                this.count = model.count;
                this.insItems = model.insItems;
                this.insRole = model.insRole;
                this.nodeId = model.nodeId;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of slow query logs.</p>
             */
            public Builder count(java.util.List<Long> count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The trend metrics.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             */
            public Builder insItems(java.util.List<InsItems> insItems) {
                this.insItems = insItems;
                return this;
            }

            /**
             * <p>The instance role.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>userAdmin</p>
             */
            public Builder insRole(String insRole) {
                this.insRole = insRole;
                return this;
            }

            /**
             * <p>The node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>r-bp1hi0wg57s3n0i3n8-db-0</p>
             */
            public Builder nodeId(String nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>The total number of slow query logs.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Item build() {
                return new Item(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSlowLogHistogramAsyncResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogHistogramAsyncResponseBody</p>
     */
    public static class DataData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AvgCPUTime")
        private java.util.List<Double> avgCPUTime;

        @com.aliyun.core.annotation.NameInMap("AvgDocExamined")
        private java.util.List<Double> avgDocExamined;

        @com.aliyun.core.annotation.NameInMap("AvgFrows")
        private java.util.List<Double> avgFrows;

        @com.aliyun.core.annotation.NameInMap("AvgIOWrites")
        private java.util.List<Double> avgIOWrites;

        @com.aliyun.core.annotation.NameInMap("AvgKeysExamined")
        private java.util.List<Double> avgKeysExamined;

        @com.aliyun.core.annotation.NameInMap("AvgLastRowsCountAffected")
        private java.util.List<Double> avgLastRowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("AvgLockTime")
        private java.util.List<Double> avgLockTime;

        @com.aliyun.core.annotation.NameInMap("AvgLogicalIOReads")
        private java.util.List<Double> avgLogicalIOReads;

        @com.aliyun.core.annotation.NameInMap("AvgPhysicalIOReads")
        private java.util.List<Double> avgPhysicalIOReads;

        @com.aliyun.core.annotation.NameInMap("AvgReturnNum")
        private java.util.List<Double> avgReturnNum;

        @com.aliyun.core.annotation.NameInMap("AvgRows")
        private java.util.List<Double> avgRows;

        @com.aliyun.core.annotation.NameInMap("AvgRowsCountAffected")
        private java.util.List<Double> avgRowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("AvgRowsExamined")
        private java.util.List<Double> avgRowsExamined;

        @com.aliyun.core.annotation.NameInMap("AvgRowsSent")
        private java.util.List<Double> avgRowsSent;

        @com.aliyun.core.annotation.NameInMap("AvgRt")
        private java.util.List<Double> avgRt;

        @com.aliyun.core.annotation.NameInMap("AvgScnt")
        private java.util.List<Double> avgScnt;

        @com.aliyun.core.annotation.NameInMap("CPUTime")
        private java.util.List<Double> CPUTime;

        @com.aliyun.core.annotation.NameInMap("Count")
        private java.util.List<Long> count;

        @com.aliyun.core.annotation.NameInMap("DocExamined")
        private java.util.List<Long> docExamined;

        @com.aliyun.core.annotation.NameInMap("Frows")
        private java.util.List<Long> frows;

        @com.aliyun.core.annotation.NameInMap("IOWrites")
        private java.util.List<Long> IOWrites;

        @com.aliyun.core.annotation.NameInMap("Item")
        private java.util.List<Item> item;

        @com.aliyun.core.annotation.NameInMap("KeysExamined")
        private java.util.List<Long> keysExamined;

        @com.aliyun.core.annotation.NameInMap("LastRowsCountAffected")
        private java.util.List<Long> lastRowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("LockTime")
        private java.util.List<Double> lockTime;

        @com.aliyun.core.annotation.NameInMap("LogicalIOReads")
        private java.util.List<Long> logicalIOReads;

        @com.aliyun.core.annotation.NameInMap("MaxCPUTime")
        private java.util.List<Double> maxCPUTime;

        @com.aliyun.core.annotation.NameInMap("MaxDocExamined")
        private java.util.List<Long> maxDocExamined;

        @com.aliyun.core.annotation.NameInMap("MaxFrows")
        private java.util.List<Long> maxFrows;

        @com.aliyun.core.annotation.NameInMap("MaxIOWrites")
        private java.util.List<Long> maxIOWrites;

        @com.aliyun.core.annotation.NameInMap("MaxKeysExamined")
        private java.util.List<Long> maxKeysExamined;

        @com.aliyun.core.annotation.NameInMap("MaxLastRowsCountAffected")
        private java.util.List<Long> maxLastRowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("MaxLockTime")
        private java.util.List<Double> maxLockTime;

        @com.aliyun.core.annotation.NameInMap("MaxLogicalIOReads")
        private java.util.List<Long> maxLogicalIOReads;

        @com.aliyun.core.annotation.NameInMap("MaxPhysicalIOReads")
        private java.util.List<Long> maxPhysicalIOReads;

        @com.aliyun.core.annotation.NameInMap("MaxReturnNum")
        private java.util.List<Long> maxReturnNum;

        @com.aliyun.core.annotation.NameInMap("MaxRows")
        private java.util.List<Long> maxRows;

        @com.aliyun.core.annotation.NameInMap("MaxRowsCountAffected")
        private java.util.List<Long> maxRowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("MaxRowsExamined")
        private java.util.List<Long> maxRowsExamined;

        @com.aliyun.core.annotation.NameInMap("MaxRowsSent")
        private java.util.List<Long> maxRowsSent;

        @com.aliyun.core.annotation.NameInMap("MaxRt")
        private java.util.List<Double> maxRt;

        @com.aliyun.core.annotation.NameInMap("MaxScnt")
        private java.util.List<Long> maxScnt;

        @com.aliyun.core.annotation.NameInMap("PhysicalIOReads")
        private java.util.List<Long> physicalIOReads;

        @com.aliyun.core.annotation.NameInMap("ReturnNum")
        private java.util.List<Long> returnNum;

        @com.aliyun.core.annotation.NameInMap("Rows")
        private java.util.List<Long> rows;

        @com.aliyun.core.annotation.NameInMap("RowsCountAffected")
        private java.util.List<Long> rowsCountAffected;

        @com.aliyun.core.annotation.NameInMap("RowsExamined")
        private java.util.List<Long> rowsExamined;

        @com.aliyun.core.annotation.NameInMap("RowsSent")
        private java.util.List<Long> rowsSent;

        @com.aliyun.core.annotation.NameInMap("Rt")
        private java.util.List<Double> rt;

        @com.aliyun.core.annotation.NameInMap("Scnt")
        private java.util.List<Long> scnt;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Long total;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        @com.aliyun.core.annotation.NameInMap("Ts")
        private java.util.List<Long> ts;

        @com.aliyun.core.annotation.NameInMap("TsEnd")
        private java.util.List<Long> tsEnd;

        private DataData(Builder builder) {
            this.avgCPUTime = builder.avgCPUTime;
            this.avgDocExamined = builder.avgDocExamined;
            this.avgFrows = builder.avgFrows;
            this.avgIOWrites = builder.avgIOWrites;
            this.avgKeysExamined = builder.avgKeysExamined;
            this.avgLastRowsCountAffected = builder.avgLastRowsCountAffected;
            this.avgLockTime = builder.avgLockTime;
            this.avgLogicalIOReads = builder.avgLogicalIOReads;
            this.avgPhysicalIOReads = builder.avgPhysicalIOReads;
            this.avgReturnNum = builder.avgReturnNum;
            this.avgRows = builder.avgRows;
            this.avgRowsCountAffected = builder.avgRowsCountAffected;
            this.avgRowsExamined = builder.avgRowsExamined;
            this.avgRowsSent = builder.avgRowsSent;
            this.avgRt = builder.avgRt;
            this.avgScnt = builder.avgScnt;
            this.CPUTime = builder.CPUTime;
            this.count = builder.count;
            this.docExamined = builder.docExamined;
            this.frows = builder.frows;
            this.IOWrites = builder.IOWrites;
            this.item = builder.item;
            this.keysExamined = builder.keysExamined;
            this.lastRowsCountAffected = builder.lastRowsCountAffected;
            this.lockTime = builder.lockTime;
            this.logicalIOReads = builder.logicalIOReads;
            this.maxCPUTime = builder.maxCPUTime;
            this.maxDocExamined = builder.maxDocExamined;
            this.maxFrows = builder.maxFrows;
            this.maxIOWrites = builder.maxIOWrites;
            this.maxKeysExamined = builder.maxKeysExamined;
            this.maxLastRowsCountAffected = builder.maxLastRowsCountAffected;
            this.maxLockTime = builder.maxLockTime;
            this.maxLogicalIOReads = builder.maxLogicalIOReads;
            this.maxPhysicalIOReads = builder.maxPhysicalIOReads;
            this.maxReturnNum = builder.maxReturnNum;
            this.maxRows = builder.maxRows;
            this.maxRowsCountAffected = builder.maxRowsCountAffected;
            this.maxRowsExamined = builder.maxRowsExamined;
            this.maxRowsSent = builder.maxRowsSent;
            this.maxRt = builder.maxRt;
            this.maxScnt = builder.maxScnt;
            this.physicalIOReads = builder.physicalIOReads;
            this.returnNum = builder.returnNum;
            this.rows = builder.rows;
            this.rowsCountAffected = builder.rowsCountAffected;
            this.rowsExamined = builder.rowsExamined;
            this.rowsSent = builder.rowsSent;
            this.rt = builder.rt;
            this.scnt = builder.scnt;
            this.total = builder.total;
            this.totalCount = builder.totalCount;
            this.ts = builder.ts;
            this.tsEnd = builder.tsEnd;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataData create() {
            return builder().build();
        }

        /**
         * @return avgCPUTime
         */
        public java.util.List<Double> getAvgCPUTime() {
            return this.avgCPUTime;
        }

        /**
         * @return avgDocExamined
         */
        public java.util.List<Double> getAvgDocExamined() {
            return this.avgDocExamined;
        }

        /**
         * @return avgFrows
         */
        public java.util.List<Double> getAvgFrows() {
            return this.avgFrows;
        }

        /**
         * @return avgIOWrites
         */
        public java.util.List<Double> getAvgIOWrites() {
            return this.avgIOWrites;
        }

        /**
         * @return avgKeysExamined
         */
        public java.util.List<Double> getAvgKeysExamined() {
            return this.avgKeysExamined;
        }

        /**
         * @return avgLastRowsCountAffected
         */
        public java.util.List<Double> getAvgLastRowsCountAffected() {
            return this.avgLastRowsCountAffected;
        }

        /**
         * @return avgLockTime
         */
        public java.util.List<Double> getAvgLockTime() {
            return this.avgLockTime;
        }

        /**
         * @return avgLogicalIOReads
         */
        public java.util.List<Double> getAvgLogicalIOReads() {
            return this.avgLogicalIOReads;
        }

        /**
         * @return avgPhysicalIOReads
         */
        public java.util.List<Double> getAvgPhysicalIOReads() {
            return this.avgPhysicalIOReads;
        }

        /**
         * @return avgReturnNum
         */
        public java.util.List<Double> getAvgReturnNum() {
            return this.avgReturnNum;
        }

        /**
         * @return avgRows
         */
        public java.util.List<Double> getAvgRows() {
            return this.avgRows;
        }

        /**
         * @return avgRowsCountAffected
         */
        public java.util.List<Double> getAvgRowsCountAffected() {
            return this.avgRowsCountAffected;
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
         * @return avgScnt
         */
        public java.util.List<Double> getAvgScnt() {
            return this.avgScnt;
        }

        /**
         * @return CPUTime
         */
        public java.util.List<Double> getCPUTime() {
            return this.CPUTime;
        }

        /**
         * @return count
         */
        public java.util.List<Long> getCount() {
            return this.count;
        }

        /**
         * @return docExamined
         */
        public java.util.List<Long> getDocExamined() {
            return this.docExamined;
        }

        /**
         * @return frows
         */
        public java.util.List<Long> getFrows() {
            return this.frows;
        }

        /**
         * @return IOWrites
         */
        public java.util.List<Long> getIOWrites() {
            return this.IOWrites;
        }

        /**
         * @return item
         */
        public java.util.List<Item> getItem() {
            return this.item;
        }

        /**
         * @return keysExamined
         */
        public java.util.List<Long> getKeysExamined() {
            return this.keysExamined;
        }

        /**
         * @return lastRowsCountAffected
         */
        public java.util.List<Long> getLastRowsCountAffected() {
            return this.lastRowsCountAffected;
        }

        /**
         * @return lockTime
         */
        public java.util.List<Double> getLockTime() {
            return this.lockTime;
        }

        /**
         * @return logicalIOReads
         */
        public java.util.List<Long> getLogicalIOReads() {
            return this.logicalIOReads;
        }

        /**
         * @return maxCPUTime
         */
        public java.util.List<Double> getMaxCPUTime() {
            return this.maxCPUTime;
        }

        /**
         * @return maxDocExamined
         */
        public java.util.List<Long> getMaxDocExamined() {
            return this.maxDocExamined;
        }

        /**
         * @return maxFrows
         */
        public java.util.List<Long> getMaxFrows() {
            return this.maxFrows;
        }

        /**
         * @return maxIOWrites
         */
        public java.util.List<Long> getMaxIOWrites() {
            return this.maxIOWrites;
        }

        /**
         * @return maxKeysExamined
         */
        public java.util.List<Long> getMaxKeysExamined() {
            return this.maxKeysExamined;
        }

        /**
         * @return maxLastRowsCountAffected
         */
        public java.util.List<Long> getMaxLastRowsCountAffected() {
            return this.maxLastRowsCountAffected;
        }

        /**
         * @return maxLockTime
         */
        public java.util.List<Double> getMaxLockTime() {
            return this.maxLockTime;
        }

        /**
         * @return maxLogicalIOReads
         */
        public java.util.List<Long> getMaxLogicalIOReads() {
            return this.maxLogicalIOReads;
        }

        /**
         * @return maxPhysicalIOReads
         */
        public java.util.List<Long> getMaxPhysicalIOReads() {
            return this.maxPhysicalIOReads;
        }

        /**
         * @return maxReturnNum
         */
        public java.util.List<Long> getMaxReturnNum() {
            return this.maxReturnNum;
        }

        /**
         * @return maxRows
         */
        public java.util.List<Long> getMaxRows() {
            return this.maxRows;
        }

        /**
         * @return maxRowsCountAffected
         */
        public java.util.List<Long> getMaxRowsCountAffected() {
            return this.maxRowsCountAffected;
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
         * @return maxScnt
         */
        public java.util.List<Long> getMaxScnt() {
            return this.maxScnt;
        }

        /**
         * @return physicalIOReads
         */
        public java.util.List<Long> getPhysicalIOReads() {
            return this.physicalIOReads;
        }

        /**
         * @return returnNum
         */
        public java.util.List<Long> getReturnNum() {
            return this.returnNum;
        }

        /**
         * @return rows
         */
        public java.util.List<Long> getRows() {
            return this.rows;
        }

        /**
         * @return rowsCountAffected
         */
        public java.util.List<Long> getRowsCountAffected() {
            return this.rowsCountAffected;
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
         * @return scnt
         */
        public java.util.List<Long> getScnt() {
            return this.scnt;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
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
            private java.util.List<Double> avgCPUTime; 
            private java.util.List<Double> avgDocExamined; 
            private java.util.List<Double> avgFrows; 
            private java.util.List<Double> avgIOWrites; 
            private java.util.List<Double> avgKeysExamined; 
            private java.util.List<Double> avgLastRowsCountAffected; 
            private java.util.List<Double> avgLockTime; 
            private java.util.List<Double> avgLogicalIOReads; 
            private java.util.List<Double> avgPhysicalIOReads; 
            private java.util.List<Double> avgReturnNum; 
            private java.util.List<Double> avgRows; 
            private java.util.List<Double> avgRowsCountAffected; 
            private java.util.List<Double> avgRowsExamined; 
            private java.util.List<Double> avgRowsSent; 
            private java.util.List<Double> avgRt; 
            private java.util.List<Double> avgScnt; 
            private java.util.List<Double> CPUTime; 
            private java.util.List<Long> count; 
            private java.util.List<Long> docExamined; 
            private java.util.List<Long> frows; 
            private java.util.List<Long> IOWrites; 
            private java.util.List<Item> item; 
            private java.util.List<Long> keysExamined; 
            private java.util.List<Long> lastRowsCountAffected; 
            private java.util.List<Double> lockTime; 
            private java.util.List<Long> logicalIOReads; 
            private java.util.List<Double> maxCPUTime; 
            private java.util.List<Long> maxDocExamined; 
            private java.util.List<Long> maxFrows; 
            private java.util.List<Long> maxIOWrites; 
            private java.util.List<Long> maxKeysExamined; 
            private java.util.List<Long> maxLastRowsCountAffected; 
            private java.util.List<Double> maxLockTime; 
            private java.util.List<Long> maxLogicalIOReads; 
            private java.util.List<Long> maxPhysicalIOReads; 
            private java.util.List<Long> maxReturnNum; 
            private java.util.List<Long> maxRows; 
            private java.util.List<Long> maxRowsCountAffected; 
            private java.util.List<Long> maxRowsExamined; 
            private java.util.List<Long> maxRowsSent; 
            private java.util.List<Double> maxRt; 
            private java.util.List<Long> maxScnt; 
            private java.util.List<Long> physicalIOReads; 
            private java.util.List<Long> returnNum; 
            private java.util.List<Long> rows; 
            private java.util.List<Long> rowsCountAffected; 
            private java.util.List<Long> rowsExamined; 
            private java.util.List<Long> rowsSent; 
            private java.util.List<Double> rt; 
            private java.util.List<Long> scnt; 
            private Long total; 
            private Long totalCount; 
            private java.util.List<Long> ts; 
            private java.util.List<Long> tsEnd; 

            private Builder() {
            } 

            private Builder(DataData model) {
                this.avgCPUTime = model.avgCPUTime;
                this.avgDocExamined = model.avgDocExamined;
                this.avgFrows = model.avgFrows;
                this.avgIOWrites = model.avgIOWrites;
                this.avgKeysExamined = model.avgKeysExamined;
                this.avgLastRowsCountAffected = model.avgLastRowsCountAffected;
                this.avgLockTime = model.avgLockTime;
                this.avgLogicalIOReads = model.avgLogicalIOReads;
                this.avgPhysicalIOReads = model.avgPhysicalIOReads;
                this.avgReturnNum = model.avgReturnNum;
                this.avgRows = model.avgRows;
                this.avgRowsCountAffected = model.avgRowsCountAffected;
                this.avgRowsExamined = model.avgRowsExamined;
                this.avgRowsSent = model.avgRowsSent;
                this.avgRt = model.avgRt;
                this.avgScnt = model.avgScnt;
                this.CPUTime = model.CPUTime;
                this.count = model.count;
                this.docExamined = model.docExamined;
                this.frows = model.frows;
                this.IOWrites = model.IOWrites;
                this.item = model.item;
                this.keysExamined = model.keysExamined;
                this.lastRowsCountAffected = model.lastRowsCountAffected;
                this.lockTime = model.lockTime;
                this.logicalIOReads = model.logicalIOReads;
                this.maxCPUTime = model.maxCPUTime;
                this.maxDocExamined = model.maxDocExamined;
                this.maxFrows = model.maxFrows;
                this.maxIOWrites = model.maxIOWrites;
                this.maxKeysExamined = model.maxKeysExamined;
                this.maxLastRowsCountAffected = model.maxLastRowsCountAffected;
                this.maxLockTime = model.maxLockTime;
                this.maxLogicalIOReads = model.maxLogicalIOReads;
                this.maxPhysicalIOReads = model.maxPhysicalIOReads;
                this.maxReturnNum = model.maxReturnNum;
                this.maxRows = model.maxRows;
                this.maxRowsCountAffected = model.maxRowsCountAffected;
                this.maxRowsExamined = model.maxRowsExamined;
                this.maxRowsSent = model.maxRowsSent;
                this.maxRt = model.maxRt;
                this.maxScnt = model.maxScnt;
                this.physicalIOReads = model.physicalIOReads;
                this.returnNum = model.returnNum;
                this.rows = model.rows;
                this.rowsCountAffected = model.rowsCountAffected;
                this.rowsExamined = model.rowsExamined;
                this.rowsSent = model.rowsSent;
                this.rt = model.rt;
                this.scnt = model.scnt;
                this.total = model.total;
                this.totalCount = model.totalCount;
                this.ts = model.ts;
                this.tsEnd = model.tsEnd;
            } 

            /**
             * <p>The average CPU time. Unit: seconds.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[2.306, 1.141, 0.0, 4.538, 1.247, 0.0]</p>
             */
            public Builder avgCPUTime(java.util.List<Double> avgCPUTime) {
                this.avgCPUTime = avgCPUTime;
                return this;
            }

            /**
             * <p>The average number of scanned documents.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[128.0, 0.0, 256.0, 25878.75, 192.0, 72.7778]</p>
             */
            public Builder avgDocExamined(java.util.List<Double> avgDocExamined) {
                this.avgDocExamined = avgDocExamined;
                return this;
            }

            /**
             * <p>The average number of pulled rows.</p>
             */
            public Builder avgFrows(java.util.List<Double> avgFrows) {
                this.avgFrows = avgFrows;
                return this;
            }

            /**
             * <p>The average number of I/O writes.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[384, 256, 0, 207030, 4, 256]</p>
             */
            public Builder avgIOWrites(java.util.List<Double> avgIOWrites) {
                this.avgIOWrites = avgIOWrites;
                return this;
            }

            /**
             * <p>The average number of scanned index keys.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[128.0, 0.0, 256.0, 25878.75, 192.0, 72.7778]</p>
             */
            public Builder avgKeysExamined(java.util.List<Double> avgKeysExamined) {
                this.avgKeysExamined = avgKeysExamined;
                return this;
            }

            /**
             * <p>The average number of rows affected by the last statement.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[1.593, 2.306, 1.141, 0.0, 1.5127, 1.247]</p>
             */
            public Builder avgLastRowsCountAffected(java.util.List<Double> avgLastRowsCountAffected) {
                this.avgLastRowsCountAffected = avgLastRowsCountAffected;
                return this;
            }

            /**
             * <p>The average lock wait time, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>[1.051, 0.0, 0.3357, 0.755, 0.324, 0.814]</p>
             */
            public Builder avgLockTime(java.util.List<Double> avgLockTime) {
                this.avgLockTime = avgLockTime;
                return this;
            }

            /**
             * <p>The average number of logical reads.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[1.593, 2.306, 1.141, 0.0, 1.5127, 1.247]</p>
             */
            public Builder avgLogicalIOReads(java.util.List<Double> avgLogicalIOReads) {
                this.avgLogicalIOReads = avgLogicalIOReads;
                return this;
            }

            /**
             * <p>The average number of physical reads.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[128.0, 0.0, 256.0, 25878.75, 192.0, 72.7778]</p>
             */
            public Builder avgPhysicalIOReads(java.util.List<Double> avgPhysicalIOReads) {
                this.avgPhysicalIOReads = avgPhysicalIOReads;
                return this;
            }

            /**
             * <p>The average number of returned rows.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[128.0, 0.0, 256.0, 25878.75, 192.0, 72.7778]</p>
             */
            public Builder avgReturnNum(java.util.List<Double> avgReturnNum) {
                this.avgReturnNum = avgReturnNum;
                return this;
            }

            /**
             * <p>The average number of rows.</p>
             */
            public Builder avgRows(java.util.List<Double> avgRows) {
                this.avgRows = avgRows;
                return this;
            }

            /**
             * <p>The average number of affected rows.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[1.593, 2.306, 1.141, 14.115, 0.0, 1.783, 0.0, 1.972]</p>
             */
            public Builder avgRowsCountAffected(java.util.List<Double> avgRowsCountAffected) {
                this.avgRowsCountAffected = avgRowsCountAffected;
                return this;
            }

            /**
             * <p>The average number of scanned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>[256.0, 256.3333, 512.0, 370860.1111, 0.0, 1.0]</p>
             */
            public Builder avgRowsExamined(java.util.List<Double> avgRowsExamined) {
                this.avgRowsExamined = avgRowsExamined;
                return this;
            }

            /**
             * <p>The average number of returned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>[128.0, 0.0, 256.0, 25878.75, 192.0, 72.7778]</p>
             */
            public Builder avgRowsSent(java.util.List<Double> avgRowsSent) {
                this.avgRowsSent = avgRowsSent;
                return this;
            }

            /**
             * <p>The average execution duration.</p>
             * 
             * <strong>example:</strong>
             * <p>[1.593, 2.306, 1.141, 0.0, 1.5127, 1.247]</p>
             */
            public Builder avgRt(java.util.List<Double> avgRt) {
                this.avgRt = avgRt;
                return this;
            }

            /**
             * <p>The average number of requests.</p>
             */
            public Builder avgScnt(java.util.List<Double> avgScnt) {
                this.avgScnt = avgScnt;
                return this;
            }

            /**
             * <p>The CPU time. Unit: seconds.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[1.051, 1.007, 0.755, 0.0, 0.05, 0.656]</p>
             */
            public Builder CPUTime(java.util.List<Double> CPUTime) {
                this.CPUTime = CPUTime;
                return this;
            }

            /**
             * <p>The trend of the number of slow query logs.</p>
             */
            public Builder count(java.util.List<Long> count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The number of scanned documents.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[256, 207023, 0, 128, 0, 0]</p>
             */
            public Builder docExamined(java.util.List<Long> docExamined) {
                this.docExamined = docExamined;
                return this;
            }

            /**
             * <p>The number of rows pulled by the compute nodes (CN) of a PolarDB-X 2.0 database.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB for PolarDB-X 2.0 database instances.</p>
             * </blockquote>
             */
            public Builder frows(java.util.List<Long> frows) {
                this.frows = frows;
                return this;
            }

            /**
             * <p>The number of I/O writes.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[256, 207023, 0, 128, 0, 0]</p>
             */
            public Builder IOWrites(java.util.List<Long> IOWrites) {
                this.IOWrites = IOWrites;
                return this;
            }

            /**
             * <p>The trend metrics.</p>
             */
            public Builder item(java.util.List<Item> item) {
                this.item = item;
                return this;
            }

            /**
             * <p>The number of scanned index keys.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[384, 256, 0, 207030, 4, 256]</p>
             */
            public Builder keysExamined(java.util.List<Long> keysExamined) {
                this.keysExamined = keysExamined;
                return this;
            }

            /**
             * <p>The number of rows affected by the last statement.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[256, 207023, 0, 128, 0, 0]</p>
             */
            public Builder lastRowsCountAffected(java.util.List<Long> lastRowsCountAffected) {
                this.lastRowsCountAffected = lastRowsCountAffected;
                return this;
            }

            /**
             * <p>The total lock wait time, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>[1.051, 1.007, 0.0, 0.755, 0.096, 0.0]</p>
             */
            public Builder lockTime(java.util.List<Double> lockTime) {
                this.lockTime = lockTime;
                return this;
            }

            /**
             * <p>The number of logical reads.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[384, 256, 0, 207030, 4, 256]</p>
             */
            public Builder logicalIOReads(java.util.List<Long> logicalIOReads) {
                this.logicalIOReads = logicalIOReads;
                return this;
            }

            /**
             * <p>The maximum CPU time. Unit: seconds.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[2.306, 1.141, 0.0, 4.538, 1.247, 0.0]</p>
             */
            public Builder maxCPUTime(java.util.List<Double> maxCPUTime) {
                this.maxCPUTime = maxCPUTime;
                return this;
            }

            /**
             * <p>The maximum number of scanned documents.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[256, 207023, 0, 128, 0, 0]</p>
             */
            public Builder maxDocExamined(java.util.List<Long> maxDocExamined) {
                this.maxDocExamined = maxDocExamined;
                return this;
            }

            /**
             * <p>The maximum number of pulled rows.</p>
             */
            public Builder maxFrows(java.util.List<Long> maxFrows) {
                this.maxFrows = maxFrows;
                return this;
            }

            /**
             * <p>The maximum number of I/O writes.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[256, 1, 512, 0, 1476678, 24430]</p>
             */
            public Builder maxIOWrites(java.util.List<Long> maxIOWrites) {
                this.maxIOWrites = maxIOWrites;
                return this;
            }

            /**
             * <p>The maximum number of scanned index keys.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[384, 256, 0, 207030, 4, 256]</p>
             */
            public Builder maxKeysExamined(java.util.List<Long> maxKeysExamined) {
                this.maxKeysExamined = maxKeysExamined;
                return this;
            }

            /**
             * <p>The maximum number of rows affected by the last statement.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[1, 1, 3, 1, 2, 3]</p>
             */
            public Builder maxLastRowsCountAffected(java.util.List<Long> maxLastRowsCountAffected) {
                this.maxLastRowsCountAffected = maxLastRowsCountAffected;
                return this;
            }

            /**
             * <p>The maximum lock wait time, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>[1.051, 1.007, 0.755, 0.0, 0.05, 0.656]</p>
             */
            public Builder maxLockTime(java.util.List<Double> maxLockTime) {
                this.maxLockTime = maxLockTime;
                return this;
            }

            /**
             * <p>The maximum number of logical reads.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[124, 2, 24, 251, 191, 721]</p>
             */
            public Builder maxLogicalIOReads(java.util.List<Long> maxLogicalIOReads) {
                this.maxLogicalIOReads = maxLogicalIOReads;
                return this;
            }

            /**
             * <p>The maximum number of physical reads.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[314, 242, 114, 351, 191, 721]</p>
             */
            public Builder maxPhysicalIOReads(java.util.List<Long> maxPhysicalIOReads) {
                this.maxPhysicalIOReads = maxPhysicalIOReads;
                return this;
            }

            /**
             * <p>The maximum number of returned rows.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[256, 207023, 0, 128, 0, 0]</p>
             */
            public Builder maxReturnNum(java.util.List<Long> maxReturnNum) {
                this.maxReturnNum = maxReturnNum;
                return this;
            }

            /**
             * <p>The maximum number of rows.</p>
             */
            public Builder maxRows(java.util.List<Long> maxRows) {
                this.maxRows = maxRows;
                return this;
            }

            /**
             * <p>The maximum number of affected rows.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[714, 442, 314, 151, 291, 521]</p>
             */
            public Builder maxRowsCountAffected(java.util.List<Long> maxRowsCountAffected) {
                this.maxRowsCountAffected = maxRowsCountAffected;
                return this;
            }

            /**
             * <p>The maximum number of scanned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>[256, 1, 512, 0, 1476678, 24430]</p>
             */
            public Builder maxRowsExamined(java.util.List<Long> maxRowsExamined) {
                this.maxRowsExamined = maxRowsExamined;
                return this;
            }

            /**
             * <p>The maximum number of returned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>[256, 207023, 0, 128, 0, 0]</p>
             */
            public Builder maxRowsSent(java.util.List<Long> maxRowsSent) {
                this.maxRowsSent = maxRowsSent;
                return this;
            }

            /**
             * <p>The maximum execution duration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>[1.593, 2.306, 1.141, 14.115, 0.0, 1.972]</p>
             */
            public Builder maxRt(java.util.List<Double> maxRt) {
                this.maxRt = maxRt;
                return this;
            }

            /**
             * <p>The maximum number of requests.</p>
             */
            public Builder maxScnt(java.util.List<Long> maxScnt) {
                this.maxScnt = maxScnt;
                return this;
            }

            /**
             * <p>The number of physical reads.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[324, 22, 254, 251, 191, 721]</p>
             */
            public Builder physicalIOReads(java.util.List<Long> physicalIOReads) {
                this.physicalIOReads = physicalIOReads;
                return this;
            }

            /**
             * <p>The number of returned rows.</p>
             * <blockquote>
             * <p>Supported only by ApsaraDB for MongoDB instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[256, 207023, 0, 128, 0, 0]</p>
             */
            public Builder returnNum(java.util.List<Long> returnNum) {
                this.returnNum = returnNum;
                return this;
            }

            /**
             * <p>The total number of rows updated or returned by the compute nodes of a PolarDB-X 2.0 database instance.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB for PolarDB-X 2.0 database instances.</p>
             * </blockquote>
             */
            public Builder rows(java.util.List<Long> rows) {
                this.rows = rows;
                return this;
            }

            /**
             * <p>The number of affected rows.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB RDS for SQL Server instances.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[34, 42, 14, 51, 91, 71]</p>
             */
            public Builder rowsCountAffected(java.util.List<Long> rowsCountAffected) {
                this.rowsCountAffected = rowsCountAffected;
                return this;
            }

            /**
             * <p>The total number of scanned rows.</p>
             * <blockquote>
             * <p>This field is currently supported by the following databases: ApsaraDB RDS for MySQL, ApsaraDB RDS for PostgreSQL, and PolarDB for MySQL.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>[256, 1, 512, 0, 1476678, 24430]</p>
             */
            public Builder rowsExamined(java.util.List<Long> rowsExamined) {
                this.rowsExamined = rowsExamined;
                return this;
            }

            /**
             * <p>The number of returned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>[384, 256, 0, 207030, 4, 256]</p>
             */
            public Builder rowsSent(java.util.List<Long> rowsSent) {
                this.rowsSent = rowsSent;
                return this;
            }

            /**
             * <p>The total execution duration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>[2.306, 1.141, 0.0, 4.538, 1.247, 1.972]</p>
             */
            public Builder rt(java.util.List<Double> rt) {
                this.rt = rt;
                return this;
            }

            /**
             * <p>The number of requests sent to data nodes (DN) by the compute nodes (CN) of a PolarDB-X 2.0 database.</p>
             * <blockquote>
             * <p>Supported only for ApsaraDB for PolarDB-X 2.0 database instances.</p>
             * </blockquote>
             */
            public Builder scnt(java.util.List<Long> scnt) {
                this.scnt = scnt;
                return this;
            }

            /**
             * <p>The total number of queried records.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            /**
             * <p>The total number of slow query logs.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            /**
             * <p>This field is used only for relational databases.</p>
             * 
             * <strong>example:</strong>
             * <p>[1735098480000, 1735098540000, 1735098600000, 1735098660000, 1735098720000, 1735098780000]</p>
             */
            public Builder ts(java.util.List<Long> ts) {
                this.ts = ts;
                return this;
            }

            /**
             * <p>Unused. Reserved field.</p>
             */
            public Builder tsEnd(java.util.List<Long> tsEnd) {
                this.tsEnd = tsEnd;
                return this;
            }

            public DataData build() {
                return new DataData(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSlowLogHistogramAsyncResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSlowLogHistogramAsyncResponseBody</p>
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
             * <p>Indicates whether the operation is complete.</p>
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
             * <p>None</p>
             */
            public Builder requestKey(String requestKey) {
                this.requestKey = requestKey;
                return this;
            }

            /**
             * <p>The result ID.</p>
             * 
             * <strong>example:</strong>
             * <p>async__20ee808e72257f16a4fe024057ca****</p>
             */
            public Builder resultId(String resultId) {
                this.resultId = resultId;
                return this;
            }

            /**
             * <p>The current state. Valid values:</p>
             * <ul>
             * <li><strong>RUNNING</strong>: Running.</li>
             * <li><strong>SUCCESS</strong>: Successful.</li>
             * <li><strong>FAIL</strong>: Failed.</li>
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
             * <p>1645668213000</p>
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
