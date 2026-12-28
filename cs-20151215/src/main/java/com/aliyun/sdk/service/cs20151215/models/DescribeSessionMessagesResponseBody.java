// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cs20151215.models;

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
 * {@link DescribeSessionMessagesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSessionMessagesResponseBody</p>
 */
public class DescribeSessionMessagesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("messages")
    private java.util.List<Messages> messages;

    @com.aliyun.core.annotation.NameInMap("next_token")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("session_id")
    private String sessionId;

    private DescribeSessionMessagesResponseBody(Builder builder) {
        this.messages = builder.messages;
        this.nextToken = builder.nextToken;
        this.sessionId = builder.sessionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSessionMessagesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return messages
     */
    public java.util.List<Messages> getMessages() {
        return this.messages;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    public static final class Builder {
        private java.util.List<Messages> messages; 
        private String nextToken; 
        private String sessionId; 

        private Builder() {
        } 

        private Builder(DescribeSessionMessagesResponseBody model) {
            this.messages = model.messages;
            this.nextToken = model.nextToken;
            this.sessionId = model.sessionId;
        } 

        /**
         * <p>The list of messages. An empty array is returned if no visible messages exist.</p>
         */
        public Builder messages(java.util.List<Messages> messages) {
            this.messages = messages;
            return this;
        }

        /**
         * <p>The pagination token used to query earlier messages. If this field is empty or not returned, no earlier messages exist.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpZCI6MTAwfQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The session ID, which is the same as the SessionID in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>3ab93bc4c0f842f18f12db2ea11cbfa7</p>
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public DescribeSessionMessagesResponseBody build() {
            return new DescribeSessionMessagesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSessionMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSessionMessagesResponseBody</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("arguments")
        private String arguments;

        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("reasoning_content")
        private String reasoningContent;

        @com.aliyun.core.annotation.NameInMap("tool_name")
        private String toolName;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Messages(Builder builder) {
            this.arguments = builder.arguments;
            this.content = builder.content;
            this.id = builder.id;
            this.reasoningContent = builder.reasoningContent;
            this.toolName = builder.toolName;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Messages create() {
            return builder().build();
        }

        /**
         * @return arguments
         */
        public String getArguments() {
            return this.arguments;
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return reasoningContent
         */
        public String getReasoningContent() {
            return this.reasoningContent;
        }

        /**
         * @return toolName
         */
        public String getToolName() {
            return this.toolName;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String arguments; 
            private String content; 
            private String id; 
            private String reasoningContent; 
            private String toolName; 
            private String type; 

            private Builder() {
            } 

            private Builder(Messages model) {
                this.arguments = model.arguments;
                this.content = model.content;
                this.id = model.id;
                this.reasoningContent = model.reasoningContent;
                this.toolName = model.toolName;
                this.type = model.type;
            } 

            /**
             * <p>The tool calling parameters, returned as a string. This field may be empty if no tool is invoked or the parameters are invisible.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;name&quot;:&quot;example&quot;}</p>
             */
            public Builder arguments(String arguments) {
                this.arguments = arguments;
                return this;
            }

            /**
             * <p>The message body. The content of a tool message may be truncated or hidden.</p>
             * 
             * <strong>example:</strong>
             * <p>The cluster status is normal</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The message ID.</p>
             * 
             * <strong>example:</strong>
             * <p>a3686822-1141-46aa-a6ef-3890894b3ae3</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The reasoning content in the assistant message. This field is empty if no reasoning content is provided.</p>
             * 
             * <strong>example:</strong>
             * <p>The cluster status must be confirmed first</p>
             */
            public Builder reasoningContent(String reasoningContent) {
                this.reasoningContent = reasoningContent;
                return this;
            }

            /**
             * <p>The tool name. This field may be empty for non-tool messages.</p>
             * 
             * <strong>example:</strong>
             * <p>skill</p>
             */
            public Builder toolName(String toolName) {
                this.toolName = toolName;
                return this;
            }

            /**
             * <p>The type of the historical message. A value of human indicates a user message, ai indicates an assistant message, and tool indicates a tool message. The values of this field differ from those of the role field in the messages parameter of the InvokeAgent request.</p>
             * 
             * <strong>example:</strong>
             * <p>ai</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Messages build() {
                return new Messages(this);
            } 

        } 

    }
}
