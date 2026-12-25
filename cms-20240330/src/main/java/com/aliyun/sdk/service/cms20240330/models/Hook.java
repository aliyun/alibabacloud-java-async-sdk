// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link Hook} extends {@link TeaModel}
 *
 * <p>Hook</p>
 */
public class Hook extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("debug")
    private Boolean debug;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("enable")
    private Boolean enable;

    @com.aliyun.core.annotation.NameInMap("event")
    private String event;

    @com.aliyun.core.annotation.NameInMap("execution")
    private Execution execution;

    @com.aliyun.core.annotation.NameInMap("invisible")
    private Boolean invisible;

    @com.aliyun.core.annotation.NameInMap("match")
    private java.util.List<String> match;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("schemaVersion")
    private String schemaVersion;

    @com.aliyun.core.annotation.NameInMap("scope")
    private String scope;

    private Hook(Builder builder) {
        this.debug = builder.debug;
        this.description = builder.description;
        this.enable = builder.enable;
        this.event = builder.event;
        this.execution = builder.execution;
        this.invisible = builder.invisible;
        this.match = builder.match;
        this.name = builder.name;
        this.schemaVersion = builder.schemaVersion;
        this.scope = builder.scope;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Hook create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return debug
     */
    public Boolean getDebug() {
        return this.debug;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return enable
     */
    public Boolean getEnable() {
        return this.enable;
    }

    /**
     * @return event
     */
    public String getEvent() {
        return this.event;
    }

    /**
     * @return execution
     */
    public Execution getExecution() {
        return this.execution;
    }

    /**
     * @return invisible
     */
    public Boolean getInvisible() {
        return this.invisible;
    }

    /**
     * @return match
     */
    public java.util.List<String> getMatch() {
        return this.match;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return schemaVersion
     */
    public String getSchemaVersion() {
        return this.schemaVersion;
    }

    /**
     * @return scope
     */
    public String getScope() {
        return this.scope;
    }

    public static final class Builder {
        private Boolean debug; 
        private String description; 
        private Boolean enable; 
        private String event; 
        private Execution execution; 
        private Boolean invisible; 
        private java.util.List<String> match; 
        private String name; 
        private String schemaVersion; 
        private String scope; 

        private Builder() {
        } 

        private Builder(Hook model) {
            this.debug = model.debug;
            this.description = model.description;
            this.enable = model.enable;
            this.event = model.event;
            this.execution = model.execution;
            this.invisible = model.invisible;
            this.match = model.match;
            this.name = model.name;
            this.schemaVersion = model.schemaVersion;
            this.scope = model.scope;
        } 

        /**
         * debug.
         */
        public Builder debug(Boolean debug) {
            this.debug = debug;
            return this;
        }

        /**
         * description.
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>仅为 true 时执行；未配置时不启用。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enable(Boolean enable) {
            this.enable = enable;
            return this;
        }

        /**
         * <p>每个 Hook 仅处理一个事件。</p>
         * 
         * <strong>example:</strong>
         * <p>ToolStart</p>
         */
        public Builder event(String event) {
            this.event = event;
            return this;
        }

        /**
         * <p>配置该 Hook 的同步执行、总超时、重试次数和非法返回值处理策略。</p>
         */
        public Builder execution(Execution execution) {
            this.execution = execution;
            return this;
        }

        /**
         * <p>为 true 时，Hook 调用事件不发送给前端，无论是否开启 debug。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder invisible(Boolean invisible) {
            this.invisible = invisible;
            return this;
        }

        /**
         * <p>仅 ToolStart、ToolEnd 按实际工具名称精确匹配，支持 Read、Write、Bash、Edit 等工具名称，不支持通配符；空数组不限制工具，其他事件忽略此字段。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Read&quot;,&quot;Write&quot;,&quot;Bash&quot;,&quot;Edit&quot;]</p>
         */
        public Builder match(java.util.List<String> match) {
            this.match = match;
            return this;
        }

        /**
         * <p>仅允许数字、英文字母、下划线和连字符，不能为空；同名 Hook 仍按列表顺序独立执行。</p>
         * 
         * <strong>example:</strong>
         * <p>command-guard</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * schemaVersion.
         */
        public Builder schemaVersion(String schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }

        /**
         * <p>all 表示 Chat 和 Mission；chat 或 mission 表示仅对应场景生效。</p>
         * 
         * <strong>example:</strong>
         * <p>all</p>
         */
        public Builder scope(String scope) {
            this.scope = scope;
            return this;
        }

        public Hook build() {
            return new Hook(this);
        } 

    } 

    /**
     * 
     * {@link Hook} extends {@link TeaModel}
     *
     * <p>Hook</p>
     */
    public static class Execution extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("failResult")
        private String failResult;

        @com.aliyun.core.annotation.NameInMap("instruction")
        private String instruction;

        @com.aliyun.core.annotation.NameInMap("maxRetry")
        @com.aliyun.core.annotation.Validation(maximum = 3)
        private Long maxRetry;

        @com.aliyun.core.annotation.NameInMap("timeoutSeconds")
        @com.aliyun.core.annotation.Validation(maximum = 30, minimum = 1)
        private Long timeoutSeconds;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Execution(Builder builder) {
            this.failResult = builder.failResult;
            this.instruction = builder.instruction;
            this.maxRetry = builder.maxRetry;
            this.timeoutSeconds = builder.timeoutSeconds;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Execution create() {
            return builder().build();
        }

        /**
         * @return failResult
         */
        public String getFailResult() {
            return this.failResult;
        }

        /**
         * @return instruction
         */
        public String getInstruction() {
            return this.instruction;
        }

        /**
         * @return maxRetry
         */
        public Long getMaxRetry() {
            return this.maxRetry;
        }

        /**
         * @return timeoutSeconds
         */
        public Long getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String failResult; 
            private String instruction; 
            private Long maxRetry; 
            private Long timeoutSeconds; 
            private String type; 

            private Builder() {
            } 

            private Builder(Execution model) {
                this.failResult = model.failResult;
                this.instruction = model.instruction;
                this.maxRetry = model.maxRetry;
                this.timeoutSeconds = model.timeoutSeconds;
                this.type = model.type;
            } 

            /**
             * <p>重试后 Handler 返回值仍不合法时，按 allow 或 reject 处理。</p>
             * 
             * <strong>example:</strong>
             * <p>allow</p>
             */
            public Builder failResult(String failResult) {
                this.failResult = failResult;
                return this;
            }

            /**
             * <p>prompt 类型为提示词，bash 类型为 Bash 脚本，python3 类型为 Python 3 脚本，hint 类型为直接追加到上下文的文本；这四种类型必须提供非空 UTF-8 文本。</p>
             * 
             * <strong>example:</strong>
             * <p>检查当前工具调用是否安全。</p>
             */
            public Builder instruction(String instruction) {
                this.instruction = instruction;
                return this;
            }

            /**
             * <p>失败后的额外尝试次数，取值范围为 0–3 次。</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder maxRetry(Long maxRetry) {
                this.maxRetry = maxRetry;
                return this;
            }

            /**
             * <p>超时范围为 1–30 秒，该 Hook 的全部尝试与等待共用此超时。</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder timeoutSeconds(Long timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            /**
             * <p>仅支持 prompt、bash、python3 和 hint。</p>
             * 
             * <strong>example:</strong>
             * <p>prompt</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Execution build() {
                return new Execution(this);
            } 

        } 

    }
}
