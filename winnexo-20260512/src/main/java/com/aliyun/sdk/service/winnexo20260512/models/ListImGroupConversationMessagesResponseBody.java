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
         * <p>调用失败时返回的业务错误码。</p>
         * 
         * <strong>example:</strong>
         * <p>ERR.Robject.Chat.ConversationNotFound</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>本次查询的 Winnexo 会话 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder conversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        /**
         * <p>分页时返回。true 表示还有更早一页，即使当前页消息数组为空也可继续翻页。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * <p>调用失败时返回的错误说明。</p>
         * 
         * <strong>example:</strong>
         * <p>对话未找到</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>不传分页参数时返回完整可见历史。分页时返回当前页，页内按时间线正序排列。当页可见消息为空时仍可能有更早的数据，请以 hasMore 为准。</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder messages(java.util.List<Messages> messages) {
            this.messages = messages;
            return this;
        }

        /**
         * <p>分页时返回。将该值作为下一次查询的 cursor，以读取同一会话更早一页。最后一页为空。</p>
         * 
         * <strong>example:</strong>
         * <p>eyJ2IjoxLCJzZXEiOjEwMH0</p>
         */
        public Builder nextCursor(String nextCursor) {
            this.nextCursor = nextCursor;
            return this;
        }

        /**
         * <p>本次 API 请求的标识，用于排查调用问题。</p>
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
             * <p>来源对象是否仍存在且可被当前调用方访问。</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder available(Boolean available) {
                this.available = available;
                return this;
            }

            /**
             * <p>继承来源对象的 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>00000000-0000-4000-8000-000000000002</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>继承来源对象的标题。未记录时为空。</p>
             * 
             * <strong>example:</strong>
             * <p>每日销售分析</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>继承来源类型，可为会话、任务执行或技能输出。</p>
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
             * <p>用量统计状态。pending 表示统计中，ready 表示已就绪，unavailable 表示不可用。</p>
             * 
             * <strong>example:</strong>
             * <p>ready</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>本轮消耗的 Credit 数量，以十进制字符串返回。</p>
             * 
             * <strong>example:</strong>
             * <p>1.20</p>
             */
            public Builder totalCreditCost(String totalCreditCost) {
                this.totalCreditCost = totalCreditCost;
                return this;
            }

            /**
             * <p>本轮使用的模型标识列表。</p>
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
             * <p>站内原始消息正文。助手消息可能是包含问数过程、工具调用和最终回答的 JSON 字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>已完成销售额查询。</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>是否在此消息之后清空过模型会话上下文。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder contextCleared(Boolean contextCleared) {
                this.contextCleared = contextCleared;
                return this;
            }

            /**
             * <p>智能排查会话的分段标记。carried_context 表示从原会话带入的历史上下文，diagnosis 表示本次排查产生的消息。</p>
             * 
             * <strong>example:</strong>
             * <p>diagnosis</p>
             */
            public Builder diagnosisSegment(String diagnosisSegment) {
                this.diagnosisSegment = diagnosisSegment;
                return this;
            }

            /**
             * <p>当前会话继承历史的直接来源。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;type&quot;:&quot;conversation&quot;,&quot;id&quot;:&quot;00000000-0000-4000-8000-000000000002&quot;,&quot;title&quot;:&quot;每日销售分析&quot;,&quot;available&quot;:true}</p>
             */
            public Builder forkSource(ForkSource forkSource) {
                this.forkSource = forkSource;
                return this;
            }

            /**
             * <p>是否为分享续聊时复制的历史消息。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder fromShare(Boolean fromShare) {
                this.fromShare = fromShare;
                return this;
            }

            /**
             * <p>消息 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>msg_sales_reply_01</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>此消息是否为继承历史中的最后一条消息。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isForkBoundary(Boolean isForkBoundary) {
                this.isForkBoundary = isForkBoundary;
                return this;
            }

            /**
             * <p>消息扩展信息。用户消息的 segments 和 context_items 可携带用于历史回显的引用与批注。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;segments&quot;:[],&quot;context_items&quot;:[]}</p>
             */
            public Builder metadata(java.util.Map<String, ?> metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>消息对象类型。</p>
             * 
             * <strong>example:</strong>
             * <p>chat.completion</p>
             */
            public Builder object(String object) {
                this.object = object;
                return this;
            }

            /**
             * <p>消息在会话中的角色。</p>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>对应助手轮次的用量摘要。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;status&quot;:&quot;ready&quot;,&quot;totalCreditCost&quot;:&quot;1.20&quot;,&quot;usedModels&quot;:[&quot;standard&quot;]}</p>
             */
            public Builder roundUsage(RoundUsage roundUsage) {
                this.roundUsage = roundUsage;
                return this;
            }

            /**
             * <p>消息发送者的头像地址。没有头像时为空。</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/avatars/sales-assistant.png">https://example.com/avatars/sales-assistant.png</a></p>
             */
            public Builder senderAvatar(String senderAvatar) {
                this.senderAvatar = senderAvatar;
                return this;
            }

            /**
             * <p>消息发送者的标识。</p>
             * 
             * <strong>example:</strong>
             * <p>sales-assistant</p>
             */
            public Builder senderId(String senderId) {
                this.senderId = senderId;
                return this;
            }

            /**
             * <p>消息发送者的展示名。</p>
             * 
             * <strong>example:</strong>
             * <p>销售助手</p>
             */
            public Builder senderName(String senderName) {
                this.senderName = senderName;
                return this;
            }

            /**
             * <p>发送者类别。user 表示用户，assistant 表示助手，system 表示系统，unknown 表示未知。</p>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder senderType(String senderType) {
                this.senderType = senderType;
                return this;
            }

            /**
             * <p>分享来源用户的展示名。</p>
             * 
             * <strong>example:</strong>
             * <p>销售分析员</p>
             */
            public Builder shareUserName(String shareUserName) {
                this.shareUserName = shareUserName;
                return this;
            }

            /**
             * <p>消息处理状态。completed 表示消息已处理完成。</p>
             * 
             * <strong>example:</strong>
             * <p>completed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>消息处理链路的追踪 ID。未记录时为空。</p>
             * 
             * <strong>example:</strong>
             * <p>exampleTraceId</p>
             */
            public Builder traceId(String traceId) {
                this.traceId = traceId;
                return this;
            }

            /**
             * <p>消息更新时间，使用 Unix 时间戳，单位为秒。</p>
             * 
             * <strong>example:</strong>
             * <p>1795670400</p>
             */
            public Builder updateAt(Long updateAt) {
                this.updateAt = updateAt;
                return this;
            }

            /**
             * <p>当前用户对消息的反馈类型。LIKE 表示点赞，DISLIKE 表示点踩，CANCEL 表示取消反馈。</p>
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
