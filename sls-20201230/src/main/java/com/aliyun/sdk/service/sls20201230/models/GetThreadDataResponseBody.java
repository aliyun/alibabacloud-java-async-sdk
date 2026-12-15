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
 * {@link GetThreadDataResponseBody} extends {@link TeaModel}
 *
 * <p>GetThreadDataResponseBody</p>
 */
public class GetThreadDataResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Long maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    private GetThreadDataResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.threadId = builder.threadId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetThreadDataResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return maxResults
     */
    public Long getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private Long maxResults; 
        private String nextToken; 
        private String requestId; 
        private String threadId; 

        private Builder() {
        } 

        private Builder(GetThreadDataResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.threadId = model.threadId;
        } 

        /**
         * <p>The thread data returned in the current response. The data is paginated and sorted in chronological order of the conversation turns.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The actual number of items per page that takes effect for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The cursor for the next page. If this field is not returned, it indicates that the last page is reached. Pass this value as nextToken in the request to retrieve the next page.</p>
         * 
         * <strong>example:</strong>
         * <p>e81493d42a7d212810e0ac****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the current request. This ID is used to locate the call during troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>5B0A6B60BB6EE39764D458B5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The session ID of the current query. The value is the same as the threadId passed in the request path.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-tiirv9-irwdoal8t4rm</p>
         */
        public Builder threadId(String threadId) {
            this.threadId = threadId;
            return this;
        }

        public GetThreadDataResponseBody build() {
            return new GetThreadDataResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetThreadDataResponseBody} extends {@link TeaModel}
     *
     * <p>GetThreadDataResponseBody</p>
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
             * <p>The list of sub-agent calls initiated in the current message. This field may appear only when role is assistant.</p>
             * 
             * <strong>example:</strong>
             * <p>[
             *     {
             *       &quot;name&quot;: &quot;search_data&quot;,
             *       &quot;arguments&quot;: { &quot;query&quot;: &quot;The URL with the highest number of requests in the last hour&quot; },
             *       &quot;status&quot;: &quot;success&quot;
             *     }
             *   ]</p>
             */
            public Builder agents(java.util.List<java.util.Map<String, ?>> agents) {
                this.agents = agents;
                return this;
            }

            /**
             * <p>The list of artifacts (files) produced by the current message. This field may appear only when role is assistant.</p>
             * 
             * <strong>example:</strong>
             * <p>[{
             *     &quot;name&quot;: &quot;report.md&quot;,
             *     &quot;path&quot;: &quot;/artifacts/thread-tiirv9-irwdoal8t4rm/report.md&quot;
             * }]</p>
             */
            public Builder artifacts(java.util.List<java.util.Map<String, ?>> artifacts) {
                this.artifacts = artifacts;
                return this;
            }

            /**
             * <p>The call ID of the current execution. Messages that use this value as parentCallId are its child messages. This field can be used to reconstruct the execution hierarchy of the agent.</p>
             * 
             * <strong>example:</strong>
             * <p>call_0fdabe9ba7c645a7a6cbf34f</p>
             */
            public Builder callId(String callId) {
                this.callId = callId;
                return this;
            }

            /**
             * <p>The list of contents in the current message.</p>
             * 
             * <strong>example:</strong>
             * <p>[{
             *     &quot;type&quot;: &quot;text&quot;,
             *     &quot;value&quot;: &quot;The URL with the highest number of requests in the last 1 hour is /api/v1/users, with a total of 12,580 requests.&quot;,
             *     &quot;append&quot;: true,
             *     &quot;lastChunk&quot;: true
             *   }]</p>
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
             * <p>The list of events carried in the current message, which indicates changes in the session status. Common type values: thinking (the agent is thinking), interactive (additional input or confirmation is required from you), task_finished (the current node is completed, and the payload contains success status and statistics information), stream_done (the current streaming output is completed), error (an execute error occurred), and thread_title_updated (the session title is updated).</p>
             * 
             * <strong>example:</strong>
             * <p>[{
             *     &quot;type&quot;: &quot;thinking&quot;,
             *     &quot;payload&quot;: {
             *         &quot;message&quot;: &quot;Analyzing the user&quot;s query intent...&quot;
             *     }
             * }]</p>
             */
            public Builder events(java.util.List<java.util.Map<String, ?>> events) {
                this.events = events;
                return this;
            }

            /**
             * <p>The ID of the parent call, which is used to reconstruct the execution hierarchy. An empty string indicates the root node of the current thread.</p>
             * 
             * <strong>example:</strong>
             * <p>thread-tiirv9-irwdoal8t4rm</p>
             */
            public Builder parentCallId(String parentCallId) {
                this.parentCallId = parentCallId;
                return this;
            }

            /**
             * <p>The sender of the message. Valid values: assistant (a reply or action from the agent), tool (the result of a tool execution), user (user input), and system (a system message).</p>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The sequence number of the message. This number increments within the same thread and can be used to sort messages at the same level. We recommend that you also refer to timestamp and do not rely solely on this value.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder seq(Long seq) {
                this.seq = seq;
                return this;
            }

            /**
             * <p>The time when the message was generated. The value is a UNIX timestamp in string format.</p>
             * 
             * <strong>example:</strong>
             * <p>1765289000</p>
             */
            public Builder timestamp(String timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The list of tool invocations initiated by the agent in the current message. This field may appear only when role is assistant.</p>
             * 
             * <strong>example:</strong>
             * <p>[{
             *     &quot;name&quot;: &quot;get_current_time&quot;,
             *     &quot;arguments&quot;: {},
             *     &quot;status&quot;: &quot;success&quot;,
             *     &quot;state&quot;: &quot;success&quot;,
             *     &quot;contents&quot;: [{
             *         &quot;type&quot;: &quot;text&quot;,
             *         &quot;value&quot;: &quot;2026-11-13 17:38:01 (Asia/Shanghai)&quot;
             *     }]
             * }]</p>
             */
            public Builder tools(java.util.List<java.util.Map<String, ?>> tools) {
                this.tools = tools;
                return this;
            }

            /**
             * <p>The message type. Regular reply messages may not have this field. This field appears when the entire message is used to express a status. For example, done indicates that the thread is ended, and error indicates an error message.</p>
             * 
             * <strong>example:</strong>
             * <p>done</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The version number of the message structure. Current value: v0.1.0.</p>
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
    /**
     * 
     * {@link GetThreadDataResponseBody} extends {@link TeaModel}
     *
     * <p>GetThreadDataResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("messages")
        private java.util.List<Messages> messages;

        @com.aliyun.core.annotation.NameInMap("requestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("traceId")
        private String traceId;

        private Data(Builder builder) {
            this.messages = builder.messages;
            this.requestId = builder.requestId;
            this.traceId = builder.traceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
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

            private Builder(Data model) {
                this.messages = model.messages;
                this.requestId = model.requestId;
                this.traceId = model.traceId;
            } 

            /**
             * <p>The list of messages generated in the current turn, including user inputs, agent replies, tool invocations, and status events.</p>
             */
            public Builder messages(java.util.List<Messages> messages) {
                this.messages = messages;
                return this;
            }

            /**
             * <p>The request ID that generated the current conversation turn. This ID can be used to associate the turn with the CreateChat call that initiated it.</p>
             * 
             * <strong>example:</strong>
             * <p>5B0A6B60BB6EE39764D458B5</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The Tracing Analysis ID of the current conversation turn. This ID is used to locate the invoke during troubleshooting.</p>
             * 
             * <strong>example:</strong>
             * <p>88b50db22437400fa9c16c5399722310</p>
             */
            public Builder traceId(String traceId) {
                this.traceId = traceId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
