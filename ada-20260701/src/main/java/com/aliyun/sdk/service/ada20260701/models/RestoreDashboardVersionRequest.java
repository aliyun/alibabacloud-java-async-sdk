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
 * {@link RestoreDashboardVersionRequest} extends {@link RequestModel}
 *
 * <p>RestoreDashboardVersionRequest</p>
 */
public class RestoreDashboardVersionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DashboardId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dashboardId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DashboardVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dashboardVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExpectedRevision")
    @com.aliyun.core.annotation.Validation(required = true)
    private String expectedRevision;

    private RestoreDashboardVersionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dashboardId = builder.dashboardId;
        this.dashboardVersion = builder.dashboardVersion;
        this.expectedRevision = builder.expectedRevision;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RestoreDashboardVersionRequest create() {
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
     * @return dashboardVersion
     */
    public String getDashboardVersion() {
        return this.dashboardVersion;
    }

    /**
     * @return expectedRevision
     */
    public String getExpectedRevision() {
        return this.expectedRevision;
    }

    public static final class Builder extends Request.Builder<RestoreDashboardVersionRequest, Builder> {
        private String regionId; 
        private String dashboardId; 
        private String dashboardVersion; 
        private String expectedRevision; 

        private Builder() {
            super();
        } 

        private Builder(RestoreDashboardVersionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dashboardId = request.dashboardId;
            this.dashboardVersion = request.dashboardVersion;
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
         * <p>The unique identifier of the target dashboard.</p>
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
         * <p>The historical version number to restore. The value is a positive integer string.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder dashboardVersion(String dashboardVersion) {
            this.putBodyParameter("DashboardVersion", dashboardVersion);
            this.dashboardVersion = dashboardVersion;
            return this;
        }

        /**
         * <p>The current <code>Revision</code> of the dashboard, which is passed as-is for optimistic locking validation. If the value does not match, a <code>409 Conflict.ResourceVersion</code> error is returned.</p>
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
        public RestoreDashboardVersionRequest build() {
            return new RestoreDashboardVersionRequest(this);
        } 

    } 

}
