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
 * {@link CreateChatResponseBody} extends {@link TeaModel}
 *
 * <p>CreateChatResponseBody</p>
 */
public class CreateChatResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("messages")
    private java.util.List<Messages> messages;

    @com.aliyun.core.annotation.NameInMap("traceId")
    private String traceId;

    private CreateChatResponseBody(Builder builder) {
        this.messages = builder.messages;
        this.traceId = builder.traceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateChatResponseBody create() {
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
     * @return traceId
     */
    public String getTraceId() {
        return this.traceId;
    }

    public static final class Builder {
        private java.util.List<Messages> messages; 
        private String traceId; 

        private Builder() {
        } 

        private Builder(CreateChatResponseBody model) {
            this.messages = model.messages;
            this.traceId = model.traceId;
        } 

        /**
         * <p>The list of messages pushed in the current event. Typically, it contains only one newly added message.</p>
         */
        public Builder messages(java.util.List<Messages> messages) {
            this.messages = messages;
            return this;
        }

        /**
         * <p>The Tracing Analysis ID of the current session, which is used to locate the current invoke during troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>88b50db22437400fa9c16c5399722310</p>
         */
        public Builder traceId(String traceId) {
            this.traceId = traceId;
            return this;
        }

        public CreateChatResponseBody build() {
            return new CreateChatResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateChatResponseBody} extends {@link TeaModel}
     *
     * <p>CreateChatResponseBody</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agents")
        private java.util.List<java.util.Map<String, ?>> agents;

        @com.aliyun.core.annotation.NameInMap("artifacts")
        private java.util.List<java.util.Map<String, ?>> artifacts;

        @com.aliyun.core.annotation.NameInMap("callId")
        private String callId;

        @com.aliyun.core.annotation.NameInMap("contents")
        private java.util.List<java.util.Map<String, ?>> contents;

        @com.aliyun.core.annotation.NameInMap("detail")
        private String detail;

        @com.aliyun.core.annotation.NameInMap("events")
        private java.util.List<java.util.Map<String, ?>> events;

        @com.aliyun.core.annotation.NameInMap("parentCallId")
        private String parentCallId;

        @com.aliyun.core.annotation.NameInMap("role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("seq")
        private Long seq;

        @com.aliyun.core.annotation.NameInMap("timestamp")
        private String timestamp;

        @com.aliyun.core.annotation.NameInMap("tools")
        private java.util.List<java.util.Map<String, ?>> tools;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        private Messages(Builder builder) {
            this.agents = builder.agents;
            this.artifacts = builder.artifacts;
            this.callId = builder.callId;
            this.contents = builder.contents;
            this.detail = builder.detail;
            this.events = builder.events;
            this.parentCallId = builder.parentCallId;
            this.role = builder.role;
            this.seq = builder.seq;
            this.timestamp = builder.timestamp;
            this.tools = builder.tools;
            this.type = builder.type;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Messages create() {
            return builder().build();
        }

        /**
         * @return agents
         */
        public java.util.List<java.util.Map<String, ?>> getAgents() {
            return this.agents;
        }

        /**
         * @return artifacts
         */
        public java.util.List<java.util.Map<String, ?>> getArtifacts() {
            return this.artifacts;
        }

        /**
         * @return callId
         */
        public String getCallId() {
            return this.callId;
        }

        /**
         * @return contents
         */
        public java.util.List<java.util.Map<String, ?>> getContents() {
            return this.contents;
        }

        /**
         * @return detail
         */
        public String getDetail() {
            return this.detail;
        }

        /**
         * @return events
         */
        public java.util.List<java.util.Map<String, ?>> getEvents() {
            return this.events;
        }

        /**
         * @return parentCallId
         */
        public String getParentCallId() {
            return this.parentCallId;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return seq
         */
        public Long getSeq() {
            return this.seq;
        }

        /**
         * @return timestamp
         */
        public String getTimestamp() {
            return this.timestamp;
        }

        /**
         * @return tools
         */
        public java.util.List<java.util.Map<String, ?>> getTools() {
            return this.tools;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private java.util.List<java.util.Map<String, ?>> agents; 
            private java.util.List<java.util.Map<String, ?>> artifacts; 
            private String callId; 
            private java.util.List<java.util.Map<String, ?>> contents; 
            private String detail; 
            private java.util.List<java.util.Map<String, ?>> events; 
            private String parentCallId; 
            private String role; 
            private Long seq; 
            private String timestamp; 
            private java.util.List<java.util.Map<String, ?>> tools; 
            private String type; 
            private String version; 

            private Builder() {
            } 

            private Builder(Messages model) {
                this.agents = model.agents;
                this.artifacts = model.artifacts;
                this.callId = model.callId;
                this.contents = model.contents;
                this.detail = model.detail;
                this.events = model.events;
                this.parentCallId = model.parentCallId;
                this.role = model.role;
                this.seq = model.seq;
                this.timestamp = model.timestamp;
                this.tools = model.tools;
                this.type = model.type;
                this.version = model.version;
            } 

            /**
             * <p>The list of sub-agent calls initiated in the current message. This field may appear only when the role is assistant.</p>
             */
            public Builder agents(java.util.List<java.util.Map<String, ?>> agents) {
                this.agents = agents;
                return this;
            }

            /**
             * <p>The list of artifacts (files) produced by the current message. This field may appear only when the role is assistant.</p>
             */
            public Builder artifacts(java.util.List<java.util.Map<String, ?>> artifacts) {
                this.artifacts = artifacts;
                return this;
            }

            /**
             * <p>The call ID of the current execution. A message with this value as the parentCallId is its subordinate message, which can be used to restore the execution hierarchy of the agent.</p>
             * 
             * <strong>example:</strong>
             * <p>call_0fdabe9ba7c645a7a6cbf34f</p>
             */
            public Builder callId(String callId) {
                this.callId = callId;
                return this;
            }

            /**
             * <p>The list of contents of the current message.</p>
             */
            public Builder contents(java.util.List<java.util.Map<String, ?>> contents) {
                this.contents = contents;
                return this;
            }

            /**
             * <p>The supplementary description of the current message, such as the description of the action currently being executed.</p>
             * 
             * <strong>example:</strong>
             * <p>Analyzing query conditions</p>
             */
            public Builder detail(String detail) {
                this.detail = detail;
                return this;
            }

            /**
             * <p>The list of events carried in the current message, which are used to express changes in the session state. Common types include: thinking (thinking in progress), interactive (requires you to supplement input or confirm), task_finished (the current node is completed, and the payload contains success and statistics information), stream_done (the current streaming output is completed), error (an execute fault occurs), and thread_title_updated (the session title is updated).</p>
             */
            public Builder events(java.util.List<java.util.Map<String, ?>> events) {
                this.events = events;
                return this;
            }

            /**
             * <p>The ID of the parent call, which is used to restore the execution hierarchy. An empty string indicates the root node of the current session.</p>
             * 
             * <strong>example:</strong>
             * <p>thread-t709p8-s24hgl7ug8jw</p>
             */
            public Builder parentCallId(String parentCallId) {
                this.parentCallId = parentCallId;
                return this;
            }

            /**
             * <p>The producer of the message. Valid values: assistant (the reply or action of the agent), tool (the tool execution result), user (the user input), and system (the system message).</p>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The message sequence number, which increments within the same session and can be used to sort messages at the same level. We recommend that you also refer to the timestamp instead of strictly relying on this value.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder seq(Long seq) {
                this.seq = seq;
                return this;
            }

            /**
             * <p>The message generation time, which is a UNIX timestamp in string format.</p>
             * 
             * <strong>example:</strong>
             * <p>1765289000</p>
             */
            public Builder timestamp(String timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The list of tool calling invokes initiated by the agent in the current message. This field may appear only when the role is assistant.</p>
             */
            public Builder tools(java.util.List<java.util.Map<String, ?>> tools) {
                this.tools = tools;
                return this;
            }

            /**
             * <p>The message type. This field may be absent for regular reply messages. It appears when the entire message is used to express a state, such as done indicating the end of the session and error indicating an error message.</p>
             * 
             * <strong>example:</strong>
             * <p>done</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The message structure version number. The current version is v0.1.0.</p>
             * 
             * <strong>example:</strong>
             * <p>v0.1.0</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public Messages build() {
                return new Messages(this);
            } 

        } 

    }
}
