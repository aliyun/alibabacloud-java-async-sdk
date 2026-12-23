// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link CreateChatRequest} extends {@link RequestModel}
 *
 * <p>CreateChatRequest</p>
 */
public class CreateChatRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("action")
    private String action;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("digitalEmployeeName")
    private String digitalEmployeeName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("messages")
    private java.util.List<Messages> messages;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("variables")
    private java.util.Map<String, ?> variables;

    private CreateChatRequest(Builder builder) {
        super(builder);
        this.action = builder.action;
        this.digitalEmployeeName = builder.digitalEmployeeName;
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
     * @return digitalEmployeeName
     */
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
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
        private String digitalEmployeeName; 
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
            this.digitalEmployeeName = request.digitalEmployeeName;
            this.messages = request.messages;
            this.name = request.name;
            this.threadId = request.threadId;
            this.variables = request.variables;
        } 

        /**
         * <p>The action type. Set to create to send a new message (default), reconnect to reconnect to a running conversation, stop to stop generation, or interact to submit interaction results and continue execution.</p>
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
         * <p><strong>[Deprecated]</strong> Use name.</p>
         * 
         * <strong>example:</strong>
         * <p>agentloop_bot</p>
         */
        public Builder digitalEmployeeName(String digitalEmployeeName) {
            this.putBodyParameter("digitalEmployeeName", digitalEmployeeName);
            this.digitalEmployeeName = digitalEmployeeName;
            return this;
        }

        /**
         * <p>The messages to be sent in this request. When the action is create, you must pass at least one user text message. For other actions, you do not need to send messages repeatedly.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;role&quot;:&quot;user&quot;,&quot;contents&quot;:[{&quot;type&quot;:&quot;text&quot;,&quot;value&quot;:&quot;List the datasets in the current workspace&quot;}]}]</p>
         */
        public Builder messages(java.util.List<Messages> messages) {
            this.putBodyParameter("messages", messages);
            this.messages = messages;
            return this;
        }

        /**
         * <p>The business name of the Loopie assistant. Currently, set this parameter to agentloop_bot, which must be the same as the name used when creating the conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>agentloop_bot</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The conversation ID. Required when using a global assistant.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-abc123</p>
         */
        public Builder threadId(String threadId) {
            this.putBodyParameter("threadId", threadId);
            this.threadId = threadId;
            return this;
        }

        /**
         * <p>The conversation variables. This parameter can be omitted for regular conversations. The server automatically uses the workspace and region bound to the conversation. If you specify agentspace or region, they must match the conversation. Otherwise, a 403 error is returned. When the action is interact, pass the interaction results serialized as a JSON string through userInteractive.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;agentspace&quot;:&quot;demo-space&quot;,&quot;region&quot;:&quot;cn-beijing&quot;}</p>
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
             * <p>The content type. Set this parameter to text when sending text.</p>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The text entered by the user.</p>
             * 
             * <strong>example:</strong>
             * <p>List the datasets in the current workspace</p>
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
             * <p>The content fragments of the message.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;value&quot;:&quot;List the datasets in the current workspace&quot;}]</p>
             */
            public Builder contents(java.util.List<Contents> contents) {
                this.contents = contents;
                return this;
            }

            /**
             * <p>The message ID.</p>
             * 
             * <strong>example:</strong>
             * <p>msg-abc123</p>
             */
            public Builder messageId(String messageId) {
                this.messageId = messageId;
                return this;
            }

            /**
             * <p>The role of the sender. Set this parameter to user when sending a user message.</p>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The tool information carried in the message. This parameter can be omitted for regular text conversations.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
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
