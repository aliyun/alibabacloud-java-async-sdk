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
 * {@link GetCrossRegionReplicationTrendsResponseBody} extends {@link TeaModel}
 *
 * <p>GetCrossRegionReplicationTrendsResponseBody</p>
 */
public class GetCrossRegionReplicationTrendsResponseBody extends TeaModel {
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

    private GetCrossRegionReplicationTrendsResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCrossRegionReplicationTrendsResponseBody create() {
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

        private Builder(GetCrossRegionReplicationTrendsResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The query result, which contains a list of daily cross-region replication trends.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the request fails. If the date is not a valid yyyy-MM-dd date, ILLEGAL_ARGUMENT is returned.</p>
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
         * <p>startDate must be a valid date in yyyy-MM-dd format</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code of the request. The value is 200 if the query is successful, or 400 if the date format is invalid.</p>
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

        public GetCrossRegionReplicationTrendsResponseBody build() {
            return new GetCrossRegionReplicationTrendsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetCrossRegionReplicationTrendsResponseBody} extends {@link TeaModel}
     *
     * <p>GetCrossRegionReplicationTrendsResponseBody</p>
     */
    public static class CrossRegionReplicationTrends extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dateTime")
        private String dateTime;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("replicatedDataSize")
        private Long replicatedDataSize;

        @com.aliyun.core.annotation.NameInMap("replicationFlowSize")
        private Long replicationFlowSize;

        @com.aliyun.core.annotation.NameInMap("totalDataSize")
        private Long totalDataSize;

        private CrossRegionReplicationTrends(Builder builder) {
            this.dateTime = builder.dateTime;
            this.projectName = builder.projectName;
            this.replicatedDataSize = builder.replicatedDataSize;
            this.replicationFlowSize = builder.replicationFlowSize;
            this.totalDataSize = builder.totalDataSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CrossRegionReplicationTrends create() {
            return builder().build();
        }

        /**
         * @return dateTime
         */
        public String getDateTime() {
            return this.dateTime;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return replicatedDataSize
         */
        public Long getReplicatedDataSize() {
            return this.replicatedDataSize;
        }

        /**
         * @return replicationFlowSize
         */
        public Long getReplicationFlowSize() {
            return this.replicationFlowSize;
        }

        /**
         * @return totalDataSize
         */
        public Long getTotalDataSize() {
            return this.totalDataSize;
        }

        public static final class Builder {
            private String dateTime; 
            private String projectName; 
            private Long replicatedDataSize; 
            private Long replicationFlowSize; 
            private Long totalDataSize; 

            private Builder() {
            } 

            private Builder(CrossRegionReplicationTrends model) {
                this.dateTime = model.dateTime;
                this.projectName = model.projectName;
                this.replicatedDataSize = model.replicatedDataSize;
                this.replicationFlowSize = model.replicationFlowSize;
                this.totalDataSize = model.totalDataSize;
            } 

            /**
             * <p>The statistical date to which the trend record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-04T00:00:00.000+08:00</p>
             */
            public Builder dateTime(String dateTime) {
                this.dateTime = dateTime;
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
             * <p>The amount of replicated data in the backup region on the statistical date.</p>
             * 
             * <strong>example:</strong>
             * <p>524288</p>
             */
            public Builder replicatedDataSize(Long replicatedDataSize) {
                this.replicatedDataSize = replicatedDataSize;
                return this;
            }

            /**
             * <p>The cross-region replication traffic corresponding to the trend record. If no transmission record is matched for the day within the query range, 0 is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>131072</p>
             */
            public Builder replicationFlowSize(Long replicationFlowSize) {
                this.replicationFlowSize = replicationFlowSize;
                return this;
            }

            /**
             * <p>The total data volume of the source project on the statistical date.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder totalDataSize(Long totalDataSize) {
                this.totalDataSize = totalDataSize;
                return this;
            }

            public CrossRegionReplicationTrends build() {
                return new CrossRegionReplicationTrends(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCrossRegionReplicationTrendsResponseBody} extends {@link TeaModel}
     *
     * <p>GetCrossRegionReplicationTrendsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("crossRegionReplicationTrends")
        private java.util.List<CrossRegionReplicationTrends> crossRegionReplicationTrends;

        private Data(Builder builder) {
            this.crossRegionReplicationTrends = builder.crossRegionReplicationTrends;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return crossRegionReplicationTrends
         */
        public java.util.List<CrossRegionReplicationTrends> getCrossRegionReplicationTrends() {
            return this.crossRegionReplicationTrends;
        }

        public static final class Builder {
            private java.util.List<CrossRegionReplicationTrends> crossRegionReplicationTrends; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.crossRegionReplicationTrends = model.crossRegionReplicationTrends;
            } 

            /**
             * <p>The list of cross-region replication trend records. If no matching replication tasks exist, the list is empty.</p>
             */
            public Builder crossRegionReplicationTrends(java.util.List<CrossRegionReplicationTrends> crossRegionReplicationTrends) {
                this.crossRegionReplicationTrends = crossRegionReplicationTrends;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
