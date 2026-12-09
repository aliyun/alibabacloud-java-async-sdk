// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20190315.models;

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
 * {@link DescribeDiagnosisMonitorPerformanceResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDiagnosisMonitorPerformanceResponseBody</p>
 */
public class DescribeDiagnosisMonitorPerformanceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Performances")
    private java.util.List<Performances> performances;

    @com.aliyun.core.annotation.NameInMap("PerformancesThreshold")
    private Integer performancesThreshold;

    @com.aliyun.core.annotation.NameInMap("PerformancesTruncated")
    private Boolean performancesTruncated;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeDiagnosisMonitorPerformanceResponseBody(Builder builder) {
        this.performances = builder.performances;
        this.performancesThreshold = builder.performancesThreshold;
        this.performancesTruncated = builder.performancesTruncated;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDiagnosisMonitorPerformanceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return performances
     */
    public java.util.List<Performances> getPerformances() {
        return this.performances;
    }

    /**
     * @return performancesThreshold
     */
    public Integer getPerformancesThreshold() {
        return this.performancesThreshold;
    }

    /**
     * @return performancesTruncated
     */
    public Boolean getPerformancesTruncated() {
        return this.performancesTruncated;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Performances> performances; 
        private Integer performancesThreshold; 
        private Boolean performancesTruncated; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeDiagnosisMonitorPerformanceResponseBody model) {
            this.performances = model.performances;
            this.performancesThreshold = model.performancesThreshold;
            this.performancesTruncated = model.performancesTruncated;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The data list used to draw the Gantt chart.</p>
         */
        public Builder performances(java.util.List<Performances> performances) {
            this.performances = performances;
            return this;
        }

        /**
         * <p>The threshold for the number of queries used to draw a Gantt chart. Default value: 10000.</p>
         * <blockquote>
         * <p>Even if the actual number of queries exceeds 10,000, only 10,000 queries are used to draw the Gantt chart.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder performancesThreshold(Integer performancesThreshold) {
            this.performancesThreshold = performancesThreshold;
            return this;
        }

        /**
         * <p>Indicates whether the returned queries include all queries. Valid values:</p>
         * <ul>
         * <li>true: The returned queries include all queries.</li>
         * <li>false: The number of returned queries is limited by the backend, which means the returned queries do not include all queries.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder performancesTruncated(Boolean performancesTruncated) {
            this.performancesTruncated = performancesTruncated;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0F1AC5FD-16E9-5399-B81F-5AC434B1D9F8</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeDiagnosisMonitorPerformanceResponseBody build() {
            return new DescribeDiagnosisMonitorPerformanceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDiagnosisMonitorPerformanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDiagnosisMonitorPerformanceResponseBody</p>
     */
    public static class Performances extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cost")
        private Long cost;

        @com.aliyun.core.annotation.NameInMap("PeakMemory")
        private Long peakMemory;

        @com.aliyun.core.annotation.NameInMap("ProcessId")
        private String processId;

        @com.aliyun.core.annotation.NameInMap("RcHost")
        private String rcHost;

        @com.aliyun.core.annotation.NameInMap("ScanRows")
        private Long scanRows;

        @com.aliyun.core.annotation.NameInMap("ScanSize")
        private Long scanSize;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UserName")
        private String userName;

        private Performances(Builder builder) {
            this.cost = builder.cost;
            this.peakMemory = builder.peakMemory;
            this.processId = builder.processId;
            this.rcHost = builder.rcHost;
            this.scanRows = builder.scanRows;
            this.scanSize = builder.scanSize;
            this.startTime = builder.startTime;
            this.status = builder.status;
            this.userName = builder.userName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Performances create() {
            return builder().build();
        }

        /**
         * @return cost
         */
        public Long getCost() {
            return this.cost;
        }

        /**
         * @return peakMemory
         */
        public Long getPeakMemory() {
            return this.peakMemory;
        }

        /**
         * @return processId
         */
        public String getProcessId() {
            return this.processId;
        }

        /**
         * @return rcHost
         */
        public String getRcHost() {
            return this.rcHost;
        }

        /**
         * @return scanRows
         */
        public Long getScanRows() {
            return this.scanRows;
        }

        /**
         * @return scanSize
         */
        public Long getScanSize() {
            return this.scanSize;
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

        /**
         * @return userName
         */
        public String getUserName() {
            return this.userName;
        }

        public static final class Builder {
            private Long cost; 
            private Long peakMemory; 
            private String processId; 
            private String rcHost; 
            private Long scanRows; 
            private Long scanSize; 
            private Long startTime; 
            private String status; 
            private String userName; 

            private Builder() {
            } 

            private Builder(Performances model) {
                this.cost = model.cost;
                this.peakMemory = model.peakMemory;
                this.processId = model.processId;
                this.rcHost = model.rcHost;
                this.scanRows = model.scanRows;
                this.scanSize = model.scanSize;
                this.startTime = model.startTime;
                this.status = model.status;
                this.userName = model.userName;
            } 

            /**
             * <p>The total execution duration of the query. Unit: milliseconds.</p>
             * <blockquote>
             * <p>This metric is the sum of QueuedTime, TotalPlanningTime, and ExecutionTime.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>252</p>
             */
            public Builder cost(Long cost) {
                this.cost = cost;
                return this;
            }

            /**
             * <p>The peak memory usage of the query. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder peakMemory(Long peakMemory) {
                this.peakMemory = peakMemory;
                return this;
            }

            /**
             * <p>The task ID.</p>
             * 
             * <strong>example:</strong>
             * <p>202210311015270330101470300315153****</p>
             */
            public Builder processId(String processId) {
                this.processId = processId;
                return this;
            }

            /**
             * <p>The IP address of the AnalyticDB for MySQL frontend node that executes the SQL statement.</p>
             * 
             * <strong>example:</strong>
             * <p>192.168.XX.XX</p>
             */
            public Builder rcHost(String rcHost) {
                this.rcHost = rcHost;
                return this;
            }

            /**
             * <p>The number of scanned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>2345</p>
             */
            public Builder scanRows(Long scanRows) {
                this.scanRows = scanRows;
                return this;
            }

            /**
             * <p>The amount of scanned data. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder scanSize(Long scanSize) {
                this.scanSize = scanSize;
                return this;
            }

            /**
             * <p>The execution start time of the SQL statement. The time is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1669011260000</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The status of the SQL statement. Valid values:</p>
             * <ul>
             * <li><strong>running</strong>: The SQL statement is running.</li>
             * <li><strong>finished</strong>: The SQL statement is completed.</li>
             * <li><strong>failed</strong>: The SQL statement failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>running</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The username used to submit the query.</p>
             * 
             * <strong>example:</strong>
             * <p>rpt</p>
             */
            public Builder userName(String userName) {
                this.userName = userName;
                return this;
            }

            public Performances build() {
                return new Performances(this);
            } 

        } 

    }
}
