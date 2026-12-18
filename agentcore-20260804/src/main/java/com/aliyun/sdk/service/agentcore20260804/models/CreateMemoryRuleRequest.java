// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link CreateMemoryRuleRequest} extends {@link RequestModel}
 *
 * <p>CreateMemoryRuleRequest</p>
 */
public class CreateMemoryRuleRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("memoryStoreName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String memoryStoreName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private CreateMemoryRuleRequestBody body;

    private CreateMemoryRuleRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.memoryStoreName = builder.memoryStoreName;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateMemoryRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return memoryStoreName
     */
    public String getMemoryStoreName() {
        return this.memoryStoreName;
    }

    /**
     * @return body
     */
    public CreateMemoryRuleRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<CreateMemoryRuleRequest, Builder> {
        private String workspaceId; 
        private String memoryStoreName; 
        private CreateMemoryRuleRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(CreateMemoryRuleRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.memoryStoreName = request.memoryStoreName;
            this.body = request.body;
        } 

        /**
         * <p>The ID of the workspace to which the memory store belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-2f5f9c5a8d0e4c3b</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The name of the memory store.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-memory</p>
         */
        public Builder memoryStoreName(String memoryStoreName) {
            this.putPathParameter("memoryStoreName", memoryStoreName);
            this.memoryStoreName = memoryStoreName;
            return this;
        }

        /**
         * <p>The request body for this operation.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(CreateMemoryRuleRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public CreateMemoryRuleRequest build() {
            return new CreateMemoryRuleRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateMemoryRuleRequest} extends {@link TeaModel}
     *
     * <p>CreateMemoryRuleRequest</p>
     */
    public static class Strategy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("instruction")
        private String instruction;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private Strategy(Builder builder) {
            this.instruction = builder.instruction;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Strategy create() {
            return builder().build();
        }

        /**
         * @return instruction
         */
        public String getInstruction() {
            return this.instruction;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String instruction; 
            private String type; 

            private Builder() {
            } 

            private Builder(Strategy model) {
                this.instruction = model.instruction;
                this.type = model.type;
            } 

            /**
             * <p>The custom extraction requirements used to restrict the content to be retained. If a conflict occurs with the extraction instructions of the memory store, the settings of this rule prevail. The auto type does not support non-empty instructions.</p>
             * 
             * <strong>example:</strong>
             * <p>Retain only long-term preferences explicitly expressed by the user</p>
             */
            public Builder instruction(String instruction) {
                this.instruction = instruction;
                return this;
            }

            /**
             * <p>The type of the memory extraction strategy. Valid values: auto (automatic extraction, which currently generates semantic memories), semantic (semantic memory), skill (skill memory), user_profile (user preference), and session_summary (session summary).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>auto</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Strategy build() {
                return new Strategy(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMemoryRuleRequest} extends {@link TeaModel}
     *
     * <p>CreateMemoryRuleRequest</p>
     */
    public static class Trigger extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("intervalSeconds")
        @com.aliyun.core.annotation.Validation(maximum = 3000, minimum = 10)
        private Integer intervalSeconds;

        @com.aliyun.core.annotation.NameInMap("messageCount")
        @com.aliyun.core.annotation.Validation(maximum = 50, minimum = 1)
        private Integer messageCount;

        @com.aliyun.core.annotation.NameInMap("tokenCount")
        @com.aliyun.core.annotation.Validation(maximum = 500000, minimum = 100)
        private Integer tokenCount;

        private Trigger(Builder builder) {
            this.intervalSeconds = builder.intervalSeconds;
            this.messageCount = builder.messageCount;
            this.tokenCount = builder.tokenCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Trigger create() {
            return builder().build();
        }

        /**
         * @return intervalSeconds
         */
        public Integer getIntervalSeconds() {
            return this.intervalSeconds;
        }

        /**
         * @return messageCount
         */
        public Integer getMessageCount() {
            return this.messageCount;
        }

        /**
         * @return tokenCount
         */
        public Integer getTokenCount() {
            return this.tokenCount;
        }

        public static final class Builder {
            private Integer intervalSeconds; 
            private Integer messageCount; 
            private Integer tokenCount; 

            private Builder() {
            } 

            private Builder(Trigger model) {
                this.intervalSeconds = model.intervalSeconds;
                this.messageCount = model.messageCount;
                this.tokenCount = model.tokenCount;
            } 

            /**
             * <p>Timing starts when the server receives the earliest pending message in the same session, and extraction is triggered when the specified interval is reached. Subsequent messages do not reset the timer. Extraction is not triggered when there are no pending messages. Unit: seconds. Valid values: 10 to 3,000. Default value: 20.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder intervalSeconds(Integer intervalSeconds) {
                this.intervalSeconds = intervalSeconds;
                return this;
            }

            /**
             * <p>Extraction is triggered when the cumulative number of pending messages in the same session reaches this threshold. Each message is counted once, regardless of the role and message type. Valid values: 1 to 50. Default value: 6.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder messageCount(Integer messageCount) {
                this.messageCount = messageCount;
                return this;
            }

            /**
             * <p>Extraction is triggered when the cumulative number of tokens in the text of pending messages in the same session reaches this threshold. Valid values: 100 to 500,000. Default value: 5,000.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder tokenCount(Integer tokenCount) {
                this.tokenCount = tokenCount;
                return this;
            }

            public Trigger build() {
                return new Trigger(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMemoryRuleRequest} extends {@link TeaModel}
     *
     * <p>CreateMemoryRuleRequest</p>
     */
    public static class CreateMemoryRuleRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("strategy")
        @com.aliyun.core.annotation.Validation(required = true)
        private Strategy strategy;

        @com.aliyun.core.annotation.NameInMap("trigger")
        private Trigger trigger;

        private CreateMemoryRuleRequestBody(Builder builder) {
            this.description = builder.description;
            this.enabled = builder.enabled;
            this.name = builder.name;
            this.strategy = builder.strategy;
            this.trigger = builder.trigger;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateMemoryRuleRequestBody create() {
            return builder().build();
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
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return strategy
         */
        public Strategy getStrategy() {
            return this.strategy;
        }

        /**
         * @return trigger
         */
        public Trigger getTrigger() {
            return this.trigger;
        }

        public static final class Builder {
            private String description; 
            private Boolean enabled; 
            private String name; 
            private Strategy strategy; 
            private Trigger trigger; 

            private Builder() {
            } 

            private Builder(CreateMemoryRuleRequestBody model) {
                this.description = model.description;
                this.enabled = model.enabled;
                this.name = model.name;
                this.strategy = model.strategy;
                this.trigger = model.trigger;
            } 

            /**
             * <p>The description of the memory rule. The description can be up to 1,024 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>Extract long-term preferences explicitly expressed by the user</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Specifies whether the rule is enabled. If this parameter is omitted during creation, the default value is true.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The name of the memory rule. The name must be 1 to 128 characters in length.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Long-term preferences</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The memory extraction strategy, which includes the strategy type and custom extraction requirements.</p>
             * <p>This parameter is required.</p>
             */
            public Builder strategy(Strategy strategy) {
                this.strategy = strategy;
                return this;
            }

            /**
             * <p>If this parameter is omitted or an empty object {} is passed, the system default strategy is used. For a non-empty object, missing conditions are filled with default values (6 messages, 5,000 tokens, and 20 seconds). Extraction is triggered when any condition is met.</p>
             */
            public Builder trigger(Trigger trigger) {
                this.trigger = trigger;
                return this;
            }

            public CreateMemoryRuleRequestBody build() {
                return new CreateMemoryRuleRequestBody(this);
            } 

        } 

    }
}
