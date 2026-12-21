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
 * {@link GetDashboardExecutionRequest} extends {@link RequestModel}
 *
 * <p>GetDashboardExecutionRequest</p>
 */
public class GetDashboardExecutionRequest extends Request {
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

    private GetDashboardExecutionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dashboardId = builder.dashboardId;
        this.executionId = builder.executionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDashboardExecutionRequest create() {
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

    public static final class Builder extends Request.Builder<GetDashboardExecutionRequest, Builder> {
        private String regionId; 
        private String dashboardId; 
        private String executionId; 

        private Builder() {
            super();
        } 

        private Builder(GetDashboardExecutionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dashboardId = request.dashboardId;
            this.executionId = request.executionId;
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
         * <p>The unique identifier of the dashboard.</p>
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
         * <p>The ID of the query execution returned by <code>ExecuteDashboardQueries</code>.</p>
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

        @Override
        public GetDashboardExecutionRequest build() {
            return new GetDashboardExecutionRequest(this);
        } 

    } 

}
