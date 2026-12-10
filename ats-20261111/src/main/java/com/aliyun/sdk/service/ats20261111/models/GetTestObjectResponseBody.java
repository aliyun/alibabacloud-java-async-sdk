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
 * {@link GetTestObjectResponseBody} extends {@link TeaModel}
 *
 * <p>GetTestObjectResponseBody</p>
 */
public class GetTestObjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private GetTestObjectResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTestObjectResponseBody create() {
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

        private Builder(GetTestObjectResponseBody model) {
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

        public GetTestObjectResponseBody build() {
            return new GetTestObjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetTestObjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectResponseBody</p>
     */
    public static class AccessConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String authType;

        @com.aliyun.core.annotation.NameInMap("ConfigId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String configId;

        @com.aliyun.core.annotation.NameInMap("Environment")
        @com.aliyun.core.annotation.Validation(required = true)
        private String environment;

        @com.aliyun.core.annotation.NameInMap("HasCredentialRefs")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean hasCredentialRefs;

        @com.aliyun.core.annotation.NameInMap("Key")
        @com.aliyun.core.annotation.Validation(required = true)
        private String key;

        @com.aliyun.core.annotation.NameInMap("Method")
        @com.aliyun.core.annotation.Validation(required = true)
        private String method;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String targetId;

        @com.aliyun.core.annotation.NameInMap("TargetName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String targetName;

        @com.aliyun.core.annotation.NameInMap("TargetType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String targetType;

        private AccessConfigs(Builder builder) {
            this.authType = builder.authType;
            this.configId = builder.configId;
            this.environment = builder.environment;
            this.hasCredentialRefs = builder.hasCredentialRefs;
            this.key = builder.key;
            this.method = builder.method;
            this.name = builder.name;
            this.revision = builder.revision;
            this.targetId = builder.targetId;
            this.targetName = builder.targetName;
            this.targetType = builder.targetType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessConfigs create() {
            return builder().build();
        }

        /**
         * @return authType
         */
        public String getAuthType() {
            return this.authType;
        }

        /**
         * @return configId
         */
        public String getConfigId() {
            return this.configId;
        }

        /**
         * @return environment
         */
        public String getEnvironment() {
            return this.environment;
        }

        /**
         * @return hasCredentialRefs
         */
        public Boolean getHasCredentialRefs() {
            return this.hasCredentialRefs;
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return method
         */
        public String getMethod() {
            return this.method;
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
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        /**
         * @return targetName
         */
        public String getTargetName() {
            return this.targetName;
        }

        /**
         * @return targetType
         */
        public String getTargetType() {
            return this.targetType;
        }

        public static final class Builder {
            private String authType; 
            private String configId; 
            private String environment; 
            private Boolean hasCredentialRefs; 
            private String key; 
            private String method; 
            private String name; 
            private Long revision; 
            private String targetId; 
            private String targetName; 
            private String targetType; 

            private Builder() {
            } 

            private Builder(AccessConfigs model) {
                this.authType = model.authType;
                this.configId = model.configId;
                this.environment = model.environment;
                this.hasCredentialRefs = model.hasCredentialRefs;
                this.key = model.key;
                this.method = model.method;
                this.name = model.name;
                this.revision = model.revision;
                this.targetId = model.targetId;
                this.targetName = model.targetName;
                this.targetType = model.targetType;
            } 

            /**
             * <p>认证类型。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>none</p>
             */
            public Builder authType(String authType) {
                this.authType = authType;
                return this;
            }

            /**
             * <p>接入配置 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
             */
            public Builder configId(String configId) {
                this.configId = configId;
                return this;
            }

            /**
             * <p>环境。</p>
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
             * <p>是否配置了凭证引用。此字段仅返回布尔值。</p>
             * <p>This parameter is required.</p>
             */
            public Builder hasCredentialRefs(Boolean hasCredentialRefs) {
                this.hasCredentialRefs = hasCredentialRefs;
                return this;
            }

            /**
             * <p>键。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>staging</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>方式。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>http</p>
             */
            public Builder method(String method) {
                this.method = method;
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
             * <p>该接入配置的修订号。</p>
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
             * <p>接入配置所关联的目标 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            /**
             * <p>接入目标的显示名称。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>订单查询服务</p>
             */
            public Builder targetName(String targetName) {
                this.targetName = targetName;
                return this;
            }

            /**
             * <p>接入目标的类型。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>service</p>
             */
            public Builder targetType(String targetType) {
                this.targetType = targetType;
                return this;
            }

            public AccessConfigs build() {
                return new AccessConfigs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTestObjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectResponseBody</p>
     */
    public static class Capabilities extends TeaModel {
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

        private Capabilities(Builder builder) {
            this.objectType = builder.objectType;
            this.supportsCaseGeneration = builder.supportsCaseGeneration;
            this.supportsConversationTesting = builder.supportsConversationTesting;
            this.supportsStructuredTesting = builder.supportsStructuredTesting;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Capabilities create() {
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

            private Builder(Capabilities model) {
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

            public Capabilities build() {
                return new Capabilities(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTestObjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectResponseBody</p>
     */
    public static class Coverage extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Covered")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long covered;

        @com.aliyun.core.annotation.NameInMap("Total")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long total;

        private Coverage(Builder builder) {
            this.covered = builder.covered;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Coverage create() {
            return builder().build();
        }

        /**
         * @return covered
         */
        public Long getCovered() {
            return this.covered;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        public static final class Builder {
            private Long covered; 
            private Long total; 

            private Builder() {
            } 

            private Builder(Coverage model) {
                this.covered = model.covered;
                this.total = model.total;
            } 

            /**
             * <p>有可见的当前版本用例覆盖的有效功能点数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder covered(Long covered) {
                this.covered = covered;
                return this;
            }

            /**
             * <p>所选目标的有效功能点总数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            public Coverage build() {
                return new Coverage(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTestObjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectResponseBody</p>
     */
    public static class ExecutionTargetRef extends TeaModel {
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
        @com.aliyun.core.annotation.Validation(maximum = 9007199254740991D, minimum = 1)
        private Long revision;

        private ExecutionTargetRef(Builder builder) {
            this.digest = builder.digest;
            this.id = builder.id;
            this.objectType = builder.objectType;
            this.refType = builder.refType;
            this.revision = builder.revision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExecutionTargetRef create() {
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

            private Builder(ExecutionTargetRef model) {
                this.digest = model.digest;
                this.id = model.id;
                this.objectType = model.objectType;
                this.refType = model.refType;
                this.revision = model.revision;
            } 

            /**
             * <p>固定智能体快照的 SHA-256 摘要，须与 Revision 匹配。引用当前对象时省略。</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder digest(String digest) {
                this.digest = digest;
                return this;
            }

            /**
             * <p>目标对象的 ID，可从 ListTestObjects 返回的同一引用中取得。</p>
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
             * <p>agent</p>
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
             * <p>agent_snapshot</p>
             */
            public Builder refType(String refType) {
                this.refType = refType;
                return this;
            }

            /**
             * <p>固定智能体快照的版本号。引用当前对象时省略。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            public ExecutionTargetRef build() {
                return new ExecutionTargetRef(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTestObjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectResponseBody</p>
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
     * {@link GetTestObjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectResponseBody</p>
     */
    public static class LatestTest extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CaseCount")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long caseCount;

        @com.aliyun.core.annotation.NameInMap("ConversationId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conversationId;

        @com.aliyun.core.annotation.NameInMap("ExecutionFailed")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long executionFailed;

        @com.aliyun.core.annotation.NameInMap("ExecutionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String executionId;

        @com.aliyun.core.annotation.NameInMap("Failed")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long failed;

        @com.aliyun.core.annotation.NameInMap("FinishedAt")
        private String finishedAt;

        @com.aliyun.core.annotation.NameInMap("NotEvaluated")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long notEvaluated;

        @com.aliyun.core.annotation.NameInMap("Passed")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long passed;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("Title")
        @com.aliyun.core.annotation.Validation(required = true)
        private String title;

        private LatestTest(Builder builder) {
            this.caseCount = builder.caseCount;
            this.conversationId = builder.conversationId;
            this.executionFailed = builder.executionFailed;
            this.executionId = builder.executionId;
            this.failed = builder.failed;
            this.finishedAt = builder.finishedAt;
            this.notEvaluated = builder.notEvaluated;
            this.passed = builder.passed;
            this.revision = builder.revision;
            this.taskId = builder.taskId;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LatestTest create() {
            return builder().build();
        }

        /**
         * @return caseCount
         */
        public Long getCaseCount() {
            return this.caseCount;
        }

        /**
         * @return conversationId
         */
        public String getConversationId() {
            return this.conversationId;
        }

        /**
         * @return executionFailed
         */
        public Long getExecutionFailed() {
            return this.executionFailed;
        }

        /**
         * @return executionId
         */
        public String getExecutionId() {
            return this.executionId;
        }

        /**
         * @return failed
         */
        public Long getFailed() {
            return this.failed;
        }

        /**
         * @return finishedAt
         */
        public String getFinishedAt() {
            return this.finishedAt;
        }

        /**
         * @return notEvaluated
         */
        public Long getNotEvaluated() {
            return this.notEvaluated;
        }

        /**
         * @return passed
         */
        public Long getPassed() {
            return this.passed;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private Long caseCount; 
            private String conversationId; 
            private Long executionFailed; 
            private String executionId; 
            private Long failed; 
            private String finishedAt; 
            private Long notEvaluated; 
            private Long passed; 
            private Long revision; 
            private String taskId; 
            private String title; 

            private Builder() {
            } 

            private Builder(LatestTest model) {
                this.caseCount = model.caseCount;
                this.conversationId = model.conversationId;
                this.executionFailed = model.executionFailed;
                this.executionId = model.executionId;
                this.failed = model.failed;
                this.finishedAt = model.finishedAt;
                this.notEvaluated = model.notEvaluated;
                this.passed = model.passed;
                this.revision = model.revision;
                this.taskId = model.taskId;
                this.title = model.title;
            } 

            /**
             * <p>报告中的用例总数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder caseCount(Long caseCount) {
                this.caseCount = caseCount;
                return this;
            }

            /**
             * <p>报告所属的会话标识。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
             */
            public Builder conversationId(String conversationId) {
                this.conversationId = conversationId;
                return this;
            }

            /**
             * <p>执行异常的用例数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executionFailed(Long executionFailed) {
                this.executionFailed = executionFailed;
                return this;
            }

            /**
             * <p>生成该报告的执行标识。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>83a60031-6fc3-4e6e-90f1-742ef5231e16</p>
             */
            public Builder executionId(String executionId) {
                this.executionId = executionId;
                return this;
            }

            /**
             * <p>断言失败的用例数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder failed(Long failed) {
                this.failed = failed;
                return this;
            }

            /**
             * <p>报告记录的 UTC 结束时间，有值时返回。</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-11T06:30:00Z</p>
             */
            public Builder finishedAt(String finishedAt) {
                this.finishedAt = finishedAt;
                return this;
            }

            /**
             * <p>未评估的用例数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder notEvaluated(Long notEvaluated) {
                this.notEvaluated = notEvaluated;
                return this;
            }

            /**
             * <p>通过的用例数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder passed(Long passed) {
                this.passed = passed;
                return this;
            }

            /**
             * <p>报告修订号。</p>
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
             * <p>报告所属的会话任务标识。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>5c8715e2-bc3d-46c8-bd08-c5028f32c77e</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>报告标题。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>订单查询接口回归</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public LatestTest build() {
                return new LatestTest(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTestObjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectResponseBody</p>
     */
    public static class TestObjectRef extends TeaModel {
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
        @com.aliyun.core.annotation.Validation(maximum = 9007199254740991D, minimum = 1)
        private Long revision;

        private TestObjectRef(Builder builder) {
            this.digest = builder.digest;
            this.id = builder.id;
            this.objectType = builder.objectType;
            this.refType = builder.refType;
            this.revision = builder.revision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TestObjectRef create() {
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

            private Builder(TestObjectRef model) {
                this.digest = model.digest;
                this.id = model.id;
                this.objectType = model.objectType;
                this.refType = model.refType;
                this.revision = model.revision;
            } 

            /**
             * <p>固定智能体快照的 SHA-256 摘要，须与 Revision 匹配。引用当前对象时省略。</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder digest(String digest) {
                this.digest = digest;
                return this;
            }

            /**
             * <p>目标对象的 ID，可从 ListTestObjects 返回的同一引用中取得。</p>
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
             * <p>agent</p>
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
             * <p>agent_snapshot</p>
             */
            public Builder refType(String refType) {
                this.refType = refType;
                return this;
            }

            /**
             * <p>固定智能体快照的版本号。引用当前对象时省略。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            public TestObjectRef build() {
                return new TestObjectRef(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTestObjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessConfigs")
        private java.util.List<AccessConfigs> accessConfigs;

        @com.aliyun.core.annotation.NameInMap("Capabilities")
        @com.aliyun.core.annotation.Validation(required = true)
        private Capabilities capabilities;

        @com.aliyun.core.annotation.NameInMap("Coverage")
        private Coverage coverage;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Digest")
        @com.aliyun.core.annotation.Validation(required = true)
        private String digest;

        @com.aliyun.core.annotation.NameInMap("ExecutionTargetRef")
        private ExecutionTargetRef executionTargetRef;

        @com.aliyun.core.annotation.NameInMap("FeatureCatalogRevision")
        private Long featureCatalogRevision;

        @com.aliyun.core.annotation.NameInMap("KnowledgeRefs")
        private java.util.List<KnowledgeRefs> knowledgeRefs;

        @com.aliyun.core.annotation.NameInMap("LatestTest")
        private LatestTest latestTest;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private String revision;

        @com.aliyun.core.annotation.NameInMap("TestObjectRef")
        @com.aliyun.core.annotation.Validation(required = true)
        private TestObjectRef testObjectRef;

        private Data(Builder builder) {
            this.accessConfigs = builder.accessConfigs;
            this.capabilities = builder.capabilities;
            this.coverage = builder.coverage;
            this.description = builder.description;
            this.digest = builder.digest;
            this.executionTargetRef = builder.executionTargetRef;
            this.featureCatalogRevision = builder.featureCatalogRevision;
            this.knowledgeRefs = builder.knowledgeRefs;
            this.latestTest = builder.latestTest;
            this.name = builder.name;
            this.revision = builder.revision;
            this.testObjectRef = builder.testObjectRef;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return accessConfigs
         */
        public java.util.List<AccessConfigs> getAccessConfigs() {
            return this.accessConfigs;
        }

        /**
         * @return capabilities
         */
        public Capabilities getCapabilities() {
            return this.capabilities;
        }

        /**
         * @return coverage
         */
        public Coverage getCoverage() {
            return this.coverage;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return digest
         */
        public String getDigest() {
            return this.digest;
        }

        /**
         * @return executionTargetRef
         */
        public ExecutionTargetRef getExecutionTargetRef() {
            return this.executionTargetRef;
        }

        /**
         * @return featureCatalogRevision
         */
        public Long getFeatureCatalogRevision() {
            return this.featureCatalogRevision;
        }

        /**
         * @return knowledgeRefs
         */
        public java.util.List<KnowledgeRefs> getKnowledgeRefs() {
            return this.knowledgeRefs;
        }

        /**
         * @return latestTest
         */
        public LatestTest getLatestTest() {
            return this.latestTest;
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
        public String getRevision() {
            return this.revision;
        }

        /**
         * @return testObjectRef
         */
        public TestObjectRef getTestObjectRef() {
            return this.testObjectRef;
        }

        public static final class Builder {
            private java.util.List<AccessConfigs> accessConfigs; 
            private Capabilities capabilities; 
            private Coverage coverage; 
            private String description; 
            private String digest; 
            private ExecutionTargetRef executionTargetRef; 
            private Long featureCatalogRevision; 
            private java.util.List<KnowledgeRefs> knowledgeRefs; 
            private LatestTest latestTest; 
            private String name; 
            private String revision; 
            private TestObjectRef testObjectRef; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.accessConfigs = model.accessConfigs;
                this.capabilities = model.capabilities;
                this.coverage = model.coverage;
                this.description = model.description;
                this.digest = model.digest;
                this.executionTargetRef = model.executionTargetRef;
                this.featureCatalogRevision = model.featureCatalogRevision;
                this.knowledgeRefs = model.knowledgeRefs;
                this.latestTest = model.latestTest;
                this.name = model.name;
                this.revision = model.revision;
                this.testObjectRef = model.testObjectRef;
            } 

            /**
             * <p>测试对象在不同环境下的接入配置。</p>
             */
            public Builder accessConfigs(java.util.List<AccessConfigs> accessConfigs) {
                this.accessConfigs = accessConfigs;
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
             * <p>所选目标有有效功能点时返回覆盖计数。</p>
             */
            public Builder coverage(Coverage coverage) {
                this.coverage = coverage;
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
             * <p>引用内容的摘要，用于核对所引用的版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder digest(String digest) {
                this.digest = digest;
                return this;
            }

            /**
             * <p>执行测试时使用的目标对象引用。</p>
             */
            public Builder executionTargetRef(ExecutionTargetRef executionTargetRef) {
                this.executionTargetRef = executionTargetRef;
                return this;
            }

            /**
             * <p>对象功能目录的修订号。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder featureCatalogRevision(Long featureCatalogRevision) {
                this.featureCatalogRevision = featureCatalogRevision;
                return this;
            }

            /**
             * <p>关联知识库中的文件或目录引用。</p>
             */
            public Builder knowledgeRefs(java.util.List<KnowledgeRefs> knowledgeRefs) {
                this.knowledgeRefs = knowledgeRefs;
                return this;
            }

            /**
             * <p>所选目标最近一份调用者可见的终态报告。</p>
             */
            public Builder latestTest(LatestTest latestTest) {
                this.latestTest = latestTest;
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
            public Builder revision(String revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>测试对象引用。可从 ListTestObjects 获取。查询当前对象时使用类型和 ID，引用智能体快照时同时提供版本和摘要。</p>
             * <p>This parameter is required.</p>
             */
            public Builder testObjectRef(TestObjectRef testObjectRef) {
                this.testObjectRef = testObjectRef;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
