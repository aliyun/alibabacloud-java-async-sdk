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
 * {@link CreateChatResponseBody} extends {@link TeaModel}
 *
 * <p>CreateChatResponseBody</p>
 */
public class CreateChatResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("messages")
    private java.util.List<Messages> messages;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("traceId")
    private String traceId;

    private CreateChatResponseBody(Builder builder) {
        this.messages = builder.messages;
        this.requestId = builder.requestId;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return traceId
     */
    public String getTraceId() {
        return this.traceId;
    }

    public static final class Builder {
        private java.util.List<Messages> messages; 
        private String requestId; 
        private String traceId; 

        private Builder() {
        } 

        private Builder(CreateChatResponseBody model) {
            this.messages = model.messages;
            this.requestId = model.requestId;
            this.traceId = model.traceId;
        } 

        /**
         * <p>The messages contained in the current event. It may contain only partial text, so you must continue to read subsequent events.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;role&quot;:&quot;assistant&quot;,&quot;version&quot;:&quot;v0.1.0&quot;,&quot;contents&quot;:[{&quot;type&quot;:&quot;text&quot;,&quot;value&quot;:&quot;There is one dataset in the current workspace.&quot;}]}]</p>
         */
        public Builder messages(java.util.List<Messages> messages) {
            this.messages = messages;
            return this;
        }

        /**
         * <p>The ID of the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The trace ID of the conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>d743f48b9a9e4e339a3782d02194b4ac</p>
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
        private Integer seq;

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
        public Integer getSeq() {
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
            private Integer seq; 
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
             * <p>The list of agents involved in the processing.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder agents(java.util.List<java.util.Map<String, ?>> agents) {
                this.agents = agents;
                return this;
            }

            /**
             * <p>The list of generated artifacts.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder artifacts(java.util.List<java.util.Map<String, ?>> artifacts) {
                this.artifacts = artifacts;
                return this;
            }

            /**
             * <p>The ID of the current call.</p>
             * 
             * <strong>example:</strong>
             * <p>call-abc123</p>
             */
            public Builder callId(String callId) {
                this.callId = callId;
                return this;
            }

            /**
             * <p>The list of message contents. Read the value field in the fragment where type is text to obtain the text.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;value&quot;:&quot;There is one dataset in the current workspace.&quot;}]</p>
             */
            public Builder contents(java.util.List<java.util.Map<String, ?>> contents) {
                this.contents = contents;
                return this;
            }

            /**
             * <p>The supplementary description of the message, which may not be returned.</p>
             * 
             * <strong>example:</strong>
             * <p>Query completed</p>
             */
            public Builder detail(String detail) {
                this.detail = detail;
                return this;
            }

            /**
             * <p>The list of events carried in the message.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;type&quot;:&quot;task_finished&quot;,&quot;payload&quot;:{&quot;success&quot;:true}}]</p>
             */
            public Builder events(java.util.List<java.util.Map<String, ?>> events) {
                this.events = events;
                return this;
            }

            /**
             * <p>The ID of the parent call.</p>
             * 
             * <strong>example:</strong>
             * <p>call-parent-01</p>
             */
            public Builder parentCallId(String parentCallId) {
                this.parentCallId = parentCallId;
                return this;
            }

            /**
             * <p>The role of the message sender.</p>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The legacy message sequence number, which may not be returned. Process messages in the order they arrive.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder seq(Integer seq) {
                this.seq = seq;
                return this;
            }

            /**
             * <p>The message timestamp, represented as a string in nanoseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1796112000000000000</p>
             */
            public Builder timestamp(String timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The list of tools involved in the current message.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder tools(java.util.List<java.util.Map<String, ?>> tools) {
                this.tools = tools;
                return this;
            }

            /**
             * <p>The message type, which may not be returned. Determine the content type based on the type field in contents.</p>
             * 
             * <strong>example:</strong>
             * <p>message</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The protocol version of the message.</p>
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
