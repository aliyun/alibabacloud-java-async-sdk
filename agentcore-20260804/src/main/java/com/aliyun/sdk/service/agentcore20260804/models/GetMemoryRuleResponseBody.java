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
 * {@link GetMemoryRuleResponseBody} extends {@link TeaModel}
 *
 * <p>GetMemoryRuleResponseBody</p>
 */
public class GetMemoryRuleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private GetMemoryRuleResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMemoryRuleResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetMemoryRuleResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The code of the request processing result.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The processing result of the request.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code corresponding to the request processing result.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The description of the request processing result.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can provide this value for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01A00000-0000-0000-0000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetMemoryRuleResponseBody build() {
            return new GetMemoryRuleResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMemoryRuleResponseBody} extends {@link TeaModel}
     *
     * <p>GetMemoryRuleResponseBody</p>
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
             * <p>The custom extraction requirements used to restrict the content to be retained. If a conflict occurs with the memory store extraction instruction, the settings of this rule prevail. The auto type does not support non-empty instructions.</p>
             * 
             * <strong>example:</strong>
             * <p>Retain only long-term preferences explicitly expressed by the user</p>
             */
            public Builder instruction(String instruction) {
                this.instruction = instruction;
                return this;
            }

            /**
             * <p>The type of the memory extraction strategy. Valid values: auto (automatic extraction, which currently generates semantic memories), semantic (semantic memory), skill (skill), user_profile (user preference), and session_summary (session summary).</p>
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
     * {@link GetMemoryRuleResponseBody} extends {@link TeaModel}
     *
     * <p>GetMemoryRuleResponseBody</p>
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
             * <p>The trigger interval. Timing starts when the server receives the earliest message to be extracted in the same session, and extraction is triggered when the specified interval is reached. Subsequent messages do not reset the timer. Extraction is not triggered when there are no messages to be extracted. Unit: seconds. Valid values: 10 to 3,000. Default value: 20.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder intervalSeconds(Integer intervalSeconds) {
                this.intervalSeconds = intervalSeconds;
                return this;
            }

            /**
             * <p>The threshold for the number of messages to be extracted in the same session. Extraction is triggered when the cumulative number of messages reaches this value. Each message is counted once, regardless of the role and message type. Valid values: 1 to 50. Default value: 6.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder messageCount(Integer messageCount) {
                this.messageCount = messageCount;
                return this;
            }

            /**
             * <p>The threshold for the number of tokens in the text of messages to be extracted in the same session. Extraction is triggered when the cumulative number of tokens reaches this value. Valid values: 100 to 500,000. Default value: 5,000.</p>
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
     * {@link GetMemoryRuleResponseBody} extends {@link TeaModel}
     *
     * <p>GetMemoryRuleResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createdAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("enabled")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("failedTaskCount")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long failedTaskCount;

        @com.aliyun.core.annotation.NameInMap("lastExecutedAt")
        private String lastExecutedAt;

        @com.aliyun.core.annotation.NameInMap("lastTaskId")
        private String lastTaskId;

        @com.aliyun.core.annotation.NameInMap("lastTaskStatus")
        private String lastTaskStatus;

        @com.aliyun.core.annotation.NameInMap("memoryStoreId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String memoryStoreId;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("ruleId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String ruleId;

        @com.aliyun.core.annotation.NameInMap("strategy")
        @com.aliyun.core.annotation.Validation(required = true)
        private Strategy strategy;

        @com.aliyun.core.annotation.NameInMap("succeededTaskCount")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long succeededTaskCount;

        @com.aliyun.core.annotation.NameInMap("taskCount")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long taskCount;

        @com.aliyun.core.annotation.NameInMap("trigger")
        private Trigger trigger;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String updatedAt;

        private Data(Builder builder) {
            this.createdAt = builder.createdAt;
            this.description = builder.description;
            this.enabled = builder.enabled;
            this.failedTaskCount = builder.failedTaskCount;
            this.lastExecutedAt = builder.lastExecutedAt;
            this.lastTaskId = builder.lastTaskId;
            this.lastTaskStatus = builder.lastTaskStatus;
            this.memoryStoreId = builder.memoryStoreId;
            this.name = builder.name;
            this.ruleId = builder.ruleId;
            this.strategy = builder.strategy;
            this.succeededTaskCount = builder.succeededTaskCount;
            this.taskCount = builder.taskCount;
            this.trigger = builder.trigger;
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
         * @return failedTaskCount
         */
        public Long getFailedTaskCount() {
            return this.failedTaskCount;
        }

        /**
         * @return lastExecutedAt
         */
        public String getLastExecutedAt() {
            return this.lastExecutedAt;
        }

        /**
         * @return lastTaskId
         */
        public String getLastTaskId() {
            return this.lastTaskId;
        }

        /**
         * @return lastTaskStatus
         */
        public String getLastTaskStatus() {
            return this.lastTaskStatus;
        }

        /**
         * @return memoryStoreId
         */
        public String getMemoryStoreId() {
            return this.memoryStoreId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return ruleId
         */
        public String getRuleId() {
            return this.ruleId;
        }

        /**
         * @return strategy
         */
        public Strategy getStrategy() {
            return this.strategy;
        }

        /**
         * @return succeededTaskCount
         */
        public Long getSucceededTaskCount() {
            return this.succeededTaskCount;
        }

        /**
         * @return taskCount
         */
        public Long getTaskCount() {
            return this.taskCount;
        }

        /**
         * @return trigger
         */
        public Trigger getTrigger() {
            return this.trigger;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public static final class Builder {
            private String createdAt; 
            private String description; 
            private Boolean enabled; 
            private Long failedTaskCount; 
            private String lastExecutedAt; 
            private String lastTaskId; 
            private String lastTaskStatus; 
            private String memoryStoreId; 
            private String name; 
            private String ruleId; 
            private Strategy strategy; 
            private Long succeededTaskCount; 
            private Long taskCount; 
            private Trigger trigger; 
            private String updatedAt; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.createdAt = model.createdAt;
                this.description = model.description;
                this.enabled = model.enabled;
                this.failedTaskCount = model.failedTaskCount;
                this.lastExecutedAt = model.lastExecutedAt;
                this.lastTaskId = model.lastTaskId;
                this.lastTaskStatus = model.lastTaskStatus;
                this.memoryStoreId = model.memoryStoreId;
                this.name = model.name;
                this.ruleId = model.ruleId;
                this.strategy = model.strategy;
                this.succeededTaskCount = model.succeededTaskCount;
                this.taskCount = model.taskCount;
                this.trigger = model.trigger;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>The time when the rule was created. The time is in RFC 3339 format with time zone information.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-23T10:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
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
             * <p>Indicates whether the rule is enabled.</p>
             * <p>This parameter is required.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The number of failed tasks corresponding to the rule.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder failedTaskCount(Long failedTaskCount) {
                this.failedTaskCount = failedTaskCount;
                return this;
            }

            /**
             * <p>The start time of the latest task. The time is in RFC 3339 format with time zone information.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-23T10:00:00Z</p>
             */
            public Builder lastExecutedAt(String lastExecutedAt) {
                this.lastExecutedAt = lastExecutedAt;
                return this;
            }

            /**
             * <p>The ID of the latest task for the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>task-2f5f9c5a8d0e4c3b</p>
             */
            public Builder lastTaskId(String lastTaskId) {
                this.lastTaskId = lastTaskId;
                return this;
            }

            /**
             * <p>The execution status of the latest task for the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCEEDED</p>
             */
            public Builder lastTaskStatus(String lastTaskStatus) {
                this.lastTaskStatus = lastTaskStatus;
                return this;
            }

            /**
             * <p>The unique identifier of the memory store.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>ms-2f5f9c5a8d0e4c3b</p>
             */
            public Builder memoryStoreId(String memoryStoreId) {
                this.memoryStoreId = memoryStoreId;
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
             * <p>The unique identifier of the memory rule.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>rule-2f5f9c5a8d0e4c3b</p>
             */
            public Builder ruleId(String ruleId) {
                this.ruleId = ruleId;
                return this;
            }

            /**
             * <p>The memory extraction strategy, including the strategy type and custom extraction requirements.</p>
             * <p>This parameter is required.</p>
             */
            public Builder strategy(Strategy strategy) {
                this.strategy = strategy;
                return this;
            }

            /**
             * <p>The number of successful tasks corresponding to the rule.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder succeededTaskCount(Long succeededTaskCount) {
                this.succeededTaskCount = succeededTaskCount;
                return this;
            }

            /**
             * <p>The total number of tasks corresponding to the rule.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder taskCount(Long taskCount) {
                this.taskCount = taskCount;
                return this;
            }

            /**
             * <p>Returns all custom conditions with default values populated. Extraction is triggered when any condition is met. This field is not returned when the system default strategy is used.</p>
             */
            public Builder trigger(Trigger trigger) {
                this.trigger = trigger;
                return this;
            }

            /**
             * <p>The time when the rule was last updated. The time is in RFC 3339 format with time zone information.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-23T10:00:00Z</p>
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
