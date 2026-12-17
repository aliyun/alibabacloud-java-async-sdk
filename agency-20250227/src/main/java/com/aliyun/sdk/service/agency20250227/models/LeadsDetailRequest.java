// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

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
 * {@link LeadsDetailRequest} extends {@link RequestModel}
 *
 * <p>LeadsDetailRequest</p>
 */
public class LeadsDetailRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LeadsId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long leadsId;

    private LeadsDetailRequest(Builder builder) {
        super(builder);
        this.leadsId = builder.leadsId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LeadsDetailRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return leadsId
     */
    public Long getLeadsId() {
        return this.leadsId;
    }

    public static final class Builder extends Request.Builder<LeadsDetailRequest, Builder> {
        private Long leadsId; 

        private Builder() {
            super();
        } 

        private Builder(LeadsDetailRequest request) {
            super(request);
            this.leadsId = request.leadsId;
        } 

        /**
         * <p>The lead ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12321</p>
         */
        public Builder leadsId(Long leadsId) {
            this.putBodyParameter("LeadsId", leadsId);
            this.leadsId = leadsId;
            return this;
        }

        @Override
        public LeadsDetailRequest build() {
            return new LeadsDetailRequest(this);
        } 

    } 

}
