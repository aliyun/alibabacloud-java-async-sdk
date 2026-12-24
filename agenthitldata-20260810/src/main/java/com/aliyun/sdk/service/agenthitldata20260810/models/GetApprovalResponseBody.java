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
 * {@link GetApprovalResponseBody} extends {@link TeaModel}
 *
 * <p>GetApprovalResponseBody</p>
 */
public class GetApprovalResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ActionPlan")
    private String actionPlan;

    @com.aliyun.core.annotation.NameInMap("AgentScene")
    private String agentScene;

    @com.aliyun.core.annotation.NameInMap("ApprovalReqId")
    private String approvalReqId;

    @com.aliyun.core.annotation.NameInMap("ApprovedAt")
    private String approvedAt;

    @com.aliyun.core.annotation.NameInMap("ApproverPrincipalId")
    private String approverPrincipalId;

    @com.aliyun.core.annotation.NameInMap("ApproverPrincipalName")
    private String approverPrincipalName;

    @com.aliyun.core.annotation.NameInMap("ApproverPrincipalType")
    private String approverPrincipalType;

    @com.aliyun.core.annotation.NameInMap("AssignedApproverInfo")
    private AssignedApproverInfo assignedApproverInfo;

    @com.aliyun.core.annotation.NameInMap("ClientAgentName")
    private String clientAgentName;

    @com.aliyun.core.annotation.NameInMap("CreatedAt")
    private String createdAt;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("ExpiredAt")
    private String expiredAt;

    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RequesterPrincipalId")
    private String requesterPrincipalId;

    @com.aliyun.core.annotation.NameInMap("RequesterPrincipalName")
    private String requesterPrincipalName;

    @com.aliyun.core.annotation.NameInMap("RequesterPrincipalType")
    private String requesterPrincipalType;

    @com.aliyun.core.annotation.NameInMap("RiskSummary")
    private String riskSummary;

    @com.aliyun.core.annotation.NameInMap("ServerAgentName")
    private String serverAgentName;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    private GetApprovalResponseBody(Builder builder) {
        this.actionPlan = builder.actionPlan;
        this.agentScene = builder.agentScene;
        this.approvalReqId = builder.approvalReqId;
        this.approvedAt = builder.approvedAt;
        this.approverPrincipalId = builder.approverPrincipalId;
        this.approverPrincipalName = builder.approverPrincipalName;
        this.approverPrincipalType = builder.approverPrincipalType;
        this.assignedApproverInfo = builder.assignedApproverInfo;
        this.clientAgentName = builder.clientAgentName;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.expiredAt = builder.expiredAt;
        this.regionId = builder.regionId;
        this.requestId = builder.requestId;
        this.requesterPrincipalId = builder.requesterPrincipalId;
        this.requesterPrincipalName = builder.requesterPrincipalName;
        this.requesterPrincipalType = builder.requesterPrincipalType;
        this.riskSummary = builder.riskSummary;
        this.serverAgentName = builder.serverAgentName;
        this.status = builder.status;
        this.title = builder.title;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetApprovalResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return actionPlan
     */
    public String getActionPlan() {
        return this.actionPlan;
    }

    /**
     * @return agentScene
     */
    public String getAgentScene() {
        return this.agentScene;
    }

    /**
     * @return approvalReqId
     */
    public String getApprovalReqId() {
        return this.approvalReqId;
    }

    /**
     * @return approvedAt
     */
    public String getApprovedAt() {
        return this.approvedAt;
    }

    /**
     * @return approverPrincipalId
     */
    public String getApproverPrincipalId() {
        return this.approverPrincipalId;
    }

    /**
     * @return approverPrincipalName
     */
    public String getApproverPrincipalName() {
        return this.approverPrincipalName;
    }

    /**
     * @return approverPrincipalType
     */
    public String getApproverPrincipalType() {
        return this.approverPrincipalType;
    }

    /**
     * @return assignedApproverInfo
     */
    public AssignedApproverInfo getAssignedApproverInfo() {
        return this.assignedApproverInfo;
    }

    /**
     * @return clientAgentName
     */
    public String getClientAgentName() {
        return this.clientAgentName;
    }

    /**
     * @return createdAt
     */
    public String getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return expiredAt
     */
    public String getExpiredAt() {
        return this.expiredAt;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return requesterPrincipalId
     */
    public String getRequesterPrincipalId() {
        return this.requesterPrincipalId;
    }

    /**
     * @return requesterPrincipalName
     */
    public String getRequesterPrincipalName() {
        return this.requesterPrincipalName;
    }

    /**
     * @return requesterPrincipalType
     */
    public String getRequesterPrincipalType() {
        return this.requesterPrincipalType;
    }

    /**
     * @return riskSummary
     */
    public String getRiskSummary() {
        return this.riskSummary;
    }

    /**
     * @return serverAgentName
     */
    public String getServerAgentName() {
        return this.serverAgentName;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    public static final class Builder {
        private String actionPlan; 
        private String agentScene; 
        private String approvalReqId; 
        private String approvedAt; 
        private String approverPrincipalId; 
        private String approverPrincipalName; 
        private String approverPrincipalType; 
        private AssignedApproverInfo assignedApproverInfo; 
        private String clientAgentName; 
        private String createdAt; 
        private String description; 
        private String expiredAt; 
        private String regionId; 
        private String requestId; 
        private String requesterPrincipalId; 
        private String requesterPrincipalName; 
        private String requesterPrincipalType; 
        private String riskSummary; 
        private String serverAgentName; 
        private String status; 
        private String title; 

        private Builder() {
        } 

        private Builder(GetApprovalResponseBody model) {
            this.actionPlan = model.actionPlan;
            this.agentScene = model.agentScene;
            this.approvalReqId = model.approvalReqId;
            this.approvedAt = model.approvedAt;
            this.approverPrincipalId = model.approverPrincipalId;
            this.approverPrincipalName = model.approverPrincipalName;
            this.approverPrincipalType = model.approverPrincipalType;
            this.assignedApproverInfo = model.assignedApproverInfo;
            this.clientAgentName = model.clientAgentName;
            this.createdAt = model.createdAt;
            this.description = model.description;
            this.expiredAt = model.expiredAt;
            this.regionId = model.regionId;
            this.requestId = model.requestId;
            this.requesterPrincipalId = model.requesterPrincipalId;
            this.requesterPrincipalName = model.requesterPrincipalName;
            this.requesterPrincipalType = model.requesterPrincipalType;
            this.riskSummary = model.riskSummary;
            this.serverAgentName = model.serverAgentName;
            this.status = model.status;
            this.title = model.title;
        } 

        /**
         * <p>The action plan submitted for approval, which lists the actions to be executed.</p>
         * 
         * <strong>example:</strong>
         * <p>Actions requiring approval (1 item)</p>
         * <p>ECS API calls (1 item)</p>
         * <ul>
         * <li>Call DeleteInstance 1 time (version: 2014-05-26)</li>
         * </ul>
         */
        public Builder actionPlan(String actionPlan) {
            this.actionPlan = actionPlan;
            return this;
        }

        /**
         * <p>The execution scenario of the agent.</p>
         * <ul>
         * <li>Chat</li>
         * <li>ScheduledTask</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Chat</p>
         */
        public Builder agentScene(String agentScene) {
            this.agentScene = agentScene;
            return this;
        }

        /**
         * <p>The ID of the approval ticket. You can use this ID to query the details of the approval ticket or process the approval ticket.</p>
         * 
         * <strong>example:</strong>
         * <p>APR-cn-hangzhou-00000000-0000-4000-8000-000000000001</p>
         */
        public Builder approvalReqId(String approvalReqId) {
            this.approvalReqId = approvalReqId;
            return this;
        }

        /**
         * <p>The time when the approval ticket was actually processed. This field may have a value when the ticket is approved, rejected, or recalled. Approval tickets created in a region use UTC time. The Z in the example indicates UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T11:50:00Z</p>
         */
        public Builder approvedAt(String approvedAt) {
            this.approvedAt = approvedAt;
            return this;
        }

        /**
         * <p>The identifier of the principal that actually performed the approve, reject, or recall operation.</p>
         * 
         * <strong>example:</strong>
         * <p>20000001****</p>
         */
        public Builder approverPrincipalId(String approverPrincipalId) {
            this.approverPrincipalId = approverPrincipalId;
            return this;
        }

        /**
         * <p>The RAM username of the user who actually processed the approval ticket. This field is returned only when the username can be queried.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-approver</p>
         */
        public Builder approverPrincipalName(String approverPrincipalName) {
            this.approverPrincipalName = approverPrincipalName;
            return this;
        }

        /**
         * <p>The type of the principal that actually processed the approval ticket. This type and ApproverPrincipalId together identify the actual processor.</p>
         * 
         * <strong>example:</strong>
         * <p>sub</p>
         */
        public Builder approverPrincipalType(String approverPrincipalType) {
            this.approverPrincipalType = approverPrincipalType;
            return this;
        }

        /**
         * <p>The information about the assigned approvers configured for the approval ticket.</p>
         */
        public Builder assignedApproverInfo(AssignedApproverInfo assignedApproverInfo) {
            this.assignedApproverInfo = assignedApproverInfo;
            return this;
        }

        /**
         * <p>The name of the client agent that initiated the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-client-agent</p>
         */
        public Builder clientAgentName(String clientAgentName) {
            this.clientAgentName = clientAgentName;
            return this;
        }

        /**
         * <p>The creation time of the approval ticket. Approval tickets created in a region use UTC time. The Z in the example indicates UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T11:45:00Z</p>
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The description of the action plan provided by the initiator when submitting the approval ticket.</p>
         * 
         * <strong>example:</strong>
         * <p>Clean up temporary ECS instances after testing is complete</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The expiration time of the approval ticket. Approval tickets created in a region use UTC time. The Z in the example indicates UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T12:00:00Z</p>
         */
        public Builder expiredAt(String expiredAt) {
            this.expiredAt = expiredAt;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud region to which the approval ticket belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the request. You can use the ID to associate requests and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000002</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The identifier of the principal that initiated the approval ticket. This ID and RequesterPrincipalType together identify the initiator.</p>
         * 
         * <strong>example:</strong>
         * <p>20000000****</p>
         */
        public Builder requesterPrincipalId(String requesterPrincipalId) {
            this.requesterPrincipalId = requesterPrincipalId;
            return this;
        }

        /**
         * <p>The RAM username of the user who initiated the approval. This field is returned only when the username can be queried.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-requester</p>
         */
        public Builder requesterPrincipalName(String requesterPrincipalName) {
            this.requesterPrincipalName = requesterPrincipalName;
            return this;
        }

        /**
         * <p>The type of the principal that initiated the approval ticket. Valid values:</p>
         * <ul>
         * <li>sub: RAM user.</li>
         * <li>customer: Alibaba Cloud account.</li>
         * <li>AssumedRoleUser: session principal that assumes a RAM role.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sub</p>
         */
        public Builder requesterPrincipalType(String requesterPrincipalType) {
            this.requesterPrincipalType = requesterPrincipalType;
            return this;
        }

        /**
         * <p>The risk summary of the action plan, which summarizes the actions in the plan and the actions that require approval.</p>
         * 
         * <strong>example:</strong>
         * <p>A total of 1 action, all of which require approval: 1 ECS API call</p>
         */
        public Builder riskSummary(String riskSummary) {
            this.riskSummary = riskSummary;
            return this;
        }

        /**
         * <p>The name of the server agent involved in the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-server-agent</p>
         */
        public Builder serverAgentName(String serverAgentName) {
            this.serverAgentName = serverAgentName;
            return this;
        }

        /**
         * <p>The current status of the approval ticket. Valid values:</p>
         * <ul>
         * <li>PENDING: Pending.</li>
         * <li>APPROVED: Approved.</li>
         * <li>REJECTED: Rejected.</li>
         * <li>RECALLED: Recalled.</li>
         * <li>EXPIRED: Expired.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>APPROVED</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The title of the approval ticket, which summarizes the action plan submitted for approval.</p>
         * 
         * <strong>example:</strong>
         * <p>Clean up ECS instances in the test environment</p>
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public GetApprovalResponseBody build() {
            return new GetApprovalResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetApprovalResponseBody} extends {@link TeaModel}
     *
     * <p>GetApprovalResponseBody</p>
     */
    public static class Approvers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApproverPrincipalId")
        private String approverPrincipalId;

        @com.aliyun.core.annotation.NameInMap("ApproverPrincipalName")
        private String approverPrincipalName;

        @com.aliyun.core.annotation.NameInMap("ApproverPrincipalType")
        private String approverPrincipalType;

        private Approvers(Builder builder) {
            this.approverPrincipalId = builder.approverPrincipalId;
            this.approverPrincipalName = builder.approverPrincipalName;
            this.approverPrincipalType = builder.approverPrincipalType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Approvers create() {
            return builder().build();
        }

        /**
         * @return approverPrincipalId
         */
        public String getApproverPrincipalId() {
            return this.approverPrincipalId;
        }

        /**
         * @return approverPrincipalName
         */
        public String getApproverPrincipalName() {
            return this.approverPrincipalName;
        }

        /**
         * @return approverPrincipalType
         */
        public String getApproverPrincipalType() {
            return this.approverPrincipalType;
        }

        public static final class Builder {
            private String approverPrincipalId; 
            private String approverPrincipalName; 
            private String approverPrincipalType; 

            private Builder() {
            } 

            private Builder(Approvers model) {
                this.approverPrincipalId = model.approverPrincipalId;
                this.approverPrincipalName = model.approverPrincipalName;
                this.approverPrincipalType = model.approverPrincipalType;
            } 

            /**
             * <p>The principal identifier of the assigned approver.</p>
             * 
             * <strong>example:</strong>
             * <p>20000001****</p>
             */
            public Builder approverPrincipalId(String approverPrincipalId) {
                this.approverPrincipalId = approverPrincipalId;
                return this;
            }

            /**
             * <p>The RAM username of the assigned approver. This field is returned only when the username can be queried.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-approver</p>
             */
            public Builder approverPrincipalName(String approverPrincipalName) {
                this.approverPrincipalName = approverPrincipalName;
                return this;
            }

            /**
             * <p>The principal type of the assigned approver.</p>
             * 
             * <strong>example:</strong>
             * <p>sub</p>
             */
            public Builder approverPrincipalType(String approverPrincipalType) {
                this.approverPrincipalType = approverPrincipalType;
                return this;
            }

            public Approvers build() {
                return new Approvers(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetApprovalResponseBody} extends {@link TeaModel}
     *
     * <p>GetApprovalResponseBody</p>
     */
    public static class AssignedApproverInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Approvers")
        private java.util.List<Approvers> approvers;

        private AssignedApproverInfo(Builder builder) {
            this.approvers = builder.approvers;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AssignedApproverInfo create() {
            return builder().build();
        }

        /**
         * @return approvers
         */
        public java.util.List<Approvers> getApprovers() {
            return this.approvers;
        }

        public static final class Builder {
            private java.util.List<Approvers> approvers; 

            private Builder() {
            } 

            private Builder(AssignedApproverInfo model) {
                this.approvers = model.approvers;
            } 

            /**
             * <p>The list of assigned approvers. Each item describes a principal assigned to process the approval ticket.</p>
             */
            public Builder approvers(java.util.List<Approvers> approvers) {
                this.approvers = approvers;
                return this;
            }

            public AssignedApproverInfo build() {
                return new AssignedApproverInfo(this);
            } 

        } 

    }
}
