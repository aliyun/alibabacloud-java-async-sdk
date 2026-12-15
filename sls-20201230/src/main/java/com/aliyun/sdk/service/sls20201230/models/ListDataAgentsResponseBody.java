// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link ListDataAgentsResponseBody} extends {@link TeaModel}
 *
 * <p>ListDataAgentsResponseBody</p>
 */
public class ListDataAgentsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    private ListDataAgentsResponseBody(Builder builder) {
        this.items = builder.items;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDataAgentsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    public static final class Builder {
        private java.util.List<Items> items; 
        private String nextToken; 

        private Builder() {
        } 

        private Builder(ListDataAgentsResponseBody model) {
            this.items = model.items;
            this.nextToken = model.nextToken;
        } 

        /**
         * <p>The list of DataAgents, sorted by creation time in descending order. An empty array is returned if no matching results are found.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The pagination cursor for the next page. This field is not returned when the last page is reached, and no further requests are needed.</p>
         * 
         * <strong>example:</strong>
         * <p>MjAyNi0wOC0xNFQxMDowMDowM1oAbXktYWdlbnQ</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        public ListDataAgentsResponseBody build() {
            return new ListDataAgentsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDataAgentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDataAgentsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("contextModels")
        private java.util.List<String> contextModels;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("roleArn")
        private String roleArn;

        @com.aliyun.core.annotation.NameInMap("systemPrompt")
        private String systemPrompt;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private String updatedAt;

        private Items(Builder builder) {
            this.contextModels = builder.contextModels;
            this.createdAt = builder.createdAt;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.name = builder.name;
            this.roleArn = builder.roleArn;
            this.systemPrompt = builder.systemPrompt;
            this.updatedAt = builder.updatedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return contextModels
         */
        public java.util.List<String> getContextModels() {
            return this.contextModels;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return roleArn
         */
        public String getRoleArn() {
            return this.roleArn;
        }

        /**
         * @return systemPrompt
         */
        public String getSystemPrompt() {
            return this.systemPrompt;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public static final class Builder {
            private java.util.List<String> contextModels; 
            private String createdAt; 
            private String description; 
            private String displayName; 
            private String name; 
            private String roleArn; 
            private String systemPrompt; 
            private String updatedAt; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.contextModels = model.contextModels;
                this.createdAt = model.createdAt;
                this.description = model.description;
                this.displayName = model.displayName;
                this.name = model.name;
                this.roleArn = model.roleArn;
                this.systemPrompt = model.systemPrompt;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>The list of context model names associated with the DataAgent.</p>
             */
            public Builder contextModels(java.util.List<String> contextModels) {
                this.contextModels = contextModels;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 format in the UTC time zone, accurate to seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-14T10:00:03Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The description of the DataAgent. An empty string is returned if not set.</p>
             * 
             * <strong>example:</strong>
             * <p>Responsible for analyzing order and revenue-related logs and generating daily summary reports</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name. An empty string is returned if not set, and it is not backfilled with the name value. When displaying, fall back to displayName || name.</p>
             * 
             * <strong>example:</strong>
             * <p>Order analysis assistant</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The name of the DataAgent.</p>
             * 
             * <strong>example:</strong>
             * <p>order-analysis-agent</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ARN of the RAM role assumed by the DataAgent.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::123456789012****:role/sls-dataagent-role</p>
             */
            public Builder roleArn(String roleArn) {
                this.roleArn = roleArn;
                return this;
            }

            /**
             * <p>The system prompt of the DataAgent. An empty string is returned if not set.</p>
             * 
             * <strong>example:</strong>
             * <p>You are a data analysis assistant for the order domain. Only answer questions related to orders and revenue. If you are unsure, explain the reason instead of guessing</p>
             */
            public Builder systemPrompt(String systemPrompt) {
                this.systemPrompt = systemPrompt;
                return this;
            }

            /**
             * <p>The time of the last update. The format is the same as createdAt.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-15T09:20:31Z</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
