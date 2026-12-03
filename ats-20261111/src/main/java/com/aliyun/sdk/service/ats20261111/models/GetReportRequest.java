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
 * {@link GetReportRequest} extends {@link RequestModel}
 *
 * <p>GetReportRequest</p>
 */
public class GetReportRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
    private String reportId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Revision")
    @com.aliyun.core.annotation.Validation(maximum = 9007199254740991D, minimum = 1)
    private Long revision;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskRef")
    @com.aliyun.core.annotation.Validation(required = true)
    private TaskRef taskRef;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private GetReportRequest(Builder builder) {
        super(builder);
        this.reportId = builder.reportId;
        this.revision = builder.revision;
        this.taskRef = builder.taskRef;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetReportRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return reportId
     */
    public String getReportId() {
        return this.reportId;
    }

    /**
     * @return revision
     */
    public Long getRevision() {
        return this.revision;
    }

    /**
     * @return taskRef
     */
    public TaskRef getTaskRef() {
        return this.taskRef;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<GetReportRequest, Builder> {
        private String reportId; 
        private Long revision; 
        private TaskRef taskRef; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(GetReportRequest request) {
            super(request);
            this.reportId = request.reportId;
            this.revision = request.revision;
            this.taskRef = request.taskRef;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>报告 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dd16db5f-5870-5714-ba84-04815d924c4b</p>
         */
        public Builder reportId(String reportId) {
            this.putQueryParameter("ReportId", reportId);
            this.reportId = reportId;
            return this;
        }

        /**
         * <p>修订版本。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder revision(Long revision) {
            this.putQueryParameter("Revision", revision);
            this.revision = revision;
            return this;
        }

        /**
         * <p>任务引用。</p>
         * <p>This parameter is required.</p>
         */
        public Builder taskRef(TaskRef taskRef) {
            String taskRefShrink = shrink(taskRef, "TaskRef", "json");
            this.putQueryParameter("TaskRef", taskRefShrink);
            this.taskRef = taskRef;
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
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public GetReportRequest build() {
            return new GetReportRequest(this);
        } 

    } 

    /**
     * 
     * {@link GetReportRequest} extends {@link TeaModel}
     *
     * <p>GetReportRequest</p>
     */
    public static class TaskRef extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BusinessTaskId")
        private String businessTaskId;

        @com.aliyun.core.annotation.NameInMap("ConversationId")
        private String conversationId;

        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
        private String id;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private TaskRef(Builder builder) {
            this.businessTaskId = builder.businessTaskId;
            this.conversationId = builder.conversationId;
            this.id = builder.id;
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
         * @return conversationId
         */
        public String getConversationId() {
            return this.conversationId;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String businessTaskId; 
            private String conversationId; 
            private String id; 
            private String type; 

            private Builder() {
            } 

            private Builder(TaskRef model) {
                this.businessTaskId = model.businessTaskId;
                this.conversationId = model.conversationId;
                this.id = model.id;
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
             * <p>对话 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>f82b63b0-3703-54e8-9fde-1b967ef09b8e</p>
             */
            public Builder conversationId(String conversationId) {
                this.conversationId = conversationId;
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

            public TaskRef build() {
                return new TaskRef(this);
            } 

        } 

    }
}
