// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link GetDashboardExecutionResultRequest} extends {@link RequestModel}
 *
 * <p>GetDashboardExecutionResultRequest</p>
 */
public class GetDashboardExecutionResultRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DashboardId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dashboardId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExecutionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String executionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 500, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    private GetDashboardExecutionResultRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dashboardId = builder.dashboardId;
        this.executionId = builder.executionId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDashboardExecutionResultRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return dashboardId
     */
    public String getDashboardId() {
        return this.dashboardId;
    }

    /**
     * @return executionId
     */
    public String getExecutionId() {
        return this.executionId;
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

    public static final class Builder extends Request.Builder<GetDashboardExecutionResultRequest, Builder> {
        private String regionId; 
        private String dashboardId; 
        private String executionId; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(GetDashboardExecutionResultRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dashboardId = request.dashboardId;
            this.executionId = request.executionId;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The unique identifier of the associated dashboard.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef</p>
         */
        public Builder dashboardId(String dashboardId) {
            this.putBodyParameter("DashboardId", dashboardId);
            this.dashboardId = dashboardId;
            return this;
        }

        /**
         * <p>The query execution ID. This can be obtained from the <code>PinnedExecutionId</code> returned by <code>GetDashboard</code> when <code>IncludeContent=true</code>, or the <code>ExecutionId</code> returned by <code>ExecuteDashboardQueries</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dqe_exampleOpaqueExecutionToken01</p>
         */
        public Builder executionId(String executionId) {
            this.putBodyParameter("ExecutionId", executionId);
            this.executionId = executionId;
            return this;
        }

        /**
         * <p>The maximum number of result rows to return per page. Valid values: 1 to 500. Default value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putBodyParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The <code>NextToken</code> (opaque pagination token) returned from the previous page. Do not specify this parameter for the first page query.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJrIjoicmVzdWx0In0.0123456789abcdef012345</p>
         */
        public Builder nextToken(String nextToken) {
            this.putBodyParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        @Override
        public GetDashboardExecutionResultRequest build() {
            return new GetDashboardExecutionResultRequest(this);
        } 

    } 

}
