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
 * {@link GetConversationsResponseBody} extends {@link TeaModel}
 *
 * <p>GetConversationsResponseBody</p>
 */
public class GetConversationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("HasMore")
    private String hasMore;

    @com.aliyun.core.annotation.NameInMap("Limit")
    private Long limit;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetConversationsResponseBody(Builder builder) {
        this.data = builder.data;
        this.hasMore = builder.hasMore;
        this.limit = builder.limit;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetConversationsResponseBody create() {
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
     * @return hasMore
     */
    public String getHasMore() {
        return this.hasMore;
    }

    /**
     * @return limit
     */
    public Long getLimit() {
        return this.limit;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private String hasMore; 
        private Long limit; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetConversationsResponseBody model) {
            this.data = model.data;
            this.hasMore = model.hasMore;
            this.limit = model.limit;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The request result.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Indicates whether more pages exist.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder hasMore(String hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * <p>The Settings for the number of entries per page during paging in a paged query. Valid values: 1 to 100. Default value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>FE9C65D7-930F-57A5-A207-8C396329****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetConversationsResponseBody build() {
            return new GetConversationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetConversationsResponseBody} extends {@link TeaModel}
     *
     * <p>GetConversationsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Introduction")
        private String introduction;

        @com.aliyun.core.annotation.NameInMap("IsRunning")
        private Boolean isRunning;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("ScheduledMessageId")
        private String scheduledMessageId;

        @com.aliyun.core.annotation.NameInMap("ScheduledTriggerType")
        private String scheduledTriggerType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdatedAt")
        private String updatedAt;

        private Data(Builder builder) {
            this.createdAt = builder.createdAt;
            this.id = builder.id;
            this.introduction = builder.introduction;
            this.isRunning = builder.isRunning;
            this.name = builder.name;
            this.scheduledMessageId = builder.scheduledMessageId;
            this.scheduledTriggerType = builder.scheduledTriggerType;
            this.status = builder.status;
            this.updatedAt = builder.updatedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return introduction
         */
        public String getIntroduction() {
            return this.introduction;
        }

        /**
         * @return isRunning
         */
        public Boolean getIsRunning() {
            return this.isRunning;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return scheduledMessageId
         */
        public String getScheduledMessageId() {
            return this.scheduledMessageId;
        }

        /**
         * @return scheduledTriggerType
         */
        public String getScheduledTriggerType() {
            return this.scheduledTriggerType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public static final class Builder {
            private String createdAt; 
            private String id; 
            private String introduction; 
            private Boolean isRunning; 
            private String name; 
            private String scheduledMessageId; 
            private String scheduledTriggerType; 
            private String status; 
            private String updatedAt; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.createdAt = model.createdAt;
                this.id = model.id;
                this.introduction = model.introduction;
                this.isRunning = model.isRunning;
                this.name = model.name;
                this.scheduledMessageId = model.scheduledMessageId;
                this.scheduledTriggerType = model.scheduledTriggerType;
                this.status = model.status;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>1764055092</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The ID of the historical conversation.</p>
             * 
             * <strong>example:</strong>
             * <p>60b335ca-124d-4ee1-864b-de554987****</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The conversation introduction.</p>
             * 
             * <strong>example:</strong>
             * <p>Test searching for RDS resources</p>
             */
            public Builder introduction(String introduction) {
                this.introduction = introduction;
                return this;
            }

            /**
             * <p>The running status of the session.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isRunning(Boolean isRunning) {
                this.isRunning = isRunning;
                return this;
            }

            /**
             * <p>The name of the historical conversation.</p>
             * 
             * <strong>example:</strong>
             * <p>Search for RDS resources</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the message that first triggered the scheduled task. This parameter is returned only when a scheduled task is specified.</p>
             * 
             * <strong>example:</strong>
             * <p>7f4a9b2c-63de-4e81-9a27-5cb8d103e6f2</p>
             */
            public Builder scheduledMessageId(String scheduledMessageId) {
                this.scheduledMessageId = scheduledMessageId;
                return this;
            }

            /**
             * <p>The trigger type of the first run of the scheduled task. This parameter is returned only when the task run record provides a trigger type.</p>
             * 
             * <strong>example:</strong>
             * <p>scheduled</p>
             */
            public Builder scheduledTriggerType(String scheduledTriggerType) {
                this.scheduledTriggerType = scheduledTriggerType;
                return this;
            }

            /**
             * <p>The session status.</p>
             * 
             * <strong>example:</strong>
             * <p>idle</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The update time.</p>
             * 
             * <strong>example:</strong>
             * <p>1785919275</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
