// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link CreateInspectionTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateInspectionTaskRequest</p>
 */
public class CreateInspectionTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InspectionItems")
    private String inspectionItems;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceIds")
    private String instanceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportLanguage")
    private String reportLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportRegionId")
    private String reportRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportType")
    private String reportType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateId")
    private String templateId;

    private CreateInspectionTaskRequest(Builder builder) {
        super(builder);
        this.endTime = builder.endTime;
        this.inspectionItems = builder.inspectionItems;
        this.instanceIds = builder.instanceIds;
        this.regionId = builder.regionId;
        this.reportLanguage = builder.reportLanguage;
        this.reportRegionId = builder.reportRegionId;
        this.reportType = builder.reportType;
        this.startTime = builder.startTime;
        this.templateId = builder.templateId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateInspectionTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return inspectionItems
     */
    public String getInspectionItems() {
        return this.inspectionItems;
    }

    /**
     * @return instanceIds
     */
    public String getInstanceIds() {
        return this.instanceIds;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return reportLanguage
     */
    public String getReportLanguage() {
        return this.reportLanguage;
    }

    /**
     * @return reportRegionId
     */
    public String getReportRegionId() {
        return this.reportRegionId;
    }

    /**
     * @return reportType
     */
    public String getReportType() {
        return this.reportType;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return templateId
     */
    public String getTemplateId() {
        return this.templateId;
    }

    public static final class Builder extends Request.Builder<CreateInspectionTaskRequest, Builder> {
        private String endTime; 
        private String inspectionItems; 
        private String instanceIds; 
        private String regionId; 
        private String reportLanguage; 
        private String reportRegionId; 
        private String reportType; 
        private String startTime; 
        private String templateId; 

        private Builder() {
            super();
        } 

        private Builder(CreateInspectionTaskRequest request) {
            super(request);
            this.endTime = request.endTime;
            this.inspectionItems = request.inspectionItems;
            this.instanceIds = request.instanceIds;
            this.regionId = request.regionId;
            this.reportLanguage = request.reportLanguage;
            this.reportRegionId = request.reportRegionId;
            this.reportType = request.reportType;
            this.startTime = request.startTime;
            this.templateId = request.templateId;
        } 

        /**
         * <p>The end time of the inspection range. Format: YYYY-MM-DDTHH:mm:ssZ (ISO 8601 standard UTC time format). Default value: the last 24 hours.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-30T02:10:48Z</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The inspection items. Separate multiple items with commas (,). If this parameter is empty or not provided, all inspection items are executed.</p>
         * <h3>Available inspection items:</h3>
         * <ul>
         * <li>instance_info (Instance information)</li>
         * <li>resource_usage (Resource usage)</li>
         * <li>connection_session_management (Connection and session management)</li>
         * <li>performance_metrics (Performance metrics)</li>
         * <li>slow_query_analysis (Slow query analysis)</li>
         * <li>error_log_analysis (Error log analysis)</li>
         * <li>lock_wait_deadlock_analysis (Lock wait and deadlock analysis)</li>
         * <li>backup_recovery_analysis (Backup and recovery analysis)</li>
         * <li>high_availability_disaster_recovery_analysis (High availability and disaster recovery inspection)</li>
         * <li>security_configuration_analysis (Security configuration inspection)</li>
         * <li>storage_engine_analysis (Storage engine inspection)</li>
         * <li>schema_object_analysis (Schema and object inspection)</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>instance_info, resource_usage</p>
         */
        public Builder inspectionItems(String inspectionItems) {
            this.putQueryParameter("InspectionItems", inspectionItems);
            this.inspectionItems = inspectionItems;
            return this;
        }

        /**
         * <p>The list of associated instance IDs. Separate multiple values with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>rm-2ze6mk259v322****,rm-2zef3b65430j0****</p>
         */
        public Builder instanceIds(String instanceIds) {
            this.putQueryParameter("InstanceIds", instanceIds);
            this.instanceIds = instanceIds;
            return this;
        }

        /**
         * <p>The region ID of the OpenAPI request.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The language of the report. Default value: zh-CN. Valid values: zh-CN, zh-TW, ja-JP, and en-US.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        public Builder reportLanguage(String reportLanguage) {
            this.putQueryParameter("ReportLanguage", reportLanguage);
            this.reportLanguage = reportLanguage;
            return this;
        }

        /**
         * <p>The region ID to which the report business belongs. This parameter takes effect only when ReportType is set to rds_custom_report. It is not required for standard inspections.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder reportRegionId(String reportRegionId) {
            this.putQueryParameter("ReportRegionId", reportRegionId);
            this.reportRegionId = reportRegionId;
            return this;
        }

        /**
         * <p>The report type. A value of mysql indicates the standard inspection compatibility type. A value of rds_custom_report indicates the extended report type. If this parameter is not specified, the standard inspection pipeline is used.</p>
         * 
         * <strong>example:</strong>
         * <p>mysql</p>
         */
        public Builder reportType(String reportType) {
            this.putQueryParameter("ReportType", reportType);
            this.reportType = reportType;
            return this;
        }

        /**
         * <p>The start time of the inspection range. Format: YYYY-MM-DDTHH:mm:ssZ (ISO 8601 standard UTC time format). Default value: the last 24 hours.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-12-28T16:00:00Z</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The ID of the inspection template. You can call the ListInspectionConfigs operation with ConfigType set to template to query the templates accessible to the current user. If this parameter is not specified for a standard MySQL inspection, the system default template is used. For other database engines, specify a template that matches the target engine.</p>
         * 
         * <strong>example:</strong>
         * <p>system-default-mysql-template</p>
         */
        public Builder templateId(String templateId) {
            this.putQueryParameter("TemplateId", templateId);
            this.templateId = templateId;
            return this;
        }

        @Override
        public CreateInspectionTaskRequest build() {
            return new CreateInspectionTaskRequest(this);
        } 

    } 

}
