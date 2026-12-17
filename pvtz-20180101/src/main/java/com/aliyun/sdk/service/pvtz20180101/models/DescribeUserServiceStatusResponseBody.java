// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pvtz20180101.models;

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
 * {@link DescribeUserServiceStatusResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeUserServiceStatusResponseBody</p>
 */
public class DescribeUserServiceStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private DescribeUserServiceStatusResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUserServiceStatusResponseBody create() {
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

        private Builder(DescribeUserServiceStatusResponseBody model) {
            this.requestId = model.requestId;
            this.status = model.status;
        } 

        /**
         * <p>The unique request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>99626905-678A-4E8A-984E-6AEB09993996</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The service status of the current user:</p>
         * <ul>
         * <li><p><strong>CLOSED</strong>: The service is not activated.</p>
         * </li>
         * <li><p><strong>OPENED</strong>: The service is activated.</p>
         * </li>
         * <li><p><strong>IN_DEBT</strong>: The service has an overdue payment.</p>
         * </li>
         * <li><p><strong>IN_DEBT_OVER_DUE</strong>: The service is suspended due to an overdue payment.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OPENED</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public DescribeUserServiceStatusResponseBody build() {
            return new DescribeUserServiceStatusResponseBody(this);
        } 

    } 

}
