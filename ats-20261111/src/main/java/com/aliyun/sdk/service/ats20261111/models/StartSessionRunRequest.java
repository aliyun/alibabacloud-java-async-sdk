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
 * {@link StartSessionRunRequest} extends {@link RequestModel}
 *
 * <p>StartSessionRunRequest</p>
 */
public class StartSessionRunRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Message")
    private Message message;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Resources")
    private Resources resources;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Resume")
    private Resume resume;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RunId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String runId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private StartSessionRunRequest(Builder builder) {
        super(builder);
        this.message = builder.message;
        this.resources = builder.resources;
        this.resume = builder.resume;
        this.runId = builder.runId;
        this.sessionId = builder.sessionId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StartSessionRunRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return message
     */
    public Message getMessage() {
        return this.message;
    }

    /**
     * @return resources
     */
    public Resources getResources() {
        return this.resources;
    }

    /**
     * @return resume
     */
    public Resume getResume() {
        return this.resume;
    }

    /**
     * @return runId
     */
    public String getRunId() {
        return this.runId;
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

    public static final class Builder extends Request.Builder<StartSessionRunRequest, Builder> {
        private Message message; 
        private Resources resources; 
        private Resume resume; 
        private String runId; 
        private String sessionId; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(StartSessionRunRequest request) {
            super(request);
            this.message = request.message;
            this.resources = request.resources;
            this.resume = request.resume;
            this.runId = request.runId;
            this.sessionId = request.sessionId;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>与 Resume 恰选一项，携带用户本轮的新问题。</p>
         */
        public Builder message(Message message) {
            String messageShrink = shrink(message, "Message", "json");
            this.putBodyParameter("Message", messageShrink);
            this.message = message;
            return this;
        }

        /**
         * <p>本轮使用的工作空间资源引用，可省略。已解析的文档或图片使用 KnowledgeRefs。</p>
         */
        public Builder resources(Resources resources) {
            String resourcesShrink = shrink(resources, "Resources", "json");
            this.putQueryParameter("Resources", resourcesShrink);
            this.resources = resources;
            return this;
        }

        /**
         * <p>与 Message 恰选一项，依据 GetSession 或 STATE_SNAPSHOT 的 PendingInterrupt 回复，使用新的 RunId。</p>
         */
        public Builder resume(Resume resume) {
            String resumeShrink = shrink(resume, "Resume", "json");
            this.putQueryParameter("Resume", resumeShrink);
            this.resume = resume;
            return this;
        }

        /**
         * <p>调用方为一轮生成并保存的 UUID。按该轮查询、取消或重试时复用。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>51c15571-98e4-432f-879a-b9a6dd7af590</p>
         */
        public Builder runId(String runId) {
            this.putQueryParameter("RunId", runId);
            this.runId = runId;
            return this;
        }

        /**
         * <p>CreateSession 返回的 Data.SessionId。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>65b027f1-b896-4ca8-aabb-0c97be3592df</p>
         */
        public Builder sessionId(String sessionId) {
            this.putQueryParameter("SessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>从授权工作空间配置或 ListWorkspaces 取得的 UUID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10508330-906a-4b02-94e8-665fe94085a1</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public StartSessionRunRequest build() {
            return new StartSessionRunRequest(this);
        } 

    } 

    /**
     * 
     * {@link StartSessionRunRequest} extends {@link TeaModel}
     *
     * <p>StartSessionRunRequest</p>
     */
    public static class Message extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MessageId")
        private String messageId;

        @com.aliyun.core.annotation.NameInMap("Text")
        @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
        private String text;

        private Message(Builder builder) {
            this.messageId = builder.messageId;
            this.text = builder.text;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Message create() {
            return builder().build();
        }

        /**
         * @return messageId
         */
        public String getMessageId() {
            return this.messageId;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        public static final class Builder {
            private String messageId; 
            private String text; 

            private Builder() {
            } 

            private Builder(Message model) {
                this.messageId = model.messageId;
                this.text = model.text;
            } 

            /**
             * <p>可选用户消息 UUID。省略时根据 SessionId 和 RunId 稳定派生。原样重试时保留原选择。</p>
             * 
             * <strong>example:</strong>
             * <p>7a048d11-7db9-51e0-ae5d-2014369051d6</p>
             */
            public Builder messageId(String messageId) {
                this.messageId = messageId;
                return this;
            }

            /**
             * <p>用户的非空白问题，长度为 1–200000 个 UTF-16 码元。超长时返回 InvalidText。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>验证登录是否成功</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            public Message build() {
                return new Message(this);
            } 

        } 

    }
    /**
     * 
     * {@link StartSessionRunRequest} extends {@link TeaModel}
     *
     * <p>StartSessionRunRequest</p>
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
     * {@link StartSessionRunRequest} extends {@link TeaModel}
     *
     * <p>StartSessionRunRequest</p>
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
     * {@link StartSessionRunRequest} extends {@link TeaModel}
     *
     * <p>StartSessionRunRequest</p>
     */
    public static class FeatureRevisions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FeatureId")
        private String featureId;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(maximum = 9007199254740991D, minimum = 1)
        private Long revision;

        private FeatureRevisions(Builder builder) {
            this.featureId = builder.featureId;
            this.revision = builder.revision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FeatureRevisions create() {
            return builder().build();
        }

        /**
         * @return featureId
         */
        public String getFeatureId() {
            return this.featureId;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        public static final class Builder {
            private String featureId; 
            private Long revision; 

            private Builder() {
            } 

            private Builder(FeatureRevisions model) {
                this.featureId = model.featureId;
                this.revision = model.revision;
            } 

            /**
             * <p>每个 FeatureRevisions 条目必填。填写要校验修订号的功能点 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
             */
            public Builder featureId(String featureId) {
                this.featureId = featureId;
                return this;
            }

            /**
             * <p>每个 FeatureRevisions 条目必填。填写预期的功能点修订号。</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            public FeatureRevisions build() {
                return new FeatureRevisions(this);
            } 

        } 

    }
    /**
     * 
     * {@link StartSessionRunRequest} extends {@link TeaModel}
     *
     * <p>StartSessionRunRequest</p>
     */
    public static class Selection extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FeatureIds")
        private java.util.List<String> featureIds;

        @com.aliyun.core.annotation.NameInMap("FeatureRevisions")
        private java.util.List<FeatureRevisions> featureRevisions;

        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("ModuleIds")
        private java.util.List<String> moduleIds;

        private Selection(Builder builder) {
            this.featureIds = builder.featureIds;
            this.featureRevisions = builder.featureRevisions;
            this.mode = builder.mode;
            this.moduleIds = builder.moduleIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Selection create() {
            return builder().build();
        }

        /**
         * @return featureIds
         */
        public java.util.List<String> getFeatureIds() {
            return this.featureIds;
        }

        /**
         * @return featureRevisions
         */
        public java.util.List<FeatureRevisions> getFeatureRevisions() {
            return this.featureRevisions;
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

        public static final class Builder {
            private java.util.List<String> featureIds; 
            private java.util.List<FeatureRevisions> featureRevisions; 
            private String mode; 
            private java.util.List<String> moduleIds; 

            private Builder() {
            } 

            private Builder(Selection model) {
                this.featureIds = model.featureIds;
                this.featureRevisions = model.featureRevisions;
                this.mode = model.mode;
                this.moduleIds = model.moduleIds;
            } 

            /**
             * <p>Mode 为 features 时使用。传入所选功能点的 ID 列表。</p>
             */
            public Builder featureIds(java.util.List<String> featureIds) {
                this.featureIds = featureIds;
                return this;
            }

            /**
             * FeatureRevisions.
             */
            public Builder featureRevisions(java.util.List<FeatureRevisions> featureRevisions) {
                this.featureRevisions = featureRevisions;
                return this;
            }

            /**
             * <p>提交 Selection 时必填。modules 按模块选择，features 按功能点选择。</p>
             * 
             * <strong>example:</strong>
             * <p>modules</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>Mode 为 modules 时使用。传入所选模块的 ID 列表。</p>
             */
            public Builder moduleIds(java.util.List<String> moduleIds) {
                this.moduleIds = moduleIds;
                return this;
            }

            public Selection build() {
                return new Selection(this);
            } 

        } 

    }
    /**
     * 
     * {@link StartSessionRunRequest} extends {@link TeaModel}
     *
     * <p>StartSessionRunRequest</p>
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

        @com.aliyun.core.annotation.NameInMap("Selection")
        private Selection selection;

        private TestObjectRefs(Builder builder) {
            this.digest = builder.digest;
            this.id = builder.id;
            this.objectType = builder.objectType;
            this.refType = builder.refType;
            this.revision = builder.revision;
            this.selection = builder.selection;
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

        /**
         * @return selection
         */
        public Selection getSelection() {
            return this.selection;
        }

        public static final class Builder {
            private String digest; 
            private String id; 
            private String objectType; 
            private String refType; 
            private Long revision; 
            private Selection selection; 

            private Builder() {
            } 

            private Builder(TestObjectRefs model) {
                this.digest = model.digest;
                this.id = model.id;
                this.objectType = model.objectType;
                this.refType = model.refType;
                this.revision = model.revision;
                this.selection = model.selection;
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

            /**
             * <p>为当前对象的新消息选择模块（含子模块）或功能，可提交预期功能修订。服务在受理时固定范围，执行仍需授权。</p>
             */
            public Builder selection(Selection selection) {
                this.selection = selection;
                return this;
            }

            public TestObjectRefs build() {
                return new TestObjectRefs(this);
            } 

        } 

    }
    /**
     * 
     * {@link StartSessionRunRequest} extends {@link TeaModel}
     *
     * <p>StartSessionRunRequest</p>
     */
    public static class Resources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Attachments")
        private java.util.List<Attachments> attachments;

        @com.aliyun.core.annotation.NameInMap("KnowledgeRefs")
        private java.util.List<KnowledgeRefs> knowledgeRefs;

        @com.aliyun.core.annotation.NameInMap("TestObjectRefs")
        private java.util.List<TestObjectRefs> testObjectRefs;

        private Resources(Builder builder) {
            this.attachments = builder.attachments;
            this.knowledgeRefs = builder.knowledgeRefs;
            this.testObjectRefs = builder.testObjectRefs;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resources create() {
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

            private Builder(Resources model) {
                this.attachments = model.attachments;
                this.knowledgeRefs = model.knowledgeRefs;
                this.testObjectRefs = model.testObjectRefs;
            } 

            /**
             * <p>引用已完成上传的文件。临时测试输入使用 CHAT_ATTACHMENT 返回的 UploadId 和 Usage=test_input。</p>
             */
            public Builder attachments(java.util.List<Attachments> attachments) {
                this.attachments = attachments;
                return this;
            }

            /**
             * <p>最多 10 项。每项传 KnowledgeBaseId，另从 FileId 或 DirectoryPath 中恰选一项。</p>
             */
            public Builder knowledgeRefs(java.util.List<KnowledgeRefs> knowledgeRefs) {
                this.knowledgeRefs = knowledgeRefs;
                return this;
            }

            /**
             * <p>从测试对象查询取得。current_object 仅引用当前对象。agent_snapshot 使用 ObjectType=agent，并携带对应 Revision 和 Digest。</p>
             */
            public Builder testObjectRefs(java.util.List<TestObjectRefs> testObjectRefs) {
                this.testObjectRefs = testObjectRefs;
                return this;
            }

            public Resources build() {
                return new Resources(this);
            } 

        } 

    }
    /**
     * 
     * {@link StartSessionRunRequest} extends {@link TeaModel}
     *
     * <p>StartSessionRunRequest</p>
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
     * {@link StartSessionRunRequest} extends {@link TeaModel}
     *
     * <p>StartSessionRunRequest</p>
     */
    public static class Resume extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InterruptId")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
        private String interruptId;

        @com.aliyun.core.annotation.NameInMap("Payload")
        private java.util.Map<String, ?> payload;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        @com.aliyun.core.annotation.NameInMap("TargetTaskRef")
        @com.aliyun.core.annotation.Validation(required = true)
        private TargetTaskRef targetTaskRef;

        private Resume(Builder builder) {
            this.interruptId = builder.interruptId;
            this.payload = builder.payload;
            this.status = builder.status;
            this.targetTaskRef = builder.targetTaskRef;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resume create() {
            return builder().build();
        }

        /**
         * @return interruptId
         */
        public String getInterruptId() {
            return this.interruptId;
        }

        /**
         * @return payload
         */
        public java.util.Map<String, ?> getPayload() {
            return this.payload;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return targetTaskRef
         */
        public TargetTaskRef getTargetTaskRef() {
            return this.targetTaskRef;
        }

        public static final class Builder {
            private String interruptId; 
            private java.util.Map<String, ?> payload; 
            private String status; 
            private TargetTaskRef targetTaskRef; 

            private Builder() {
            } 

            private Builder(Resume model) {
                this.interruptId = model.interruptId;
                this.payload = model.payload;
                this.status = model.status;
                this.targetTaskRef = model.targetTaskRef;
            } 

            /**
             * <p>复制当前 PendingInterrupt.InterruptId。</p>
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
             * <p>用户按当前 AnswerSchema 提供的答案。保留任意 JSON 键和值。</p>
             */
            public Builder payload(java.util.Map<String, ?> payload) {
                this.payload = payload;
                return this;
            }

            /**
             * <p>resolved 时须传符合 AnswerSchema 的 Payload。cancelled 时省略 Payload。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>resolved</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>原样复制 PendingInterrupt.TargetTaskRef，包括其 SessionId（若有）。</p>
             * <p>This parameter is required.</p>
             */
            public Builder targetTaskRef(TargetTaskRef targetTaskRef) {
                this.targetTaskRef = targetTaskRef;
                return this;
            }

            public Resume build() {
                return new Resume(this);
            } 

        } 

    }
}
