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
 * {@link ListImGroupConversationMessagesResponseBody} extends {@link TeaModel}
 *
 * <p>ListImGroupConversationMessagesResponseBody</p>
 */
public class ListImGroupConversationMessagesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("conversationId")
    private String conversationId;

    @com.aliyun.core.annotation.NameInMap("hasMore")
    private Boolean hasMore;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("messages")
    private java.util.List<Messages> messages;

    @com.aliyun.core.annotation.NameInMap("nextCursor")
    private String nextCursor;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListImGroupConversationMessagesResponseBody(Builder builder) {
        this.code = builder.code;
        this.conversationId = builder.conversationId;
        this.hasMore = builder.hasMore;
        this.message = builder.message;
        this.messages = builder.messages;
        this.nextCursor = builder.nextCursor;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListImGroupConversationMessagesResponseBody create() {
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
     * @return conversationId
     */
    public String getConversationId() {
        return this.conversationId;
    }

    /**
     * @return hasMore
     */
    public Boolean getHasMore() {
        return this.hasMore;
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
     * @return nextCursor
     */
    public String getNextCursor() {
        return this.nextCursor;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String code; 
        private String conversationId; 
        private Boolean hasMore; 
        private String message; 
        private java.util.List<Messages> messages; 
        private String nextCursor; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListImGroupConversationMessagesResponseBody model) {
            this.code = model.code;
            this.conversationId = model.conversationId;
            this.hasMore = model.hasMore;
            this.message = model.message;
            this.messages = model.messages;
            this.nextCursor = model.nextCursor;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The business error code returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>ERR.Robject.Chat.ConversationNotFound</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The ID of the Winnexo conversation queried in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder conversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        /**
         * <p>Returned during pagination. A value of true indicates that an older page exists. You can continue to paginate even if the message array on the current page is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * <p>The error message returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Conversation not found</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The visible message history. If no pagination parameters are passed, the complete visible history is returned. If pagination is used, the current page is returned, with entries sorted in chronological order. Even if the visible messages on the current page are empty, older data may still exist. Refer to the hasMore field to determine whether more data exists.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder messages(java.util.List<Messages> messages) {
            this.messages = messages;
            return this;
        }

        /**
         * <p>Returned during pagination. Pass this value as the cursor in the next query to read the older page of the same conversation. This field is empty on the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJ2IjoxLCJzZXEiOjEwMH0</p>
         */
        public Builder nextCursor(String nextCursor) {
            this.nextCursor = nextCursor;
            return this;
        }

        /**
         * <p>The ID of the API request. Used to troubleshoot call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>59D96E2A-9E21-4DF2-839D-20E57B1B4F77</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListImGroupConversationMessagesResponseBody build() {
            return new ListImGroupConversationMessagesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListImGroupConversationMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListImGroupConversationMessagesResponseBody</p>
     */
    public static class ForkSource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("available")
        private Boolean available;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private ForkSource(Builder builder) {
            this.available = builder.available;
            this.id = builder.id;
            this.title = builder.title;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ForkSource create() {
            return builder().build();
        }

        /**
         * @return available
         */
        public Boolean getAvailable() {
            return this.available;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Boolean available; 
            private String id; 
            private String title; 
            private String type; 

            private Builder() {
            } 

            private Builder(ForkSource model) {
                this.available = model.available;
                this.id = model.id;
                this.title = model.title;
                this.type = model.type;
            } 

            /**
             * <p>Specifies whether the source object still exists and is accessible to the current caller.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder available(Boolean available) {
                this.available = available;
                return this;
            }

            /**
             * <p>The ID of the inheritance source object.</p>
             * 
             * <strong>example:</strong>
             * <p>00000000-0000-4000-8000-000000000002</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The title of the inheritance source object. Empty if not recorded.</p>
             * 
             * <strong>example:</strong>
             * <p>Daily Sales Analysis</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The type of the inheritance source, which can be a conversation, task execution, or skill output.</p>
             * 
             * <strong>example:</strong>
             * <p>conversation</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public ForkSource build() {
                return new ForkSource(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListImGroupConversationMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListImGroupConversationMessagesResponseBody</p>
     */
    public static class RoundUsage extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("totalCreditCost")
        private String totalCreditCost;

        @com.aliyun.core.annotation.NameInMap("usedModels")
        private java.util.List<String> usedModels;

        private RoundUsage(Builder builder) {
            this.status = builder.status;
            this.totalCreditCost = builder.totalCreditCost;
            this.usedModels = builder.usedModels;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoundUsage create() {
            return builder().build();
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return totalCreditCost
         */
        public String getTotalCreditCost() {
            return this.totalCreditCost;
        }

        /**
         * @return usedModels
         */
        public java.util.List<String> getUsedModels() {
            return this.usedModels;
        }

        public static final class Builder {
            private String status; 
            private String totalCreditCost; 
            private java.util.List<String> usedModels; 

            private Builder() {
            } 

            private Builder(RoundUsage model) {
                this.status = model.status;
                this.totalCreditCost = model.totalCreditCost;
                this.usedModels = model.usedModels;
            } 

            /**
             * <p>The usage statistics status. A value of pending indicates that statistics are being calculated, ready indicates that statistics are ready, and unavailable indicates that statistics are unavailable.</p>
             * 
             * <strong>example:</strong>
             * <p>ready</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The number of credits consumed in this turn, returned as a decimal string.</p>
             * 
             * <strong>example:</strong>
             * <p>1.20</p>
             */
            public Builder totalCreditCost(String totalCreditCost) {
                this.totalCreditCost = totalCreditCost;
                return this;
            }

            /**
             * <p>The list of model identifiers used in this turn.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;standard&quot;]</p>
             */
            public Builder usedModels(java.util.List<String> usedModels) {
                this.usedModels = usedModels;
                return this;
            }

            public RoundUsage build() {
                return new RoundUsage(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListImGroupConversationMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListImGroupConversationMessagesResponseBody</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("contextCleared")
        private Boolean contextCleared;

        @com.aliyun.core.annotation.NameInMap("diagnosisSegment")
        private String diagnosisSegment;

        @com.aliyun.core.annotation.NameInMap("forkSource")
        private ForkSource forkSource;

        @com.aliyun.core.annotation.NameInMap("fromShare")
        private Boolean fromShare;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("isForkBoundary")
        private Boolean isForkBoundary;

        @com.aliyun.core.annotation.NameInMap("metadata")
        private java.util.Map<String, ?> metadata;

        @com.aliyun.core.annotation.NameInMap("object")
        private String object;

        @com.aliyun.core.annotation.NameInMap("role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("roundUsage")
        private RoundUsage roundUsage;

        @com.aliyun.core.annotation.NameInMap("senderAvatar")
        private String senderAvatar;

        @com.aliyun.core.annotation.NameInMap("senderId")
        private String senderId;

        @com.aliyun.core.annotation.NameInMap("senderName")
        private String senderName;

        @com.aliyun.core.annotation.NameInMap("senderType")
        private String senderType;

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
            this.diagnosisSegment = builder.diagnosisSegment;
            this.forkSource = builder.forkSource;
            this.fromShare = builder.fromShare;
            this.id = builder.id;
            this.isForkBoundary = builder.isForkBoundary;
            this.metadata = builder.metadata;
            this.object = builder.object;
            this.role = builder.role;
            this.roundUsage = builder.roundUsage;
            this.senderAvatar = builder.senderAvatar;
            this.senderId = builder.senderId;
            this.senderName = builder.senderName;
            this.senderType = builder.senderType;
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
         * @return diagnosisSegment
         */
        public String getDiagnosisSegment() {
            return this.diagnosisSegment;
        }

        /**
         * @return forkSource
         */
        public ForkSource getForkSource() {
            return this.forkSource;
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
         * @return isForkBoundary
         */
        public Boolean getIsForkBoundary() {
            return this.isForkBoundary;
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
         * @return roundUsage
         */
        public RoundUsage getRoundUsage() {
            return this.roundUsage;
        }

        /**
         * @return senderAvatar
         */
        public String getSenderAvatar() {
            return this.senderAvatar;
        }

        /**
         * @return senderId
         */
        public String getSenderId() {
            return this.senderId;
        }

        /**
         * @return senderName
         */
        public String getSenderName() {
            return this.senderName;
        }

        /**
         * @return senderType
         */
        public String getSenderType() {
            return this.senderType;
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
            private String diagnosisSegment; 
            private ForkSource forkSource; 
            private Boolean fromShare; 
            private String id; 
            private Boolean isForkBoundary; 
            private java.util.Map<String, ?> metadata; 
            private String object; 
            private String role; 
            private RoundUsage roundUsage; 
            private String senderAvatar; 
            private String senderId; 
            private String senderName; 
            private String senderType; 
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
                this.diagnosisSegment = model.diagnosisSegment;
                this.forkSource = model.forkSource;
                this.fromShare = model.fromShare;
                this.id = model.id;
                this.isForkBoundary = model.isForkBoundary;
                this.metadata = model.metadata;
                this.object = model.object;
                this.role = model.role;
                this.roundUsage = model.roundUsage;
                this.senderAvatar = model.senderAvatar;
                this.senderId = model.senderId;
                this.senderName = model.senderName;
                this.senderType = model.senderType;
                this.shareUserName = model.shareUserName;
                this.status = model.status;
                this.traceId = model.traceId;
                this.updateAt = model.updateAt;
                this.userFeedback = model.userFeedback;
            } 

            /**
             * <p>The original in-site message body. For assistant messages, this may be a JSON string containing the data querying procedure, tool invocation, and final answer.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales query completed</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>Specifies whether the model conversation context was cleared after this message.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder contextCleared(Boolean contextCleared) {
                this.contextCleared = contextCleared;
                return this;
            }

            /**
             * <p>The segment marker for intelligent troubleshooting conversations. A value of carried_context indicates the historical context carried over from the original conversation, and diagnosis indicates the messages generated during this troubleshooting session.</p>
             * 
             * <strong>example:</strong>
             * <p>diagnosis</p>
             */
            public Builder diagnosisSegment(String diagnosisSegment) {
                this.diagnosisSegment = diagnosisSegment;
                return this;
            }

            /**
             * <p>The direct source of the inherited history for the current conversation.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;type&quot;:&quot;conversation&quot;,&quot;id&quot;:&quot;00000000-0000-4000-8000-000000000002&quot;,&quot;title&quot;:&quot;Daily Sales Analysis&quot;,&quot;available&quot;:true}</p>
             */
            public Builder forkSource(ForkSource forkSource) {
                this.forkSource = forkSource;
                return this;
            }

            /**
             * <p>Specifies whether the message is a historical message copied when continuing a shared conversation.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder fromShare(Boolean fromShare) {
                this.fromShare = fromShare;
                return this;
            }

            /**
             * <p>The message ID.</p>
             * 
             * <strong>example:</strong>
             * <p>msg_sales_reply_01</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Specifies whether this message is the last message in the inherited history.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isForkBoundary(Boolean isForkBoundary) {
                this.isForkBoundary = isForkBoundary;
                return this;
            }

            /**
             * <p>The extended information of the message. The segments and context_items fields of user messages can carry references and annotations for history display.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;segments&quot;:[],&quot;context_items&quot;:[]}</p>
             */
            public Builder metadata(java.util.Map<String, ?> metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>The message object type.</p>
             * 
             * <strong>example:</strong>
             * <p>chat.completion</p>
             */
            public Builder object(String object) {
                this.object = object;
                return this;
            }

            /**
             * <p>The role of the message in the conversation.</p>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The usage summary for the corresponding assistant turn.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;status&quot;:&quot;ready&quot;,&quot;totalCreditCost&quot;:&quot;1.20&quot;,&quot;usedModels&quot;:[&quot;standard&quot;]}</p>
             */
            public Builder roundUsage(RoundUsage roundUsage) {
                this.roundUsage = roundUsage;
                return this;
            }

            /**
             * <p>The avatar URL of the message sender. Empty if no avatar is available.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/avatars/sales-assistant.png">https://example.com/avatars/sales-assistant.png</a></p>
             */
            public Builder senderAvatar(String senderAvatar) {
                this.senderAvatar = senderAvatar;
                return this;
            }

            /**
             * <p>The identifier of the message sender.</p>
             * 
             * <strong>example:</strong>
             * <p>sales-assistant</p>
             */
            public Builder senderId(String senderId) {
                this.senderId = senderId;
                return this;
            }

            /**
             * <p>The display name of the message sender.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales Assistant</p>
             */
            public Builder senderName(String senderName) {
                this.senderName = senderName;
                return this;
            }

            /**
             * <p>The sender type. A value of user indicates a user, assistant indicates an assistant, system indicates the system, and unknown indicates an unknown sender.</p>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder senderType(String senderType) {
                this.senderType = senderType;
                return this;
            }

            /**
             * <p>The display name of the user who shared the conversation.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales Analyst</p>
             */
            public Builder shareUserName(String shareUserName) {
                this.shareUserName = shareUserName;
                return this;
            }

            /**
             * <p>The processing status of the message. A value of completed indicates that the message has been processed.</p>
             * 
             * <strong>example:</strong>
             * <p>completed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The trace ID of the message processing pipeline. Empty if not recorded.</p>
             * 
             * <strong>example:</strong>
             * <p>exampleTraceId</p>
             */
            public Builder traceId(String traceId) {
                this.traceId = traceId;
                return this;
            }

            /**
             * <p>The update time of the message. The value is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1795670400</p>
             */
            public Builder updateAt(Long updateAt) {
                this.updateAt = updateAt;
                return this;
            }

            /**
             * <p>The feedback type of the current user on the message. A value of LIKE indicates a thumbs-up, DISLIKE indicates a thumbs-down, and CANCEL indicates canceled feedback.</p>
             * 
             * <strong>example:</strong>
             * <p>LIKE</p>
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
}
