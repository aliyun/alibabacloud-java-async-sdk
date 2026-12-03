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
 * {@link GetTestingTaskResponseBody} extends {@link TeaModel}
 *
 * <p>GetTestingTaskResponseBody</p>
 */
public class GetTestingTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private GetTestingTaskResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTestingTaskResponseBody create() {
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

        private Builder(GetTestingTaskResponseBody model) {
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

        public GetTestingTaskResponseBody build() {
            return new GetTestingTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetTestingTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestingTaskResponseBody</p>
     */
    public static class ReadyScope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RoundId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String roundId;

        @com.aliyun.core.annotation.NameInMap("ScopeDigest")
        @com.aliyun.core.annotation.Validation(required = true)
        private String scopeDigest;

        @com.aliyun.core.annotation.NameInMap("ScopeRevision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long scopeRevision;

        private ReadyScope(Builder builder) {
            this.roundId = builder.roundId;
            this.scopeDigest = builder.scopeDigest;
            this.scopeRevision = builder.scopeRevision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReadyScope create() {
            return builder().build();
        }

        /**
         * @return roundId
         */
        public String getRoundId() {
            return this.roundId;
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

        public static final class Builder {
            private String roundId; 
            private String scopeDigest; 
            private Long scopeRevision; 

            private Builder() {
            } 

            private Builder(ReadyScope model) {
                this.roundId = model.roundId;
                this.scopeDigest = model.scopeDigest;
                this.scopeRevision = model.scopeRevision;
            } 

            /**
             * <p>轮 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cc072db3-afe0-5850-9dc4-b56223c28a20</p>
             */
            public Builder roundId(String roundId) {
                this.roundId = roundId;
                return this;
            }

            /**
             * <p>范围摘要值。</p>
             * <p>This parameter is required.</p>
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
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder scopeRevision(Long scopeRevision) {
                this.scopeRevision = scopeRevision;
                return this;
            }

            public ReadyScope build() {
                return new ReadyScope(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTestingTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestingTaskResponseBody</p>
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
    /**
     * 
     * {@link GetTestingTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestingTaskResponseBody</p>
     */
    public static class ReportRefs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Digest")
        @com.aliyun.core.annotation.Validation(required = true)
        private String digest;

        @com.aliyun.core.annotation.NameInMap("IsPrimary")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean isPrimary;

        @com.aliyun.core.annotation.NameInMap("PlanRevision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long planRevision;

        @com.aliyun.core.annotation.NameInMap("ReportId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String reportId;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("TaskRef")
        @com.aliyun.core.annotation.Validation(required = true)
        private TaskRef taskRef;

        private ReportRefs(Builder builder) {
            this.digest = builder.digest;
            this.isPrimary = builder.isPrimary;
            this.planRevision = builder.planRevision;
            this.reportId = builder.reportId;
            this.revision = builder.revision;
            this.taskRef = builder.taskRef;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReportRefs create() {
            return builder().build();
        }

        /**
         * @return digest
         */
        public String getDigest() {
            return this.digest;
        }

        /**
         * @return isPrimary
         */
        public Boolean getIsPrimary() {
            return this.isPrimary;
        }

        /**
         * @return planRevision
         */
        public Long getPlanRevision() {
            return this.planRevision;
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

        public static final class Builder {
            private String digest; 
            private Boolean isPrimary; 
            private Long planRevision; 
            private String reportId; 
            private Long revision; 
            private TaskRef taskRef; 

            private Builder() {
            } 

            private Builder(ReportRefs model) {
                this.digest = model.digest;
                this.isPrimary = model.isPrimary;
                this.planRevision = model.planRevision;
                this.reportId = model.reportId;
                this.revision = model.revision;
                this.taskRef = model.taskRef;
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
             * <p>该报告是否为当前计划的任务级主报告。</p>
             * <p>This parameter is required.</p>
             */
            public Builder isPrimary(Boolean isPrimary) {
                this.isPrimary = isPrimary;
                return this;
            }

            /**
             * <p>报告所属的业务计划版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder planRevision(Long planRevision) {
                this.planRevision = planRevision;
                return this;
            }

            /**
             * <p>报告 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>dd16db5f-5870-5714-ba84-04815d924c4b</p>
             */
            public Builder reportId(String reportId) {
                this.reportId = reportId;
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
             * <p>任务引用。</p>
             * <p>This parameter is required.</p>
             */
            public Builder taskRef(TaskRef taskRef) {
                this.taskRef = taskRef;
                return this;
            }

            public ReportRefs build() {
                return new ReportRefs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTestingTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestingTaskResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CleanupStatus")
        private String cleanupStatus;

        @com.aliyun.core.annotation.NameInMap("ConversationId")
        private String conversationId;

        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("EvaluationStatus")
        private String evaluationStatus;

        @com.aliyun.core.annotation.NameInMap("ExecutionStatus")
        private String executionStatus;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Phase")
        @com.aliyun.core.annotation.Validation(required = true)
        private String phase;

        @com.aliyun.core.annotation.NameInMap("PreparationError")
        private java.util.Map<String, ?> preparationError;

        @com.aliyun.core.annotation.NameInMap("PreparationStatus")
        @com.aliyun.core.annotation.Validation(required = true)
        private String preparationStatus;

        @com.aliyun.core.annotation.NameInMap("ReadyScope")
        private ReadyScope readyScope;

        @com.aliyun.core.annotation.NameInMap("ReportRefs")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<ReportRefs> reportRefs;

        @com.aliyun.core.annotation.NameInMap("RequiredInputs")
        private java.util.List<java.util.Map<String, ?>> requiredInputs;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        private String targetId;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("UpdatedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String updatedAt;

        @com.aliyun.core.annotation.NameInMap("Verdict")
        @com.aliyun.core.annotation.Validation(required = true)
        private String verdict;

        private Data(Builder builder) {
            this.cleanupStatus = builder.cleanupStatus;
            this.conversationId = builder.conversationId;
            this.createdAt = builder.createdAt;
            this.evaluationStatus = builder.evaluationStatus;
            this.executionStatus = builder.executionStatus;
            this.name = builder.name;
            this.phase = builder.phase;
            this.preparationError = builder.preparationError;
            this.preparationStatus = builder.preparationStatus;
            this.readyScope = builder.readyScope;
            this.reportRefs = builder.reportRefs;
            this.requiredInputs = builder.requiredInputs;
            this.revision = builder.revision;
            this.status = builder.status;
            this.targetId = builder.targetId;
            this.taskId = builder.taskId;
            this.updatedAt = builder.updatedAt;
            this.verdict = builder.verdict;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return cleanupStatus
         */
        public String getCleanupStatus() {
            return this.cleanupStatus;
        }

        /**
         * @return conversationId
         */
        public String getConversationId() {
            return this.conversationId;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return evaluationStatus
         */
        public String getEvaluationStatus() {
            return this.evaluationStatus;
        }

        /**
         * @return executionStatus
         */
        public String getExecutionStatus() {
            return this.executionStatus;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return phase
         */
        public String getPhase() {
            return this.phase;
        }

        /**
         * @return preparationError
         */
        public java.util.Map<String, ?> getPreparationError() {
            return this.preparationError;
        }

        /**
         * @return preparationStatus
         */
        public String getPreparationStatus() {
            return this.preparationStatus;
        }

        /**
         * @return readyScope
         */
        public ReadyScope getReadyScope() {
            return this.readyScope;
        }

        /**
         * @return reportRefs
         */
        public java.util.List<ReportRefs> getReportRefs() {
            return this.reportRefs;
        }

        /**
         * @return requiredInputs
         */
        public java.util.List<java.util.Map<String, ?>> getRequiredInputs() {
            return this.requiredInputs;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        /**
         * @return verdict
         */
        public String getVerdict() {
            return this.verdict;
        }

        public static final class Builder {
            private String cleanupStatus; 
            private String conversationId; 
            private String createdAt; 
            private String evaluationStatus; 
            private String executionStatus; 
            private String name; 
            private String phase; 
            private java.util.Map<String, ?> preparationError; 
            private String preparationStatus; 
            private ReadyScope readyScope; 
            private java.util.List<ReportRefs> reportRefs; 
            private java.util.List<java.util.Map<String, ?>> requiredInputs; 
            private Long revision; 
            private String status; 
            private String targetId; 
            private String taskId; 
            private String updatedAt; 
            private String verdict; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.cleanupStatus = model.cleanupStatus;
                this.conversationId = model.conversationId;
                this.createdAt = model.createdAt;
                this.evaluationStatus = model.evaluationStatus;
                this.executionStatus = model.executionStatus;
                this.name = model.name;
                this.phase = model.phase;
                this.preparationError = model.preparationError;
                this.preparationStatus = model.preparationStatus;
                this.readyScope = model.readyScope;
                this.reportRefs = model.reportRefs;
                this.requiredInputs = model.requiredInputs;
                this.revision = model.revision;
                this.status = model.status;
                this.targetId = model.targetId;
                this.taskId = model.taskId;
                this.updatedAt = model.updatedAt;
                this.verdict = model.verdict;
            } 

            /**
             * <p>执行完成后清理阶段的状态。</p>
             * 
             * <strong>example:</strong>
             * <p>PENDING</p>
             */
            public Builder cleanupStatus(String cleanupStatus) {
                this.cleanupStatus = cleanupStatus;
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
             * <p>执行结果评估阶段的状态。</p>
             * 
             * <strong>example:</strong>
             * <p>PENDING</p>
             */
            public Builder evaluationStatus(String evaluationStatus) {
                this.evaluationStatus = evaluationStatus;
                return this;
            }

            /**
             * <p>测试执行阶段的状态。</p>
             * 
             * <strong>example:</strong>
             * <p>RUNNING</p>
             */
            public Builder executionStatus(String executionStatus) {
                this.executionStatus = executionStatus;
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
             * <p>阶段。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>EXECUTE</p>
             */
            public Builder phase(String phase) {
                this.phase = phase;
                return this;
            }

            /**
             * <p>准备错误。</p>
             */
            public Builder preparationError(java.util.Map<String, ?> preparationError) {
                this.preparationError = preparationError;
                return this;
            }

            /**
             * <p>准备状态。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder preparationStatus(String preparationStatus) {
                this.preparationStatus = preparationStatus;
                return this;
            }

            /**
             * <p>就绪范围。</p>
             */
            public Builder readyScope(ReadyScope readyScope) {
                this.readyScope = readyScope;
                return this;
            }

            /**
             * <p>报告引用列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder reportRefs(java.util.List<ReportRefs> reportRefs) {
                this.reportRefs = reportRefs;
                return this;
            }

            /**
             * <p>要求的输入列表。</p>
             */
            public Builder requiredInputs(java.util.List<java.util.Map<String, ?>> requiredInputs) {
                this.requiredInputs = requiredInputs;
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
             * <p>当前资源或操作的处理状态。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>RUNNING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>目标 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>a762c545-b02d-49e1-8ec7-5f820703b030</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            /**
             * <p>任务 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>f627f57a-8eda-5120-aa65-a5548a5e21f1</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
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

            /**
             * <p>判定。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>PASS</p>
             */
            public Builder verdict(String verdict) {
                this.verdict = verdict;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
