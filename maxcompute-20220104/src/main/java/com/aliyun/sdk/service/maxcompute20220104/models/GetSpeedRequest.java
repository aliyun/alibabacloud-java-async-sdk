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
 * {@link GetSpeedRequest} extends {@link RequestModel}
 *
 * <p>GetSpeedRequest</p>
 */
public class GetSpeedRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("end")
    @com.aliyun.core.annotation.Validation(required = true)
    private String end;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("interval")
    private String interval;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("start")
    @com.aliyun.core.annotation.Validation(required = true)
    private String start;

    private GetSpeedRequest(Builder builder) {
        super(builder);
        this.end = builder.end;
        this.interval = builder.interval;
        this.start = builder.start;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSpeedRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return end
     */
    public String getEnd() {
        return this.end;
    }

    /**
     * @return interval
     */
    public String getInterval() {
        return this.interval;
    }

    /**
     * @return start
     */
    public String getStart() {
        return this.start;
    }

    public static final class Builder extends Request.Builder<GetSpeedRequest, Builder> {
        private String end; 
        private String interval; 
        private String start; 

        private Builder() {
            super();
        } 

        private Builder(GetSpeedRequest request) {
            super(request);
            this.end = request.end;
            this.interval = request.interval;
            this.start = request.start;
        } 

        /**
         * <p>The end time for statistics collection. If interval is set to DAY, statistics are collected by date, and the first 10 characters of the value must be in the yyyy-MM-dd format. If interval is set to HOUR, the value must be in the yyyy-MM-ddTHH:mm:ss format, with the date and time separated by the letter T.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-01-20T00:00:00</p>
         */
        public Builder end(String end) {
            this.putQueryParameter("end", end);
            this.end = end;
            return this;
        }

        /**
         * <p>The statistical granularity. Valid values:</p>
         * <ul>
         * <li>DAY: Collects statistics by day.</li>
         * <li>HOUR: Collects statistics by hour.
         * Default value: DAY. The value is case-insensitive.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        public Builder interval(String interval) {
            this.putQueryParameter("interval", interval);
            this.interval = interval;
            return this;
        }

        /**
         * <p>The start time for statistics collection. If interval is set to DAY, statistics are collected by date, and the first 10 characters of the value must be in the yyyy-MM-dd format. If interval is set to HOUR, the value must be in the yyyy-MM-ddTHH:mm:ss format, with the date and time separated by the letter T.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-01-01T00:00:00</p>
         */
        public Builder start(String start) {
            this.putQueryParameter("start", start);
            this.start = start;
            return this;
        }

        @Override
        public GetSpeedRequest build() {
            return new GetSpeedRequest(this);
        } 

    } 

}
