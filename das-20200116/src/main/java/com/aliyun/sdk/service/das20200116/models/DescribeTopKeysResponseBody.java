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
 * {@link DescribeTopKeysResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeTopKeysResponseBody</p>
 */
public class DescribeTopKeysResponseBody extends TeaModel {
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

    private DescribeTopKeysResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeTopKeysResponseBody create() {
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

        private Builder(DescribeTopKeysResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * Code.
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * Message.
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Success.
         */
        public Builder success(String success) {
            this.success = success;
            return this;
        }

        public DescribeTopKeysResponseBody build() {
            return new DescribeTopKeysResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeTopKeysResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeTopKeysResponseBody</p>
     */
    public static class List extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BlocksRead")
        private Long blocksRead;

        @com.aliyun.core.annotation.NameInMap("ClientAddress")
        private String clientAddress;

        @com.aliyun.core.annotation.NameInMap("ClientVersion")
        private String clientVersion;

        @com.aliyun.core.annotation.NameInMap("ExecuteTime")
        private String executeTime;

        @com.aliyun.core.annotation.NameInMap("Method")
        private String method;

        @com.aliyun.core.annotation.NameInMap("Operation")
        private String operation;

        @com.aliyun.core.annotation.NameInMap("OriginTime")
        private Long originTime;

        @com.aliyun.core.annotation.NameInMap("PrimaryKeys")
        private String primaryKeys;

        @com.aliyun.core.annotation.NameInMap("Qps")
        private Double qps;

        @com.aliyun.core.annotation.NameInMap("Request")
        private String request;

        @com.aliyun.core.annotation.NameInMap("RowKey")
        private String rowKey;

        @com.aliyun.core.annotation.NameInMap("Rt")
        private Double rt;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        @com.aliyun.core.annotation.NameInMap("Throughput")
        private Double throughput;

        private List(Builder builder) {
            this.blocksRead = builder.blocksRead;
            this.clientAddress = builder.clientAddress;
            this.clientVersion = builder.clientVersion;
            this.executeTime = builder.executeTime;
            this.method = builder.method;
            this.operation = builder.operation;
            this.originTime = builder.originTime;
            this.primaryKeys = builder.primaryKeys;
            this.qps = builder.qps;
            this.request = builder.request;
            this.rowKey = builder.rowKey;
            this.rt = builder.rt;
            this.tableName = builder.tableName;
            this.throughput = builder.throughput;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static List create() {
            return builder().build();
        }

        /**
         * @return blocksRead
         */
        public Long getBlocksRead() {
            return this.blocksRead;
        }

        /**
         * @return clientAddress
         */
        public String getClientAddress() {
            return this.clientAddress;
        }

        /**
         * @return clientVersion
         */
        public String getClientVersion() {
            return this.clientVersion;
        }

        /**
         * @return executeTime
         */
        public String getExecuteTime() {
            return this.executeTime;
        }

        /**
         * @return method
         */
        public String getMethod() {
            return this.method;
        }

        /**
         * @return operation
         */
        public String getOperation() {
            return this.operation;
        }

        /**
         * @return originTime
         */
        public Long getOriginTime() {
            return this.originTime;
        }

        /**
         * @return primaryKeys
         */
        public String getPrimaryKeys() {
            return this.primaryKeys;
        }

        /**
         * @return qps
         */
        public Double getQps() {
            return this.qps;
        }

        /**
         * @return request
         */
        public String getRequest() {
            return this.request;
        }

        /**
         * @return rowKey
         */
        public String getRowKey() {
            return this.rowKey;
        }

        /**
         * @return rt
         */
        public Double getRt() {
            return this.rt;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        /**
         * @return throughput
         */
        public Double getThroughput() {
            return this.throughput;
        }

        public static final class Builder {
            private Long blocksRead; 
            private String clientAddress; 
            private String clientVersion; 
            private String executeTime; 
            private String method; 
            private String operation; 
            private Long originTime; 
            private String primaryKeys; 
            private Double qps; 
            private String request; 
            private String rowKey; 
            private Double rt; 
            private String tableName; 
            private Double throughput; 

            private Builder() {
            } 

            private Builder(List model) {
                this.blocksRead = model.blocksRead;
                this.clientAddress = model.clientAddress;
                this.clientVersion = model.clientVersion;
                this.executeTime = model.executeTime;
                this.method = model.method;
                this.operation = model.operation;
                this.originTime = model.originTime;
                this.primaryKeys = model.primaryKeys;
                this.qps = model.qps;
                this.request = model.request;
                this.rowKey = model.rowKey;
                this.rt = model.rt;
                this.tableName = model.tableName;
                this.throughput = model.throughput;
            } 

            /**
             * BlocksRead.
             */
            public Builder blocksRead(Long blocksRead) {
                this.blocksRead = blocksRead;
                return this;
            }

            /**
             * ClientAddress.
             */
            public Builder clientAddress(String clientAddress) {
                this.clientAddress = clientAddress;
                return this;
            }

            /**
             * ClientVersion.
             */
            public Builder clientVersion(String clientVersion) {
                this.clientVersion = clientVersion;
                return this;
            }

            /**
             * ExecuteTime.
             */
            public Builder executeTime(String executeTime) {
                this.executeTime = executeTime;
                return this;
            }

            /**
             * Method.
             */
            public Builder method(String method) {
                this.method = method;
                return this;
            }

            /**
             * Operation.
             */
            public Builder operation(String operation) {
                this.operation = operation;
                return this;
            }

            /**
             * OriginTime.
             */
            public Builder originTime(Long originTime) {
                this.originTime = originTime;
                return this;
            }

            /**
             * PrimaryKeys.
             */
            public Builder primaryKeys(String primaryKeys) {
                this.primaryKeys = primaryKeys;
                return this;
            }

            /**
             * Qps.
             */
            public Builder qps(Double qps) {
                this.qps = qps;
                return this;
            }

            /**
             * Request.
             */
            public Builder request(String request) {
                this.request = request;
                return this;
            }

            /**
             * RowKey.
             */
            public Builder rowKey(String rowKey) {
                this.rowKey = rowKey;
                return this;
            }

            /**
             * Rt.
             */
            public Builder rt(Double rt) {
                this.rt = rt;
                return this;
            }

            /**
             * TableName.
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * Throughput.
             */
            public Builder throughput(Double throughput) {
                this.throughput = throughput;
                return this;
            }

            public List build() {
                return new List(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeTopKeysResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeTopKeysResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("List")
        private java.util.List<List> list;

        @com.aliyun.core.annotation.NameInMap("PageNo")
        private Integer pageNo;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Integer total;

        private Data(Builder builder) {
            this.list = builder.list;
            this.pageNo = builder.pageNo;
            this.pageSize = builder.pageSize;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return list
         */
        public java.util.List<List> getList() {
            return this.list;
        }

        /**
         * @return pageNo
         */
        public Integer getPageNo() {
            return this.pageNo;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        public static final class Builder {
            private java.util.List<List> list; 
            private Integer pageNo; 
            private Integer pageSize; 
            private Integer total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.list = model.list;
                this.pageNo = model.pageNo;
                this.pageSize = model.pageSize;
                this.total = model.total;
            } 

            /**
             * List.
             */
            public Builder list(java.util.List<List> list) {
                this.list = list;
                return this;
            }

            /**
             * PageNo.
             */
            public Builder pageNo(Integer pageNo) {
                this.pageNo = pageNo;
                return this;
            }

            /**
             * PageSize.
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * Total.
             */
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
