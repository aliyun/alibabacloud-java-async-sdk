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
 * {@link CreateSessionResponseBody} extends {@link TeaModel}
 *
 * <p>CreateSessionResponseBody</p>
 */
public class CreateSessionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private CreateSessionResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionResponseBody create() {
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

        private Builder(CreateSessionResponseBody model) {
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

        public CreateSessionResponseBody build() {
            return new CreateSessionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateSessionResponseBody} extends {@link TeaModel}
     *
     * <p>CreateSessionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Archived")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean archived;

        @com.aliyun.core.annotation.NameInMap("ArchivedAt")
        private String archivedAt;

        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("LifecycleETag")
        @com.aliyun.core.annotation.Validation(required = true)
        private String lifecycleETag;

        @com.aliyun.core.annotation.NameInMap("ModelTier")
        private String modelTier;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("SessionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("ThinkingOption")
        private String thinkingOption;

        @com.aliyun.core.annotation.NameInMap("Title")
        @com.aliyun.core.annotation.Validation(required = true)
        private String title;

        @com.aliyun.core.annotation.NameInMap("UpdatedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String updatedAt;

        private Data(Builder builder) {
            this.archived = builder.archived;
            this.archivedAt = builder.archivedAt;
            this.createdAt = builder.createdAt;
            this.lifecycleETag = builder.lifecycleETag;
            this.modelTier = builder.modelTier;
            this.revision = builder.revision;
            this.sessionId = builder.sessionId;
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
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return lifecycleETag
         */
        public String getLifecycleETag() {
            return this.lifecycleETag;
        }

        /**
         * @return modelTier
         */
        public String getModelTier() {
            return this.modelTier;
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
            private Boolean archived; 
            private String archivedAt; 
            private String createdAt; 
            private String lifecycleETag; 
            private String modelTier; 
            private Long revision; 
            private String sessionId; 
            private String thinkingOption; 
            private String title; 
            private String updatedAt; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.archived = model.archived;
                this.archivedAt = model.archivedAt;
                this.createdAt = model.createdAt;
                this.lifecycleETag = model.lifecycleETag;
                this.modelTier = model.modelTier;
                this.revision = model.revision;
                this.sessionId = model.sessionId;
                this.thinkingOption = model.thinkingOption;
                this.title = model.title;
                this.updatedAt = model.updatedAt;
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
