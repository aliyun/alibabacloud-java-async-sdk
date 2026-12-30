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
 * {@link ListScheduledTasksResponseBody} extends {@link TeaModel}
 *
 * <p>ListScheduledTasksResponseBody</p>
 */
public class ListScheduledTasksResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Schedules")
    private java.util.List<Schedules> schedules;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private ListScheduledTasksResponseBody(Builder builder) {
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.schedules = builder.schedules;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListScheduledTasksResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return schedules
     */
    public java.util.List<Schedules> getSchedules() {
        return this.schedules;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String message; 
        private Long pageNumber; 
        private Long pageSize; 
        private String requestId; 
        private java.util.List<Schedules> schedules; 
        private Boolean success; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListScheduledTasksResponseBody model) {
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.schedules = model.schedules;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The returned message.</p>
         * 
         * <strong>example:</strong>
         * <p>Task information queried successfully</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>FE9C65D7-930F-57A5-A207-8C396329****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of scheduled inspection tasks.</p>
         */
        public Builder schedules(java.util.List<Schedules> schedules) {
            this.schedules = schedules;
            return this;
        }

        /**
         * <p>The request result.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListScheduledTasksResponseBody build() {
            return new ListScheduledTasksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListScheduledTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListScheduledTasksResponseBody</p>
     */
    public static class Schedules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("Frequency")
        private String frequency;

        @com.aliyun.core.annotation.NameInMap("InspectionItems")
        private String inspectionItems;

        @com.aliyun.core.annotation.NameInMap("InstanceCount")
        private Long instanceCount;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("ReportLanguage")
        private String reportLanguage;

        @com.aliyun.core.annotation.NameInMap("ReportType")
        private String reportType;

        @com.aliyun.core.annotation.NameInMap("ScheduledId")
        private String scheduledId;

        @com.aliyun.core.annotation.NameInMap("TaskStartTime")
        private String taskStartTime;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private String templateId;

        @com.aliyun.core.annotation.NameInMap("TemplateName")
        private String templateName;

        @com.aliyun.core.annotation.NameInMap("TimeRange")
        private String timeRange;

        private Schedules(Builder builder) {
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.enabled = builder.enabled;
            this.frequency = builder.frequency;
            this.inspectionItems = builder.inspectionItems;
            this.instanceCount = builder.instanceCount;
            this.name = builder.name;
            this.regionId = builder.regionId;
            this.reportLanguage = builder.reportLanguage;
            this.reportType = builder.reportType;
            this.scheduledId = builder.scheduledId;
            this.taskStartTime = builder.taskStartTime;
            this.templateId = builder.templateId;
            this.templateName = builder.templateName;
            this.timeRange = builder.timeRange;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Schedules create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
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
         * @return instanceCount
         */
        public Long getInstanceCount() {
            return this.instanceCount;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
         * @return reportType
         */
        public String getReportType() {
            return this.reportType;
        }

        /**
         * @return scheduledId
         */
        public String getScheduledId() {
            return this.scheduledId;
        }

        /**
         * @return taskStartTime
         */
        public String getTaskStartTime() {
            return this.taskStartTime;
        }

        /**
         * @return templateId
         */
        public String getTemplateId() {
            return this.templateId;
        }

        /**
         * @return templateName
         */
        public String getTemplateName() {
            return this.templateName;
        }

        /**
         * @return timeRange
         */
        public String getTimeRange() {
            return this.timeRange;
        }

        public static final class Builder {
            private String createTime; 
            private String description; 
            private Boolean enabled; 
            private String frequency; 
            private String inspectionItems; 
            private Long instanceCount; 
            private String name; 
            private String regionId; 
            private String reportLanguage; 
            private String reportType; 
            private String scheduledId; 
            private String taskStartTime; 
            private String templateId; 
            private String templateName; 
            private String timeRange; 

            private Builder() {
            } 

            private Builder(Schedules model) {
                this.createTime = model.createTime;
                this.description = model.description;
                this.enabled = model.enabled;
                this.frequency = model.frequency;
                this.inspectionItems = model.inspectionItems;
                this.instanceCount = model.instanceCount;
                this.name = model.name;
                this.regionId = model.regionId;
                this.reportLanguage = model.reportLanguage;
                this.reportType = model.reportType;
                this.scheduledId = model.scheduledId;
                this.taskStartTime = model.taskStartTime;
                this.templateId = model.templateId;
                this.templateName = model.templateName;
                this.timeRange = model.timeRange;
            } 

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-02-04T06:51:24Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the inspection.</p>
             * 
             * <strong>example:</strong>
             * <p>Automatically inspect production ApsaraDB RDS instances at 2:00 AM every day</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Indicates whether the scheduled inspection is enabled. A value of false indicates that the inspection is paused.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The inspection frequency. Separate multiple values with commas (,). Default value: DAILY. Valid values:</p>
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
                this.frequency = frequency;
                return this;
            }

            /**
             * <p>The list of legacy inspection items. Separate multiple values with commas (,). This field is used for compatibility with existing clients. The complete execution scope of a custom template is subject to the template content.</p>
             * 
             * <strong>example:</strong>
             * <p>instance_info,resource_usage</p>
             */
            public Builder inspectionItems(String inspectionItems) {
                this.inspectionItems = inspectionItems;
                return this;
            }

            /**
             * <p>The number of task instances.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder instanceCount(Long instanceCount) {
                this.instanceCount = instanceCount;
                return this;
            }

            /**
             * <p>The name of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>Inspection test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The language of the report. zh-CN indicates Simplified Chinese, zh-TW indicates Traditional Chinese, en-US indicates English, and ja-JP indicates Japanese.</p>
             * 
             * <strong>example:</strong>
             * <p>zh-CN</p>
             */
            public Builder reportLanguage(String reportLanguage) {
                this.reportLanguage = reportLanguage;
                return this;
            }

            /**
             * <p>The report type. mysql indicates the standard inspection compatibility type, and rds_custom_report indicates the extended report type.</p>
             * 
             * <strong>example:</strong>
             * <p>mysql</p>
             */
            public Builder reportType(String reportType) {
                this.reportType = reportType;
                return this;
            }

            /**
             * <p>The ID of the scheduled inspection configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>9d246af2-a0cd-4f69-857d-3785048f****</p>
             */
            public Builder scheduledId(String scheduledId) {
                this.scheduledId = scheduledId;
                return this;
            }

            /**
             * <p>The actual start time of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>18:00:00Z</p>
             */
            public Builder taskStartTime(String taskStartTime) {
                this.taskStartTime = taskStartTime;
                return this;
            }

            /**
             * <p>The ID of the inspection template associated with the scheduled inspection task.</p>
             * 
             * <strong>example:</strong>
             * <p>system-default-mysql-template</p>
             */
            public Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            /**
             * <p>The name of the inspection template associated with the scheduled inspection task.</p>
             * 
             * <strong>example:</strong>
             * <p>MySQL default inspection template</p>
             */
            public Builder templateName(String templateName) {
                this.templateName = templateName;
                return this;
            }

            /**
             * <p>The inspection time range. Default value: the last 24 hours. Valid values: 1 to 168 (up to 7 days).</p>
             * 
             * <strong>example:</strong>
             * <p>24 hours</p>
             */
            public Builder timeRange(String timeRange) {
                this.timeRange = timeRange;
                return this;
            }

            public Schedules build() {
                return new Schedules(this);
            } 

        } 

    }
}
