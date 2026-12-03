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
 * {@link SubmitSessionRunInputRequest} extends {@link RequestModel}
 *
 * <p>SubmitSessionRunInputRequest</p>
 */
public class SubmitSessionRunInputRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InputId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
    private String inputId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KnowledgeRefs")
    private java.util.List<KnowledgeRefs> knowledgeRefs;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Message")
    @com.aliyun.core.annotation.Validation(required = true)
    private Message message;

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

    private SubmitSessionRunInputRequest(Builder builder) {
        super(builder);
        this.inputId = builder.inputId;
        this.knowledgeRefs = builder.knowledgeRefs;
        this.message = builder.message;
        this.runId = builder.runId;
        this.sessionId = builder.sessionId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitSessionRunInputRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return inputId
     */
    public String getInputId() {
        return this.inputId;
    }

    /**
     * @return knowledgeRefs
     */
    public java.util.List<KnowledgeRefs> getKnowledgeRefs() {
        return this.knowledgeRefs;
    }

    /**
     * @return message
     */
    public Message getMessage() {
        return this.message;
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

    public static final class Builder extends Request.Builder<SubmitSessionRunInputRequest, Builder> {
        private String inputId; 
        private java.util.List<KnowledgeRefs> knowledgeRefs; 
        private Message message; 
        private String runId; 
        private String sessionId; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(SubmitSessionRunInputRequest request) {
            super(request);
            this.inputId = request.inputId;
            this.knowledgeRefs = request.knowledgeRefs;
            this.message = request.message;
            this.runId = request.runId;
            this.sessionId = request.sessionId;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>每条新补充使用新的不透明字符串，1–160 字符，首尾无空白。同一次补充重试时沿用原值，支持 msg-UUID。含 U+0000–U+001F、U+007F 控制字符或会触发脱敏的凭证内容时返回 InvalidParameter。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-9f151528-79cc-48d6-9ea3-004fb2437235</p>
         */
        public Builder inputId(String inputId) {
            this.putQueryParameter("InputId", inputId);
            this.inputId = inputId;
            return this;
        }

        /**
         * <p>最多 10 项。每项传 KnowledgeBaseId，另从 FileId 或 DirectoryPath 中恰选一项。</p>
         */
        public Builder knowledgeRefs(java.util.List<KnowledgeRefs> knowledgeRefs) {
            String knowledgeRefsShrink = shrink(knowledgeRefs, "KnowledgeRefs", "json");
            this.putQueryParameter("KnowledgeRefs", knowledgeRefsShrink);
            this.knowledgeRefs = knowledgeRefs;
            return this;
        }

        /**
         * <p>本次补充消息，只传用户输入的 Text。</p>
         * <p>This parameter is required.</p>
         */
        public Builder message(Message message) {
            String messageShrink = shrink(message, "Message", "json");
            this.putQueryParameter("Message", messageShrink);
            this.message = message;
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
        public SubmitSessionRunInputRequest build() {
            return new SubmitSessionRunInputRequest(this);
        } 

    } 

    /**
     * 
     * {@link SubmitSessionRunInputRequest} extends {@link TeaModel}
     *
     * <p>SubmitSessionRunInputRequest</p>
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
     * {@link SubmitSessionRunInputRequest} extends {@link TeaModel}
     *
     * <p>SubmitSessionRunInputRequest</p>
     */
    public static class Message extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Text")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 200000, minLength = 1)
        private String text;

        private Message(Builder builder) {
            this.text = builder.text;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Message create() {
            return builder().build();
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        public static final class Builder {
            private String text; 

            private Builder() {
            } 

            private Builder(Message model) {
                this.text = model.text;
            } 

            /**
             * <p>用户的非空白补充内容，最多 200000 个字符，并受当前部署输入上限约束。</p>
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
}
