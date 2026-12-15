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
 * {@link ListAgentUsageConversationsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAgentUsageConversationsResponseBody</p>
 */
public class ListAgentUsageConversationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListAgentUsageConversationsResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAgentUsageConversationsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListAgentUsageConversationsResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The settled usage. Intelligent O&amp;M records are aggregated by TaskId, while records from other sources are aggregated by session. The usage type can be free, postpay, included, or mixed.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The unique identifier of the API request.</p>
         * 
         * <strong>example:</strong>
         * <p>20B57C06-AB61-4A87-9F43-D3AD4399319F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAgentUsageConversationsResponseBody build() {
            return new ListAgentUsageConversationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAgentUsageConversationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgentUsageConversationsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlertTime")
        private String alertTime;

        @com.aliyun.core.annotation.NameInMap("ChannelId")
        private String channelId;

        @com.aliyun.core.annotation.NameInMap("ChannelType")
        private String channelType;

        @com.aliyun.core.annotation.NameInMap("ConversationId")
        private String conversationId;

        @com.aliyun.core.annotation.NameInMap("FlowId")
        private String flowId;

        @com.aliyun.core.annotation.NameInMap("IsDeleted")
        private Boolean isDeleted;

        @com.aliyun.core.annotation.NameInMap("LastUsedAt")
        private String lastUsedAt;

        @com.aliyun.core.annotation.NameInMap("Models")
        private java.util.List<String> models;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RecordType")
        private String recordType;

        @com.aliyun.core.annotation.NameInMap("ScheduleId")
        private String scheduleId;

        @com.aliyun.core.annotation.NameInMap("ScheduleName")
        private String scheduleName;

        @com.aliyun.core.annotation.NameInMap("ScheduledId")
        private String scheduledId;

        @com.aliyun.core.annotation.NameInMap("Source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("StartedAt")
        private String startedAt;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("TotalCredits")
        private String totalCredits;

        @com.aliyun.core.annotation.NameInMap("UsageType")
        private String usageType;

        private Items(Builder builder) {
            this.alertTime = builder.alertTime;
            this.channelId = builder.channelId;
            this.channelType = builder.channelType;
            this.conversationId = builder.conversationId;
            this.flowId = builder.flowId;
            this.isDeleted = builder.isDeleted;
            this.lastUsedAt = builder.lastUsedAt;
            this.models = builder.models;
            this.name = builder.name;
            this.recordType = builder.recordType;
            this.scheduleId = builder.scheduleId;
            this.scheduleName = builder.scheduleName;
            this.scheduledId = builder.scheduledId;
            this.source = builder.source;
            this.startedAt = builder.startedAt;
            this.taskId = builder.taskId;
            this.totalCredits = builder.totalCredits;
            this.usageType = builder.usageType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return alertTime
         */
        public String getAlertTime() {
            return this.alertTime;
        }

        /**
         * @return channelId
         */
        public String getChannelId() {
            return this.channelId;
        }

        /**
         * @return channelType
         */
        public String getChannelType() {
            return this.channelType;
        }

        /**
         * @return conversationId
         */
        public String getConversationId() {
            return this.conversationId;
        }

        /**
         * @return flowId
         */
        public String getFlowId() {
            return this.flowId;
        }

        /**
         * @return isDeleted
         */
        public Boolean getIsDeleted() {
            return this.isDeleted;
        }

        /**
         * @return lastUsedAt
         */
        public String getLastUsedAt() {
            return this.lastUsedAt;
        }

        /**
         * @return models
         */
        public java.util.List<String> getModels() {
            return this.models;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return recordType
         */
        public String getRecordType() {
            return this.recordType;
        }

        /**
         * @return scheduleId
         */
        public String getScheduleId() {
            return this.scheduleId;
        }

        /**
         * @return scheduleName
         */
        public String getScheduleName() {
            return this.scheduleName;
        }

        /**
         * @return scheduledId
         */
        public String getScheduledId() {
            return this.scheduledId;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        /**
         * @return startedAt
         */
        public String getStartedAt() {
            return this.startedAt;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return totalCredits
         */
        public String getTotalCredits() {
            return this.totalCredits;
        }

        /**
         * @return usageType
         */
        public String getUsageType() {
            return this.usageType;
        }

        public static final class Builder {
            private String alertTime; 
            private String channelId; 
            private String channelType; 
            private String conversationId; 
            private String flowId; 
            private Boolean isDeleted; 
            private String lastUsedAt; 
            private java.util.List<String> models; 
            private String name; 
            private String recordType; 
            private String scheduleId; 
            private String scheduleName; 
            private String scheduledId; 
            private String source; 
            private String startedAt; 
            private String taskId; 
            private String totalCredits; 
            private String usageType; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.alertTime = model.alertTime;
                this.channelId = model.channelId;
                this.channelType = model.channelType;
                this.conversationId = model.conversationId;
                this.flowId = model.flowId;
                this.isDeleted = model.isDeleted;
                this.lastUsedAt = model.lastUsedAt;
                this.models = model.models;
                this.name = model.name;
                this.recordType = model.recordType;
                this.scheduleId = model.scheduleId;
                this.scheduleName = model.scheduleName;
                this.scheduledId = model.scheduledId;
                this.source = model.source;
                this.startedAt = model.startedAt;
                this.taskId = model.taskId;
                this.totalCredits = model.totalCredits;
                this.usageType = model.usageType;
            } 

            /**
             * <p>The time when the alert occurred, in UTC ISO 8601 format. You can use this time to set the filter range for alert records.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02T08:10:00Z</p>
             */
            public Builder alertTime(String alertTime) {
                this.alertTime = alertTime;
                return this;
            }

            /**
             * <p>The UUID of the associated IM channel. This field can be empty if there is no associated IM channel or if the channel is invisible to the caller.</p>
             * 
             * <strong>example:</strong>
             * <p>c72ca8e4-70f7-4a2a-9a09-c3c35c4738ec</p>
             */
            public Builder channelId(String channelId) {
                this.channelId = channelId;
                return this;
            }

            /**
             * <p>The type of the visible IM channel. Valid values: dingtalk (DingTalk), feishu (Lark), and wechat (WeCom). This field is empty when the type is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>dingtalk</p>
             */
            public Builder channelType(String channelType) {
                this.channelType = channelType;
                return this;
            }

            /**
             * <p>The UUID of the session. Inspection or alert analysis records are identified by TaskId.</p>
             * 
             * <strong>example:</strong>
             * <p>14bd2b24-0cb1-4b13-8c58-ec472830824f</p>
             */
            public Builder conversationId(String conversationId) {
                this.conversationId = conversationId;
                return this;
            }

            /**
             * <p>The ID of the associated connection flow. This field can be empty when there is no visible association.</p>
             * 
             * <strong>example:</strong>
             * <p>flow-0bf1640de8714271a2d5</p>
             */
            public Builder flowId(String flowId) {
                this.flowId = flowId;
                return this;
            }

            /**
             * <p>Indicates whether the associated scheduled task or IM channel is deleted. If deleted, you can still view the usage details, but the related redirect fields are empty. This field is not returned for other sources or when the association is missing.</p>
             */
            public Builder isDeleted(Boolean isDeleted) {
                this.isDeleted = isDeleted;
                return this;
            }

            /**
             * <p>The execution completion time corresponding to the most recent usage settlement for this record. The time is recorded in UTC, with the date and time separated by T. Fractional seconds are allowed, and the time zone suffix is omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02T08:15:42</p>
             */
            public Builder lastUsedAt(String lastUsedAt) {
                this.lastUsedAt = lastUsedAt;
                return this;
            }

            /**
             * <p>The list of model IDs that generated the usage.</p>
             */
            public Builder models(java.util.List<String> models) {
                this.models = models;
                return this;
            }

            /**
             * <p>The session title or the display name of the inspection or alert analysis record.</p>
             * 
             * <strong>example:</strong>
             * <p>Query instances in the Beijing region</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The execution type of intelligent O&amp;M. Valid values: inspection and alert. This field is empty for session records.</p>
             * 
             * <strong>example:</strong>
             * <p>inspection</p>
             */
            public Builder recordType(String recordType) {
                this.recordType = recordType;
                return this;
            }

            /**
             * <p>The ID of the scheduled task associated with the current session. You can use this ID together with ConversationId to open the task run records.</p>
             * 
             * <strong>example:</strong>
             * <p>68c91a09-59e0-4050-b477-5188653c82d4</p>
             */
            public Builder scheduleId(String scheduleId) {
                this.scheduleId = scheduleId;
                return this;
            }

            /**
             * <p>The name of the scheduled task. This field is returned only for scheduled task sessions and when the task is associated with the same Alibaba Cloud account and application.</p>
             * 
             * <strong>example:</strong>
             * <p>Daily instance check</p>
             */
            public Builder scheduleName(String scheduleName) {
                this.scheduleName = scheduleName;
                return this;
            }

            /**
             * <p>The ID of the scheduled inspection plan. You can use this ID to access the inspection report list of the plan. This field is empty for manual inspections.</p>
             * 
             * <strong>example:</strong>
             * <p>97317830-5092-48a1-a1e2-15a7dc9fd204</p>
             */
            public Builder scheduledId(String scheduledId) {
                this.scheduledId = scheduledId;
                return this;
            }

            /**
             * <p>The usage source. A value of chat indicates a normal conversation, im indicates an IM channel, scheduled_task indicates a scheduled task, and ai_post indicates inspection or alert analysis.</p>
             * 
             * <strong>example:</strong>
             * <p>im</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The time when the inspection record was generated, in UTC ISO 8601 format. You can use this time to locate the inspection report.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02T08:00:00Z</p>
             */
            public Builder startedAt(String startedAt) {
                this.startedAt = startedAt;
                return this;
            }

            /**
             * <p>The ID of the task executed by intelligent O&amp;M.</p>
             * 
             * <strong>example:</strong>
             * <p>7aede8570a9945e08053a17a32fc3756</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The settled usage for this record, in credits, rounded to one decimal place.</p>
             * 
             * <strong>example:</strong>
             * <p>48.5</p>
             */
            public Builder totalCredits(String totalCredits) {
                this.totalCredits = totalCredits;
                return this;
            }

            /**
             * <p>The usage type. A value of free indicates free quota, postpay indicates pay-as-you-go, included indicates usage within a plan, and mixed indicates a combination of multiple usage types.</p>
             * 
             * <strong>example:</strong>
             * <p>free</p>
             */
            public Builder usageType(String usageType) {
                this.usageType = usageType;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAgentUsageConversationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgentUsageConversationsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Items")
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("NextCursor")
        private String nextCursor;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.items = builder.items;
            this.nextCursor = builder.nextCursor;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        /**
         * @return nextCursor
         */
        public String getNextCursor() {
            return this.nextCursor;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<Items> items; 
            private String nextCursor; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.items = model.items;
                this.nextCursor = model.nextCursor;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The session, inspection, or alert analysis usage records on the current page.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The cursor for the next page. This field is empty when the end of the list is reached.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02T08:15:42|14bd2b24-0cb1-4b13-8c58-ec472830824f</p>
             */
            public Builder nextCursor(String nextCursor) {
                this.nextCursor = nextCursor;
                return this;
            }

            /**
             * <p>The total number of sessions and tasks that meet the filter conditions. Intelligent O&amp;M records are aggregated by executed tasks, while records from other sources are aggregated by session. The total count is not affected by the page size or cursor.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
