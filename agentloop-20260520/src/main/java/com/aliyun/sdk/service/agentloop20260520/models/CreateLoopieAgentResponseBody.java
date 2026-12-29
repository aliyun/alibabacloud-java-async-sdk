// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link CreateLoopieAgentResponseBody} extends {@link TeaModel}
 *
 * <p>CreateLoopieAgentResponseBody</p>
 */
public class CreateLoopieAgentResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createdAt")
    private String createdAt;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private String updatedAt;

    @com.aliyun.core.annotation.NameInMap("userId")
    private String userId;

    private CreateLoopieAgentResponseBody(Builder builder) {
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.name = builder.name;
        this.requestId = builder.requestId;
        this.updatedAt = builder.updatedAt;
        this.userId = builder.userId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLoopieAgentResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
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
        private String createdAt; 
        private String description; 
        private String name; 
        private String requestId; 
        private String updatedAt; 
        private String userId; 

        private Builder() {
        } 

        private Builder(CreateLoopieAgentResponseBody model) {
            this.createdAt = model.createdAt;
            this.description = model.description;
            this.name = model.name;
            this.requestId = model.requestId;
            this.updatedAt = model.updatedAt;
            this.userId = model.userId;
        } 

        /**
         * <p>The time when the agent was created. This field may be omitted in the creation response. You can call GetLoopieAgent to query it.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:00:00Z</p>
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The description submitted in the current request. After a repeated creation, you can call GetLoopieAgent to query the saved description.</p>
         * 
         * <strong>example:</strong>
         * <p>AgentLoop global assistant</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The business name of the Loopie assistant. This name is used when creating a session.</p>
         * 
         * <strong>example:</strong>
         * <p>agentloop_bot</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The time when the agent was last updated. This field may be omitted in the creation response. You can call GetLoopieAgent to query it.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T09:00:00Z</p>
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud account to which the agent belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public CreateLoopieAgentResponseBody build() {
            return new CreateLoopieAgentResponseBody(this);
        } 

    } 

}
