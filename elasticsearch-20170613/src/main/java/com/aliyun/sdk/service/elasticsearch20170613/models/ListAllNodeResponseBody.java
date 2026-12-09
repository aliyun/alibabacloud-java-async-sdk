// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.elasticsearch20170613.models;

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
 * {@link ListAllNodeResponseBody} extends {@link TeaModel}
 *
 * <p>ListAllNodeResponseBody</p>
 */
public class ListAllNodeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private java.util.List<Result> result;

    private ListAllNodeResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.result = builder.result;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAllNodeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return result
     */
    public java.util.List<Result> getResult() {
        return this.result;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<Result> result; 

        private Builder() {
        } 

        private Builder(ListAllNodeResponseBody model) {
            this.requestId = model.requestId;
            this.result = model.result;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0D71B597-F3FF-5B56-88D7-74F9D3F7****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The returned result.</p>
         */
        public Builder result(java.util.List<Result> result) {
            this.result = result;
            return this;
        }

        public ListAllNodeResponseBody build() {
            return new ListAllNodeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAllNodeResponseBody} extends {@link TeaModel}
     *
     * <p>ListAllNodeResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cpuPercent")
        private String cpuPercent;

        @com.aliyun.core.annotation.NameInMap("diskUsedPercent")
        private String diskUsedPercent;

        @com.aliyun.core.annotation.NameInMap("health")
        private String health;

        @com.aliyun.core.annotation.NameInMap("heapPercent")
        private String heapPercent;

        @com.aliyun.core.annotation.NameInMap("host")
        private String host;

        @com.aliyun.core.annotation.NameInMap("loadOneM")
        private String loadOneM;

        @com.aliyun.core.annotation.NameInMap("nodeType")
        private String nodeType;

        @com.aliyun.core.annotation.NameInMap("port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("spreadState")
        private String spreadState;

        @com.aliyun.core.annotation.NameInMap("zoneId")
        private String zoneId;

        private Result(Builder builder) {
            this.cpuPercent = builder.cpuPercent;
            this.diskUsedPercent = builder.diskUsedPercent;
            this.health = builder.health;
            this.heapPercent = builder.heapPercent;
            this.host = builder.host;
            this.loadOneM = builder.loadOneM;
            this.nodeType = builder.nodeType;
            this.port = builder.port;
            this.spreadState = builder.spreadState;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return cpuPercent
         */
        public String getCpuPercent() {
            return this.cpuPercent;
        }

        /**
         * @return diskUsedPercent
         */
        public String getDiskUsedPercent() {
            return this.diskUsedPercent;
        }

        /**
         * @return health
         */
        public String getHealth() {
            return this.health;
        }

        /**
         * @return heapPercent
         */
        public String getHeapPercent() {
            return this.heapPercent;
        }

        /**
         * @return host
         */
        public String getHost() {
            return this.host;
        }

        /**
         * @return loadOneM
         */
        public String getLoadOneM() {
            return this.loadOneM;
        }

        /**
         * @return nodeType
         */
        public String getNodeType() {
            return this.nodeType;
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return spreadState
         */
        public String getSpreadState() {
            return this.spreadState;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String cpuPercent; 
            private String diskUsedPercent; 
            private String health; 
            private String heapPercent; 
            private String host; 
            private String loadOneM; 
            private String nodeType; 
            private Integer port; 
            private String spreadState; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.cpuPercent = model.cpuPercent;
                this.diskUsedPercent = model.diskUsedPercent;
                this.health = model.health;
                this.heapPercent = model.heapPercent;
                this.host = model.host;
                this.loadOneM = model.loadOneM;
                this.nodeType = model.nodeType;
                this.port = model.port;
                this.spreadState = model.spreadState;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The CPU usage.</p>
             * <blockquote>
             * <p>If <strong>extended</strong> is set to <strong>true</strong> and the monitoring information of the node is being synchronized, this parameter returns null. In this case, wait for 10 seconds and resend the request to obtain the value.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>4.2%</p>
             */
            public Builder cpuPercent(String cpuPercent) {
                this.cpuPercent = cpuPercent;
                return this;
            }

            /**
             * <p>The disk usage.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0%</p>
             */
            public Builder diskUsedPercent(String diskUsedPercent) {
                this.diskUsedPercent = diskUsedPercent;
                return this;
            }

            /**
             * <p>The health status of the node. Valid values: GREEN, YELLOW, RED, and GRAY.</p>
             * 
             * <strong>example:</strong>
             * <p>GREEN</p>
             */
            public Builder health(String health) {
                this.health = health;
                return this;
            }

            /**
             * <p>The JVM memory usage.</p>
             * 
             * <strong>example:</strong>
             * <p>21.6%</p>
             */
            public Builder heapPercent(String heapPercent) {
                this.heapPercent = heapPercent;
                return this;
            }

            /**
             * <p>The IP address of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>10.15.XX.XX</p>
             */
            public Builder host(String host) {
                this.host = host;
                return this;
            }

            /**
             * <p>The 1-minute load.</p>
             * 
             * <strong>example:</strong>
             * <p>0.12</p>
             */
            public Builder loadOneM(String loadOneM) {
                this.loadOneM = loadOneM;
                return this;
            }

            /**
             * <p>The node type. Valid values:</p>
             * <ul>
             * <li>MASTER: dedicated master node</li>
             * <li>WORKER: hot node</li>
             * <li>WORKER_WARM: warm node</li>
             * <li>COORDINATING: client node</li>
             * <li>KIBANA: Kibana node</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>WORKER</p>
             */
            public Builder nodeType(String nodeType) {
                this.nodeType = nodeType;
                return this;
            }

            /**
             * <p>The access port of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>9200</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The node spread state. Valid values: spread (the node is spread), notSpread (the node is not spread), and notInvolved (spreading is not supported). This parameter is not returned when no data is available. The absence of this parameter does not indicate that spreading is not supported.</p>
             * 
             * <strong>example:</strong>
             * <p>spread</p>
             */
            public Builder spreadState(String spreadState) {
                this.spreadState = spreadState;
                return this;
            }

            /**
             * <p>The zone where the node is located.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-i</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
}
