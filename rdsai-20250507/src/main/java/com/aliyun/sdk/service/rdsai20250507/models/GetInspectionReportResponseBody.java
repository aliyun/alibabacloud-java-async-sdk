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
 * {@link GetInspectionReportResponseBody} extends {@link TeaModel}
 *
 * <p>GetInspectionReportResponseBody</p>
 */
public class GetInspectionReportResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("MarkdownText")
    private String markdownText;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("TemplateId")
    private String templateId;

    @com.aliyun.core.annotation.NameInMap("TemplateName")
    private String templateName;

    private GetInspectionReportResponseBody(Builder builder) {
        this.data = builder.data;
        this.markdownText = builder.markdownText;
        this.requestId = builder.requestId;
        this.taskId = builder.taskId;
        this.templateId = builder.templateId;
        this.templateName = builder.templateName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetInspectionReportResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return markdownText
     */
    public String getMarkdownText() {
        return this.markdownText;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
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

    public static final class Builder {
        private java.util.List<Data> data; 
        private String markdownText; 
        private String requestId; 
        private String taskId; 
        private String templateId; 
        private String templateName; 

        private Builder() {
        } 

        private Builder(GetInspectionReportResponseBody model) {
            this.data = model.data;
            this.markdownText = model.markdownText;
            this.requestId = model.requestId;
            this.taskId = model.taskId;
            this.templateId = model.templateId;
            this.templateName = model.templateName;
        } 

        /**
         * <p>The result details.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The Markdown text.</p>
         * 
         * <strong>example:</strong>
         * <h1>RDS Batch Inspection Summary Report\n\n&gt; This batch inspection checked a total of <strong>1</strong> instance and found <strong>1</strong> instance with warnings (1 warning in total)..</h1>
         */
        public Builder markdownText(String markdownText) {
            this.markdownText = markdownText;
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
         * <p>The inspection report ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9d246af2-a0cd-4f69-857d-3785048f****</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The ID of the inspection template used to generate the inspection report.</p>
         * 
         * <strong>example:</strong>
         * <p>system-default-mysql-template</p>
         */
        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        /**
         * <p>The name of the inspection template used to generate the inspection report.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL default inspection template</p>
         */
        public Builder templateName(String templateName) {
            this.templateName = templateName;
            return this;
        }

        public GetInspectionReportResponseBody build() {
            return new GetInspectionReportResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetInspectionReportResponseBody} extends {@link TeaModel}
     *
     * <p>GetInspectionReportResponseBody</p>
     */
    public static class ItemsData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private ItemsData(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ItemsData create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(ItemsData model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>DBInstanceStatus</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public ItemsData build() {
                return new ItemsData(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetInspectionReportResponseBody} extends {@link TeaModel}
     *
     * <p>GetInspectionReportResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<ItemsData> data;

        @com.aliyun.core.annotation.NameInMap("Level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private Items(Builder builder) {
            this.data = builder.data;
            this.level = builder.level;
            this.message = builder.message;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public java.util.List<ItemsData> getData() {
            return this.data;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private java.util.List<ItemsData> data; 
            private String level; 
            private String message; 
            private String name; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.data = model.data;
                this.level = model.level;
                this.message = model.message;
                this.name = model.name;
            } 

            /**
             * <p>The request result.</p>
             */
            public Builder data(java.util.List<ItemsData> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The alert level.</p>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The result message.</p>
             * 
             * <strong>example:</strong>
             * <p>The instance is running normally</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The name of the category.</p>
             * 
             * <strong>example:</strong>
             * <p>instance_runningstatus</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetInspectionReportResponseBody} extends {@link TeaModel}
     *
     * <p>GetInspectionReportResponseBody</p>
     */
    public static class DataData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Group")
        private String group;

        @com.aliyun.core.annotation.NameInMap("Items")
        private java.util.List<Items> items;

        private DataData(Builder builder) {
            this.group = builder.group;
            this.items = builder.items;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataData create() {
            return builder().build();
        }

        /**
         * @return group
         */
        public String getGroup() {
            return this.group;
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        public static final class Builder {
            private String group; 
            private java.util.List<Items> items; 

            private Builder() {
            } 

            private Builder(DataData model) {
                this.group = model.group;
                this.items = model.items;
            } 

            /**
             * <p>The group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>instance_info</p>
             */
            public Builder group(String group) {
                this.group = group;
                return this;
            }

            /**
             * <p>The name of the attached resource.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            public DataData build() {
                return new DataData(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetInspectionReportResponseBody} extends {@link TeaModel}
     *
     * <p>GetInspectionReportResponseBody</p>
     */
    public static class LevelSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Error")
        private Long error;

        @com.aliyun.core.annotation.NameInMap("Failed")
        private Long failed;

        @com.aliyun.core.annotation.NameInMap("Normal")
        private Long normal;

        @com.aliyun.core.annotation.NameInMap("Warning")
        private Long warning;

        private LevelSummary(Builder builder) {
            this.error = builder.error;
            this.failed = builder.failed;
            this.normal = builder.normal;
            this.warning = builder.warning;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LevelSummary create() {
            return builder().build();
        }

        /**
         * @return error
         */
        public Long getError() {
            return this.error;
        }

        /**
         * @return failed
         */
        public Long getFailed() {
            return this.failed;
        }

        /**
         * @return normal
         */
        public Long getNormal() {
            return this.normal;
        }

        /**
         * @return warning
         */
        public Long getWarning() {
            return this.warning;
        }

        public static final class Builder {
            private Long error; 
            private Long failed; 
            private Long normal; 
            private Long warning; 

            private Builder() {
            } 

            private Builder(LevelSummary model) {
                this.error = model.error;
                this.failed = model.failed;
                this.normal = model.normal;
                this.warning = model.warning;
            } 

            /**
             * <p>Error.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder error(Long error) {
                this.error = error;
                return this;
            }

            /**
             * <p>Failed.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder failed(Long failed) {
                this.failed = failed;
                return this;
            }

            /**
             * <p>Normal.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder normal(Long normal) {
                this.normal = normal;
                return this;
            }

            /**
             * <p>Warning.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder warning(Long warning) {
                this.warning = warning;
                return this;
            }

            public LevelSummary build() {
                return new LevelSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetInspectionReportResponseBody} extends {@link TeaModel}
     *
     * <p>GetInspectionReportResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<DataData> data;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("EngineType")
        private String engineType;

        @com.aliyun.core.annotation.NameInMap("InstanceDesc")
        private String instanceDesc;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("LevelSummary")
        private LevelSummary levelSummary;

        @com.aliyun.core.annotation.NameInMap("MarkdownText")
        private String markdownText;

        @com.aliyun.core.annotation.NameInMap("Region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        private Data(Builder builder) {
            this.data = builder.data;
            this.endTime = builder.endTime;
            this.engineType = builder.engineType;
            this.instanceDesc = builder.instanceDesc;
            this.instanceId = builder.instanceId;
            this.levelSummary = builder.levelSummary;
            this.markdownText = builder.markdownText;
            this.region = builder.region;
            this.startTime = builder.startTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public java.util.List<DataData> getData() {
            return this.data;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return engineType
         */
        public String getEngineType() {
            return this.engineType;
        }

        /**
         * @return instanceDesc
         */
        public String getInstanceDesc() {
            return this.instanceDesc;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return levelSummary
         */
        public LevelSummary getLevelSummary() {
            return this.levelSummary;
        }

        /**
         * @return markdownText
         */
        public String getMarkdownText() {
            return this.markdownText;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        public static final class Builder {
            private java.util.List<DataData> data; 
            private String endTime; 
            private String engineType; 
            private String instanceDesc; 
            private String instanceId; 
            private LevelSummary levelSummary; 
            private String markdownText; 
            private String region; 
            private String startTime; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.data = model.data;
                this.endTime = model.endTime;
                this.engineType = model.engineType;
                this.instanceDesc = model.instanceDesc;
                this.instanceId = model.instanceId;
                this.levelSummary = model.levelSummary;
                this.markdownText = model.markdownText;
                this.region = model.region;
                this.startTime = model.startTime;
            } 

            /**
             * <p>The request result.</p>
             */
            public Builder data(java.util.List<DataData> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The end time of the inspection. Format: YYYY-MM-DDTHH:mm:ssZ.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-31T02:05:04Z</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The engine type.</p>
             * 
             * <strong>example:</strong>
             * <p>MySQL</p>
             */
            public Builder engineType(String engineType) {
                this.engineType = engineType;
                return this;
            }

            /**
             * <p>The instance description.</p>
             * 
             * <strong>example:</strong>
             * <p>Test instance</p>
             */
            public Builder instanceDesc(String instanceDesc) {
                this.instanceDesc = instanceDesc;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>rm-2zep6e5u6l2yu****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The level summary.</p>
             */
            public Builder levelSummary(LevelSummary levelSummary) {
                this.levelSummary = levelSummary;
                return this;
            }

            /**
             * <p>The Markdown text.</p>
             * <ul>
             * <li>If the InstanceId request parameter is not specified: the reports for all instances in this inspection report are returned, but the MarkdownText field is empty (&quot;&quot;).</li>
             * <li>If the InstanceId request parameter is specified: the report for the specified instance is returned, and the MarkdownText field contains the specific content.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <h1>RDS Instance Inspection Report\n\n<strong>Instance ID</strong>: <code>rm-2zep6e5u6l2yu****</code>\n\n<strong>Engine Type</strong>: MySQL\n\n<strong>Region</strong>: cn-beijing\n\n<strong>Time Range (UTC)</strong>: 2026-02-04T03:31:00Z ~ 2026-02-05T03:31:00Z\n\n&gt; This inspection includes a total of <strong>60</strong> checks, including 1 warning, 57 normal items, and 2 data retrieval failures..</h1>
             */
            public Builder markdownText(String markdownText) {
                this.markdownText = markdownText;
                return this;
            }

            /**
             * <p>The region information.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The start time of the inspection. Format: YYYY-MM-DDTHH:mm:ssZ.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-11-06T16:00:00Z</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
