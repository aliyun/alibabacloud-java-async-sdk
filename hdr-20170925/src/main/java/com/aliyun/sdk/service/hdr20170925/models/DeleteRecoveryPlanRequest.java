// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DeleteRecoveryPlanRequest} extends {@link RequestModel}
 *
 * <p>DeleteRecoveryPlanRequest</p>
 */
public class DeleteRecoveryPlanRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryPlanId")
    private String recoveryPlanId;

    private DeleteRecoveryPlanRequest(Builder builder) {
        super(builder);
        this.recoveryPlanId = builder.recoveryPlanId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteRecoveryPlanRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return recoveryPlanId
     */
    public String getRecoveryPlanId() {
        return this.recoveryPlanId;
    }

    public static final class Builder extends Request.Builder<DeleteRecoveryPlanRequest, Builder> {
        private String recoveryPlanId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteRecoveryPlanRequest request) {
            super(request);
            this.recoveryPlanId = request.recoveryPlanId;
        } 

        /**
         * <p>The recovery plan ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rp-xxxxxxxxxxxxxxxx</p>
         */
        public Builder recoveryPlanId(String recoveryPlanId) {
            this.putQueryParameter("RecoveryPlanId", recoveryPlanId);
            this.recoveryPlanId = recoveryPlanId;
            return this;
        }

        @Override
        public DeleteRecoveryPlanRequest build() {
            return new DeleteRecoveryPlanRequest(this);
        } 

    } 

}
