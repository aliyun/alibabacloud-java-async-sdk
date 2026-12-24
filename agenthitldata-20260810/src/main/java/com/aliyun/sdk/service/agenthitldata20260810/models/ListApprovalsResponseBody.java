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
 * {@link ListApprovalsResponseBody} extends {@link TeaModel}
 *
 * <p>ListApprovalsResponseBody</p>
 */
public class ListApprovalsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Approvals")
    private java.util.List<Approvals> approvals;

    @com.aliyun.core.annotation.NameInMap("IsTruncated")
    private Boolean isTruncated;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListApprovalsResponseBody(Builder builder) {
        this.approvals = builder.approvals;
        this.isTruncated = builder.isTruncated;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListApprovalsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return approvals
     */
    public java.util.List<Approvals> getApprovals() {
        return this.approvals;
    }

    /**
     * @return isTruncated
     */
    public Boolean getIsTruncated() {
        return this.isTruncated;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Approvals> approvals; 
        private Boolean isTruncated; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListApprovalsResponseBody model) {
            this.approvals = model.approvals;
            this.isTruncated = model.isTruncated;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of approval summaries on the current page.</p>
         */
        public Builder approvals(java.util.List<Approvals> approvals) {
            this.approvals = approvals;
            return this;
        }

        /**
         * <p>Indicates whether there is a next page. Valid values:</p>
         * <ul>
         * <li>true: There is a next page. You can use the returned NextToken to continue the query.</li>
         * <li>false: The last page is reached.</li>
         * </ul>
         */
        public Builder isTruncated(Boolean isTruncated) {
            this.isTruncated = isTruncated;
            return this;
        }

        /**
         * <p>The maximum number of approvals returned per page in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. If IsTruncated is true, pass this value as is in the next ListApprovals request. The last page does not have a pagination token. The example is desensitized.</p>
         * 
         * <strong>example:</strong>
         * <p>QVJDLnsiYmVmb3Jl****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the API request, which is used to correlate requests and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000002</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListApprovalsResponseBody build() {
            return new ListApprovalsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListApprovalsResponseBody} extends {@link TeaModel}
     *
     * <p>ListApprovalsResponseBody</p>
     */
    public static class Approvals extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AgentScene")
        private String agentScene;

        @com.aliyun.core.annotation.NameInMap("ApprovalReqId")
        private String approvalReqId;

        @com.aliyun.core.annotation.NameInMap("ClientAgentName")
        private String clientAgentName;

        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("ExpiredAt")
        private String expiredAt;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("RequesterPrincipalId")
        private String requesterPrincipalId;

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

        private Approvals(Builder builder) {
            this.agentScene = builder.agentScene;
            this.approvalReqId = builder.approvalReqId;
            this.clientAgentName = builder.clientAgentName;
            this.createdAt = builder.createdAt;
            this.expiredAt = builder.expiredAt;
            this.regionId = builder.regionId;
            this.requesterPrincipalId = builder.requesterPrincipalId;
            this.requesterPrincipalType = builder.requesterPrincipalType;
            this.riskSummary = builder.riskSummary;
            this.serverAgentName = builder.serverAgentName;
            this.status = builder.status;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Approvals create() {
            return builder().build();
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
         * @return requesterPrincipalId
         */
        public String getRequesterPrincipalId() {
            return this.requesterPrincipalId;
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
            private String agentScene; 
            private String approvalReqId; 
            private String clientAgentName; 
            private String createdAt; 
            private String expiredAt; 
            private String regionId; 
            private String requesterPrincipalId; 
            private String requesterPrincipalType; 
            private String riskSummary; 
            private String serverAgentName; 
            private String status; 
            private String title; 

            private Builder() {
            } 

            private Builder(Approvals model) {
                this.agentScene = model.agentScene;
                this.approvalReqId = model.approvalReqId;
                this.clientAgentName = model.clientAgentName;
                this.createdAt = model.createdAt;
                this.expiredAt = model.expiredAt;
                this.regionId = model.regionId;
                this.requesterPrincipalId = model.requesterPrincipalId;
                this.requesterPrincipalType = model.requesterPrincipalType;
                this.riskSummary = model.riskSummary;
                this.serverAgentName = model.serverAgentName;
                this.status = model.status;
                this.title = model.title;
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
             * <p>The approval ID. Use this ID to query approval details or process the approval.</p>
             * 
             * <strong>example:</strong>
             * <p>APR-cn-hangzhou-00000000-0000-4000-8000-000000000001</p>
             */
            public Builder approvalReqId(String approvalReqId) {
                this.approvalReqId = approvalReqId;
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
             * <p>The creation time of the approval. Approvals created in a region use UTC time. The Z in the example indicates UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-09T11:45:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The expiration time of the approval. Approvals created in a region use UTC time. The Z in the example indicates UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-09T12:00:00Z</p>
             */
            public Builder expiredAt(String expiredAt) {
                this.expiredAt = expiredAt;
                return this;
            }

            /**
             * <p>The ID of the Alibaba Cloud region to which the approval belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The identifier of the principal that initiated the approval. This identifier is used together with RequesterPrincipalType to identify the initiator.</p>
             * 
             * <strong>example:</strong>
             * <p>20000000****</p>
             */
            public Builder requesterPrincipalId(String requesterPrincipalId) {
                this.requesterPrincipalId = requesterPrincipalId;
                return this;
            }

            /**
             * <p>The type of the principal that initiated the approval. Valid values:</p>
             * <ul>
             * <li>sub: A RAM user.</li>
             * <li>customer: An Alibaba Cloud account.</li>
             * <li>AssumedRoleUser: A session principal that assumes a RAM role.</li>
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
             * <p>The risk summary of the operation plan, which outlines the actions in the plan and the actions that require approval.</p>
             * 
             * <strong>example:</strong>
             * <p>A total of 1 action is included, all of which require approval: 1 ECS API call</p>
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
             * <p>The current status of the approval. Valid values:</p>
             * <ul>
             * <li>PENDING: The approval is pending.</li>
             * <li>APPROVED: The approval has been approved.</li>
             * <li>REJECTED: The approval has been rejected.</li>
             * <li>RECALLED: The approval has been recalled.</li>
             * <li>EXPIRED: The approval has expired.</li>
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
             * <p>The title of the approval, which summarizes the operation plan submitted for approval.</p>
             * 
             * <strong>example:</strong>
             * <p>Clean up ECS instances in the test environment</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public Approvals build() {
                return new Approvals(this);
            } 

        } 

    }
}
