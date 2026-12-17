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
 * {@link GetCustomerInvitationListRequest} extends {@link RequestModel}
 *
 * <p>GetCustomerInvitationListRequest</p>
 */
public class GetCustomerInvitationListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecordId")
    @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
    private Long recordId;

    private GetCustomerInvitationListRequest(Builder builder) {
        super(builder);
        this.recordId = builder.recordId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCustomerInvitationListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return recordId
     */
    public Long getRecordId() {
        return this.recordId;
    }

    public static final class Builder extends Request.Builder<GetCustomerInvitationListRequest, Builder> {
        private Long recordId; 

        private Builder() {
            super();
        } 

        private Builder(GetCustomerInvitationListRequest request) {
            super(request);
            this.recordId = request.recordId;
        } 

        /**
         * <p>The ID of the registration record. The value must be a positive integer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder recordId(Long recordId) {
            this.putQueryParameter("RecordId", recordId);
            this.recordId = recordId;
            return this;
        }

        @Override
        public GetCustomerInvitationListRequest build() {
            return new GetCustomerInvitationListRequest(this);
        } 

    } 

}
