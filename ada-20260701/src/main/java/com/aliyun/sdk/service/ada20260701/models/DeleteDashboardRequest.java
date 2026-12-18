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
 * {@link DeleteDashboardRequest} extends {@link RequestModel}
 *
 * <p>DeleteDashboardRequest</p>
 */
public class DeleteDashboardRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DashboardId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dashboardId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExpectedRevision")
    @com.aliyun.core.annotation.Validation(required = true)
    private String expectedRevision;

    private DeleteDashboardRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dashboardId = builder.dashboardId;
        this.expectedRevision = builder.expectedRevision;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteDashboardRequest create() {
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
     * @return expectedRevision
     */
    public String getExpectedRevision() {
        return this.expectedRevision;
    }

    public static final class Builder extends Request.Builder<DeleteDashboardRequest, Builder> {
        private String regionId; 
        private String dashboardId; 
        private String expectedRevision; 

        private Builder() {
            super();
        } 

        private Builder(DeleteDashboardRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dashboardId = request.dashboardId;
            this.expectedRevision = request.expectedRevision;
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
         * <p>The unique identifier of the dashboard to delete.</p>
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
         * <p>Specifies the current <code>Revision</code> of the dashboard for optimistic locking validation. If the value does not match, a <code>409 Conflict.ResourceVersion</code> error is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef.3</p>
         */
        public Builder expectedRevision(String expectedRevision) {
            this.putBodyParameter("ExpectedRevision", expectedRevision);
            this.expectedRevision = expectedRevision;
            return this;
        }

        @Override
        public DeleteDashboardRequest build() {
            return new DeleteDashboardRequest(this);
        } 

    } 

}
