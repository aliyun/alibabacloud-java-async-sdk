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
 * {@link LeadsProcessRecordsRequest} extends {@link RequestModel}
 *
 * <p>LeadsProcessRecordsRequest</p>
 */
public class LeadsProcessRecordsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LeadsId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long leadsId;

    private LeadsProcessRecordsRequest(Builder builder) {
        super(builder);
        this.leadsId = builder.leadsId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LeadsProcessRecordsRequest create() {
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

    public static final class Builder extends Request.Builder<LeadsProcessRecordsRequest, Builder> {
        private Long leadsId; 

        private Builder() {
            super();
        } 

        private Builder(LeadsProcessRecordsRequest request) {
            super(request);
            this.leadsId = request.leadsId;
        } 

        /**
         * <p>The ID of the lead. This parameter is required.</p>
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
        public LeadsProcessRecordsRequest build() {
            return new LeadsProcessRecordsRequest(this);
        } 

    } 

}
