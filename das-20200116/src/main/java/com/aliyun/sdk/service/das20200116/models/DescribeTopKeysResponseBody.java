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
         * <p>The response code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The TopKey detail query result, which includes the total number of entries, pagination information, and the detail list.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>Successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID, which is used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-5678-9012-3456-7890ABCDEF12</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. The value is true if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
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
             * <p>The number of data blocks read by the big call detail.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder blocksRead(Long blocksRead) {
                this.blocksRead = blocksRead;
                return this;
            }

            /**
             * <p>The client address of the big call detail.</p>
             * 
             * <strong>example:</strong>
             * <p>192.0.2.10:52341</p>
             */
            public Builder clientAddress(String clientAddress) {
                this.clientAddress = clientAddress;
                return this;
            }

            /**
             * <p>The client version of the big call detail.</p>
             * 
             * <strong>example:</strong>
             * <p>2.7.0</p>
             */
            public Builder clientVersion(String clientVersion) {
                this.clientVersion = clientVersion;
                return this;
            }

            /**
             * <p>The UTC time string of the time when the event occurred. The format follows RFC 3339, such as 2026-12-06T10:13:20Z.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-06T10:13:20Z</p>
             */
            public Builder executeTime(String executeTime) {
                this.executeTime = executeTime;
                return this;
            }

            /**
             * <p>The request method of the big call detail.</p>
             * 
             * <strong>example:</strong>
             * <p>Get</p>
             */
            public Builder method(String method) {
                this.method = method;
                return this;
            }

            /**
             * <p>The operation type of the hotkey detail.</p>
             * 
             * <strong>example:</strong>
             * <p>GET</p>
             */
            public Builder operation(String operation) {
                this.operation = operation;
                return this;
            }

            /**
             * <p>The time when the event occurred. It is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1796552000000</p>
             */
            public Builder originTime(Long originTime) {
                this.originTime = originTime;
                return this;
            }

            /**
             * <p>The primary key-value information of the hotkey detail.</p>
             * 
             * <strong>example:</strong>
             * <p>userId,1001</p>
             */
            public Builder primaryKeys(String primaryKeys) {
                this.primaryKeys = primaryKeys;
                return this;
            }

            /**
             * <p>The number of accesses per second for the hotkey detail.</p>
             * 
             * <strong>example:</strong>
             * <p>12.5</p>
             */
            public Builder qps(Double qps) {
                this.qps = qps;
                return this;
            }

            /**
             * <p>The request content of the big call detail.</p>
             * 
             * <strong>example:</strong>
             * <p>Get {&quot;row&quot;:&quot;user:1001&quot;}</p>
             */
            public Builder request(String request) {
                this.request = request;
                return this;
            }

            /**
             * <p>The row primary key value of the hotkey detail. This field is not returned for big call details.</p>
             * 
             * <strong>example:</strong>
             * <p>user:1001</p>
             */
            public Builder rowKey(String rowKey) {
                this.rowKey = rowKey;
                return this;
            }

            /**
             * <p>The response time of the hotkey detail, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>3.2</p>
             */
            public Builder rt(Double rt) {
                this.rt = rt;
                return this;
            }

            /**
             * <p>The name of the data table, in the format of namespace.table.</p>
             * 
             * <strong>example:</strong>
             * <p>default.users</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * <p>The throughput of the hotkey detail, in KB/s.</p>
             * 
             * <strong>example:</strong>
             * <p>64.0</p>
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
             * <p>The detail list, sorted in descending order of the time when the events occurred.</p>
             */
            public Builder list(java.util.List<List> list) {
                this.list = list;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNo(Integer pageNo) {
                this.pageNo = pageNo;
                return this;
            }

            /**
             * <p>The number of entries returned on each page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of details that meet the filter conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>128</p>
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
