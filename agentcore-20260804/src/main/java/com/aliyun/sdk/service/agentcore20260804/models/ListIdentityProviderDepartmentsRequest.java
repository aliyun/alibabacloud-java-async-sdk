// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link ListIdentityProviderDepartmentsRequest} extends {@link RequestModel}
 *
 * <p>ListIdentityProviderDepartmentsRequest</p>
 */
public class ListIdentityProviderDepartmentsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("identityProviderType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String identityProviderType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    @com.aliyun.core.annotation.Validation(maximum = 50, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("parentDepartmentId")
    private String parentDepartmentId;

    private ListIdentityProviderDepartmentsRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.identityProviderType = builder.identityProviderType;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.parentDepartmentId = builder.parentDepartmentId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIdentityProviderDepartmentsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return identityProviderType
     */
    public String getIdentityProviderType() {
        return this.identityProviderType;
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
     * @return parentDepartmentId
     */
    public String getParentDepartmentId() {
        return this.parentDepartmentId;
    }

    public static final class Builder extends Request.Builder<ListIdentityProviderDepartmentsRequest, Builder> {
        private String workspaceId; 
        private String identityProviderType; 
        private Integer maxResults; 
        private String nextToken; 
        private String parentDepartmentId; 

        private Builder() {
            super();
        } 

        private Builder(ListIdentityProviderDepartmentsRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.identityProviderType = request.identityProviderType;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.parentDepartmentId = request.parentDepartmentId;
        } 

        /**
         * <p>The ID of the AgentCore workspace to which the identity provider belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-0123456789abcdef01234</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The identity provider type. DingTalk indicates DingTalk, and Feishu indicates Lark.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DingTalk</p>
         */
        public Builder identityProviderType(String identityProviderType) {
            this.putPathParameter("identityProviderType", identityProviderType);
            this.identityProviderType = identityProviderType;
            return this;
        }

        /**
         * <p>The number of departments to return per page. Valid values: 1 to 50. Default value: 50.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token returned from the previous request. Do not specify this parameter for the first query. To continue pagination, keep the identity provider and parentDepartmentId unchanged and pass the token as is. An empty value or the absence of this parameter indicates that no subsequent pages exist at the current level.</p>
         * 
         * <strong>example:</strong>
         * <p>example-next-page-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the parent department. Specify this parameter to query the direct child departments of the specified department. If you do not specify this parameter or leave it empty, the root level is queried without recursively returning all descendants. When expanding a node in the list, pass the ID of the node instead of its parentId.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder parentDepartmentId(String parentDepartmentId) {
            this.putQueryParameter("parentDepartmentId", parentDepartmentId);
            this.parentDepartmentId = parentDepartmentId;
            return this;
        }

        @Override
        public ListIdentityProviderDepartmentsRequest build() {
            return new ListIdentityProviderDepartmentsRequest(this);
        } 

    } 

}
