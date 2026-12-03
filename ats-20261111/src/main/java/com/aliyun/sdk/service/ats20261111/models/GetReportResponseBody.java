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
 * {@link GetReportResponseBody} extends {@link TeaModel}
 *
 * <p>GetReportResponseBody</p>
 */
public class GetReportResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private GetReportResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetReportResponseBody create() {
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

        private Builder(GetReportResponseBody model) {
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

        public GetReportResponseBody build() {
            return new GetReportResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetReportResponseBody} extends {@link TeaModel}
     *
     * <p>GetReportResponseBody</p>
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
     * {@link GetReportResponseBody} extends {@link TeaModel}
     *
     * <p>GetReportResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Availability")
        @com.aliyun.core.annotation.Validation(required = true)
        private String availability;

        @com.aliyun.core.annotation.NameInMap("Digest")
        @com.aliyun.core.annotation.Validation(required = true)
        private String digest;

        @com.aliyun.core.annotation.NameInMap("Payload")
        private java.util.Map<String, ?> payload;

        @com.aliyun.core.annotation.NameInMap("PublishedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String publishedAt;

        @com.aliyun.core.annotation.NameInMap("ReasonCode")
        private String reasonCode;

        @com.aliyun.core.annotation.NameInMap("ReportId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String reportId;

        @com.aliyun.core.annotation.NameInMap("ReportType")
        private String reportType;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("SchemaVersion")
        private Long schemaVersion;

        @com.aliyun.core.annotation.NameInMap("TaskRef")
        @com.aliyun.core.annotation.Validation(required = true)
        private TaskRef taskRef;

        private Data(Builder builder) {
            this.availability = builder.availability;
            this.digest = builder.digest;
            this.payload = builder.payload;
            this.publishedAt = builder.publishedAt;
            this.reasonCode = builder.reasonCode;
            this.reportId = builder.reportId;
            this.reportType = builder.reportType;
            this.revision = builder.revision;
            this.schemaVersion = builder.schemaVersion;
            this.taskRef = builder.taskRef;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return availability
         */
        public String getAvailability() {
            return this.availability;
        }

        /**
         * @return digest
         */
        public String getDigest() {
            return this.digest;
        }

        /**
         * @return payload
         */
        public java.util.Map<String, ?> getPayload() {
            return this.payload;
        }

        /**
         * @return publishedAt
         */
        public String getPublishedAt() {
            return this.publishedAt;
        }

        /**
         * @return reasonCode
         */
        public String getReasonCode() {
            return this.reasonCode;
        }

        /**
         * @return reportId
         */
        public String getReportId() {
            return this.reportId;
        }

        /**
         * @return reportType
         */
        public String getReportType() {
            return this.reportType;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return schemaVersion
         */
        public Long getSchemaVersion() {
            return this.schemaVersion;
        }

        /**
         * @return taskRef
         */
        public TaskRef getTaskRef() {
            return this.taskRef;
        }

        public static final class Builder {
            private String availability; 
            private String digest; 
            private java.util.Map<String, ?> payload; 
            private String publishedAt; 
            private String reasonCode; 
            private String reportId; 
            private String reportType; 
            private Long revision; 
            private Long schemaVersion; 
            private TaskRef taskRef; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.availability = model.availability;
                this.digest = model.digest;
                this.payload = model.payload;
                this.publishedAt = model.publishedAt;
                this.reasonCode = model.reasonCode;
                this.reportId = model.reportId;
                this.reportType = model.reportType;
                this.revision = model.revision;
                this.schemaVersion = model.schemaVersion;
                this.taskRef = model.taskRef;
            } 

            /**
             * <p>可用性。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>available</p>
             */
            public Builder availability(String availability) {
                this.availability = availability;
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
             * <p>查询报告使用的业务数据，按该操作的请求结构传入。</p>
             */
            public Builder payload(java.util.Map<String, ?> payload) {
                this.payload = payload;
                return this;
            }

            /**
             * <p>发布时刻，示例使用 ISO 8601 格式。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-11T00:00:00Z</p>
             */
            public Builder publishedAt(String publishedAt) {
                this.publishedAt = publishedAt;
                return this;
            }

            /**
             * <p>用于识别不可用或失败原因的代码。</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceNotFound</p>
             */
            public Builder reasonCode(String reasonCode) {
                this.reasonCode = reasonCode;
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
             * <p>报告类型。</p>
             * 
             * <strong>example:</strong>
             * <p>execution</p>
             */
            public Builder reportType(String reportType) {
                this.reportType = reportType;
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
             * <p>结构版本。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder schemaVersion(Long schemaVersion) {
                this.schemaVersion = schemaVersion;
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

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
