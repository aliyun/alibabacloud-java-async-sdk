// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribePdnsThreatStatisticResponseBody} extends {@link TeaModel}
 *
 * <p>DescribePdnsThreatStatisticResponseBody</p>
 */
public class DescribePdnsThreatStatisticResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribePdnsThreatStatisticResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribePdnsThreatStatisticResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribePdnsThreatStatisticResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of threat statistics data for Public DNS.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The unique request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribePdnsThreatStatisticResponseBody build() {
            return new DescribePdnsThreatStatisticResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribePdnsThreatStatisticResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePdnsThreatStatisticResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DohTotalCount")
        private Long dohTotalCount;

        @com.aliyun.core.annotation.NameInMap("ThreatLevel")
        private String threatLevel;

        @com.aliyun.core.annotation.NameInMap("ThreatType")
        private String threatType;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private Long timestamp;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        @com.aliyun.core.annotation.NameInMap("UdpTotalCount")
        private Long udpTotalCount;

        private Data(Builder builder) {
            this.dohTotalCount = builder.dohTotalCount;
            this.threatLevel = builder.threatLevel;
            this.threatType = builder.threatType;
            this.timestamp = builder.timestamp;
            this.totalCount = builder.totalCount;
            this.udpTotalCount = builder.udpTotalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return dohTotalCount
         */
        public Long getDohTotalCount() {
            return this.dohTotalCount;
        }

        /**
         * @return threatLevel
         */
        public String getThreatLevel() {
            return this.threatLevel;
        }

        /**
         * @return threatType
         */
        public String getThreatType() {
            return this.threatType;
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
         * @return udpTotalCount
         */
        public Long getUdpTotalCount() {
            return this.udpTotalCount;
        }

        public static final class Builder {
            private Long dohTotalCount; 
            private String threatLevel; 
            private String threatType; 
            private Long timestamp; 
            private Long totalCount; 
            private Long udpTotalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.dohTotalCount = model.dohTotalCount;
                this.threatLevel = model.threatLevel;
                this.threatType = model.threatType;
                this.timestamp = model.timestamp;
                this.totalCount = model.totalCount;
                this.udpTotalCount = model.udpTotalCount;
            } 

            /**
             * <p>The number of DoH threat requests.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder dohTotalCount(Long dohTotalCount) {
                this.dohTotalCount = dohTotalCount;
                return this;
            }

            /**
             * <p>The threat level.</p>
             * 
             * <strong>example:</strong>
             * <p>HIGH</p>
             */
            public Builder threatLevel(String threatLevel) {
                this.threatLevel = threatLevel;
                return this;
            }

            /**
             * <p>The threat type.</p>
             * 
             * <strong>example:</strong>
             * <p>MALICIOUS</p>
             */
            public Builder threatType(String threatType) {
                this.threatType = threatType;
                return this;
            }

            /**
             * <p>The statistical timestamp. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1706716800000</p>
             */
            public Builder timestamp(Long timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The total number of threat requests.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            /**
             * <p>The number of UDP threat requests.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder udpTotalCount(Long udpTotalCount) {
                this.udpTotalCount = udpTotalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
