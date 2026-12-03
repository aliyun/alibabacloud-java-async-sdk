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
 * {@link GetMmsNetworkBandwidthRequest} extends {@link RequestModel}
 *
 * <p>GetMmsNetworkBandwidthRequest</p>
 */
public class GetMmsNetworkBandwidthRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("networklink")
    @com.aliyun.core.annotation.Validation(required = true)
    private String networklink;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("startTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long startTime;

    private GetMmsNetworkBandwidthRequest(Builder builder) {
        super(builder);
        this.endTime = builder.endTime;
        this.networklink = builder.networklink;
        this.startTime = builder.startTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMmsNetworkBandwidthRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return networklink
     */
    public String getNetworklink() {
        return this.networklink;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    public static final class Builder extends Request.Builder<GetMmsNetworkBandwidthRequest, Builder> {
        private Long endTime; 
        private String networklink; 
        private Long startTime; 

        private Builder() {
            super();
        } 

        private Builder(GetMmsNetworkBandwidthRequest request) {
            super(request);
            this.endTime = request.endTime;
            this.networklink = request.networklink;
            this.startTime = request.startTime;
        } 

        /**
         * <p>The end time of the query, specified as a UNIX timestamp in seconds. The value must be greater than the startTime value, and the interval between the start time and the end time cannot exceed 12 hours.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1744276200</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("endTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The NetworkLink used by the current user&quot;s data source, in the format of VPC ID:region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf6k8qhqykigh8xv1qbe8:cn-shanghai</p>
         */
        public Builder networklink(String networklink) {
            this.putQueryParameter("networklink", networklink);
            this.networklink = networklink;
            return this;
        }

        /**
         * <p>The start time of the query, specified as a UNIX timestamp in seconds. The value must be less than the endTime value, and the interval between the start time and the end time cannot exceed 12 hours.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1744272600</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("startTime", startTime);
            this.startTime = startTime;
            return this;
        }

        @Override
        public GetMmsNetworkBandwidthRequest build() {
            return new GetMmsNetworkBandwidthRequest(this);
        } 

    } 

}
