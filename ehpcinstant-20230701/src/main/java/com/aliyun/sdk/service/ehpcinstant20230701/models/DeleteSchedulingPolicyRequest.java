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
 * {@link DeleteSchedulingPolicyRequest} extends {@link RequestModel}
 *
 * <p>DeleteSchedulingPolicyRequest</p>
 */
public class DeleteSchedulingPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SchedulingPolicyId")
    private String schedulingPolicyId;

    private DeleteSchedulingPolicyRequest(Builder builder) {
        super(builder);
        this.schedulingPolicyId = builder.schedulingPolicyId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSchedulingPolicyRequest create() {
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

    public static final class Builder extends Request.Builder<DeleteSchedulingPolicyRequest, Builder> {
        private String schedulingPolicyId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteSchedulingPolicyRequest request) {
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
        public DeleteSchedulingPolicyRequest build() {
            return new DeleteSchedulingPolicyRequest(this);
        } 

    } 

}
