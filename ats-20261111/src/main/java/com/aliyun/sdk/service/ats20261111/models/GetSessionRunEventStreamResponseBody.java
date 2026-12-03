// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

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
 * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
 *
 * <p>GetSessionRunEventStreamResponseBody</p>
 */
public class GetSessionRunEventStreamResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Event")
    @com.aliyun.core.annotation.Validation(required = true)
    private Event event;

    @com.aliyun.core.annotation.NameInMap("ProtocolVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String protocolVersion;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RunId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String runId;

    @com.aliyun.core.annotation.NameInMap("Sequence")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sequence;

    @com.aliyun.core.annotation.NameInMap("SessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private GetSessionRunEventStreamResponseBody(Builder builder) {
        this.event = builder.event;
        this.protocolVersion = builder.protocolVersion;
        this.requestId = builder.requestId;
        this.runId = builder.runId;
        this.sequence = builder.sequence;
        this.sessionId = builder.sessionId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSessionRunEventStreamResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return event
     */
    public Event getEvent() {
        return this.event;
    }

    /**
     * @return protocolVersion
     */
    public String getProtocolVersion() {
        return this.protocolVersion;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return runId
     */
    public String getRunId() {
        return this.runId;
    }

    /**
     * @return sequence
     */
    public String getSequence() {
        return this.sequence;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder {
        private Event event; 
        private String protocolVersion; 
        private String requestId; 
        private String runId; 
        private String sequence; 
        private String sessionId; 
        private String workspaceId; 

        private Builder() {
        } 

        private Builder(GetSessionRunEventStreamResponseBody model) {
            this.event = model.event;
            this.protocolVersion = model.protocolVersion;
            this.requestId = model.requestId;
            this.runId = model.runId;
            this.sequence = model.sequence;
            this.sessionId = model.sessionId;
            this.workspaceId = model.workspaceId;
        } 

        /**
         * <p>按 type 读取条件字段。AG-UI 字段使用原生大小写。</p>
         * <p>This parameter is required.</p>
         */
        public Builder event(Event event) {
            this.event = event;
            return this;
        }

        /**
         * <p>协议版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        public Builder protocolVersion(String protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
        }

        /**
         * <p>请求的唯一标识，可用于定位本次调用。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>运行 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1cf936e7-dad9-5e91-97aa-b50a6c958174</p>
         */
        public Builder runId(String runId) {
            this.runId = runId;
            return this;
        }

        /**
         * <p>与 SSE id 相同的持久化会话事件序号（十进制字符串），过滤后允许跳号。心跳没有 Sequence。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sequence(String sequence) {
            this.sequence = sequence;
            return this;
        }

        /**
         * <p>会话 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>工作空间 ID。使用目标工作空间的标识，可从 ListWorkspaces 的返回结果获取。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        public GetSessionRunEventStreamResponseBody build() {
            return new GetSessionRunEventStreamResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class RuntimeInput extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("inputId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String inputId;

        @com.aliyun.core.annotation.NameInMap("ordinal")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long ordinal;

        @com.aliyun.core.annotation.NameInMap("reply")
        private String reply;

        @com.aliyun.core.annotation.NameInMap("status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        private RuntimeInput(Builder builder) {
            this.inputId = builder.inputId;
            this.ordinal = builder.ordinal;
            this.reply = builder.reply;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RuntimeInput create() {
            return builder().build();
        }

        /**
         * @return inputId
         */
        public String getInputId() {
            return this.inputId;
        }

        /**
         * @return ordinal
         */
        public Long getOrdinal() {
            return this.ordinal;
        }

        /**
         * @return reply
         */
        public String getReply() {
            return this.reply;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String inputId; 
            private Long ordinal; 
            private String reply; 
            private String status; 

            private Builder() {
            } 

            private Builder(RuntimeInput model) {
                this.inputId = model.inputId;
                this.ordinal = model.ordinal;
                this.reply = model.reply;
                this.status = model.status;
            } 

            /**
             * <p>调用方提交的补充输入标识。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>3be6bfba-66b0-524a-8e02-c5a88f5b71dc</p>
             */
            public Builder inputId(String inputId) {
                this.inputId = inputId;
                return this;
            }

            /**
             * <p>该输入在目标轮内的受理顺序，从 1 开始。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ordinal(Long ordinal) {
                this.ordinal = ordinal;
                return this;
            }

            /**
             * <p>服务端提供的处理说明，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>继续执行</p>
             */
            public Builder reply(String reply) {
                this.reply = reply;
                return this;
            }

            /**
             * <p>这条补充输入的处理状态。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>accepted</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public RuntimeInput build() {
                return new RuntimeInput(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class Metadata extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("runtimeInput")
        private RuntimeInput runtimeInput;

        private Metadata(Builder builder) {
            this.runtimeInput = builder.runtimeInput;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Metadata create() {
            return builder().build();
        }

        /**
         * @return runtimeInput
         */
        public RuntimeInput getRuntimeInput() {
            return this.runtimeInput;
        }

        public static final class Builder {
            private RuntimeInput runtimeInput; 

            private Builder() {
            } 

            private Builder(Metadata model) {
                this.runtimeInput = model.runtimeInput;
            } 

            /**
             * <p>按 inputId 关联这条补充的处理状态。</p>
             */
            public Builder runtimeInput(RuntimeInput runtimeInput) {
                this.runtimeInput = runtimeInput;
                return this;
            }

            public Metadata build() {
                return new Metadata(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        @com.aliyun.core.annotation.Validation(required = true)
        private String content;

        @com.aliyun.core.annotation.NameInMap("id")
        @com.aliyun.core.annotation.Validation(required = true)
        private String id;

        @com.aliyun.core.annotation.NameInMap("metadata")
        private Metadata metadata;

        @com.aliyun.core.annotation.NameInMap("role")
        @com.aliyun.core.annotation.Validation(required = true)
        private String role;

        private Messages(Builder builder) {
            this.content = builder.content;
            this.id = builder.id;
            this.metadata = builder.metadata;
            this.role = builder.role;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Messages create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return metadata
         */
        public Metadata getMetadata() {
            return this.metadata;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        public static final class Builder {
            private String content; 
            private String id; 
            private Metadata metadata; 
            private String role; 

            private Builder() {
            } 

            private Builder(Messages model) {
                this.content = model.content;
                this.id = model.id;
                this.metadata = model.metadata;
                this.role = model.role;
            } 

            /**
             * <p>内容。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>验证登录流程</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>不透明消息标识。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>补充输入的公开处理状态。</p>
             */
            public Builder metadata(Metadata metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>角色。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            public Messages build() {
                return new Messages(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class Outcome extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private Outcome(Builder builder) {
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Outcome create() {
            return builder().build();
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String type; 

            private Builder() {
            } 

            private Builder(Outcome model) {
                this.type = model.type;
            } 

            /**
             * <p>类型。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Outcome build() {
                return new Outcome(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class AuthorizationScope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Actions")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> actions;

        @com.aliyun.core.annotation.NameInMap("Environment")
        @com.aliyun.core.annotation.Validation(required = true)
        private String environment;

        @com.aliyun.core.annotation.NameInMap("ModificationAssets")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> modificationAssets;

        @com.aliyun.core.annotation.NameInMap("RoundCount")
        private Long roundCount;

        @com.aliyun.core.annotation.NameInMap("ScopeTemplateDigest")
        private String scopeTemplateDigest;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String targetId;

        private AuthorizationScope(Builder builder) {
            this.actions = builder.actions;
            this.environment = builder.environment;
            this.modificationAssets = builder.modificationAssets;
            this.roundCount = builder.roundCount;
            this.scopeTemplateDigest = builder.scopeTemplateDigest;
            this.targetId = builder.targetId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AuthorizationScope create() {
            return builder().build();
        }

        /**
         * @return actions
         */
        public java.util.List<String> getActions() {
            return this.actions;
        }

        /**
         * @return environment
         */
        public String getEnvironment() {
            return this.environment;
        }

        /**
         * @return modificationAssets
         */
        public java.util.List<String> getModificationAssets() {
            return this.modificationAssets;
        }

        /**
         * @return roundCount
         */
        public Long getRoundCount() {
            return this.roundCount;
        }

        /**
         * @return scopeTemplateDigest
         */
        public String getScopeTemplateDigest() {
            return this.scopeTemplateDigest;
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        public static final class Builder {
            private java.util.List<String> actions; 
            private String environment; 
            private java.util.List<String> modificationAssets; 
            private Long roundCount; 
            private String scopeTemplateDigest; 
            private String targetId; 

            private Builder() {
            } 

            private Builder(AuthorizationScope model) {
                this.actions = model.actions;
                this.environment = model.environment;
                this.modificationAssets = model.modificationAssets;
                this.roundCount = model.roundCount;
                this.scopeTemplateDigest = model.scopeTemplateDigest;
                this.targetId = model.targetId;
            } 

            /**
             * <p>本次请求执行的动作。</p>
             * <p>This parameter is required.</p>
             */
            public Builder actions(java.util.List<String> actions) {
                this.actions = actions;
                return this;
            }

            /**
             * <p>执行所用环境。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>staging</p>
             */
            public Builder environment(String environment) {
                this.environment = environment;
                return this;
            }

            /**
             * <p>允许修改的资产标识，可为空数组。</p>
             * <p>This parameter is required.</p>
             */
            public Builder modificationAssets(java.util.List<String> modificationAssets) {
                this.modificationAssets = modificationAssets;
                return this;
            }

            /**
             * <p>模板授权覆盖的轮数，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder roundCount(Long roundCount) {
                this.roundCount = roundCount;
                return this;
            }

            /**
             * <p>授权范围模板摘要，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder scopeTemplateDigest(String scopeTemplateDigest) {
                this.scopeTemplateDigest = scopeTemplateDigest;
                return this;
            }

            /**
             * <p>被授权的目标标识。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>a762c545-b02d-49e1-8ec7-5f820703b030</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            public AuthorizationScope build() {
                return new AuthorizationScope(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class BusinessTaskRef extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
        private String id;

        @com.aliyun.core.annotation.NameInMap("PlanRevision")
        private Long planRevision;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private BusinessTaskRef(Builder builder) {
            this.id = builder.id;
            this.planRevision = builder.planRevision;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BusinessTaskRef create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return planRevision
         */
        public Long getPlanRevision() {
            return this.planRevision;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String id; 
            private Long planRevision; 
            private String type; 

            private Builder() {
            } 

            private Builder(BusinessTaskRef model) {
                this.id = model.id;
                this.planRevision = model.planRevision;
                this.type = model.type;
            } 

            /**
             * <p>所引用资源的标识，须与引用类型匹配。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>该业务任务在本次绑定时的计划版本，有持久化版本时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder planRevision(Long planRevision) {
                this.planRevision = planRevision;
                return this;
            }

            /**
             * <p>类型。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>testing_task</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public BusinessTaskRef build() {
                return new BusinessTaskRef(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class ExecutionStrategy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CaseConcurrency")
        @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
        private Long caseConcurrency;

        @com.aliyun.core.annotation.NameInMap("TimeoutSeconds")
        @com.aliyun.core.annotation.Validation(required = true)
        private Double timeoutSeconds;

        private ExecutionStrategy(Builder builder) {
            this.caseConcurrency = builder.caseConcurrency;
            this.timeoutSeconds = builder.timeoutSeconds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExecutionStrategy create() {
            return builder().build();
        }

        /**
         * @return caseConcurrency
         */
        public Long getCaseConcurrency() {
            return this.caseConcurrency;
        }

        /**
         * @return timeoutSeconds
         */
        public Double getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public static final class Builder {
            private Long caseConcurrency; 
            private Double timeoutSeconds; 

            private Builder() {
            } 

            private Builder(ExecutionStrategy model) {
                this.caseConcurrency = model.caseConcurrency;
                this.timeoutSeconds = model.timeoutSeconds;
            } 

            /**
             * <p>并行用例数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder caseConcurrency(Long caseConcurrency) {
                this.caseConcurrency = caseConcurrency;
                return this;
            }

            /**
             * <p>执行超时，单位为秒，可含小数且必须大于零。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder timeoutSeconds(Double timeoutSeconds) {
                this.timeoutSeconds = timeoutSeconds;
                return this;
            }

            public ExecutionStrategy build() {
                return new ExecutionStrategy(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class TargetTaskRef extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BusinessTaskId")
        @com.aliyun.core.annotation.Validation(maxLength = 160, minLength = 1)
        private String businessTaskId;

        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
        private String id;

        @com.aliyun.core.annotation.NameInMap("SessionId")
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private TargetTaskRef(Builder builder) {
            this.businessTaskId = builder.businessTaskId;
            this.id = builder.id;
            this.sessionId = builder.sessionId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetTaskRef create() {
            return builder().build();
        }

        /**
         * @return businessTaskId
         */
        public String getBusinessTaskId() {
            return this.businessTaskId;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String businessTaskId; 
            private String id; 
            private String sessionId; 
            private String type; 

            private Builder() {
            } 

            private Builder(TargetTaskRef model) {
                this.businessTaskId = model.businessTaskId;
                this.id = model.id;
                this.sessionId = model.sessionId;
                this.type = model.type;
            } 

            /**
             * <p>业务任务 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>63921e09-38ec-515f-b50f-7c914f1f10e0</p>
             */
            public Builder businessTaskId(String businessTaskId) {
                this.businessTaskId = businessTaskId;
                return this;
            }

            /**
             * <p>所引用资源的标识，须与引用类型匹配。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>会话 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>类型。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>conversation_task</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public TargetTaskRef build() {
                return new TargetTaskRef(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class PendingInterrupt extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AnswerSchema")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.Map<String, ?> answerSchema;

        @com.aliyun.core.annotation.NameInMap("AuthorizationScope")
        private AuthorizationScope authorizationScope;

        @com.aliyun.core.annotation.NameInMap("BusinessTaskRef")
        private BusinessTaskRef businessTaskRef;

        @com.aliyun.core.annotation.NameInMap("DecisionKind")
        @com.aliyun.core.annotation.Validation(required = true)
        private String decisionKind;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("ExecutionStrategy")
        private ExecutionStrategy executionStrategy;

        @com.aliyun.core.annotation.NameInMap("ExpiresAt")
        private String expiresAt;

        @com.aliyun.core.annotation.NameInMap("InterruptId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String interruptId;

        @com.aliyun.core.annotation.NameInMap("PlanRevision")
        private Long planRevision;

        @com.aliyun.core.annotation.NameInMap("ScopeDigest")
        private String scopeDigest;

        @com.aliyun.core.annotation.NameInMap("ScopeRevision")
        private Long scopeRevision;

        @com.aliyun.core.annotation.NameInMap("TargetTaskRef")
        @com.aliyun.core.annotation.Validation(required = true)
        private TargetTaskRef targetTaskRef;

        private PendingInterrupt(Builder builder) {
            this.answerSchema = builder.answerSchema;
            this.authorizationScope = builder.authorizationScope;
            this.businessTaskRef = builder.businessTaskRef;
            this.decisionKind = builder.decisionKind;
            this.description = builder.description;
            this.executionStrategy = builder.executionStrategy;
            this.expiresAt = builder.expiresAt;
            this.interruptId = builder.interruptId;
            this.planRevision = builder.planRevision;
            this.scopeDigest = builder.scopeDigest;
            this.scopeRevision = builder.scopeRevision;
            this.targetTaskRef = builder.targetTaskRef;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PendingInterrupt create() {
            return builder().build();
        }

        /**
         * @return answerSchema
         */
        public java.util.Map<String, ?> getAnswerSchema() {
            return this.answerSchema;
        }

        /**
         * @return authorizationScope
         */
        public AuthorizationScope getAuthorizationScope() {
            return this.authorizationScope;
        }

        /**
         * @return businessTaskRef
         */
        public BusinessTaskRef getBusinessTaskRef() {
            return this.businessTaskRef;
        }

        /**
         * @return decisionKind
         */
        public String getDecisionKind() {
            return this.decisionKind;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return executionStrategy
         */
        public ExecutionStrategy getExecutionStrategy() {
            return this.executionStrategy;
        }

        /**
         * @return expiresAt
         */
        public String getExpiresAt() {
            return this.expiresAt;
        }

        /**
         * @return interruptId
         */
        public String getInterruptId() {
            return this.interruptId;
        }

        /**
         * @return planRevision
         */
        public Long getPlanRevision() {
            return this.planRevision;
        }

        /**
         * @return scopeDigest
         */
        public String getScopeDigest() {
            return this.scopeDigest;
        }

        /**
         * @return scopeRevision
         */
        public Long getScopeRevision() {
            return this.scopeRevision;
        }

        /**
         * @return targetTaskRef
         */
        public TargetTaskRef getTargetTaskRef() {
            return this.targetTaskRef;
        }

        public static final class Builder {
            private java.util.Map<String, ?> answerSchema; 
            private AuthorizationScope authorizationScope; 
            private BusinessTaskRef businessTaskRef; 
            private String decisionKind; 
            private String description; 
            private ExecutionStrategy executionStrategy; 
            private String expiresAt; 
            private String interruptId; 
            private Long planRevision; 
            private String scopeDigest; 
            private Long scopeRevision; 
            private TargetTaskRef targetTaskRef; 

            private Builder() {
            } 

            private Builder(PendingInterrupt model) {
                this.answerSchema = model.answerSchema;
                this.authorizationScope = model.authorizationScope;
                this.businessTaskRef = model.businessTaskRef;
                this.decisionKind = model.decisionKind;
                this.description = model.description;
                this.executionStrategy = model.executionStrategy;
                this.expiresAt = model.expiresAt;
                this.interruptId = model.interruptId;
                this.planRevision = model.planRevision;
                this.scopeDigest = model.scopeDigest;
                this.scopeRevision = model.scopeRevision;
                this.targetTaskRef = model.targetTaskRef;
            } 

            /**
             * <p>AnswerSchema 为领域提供的 JSON Schema。原样读取自定义属性名和值，用于验证 resolved 时的 Payload。</p>
             * <p>This parameter is required.</p>
             */
            public Builder answerSchema(java.util.Map<String, ?> answerSchema) {
                this.answerSchema = answerSchema;
                return this;
            }

            /**
             * <p>本次执行确认需要核对的授权范围。</p>
             */
            public Builder authorizationScope(AuthorizationScope authorizationScope) {
                this.authorizationScope = authorizationScope;
                return this;
            }

            /**
             * <p>本次待办绑定的业务测试任务。使用 Id 读取 GetTestingTask。</p>
             */
            public Builder businessTaskRef(BusinessTaskRef businessTaskRef) {
                this.businessTaskRef = businessTaskRef;
                return this;
            }

            /**
             * <p>决策类别。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>confirm</p>
             */
            public Builder decisionKind(String decisionKind) {
                this.decisionKind = decisionKind;
                return this;
            }

            /**
             * <p>对该条目内容或用途的说明。</p>
             * 
             * <strong>example:</strong>
             * <p>验证测试环境中的登录功能</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>本次执行确认采用的默认策略。</p>
             */
            public Builder executionStrategy(ExecutionStrategy executionStrategy) {
                this.executionStrategy = executionStrategy;
                return this;
            }

            /**
             * <p>过期时刻，示例使用 ISO 8601 格式。</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-12T00:00:00Z</p>
             */
            public Builder expiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
                return this;
            }

            /**
             * <p>中断 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>13d81395-d3b1-5966-828e-a579284fe723</p>
             */
            public Builder interruptId(String interruptId) {
                this.interruptId = interruptId;
                return this;
            }

            /**
             * <p>本次待办绑定的业务计划版本。可与报告引用的 PlanRevision 匹配。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder planRevision(Long planRevision) {
                this.planRevision = planRevision;
                return this;
            }

            /**
             * <p>范围摘要值。</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder scopeDigest(String scopeDigest) {
                this.scopeDigest = scopeDigest;
                return this;
            }

            /**
             * <p>范围修订版本。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder scopeRevision(Long scopeRevision) {
                this.scopeRevision = scopeRevision;
                return this;
            }

            /**
             * <p>目标任务引用。</p>
             * <p>This parameter is required.</p>
             */
            public Builder targetTaskRef(TargetTaskRef targetTaskRef) {
                this.targetTaskRef = targetTaskRef;
                return this;
            }

            public PendingInterrupt build() {
                return new PendingInterrupt(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class Snapshot extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PendingInterrupt")
        private PendingInterrupt pendingInterrupt;

        private Snapshot(Builder builder) {
            this.pendingInterrupt = builder.pendingInterrupt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Snapshot create() {
            return builder().build();
        }

        /**
         * @return pendingInterrupt
         */
        public PendingInterrupt getPendingInterrupt() {
            return this.pendingInterrupt;
        }

        public static final class Builder {
            private PendingInterrupt pendingInterrupt; 

            private Builder() {
            } 

            private Builder(Snapshot model) {
                this.pendingInterrupt = model.pendingInterrupt;
            } 

            /**
             * <p>待处理中断。</p>
             */
            public Builder pendingInterrupt(PendingInterrupt pendingInterrupt) {
                this.pendingInterrupt = pendingInterrupt;
                return this;
            }

            public Snapshot build() {
                return new Snapshot(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class Value extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("action")
        private String action;

        private Value(Builder builder) {
            this.action = builder.action;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Value create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public String getAction() {
            return this.action;
        }

        public static final class Builder {
            private String action; 

            private Builder() {
            } 

            private Builder(Value model) {
                this.action = model.action;
            } 

            /**
             * <p>获取有界快照的 Action。</p>
             * 
             * <strong>example:</strong>
             * <p>GetSession</p>
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            public Value build() {
                return new Value(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionRunEventStreamResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionRunEventStreamResponseBody</p>
     */
    public static class Event extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("delta")
        private String delta;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("messageId")
        private String messageId;

        @com.aliyun.core.annotation.NameInMap("messages")
        private java.util.List<Messages> messages;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("outcome")
        private Outcome outcome;

        @com.aliyun.core.annotation.NameInMap("protocolVersion")
        private String protocolVersion;

        @com.aliyun.core.annotation.NameInMap("role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("runId")
        private String runId;

        @com.aliyun.core.annotation.NameInMap("snapshot")
        private Snapshot snapshot;

        @com.aliyun.core.annotation.NameInMap("stepName")
        private String stepName;

        @com.aliyun.core.annotation.NameInMap("threadId")
        private String threadId;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        @com.aliyun.core.annotation.NameInMap("value")
        private Value value;

        private Event(Builder builder) {
            this.code = builder.code;
            this.delta = builder.delta;
            this.message = builder.message;
            this.messageId = builder.messageId;
            this.messages = builder.messages;
            this.name = builder.name;
            this.outcome = builder.outcome;
            this.protocolVersion = builder.protocolVersion;
            this.role = builder.role;
            this.runId = builder.runId;
            this.snapshot = builder.snapshot;
            this.stepName = builder.stepName;
            this.threadId = builder.threadId;
            this.type = builder.type;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Event create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return delta
         */
        public String getDelta() {
            return this.delta;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return messageId
         */
        public String getMessageId() {
            return this.messageId;
        }

        /**
         * @return messages
         */
        public java.util.List<Messages> getMessages() {
            return this.messages;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return outcome
         */
        public Outcome getOutcome() {
            return this.outcome;
        }

        /**
         * @return protocolVersion
         */
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return runId
         */
        public String getRunId() {
            return this.runId;
        }

        /**
         * @return snapshot
         */
        public Snapshot getSnapshot() {
            return this.snapshot;
        }

        /**
         * @return stepName
         */
        public String getStepName() {
            return this.stepName;
        }

        /**
         * @return threadId
         */
        public String getThreadId() {
            return this.threadId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public Value getValue() {
            return this.value;
        }

        public static final class Builder {
            private String code; 
            private String delta; 
            private String message; 
            private String messageId; 
            private java.util.List<Messages> messages; 
            private String name; 
            private Outcome outcome; 
            private String protocolVersion; 
            private String role; 
            private String runId; 
            private Snapshot snapshot; 
            private String stepName; 
            private String threadId; 
            private String type; 
            private Value value; 

            private Builder() {
            } 

            private Builder(Event model) {
                this.code = model.code;
                this.delta = model.delta;
                this.message = model.message;
                this.messageId = model.messageId;
                this.messages = model.messages;
                this.name = model.name;
                this.outcome = model.outcome;
                this.protocolVersion = model.protocolVersion;
                this.role = model.role;
                this.runId = model.runId;
                this.snapshot = model.snapshot;
                this.stepName = model.stepName;
                this.threadId = model.threadId;
                this.type = model.type;
                this.value = model.value;
            } 

            /**
             * <p>RUN_ERROR 必填，本轮失败的错误码。</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceNotFound</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>TEXT_MESSAGE_CONTENT 必填。按顺序把本段文本追加到相同 messageId。</p>
             * 
             * <strong>example:</strong>
             * <p>开始执行</p>
             */
            public Builder delta(String delta) {
                this.delta = delta;
                return this;
            }

            /**
             * <p>RUN_ERROR 必填，给调用方展示的错误信息。</p>
             * 
             * <strong>example:</strong>
             * <p>登录用例已完成</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>TEXT_MESSAGE_START、TEXT_MESSAGE_CONTENT、TEXT_MESSAGE_END 必填。不透明字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>7a048d11-7db9-51e0-ae5d-2014369051d6</p>
             */
            public Builder messageId(String messageId) {
                this.messageId = messageId;
                return this;
            }

            /**
             * <p>MESSAGES_SNAPSHOT 必填，按顺序用以下消息替换本地消息。</p>
             */
            public Builder messages(java.util.List<Messages> messages) {
                this.messages = messages;
                return this;
            }

            /**
             * <p>CUSTOM 必填。ats.snapshot_required 要求用指定 RunId 调 GetSession 重建快照后续读。</p>
             * 
             * <strong>example:</strong>
             * <p>ats.snapshot_required</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>RUN_FINISHED 必填，表示本轮已结束。</p>
             */
            public Builder outcome(Outcome outcome) {
                this.outcome = outcome;
                return this;
            }

            /**
             * <p>RUN_STARTED 使用的 AG-UI 协议版本。</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder protocolVersion(String protocolVersion) {
                this.protocolVersion = protocolVersion;
                return this;
            }

            /**
             * <p>TEXT_MESSAGE_START 必填，助手消息为 assistant。</p>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>RUN_STARTED 和 RUN_FINISHED 必填，等于外层 RunId。</p>
             * 
             * <strong>example:</strong>
             * <p>1cf936e7-dad9-5e91-97aa-b50a6c958174</p>
             */
            public Builder runId(String runId) {
                this.runId = runId;
                return this;
            }

            /**
             * <p>STATE_SNAPSHOT 必填。存在待确认事项时读取 PendingInterrupt。</p>
             */
            public Builder snapshot(Snapshot snapshot) {
                this.snapshot = snapshot;
                return this;
            }

            /**
             * <p>STEP_STARTED 和 STEP_FINISHED 必填，标识对应步骤。</p>
             * 
             * <strong>example:</strong>
             * <p>验证登录</p>
             */
            public Builder stepName(String stepName) {
                this.stepName = stepName;
                return this;
            }

            /**
             * <p>RUN_STARTED 和 RUN_FINISHED 必填，等于外层 SessionId。</p>
             * 
             * <strong>example:</strong>
             * <p>7922d0a1-17cc-581e-b11f-b4158aa5602e</p>
             */
            public Builder threadId(String threadId) {
                this.threadId = threadId;
                return this;
            }

            /**
             * <p>AG-UI 事件类型，区分大小写。下列字段按事件类型出现。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>RUN_STARTED</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>CUSTOM 的可选恢复提示。</p>
             */
            public Builder value(Value value) {
                this.value = value;
                return this;
            }

            public Event build() {
                return new Event(this);
            } 

        } 

    }
}
