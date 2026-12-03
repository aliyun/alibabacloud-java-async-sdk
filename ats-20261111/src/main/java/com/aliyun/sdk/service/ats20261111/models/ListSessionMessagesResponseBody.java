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
 * {@link ListSessionMessagesResponseBody} extends {@link TeaModel}
 *
 * <p>ListSessionMessagesResponseBody</p>
 */
public class ListSessionMessagesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private ListSessionMessagesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSessionMessagesResponseBody create() {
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

        private Builder(ListSessionMessagesResponseBody model) {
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

        public ListSessionMessagesResponseBody build() {
            return new ListSessionMessagesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSessionMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListSessionMessagesResponseBody</p>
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
     * {@link ListSessionMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListSessionMessagesResponseBody</p>
     */
    public static class Items extends TeaModel {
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

        private Items(Builder builder) {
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

        public static Items create() {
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

            private Builder(Items model) {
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

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSessionMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListSessionMessagesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HasMore")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean hasMore;

        @com.aliyun.core.annotation.NameInMap("Items")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("MaxResults")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("NextToken")
        private String nextToken;

        private Data(Builder builder) {
            this.hasMore = builder.hasMore;
            this.items = builder.items;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return hasMore
         */
        public Boolean getHasMore() {
            return this.hasMore;
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        /**
         * @return maxResults
         */
        public Integer getMaxResults() {
            return this.maxResults;
        }

        /**
         * @return nextToken
         */
        public String getNextToken() {
            return this.nextToken;
        }

        public static final class Builder {
            private Boolean hasMore; 
            private java.util.List<Items> items; 
            private Integer maxResults; 
            private String nextToken; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.hasMore = model.hasMore;
                this.items = model.items;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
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
             * <p>本页查询返回的记录列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>单页最多返回的记录数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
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

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
