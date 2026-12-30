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

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PostApprovalExecutionMode")
    private String postApprovalExecutionMode;

    private ProcessApprovalRequest(Builder builder) {
        super(builder);
        this.approvalReqId = builder.approvalReqId;
        this.decision = builder.decision;
        this.postApprovalExecutionMode = builder.postApprovalExecutionMode;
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

    /**
     * @return postApprovalExecutionMode
     */
    public String getPostApprovalExecutionMode() {
        return this.postApprovalExecutionMode;
    }

    public static final class Builder extends Request.Builder<ProcessApprovalRequest, Builder> {
        private String approvalReqId; 
        private String decision; 
        private String postApprovalExecutionMode; 

        private Builder() {
            super();
        } 

        private Builder(ProcessApprovalRequest request) {
            super(request);
            this.approvalReqId = request.approvalReqId;
            this.decision = request.decision;
            this.postApprovalExecutionMode = request.postApprovalExecutionMode;
        } 

        /**
         * <p>The ID of the approval ticket. The value can be up to 128 characters in length.</p>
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
         * <p>The action to perform on the approval ticket. Valid values:</p>
         * <ul>
         * <li>Approve: Approves the ticket. Only designated approvers can approve the ticket.</li>
         * <li>Reject: Rejects the ticket. Only designated approvers can reject the ticket.</li>
         * <li>Recall: Recalls the ticket. Only the initiator can recall the ticket.</li>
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

        /**
         * <p>The execution mode after the approval ticket is approved.</p>
         * 
         * <strong>example:</strong>
         * <p>AutoExecute</p>
         */
        public Builder postApprovalExecutionMode(String postApprovalExecutionMode) {
            this.putQueryParameter("PostApprovalExecutionMode", postApprovalExecutionMode);
            this.postApprovalExecutionMode = postApprovalExecutionMode;
            return this;
        }

        @Override
        public ProcessApprovalRequest build() {
            return new ProcessApprovalRequest(this);
        } 

    } 

}
