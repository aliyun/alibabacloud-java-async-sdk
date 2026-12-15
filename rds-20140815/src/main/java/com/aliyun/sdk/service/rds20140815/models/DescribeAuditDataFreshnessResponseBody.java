// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link DescribeAuditDataFreshnessResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAuditDataFreshnessResponseBody</p>
 */
public class DescribeAuditDataFreshnessResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DataCompleteness")
    private DataCompleteness dataCompleteness;

    @com.aliyun.core.annotation.NameInMap("LastCheckedTime")
    private String lastCheckedTime;

    @com.aliyun.core.annotation.NameInMap("LastSuccessfulIngestionTime")
    private String lastSuccessfulIngestionTime;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeAuditDataFreshnessResponseBody(Builder builder) {
        this.dataCompleteness = builder.dataCompleteness;
        this.lastCheckedTime = builder.lastCheckedTime;
        this.lastSuccessfulIngestionTime = builder.lastSuccessfulIngestionTime;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAuditDataFreshnessResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataCompleteness
     */
    public DataCompleteness getDataCompleteness() {
        return this.dataCompleteness;
    }

    /**
     * @return lastCheckedTime
     */
    public String getLastCheckedTime() {
        return this.lastCheckedTime;
    }

    /**
     * @return lastSuccessfulIngestionTime
     */
    public String getLastSuccessfulIngestionTime() {
        return this.lastSuccessfulIngestionTime;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private DataCompleteness dataCompleteness; 
        private String lastCheckedTime; 
        private String lastSuccessfulIngestionTime; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeAuditDataFreshnessResponseBody model) {
            this.dataCompleteness = model.dataCompleteness;
            this.lastCheckedTime = model.lastCheckedTime;
            this.lastSuccessfulIngestionTime = model.lastSuccessfulIngestionTime;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The data integrity information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Status&quot;:&quot;READY&quot;,&quot;CompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;LatestEventTime&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;IngestionLagSeconds&quot;:1}</p>
         */
        public Builder dataCompleteness(DataCompleteness dataCompleteness) {
            this.dataCompleteness = dataCompleteness;
            return this;
        }

        /**
         * <p>The time of the last check.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder lastCheckedTime(String lastCheckedTime) {
            this.lastCheckedTime = lastCheckedTime;
            return this;
        }

        /**
         * <p>The time of the last successful data lake ingestion.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder lastSuccessfulIngestionTime(String lastSuccessfulIngestionTime) {
            this.lastSuccessfulIngestionTime = lastSuccessfulIngestionTime;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000000</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeAuditDataFreshnessResponseBody build() {
            return new DescribeAuditDataFreshnessResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAuditDataFreshnessResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAuditDataFreshnessResponseBody</p>
     */
    public static class DataCompleteness extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CompleteThrough")
        private String completeThrough;

        @com.aliyun.core.annotation.NameInMap("IngestionLagSeconds")
        private Long ingestionLagSeconds;

        @com.aliyun.core.annotation.NameInMap("LatestEventTime")
        private String latestEventTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private DataCompleteness(Builder builder) {
            this.completeThrough = builder.completeThrough;
            this.ingestionLagSeconds = builder.ingestionLagSeconds;
            this.latestEventTime = builder.latestEventTime;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataCompleteness create() {
            return builder().build();
        }

        /**
         * @return completeThrough
         */
        public String getCompleteThrough() {
            return this.completeThrough;
        }

        /**
         * @return ingestionLagSeconds
         */
        public Long getIngestionLagSeconds() {
            return this.ingestionLagSeconds;
        }

        /**
         * @return latestEventTime
         */
        public String getLatestEventTime() {
            return this.latestEventTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String completeThrough; 
            private Long ingestionLagSeconds; 
            private String latestEventTime; 
            private String status; 

            private Builder() {
            } 

            private Builder(DataCompleteness model) {
                this.completeThrough = model.completeThrough;
                this.ingestionLagSeconds = model.ingestionLagSeconds;
                this.latestEventTime = model.latestEventTime;
                this.status = model.status;
            } 

            /**
             * <p>The data completeness end time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder completeThrough(String completeThrough) {
                this.completeThrough = completeThrough;
                return this;
            }

            /**
             * <p>The data lake ingestion latency, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ingestionLagSeconds(Long ingestionLagSeconds) {
                this.ingestionLagSeconds = ingestionLagSeconds;
                return this;
            }

            /**
             * <p>The latest event time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder latestEventTime(String latestEventTime) {
                this.latestEventTime = latestEventTime;
                return this;
            }

            /**
             * <p>The completeness status.</p>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public DataCompleteness build() {
                return new DataCompleteness(this);
            } 

        } 

    }
}
