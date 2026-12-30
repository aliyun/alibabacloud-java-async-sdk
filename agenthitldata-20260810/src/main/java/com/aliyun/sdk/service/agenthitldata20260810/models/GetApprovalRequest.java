// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agenthitldata20260810.models;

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
 * {@link GetApprovalRequest} extends {@link RequestModel}
 *
 * <p>GetApprovalRequest</p>
 */
public class GetApprovalRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApprovalReqId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String approvalReqId;

    private GetApprovalRequest(Builder builder) {
        super(builder);
        this.approvalReqId = builder.approvalReqId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetApprovalRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return approvalReqId
     */
    public String getApprovalReqId() {
        return this.approvalReqId;
    }

    public static final class Builder extends Request.Builder<GetApprovalRequest, Builder> {
        private String approvalReqId; 

        private Builder() {
            super();
        } 

        private Builder(GetApprovalRequest request) {
            super(request);
            this.approvalReqId = request.approvalReqId;
        } 

        /**
         * <p>The ID of the approval request. The ID can be up to 128 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>APR-cn-hangzhou-00000000-0000-4000-8000-000000000001</p>
         */
        public Builder approvalReqId(String approvalReqId) {
            this.putQueryParameter("ApprovalReqId", approvalReqId);
            this.approvalReqId = approvalReqId;
            return this;
        }

        @Override
        public GetApprovalRequest build() {
            return new GetApprovalRequest(this);
        } 

    } 

}
