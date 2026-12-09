// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ehpcinstant20230701.models;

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
 * {@link UpdateSchedulingPolicyRequest} extends {@link RequestModel}
 *
 * <p>UpdateSchedulingPolicyRequest</p>
 */
public class UpdateSchedulingPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AllocationPolicy")
    private String allocationPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SchedulingPolicyId")
    private String schedulingPolicyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimeOut")
    private Integer timeOut;

    private UpdateSchedulingPolicyRequest(Builder builder) {
        super(builder);
        this.allocationPolicy = builder.allocationPolicy;
        this.schedulingPolicyId = builder.schedulingPolicyId;
        this.timeOut = builder.timeOut;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSchedulingPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allocationPolicy
     */
    public String getAllocationPolicy() {
        return this.allocationPolicy;
    }

    /**
     * @return schedulingPolicyId
     */
    public String getSchedulingPolicyId() {
        return this.schedulingPolicyId;
    }

    /**
     * @return timeOut
     */
    public Integer getTimeOut() {
        return this.timeOut;
    }

    public static final class Builder extends Request.Builder<UpdateSchedulingPolicyRequest, Builder> {
        private String allocationPolicy; 
        private String schedulingPolicyId; 
        private Integer timeOut; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSchedulingPolicyRequest request) {
            super(request);
            this.allocationPolicy = request.allocationPolicy;
            this.schedulingPolicyId = request.schedulingPolicyId;
            this.timeOut = request.timeOut;
        } 

        /**
         * <p>The inventory allocation policy.</p>
         * 
         * <strong>example:</strong>
         * <p>sequential</p>
         */
        public Builder allocationPolicy(String allocationPolicy) {
            this.putQueryParameter("AllocationPolicy", allocationPolicy);
            this.allocationPolicy = allocationPolicy;
            return this;
        }

        /**
         * <p>The ID of the scheduling policy.</p>
         * 
         * <strong>example:</strong>
         * <p>policy-xxxx</p>
         */
        public Builder schedulingPolicyId(String schedulingPolicyId) {
            this.putQueryParameter("SchedulingPolicyId", schedulingPolicyId);
            this.schedulingPolicyId = schedulingPolicyId;
            return this;
        }

        /**
         * <p>The timeout period for job queuing, in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder timeOut(Integer timeOut) {
            this.putQueryParameter("TimeOut", timeOut);
            this.timeOut = timeOut;
            return this;
        }

        @Override
        public UpdateSchedulingPolicyRequest build() {
            return new UpdateSchedulingPolicyRequest(this);
        } 

    } 

}
