// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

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
 * {@link StreamAgentEventsResponseBody} extends {@link TeaModel}
 *
 * <p>StreamAgentEventsResponseBody</p>
 */
public class StreamAgentEventsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Content")
    private java.util.List<AgentEventContent> content;

    @com.aliyun.core.annotation.NameInMap("ContentType")
    private String contentType;

    @com.aliyun.core.annotation.NameInMap("Delta")
    private Delta delta;

    @com.aliyun.core.annotation.NameInMap("EventId")
    private String eventId;

    @com.aliyun.core.annotation.NameInMap("FileId")
    private String fileId;

    @com.aliyun.core.annotation.NameInMap("Input")
    private String input;

    @com.aliyun.core.annotation.NameInMap("IsError")
    private Boolean isError;

    @com.aliyun.core.annotation.NameInMap("McpToolUseId")
    private String mcpToolUseId;

    @com.aliyun.core.annotation.NameInMap("ModelRequestStartId")
    private String modelRequestStartId;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("OriginalFilename")
    private String originalFilename;

    @com.aliyun.core.annotation.NameInMap("ProcessedTime")
    private Long processedTime;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Size")
    private Long size;

    @com.aliyun.core.annotation.NameInMap("SkillPath")
    private String skillPath;

    @com.aliyun.core.annotation.NameInMap("StopReason")
    private AgentEventStopReason stopReason;

    @com.aliyun.core.annotation.NameInMap("ToolUseId")
    private String toolUseId;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private StreamAgentEventsResponseBody(Builder builder) {
        this.content = builder.content;
        this.contentType = builder.contentType;
        this.delta = builder.delta;
        this.eventId = builder.eventId;
        this.fileId = builder.fileId;
        this.input = builder.input;
        this.isError = builder.isError;
        this.mcpToolUseId = builder.mcpToolUseId;
        this.modelRequestStartId = builder.modelRequestStartId;
        this.name = builder.name;
        this.originalFilename = builder.originalFilename;
        this.processedTime = builder.processedTime;
        this.requestId = builder.requestId;
        this.size = builder.size;
        this.skillPath = builder.skillPath;
        this.stopReason = builder.stopReason;
        this.toolUseId = builder.toolUseId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StreamAgentEventsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return content
     */
    public java.util.List<AgentEventContent> getContent() {
        return this.content;
    }

    /**
     * @return contentType
     */
    public String getContentType() {
        return this.contentType;
    }

    /**
     * @return delta
     */
    public Delta getDelta() {
        return this.delta;
    }

    /**
     * @return eventId
     */
    public String getEventId() {
        return this.eventId;
    }

    /**
     * @return fileId
     */
    public String getFileId() {
        return this.fileId;
    }

    /**
     * @return input
     */
    public String getInput() {
        return this.input;
    }

    /**
     * @return isError
     */
    public Boolean getIsError() {
        return this.isError;
    }

    /**
     * @return mcpToolUseId
     */
    public String getMcpToolUseId() {
        return this.mcpToolUseId;
    }

    /**
     * @return modelRequestStartId
     */
    public String getModelRequestStartId() {
        return this.modelRequestStartId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return originalFilename
     */
    public String getOriginalFilename() {
        return this.originalFilename;
    }

    /**
     * @return processedTime
     */
    public Long getProcessedTime() {
        return this.processedTime;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return size
     */
    public Long getSize() {
        return this.size;
    }

    /**
     * @return skillPath
     */
    public String getSkillPath() {
        return this.skillPath;
    }

    /**
     * @return stopReason
     */
    public AgentEventStopReason getStopReason() {
        return this.stopReason;
    }

    /**
     * @return toolUseId
     */
    public String getToolUseId() {
        return this.toolUseId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private java.util.List<AgentEventContent> content; 
        private String contentType; 
        private Delta delta; 
        private String eventId; 
        private String fileId; 
        private String input; 
        private Boolean isError; 
        private String mcpToolUseId; 
        private String modelRequestStartId; 
        private String name; 
        private String originalFilename; 
        private Long processedTime; 
        private String requestId; 
        private Long size; 
        private String skillPath; 
        private AgentEventStopReason stopReason; 
        private String toolUseId; 
        private String type; 

        private Builder() {
        } 

        private Builder(StreamAgentEventsResponseBody model) {
            this.content = model.content;
            this.contentType = model.contentType;
            this.delta = model.delta;
            this.eventId = model.eventId;
            this.fileId = model.fileId;
            this.input = model.input;
            this.isError = model.isError;
            this.mcpToolUseId = model.mcpToolUseId;
            this.modelRequestStartId = model.modelRequestStartId;
            this.name = model.name;
            this.originalFilename = model.originalFilename;
            this.processedTime = model.processedTime;
            this.requestId = model.requestId;
            this.size = model.size;
            this.skillPath = model.skillPath;
            this.stopReason = model.stopReason;
            this.toolUseId = model.toolUseId;
            this.type = model.type;
        } 

        /**
         * <p>The list of message content blocks.</p>
         */
        public Builder content(java.util.List<AgentEventContent> content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The content type of the file. This field is returned only for file-related events.</p>
         * 
         * <strong>example:</strong>
         * <p>application/pdf</p>
         */
        public Builder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        /**
         * <p>The incremental output content.</p>
         */
        public Builder delta(Delta delta) {
            this.delta = delta;
            return this;
        }

        /**
         * <p>The event ID.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_00***2gh8</p>
         */
        public Builder eventId(String eventId) {
            this.eventId = eventId;
            return this;
        }

        /**
         * <p>The file ID. This field is returned only for file-related events.</p>
         * 
         * <strong>example:</strong>
         * <p>file_01***0565</p>
         */
        public Builder fileId(String fileId) {
            this.fileId = fileId;
            return this;
        }

        /**
         * <p>The parameters for the tool invocation in JSON string format. This field is returned only for tool invocation events.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;command&quot;:&quot;aliyun hbr DescribeRegions&quot;}</p>
         */
        public Builder input(String input) {
            this.input = input;
            return this;
        }

        /**
         * <p>Specifies whether an error occurred during tool execution. This field is returned only for tool result events.</p>
         */
        public Builder isError(Boolean isError) {
            this.isError = isError;
            return this;
        }

        /**
         * <p>The ID of the MCP tool invocation. This field is returned only for MCP tool invocation events.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_01***d914</p>
         */
        public Builder mcpToolUseId(String mcpToolUseId) {
            this.mcpToolUseId = mcpToolUseId;
            return this;
        }

        /**
         * <p>The ID of the associated model_request_start event. This field is returned only for span.model_request_end events.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_01***d914</p>
         */
        public Builder modelRequestStartId(String modelRequestStartId) {
            this.modelRequestStartId = modelRequestStartId;
            return this;
        }

        /**
         * <p>The name of the tool. This field is returned only for tool invocation events.</p>
         * 
         * <strong>example:</strong>
         * <p>Bash</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The original file name. This field is returned only for file-related events.</p>
         * 
         * <strong>example:</strong>
         * <p>report.pdf</p>
         */
        public Builder originalFilename(String originalFilename) {
            this.originalFilename = originalFilename;
            return this;
        }

        /**
         * <p>The time when the event was processed. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1764835200</p>
         */
        public Builder processedTime(Long processedTime) {
            this.processedTime = processedTime;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>700683DE-***-7DF9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The size of the file in bytes. This field is returned only for file-related events.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        public Builder size(Long size) {
            this.size = size;
            return this;
        }

        /**
         * <p>The logical path of the skill. The format is skill name or skill name/document name, such as alibabacloud-hbr-assistant/ecs_file_backup_standard_edition. This field is returned only for events that read skill documents.</p>
         * 
         * <strong>example:</strong>
         * <p>alibabacloud-cloudbackup-skill/ecs_file_backup_standard_edition</p>
         */
        public Builder skillPath(String skillPath) {
            this.skillPath = skillPath;
            return this;
        }

        /**
         * <p>The stop reason object. Valid values for the type field: end_turn (normal end), requires_action (waiting for user response), max_tokens (maximum length reached), max_turns (maximum turns reached), cancelled (cancelled), error (execution error), retries_exhausted (retries exhausted), and budget_reached (budget limit reached).</p>
         */
        public Builder stopReason(AgentEventStopReason stopReason) {
            this.stopReason = stopReason;
            return this;
        }

        /**
         * <p>The ID of the tool invocation. This field is returned only for tool invocation events.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_00***2gh8</p>
         */
        public Builder toolUseId(String toolUseId) {
            this.toolUseId = toolUseId;
            return this;
        }

        /**
         * <p>The event type. Valid values: user.message (user message), text (agent reply), tool_use (tool invocation), tool_result (tool execution result), session.status_idle (session idle), and session.status_running (session running).</p>
         * 
         * <strong>example:</strong>
         * <p>user.message</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public StreamAgentEventsResponseBody build() {
            return new StreamAgentEventsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link StreamAgentEventsResponseBody} extends {@link TeaModel}
     *
     * <p>StreamAgentEventsResponseBody</p>
     */
    public static class Delta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Content")
        private AgentEventContent content;

        private Delta(Builder builder) {
            this.content = builder.content;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Delta create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public AgentEventContent getContent() {
            return this.content;
        }

        public static final class Builder {
            private AgentEventContent content; 

            private Builder() {
            } 

            private Builder(Delta model) {
                this.content = model.content;
            } 

            /**
             * <p>The message content block. The type field indicates the content block type, such as text for a text block, and the text field contains the text content.</p>
             */
            public Builder content(AgentEventContent content) {
                this.content = content;
                return this;
            }

            public Delta build() {
                return new Delta(this);
            } 

        } 

    }
}
