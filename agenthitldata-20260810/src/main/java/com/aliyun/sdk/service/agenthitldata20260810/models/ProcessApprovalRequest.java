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
 * {@link ProcessApprovalRequest} extends {@link RequestModel}
 *
 * <p>ProcessApprovalRequest</p>
 */
public class ProcessApprovalRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApprovalReqId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String approvalReqId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Decision")
    @com.aliyun.core.annotation.Validation(required = true)
    private String decision;

    private ProcessApprovalRequest(Builder builder) {
        super(builder);
        this.approvalReqId = builder.approvalReqId;
        this.decision = builder.decision;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ProcessApprovalRequest create() {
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

    /**
     * @return decision
     */
    public String getDecision() {
        return this.decision;
    }

    public static final class Builder extends Request.Builder<ProcessApprovalRequest, Builder> {
        private String approvalReqId; 
        private String decision; 

        private Builder() {
            super();
        } 

        private Builder(ProcessApprovalRequest request) {
            super(request);
            this.approvalReqId = request.approvalReqId;
            this.decision = request.decision;
        } 

        /**
         * <p>The ID of the approval request. The value can be up to 128 characters in length.</p>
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

        /**
         * <p>The action to perform on the approval request. Valid values:</p>
         * <ul>
         * <li>Approve: Approves the request. Only designated approvers can approve the request.</li>
         * <li>Reject: Rejects the request. Only designated approvers can reject the request.</li>
         * <li>Recall: Recalls the request. Only the initiator can recall the request.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Approve</p>
         */
        public Builder decision(String decision) {
            this.putQueryParameter("Decision", decision);
            this.decision = decision;
            return this;
        }

        @Override
        public ProcessApprovalRequest build() {
            return new ProcessApprovalRequest(this);
        } 

    } 

}
