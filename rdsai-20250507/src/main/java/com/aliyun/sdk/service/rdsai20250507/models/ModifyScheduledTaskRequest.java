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
 * {@link ModifyScheduledTaskRequest} extends {@link RequestModel}
 *
 * <p>ModifyScheduledTaskRequest</p>
 */
public class ModifyScheduledTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Frequency")
    private String frequency;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InspectionItems")
    private String inspectionItems;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceIds")
    private String instanceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportLanguage")
    private String reportLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScheduledId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String scheduledId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateId")
    private String templateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimeRange")
    private String timeRange;

    private ModifyScheduledTaskRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.frequency = builder.frequency;
        this.inspectionItems = builder.inspectionItems;
        this.instanceIds = builder.instanceIds;
        this.name = builder.name;
        this.reportLanguage = builder.reportLanguage;
        this.scheduledId = builder.scheduledId;
        this.startTime = builder.startTime;
        this.templateId = builder.templateId;
        this.timeRange = builder.timeRange;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyScheduledTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return frequency
     */
    public String getFrequency() {
        return this.frequency;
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
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return reportLanguage
     */
    public String getReportLanguage() {
        return this.reportLanguage;
    }

    /**
     * @return scheduledId
     */
    public String getScheduledId() {
        return this.scheduledId;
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

    /**
     * @return timeRange
     */
    public String getTimeRange() {
        return this.timeRange;
    }

    public static final class Builder extends Request.Builder<ModifyScheduledTaskRequest, Builder> {
        private String description; 
        private String frequency; 
        private String inspectionItems; 
        private String instanceIds; 
        private String name; 
        private String reportLanguage; 
        private String scheduledId; 
        private String startTime; 
        private String templateId; 
        private String timeRange; 

        private Builder() {
            super();
        } 

        private Builder(ModifyScheduledTaskRequest request) {
            super(request);
            this.description = request.description;
            this.frequency = request.frequency;
            this.inspectionItems = request.inspectionItems;
            this.instanceIds = request.instanceIds;
            this.name = request.name;
            this.reportLanguage = request.reportLanguage;
            this.scheduledId = request.scheduledId;
            this.startTime = request.startTime;
            this.templateId = request.templateId;
            this.timeRange = request.timeRange;
        } 

        /**
         * <p>The new description of the inspection configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>Scheduled RDS instance inspection task</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The new inspection frequency. Separate multiple values with commas (,). Default value: DAILY. Valid values:</p>
         * <ul>
         * <li>DAILY: Every day.</li>
         * <li>Monday: Monday.</li>
         * <li>Tuesday: Tuesday.</li>
         * <li>Wednesday: Wednesday.</li>
         * <li>Thursday: Thursday.</li>
         * <li>Friday: Friday.</li>
         * <li>Saturday: Saturday.</li>
         * <li>Sunday: Sunday.</li>
         * </ul>
         * <h3>Note: DAILY overrides specific days of the week. For example, if you specify DAILY,Monday, the system uses DAILY as the inspection frequency.</h3>
         * 
         * <strong>example:</strong>
         * <p>Monday</p>
         */
        public Builder frequency(String frequency) {
            this.putQueryParameter("Frequency", frequency);
            this.frequency = frequency;
            return this;
        }

        /**
         * <p>The filter parameter for legacy inspection items. Separate multiple values with commas (,). This parameter takes effect only in the default MySQL template scenario. For custom templates, the inspection is performed based on the template content. If you do not specify this parameter or no valid items are provided, the original settings are retained.</p>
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
         * <p>The new list of associated instance IDs. Separate multiple IDs with commas (,).</p>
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
         * <p>The new name of the inspection configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS inspection task</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The new language of the report. If you do not specify this parameter, the original configuration is retained. Valid values: zh-CN (Simplified Chinese), zh-TW (Traditional Chinese), en-US (English), and ja-JP (Japanese).</p>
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
         * <p>The ID of the scheduled inspection configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>847268a4-196f-416b-aa12-bfe0c115****</p>
         */
        public Builder scheduledId(String scheduledId) {
            this.putQueryParameter("ScheduledId", scheduledId);
            this.scheduledId = scheduledId;
            return this;
        }

        /**
         * <p>The new time to execute the inspection task. Format: HH:mm:ssZ (UTC time).</p>
         * 
         * <strong>example:</strong>
         * <p>02:00:00Z</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The new ID of the inspection template. You can call the ListInspectionConfigs operation with ConfigType set to template to query the templates accessible to the current user. If you specify a non-empty and accessible template ID, the original template is replaced. If you do not specify this parameter or leave it empty, the original template is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>system-default-mysql-template</p>
         */
        public Builder templateId(String templateId) {
            this.putQueryParameter("TemplateId", templateId);
            this.templateId = templateId;
            return this;
        }

        /**
         * <p>The time range for the inspection. Default value: the last 24 hours. Valid values: 1 to 168 (up to 7 days).</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        public Builder timeRange(String timeRange) {
            this.putQueryParameter("TimeRange", timeRange);
            this.timeRange = timeRange;
            return this;
        }

        @Override
        public ModifyScheduledTaskRequest build() {
            return new ModifyScheduledTaskRequest(this);
        } 

    } 

}
