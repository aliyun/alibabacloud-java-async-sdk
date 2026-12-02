// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link DescribeDDoSBpsMaxResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDDoSBpsMaxResponseBody</p>
 */
public class DescribeDDoSBpsMaxResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.NameInMap("MaxAtkBps")
    private Long maxAtkBps;

    @com.aliyun.core.annotation.NameInMap("MaxAtkPps")
    private Long maxAtkPps;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    private DescribeDDoSBpsMaxResponseBody(Builder builder) {
        this.endTime = builder.endTime;
        this.maxAtkBps = builder.maxAtkBps;
        this.maxAtkPps = builder.maxAtkPps;
        this.requestId = builder.requestId;
        this.startTime = builder.startTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDDoSBpsMaxResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return maxAtkBps
     */
    public Long getMaxAtkBps() {
        return this.maxAtkBps;
    }

    /**
     * @return maxAtkPps
     */
    public Long getMaxAtkPps() {
        return this.maxAtkPps;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    public static final class Builder {
        private String endTime; 
        private Long maxAtkBps; 
        private Long maxAtkPps; 
        private String requestId; 
        private String startTime; 

        private Builder() {
        } 

        private Builder(DescribeDDoSBpsMaxResponseBody model) {
            this.endTime = model.endTime;
            this.maxAtkBps = model.maxAtkBps;
            this.maxAtkPps = model.maxAtkPps;
            this.requestId = model.requestId;
            this.startTime = model.startTime;
        } 

        /**
         * <p>The end time of the retrieved data. The time is displayed in the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-04-07T02:34:00Z</p>
         */
        public Builder endTime(String endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The peak attack bandwidth. Unit: bit/s.</p>
         * 
         * <strong>example:</strong>
         * <p>10000000000</p>
         */
        public Builder maxAtkBps(Long maxAtkBps) {
            this.maxAtkBps = maxAtkBps;
            return this;
        }

        /**
         * <p>The peak attack packet rate. Unit: pps.</p>
         * 
         * <strong>example:</strong>
         * <p>100000000</p>
         */
        public Builder maxAtkPps(Long maxAtkPps) {
            this.maxAtkPps = maxAtkPps;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A3790430-3A06-535F-A424-0998BD9A6C9F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The start time of the data to retrieve. Specify the time in the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time must be in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-02-14T17:00:00Z</p>
         */
        public Builder startTime(String startTime) {
            this.startTime = startTime;
            return this;
        }

        public DescribeDDoSBpsMaxResponseBody build() {
            return new DescribeDDoSBpsMaxResponseBody(this);
        } 

    } 

}
