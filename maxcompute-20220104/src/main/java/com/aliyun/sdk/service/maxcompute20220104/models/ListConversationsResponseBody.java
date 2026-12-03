// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListConversationsResponseBody} extends {@link TeaModel}
 *
 * <p>ListConversationsResponseBody</p>
 */
public class ListConversationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListConversationsResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListConversationsResponseBody create() {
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
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListConversationsResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The session list and pagination information.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This field is not returned if the call is successful. If the call fails, a specific error code is returned to help identify the cause of the error.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParameter</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message. This field is not returned if the call is successful. If the call fails, a human-readable error description is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The business status code. This field is not returned if the call is successful. If the call fails, the corresponding HTTP error code is returned, such as 400, 403, 404, or 500.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID, which uniquely identifies the request. You can use this ID for troubleshooting and log correlation.</p>
         * 
         * <strong>example:</strong>
         * <p>A3F5B7C9-1D2E-4F6A-8B9C-0D1E2F3A4B5C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListConversationsResponseBody build() {
            return new ListConversationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListConversationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListConversationsResponseBody</p>
     */
    public static class Metadata extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        private Metadata(Builder builder) {
            this.projectName = builder.projectName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Metadata create() {
            return builder().build();
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        public static final class Builder {
            private String projectName; 

            private Builder() {
            } 

            private Builder(Metadata model) {
                this.projectName = model.projectName;
            } 

            /**
             * <p>The name of the MaxCompute project associated with the session.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            public Metadata build() {
                return new Metadata(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListConversationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListConversationsResponseBody</p>
     */
    public static class Conversations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentType")
        private String agentType;

        @com.aliyun.core.annotation.NameInMap("conversationId")
        private String conversationId;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("lastMessagePreview")
        private String lastMessagePreview;

        @com.aliyun.core.annotation.NameInMap("messageCount")
        private Integer messageCount;

        @com.aliyun.core.annotation.NameInMap("metadata")
        private Metadata metadata;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private String updatedAt;

        private Conversations(Builder builder) {
            this.agentType = builder.agentType;
            this.conversationId = builder.conversationId;
            this.createdAt = builder.createdAt;
            this.lastMessagePreview = builder.lastMessagePreview;
            this.messageCount = builder.messageCount;
            this.metadata = builder.metadata;
            this.status = builder.status;
            this.title = builder.title;
            this.updatedAt = builder.updatedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Conversations create() {
            return builder().build();
        }

        /**
         * @return agentType
         */
        public String getAgentType() {
            return this.agentType;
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
         * @return lastMessagePreview
         */
        public String getLastMessagePreview() {
            return this.lastMessagePreview;
        }

        /**
         * @return messageCount
         */
        public Integer getMessageCount() {
            return this.messageCount;
        }

        /**
         * @return metadata
         */
        public Metadata getMetadata() {
            return this.metadata;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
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
            private String agentType; 
            private String conversationId; 
            private String createdAt; 
            private String lastMessagePreview; 
            private Integer messageCount; 
            private Metadata metadata; 
            private String status; 
            private String title; 
            private String updatedAt; 

            private Builder() {
            } 

            private Builder(Conversations model) {
                this.agentType = model.agentType;
                this.conversationId = model.conversationId;
                this.createdAt = model.createdAt;
                this.lastMessagePreview = model.lastMessagePreview;
                this.messageCount = model.messageCount;
                this.metadata = model.metadata;
                this.status = model.status;
                this.title = model.title;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>The agent type to which the session belongs. Valid values: MaxAgent (MaxCompute intelligent assistant) and DataAgent (data analytics agent).</p>
             * 
             * <strong>example:</strong>
             * <p>DataAgent</p>
             */
            public Builder agentType(String agentType) {
                this.agentType = agentType;
                return this;
            }

            /**
             * <p>The session ID. You can use this ID to query message history and artifacts, or to initiate a conversation.</p>
             * 
             * <strong>example:</strong>
             * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
             */
            public Builder conversationId(String conversationId) {
                this.conversationId = conversationId;
                return this;
            }

            /**
             * <p>The time when the session was created. The time is displayed in UTC and follows the RFC 3339 format, such as 2026-08-27T08:53:38.000Z.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-27T08:53:38.000Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The preview text of the most recent message.</p>
             * 
             * <strong>example:</strong>
             * <p>The sales trend analysis for the last 30 days is complete</p>
             */
            public Builder lastMessagePreview(String lastMessagePreview) {
                this.lastMessagePreview = lastMessagePreview;
                return this;
            }

            /**
             * <p>The total number of messages in the session.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder messageCount(Integer messageCount) {
                this.messageCount = messageCount;
                return this;
            }

            /**
             * <p>The session metadata.</p>
             */
            public Builder metadata(Metadata metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>The session status. Valid values: active (active) and archived (archived).</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The session title.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales trend analysis for the last 30 days</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The time when the session was last updated. The time is displayed in UTC and follows the RFC 3339 format, such as 2026-08-27T08:53:38.000Z.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-27T08:53:38.000Z</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            public Conversations build() {
                return new Conversations(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListConversationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListConversationsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("conversations")
        private java.util.List<Conversations> conversations;

        @com.aliyun.core.annotation.NameInMap("maxResults")
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("nextToken")
        private String nextToken;

        private Data(Builder builder) {
            this.conversations = builder.conversations;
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
         * @return conversations
         */
        public java.util.List<Conversations> getConversations() {
            return this.conversations;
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
            private java.util.List<Conversations> conversations; 
            private Integer maxResults; 
            private String nextToken; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.conversations = model.conversations;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
            } 

            /**
             * <p>The list of sessions.</p>
             */
            public Builder conversations(java.util.List<Conversations> conversations) {
                this.conversations = conversations;
                return this;
            }

            /**
             * <p>The maximum number of entries returned in the current request.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>The pagination token for the next page. An empty string indicates that no more data is available.</p>
             * 
             * <strong>example:</strong>
             * <p>eyJvZmZzZXQiOjIwfQ==</p>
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
