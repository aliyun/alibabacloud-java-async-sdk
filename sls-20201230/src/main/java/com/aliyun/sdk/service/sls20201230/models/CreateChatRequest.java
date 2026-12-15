// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link CreateChatRequest} extends {@link RequestModel}
 *
 * <p>CreateChatRequest</p>
 */
public class CreateChatRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("action")
    private String action;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("messages")
    private java.util.List<Messages> messages;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("threadId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String threadId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("variables")
    private java.util.Map<String, ?> variables;

    private CreateChatRequest(Builder builder) {
        super(builder);
        this.action = builder.action;
        this.messages = builder.messages;
        this.name = builder.name;
        this.threadId = builder.threadId;
        this.variables = builder.variables;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateChatRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return action
     */
    public String getAction() {
        return this.action;
    }

    /**
     * @return messages
     */
    public java.util.List<Messages> getMessages() {
        return this.messages;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
    }

    /**
     * @return variables
     */
    public java.util.Map<String, ?> getVariables() {
        return this.variables;
    }

    public static final class Builder extends Request.Builder<CreateChatRequest, Builder> {
        private String action; 
        private java.util.List<Messages> messages; 
        private String name; 
        private String threadId; 
        private java.util.Map<String, ?> variables; 

        private Builder() {
            super();
        } 

        private Builder(CreateChatRequest request) {
            super(request);
            this.action = request.action;
            this.messages = request.messages;
            this.name = request.name;
            this.threadId = request.threadId;
            this.variables = request.variables;
        } 

        /**
         * <p>The action type of the current request. Valid values:</p>
         * <ul>
         * <li>create (default): Initiates a new round of conversation.</li>
         * <li>reconnect: Reconnects to an unfinished conversation in the current thread to continue receiving the output.</li>
         * <li>stop: Terminates the ongoing reply generation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>create</p>
         */
        public Builder action(String action) {
            this.putBodyParameter("action", action);
            this.action = action;
            return this;
        }

        /**
         * <p>The list of messages carried in the current request. When initiating a new conversation, a message with the role set to user is typically passed. This parameter is optional when the action is reconnect or stop.</p>
         */
        public Builder messages(java.util.List<Messages> messages) {
            this.putBodyParameter("messages", messages);
            this.messages = messages;
            return this;
        }

        /**
         * <p>The name of the DataAgent, which specifies the agent for the current session. The agent must be created under the current account and you must have the permissions to access it.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The session thread ID, which identifies a continuous conversation context. Multiple rounds of Q&amp;A within the same thread share the context. You must first call CreateThread to obtain this ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-tiirv9-irwdoal8t4rm</p>
         */
        public Builder threadId(String threadId) {
            this.putBodyParameter("threadId", threadId);
            this.threadId = threadId;
            return this;
        }

        /**
         * <p>The session variables in key-value pairs, which are used to pass context parameters for the current session to the agent, such as workspace, region, project, language, timeZone, startTime, and endTime. Unnecessary keys can be omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        public Builder variables(java.util.Map<String, ?> variables) {
            this.putBodyParameter("variables", variables);
            this.variables = variables;
            return this;
        }

        @Override
        public CreateChatRequest build() {
            return new CreateChatRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateChatRequest} extends {@link TeaModel}
     *
     * <p>CreateChatRequest</p>
     */
    public static class Contents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private Contents(Builder builder) {
            this.type = builder.type;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Contents create() {
            return builder().build();
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String type; 
            private String value; 

            private Builder() {
            } 

            private Builder(Contents model) {
                this.type = model.type;
                this.value = model.value;
            } 

            /**
             * <p>The content type. Set this parameter to text for text content.</p>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The content value. When the type is text, this parameter specifies the question text sent to the agent.</p>
             * 
             * <strong>example:</strong>
             * <p>Count the top 10 URLs with the highest request volume in the nginx-access-log over the last hour</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Contents build() {
                return new Contents(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateChatRequest} extends {@link TeaModel}
     *
     * <p>CreateChatRequest</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("contents")
        private java.util.List<Contents> contents;

        @com.aliyun.core.annotation.NameInMap("messageId")
        private String messageId;

        @com.aliyun.core.annotation.NameInMap("role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("tools")
        private java.util.List<java.util.Map<String, ?>> tools;

        private Messages(Builder builder) {
            this.contents = builder.contents;
            this.messageId = builder.messageId;
            this.role = builder.role;
            this.tools = builder.tools;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Messages create() {
            return builder().build();
        }

        /**
         * @return contents
         */
        public java.util.List<Contents> getContents() {
            return this.contents;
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
         * @return tools
         */
        public java.util.List<java.util.Map<String, ?>> getTools() {
            return this.tools;
        }

        public static final class Builder {
            private java.util.List<Contents> contents; 
            private String messageId; 
            private String role; 
            private java.util.List<java.util.Map<String, ?>> tools; 

            private Builder() {
            } 

            private Builder(Messages model) {
                this.contents = model.contents;
                this.messageId = model.messageId;
                this.role = model.role;
                this.tools = model.tools;
            } 

            /**
             * <p>The list of message contents. A single message can carry multiple content segments.</p>
             */
            public Builder contents(java.util.List<Contents> contents) {
                this.contents = contents;
                return this;
            }

            /**
             * <p>The message ID, which is generated by the caller to identify the message in the current request.</p>
             * 
             * <strong>example:</strong>
             * <p>msg-0001</p>
             */
            public Builder messageId(String messageId) {
                this.messageId = messageId;
                return this;
            }

            /**
             * <p>The sender of the message. Set this parameter to user for user questions.</p>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The list of tool interaction results. When the agent requires you to confirm or supplement input on the client side through an interactive event, backfill the corresponding interaction results in the next request.</p>
             */
            public Builder tools(java.util.List<java.util.Map<String, ?>> tools) {
                this.tools = tools;
                return this;
            }

            public Messages build() {
                return new Messages(this);
            } 

        } 

    }
}
