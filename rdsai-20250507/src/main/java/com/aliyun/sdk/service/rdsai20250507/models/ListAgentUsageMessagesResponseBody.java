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
 * {@link ListAgentUsageMessagesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAgentUsageMessagesResponseBody</p>
 */
public class ListAgentUsageMessagesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListAgentUsageMessagesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAgentUsageMessagesResponseBody create() {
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

        private Builder(ListAgentUsageMessagesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The settled message usage for the specified conversation. The usage type can be free, postpay, included, or mixed.</p>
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

        public ListAgentUsageMessagesResponseBody build() {
            return new ListAgentUsageMessagesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAgentUsageMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgentUsageMessagesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChannelId")
        private String channelId;

        @com.aliyun.core.annotation.NameInMap("FlowId")
        private String flowId;

        @com.aliyun.core.annotation.NameInMap("LastUsedAt")
        private String lastUsedAt;

        @com.aliyun.core.annotation.NameInMap("MessageId")
        private String messageId;

        @com.aliyun.core.annotation.NameInMap("Models")
        private java.util.List<String> models;

        @com.aliyun.core.annotation.NameInMap("Source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("TotalCredits")
        private String totalCredits;

        @com.aliyun.core.annotation.NameInMap("UsageType")
        private String usageType;

        private Items(Builder builder) {
            this.channelId = builder.channelId;
            this.flowId = builder.flowId;
            this.lastUsedAt = builder.lastUsedAt;
            this.messageId = builder.messageId;
            this.models = builder.models;
            this.source = builder.source;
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
         * @return channelId
         */
        public String getChannelId() {
            return this.channelId;
        }

        /**
         * @return flowId
         */
        public String getFlowId() {
            return this.flowId;
        }

        /**
         * @return lastUsedAt
         */
        public String getLastUsedAt() {
            return this.lastUsedAt;
        }

        /**
         * @return messageId
         */
        public String getMessageId() {
            return this.messageId;
        }

        /**
         * @return models
         */
        public java.util.List<String> getModels() {
            return this.models;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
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
            private String channelId; 
            private String flowId; 
            private String lastUsedAt; 
            private String messageId; 
            private java.util.List<String> models; 
            private String source; 
            private String totalCredits; 
            private String usageType; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.channelId = model.channelId;
                this.flowId = model.flowId;
                this.lastUsedAt = model.lastUsedAt;
                this.messageId = model.messageId;
                this.models = model.models;
                this.source = model.source;
                this.totalCredits = model.totalCredits;
                this.usageType = model.usageType;
            } 

            /**
             * <p>The UUID of the associated instant messaging (IM) channel. This parameter can be empty if there is no associated IM channel or if the channel is invisible to the caller.</p>
             * 
             * <strong>example:</strong>
             * <p>c72ca8e4-70f7-4a2a-9a09-c3c35c4738ec</p>
             */
            public Builder channelId(String channelId) {
                this.channelId = channelId;
                return this;
            }

            /**
             * <p>The ID of the associated flow. This parameter can be empty if no visible association exists.</p>
             * 
             * <strong>example:</strong>
             * <p>flow-0bf1640de8714271a2d5</p>
             */
            public Builder flowId(String flowId) {
                this.flowId = flowId;
                return this;
            }

            /**
             * <p>The execution completion time corresponding to the most recent usage settlement for the record. The time is recorded in UTC, with the date and time separated by T. Fractional seconds are allowed, and the time zone suffix is omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02T08:15:42</p>
             */
            public Builder lastUsedAt(String lastUsedAt) {
                this.lastUsedAt = lastUsedAt;
                return this;
            }

            /**
             * <p>The UUID of the message that generated the usage.</p>
             * 
             * <strong>example:</strong>
             * <p>7f4a9b2c-63de-4e81-9a27-5cb8d103e6f2</p>
             */
            public Builder messageId(String messageId) {
                this.messageId = messageId;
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
             * <p>The message source. A value of chat indicates a regular conversation, im indicates instant messaging, and scheduled_task indicates a scheduled task.</p>
             * 
             * <strong>example:</strong>
             * <p>im</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The settled usage for the record, in credits, rounded to one decimal place.</p>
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
     * {@link ListAgentUsageMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgentUsageMessagesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Items")
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("NextCursor")
        private String nextCursor;

        private Data(Builder builder) {
            this.items = builder.items;
            this.nextCursor = builder.nextCursor;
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

        public static final class Builder {
            private java.util.List<Items> items; 
            private String nextCursor; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.items = model.items;
                this.nextCursor = model.nextCursor;
            } 

            /**
             * <p>The settled message usage records on the current page.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The cursor for the next page. This parameter is empty when the end of the list is reached.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02T08:15:42|7f4a9b2c-63de-4e81-9a27-5cb8d103e6f2</p>
             */
            public Builder nextCursor(String nextCursor) {
                this.nextCursor = nextCursor;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
