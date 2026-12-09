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
 * {@link CreateSchedulingPolicyRequest} extends {@link RequestModel}
 *
 * <p>CreateSchedulingPolicyRequest</p>
 */
public class CreateSchedulingPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AllocationPolicy")
    private String allocationPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimeOut")
    private Integer timeOut;

    private CreateSchedulingPolicyRequest(Builder builder) {
        super(builder);
        this.allocationPolicy = builder.allocationPolicy;
        this.name = builder.name;
        this.timeOut = builder.timeOut;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSchedulingPolicyRequest create() {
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
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return timeOut
     */
    public Integer getTimeOut() {
        return this.timeOut;
    }

    public static final class Builder extends Request.Builder<CreateSchedulingPolicyRequest, Builder> {
        private String allocationPolicy; 
        private String name; 
        private Integer timeOut; 

        private Builder() {
            super();
        } 

        private Builder(CreateSchedulingPolicyRequest request) {
            super(request);
            this.allocationPolicy = request.allocationPolicy;
            this.name = request.name;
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
         * <p>The scheduling policy name.</p>
         * 
         * <strong>example:</strong>
         * <p>policy1</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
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
        public CreateSchedulingPolicyRequest build() {
            return new CreateSchedulingPolicyRequest(this);
        } 

    } 

}
