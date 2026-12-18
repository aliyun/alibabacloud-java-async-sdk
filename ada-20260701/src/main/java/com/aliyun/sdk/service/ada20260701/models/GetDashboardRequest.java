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
 * {@link GetDashboardRequest} extends {@link RequestModel}
 *
 * <p>GetDashboardRequest</p>
 */
public class GetDashboardRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DashboardId")
    private String dashboardId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DashboardVersion")
    private String dashboardVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IncludeContent")
    private Boolean includeContent;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(maxLength = 128, minLength = 1)
    private String name;

    private GetDashboardRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dashboardId = builder.dashboardId;
        this.dashboardVersion = builder.dashboardVersion;
        this.includeContent = builder.includeContent;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDashboardRequest create() {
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
     * @return includeContent
     */
    public Boolean getIncludeContent() {
        return this.includeContent;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    public static final class Builder extends Request.Builder<GetDashboardRequest, Builder> {
        private String regionId; 
        private String dashboardId; 
        private String dashboardVersion; 
        private Boolean includeContent; 
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(GetDashboardRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dashboardId = request.dashboardId;
            this.dashboardVersion = request.dashboardVersion;
            this.includeContent = request.includeContent;
            this.name = request.name;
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
         * <p>The unique identifier of the dashboard to be queried.</p>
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
         * <p>The version number of the dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder dashboardVersion(String dashboardVersion) {
            this.putBodyParameter("DashboardVersion", dashboardVersion);
            this.dashboardVersion = dashboardVersion;
            return this;
        }

        /**
         * <p>Specifies whether to return the version content.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeContent(Boolean includeContent) {
            this.putBodyParameter("IncludeContent", includeContent);
            this.includeContent = includeContent;
            return this;
        }

        /**
         * <p>The URL name of the dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>revenue-dashboard</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        @Override
        public GetDashboardRequest build() {
            return new GetDashboardRequest(this);
        } 

    } 

}
