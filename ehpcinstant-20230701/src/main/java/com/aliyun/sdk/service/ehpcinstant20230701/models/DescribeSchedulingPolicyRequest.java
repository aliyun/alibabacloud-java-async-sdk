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
 * {@link DescribeSchedulingPolicyRequest} extends {@link RequestModel}
 *
 * <p>DescribeSchedulingPolicyRequest</p>
 */
public class DescribeSchedulingPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SchedulingPolicyId")
    private String schedulingPolicyId;

    private DescribeSchedulingPolicyRequest(Builder builder) {
        super(builder);
        this.schedulingPolicyId = builder.schedulingPolicyId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSchedulingPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return schedulingPolicyId
     */
    public String getSchedulingPolicyId() {
        return this.schedulingPolicyId;
    }

    public static final class Builder extends Request.Builder<DescribeSchedulingPolicyRequest, Builder> {
        private String schedulingPolicyId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSchedulingPolicyRequest request) {
            super(request);
            this.schedulingPolicyId = request.schedulingPolicyId;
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

        @Override
        public DescribeSchedulingPolicyRequest build() {
            return new DescribeSchedulingPolicyRequest(this);
        } 

    } 

}
