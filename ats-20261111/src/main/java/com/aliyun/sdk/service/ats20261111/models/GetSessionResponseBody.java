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
 * {@link GetSessionResponseBody} extends {@link TeaModel}
 *
 * <p>GetSessionResponseBody</p>
 */
public class GetSessionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private GetSessionResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSessionResponseBody create() {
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

        private Builder(GetSessionResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.data = data;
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

        public GetSessionResponseBody build() {
            return new GetSessionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class ObjectTypes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ObjectType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String objectType;

        @com.aliyun.core.annotation.NameInMap("SupportsCaseGeneration")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean supportsCaseGeneration;

        @com.aliyun.core.annotation.NameInMap("SupportsConversationTesting")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean supportsConversationTesting;

        @com.aliyun.core.annotation.NameInMap("SupportsStructuredTesting")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean supportsStructuredTesting;

        private ObjectTypes(Builder builder) {
            this.objectType = builder.objectType;
            this.supportsCaseGeneration = builder.supportsCaseGeneration;
            this.supportsConversationTesting = builder.supportsConversationTesting;
            this.supportsStructuredTesting = builder.supportsStructuredTesting;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ObjectTypes create() {
            return builder().build();
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        /**
         * @return supportsCaseGeneration
         */
        public Boolean getSupportsCaseGeneration() {
            return this.supportsCaseGeneration;
        }

        /**
         * @return supportsConversationTesting
         */
        public Boolean getSupportsConversationTesting() {
            return this.supportsConversationTesting;
        }

        /**
         * @return supportsStructuredTesting
         */
        public Boolean getSupportsStructuredTesting() {
            return this.supportsStructuredTesting;
        }

        public static final class Builder {
            private String objectType; 
            private Boolean supportsCaseGeneration; 
            private Boolean supportsConversationTesting; 
            private Boolean supportsStructuredTesting; 

            private Builder() {
            } 

            private Builder(ObjectTypes model) {
                this.objectType = model.objectType;
                this.supportsCaseGeneration = model.supportsCaseGeneration;
                this.supportsConversationTesting = model.supportsConversationTesting;
                this.supportsStructuredTesting = model.supportsStructuredTesting;
            } 

            /**
             * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>web_app</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>是否支持基于该对象生成测试用例。</p>
             * <p>This parameter is required.</p>
             */
            public Builder supportsCaseGeneration(Boolean supportsCaseGeneration) {
                this.supportsCaseGeneration = supportsCaseGeneration;
                return this;
            }

            /**
             * <p>是否支持通过对话发起测试。</p>
             * <p>This parameter is required.</p>
             */
            public Builder supportsConversationTesting(Boolean supportsConversationTesting) {
                this.supportsConversationTesting = supportsConversationTesting;
                return this;
            }

            /**
             * <p>是否支持使用结构化测试任务。</p>
             * <p>This parameter is required.</p>
             */
            public Builder supportsStructuredTesting(Boolean supportsStructuredTesting) {
                this.supportsStructuredTesting = supportsStructuredTesting;
                return this;
            }

            public ObjectTypes build() {
                return new ObjectTypes(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class Capabilities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Actions")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> actions;

        @com.aliyun.core.annotation.NameInMap("ObjectTypes")
        private java.util.List<ObjectTypes> objectTypes;

        @com.aliyun.core.annotation.NameInMap("ProtocolVersion")
        private String protocolVersion;

        @com.aliyun.core.annotation.NameInMap("RuntimeInputVersion")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long runtimeInputVersion;

        @com.aliyun.core.annotation.NameInMap("SupportsEventResume")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean supportsEventResume;

        @com.aliyun.core.annotation.NameInMap("UploadPurposes")
        private java.util.List<String> uploadPurposes;

        private Capabilities(Builder builder) {
            this.actions = builder.actions;
            this.objectTypes = builder.objectTypes;
            this.protocolVersion = builder.protocolVersion;
            this.runtimeInputVersion = builder.runtimeInputVersion;
            this.supportsEventResume = builder.supportsEventResume;
            this.uploadPurposes = builder.uploadPurposes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Capabilities create() {
            return builder().build();
        }

        /**
         * @return actions
         */
        public java.util.List<String> getActions() {
            return this.actions;
        }

        /**
         * @return objectTypes
         */
        public java.util.List<ObjectTypes> getObjectTypes() {
            return this.objectTypes;
        }

        /**
         * @return protocolVersion
         */
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        /**
         * @return runtimeInputVersion
         */
        public Long getRuntimeInputVersion() {
            return this.runtimeInputVersion;
        }

        /**
         * @return supportsEventResume
         */
        public Boolean getSupportsEventResume() {
            return this.supportsEventResume;
        }

        /**
         * @return uploadPurposes
         */
        public java.util.List<String> getUploadPurposes() {
            return this.uploadPurposes;
        }

        public static final class Builder {
            private java.util.List<String> actions; 
            private java.util.List<ObjectTypes> objectTypes; 
            private String protocolVersion; 
            private Long runtimeInputVersion; 
            private Boolean supportsEventResume; 
            private java.util.List<String> uploadPurposes; 

            private Builder() {
            } 

            private Builder(Capabilities model) {
                this.actions = model.actions;
                this.objectTypes = model.objectTypes;
                this.protocolVersion = model.protocolVersion;
                this.runtimeInputVersion = model.runtimeInputVersion;
                this.supportsEventResume = model.supportsEventResume;
                this.uploadPurposes = model.uploadPurposes;
            } 

            /**
             * <p>操作列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder actions(java.util.List<String> actions) {
                this.actions = actions;
                return this;
            }

            /**
             * <p>对象类型列表。</p>
             */
            public Builder objectTypes(java.util.List<ObjectTypes> objectTypes) {
                this.objectTypes = objectTypes;
                return this;
            }

            /**
             * <p>协议版本。</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder protocolVersion(String protocolVersion) {
                this.protocolVersion = protocolVersion;
                return this;
            }

            /**
             * <p>运行时输入版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder runtimeInputVersion(Long runtimeInputVersion) {
                this.runtimeInputVersion = runtimeInputVersion;
                return this;
            }

            /**
             * <p>是否支持事件恢复。</p>
             * <p>This parameter is required.</p>
             */
            public Builder supportsEventResume(Boolean supportsEventResume) {
                this.supportsEventResume = supportsEventResume;
                return this;
            }

            /**
             * <p>上传用途列表。</p>
             */
            public Builder uploadPurposes(java.util.List<String> uploadPurposes) {
                this.uploadPurposes = uploadPurposes;
                return this;
            }

            public Capabilities build() {
                return new Capabilities(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class RuntimeInput extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InputId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String inputId;

        @com.aliyun.core.annotation.NameInMap("Ordinal")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long ordinal;

        @com.aliyun.core.annotation.NameInMap("Reply")
        private String reply;

        @com.aliyun.core.annotation.NameInMap("Status")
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
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("MessageId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String messageId;

        @com.aliyun.core.annotation.NameInMap("Role")
        @com.aliyun.core.annotation.Validation(required = true)
        private String role;

        @com.aliyun.core.annotation.NameInMap("RunId")
        private String runId;

        @com.aliyun.core.annotation.NameInMap("RuntimeInput")
        private RuntimeInput runtimeInput;

        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        private Messages(Builder builder) {
            this.createdAt = builder.createdAt;
            this.messageId = builder.messageId;
            this.role = builder.role;
            this.runId = builder.runId;
            this.runtimeInput = builder.runtimeInput;
            this.text = builder.text;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Messages create() {
            return builder().build();
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return messageId
         */
        public String getMessageId() {
            return this.messageId;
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
         * @return runtimeInput
         */
        public RuntimeInput getRuntimeInput() {
            return this.runtimeInput;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        public static final class Builder {
            private String createdAt; 
            private String messageId; 
            private String role; 
            private String runId; 
            private RuntimeInput runtimeInput; 
            private String text; 

            private Builder() {
            } 

            private Builder(Messages model) {
                this.createdAt = model.createdAt;
                this.messageId = model.messageId;
                this.role = model.role;
                this.runId = model.runId;
                this.runtimeInput = model.runtimeInput;
                this.text = model.text;
            } 

            /**
             * <p>创建时刻，示例使用 ISO 8601 格式。</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-11T00:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>不透明字符串。适用于用户及服务端分配的助手消息标识。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>7a048d11-7db9-51e0-ae5d-2014369051d6</p>
             */
            public Builder messageId(String messageId) {
                this.messageId = messageId;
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

            /**
             * <p>运行 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>1cf936e7-dad9-5e91-97aa-b50a6c958174</p>
             */
            public Builder runId(String runId) {
                this.runId = runId;
                return this;
            }

            /**
             * <p>仅补充输入消息携带，状态变化时按 InputId 更新对应消息。</p>
             */
            public Builder runtimeInput(RuntimeInput runtimeInput) {
                this.runtimeInput = runtimeInput;
                return this;
            }

            /**
             * <p>文本。</p>
             * 
             * <strong>example:</strong>
             * <p>验证登录是否成功</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            public Messages build() {
                return new Messages(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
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
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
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
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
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
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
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
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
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
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class BusinessTaskRefs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
        private String id;

        @com.aliyun.core.annotation.NameInMap("PlanRevision")
        private Long planRevision;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private BusinessTaskRefs(Builder builder) {
            this.id = builder.id;
            this.planRevision = builder.planRevision;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BusinessTaskRefs create() {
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

            private Builder(BusinessTaskRefs model) {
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

            public BusinessTaskRefs build() {
                return new BusinessTaskRefs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class Apis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessConfigKey")
        private String accessConfigKey;

        @com.aliyun.core.annotation.NameInMap("ConfigId")
        private String configId;

        @com.aliyun.core.annotation.NameInMap("DocumentedOnly")
        private Boolean documentedOnly;

        @com.aliyun.core.annotation.NameInMap("Method")
        @com.aliyun.core.annotation.Validation(required = true)
        private String method;

        @com.aliyun.core.annotation.NameInMap("OperationId")
        private String operationId;

        @com.aliyun.core.annotation.NameInMap("Path")
        @com.aliyun.core.annotation.Validation(required = true)
        private String path;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        private String targetId;

        private Apis(Builder builder) {
            this.accessConfigKey = builder.accessConfigKey;
            this.configId = builder.configId;
            this.documentedOnly = builder.documentedOnly;
            this.method = builder.method;
            this.operationId = builder.operationId;
            this.path = builder.path;
            this.targetId = builder.targetId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Apis create() {
            return builder().build();
        }

        /**
         * @return accessConfigKey
         */
        public String getAccessConfigKey() {
            return this.accessConfigKey;
        }

        /**
         * @return configId
         */
        public String getConfigId() {
            return this.configId;
        }

        /**
         * @return documentedOnly
         */
        public Boolean getDocumentedOnly() {
            return this.documentedOnly;
        }

        /**
         * @return method
         */
        public String getMethod() {
            return this.method;
        }

        /**
         * @return operationId
         */
        public String getOperationId() {
            return this.operationId;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        public static final class Builder {
            private String accessConfigKey; 
            private String configId; 
            private Boolean documentedOnly; 
            private String method; 
            private String operationId; 
            private String path; 
            private String targetId; 

            private Builder() {
            } 

            private Builder(Apis model) {
                this.accessConfigKey = model.accessConfigKey;
                this.configId = model.configId;
                this.documentedOnly = model.documentedOnly;
                this.method = model.method;
                this.operationId = model.operationId;
                this.path = model.path;
                this.targetId = model.targetId;
            } 

            /**
             * <p>该接口操作绑定的接入配置键，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>daily</p>
             */
            public Builder accessConfigKey(String accessConfigKey) {
                this.accessConfigKey = accessConfigKey;
                return this;
            }

            /**
             * <p>该接口操作绑定的接入配置 ID，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>de608ced-5ecb-4bd9-94b4-6eb1f7613d10</p>
             */
            public Builder configId(String configId) {
                this.configId = configId;
                return this;
            }

            /**
             * DocumentedOnly.
             */
            public Builder documentedOnly(Boolean documentedOnly) {
                this.documentedOnly = documentedOnly;
                return this;
            }

            /**
             * <p>该接口操作的 HTTP 方法。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>GET</p>
             */
            public Builder method(String method) {
                this.method = method;
                return this;
            }

            /**
             * <p>关联接口操作的标识，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>GetOrder</p>
             */
            public Builder operationId(String operationId) {
                this.operationId = operationId;
                return this;
            }

            /**
             * <p>该接口操作的相对路径，可以包含路径参数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>/orders/{orderId}</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>该接口操作绑定的目标 ID，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>de608ced-5ecb-4b9b-94b4-6eb1f7613d09</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            public Apis build() {
                return new Apis(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class Operations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessConfigKey")
        private String accessConfigKey;

        @com.aliyun.core.annotation.NameInMap("ConfigId")
        private String configId;

        @com.aliyun.core.annotation.NameInMap("DocumentedOnly")
        private Boolean documentedOnly;

        @com.aliyun.core.annotation.NameInMap("Method")
        @com.aliyun.core.annotation.Validation(required = true)
        private String method;

        @com.aliyun.core.annotation.NameInMap("OperationId")
        private String operationId;

        @com.aliyun.core.annotation.NameInMap("Path")
        @com.aliyun.core.annotation.Validation(required = true)
        private String path;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        private String targetId;

        private Operations(Builder builder) {
            this.accessConfigKey = builder.accessConfigKey;
            this.configId = builder.configId;
            this.documentedOnly = builder.documentedOnly;
            this.method = builder.method;
            this.operationId = builder.operationId;
            this.path = builder.path;
            this.targetId = builder.targetId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Operations create() {
            return builder().build();
        }

        /**
         * @return accessConfigKey
         */
        public String getAccessConfigKey() {
            return this.accessConfigKey;
        }

        /**
         * @return configId
         */
        public String getConfigId() {
            return this.configId;
        }

        /**
         * @return documentedOnly
         */
        public Boolean getDocumentedOnly() {
            return this.documentedOnly;
        }

        /**
         * @return method
         */
        public String getMethod() {
            return this.method;
        }

        /**
         * @return operationId
         */
        public String getOperationId() {
            return this.operationId;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        public static final class Builder {
            private String accessConfigKey; 
            private String configId; 
            private Boolean documentedOnly; 
            private String method; 
            private String operationId; 
            private String path; 
            private String targetId; 

            private Builder() {
            } 

            private Builder(Operations model) {
                this.accessConfigKey = model.accessConfigKey;
                this.configId = model.configId;
                this.documentedOnly = model.documentedOnly;
                this.method = model.method;
                this.operationId = model.operationId;
                this.path = model.path;
                this.targetId = model.targetId;
            } 

            /**
             * <p>该接口操作绑定的接入配置键，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>daily</p>
             */
            public Builder accessConfigKey(String accessConfigKey) {
                this.accessConfigKey = accessConfigKey;
                return this;
            }

            /**
             * <p>该接口操作绑定的接入配置 ID，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>de608ced-5ecb-4bd9-94b4-6eb1f7613d10</p>
             */
            public Builder configId(String configId) {
                this.configId = configId;
                return this;
            }

            /**
             * DocumentedOnly.
             */
            public Builder documentedOnly(Boolean documentedOnly) {
                this.documentedOnly = documentedOnly;
                return this;
            }

            /**
             * <p>该接口操作的 HTTP 方法。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>GET</p>
             */
            public Builder method(String method) {
                this.method = method;
                return this;
            }

            /**
             * <p>关联接口操作的标识，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>GetOrder</p>
             */
            public Builder operationId(String operationId) {
                this.operationId = operationId;
                return this;
            }

            /**
             * <p>该接口操作的相对路径，可以包含路径参数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>/orders/{orderId}</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>该接口操作绑定的目标 ID，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>de608ced-5ecb-4b9b-94b4-6eb1f7613d09</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            public Operations build() {
                return new Operations(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class Scenarios extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Constraints")
        private java.util.List<String> constraints;

        @com.aliyun.core.annotation.NameInMap("Expected")
        private String expected;

        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true)
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Operations")
        private java.util.List<Operations> operations;

        @com.aliyun.core.annotation.NameInMap("RequiredAssertions")
        private java.util.List<String> requiredAssertions;

        private Scenarios(Builder builder) {
            this.constraints = builder.constraints;
            this.expected = builder.expected;
            this.id = builder.id;
            this.name = builder.name;
            this.operations = builder.operations;
            this.requiredAssertions = builder.requiredAssertions;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Scenarios create() {
            return builder().build();
        }

        /**
         * @return constraints
         */
        public java.util.List<String> getConstraints() {
            return this.constraints;
        }

        /**
         * @return expected
         */
        public String getExpected() {
            return this.expected;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return operations
         */
        public java.util.List<Operations> getOperations() {
            return this.operations;
        }

        /**
         * @return requiredAssertions
         */
        public java.util.List<String> getRequiredAssertions() {
            return this.requiredAssertions;
        }

        public static final class Builder {
            private java.util.List<String> constraints; 
            private String expected; 
            private String id; 
            private String name; 
            private java.util.List<Operations> operations; 
            private java.util.List<String> requiredAssertions; 

            private Builder() {
            } 

            private Builder(Scenarios model) {
                this.constraints = model.constraints;
                this.expected = model.expected;
                this.id = model.id;
                this.name = model.name;
                this.operations = model.operations;
                this.requiredAssertions = model.requiredAssertions;
            } 

            /**
             * <p>该业务场景的执行约束列表。</p>
             */
            public Builder constraints(java.util.List<String> constraints) {
                this.constraints = constraints;
                return this;
            }

            /**
             * <p>业务场景的预期结果，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>返回指定订单的详情</p>
             */
            public Builder expected(String expected) {
                this.expected = expected;
                return this;
            }

            /**
             * <p>本轮固定的业务场景 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>order-query-by-id</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>本轮固定的业务场景名称。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>查询已存在的订单</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * Operations.
             */
            public Builder operations(java.util.List<Operations> operations) {
                this.operations = operations;
                return this;
            }

            /**
             * <p>该业务场景必须验证的断言列表。</p>
             */
            public Builder requiredAssertions(java.util.List<String> requiredAssertions) {
                this.requiredAssertions = requiredAssertions;
                return this;
            }

            public Scenarios build() {
                return new Scenarios(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class TargetScope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Apis")
        private java.util.List<Apis> apis;

        @com.aliyun.core.annotation.NameInMap("ConfigIds")
        private java.util.List<String> configIds;

        @com.aliyun.core.annotation.NameInMap("Scenarios")
        private java.util.List<Scenarios> scenarios;

        @com.aliyun.core.annotation.NameInMap("TargetIds")
        private java.util.List<String> targetIds;

        private TargetScope(Builder builder) {
            this.apis = builder.apis;
            this.configIds = builder.configIds;
            this.scenarios = builder.scenarios;
            this.targetIds = builder.targetIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetScope create() {
            return builder().build();
        }

        /**
         * @return apis
         */
        public java.util.List<Apis> getApis() {
            return this.apis;
        }

        /**
         * @return configIds
         */
        public java.util.List<String> getConfigIds() {
            return this.configIds;
        }

        /**
         * @return scenarios
         */
        public java.util.List<Scenarios> getScenarios() {
            return this.scenarios;
        }

        /**
         * @return targetIds
         */
        public java.util.List<String> getTargetIds() {
            return this.targetIds;
        }

        public static final class Builder {
            private java.util.List<Apis> apis; 
            private java.util.List<String> configIds; 
            private java.util.List<Scenarios> scenarios; 
            private java.util.List<String> targetIds; 

            private Builder() {
            } 

            private Builder(TargetScope model) {
                this.apis = model.apis;
                this.configIds = model.configIds;
                this.scenarios = model.scenarios;
                this.targetIds = model.targetIds;
            } 

            /**
             * Apis.
             */
            public Builder apis(java.util.List<Apis> apis) {
                this.apis = apis;
                return this;
            }

            /**
             * <p>固定范围引用的接入配置 ID 列表。</p>
             */
            public Builder configIds(java.util.List<String> configIds) {
                this.configIds = configIds;
                return this;
            }

            /**
             * Scenarios.
             */
            public Builder scenarios(java.util.List<Scenarios> scenarios) {
                this.scenarios = scenarios;
                return this;
            }

            /**
             * <p>固定范围引用的目标 ID 列表。</p>
             */
            public Builder targetIds(java.util.List<String> targetIds) {
                this.targetIds = targetIds;
                return this;
            }

            public TargetScope build() {
                return new TargetScope(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class Features extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FeatureId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String featureId;

        @com.aliyun.core.annotation.NameInMap("ModuleId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String moduleId;

        @com.aliyun.core.annotation.NameInMap("ModuleName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String moduleName;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("TargetScope")
        @com.aliyun.core.annotation.Validation(required = true)
        private TargetScope targetScope;

        private Features(Builder builder) {
            this.featureId = builder.featureId;
            this.moduleId = builder.moduleId;
            this.moduleName = builder.moduleName;
            this.name = builder.name;
            this.revision = builder.revision;
            this.targetScope = builder.targetScope;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Features create() {
            return builder().build();
        }

        /**
         * @return featureId
         */
        public String getFeatureId() {
            return this.featureId;
        }

        /**
         * @return moduleId
         */
        public String getModuleId() {
            return this.moduleId;
        }

        /**
         * @return moduleName
         */
        public String getModuleName() {
            return this.moduleName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return targetScope
         */
        public TargetScope getTargetScope() {
            return this.targetScope;
        }

        public static final class Builder {
            private String featureId; 
            private String moduleId; 
            private String moduleName; 
            private String name; 
            private Long revision; 
            private TargetScope targetScope; 

            private Builder() {
            } 

            private Builder(Features model) {
                this.featureId = model.featureId;
                this.moduleId = model.moduleId;
                this.moduleName = model.moduleName;
                this.name = model.name;
                this.revision = model.revision;
                this.targetScope = model.targetScope;
            } 

            /**
             * <p>本轮固定的功能点 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
             */
            public Builder featureId(String featureId) {
                this.featureId = featureId;
                return this;
            }

            /**
             * <p>该功能点所属的模块 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
             */
            public Builder moduleId(String moduleId) {
                this.moduleId = moduleId;
                return this;
            }

            /**
             * <p>本轮受理时记录的模块名称。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>订单查询</p>
             */
            public Builder moduleName(String moduleName) {
                this.moduleName = moduleName;
                return this;
            }

            /**
             * <p>本轮受理时记录的功能点名称。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>按订单号查询</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>本轮受理时固定的功能点修订号。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder targetScope(TargetScope targetScope) {
                this.targetScope = targetScope;
                return this;
            }

            public Features build() {
                return new Features(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class ResolvedScopes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CatalogRevision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long catalogRevision;

        @com.aliyun.core.annotation.NameInMap("Features")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Features> features;

        @com.aliyun.core.annotation.NameInMap("Mode")
        @com.aliyun.core.annotation.Validation(required = true)
        private String mode;

        @com.aliyun.core.annotation.NameInMap("ModuleIds")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> moduleIds;

        @com.aliyun.core.annotation.NameInMap("ObjectId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String objectId;

        @com.aliyun.core.annotation.NameInMap("ObjectType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String objectType;

        private ResolvedScopes(Builder builder) {
            this.catalogRevision = builder.catalogRevision;
            this.features = builder.features;
            this.mode = builder.mode;
            this.moduleIds = builder.moduleIds;
            this.objectId = builder.objectId;
            this.objectType = builder.objectType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResolvedScopes create() {
            return builder().build();
        }

        /**
         * @return catalogRevision
         */
        public Long getCatalogRevision() {
            return this.catalogRevision;
        }

        /**
         * @return features
         */
        public java.util.List<Features> getFeatures() {
            return this.features;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return moduleIds
         */
        public java.util.List<String> getModuleIds() {
            return this.moduleIds;
        }

        /**
         * @return objectId
         */
        public String getObjectId() {
            return this.objectId;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        public static final class Builder {
            private Long catalogRevision; 
            private java.util.List<Features> features; 
            private String mode; 
            private java.util.List<String> moduleIds; 
            private String objectId; 
            private String objectType; 

            private Builder() {
            } 

            private Builder(ResolvedScopes model) {
                this.catalogRevision = model.catalogRevision;
                this.features = model.features;
                this.mode = model.mode;
                this.moduleIds = model.moduleIds;
                this.objectId = model.objectId;
                this.objectType = model.objectType;
            } 

            /**
             * <p>本轮受理时的对象功能目录修订号。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder catalogRevision(Long catalogRevision) {
                this.catalogRevision = catalogRevision;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder features(java.util.List<Features> features) {
                this.features = features;
                return this;
            }

            /**
             * <p>提交轮次时选用的范围模式，取值为 modules 或 features。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>modules</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>固定范围包含的模块 ID 列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder moduleIds(java.util.List<String> moduleIds) {
                this.moduleIds = moduleIds;
                return this;
            }

            /**
             * <p>本轮固定范围所关联的测试对象 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>de608ced-5ecb-48d9-94b4-6eb1f7613d12</p>
             */
            public Builder objectId(String objectId) {
                this.objectId = objectId;
                return this;
            }

            /**
             * <p>本轮固定范围所关联的对象类型。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>service</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            public ResolvedScopes build() {
                return new ResolvedScopes(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class TaskRefs extends TeaModel {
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

        private TaskRefs(Builder builder) {
            this.businessTaskId = builder.businessTaskId;
            this.id = builder.id;
            this.sessionId = builder.sessionId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TaskRefs create() {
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

            private Builder(TaskRefs model) {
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

            public TaskRefs build() {
                return new TaskRefs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class RequestedRun extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BusinessTaskRefs")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<BusinessTaskRefs> businessTaskRefs;

        @com.aliyun.core.annotation.NameInMap("LastSequence")
        @com.aliyun.core.annotation.Validation(required = true)
        private String lastSequence;

        @com.aliyun.core.annotation.NameInMap("Outcome")
        private String outcome;

        @com.aliyun.core.annotation.NameInMap("ResolvedScopes")
        private java.util.List<ResolvedScopes> resolvedScopes;

        @com.aliyun.core.annotation.NameInMap("RunId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String runId;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        @com.aliyun.core.annotation.NameInMap("TaskRefs")
        private java.util.List<TaskRefs> taskRefs;

        private RequestedRun(Builder builder) {
            this.businessTaskRefs = builder.businessTaskRefs;
            this.lastSequence = builder.lastSequence;
            this.outcome = builder.outcome;
            this.resolvedScopes = builder.resolvedScopes;
            this.runId = builder.runId;
            this.status = builder.status;
            this.taskRefs = builder.taskRefs;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RequestedRun create() {
            return builder().build();
        }

        /**
         * @return businessTaskRefs
         */
        public java.util.List<BusinessTaskRefs> getBusinessTaskRefs() {
            return this.businessTaskRefs;
        }

        /**
         * @return lastSequence
         */
        public String getLastSequence() {
            return this.lastSequence;
        }

        /**
         * @return outcome
         */
        public String getOutcome() {
            return this.outcome;
        }

        /**
         * @return resolvedScopes
         */
        public java.util.List<ResolvedScopes> getResolvedScopes() {
            return this.resolvedScopes;
        }

        /**
         * @return runId
         */
        public String getRunId() {
            return this.runId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return taskRefs
         */
        public java.util.List<TaskRefs> getTaskRefs() {
            return this.taskRefs;
        }

        public static final class Builder {
            private java.util.List<BusinessTaskRefs> businessTaskRefs; 
            private String lastSequence; 
            private String outcome; 
            private java.util.List<ResolvedScopes> resolvedScopes; 
            private String runId; 
            private String status; 
            private java.util.List<TaskRefs> taskRefs; 

            private Builder() {
            } 

            private Builder(RequestedRun model) {
                this.businessTaskRefs = model.businessTaskRefs;
                this.lastSequence = model.lastSequence;
                this.outcome = model.outcome;
                this.resolvedScopes = model.resolvedScopes;
                this.runId = model.runId;
                this.status = model.status;
                this.taskRefs = model.taskRefs;
            } 

            /**
             * <p>本轮持久化绑定的业务测试任务。无已验证的绑定时返回空数组。</p>
             * <p>This parameter is required.</p>
             */
            public Builder businessTaskRefs(java.util.List<BusinessTaskRefs> businessTaskRefs) {
                this.businessTaskRefs = businessTaskRefs;
                return this;
            }

            /**
             * <p>同一读视图中指定轮次的水位，替换本地快照后用作续读 AfterSequence。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder lastSequence(String lastSequence) {
                this.lastSequence = lastSequence;
                return this;
            }

            /**
             * <p>终态时提供。</p>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder outcome(String outcome) {
                this.outcome = outcome;
                return this;
            }

            /**
             * <p>此轮受理时固定的目录范围与目标信息。仅提交结构化范围时返回。</p>
             */
            public Builder resolvedScopes(java.util.List<ResolvedScopes> resolvedScopes) {
                this.resolvedScopes = resolvedScopes;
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
             * <p>当前资源或操作的处理状态。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>accepted</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>任务引用列表。</p>
             */
            public Builder taskRefs(java.util.List<TaskRefs> taskRefs) {
                this.taskRefs = taskRefs;
                return this;
            }

            public RequestedRun build() {
                return new RequestedRun(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class Attachments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UploadId")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
        private String uploadId;

        @com.aliyun.core.annotation.NameInMap("Usage")
        @com.aliyun.core.annotation.Validation(required = true)
        private String usage;

        private Attachments(Builder builder) {
            this.uploadId = builder.uploadId;
            this.usage = builder.usage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Attachments create() {
            return builder().build();
        }

        /**
         * @return uploadId
         */
        public String getUploadId() {
            return this.uploadId;
        }

        /**
         * @return usage
         */
        public String getUsage() {
            return this.usage;
        }

        public static final class Builder {
            private String uploadId; 
            private String usage; 

            private Builder() {
            } 

            private Builder(Attachments model) {
                this.uploadId = model.uploadId;
                this.usage = model.usage;
            } 

            /**
             * <p>上传 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
             */
            public Builder uploadId(String uploadId) {
                this.uploadId = uploadId;
                return this;
            }

            /**
             * <p>用量。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>test_input</p>
             */
            public Builder usage(String usage) {
                this.usage = usage;
                return this;
            }

            public Attachments build() {
                return new Attachments(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class KnowledgeRefs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DirectoryPath")
        @com.aliyun.core.annotation.Validation(maxLength = 1024)
        private String directoryPath;

        @com.aliyun.core.annotation.NameInMap("FileId")
        @com.aliyun.core.annotation.Validation(maxLength = 160, minLength = 1)
        private String fileId;

        @com.aliyun.core.annotation.NameInMap("KnowledgeBaseId")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
        private String knowledgeBaseId;

        private KnowledgeRefs(Builder builder) {
            this.directoryPath = builder.directoryPath;
            this.fileId = builder.fileId;
            this.knowledgeBaseId = builder.knowledgeBaseId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static KnowledgeRefs create() {
            return builder().build();
        }

        /**
         * @return directoryPath
         */
        public String getDirectoryPath() {
            return this.directoryPath;
        }

        /**
         * @return fileId
         */
        public String getFileId() {
            return this.fileId;
        }

        /**
         * @return knowledgeBaseId
         */
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public static final class Builder {
            private String directoryPath; 
            private String fileId; 
            private String knowledgeBaseId; 

            private Builder() {
            } 

            private Builder(KnowledgeRefs model) {
                this.directoryPath = model.directoryPath;
                this.fileId = model.fileId;
                this.knowledgeBaseId = model.knowledgeBaseId;
            } 

            /**
             * <p>相对于知识库根目录的路径。</p>
             * 
             * <strong>example:</strong>
             * <p>regression/login</p>
             */
            public Builder directoryPath(String directoryPath) {
                this.directoryPath = directoryPath;
                return this;
            }

            /**
             * <p>文件 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>e558484f-2726-5c7c-8d7f-917dec4c80eb</p>
             */
            public Builder fileId(String fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>知识库 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>bb8ffd40-5fad-5833-872b-13cd89778b3e</p>
             */
            public Builder knowledgeBaseId(String knowledgeBaseId) {
                this.knowledgeBaseId = knowledgeBaseId;
                return this;
            }

            public KnowledgeRefs build() {
                return new KnowledgeRefs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class TestObjectRefs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Digest")
        private String digest;

        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
        private String id;

        @com.aliyun.core.annotation.NameInMap("ObjectType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String objectType;

        @com.aliyun.core.annotation.NameInMap("RefType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String refType;

        @com.aliyun.core.annotation.NameInMap("Revision")
        private Long revision;

        private TestObjectRefs(Builder builder) {
            this.digest = builder.digest;
            this.id = builder.id;
            this.objectType = builder.objectType;
            this.refType = builder.refType;
            this.revision = builder.revision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TestObjectRefs create() {
            return builder().build();
        }

        /**
         * @return digest
         */
        public String getDigest() {
            return this.digest;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        /**
         * @return refType
         */
        public String getRefType() {
            return this.refType;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        public static final class Builder {
            private String digest; 
            private String id; 
            private String objectType; 
            private String refType; 
            private Long revision; 

            private Builder() {
            } 

            private Builder(TestObjectRefs model) {
                this.digest = model.digest;
                this.id = model.id;
                this.objectType = model.objectType;
                this.refType = model.refType;
                this.revision = model.revision;
            } 

            /**
             * <p>引用内容的摘要，用于核对所引用的版本。</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder digest(String digest) {
                this.digest = digest;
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
             * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>web_app</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>测试对象引用类型。current_object 表示当前对象，agent_snapshot 表示指定版本的智能体快照。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>current_object</p>
             */
            public Builder refType(String refType) {
                this.refType = refType;
                return this;
            }

            /**
             * <p>修订版本。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            public TestObjectRefs build() {
                return new TestObjectRefs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class ResourceRefs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Attachments")
        private java.util.List<Attachments> attachments;

        @com.aliyun.core.annotation.NameInMap("KnowledgeRefs")
        private java.util.List<KnowledgeRefs> knowledgeRefs;

        @com.aliyun.core.annotation.NameInMap("TestObjectRefs")
        private java.util.List<TestObjectRefs> testObjectRefs;

        private ResourceRefs(Builder builder) {
            this.attachments = builder.attachments;
            this.knowledgeRefs = builder.knowledgeRefs;
            this.testObjectRefs = builder.testObjectRefs;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResourceRefs create() {
            return builder().build();
        }

        /**
         * @return attachments
         */
        public java.util.List<Attachments> getAttachments() {
            return this.attachments;
        }

        /**
         * @return knowledgeRefs
         */
        public java.util.List<KnowledgeRefs> getKnowledgeRefs() {
            return this.knowledgeRefs;
        }

        /**
         * @return testObjectRefs
         */
        public java.util.List<TestObjectRefs> getTestObjectRefs() {
            return this.testObjectRefs;
        }

        public static final class Builder {
            private java.util.List<Attachments> attachments; 
            private java.util.List<KnowledgeRefs> knowledgeRefs; 
            private java.util.List<TestObjectRefs> testObjectRefs; 

            private Builder() {
            } 

            private Builder(ResourceRefs model) {
                this.attachments = model.attachments;
                this.knowledgeRefs = model.knowledgeRefs;
                this.testObjectRefs = model.testObjectRefs;
            } 

            /**
             * <p>附件列表。</p>
             */
            public Builder attachments(java.util.List<Attachments> attachments) {
                this.attachments = attachments;
                return this;
            }

            /**
             * <p>会话历次运行累计引用的知识文件和目录。</p>
             */
            public Builder knowledgeRefs(java.util.List<KnowledgeRefs> knowledgeRefs) {
                this.knowledgeRefs = knowledgeRefs;
                return this;
            }

            /**
             * <p>测试对象引用列表。</p>
             */
            public Builder testObjectRefs(java.util.List<TestObjectRefs> testObjectRefs) {
                this.testObjectRefs = testObjectRefs;
                return this;
            }

            public ResourceRefs build() {
                return new ResourceRefs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class TasksBusinessTaskRef extends TeaModel {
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

        private TasksBusinessTaskRef(Builder builder) {
            this.businessTaskId = builder.businessTaskId;
            this.id = builder.id;
            this.sessionId = builder.sessionId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TasksBusinessTaskRef create() {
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

            private Builder(TasksBusinessTaskRef model) {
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

            public TasksBusinessTaskRef build() {
                return new TasksBusinessTaskRef(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class TaskRef extends TeaModel {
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

        private TaskRef(Builder builder) {
            this.businessTaskId = builder.businessTaskId;
            this.id = builder.id;
            this.sessionId = builder.sessionId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TaskRef create() {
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

            private Builder(TaskRef model) {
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

            public TaskRef build() {
                return new TaskRef(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class Tasks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BusinessTaskRef")
        private TasksBusinessTaskRef businessTaskRef;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("Stage")
        @com.aliyun.core.annotation.Validation(required = true)
        private String stage;

        @com.aliyun.core.annotation.NameInMap("TaskRef")
        @com.aliyun.core.annotation.Validation(required = true)
        private TaskRef taskRef;

        private Tasks(Builder builder) {
            this.businessTaskRef = builder.businessTaskRef;
            this.name = builder.name;
            this.revision = builder.revision;
            this.stage = builder.stage;
            this.taskRef = builder.taskRef;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tasks create() {
            return builder().build();
        }

        /**
         * @return businessTaskRef
         */
        public TasksBusinessTaskRef getBusinessTaskRef() {
            return this.businessTaskRef;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return stage
         */
        public String getStage() {
            return this.stage;
        }

        /**
         * @return taskRef
         */
        public TaskRef getTaskRef() {
            return this.taskRef;
        }

        public static final class Builder {
            private TasksBusinessTaskRef businessTaskRef; 
            private String name; 
            private Long revision; 
            private String stage; 
            private TaskRef taskRef; 

            private Builder() {
            } 

            private Builder(Tasks model) {
                this.businessTaskRef = model.businessTaskRef;
                this.name = model.name;
                this.revision = model.revision;
                this.stage = model.stage;
                this.taskRef = model.taskRef;
            } 

            /**
             * <p>业务任务引用。</p>
             */
            public Builder businessTaskRef(TasksBusinessTaskRef businessTaskRef) {
                this.businessTaskRef = businessTaskRef;
                return this;
            }

            /**
             * <p>名称。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>登录回归</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>修订版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>处理阶段。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>running</p>
             */
            public Builder stage(String stage) {
                this.stage = stage;
                return this;
            }

            /**
             * <p>任务引用。</p>
             * <p>This parameter is required.</p>
             */
            public Builder taskRef(TaskRef taskRef) {
                this.taskRef = taskRef;
                return this;
            }

            public Tasks build() {
                return new Tasks(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActiveRunId")
        private String activeRunId;

        @com.aliyun.core.annotation.NameInMap("Archived")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean archived;

        @com.aliyun.core.annotation.NameInMap("ArchivedAt")
        private String archivedAt;

        @com.aliyun.core.annotation.NameInMap("Capabilities")
        @com.aliyun.core.annotation.Validation(required = true)
        private Capabilities capabilities;

        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("HasMore")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean hasMore;

        @com.aliyun.core.annotation.NameInMap("LastSequence")
        @com.aliyun.core.annotation.Validation(required = true)
        private String lastSequence;

        @com.aliyun.core.annotation.NameInMap("LatestRunId")
        private String latestRunId;

        @com.aliyun.core.annotation.NameInMap("LifecycleETag")
        @com.aliyun.core.annotation.Validation(required = true)
        private String lifecycleETag;

        @com.aliyun.core.annotation.NameInMap("Messages")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Messages> messages;

        @com.aliyun.core.annotation.NameInMap("ModelTier")
        private String modelTier;

        @com.aliyun.core.annotation.NameInMap("NextToken")
        private String nextToken;

        @com.aliyun.core.annotation.NameInMap("PendingInterrupt")
        private PendingInterrupt pendingInterrupt;

        @com.aliyun.core.annotation.NameInMap("RequestedRun")
        private RequestedRun requestedRun;

        @com.aliyun.core.annotation.NameInMap("ResourceRefs")
        @com.aliyun.core.annotation.Validation(required = true)
        private ResourceRefs resourceRefs;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("SessionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("Tasks")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Tasks> tasks;

        @com.aliyun.core.annotation.NameInMap("ThinkingOption")
        private String thinkingOption;

        @com.aliyun.core.annotation.NameInMap("Title")
        @com.aliyun.core.annotation.Validation(required = true)
        private String title;

        @com.aliyun.core.annotation.NameInMap("UpdatedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String updatedAt;

        private Data(Builder builder) {
            this.activeRunId = builder.activeRunId;
            this.archived = builder.archived;
            this.archivedAt = builder.archivedAt;
            this.capabilities = builder.capabilities;
            this.createdAt = builder.createdAt;
            this.hasMore = builder.hasMore;
            this.lastSequence = builder.lastSequence;
            this.latestRunId = builder.latestRunId;
            this.lifecycleETag = builder.lifecycleETag;
            this.messages = builder.messages;
            this.modelTier = builder.modelTier;
            this.nextToken = builder.nextToken;
            this.pendingInterrupt = builder.pendingInterrupt;
            this.requestedRun = builder.requestedRun;
            this.resourceRefs = builder.resourceRefs;
            this.revision = builder.revision;
            this.sessionId = builder.sessionId;
            this.tasks = builder.tasks;
            this.thinkingOption = builder.thinkingOption;
            this.title = builder.title;
            this.updatedAt = builder.updatedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return activeRunId
         */
        public String getActiveRunId() {
            return this.activeRunId;
        }

        /**
         * @return archived
         */
        public Boolean getArchived() {
            return this.archived;
        }

        /**
         * @return archivedAt
         */
        public String getArchivedAt() {
            return this.archivedAt;
        }

        /**
         * @return capabilities
         */
        public Capabilities getCapabilities() {
            return this.capabilities;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return hasMore
         */
        public Boolean getHasMore() {
            return this.hasMore;
        }

        /**
         * @return lastSequence
         */
        public String getLastSequence() {
            return this.lastSequence;
        }

        /**
         * @return latestRunId
         */
        public String getLatestRunId() {
            return this.latestRunId;
        }

        /**
         * @return lifecycleETag
         */
        public String getLifecycleETag() {
            return this.lifecycleETag;
        }

        /**
         * @return messages
         */
        public java.util.List<Messages> getMessages() {
            return this.messages;
        }

        /**
         * @return modelTier
         */
        public String getModelTier() {
            return this.modelTier;
        }

        /**
         * @return nextToken
         */
        public String getNextToken() {
            return this.nextToken;
        }

        /**
         * @return pendingInterrupt
         */
        public PendingInterrupt getPendingInterrupt() {
            return this.pendingInterrupt;
        }

        /**
         * @return requestedRun
         */
        public RequestedRun getRequestedRun() {
            return this.requestedRun;
        }

        /**
         * @return resourceRefs
         */
        public ResourceRefs getResourceRefs() {
            return this.resourceRefs;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return tasks
         */
        public java.util.List<Tasks> getTasks() {
            return this.tasks;
        }

        /**
         * @return thinkingOption
         */
        public String getThinkingOption() {
            return this.thinkingOption;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public static final class Builder {
            private String activeRunId; 
            private Boolean archived; 
            private String archivedAt; 
            private Capabilities capabilities; 
            private String createdAt; 
            private Boolean hasMore; 
            private String lastSequence; 
            private String latestRunId; 
            private String lifecycleETag; 
            private java.util.List<Messages> messages; 
            private String modelTier; 
            private String nextToken; 
            private PendingInterrupt pendingInterrupt; 
            private RequestedRun requestedRun; 
            private ResourceRefs resourceRefs; 
            private Long revision; 
            private String sessionId; 
            private java.util.List<Tasks> tasks; 
            private String thinkingOption; 
            private String title; 
            private String updatedAt; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.activeRunId = model.activeRunId;
                this.archived = model.archived;
                this.archivedAt = model.archivedAt;
                this.capabilities = model.capabilities;
                this.createdAt = model.createdAt;
                this.hasMore = model.hasMore;
                this.lastSequence = model.lastSequence;
                this.latestRunId = model.latestRunId;
                this.lifecycleETag = model.lifecycleETag;
                this.messages = model.messages;
                this.modelTier = model.modelTier;
                this.nextToken = model.nextToken;
                this.pendingInterrupt = model.pendingInterrupt;
                this.requestedRun = model.requestedRun;
                this.resourceRefs = model.resourceRefs;
                this.revision = model.revision;
                this.sessionId = model.sessionId;
                this.tasks = model.tasks;
                this.thinkingOption = model.thinkingOption;
                this.title = model.title;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>活跃运行 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>bdcda07b-ec15-5ca6-9326-4a5e61cdf194</p>
             */
            public Builder activeRunId(String activeRunId) {
                this.activeRunId = activeRunId;
                return this;
            }

            /**
             * <p>是否归档。</p>
             * <p>This parameter is required.</p>
             */
            public Builder archived(Boolean archived) {
                this.archived = archived;
                return this;
            }

            /**
             * <p>会话归档时间。仅在已归档且有时间记录时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-11T00:00:00Z</p>
             */
            public Builder archivedAt(String archivedAt) {
                this.archivedAt = archivedAt;
                return this;
            }

            /**
             * <p>当前对象或工作空间支持的操作能力。</p>
             * <p>This parameter is required.</p>
             */
            public Builder capabilities(Capabilities capabilities) {
                this.capabilities = capabilities;
                return this;
            }

            /**
             * <p>创建时刻，示例使用 ISO 8601 格式。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-11T00:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>是否还有下一页。为 true 时使用返回的 NextToken 继续查询。</p>
             * <p>This parameter is required.</p>
             */
            public Builder hasMore(Boolean hasMore) {
                this.hasMore = hasMore;
                return this;
            }

            /**
             * <p>当前会话水位。重建指定轮快照后使用 RequestedRun.LastSequence 续流。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder lastSequence(String lastSequence) {
                this.lastSequence = lastSequence;
                return this;
            }

            /**
             * <p>最新运行 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>ae8679b3-1e19-5c9d-8a66-759a44e8e3c7</p>
             */
            public Builder latestRunId(String latestRunId) {
                this.latestRunId = latestRunId;
                return this;
            }

            /**
             * <p>当前生命周期版本标签。归档或删除前原样回传，保留标签内的引号。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;lifecycle-1&quot;</p>
             */
            public Builder lifecycleETag(String lifecycleETag) {
                this.lifecycleETag = lifecycleETag;
                return this;
            }

            /**
             * <p>从旧到新排列的近期消息。空会话返回空数组。</p>
             * <p>This parameter is required.</p>
             */
            public Builder messages(java.util.List<Messages> messages) {
                this.messages = messages;
                return this;
            }

            /**
             * <p>会话的新任务使用的模型档位。无法确定时省略。</p>
             * 
             * <strong>example:</strong>
             * <p>fast</p>
             */
            public Builder modelTier(String modelTier) {
                this.modelTier = modelTier;
                return this;
            }

            /**
             * <p>HasMore 为 true 时返回。在同一会话或相同列表筛选条件下原样续页。</p>
             * 
             * <strong>example:</strong>
             * <p>eyJwYWdlIjoyfQ</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            /**
             * <p>待处理中断。</p>
             */
            public Builder pendingInterrupt(PendingInterrupt pendingInterrupt) {
                this.pendingInterrupt = pendingInterrupt;
                return this;
            }

            /**
             * <p>请求的运行。</p>
             */
            public Builder requestedRun(RequestedRun requestedRun) {
                this.requestedRun = requestedRun;
                return this;
            }

            /**
             * <p>资源引用列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder resourceRefs(ResourceRefs resourceRefs) {
                this.resourceRefs = resourceRefs;
                return this;
            }

            /**
             * <p>修订版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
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
             * <p>任务列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder tasks(java.util.List<Tasks> tasks) {
                this.tasks = tasks;
                return this;
            }

            /**
             * <p>会话的新任务使用的思考选项。无法确定时省略。</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder thinkingOption(String thinkingOption) {
                this.thinkingOption = thinkingOption;
                return this;
            }

            /**
             * <p>标题。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>登录回归</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>更新时刻，示例使用 ISO 8601 格式。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-11T00:00:00Z</p>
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
