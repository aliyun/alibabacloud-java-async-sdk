// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.das20200116.models;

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
 * {@link GetYaoChiAgentResponseBody} extends {@link TeaModel}
 *
 * <p>GetYaoChiAgentResponseBody</p>
 */
public class GetYaoChiAgentResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ActivityContent")
    private Object activityContent;

    @com.aliyun.core.annotation.NameInMap("ActivityType")
    private String activityType;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.NameInMap("Delta")
    private Object delta;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("EncryptedValue")
    private String encryptedValue;

    @com.aliyun.core.annotation.NameInMap("EntityId")
    private String entityId;

    @com.aliyun.core.annotation.NameInMap("Event")
    private Object event;

    @com.aliyun.core.annotation.NameInMap("FunctionCall")
    private java.util.List<FunctionCall> functionCall;

    @com.aliyun.core.annotation.NameInMap("Input")
    private Object input;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("MessageId")
    private String messageId;

    @com.aliyun.core.annotation.NameInMap("Messages")
    private Object messages;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("Outcome")
    private Object outcome;

    @com.aliyun.core.annotation.NameInMap("ParentId")
    private String parentId;

    @com.aliyun.core.annotation.NameInMap("ParentMessageId")
    private String parentMessageId;

    @com.aliyun.core.annotation.NameInMap("ParentRunId")
    private String parentRunId;

    @com.aliyun.core.annotation.NameInMap("ParentSubagentRunId")
    private String parentSubagentRunId;

    @com.aliyun.core.annotation.NameInMap("ParentToolCallId")
    private String parentToolCallId;

    @com.aliyun.core.annotation.NameInMap("Patch")
    private Object patch;

    @com.aliyun.core.annotation.NameInMap("Product")
    private String product;

    @com.aliyun.core.annotation.NameInMap("QueryId")
    private String queryId;

    @com.aliyun.core.annotation.NameInMap("RawEvent")
    private Object rawEvent;

    @com.aliyun.core.annotation.NameInMap("ReasoningContent")
    private String reasoningContent;

    @com.aliyun.core.annotation.NameInMap("Replace")
    private Boolean replace;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private Object result;

    @com.aliyun.core.annotation.NameInMap("Role")
    private String role;

    @com.aliyun.core.annotation.NameInMap("RunId")
    private String runId;

    @com.aliyun.core.annotation.NameInMap("Sequence")
    private Long sequence;

    @com.aliyun.core.annotation.NameInMap("SessionId")
    private String sessionId;

    @com.aliyun.core.annotation.NameInMap("Snapshot")
    private Object snapshot;

    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.NameInMap("StepName")
    private String stepName;

    @com.aliyun.core.annotation.NameInMap("SubAgentCall")
    private java.util.List<SubAgentCall> subAgentCall;

    @com.aliyun.core.annotation.NameInMap("SubagentRunId")
    private String subagentRunId;

    @com.aliyun.core.annotation.NameInMap("Subtype")
    private String subtype;

    @com.aliyun.core.annotation.NameInMap("ThreadId")
    private String threadId;

    @com.aliyun.core.annotation.NameInMap("Timestamp")
    private Long timestamp;

    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    @com.aliyun.core.annotation.NameInMap("ToolCallId")
    private String toolCallId;

    @com.aliyun.core.annotation.NameInMap("ToolCallName")
    private String toolCallName;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("UiFunctionCall")
    private java.util.List<UiFunctionCall> uiFunctionCall;

    @com.aliyun.core.annotation.NameInMap("Usage")
    private Object usage;

    @com.aliyun.core.annotation.NameInMap("Value")
    private Object value;

    private GetYaoChiAgentResponseBody(Builder builder) {
        this.activityContent = builder.activityContent;
        this.activityType = builder.activityType;
        this.code = builder.code;
        this.content = builder.content;
        this.delta = builder.delta;
        this.description = builder.description;
        this.encryptedValue = builder.encryptedValue;
        this.entityId = builder.entityId;
        this.event = builder.event;
        this.functionCall = builder.functionCall;
        this.input = builder.input;
        this.message = builder.message;
        this.messageId = builder.messageId;
        this.messages = builder.messages;
        this.name = builder.name;
        this.outcome = builder.outcome;
        this.parentId = builder.parentId;
        this.parentMessageId = builder.parentMessageId;
        this.parentRunId = builder.parentRunId;
        this.parentSubagentRunId = builder.parentSubagentRunId;
        this.parentToolCallId = builder.parentToolCallId;
        this.patch = builder.patch;
        this.product = builder.product;
        this.queryId = builder.queryId;
        this.rawEvent = builder.rawEvent;
        this.reasoningContent = builder.reasoningContent;
        this.replace = builder.replace;
        this.requestId = builder.requestId;
        this.result = builder.result;
        this.role = builder.role;
        this.runId = builder.runId;
        this.sequence = builder.sequence;
        this.sessionId = builder.sessionId;
        this.snapshot = builder.snapshot;
        this.source = builder.source;
        this.stepName = builder.stepName;
        this.subAgentCall = builder.subAgentCall;
        this.subagentRunId = builder.subagentRunId;
        this.subtype = builder.subtype;
        this.threadId = builder.threadId;
        this.timestamp = builder.timestamp;
        this.title = builder.title;
        this.toolCallId = builder.toolCallId;
        this.toolCallName = builder.toolCallName;
        this.type = builder.type;
        this.uiFunctionCall = builder.uiFunctionCall;
        this.usage = builder.usage;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetYaoChiAgentResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return activityContent
     */
    public Object getActivityContent() {
        return this.activityContent;
    }

    /**
     * @return activityType
     */
    public String getActivityType() {
        return this.activityType;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return delta
     */
    public Object getDelta() {
        return this.delta;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return encryptedValue
     */
    public String getEncryptedValue() {
        return this.encryptedValue;
    }

    /**
     * @return entityId
     */
    public String getEntityId() {
        return this.entityId;
    }

    /**
     * @return event
     */
    public Object getEvent() {
        return this.event;
    }

    /**
     * @return functionCall
     */
    public java.util.List<FunctionCall> getFunctionCall() {
        return this.functionCall;
    }

    /**
     * @return input
     */
    public Object getInput() {
        return this.input;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return messageId
     */
    public String getMessageId() {
        return this.messageId;
    }

    /**
     * @return messages
     */
    public Object getMessages() {
        return this.messages;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return outcome
     */
    public Object getOutcome() {
        return this.outcome;
    }

    /**
     * @return parentId
     */
    public String getParentId() {
        return this.parentId;
    }

    /**
     * @return parentMessageId
     */
    public String getParentMessageId() {
        return this.parentMessageId;
    }

    /**
     * @return parentRunId
     */
    public String getParentRunId() {
        return this.parentRunId;
    }

    /**
     * @return parentSubagentRunId
     */
    public String getParentSubagentRunId() {
        return this.parentSubagentRunId;
    }

    /**
     * @return parentToolCallId
     */
    public String getParentToolCallId() {
        return this.parentToolCallId;
    }

    /**
     * @return patch
     */
    public Object getPatch() {
        return this.patch;
    }

    /**
     * @return product
     */
    public String getProduct() {
        return this.product;
    }

    /**
     * @return queryId
     */
    public String getQueryId() {
        return this.queryId;
    }

    /**
     * @return rawEvent
     */
    public Object getRawEvent() {
        return this.rawEvent;
    }

    /**
     * @return reasoningContent
     */
    public String getReasoningContent() {
        return this.reasoningContent;
    }

    /**
     * @return replace
     */
    public Boolean getReplace() {
        return this.replace;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return result
     */
    public Object getResult() {
        return this.result;
    }

    /**
     * @return role
     */
    public String getRole() {
        return this.role;
    }

    /**
     * @return runId
     */
    public String getRunId() {
        return this.runId;
    }

    /**
     * @return sequence
     */
    public Long getSequence() {
        return this.sequence;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return snapshot
     */
    public Object getSnapshot() {
        return this.snapshot;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return stepName
     */
    public String getStepName() {
        return this.stepName;
    }

    /**
     * @return subAgentCall
     */
    public java.util.List<SubAgentCall> getSubAgentCall() {
        return this.subAgentCall;
    }

    /**
     * @return subagentRunId
     */
    public String getSubagentRunId() {
        return this.subagentRunId;
    }

    /**
     * @return subtype
     */
    public String getSubtype() {
        return this.subtype;
    }

    /**
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
    }

    /**
     * @return timestamp
     */
    public Long getTimestamp() {
        return this.timestamp;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return toolCallId
     */
    public String getToolCallId() {
        return this.toolCallId;
    }

    /**
     * @return toolCallName
     */
    public String getToolCallName() {
        return this.toolCallName;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return uiFunctionCall
     */
    public java.util.List<UiFunctionCall> getUiFunctionCall() {
        return this.uiFunctionCall;
    }

    /**
     * @return usage
     */
    public Object getUsage() {
        return this.usage;
    }

    /**
     * @return value
     */
    public Object getValue() {
        return this.value;
    }

    public static final class Builder {
        private Object activityContent; 
        private String activityType; 
        private String code; 
        private String content; 
        private Object delta; 
        private String description; 
        private String encryptedValue; 
        private String entityId; 
        private Object event; 
        private java.util.List<FunctionCall> functionCall; 
        private Object input; 
        private String message; 
        private String messageId; 
        private Object messages; 
        private String name; 
        private Object outcome; 
        private String parentId; 
        private String parentMessageId; 
        private String parentRunId; 
        private String parentSubagentRunId; 
        private String parentToolCallId; 
        private Object patch; 
        private String product; 
        private String queryId; 
        private Object rawEvent; 
        private String reasoningContent; 
        private Boolean replace; 
        private String requestId; 
        private Object result; 
        private String role; 
        private String runId; 
        private Long sequence; 
        private String sessionId; 
        private Object snapshot; 
        private String source; 
        private String stepName; 
        private java.util.List<SubAgentCall> subAgentCall; 
        private String subagentRunId; 
        private String subtype; 
        private String threadId; 
        private Long timestamp; 
        private String title; 
        private String toolCallId; 
        private String toolCallName; 
        private String type; 
        private java.util.List<UiFunctionCall> uiFunctionCall; 
        private Object usage; 
        private Object value; 

        private Builder() {
        } 

        private Builder(GetYaoChiAgentResponseBody model) {
            this.activityContent = model.activityContent;
            this.activityType = model.activityType;
            this.code = model.code;
            this.content = model.content;
            this.delta = model.delta;
            this.description = model.description;
            this.encryptedValue = model.encryptedValue;
            this.entityId = model.entityId;
            this.event = model.event;
            this.functionCall = model.functionCall;
            this.input = model.input;
            this.message = model.message;
            this.messageId = model.messageId;
            this.messages = model.messages;
            this.name = model.name;
            this.outcome = model.outcome;
            this.parentId = model.parentId;
            this.parentMessageId = model.parentMessageId;
            this.parentRunId = model.parentRunId;
            this.parentSubagentRunId = model.parentSubagentRunId;
            this.parentToolCallId = model.parentToolCallId;
            this.patch = model.patch;
            this.product = model.product;
            this.queryId = model.queryId;
            this.rawEvent = model.rawEvent;
            this.reasoningContent = model.reasoningContent;
            this.replace = model.replace;
            this.requestId = model.requestId;
            this.result = model.result;
            this.role = model.role;
            this.runId = model.runId;
            this.sequence = model.sequence;
            this.sessionId = model.sessionId;
            this.snapshot = model.snapshot;
            this.source = model.source;
            this.stepName = model.stepName;
            this.subAgentCall = model.subAgentCall;
            this.subagentRunId = model.subagentRunId;
            this.subtype = model.subtype;
            this.threadId = model.threadId;
            this.timestamp = model.timestamp;
            this.title = model.title;
            this.toolCallId = model.toolCallId;
            this.toolCallName = model.toolCallName;
            this.type = model.type;
            this.uiFunctionCall = model.uiFunctionCall;
            this.usage = model.usage;
            this.value = model.value;
        } 

        /**
         * <p>The structured content of the activity card. The format is determined by ActivityType.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;questions&quot;:[&quot;How do I view slow SQL statements?&quot;]}</p>
         */
        public Builder activityContent(Object activityContent) {
            this.activityContent = activityContent;
            return this;
        }

        /**
         * <p>The type identifier of the activity card.</p>
         * 
         * <strong>example:</strong>
         * <p>yaochi.suggested_questions.v1</p>
         */
        public Builder activityType(String activityType) {
            this.activityType = activityType;
            return this;
        }

        /**
         * <p>The error code in the error event.</p>
         * 
         * <strong>example:</strong>
         * <p>RUN_CONFLICT</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response content.</p>
         * 
         * <strong>example:</strong>
         * <p>I see you have several PolarDB instances, and I will</p>
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The incremental content of the current event. For text events, this is the appended text. For status events, this can be a patch array.</p>
         * 
         * <strong>example:</strong>
         * <p>Query completed</p>
         */
        public Builder delta(Object delta) {
            this.delta = delta;
            return this;
        }

        /**
         * <p>The description of the subtask.</p>
         * 
         * <strong>example:</strong>
         * <p>Query the running status of the instance</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The encrypted value associated with the specified message or tool invoke.</p>
         * 
         * <strong>example:</strong>
         * <p>encrypted-example</p>
         */
        public Builder encryptedValue(String encryptedValue) {
            this.encryptedValue = encryptedValue;
            return this;
        }

        /**
         * <p>The message ID or tool invoke ID associated with the encrypted value.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-1</p>
         */
        public Builder entityId(String entityId) {
            this.entityId = entityId;
            return this;
        }

        /**
         * <p>The event data in the raw event wrapper.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;status&quot;:&quot;completed&quot;}</p>
         */
        public Builder event(Object event) {
            this.event = event;
            return this;
        }

        /**
         * <p>The tool invoke list.</p>
         */
        public Builder functionCall(java.util.List<FunctionCall> functionCall) {
            this.functionCall = functionCall;
            return this;
        }

        /**
         * <p>The input information carried by the run start event.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;messages&quot;:[{&quot;id&quot;:&quot;u1&quot;,&quot;role&quot;:&quot;user&quot;,&quot;content&quot;:&quot;Hello&quot;}]}</p>
         */
        public Builder input(Object input) {
            this.input = input;
            return this;
        }

        /**
         * <p>The description of the error event.</p>
         * 
         * <strong>example:</strong>
         * <p>The session is temporarily unavailable</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the message associated with the current event.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-1</p>
         */
        public Builder messageId(String messageId) {
            this.messageId = messageId;
            return this;
        }

        /**
         * <p>The array of messages in the message snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;id&quot;:&quot;u1&quot;,&quot;role&quot;:&quot;user&quot;,&quot;content&quot;:&quot;Hello&quot;}]</p>
         */
        public Builder messages(Object messages) {
            this.messages = messages;
            return this;
        }

        /**
         * <p>The name of the custom event or subtask.</p>
         * 
         * <strong>example:</strong>
         * <p>instance_check</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The end status and related information of the current run.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;success&quot;}</p>
         */
        public Builder outcome(Object outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * <p>The parent ID. This field exists only when the message is generated by a sub-agent, and its value is the sub-agent ID.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder parentId(String parentId) {
            this.parentId = parentId;
            return this;
        }

        /**
         * <p>The ID of the parent message that initiated the current tool invoke or subtask.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-1</p>
         */
        public Builder parentMessageId(String parentMessageId) {
            this.parentMessageId = parentMessageId;
            return this;
        }

        /**
         * <p>The ID of the parent run.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440001</p>
         */
        public Builder parentRunId(String parentRunId) {
            this.parentRunId = parentRunId;
            return this;
        }

        /**
         * <p>The run ID of the parent sub-agent.</p>
         * 
         * <strong>example:</strong>
         * <p>sub-1</p>
         */
        public Builder parentSubagentRunId(String parentSubagentRunId) {
            this.parentSubagentRunId = parentSubagentRunId;
            return this;
        }

        /**
         * <p>The tool invoke ID that initiated the current subtask.</p>
         * 
         * <strong>example:</strong>
         * <p>call-1</p>
         */
        public Builder parentToolCallId(String parentToolCallId) {
            this.parentToolCallId = parentToolCallId;
            return this;
        }

        /**
         * <p>The array of JSON Patch operations that sequentially update the content of the activity card.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;op&quot;:&quot;replace&quot;,&quot;path&quot;:&quot;/questions/0&quot;,&quot;value&quot;:&quot;How do I view bills?&quot;}]</p>
         */
        public Builder patch(Object patch) {
            this.patch = patch;
            return this;
        }

        /**
         * <p>The cloud service type.</p>
         * 
         * <strong>example:</strong>
         * <p>polardb</p>
         */
        public Builder product(String product) {
            this.product = product;
            return this;
        }

        /**
         * <p>The query ID. This value is the same as the QueryId request parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-xxxxxxxxxxxx</p>
         */
        public Builder queryId(String queryId) {
            this.queryId = queryId;
            return this;
        }

        /**
         * <p>The supplementary information attached to the event, which may include the tool execution status.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;toolState&quot;:&quot;success&quot;}</p>
         */
        public Builder rawEvent(Object rawEvent) {
            this.rawEvent = rawEvent;
            return this;
        }

        /**
         * <p>The model reasoning content.</p>
         * 
         * <strong>example:</strong>
         * <p>The user wants to know if there are any abnormalities, so I should first</p>
         */
        public Builder reasoningContent(String reasoningContent) {
            this.reasoningContent = reasoningContent;
            return this;
        }

        /**
         * <p>Specifies whether to replace the existing activity content with a new snapshot. A value of true indicates that the content is replaced.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder replace(Boolean replace) {
            this.replace = replace;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>7172BECE-588A-5961-8126-C216E16B****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The result data carried by the run or subtask end event.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;status&quot;:&quot;completed&quot;}</p>
         */
        public Builder result(Object result) {
            this.result = result;
            return this;
        }

        /**
         * <p>The sender role of the current message.</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        public Builder role(String role) {
            this.role = role;
            return this;
        }

        /**
         * <p>The run ID of the current conversation turn, which corresponds to the QueryId.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440002</p>
         */
        public Builder runId(String runId) {
            this.runId = runId;
            return this;
        }

        /**
         * <p>The sequence number of the event within the current turn. This number is used for sorting and resuming interrupted connections.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder sequence(Long sequence) {
            this.sequence = sequence;
            return this;
        }

        /**
         * <p>The session ID. This value is the same as the SessionId request parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-xxxxxxxxxxxx</p>
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The complete snapshot of the current state.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;status&quot;:&quot;running&quot;}</p>
         */
        public Builder snapshot(Object snapshot) {
            this.snapshot = snapshot;
            return this;
        }

        /**
         * <p>The source of the raw event.</p>
         * 
         * <strong>example:</strong>
         * <p>yaochi</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * <p>The name of the current execution step.</p>
         * 
         * <strong>example:</strong>
         * <p>Query instance</p>
         */
        public Builder stepName(String stepName) {
            this.stepName = stepName;
            return this;
        }

        /**
         * <p>The list of sub-agent call information.</p>
         */
        public Builder subAgentCall(java.util.List<SubAgentCall> subAgentCall) {
            this.subAgentCall = subAgentCall;
            return this;
        }

        /**
         * <p>The run ID of the current sub-agent.</p>
         * 
         * <strong>example:</strong>
         * <p>sub-2</p>
         */
        public Builder subagentRunId(String subagentRunId) {
            this.subagentRunId = subagentRunId;
            return this;
        }

        /**
         * <p>The entity type associated with the encrypted value, which can be message or tool-call.</p>
         * 
         * <strong>example:</strong>
         * <p>message</p>
         */
        public Builder subtype(String subtype) {
            this.subtype = subtype;
            return this;
        }

        /**
         * <p>The conversation thread ID, which corresponds to the SessionId.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        public Builder threadId(String threadId) {
            this.threadId = threadId;
            return this;
        }

        /**
         * <p>The timestamp when the event was generated, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797823438000</p>
         */
        public Builder timestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        /**
         * <p>The display title associated with the event.</p>
         * 
         * <strong>example:</strong>
         * <p>Instance query</p>
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * <p>The tool invoke ID, which is used to associate events from the same invoke.</p>
         * 
         * <strong>example:</strong>
         * <p>call-1</p>
         */
        public Builder toolCallId(String toolCallId) {
            this.toolCallId = toolCallId;
            return this;
        }

        /**
         * <p>The name of the called tool.</p>
         * 
         * <strong>example:</strong>
         * <p>search_skills</p>
         */
        public Builder toolCallName(String toolCallName) {
            this.toolCallName = toolCallName;
            return this;
        }

        /**
         * <p>The AG-UI event type. This type is used to determine which fields are included in the current event.</p>
         * 
         * <strong>example:</strong>
         * <p>TEXT_MESSAGE_CONTENT</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The card tool invoke list.</p>
         */
        public Builder uiFunctionCall(java.util.List<UiFunctionCall> uiFunctionCall) {
            this.uiFunctionCall = uiFunctionCall;
            return this;
        }

        /**
         * <p>The model usage information for the current run.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;model&quot;:&quot;example&quot;,&quot;inputTokens&quot;:12,&quot;outputTokens&quot;:8}]</p>
         */
        public Builder usage(Object usage) {
            this.usage = usage;
            return this;
        }

        /**
         * <p>The data carried by the custom event. The format is determined by the event name.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;status&quot;:&quot;running&quot;}</p>
         */
        public Builder value(Object value) {
            this.value = value;
            return this;
        }

        public GetYaoChiAgentResponseBody build() {
            return new GetYaoChiAgentResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetYaoChiAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetYaoChiAgentResponseBody</p>
     */
    public static class FunctionCall extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Arguments")
        private String arguments;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private FunctionCall(Builder builder) {
            this.arguments = builder.arguments;
            this.id = builder.id;
            this.name = builder.name;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FunctionCall create() {
            return builder().build();
        }

        /**
         * @return arguments
         */
        public String getArguments() {
            return this.arguments;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String arguments; 
            private String id; 
            private String name; 
            private String status; 

            private Builder() {
            } 

            private Builder(FunctionCall model) {
                this.arguments = model.arguments;
                this.id = model.id;
                this.name = model.name;
                this.status = model.status;
            } 

            /**
             * <p>The arguments of the called tool.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;arg&quot;: &quot;xxx&quot;}</p>
             */
            public Builder arguments(String arguments) {
                this.arguments = arguments;
                return this;
            }

            /**
             * <p>The tool ID.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the called tool.</p>
             * 
             * <strong>example:</strong>
             * <p>sqlReview</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The tool invoke status.</p>
             * 
             * <strong>example:</strong>
             * <p>RUNNING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public FunctionCall build() {
                return new FunctionCall(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetYaoChiAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetYaoChiAgentResponseBody</p>
     */
    public static class SubAgentCall extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SubAgentId")
        private String subAgentId;

        @com.aliyun.core.annotation.NameInMap("SubAgentName")
        private String subAgentName;

        private SubAgentCall(Builder builder) {
            this.status = builder.status;
            this.subAgentId = builder.subAgentId;
            this.subAgentName = builder.subAgentName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SubAgentCall create() {
            return builder().build();
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return subAgentId
         */
        public String getSubAgentId() {
            return this.subAgentId;
        }

        /**
         * @return subAgentName
         */
        public String getSubAgentName() {
            return this.subAgentName;
        }

        public static final class Builder {
            private String status; 
            private String subAgentId; 
            private String subAgentName; 

            private Builder() {
            } 

            private Builder(SubAgentCall model) {
                this.status = model.status;
                this.subAgentId = model.subAgentId;
                this.subAgentName = model.subAgentName;
            } 

            /**
             * <p>The status of the sub-agent.</p>
             * 
             * <strong>example:</strong>
             * <p>running</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The sub-agent ID.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder subAgentId(String subAgentId) {
                this.subAgentId = subAgentId;
                return this;
            }

            /**
             * <p>The name of the sub-agent.</p>
             * 
             * <strong>example:</strong>
             * <p>XX Agent</p>
             */
            public Builder subAgentName(String subAgentName) {
                this.subAgentName = subAgentName;
                return this;
            }

            public SubAgentCall build() {
                return new SubAgentCall(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetYaoChiAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetYaoChiAgentResponseBody</p>
     */
    public static class UiFunctionCall extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ArgsText")
        private String argsText;

        @com.aliyun.core.annotation.NameInMap("ToolName")
        private String toolName;

        private UiFunctionCall(Builder builder) {
            this.argsText = builder.argsText;
            this.toolName = builder.toolName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UiFunctionCall create() {
            return builder().build();
        }

        /**
         * @return argsText
         */
        public String getArgsText() {
            return this.argsText;
        }

        /**
         * @return toolName
         */
        public String getToolName() {
            return this.toolName;
        }

        public static final class Builder {
            private String argsText; 
            private String toolName; 

            private Builder() {
            } 

            private Builder(UiFunctionCall model) {
                this.argsText = model.argsText;
                this.toolName = model.toolName;
            } 

            /**
             * <p>The arguments for the card tool.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;arg&quot;: &quot;xxx&quot;}</p>
             */
            public Builder argsText(String argsText) {
                this.argsText = argsText;
                return this;
            }

            /**
             * <p>The name of the card tool.</p>
             * 
             * <strong>example:</strong>
             * <p>card</p>
             */
            public Builder toolName(String toolName) {
                this.toolName = toolName;
                return this;
            }

            public UiFunctionCall build() {
                return new UiFunctionCall(this);
            } 

        } 

    }
}
