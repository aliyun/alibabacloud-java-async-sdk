// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link GetChatSessionResponseBody} extends {@link TeaModel}
 *
 * <p>GetChatSessionResponseBody</p>
 */
public class GetChatSessionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("messages")
    private java.util.List<Messages> messages;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("session")
    private Session session;

    private GetChatSessionResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.messages = builder.messages;
        this.requestId = builder.requestId;
        this.session = builder.session;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetChatSessionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return messages
     */
    public java.util.List<Messages> getMessages() {
        return this.messages;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return session
     */
    public Session getSession() {
        return this.session;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private java.util.List<Messages> messages; 
        private String requestId; 
        private Session session; 

        private Builder() {
        } 

        private Builder(GetChatSessionResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.messages = model.messages;
            this.requestId = model.requestId;
            this.session = model.session;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The status code description.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The message data detail structure.</p>
         */
        public Builder messages(java.util.List<Messages> messages) {
            this.messages = messages;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The session ID.</p>
         */
        public Builder session(Session session) {
            this.session = session;
            return this;
        }

        public GetChatSessionResponseBody build() {
            return new GetChatSessionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetChatSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetChatSessionResponseBody</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("contextCleared")
        private Boolean contextCleared;

        @com.aliyun.core.annotation.NameInMap("fromShare")
        private Boolean fromShare;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("metadata")
        private java.util.Map<String, ?> metadata;

        @com.aliyun.core.annotation.NameInMap("object")
        private String object;

        @com.aliyun.core.annotation.NameInMap("role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("shareUserName")
        private String shareUserName;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("traceId")
        private String traceId;

        @com.aliyun.core.annotation.NameInMap("updateAt")
        private Long updateAt;

        @com.aliyun.core.annotation.NameInMap("userFeedback")
        private String userFeedback;

        private Messages(Builder builder) {
            this.content = builder.content;
            this.contextCleared = builder.contextCleared;
            this.fromShare = builder.fromShare;
            this.id = builder.id;
            this.metadata = builder.metadata;
            this.object = builder.object;
            this.role = builder.role;
            this.shareUserName = builder.shareUserName;
            this.status = builder.status;
            this.traceId = builder.traceId;
            this.updateAt = builder.updateAt;
            this.userFeedback = builder.userFeedback;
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
         * @return contextCleared
         */
        public Boolean getContextCleared() {
            return this.contextCleared;
        }

        /**
         * @return fromShare
         */
        public Boolean getFromShare() {
            return this.fromShare;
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
        public java.util.Map<String, ?> getMetadata() {
            return this.metadata;
        }

        /**
         * @return object
         */
        public String getObject() {
            return this.object;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return shareUserName
         */
        public String getShareUserName() {
            return this.shareUserName;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return traceId
         */
        public String getTraceId() {
            return this.traceId;
        }

        /**
         * @return updateAt
         */
        public Long getUpdateAt() {
            return this.updateAt;
        }

        /**
         * @return userFeedback
         */
        public String getUserFeedback() {
            return this.userFeedback;
        }

        public static final class Builder {
            private String content; 
            private Boolean contextCleared; 
            private Boolean fromShare; 
            private String id; 
            private java.util.Map<String, ?> metadata; 
            private String object; 
            private String role; 
            private String shareUserName; 
            private String status; 
            private String traceId; 
            private Long updateAt; 
            private String userFeedback; 

            private Builder() {
            } 

            private Builder(Messages model) {
                this.content = model.content;
                this.contextCleared = model.contextCleared;
                this.fromShare = model.fromShare;
                this.id = model.id;
                this.metadata = model.metadata;
                this.object = model.object;
                this.role = model.role;
                this.shareUserName = model.shareUserName;
                this.status = model.status;
                this.traceId = model.traceId;
                this.updateAt = model.updateAt;
                this.userFeedback = model.userFeedback;
            } 

            /**
             * <p>The message content.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample content</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>Indicates whether the large language model (LLM) context is cleared after this message.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder contextCleared(Boolean contextCleared) {
                this.contextCleared = contextCleared;
                return this;
            }

            /**
             * <p>Indicates whether the message is copied from a shared continued chat.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder fromShare(Boolean fromShare) {
                this.fromShare = fromShare;
                return this;
            }

            /**
             * <p>The message ID.</p>
             * 
             * <strong>example:</strong>
             * <p>exampleId</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The message metadata.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;source&quot;:&quot;openapi&quot;}</p>
             */
            public Builder metadata(java.util.Map<String, ?> metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>The type.</p>
             * 
             * <strong>example:</strong>
             * <p>string_value</p>
             */
            public Builder object(String object) {
                this.object = object;
                return this;
            }

            /**
             * <p>The role.</p>
             * 
             * <strong>example:</strong>
             * <p>string_value</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The username of the share source. This parameter has a value only when <code>from_share</code> is set to <code>True</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>string_value</p>
             */
            public Builder shareUserName(String shareUserName) {
                this.shareUserName = shareUserName;
                return this;
            }

            /**
             * <p>The message status.</p>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The trace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>exampleTraceId</p>
             */
            public Builder traceId(String traceId) {
                this.traceId = traceId;
                return this;
            }

            /**
             * <p>The update time.</p>
             * 
             * <strong>example:</strong>
             * <p>20240101</p>
             */
            public Builder updateAt(Long updateAt) {
                this.updateAt = updateAt;
                return this;
            }

            /**
             * <p>The user feedback type. Valid values: LIKE, DISLIKE, and CANCEL.</p>
             * 
             * <strong>example:</strong>
             * <p>string_value</p>
             */
            public Builder userFeedback(String userFeedback) {
                this.userFeedback = userFeedback;
                return this;
            }

            public Messages build() {
                return new Messages(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetChatSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetChatSessionResponseBody</p>
     */
    public static class Session extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("conversationArchiveStatus")
        private String conversationArchiveStatus;

        @com.aliyun.core.annotation.NameInMap("conversationArchivedTime")
        private Long conversationArchivedTime;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private Long createdAt;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("isExpired")
        private Boolean isExpired;

        @com.aliyun.core.annotation.NameInMap("metadata")
        private java.util.Map<String, ?> metadata;

        @com.aliyun.core.annotation.NameInMap("model")
        private String model;

        @com.aliyun.core.annotation.NameInMap("object")
        private String object;

        @com.aliyun.core.annotation.NameInMap("objectId")
        private String objectId;

        @com.aliyun.core.annotation.NameInMap("operatingObjectName")
        private java.util.List<String> operatingObjectName;

        @com.aliyun.core.annotation.NameInMap("title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private Long updatedAt;

        private Session(Builder builder) {
            this.conversationArchiveStatus = builder.conversationArchiveStatus;
            this.conversationArchivedTime = builder.conversationArchivedTime;
            this.createdAt = builder.createdAt;
            this.id = builder.id;
            this.isExpired = builder.isExpired;
            this.metadata = builder.metadata;
            this.model = builder.model;
            this.object = builder.object;
            this.objectId = builder.objectId;
            this.operatingObjectName = builder.operatingObjectName;
            this.title = builder.title;
            this.updatedAt = builder.updatedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Session create() {
            return builder().build();
        }

        /**
         * @return conversationArchiveStatus
         */
        public String getConversationArchiveStatus() {
            return this.conversationArchiveStatus;
        }

        /**
         * @return conversationArchivedTime
         */
        public Long getConversationArchivedTime() {
            return this.conversationArchivedTime;
        }

        /**
         * @return createdAt
         */
        public Long getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return isExpired
         */
        public Boolean getIsExpired() {
            return this.isExpired;
        }

        /**
         * @return metadata
         */
        public java.util.Map<String, ?> getMetadata() {
            return this.metadata;
        }

        /**
         * @return model
         */
        public String getModel() {
            return this.model;
        }

        /**
         * @return object
         */
        public String getObject() {
            return this.object;
        }

        /**
         * @return objectId
         */
        public String getObjectId() {
            return this.objectId;
        }

        /**
         * @return operatingObjectName
         */
        public java.util.List<String> getOperatingObjectName() {
            return this.operatingObjectName;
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
        public Long getUpdatedAt() {
            return this.updatedAt;
        }

        public static final class Builder {
            private String conversationArchiveStatus; 
            private Long conversationArchivedTime; 
            private Long createdAt; 
            private String id; 
            private Boolean isExpired; 
            private java.util.Map<String, ?> metadata; 
            private String model; 
            private String object; 
            private String objectId; 
            private java.util.List<String> operatingObjectName; 
            private String title; 
            private Long updatedAt; 

            private Builder() {
            } 

            private Builder(Session model) {
                this.conversationArchiveStatus = model.conversationArchiveStatus;
                this.conversationArchivedTime = model.conversationArchivedTime;
                this.createdAt = model.createdAt;
                this.id = model.id;
                this.isExpired = model.isExpired;
                this.metadata = model.metadata;
                this.model = model.model;
                this.object = model.object;
                this.objectId = model.objectId;
                this.operatingObjectName = model.operatingObjectName;
                this.title = model.title;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>The conversation archive status. Valid values: ACTIVE, ARCHIVING, and ARCHIVED.</p>
             * 
             * <strong>example:</strong>
             * <p>ACTIVE</p>
             */
            public Builder conversationArchiveStatus(String conversationArchiveStatus) {
                this.conversationArchiveStatus = conversationArchiveStatus;
                return this;
            }

            /**
             * <p>The timestamp when the conversation archiving is completed, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1735689600</p>
             */
            public Builder conversationArchivedTime(Long conversationArchivedTime) {
                this.conversationArchivedTime = conversationArchivedTime;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder createdAt(Long createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The message ID.</p>
             * 
             * <strong>example:</strong>
             * <p>exampleId</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Indicates whether the creation time is more than 30 days ago.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isExpired(Boolean isExpired) {
                this.isExpired = isExpired;
                return this;
            }

            /**
             * <p>The conversation metadata.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;source&quot;:&quot;openapi&quot;}</p>
             */
            public Builder metadata(java.util.Map<String, ?> metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>The abstract model name used for the session (quick/standard/flagship).</p>
             * 
             * <strong>example:</strong>
             * <p>string_value</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The type.</p>
             * 
             * <strong>example:</strong>
             * <p>string_value</p>
             */
            public Builder object(String object) {
                this.object = object;
                return this;
            }

            /**
             * <p>The ID of the associated object.</p>
             * 
             * <strong>example:</strong>
             * <p>2676</p>
             */
            public Builder objectId(String objectId) {
                this.objectId = objectId;
                return this;
            }

            /**
             * <p>The list of digital employee names.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;Customer&quot;]</p>
             */
            public Builder operatingObjectName(java.util.List<String> operatingObjectName) {
                this.operatingObjectName = operatingObjectName;
                return this;
            }

            /**
             * <p>The title.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample title</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The update time.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder updatedAt(Long updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            public Session build() {
                return new Session(this);
            } 

        } 

    }
}
