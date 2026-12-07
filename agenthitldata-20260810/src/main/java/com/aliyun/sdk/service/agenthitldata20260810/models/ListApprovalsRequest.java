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
 * {@link ListApprovalsRequest} extends {@link RequestModel}
 *
 * <p>ListApprovalsRequest</p>
 */
public class ListApprovalsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StatusFilter")
    private String statusFilter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ViewType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String viewType;

    private ListApprovalsRequest(Builder builder) {
        super(builder);
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.statusFilter = builder.statusFilter;
        this.viewType = builder.viewType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListApprovalsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return statusFilter
     */
    public String getStatusFilter() {
        return this.statusFilter;
    }

    /**
     * @return viewType
     */
    public String getViewType() {
        return this.viewType;
    }

    public static final class Builder extends Request.Builder<ListApprovalsRequest, Builder> {
        private Integer maxResults; 
        private String nextToken; 
        private String statusFilter; 
        private String viewType; 

        private Builder() {
            super();
        } 

        private Builder(ListApprovalsRequest request) {
            super(request);
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.statusFilter = request.statusFilter;
            this.viewType = request.viewType;
        } 

        /**
         * <p>The maximum number of approvals to return per page. Valid values: 1 to 100. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Omit this parameter for the first query. For subsequent queries, pass the NextToken value returned from the previous page as is. If you change the region, account, caller principal, query view, or status filter, restart the query from the first page. The example is desensitized.</p>
         * 
         * <strong>example:</strong>
         * <p>QVJDLnsiYmVmb3Jl****</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The status filter for approvals. If you omit this parameter, approvals of all statuses are queried. Valid values:</p>
         * <ul>
         * <li>PENDING: The approval is pending.</li>
         * <li>APPROVED: The approval has been approved.</li>
         * <li>REJECTED: The approval has been rejected.</li>
         * <li>RECALLED: The approval has been recalled.</li>
         * <li>EXPIRED: The approval has expired.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        public Builder statusFilter(String statusFilter) {
            this.putQueryParameter("StatusFilter", statusFilter);
            this.statusFilter = statusFilter;
            return this;
        }

        /**
         * <p>The query view. Valid values:</p>
         * <ul>
         * <li>MyApprovals: Queries approvals initiated by the current principal.</li>
         * <li>MyAssignedApprovals: Queries approvals assigned to the current principal.</li>
         * <li>AllApprovals: Queries all approvals of the current tenant. Requires appropriate permissions.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MyApprovals</p>
         */
        public Builder viewType(String viewType) {
            this.putQueryParameter("ViewType", viewType);
            this.viewType = viewType;
            return this;
        }

        @Override
        public ListApprovalsRequest build() {
            return new ListApprovalsRequest(this);
        } 

    } 

}
