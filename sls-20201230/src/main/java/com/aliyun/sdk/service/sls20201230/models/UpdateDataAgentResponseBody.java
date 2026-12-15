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
 * {@link UpdateDataAgentResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateDataAgentResponseBody</p>
 */
public class UpdateDataAgentResponseBody extends TeaModel {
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

    @com.aliyun.core.annotation.NameInMap("userId")
    private String userId;

    private UpdateDataAgentResponseBody(Builder builder) {
        this.contextModels = builder.contextModels;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.name = builder.name;
        this.roleArn = builder.roleArn;
        this.systemPrompt = builder.systemPrompt;
        this.updatedAt = builder.updatedAt;
        this.userId = builder.userId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateDataAgentResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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

    /**
     * @return userId
     */
    public String getUserId() {
        return this.userId;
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
        private String userId; 

        private Builder() {
        } 

        private Builder(UpdateDataAgentResponseBody model) {
            this.contextModels = model.contextModels;
            this.createdAt = model.createdAt;
            this.description = model.description;
            this.displayName = model.displayName;
            this.name = model.name;
            this.roleArn = model.roleArn;
            this.systemPrompt = model.systemPrompt;
            this.updatedAt = model.updatedAt;
            this.userId = model.userId;
        } 

        /**
         * <p>The list of names of context models associated with the DataAgent after the update.</p>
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
         * <p>The updated description of the DataAgent. An empty string is returned if it is not set.</p>
         * 
         * <strong>example:</strong>
         * <p>Analyzes order and revenue-related logs and outputs daily summary reports</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The updated display name. An empty string <code>&quot;&quot;</code> is returned if it is not set (it is not backfilled with <code>name</code>). When displaying, fall back to <code>displayName || name</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>Order analysis assistant</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The name of the DataAgent, which is the same as the name passed in the request path.</p>
         * 
         * <strong>example:</strong>
         * <p>order-analysis-agent</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The ARN of the RAM role assumed by the DataAgent after the update. The format is acs:ram::123456789012****:role/<role name>.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::123456789012****:role/sls-dataagent-role</p>
         */
        public Builder roleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }

        /**
         * <p>The updated system prompt. An empty string is returned if it is not set.</p>
         * 
         * <strong>example:</strong>
         * <p>You are a data analysis assistant in the order domain. Only answer questions related to orders and revenue. When uncertain, explain the reason instead of guessing</p>
         */
        public Builder systemPrompt(String systemPrompt) {
            this.systemPrompt = systemPrompt;
            return this;
        }

        /**
         * <p>The time when this update takes effect. The format is the same as createdAt.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-14T11:20:35Z</p>
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud account to which the DataAgent belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012****</p>
         */
        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public UpdateDataAgentResponseBody build() {
            return new UpdateDataAgentResponseBody(this);
        } 

    } 

}
