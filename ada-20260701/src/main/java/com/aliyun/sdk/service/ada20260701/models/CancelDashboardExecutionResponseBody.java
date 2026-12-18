// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link CancelDashboardExecutionResponseBody} extends {@link TeaModel}
 *
 * <p>CancelDashboardExecutionResponseBody</p>
 */
public class CancelDashboardExecutionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private CancelDashboardExecutionResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CancelDashboardExecutionResponseBody create() {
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
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String requestId; 
        private String status; 

        private Builder() {
        } 

        private Builder(CancelDashboardExecutionResponseBody model) {
            this.requestId = model.requestId;
            this.status = model.status;
        } 

        /**
         * <p>The unique identity of the request. You can use this ID for Tracing Analysis and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The acceptance status of the cancellation request. Valid values: <code>CANCELLED</code> (the job is still in the queue and has been directly marked as canceled locally), <code>CANCELLING</code> (the cancellation request has been accepted but termination is not yet confirmed, which includes cases where the cancellation command has been sent to the upstream data source, the job is in the result writing phase, or the queue status is undergoing concurrent transitions), and <code>ALREADY_FINISHED</code> (the job has already finished).</p>
         * 
         * <strong>example:</strong>
         * <p>CANCELLING</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public CancelDashboardExecutionResponseBody build() {
            return new CancelDashboardExecutionResponseBody(this);
        } 

    } 

}
