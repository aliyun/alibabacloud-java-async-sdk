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
 * {@link ExecuteDashboardQueriesRequest} extends {@link RequestModel}
 *
 * <p>ExecuteDashboardQueriesRequest</p>
 */
public class ExecuteDashboardQueriesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AutoPin")
    private Boolean autoPin;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DashboardId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dashboardId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DashboardVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dashboardVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FilterValues")
    private String filterValues;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("QueryIds")
    private java.util.List<String> queryIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ReuseSucceededResults")
    private Boolean reuseSucceededResults;

    private ExecuteDashboardQueriesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.autoPin = builder.autoPin;
        this.dashboardId = builder.dashboardId;
        this.dashboardVersion = builder.dashboardVersion;
        this.filterValues = builder.filterValues;
        this.queryIds = builder.queryIds;
        this.reuseSucceededResults = builder.reuseSucceededResults;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExecuteDashboardQueriesRequest create() {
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
     * @return autoPin
     */
    public Boolean getAutoPin() {
        return this.autoPin;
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
     * @return filterValues
     */
    public String getFilterValues() {
        return this.filterValues;
    }

    /**
     * @return queryIds
     */
    public java.util.List<String> getQueryIds() {
        return this.queryIds;
    }

    /**
     * @return reuseSucceededResults
     */
    public Boolean getReuseSucceededResults() {
        return this.reuseSucceededResults;
    }

    public static final class Builder extends Request.Builder<ExecuteDashboardQueriesRequest, Builder> {
        private String regionId; 
        private Boolean autoPin; 
        private String dashboardId; 
        private String dashboardVersion; 
        private String filterValues; 
        private java.util.List<String> queryIds; 
        private Boolean reuseSucceededResults; 

        private Builder() {
            super();
        } 

        private Builder(ExecuteDashboardQueriesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.autoPin = request.autoPin;
            this.dashboardId = request.dashboardId;
            this.dashboardVersion = request.dashboardVersion;
            this.filterValues = request.filterValues;
            this.queryIds = request.queryIds;
            this.reuseSucceededResults = request.reuseSucceededResults;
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
         * <p>Default value: <code>false</code>. If this parameter is set to <code>true</code> (only allowed for <code>EDIT</code> or <code>OWNER</code>), the results are automatically pinned to the target version and the current <code>FilterValues</code> are confirmed after all queries in the batch succeed. If the target is a published version, the data for readers is updated immediately.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoPin(Boolean autoPin) {
            this.putBodyParameter("AutoPin", autoPin);
            this.autoPin = autoPin;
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
         * <p>The saved dashboard version number to which the queries to be executed belong. The value is a positive integer string.</p>
         * <p>This parameter is required.</p>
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
         * <p>The filter value mapping used for this execution. The value is a JSON object string where the key is <code>filterId</code>. The size cannot exceed 2 MiB. If this parameter is not specified, the saved filter values of the target version are used.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        public Builder filterValues(String filterValues) {
            this.putBodyParameter("FilterValues", filterValues);
            this.filterValues = filterValues;
            return this;
        }

        /**
         * <p>The array of logical query IDs to be executed. You can specify 1 to 50 items, and duplicates are not allowed. If this parameter is omitted, all queries in the target version are executed.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;q_revenue_daily&quot;]</p>
         */
        public Builder queryIds(java.util.List<String> queryIds) {
            String queryIdsShrink = shrink(queryIds, "QueryIds", "json");
            this.putBodyParameter("QueryIds", queryIdsShrink);
            this.queryIds = queryIds;
            return this;
        }

        /**
         * <p>Specifies whether to reuse pinned successful results that have identical inputs. Default value: <code>false</code>. If this parameter is set to <code>true</code> and a reuse hit occurs, the corresponding item returns <code>Status: &quot;REUSED&quot;</code>. Only pinned results are reused, and unpinned executions are not reused. The <code>READ</code> role does not reuse author results.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder reuseSucceededResults(Boolean reuseSucceededResults) {
            this.putBodyParameter("ReuseSucceededResults", reuseSucceededResults);
            this.reuseSucceededResults = reuseSucceededResults;
            return this;
        }

        @Override
        public ExecuteDashboardQueriesRequest build() {
            return new ExecuteDashboardQueriesRequest(this);
        } 

    } 

}
