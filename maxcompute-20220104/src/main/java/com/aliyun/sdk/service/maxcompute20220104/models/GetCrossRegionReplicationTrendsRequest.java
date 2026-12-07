// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetCrossRegionReplicationTrendsRequest} extends {@link RequestModel}
 *
 * <p>GetCrossRegionReplicationTrendsRequest</p>
 */
public class GetCrossRegionReplicationTrendsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("backupRegion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String backupRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endDate")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("startDate")
    @com.aliyun.core.annotation.Validation(required = true)
    private String startDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private GetCrossRegionReplicationTrendsRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.backupRegion = builder.backupRegion;
        this.endDate = builder.endDate;
        this.startDate = builder.startDate;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCrossRegionReplicationTrendsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return backupRegion
     */
    public String getBackupRegion() {
        return this.backupRegion;
    }

    /**
     * @return endDate
     */
    public String getEndDate() {
        return this.endDate;
    }

    /**
     * @return startDate
     */
    public String getStartDate() {
        return this.startDate;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<GetCrossRegionReplicationTrendsRequest, Builder> {
        private String projectName; 
        private String backupRegion; 
        private String endDate; 
        private String startDate; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(GetCrossRegionReplicationTrendsRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.backupRegion = request.backupRegion;
            this.endDate = request.endDate;
            this.startDate = request.startDate;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The name of the MaxCompute project that serves as the replication source. This parameter is required.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The ID of the backup region for the replication task. This parameter is required.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder backupRegion(String backupRegion) {
            this.putQueryParameter("backupRegion", backupRegion);
            this.backupRegion = backupRegion;
            return this;
        }

        /**
         * <p>The end date of the query. This parameter is required. The format is yyyy-MM-dd. The value must be a valid date. If the end date is the same as the start date, the trend records for that day are queried.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03</p>
         */
        public Builder endDate(String endDate) {
            this.putQueryParameter("endDate", endDate);
            this.endDate = endDate;
            return this;
        }

        /**
         * <p>The start date of the query. This parameter is required. The format is yyyy-MM-dd. The value must be a valid date and cannot be later than the end date.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01</p>
         */
        public Builder startDate(String startDate) {
            this.putQueryParameter("startDate", startDate);
            this.startDate = startDate;
            return this;
        }

        /**
         * <p>The ID of the tenant to which the replication task belongs. If this parameter is omitted or an empty string is passed, the tenant ID corresponding to the current request identity is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000000</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public GetCrossRegionReplicationTrendsRequest build() {
            return new GetCrossRegionReplicationTrendsRequest(this);
        } 

    } 

}
