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
 * {@link GetConversationMessagesResponseBody} extends {@link TeaModel}
 *
 * <p>GetConversationMessagesResponseBody</p>
 */
public class GetConversationMessagesResponseBody extends TeaModel {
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

    private GetConversationMessagesResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetConversationMessagesResponseBody create() {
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

        private Builder(GetConversationMessagesResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The conversation message history and pagination information.</p>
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
         * <p>The request ID, which uniquely identifies the request and can be used for troubleshooting and log correlation.</p>
         * 
         * <strong>example:</strong>
         * <p>A3F5B7C9-1D2E-4F6A-8B9C-0D1E2F3A4B5C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetConversationMessagesResponseBody build() {
            return new GetConversationMessagesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetConversationMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>GetConversationMessagesResponseBody</p>
     */
    public static class ExecutionError extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("requestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("retryable")
        private Boolean retryable;

        private ExecutionError(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
            this.requestId = builder.requestId;
            this.retryable = builder.retryable;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExecutionError create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return retryable
         */
        public Boolean getRetryable() {
            return this.retryable;
        }

        public static final class Builder {
            private String code; 
            private String message; 
            private String requestId; 
            private Boolean retryable; 

            private Builder() {
            } 

            private Builder(ExecutionError model) {
                this.code = model.code;
                this.message = model.message;
                this.requestId = model.requestId;
                this.retryable = model.retryable;
            } 

            /**
             * <p>The public error code of the system task execution, which can be used to distinguish timeouts from other execution failures.</p>
             * 
             * <strong>example:</strong>
             * <p>AGENT_EXECUTION_FAILED</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The cause of the failure that can be displayed to the user.</p>
             * 
             * <strong>example:</strong>
             * <p>This analysis could not be completed. Please try again later.</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The original request ID of the system task execution, which can be used to locate the failure.</p>
             * 
             * <strong>example:</strong>
             * <p>ma-exec-01jf8t2k6z1r3h5n7q9xb2cd4e</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>Specifies whether the failed system task can be retried.</p>
             */
            public Builder retryable(Boolean retryable) {
                this.retryable = retryable;
                return this;
            }

            public ExecutionError build() {
                return new ExecutionError(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConversationMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>GetConversationMessagesResponseBody</p>
     */
    public static class Blocks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("data")
        private java.util.Map<String, ?> data;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("source")
        private java.util.Map<String, ?> source;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Blocks(Builder builder) {
            this.content = builder.content;
            this.data = builder.data;
            this.id = builder.id;
            this.role = builder.role;
            this.source = builder.source;
            this.status = builder.status;
            this.title = builder.title;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Blocks create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return data
         */
        public java.util.Map<String, ?> getData() {
            return this.data;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return source
         */
        public java.util.Map<String, ?> getSource() {
            return this.source;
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
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String content; 
            private java.util.Map<String, ?> data; 
            private String id; 
            private String role; 
            private java.util.Map<String, ?> source; 
            private String status; 
            private String title; 
            private String type; 

            private Builder() {
            } 

            private Builder(Blocks model) {
                this.content = model.content;
                this.data = model.data;
                this.id = model.id;
                this.role = model.role;
                this.source = model.source;
                this.status = model.status;
                this.title = model.title;
                this.type = model.type;
            } 

            /**
             * <p>The text content of the content block.</p>
             * 
             * <strong>example:</strong>
             * <p>Executing SQL query..</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The structured data of the content block, which varies depending on the type. For example, a progress block contains tool references, inputs and outputs, and execution duration, while an action block contains the details of the pending confirmation operation.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;tool&quot;:{&quot;name&quot;:&quot;sql_execute&quot;,&quot;label&quot;:&quot;SQL Execute&quot;,&quot;callId&quot;:&quot;call_9f8e7d6c5b4a39281706f5e4d3c2b1a0&quot;},&quot;input&quot;:{&quot;sql&quot;:&quot;SELECT ds, SUM(amount) AS total FROM sales WHERE ds &gt;= &quot;20260801&quot; GROUP BY ds ORDER BY ds;&quot;},&quot;output&quot;:{&quot;kind&quot;:&quot;json&quot;,&quot;value&quot;:{&quot;rowCount&quot;:30},&quot;truncated&quot;:false},&quot;timing&quot;:{&quot;startedAt&quot;:1756284818000,&quot;finishedAt&quot;:1756284825000,&quot;durationMs&quot;:7000}}</p>
             */
            public Builder data(java.util.Map<String, ?> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The content block ID.</p>
             * 
             * <strong>example:</strong>
             * <p>progress_0123456789abcdef0123456789abcdef</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The role of the message to which the content block belongs, such as assistant.</p>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The source information of the content block, which may include the SQL statement used to generate the block, associated tables, and project name.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;projectName&quot;:&quot;odps_project&quot;,&quot;sql&quot;:&quot;SELECT ds, SUM(amount) AS total FROM sales WHERE ds &gt;= &quot;20260801&quot; GROUP BY ds ORDER BY ds;&quot;,&quot;executionId&quot;:&quot;20260827085338123abcdefg&quot;,&quot;tables&quot;:[&quot;odps_project.sales&quot;],&quot;generatedAt&quot;:1756284818}</p>
             */
            public Builder source(java.util.Map<String, ?> source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The status of the content block. Valid values:</p>
             * <ul>
             * <li>ready: Ready.</li>
             * <li>running: Running.</li>
             * <li>completed: Completed.</li>
             * <li>error: Error.</li>
             * <li>cancelled: Cancelled.</li>
             * <li>required: Pending confirmation.</li>
             * <li>resolved: Resolved.</li>
             * <li>rejected: Rejected.</li>
             * <li>expired: Expired.</li>
             * <li>partial: Partially completed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>completed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The title of the content block.</p>
             * 
             * <strong>example:</strong>
             * <p>Execute SQL query</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The type of the content block. Valid values:</p>
             * <ul>
             * <li>table: Table.</li>
             * <li>progress: Execution progress.</li>
             * <li>reasoning: Reasoning process.</li>
             * <li>action: Pending confirmation operation.</li>
             * <li>agent_handoff: Agent handoff.</li>
             * <li>chart: Chart.</li>
             * <li>dashboard: Dashboard.</li>
             * <li>report: Report.</li>
             * <li>dataset: Dataset.</li>
             * <li>sql: SQL.</li>
             * <li>python: Python.</li>
             * <li>maxframe: MaxFrame.</li>
             * <li>udf: UDF.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>progress</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Blocks build() {
                return new Blocks(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConversationMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>GetConversationMessagesResponseBody</p>
     */
    public static class CommandSelection extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("analysisMode")
        private String analysisMode;

        @com.aliyun.core.annotation.NameInMap("commandId")
        private String commandId;

        @com.aliyun.core.annotation.NameInMap("domainId")
        private String domainId;

        @com.aliyun.core.annotation.NameInMap("skillName")
        private String skillName;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("turnId")
        private String turnId;

        @com.aliyun.core.annotation.NameInMap("workflowDraft")
        private java.util.Map<String, ?> workflowDraft;

        @com.aliyun.core.annotation.NameInMap("workflowExecution")
        private java.util.Map<String, ?> workflowExecution;

        @com.aliyun.core.annotation.NameInMap("workflowId")
        private String workflowId;

        private CommandSelection(Builder builder) {
            this.analysisMode = builder.analysisMode;
            this.commandId = builder.commandId;
            this.domainId = builder.domainId;
            this.skillName = builder.skillName;
            this.status = builder.status;
            this.turnId = builder.turnId;
            this.workflowDraft = builder.workflowDraft;
            this.workflowExecution = builder.workflowExecution;
            this.workflowId = builder.workflowId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CommandSelection create() {
            return builder().build();
        }

        /**
         * @return analysisMode
         */
        public String getAnalysisMode() {
            return this.analysisMode;
        }

        /**
         * @return commandId
         */
        public String getCommandId() {
            return this.commandId;
        }

        /**
         * @return domainId
         */
        public String getDomainId() {
            return this.domainId;
        }

        /**
         * @return skillName
         */
        public String getSkillName() {
            return this.skillName;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return turnId
         */
        public String getTurnId() {
            return this.turnId;
        }

        /**
         * @return workflowDraft
         */
        public java.util.Map<String, ?> getWorkflowDraft() {
            return this.workflowDraft;
        }

        /**
         * @return workflowExecution
         */
        public java.util.Map<String, ?> getWorkflowExecution() {
            return this.workflowExecution;
        }

        /**
         * @return workflowId
         */
        public String getWorkflowId() {
            return this.workflowId;
        }

        public static final class Builder {
            private String analysisMode; 
            private String commandId; 
            private String domainId; 
            private String skillName; 
            private String status; 
            private String turnId; 
            private java.util.Map<String, ?> workflowDraft; 
            private java.util.Map<String, ?> workflowExecution; 
            private String workflowId; 

            private Builder() {
            } 

            private Builder(CommandSelection model) {
                this.analysisMode = model.analysisMode;
                this.commandId = model.commandId;
                this.domainId = model.domainId;
                this.skillName = model.skillName;
                this.status = model.status;
                this.turnId = model.turnId;
                this.workflowDraft = model.workflowDraft;
                this.workflowExecution = model.workflowExecution;
                this.workflowId = model.workflowId;
            } 

            /**
             * <p>The analysis mode for this turn. Valid values:</p>
             * <ul>
             * <li>standard: Standard mode.</li>
             * <li>deep: Deep analysis mode.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder analysisMode(String analysisMode) {
                this.analysisMode = analysisMode;
                return this;
            }

            /**
             * <p>The ID of the selected preset command. This field is not returned if no command is selected.</p>
             * 
             * <strong>example:</strong>
             * <p>task.analyze</p>
             */
            public Builder commandId(String commandId) {
                this.commandId = commandId;
                return this;
            }

            /**
             * <p>The ID of the business domain associated with the command.</p>
             * 
             * <strong>example:</strong>
             * <p>domain-sales</p>
             */
            public Builder domainId(String domainId) {
                this.domainId = domainId;
                return this;
            }

            /**
             * <p>The name of the skill associated with the command.</p>
             * 
             * <strong>example:</strong>
             * <p>sales-analysis</p>
             */
            public Builder skillName(String skillName) {
                this.skillName = skillName;
                return this;
            }

            /**
             * <p>The command selection status. Valid values:</p>
             * <ul>
             * <li>accepted: Accepted.</li>
             * <li>activated: Activated.</li>
             * <li>rejected: Rejected.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>activated</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the turn to which the command selection belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
             */
            public Builder turnId(String turnId) {
                this.turnId = turnId;
                return this;
            }

            /**
             * <p>The workflow plan draft saved for the current conversation turn. The plan field contains the collected configurations, the missing field lists the parameters that still need to be supplemented, and the planVersion field identifies the saved plan version.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;workflowId&quot;:&quot;text-dedup&quot;,&quot;stage&quot;:&quot;plan&quot;,&quot;plan&quot;:{&quot;project&quot;:&quot;demo_project&quot;,&quot;schema&quot;:&quot;default&quot;,&quot;mode&quot;:&quot;training&quot;},&quot;missing&quot;:[&quot;table&quot;,&quot;id&quot;,&quot;text&quot;],&quot;planVersion&quot;:&quot;pv-example&quot;}</p>
             */
            public Builder workflowDraft(java.util.Map<String, ?> workflowDraft) {
                this.workflowDraft = workflowDraft;
                return this;
            }

            /**
             * <p>The workflow execution information for the current conversation turn. The executionId field identifies this execution, the planVersion field associates the plan used, the action field indicates the executed operation, and the status field indicates whether the execution is accepted, started, or succeeded.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;executionId&quot;:&quot;run-0123456789abcdef0123456789abcdef&quot;,&quot;planVersion&quot;:&quot;pv-example&quot;,&quot;action&quot;:&quot;sample&quot;,&quot;status&quot;:&quot;started&quot;}</p>
             */
            public Builder workflowExecution(java.util.Map<String, ?> workflowExecution) {
                this.workflowExecution = workflowExecution;
                return this;
            }

            /**
             * <p>The ID of the Solutions workflow associated with the command.</p>
             * 
             * <strong>example:</strong>
             * <p>wf-sales-review</p>
             */
            public Builder workflowId(String workflowId) {
                this.workflowId = workflowId;
                return this;
            }

            public CommandSelection build() {
                return new CommandSelection(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConversationMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>GetConversationMessagesResponseBody</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("answerPresentation")
        private java.util.Map<String, ?> answerPresentation;

        @com.aliyun.core.annotation.NameInMap("blocks")
        private java.util.List<Blocks> blocks;

        @com.aliyun.core.annotation.NameInMap("commandSelection")
        private CommandSelection commandSelection;

        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("timeline")
        private java.util.List<java.util.Map<String, ?>> timeline;

        @com.aliyun.core.annotation.NameInMap("turnId")
        private String turnId;

        @com.aliyun.core.annotation.NameInMap("workflowResult")
        private java.util.Map<String, ?> workflowResult;

        @com.aliyun.core.annotation.NameInMap("workflowResultVersion")
        private Integer workflowResultVersion;

        private Messages(Builder builder) {
            this.answerPresentation = builder.answerPresentation;
            this.blocks = builder.blocks;
            this.commandSelection = builder.commandSelection;
            this.content = builder.content;
            this.createdAt = builder.createdAt;
            this.id = builder.id;
            this.projectName = builder.projectName;
            this.role = builder.role;
            this.status = builder.status;
            this.timeline = builder.timeline;
            this.turnId = builder.turnId;
            this.workflowResult = builder.workflowResult;
            this.workflowResultVersion = builder.workflowResultVersion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Messages create() {
            return builder().build();
        }

        /**
         * @return answerPresentation
         */
        public java.util.Map<String, ?> getAnswerPresentation() {
            return this.answerPresentation;
        }

        /**
         * @return blocks
         */
        public java.util.List<Blocks> getBlocks() {
            return this.blocks;
        }

        /**
         * @return commandSelection
         */
        public CommandSelection getCommandSelection() {
            return this.commandSelection;
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return timeline
         */
        public java.util.List<java.util.Map<String, ?>> getTimeline() {
            return this.timeline;
        }

        /**
         * @return turnId
         */
        public String getTurnId() {
            return this.turnId;
        }

        /**
         * @return workflowResult
         */
        public java.util.Map<String, ?> getWorkflowResult() {
            return this.workflowResult;
        }

        /**
         * @return workflowResultVersion
         */
        public Integer getWorkflowResultVersion() {
            return this.workflowResultVersion;
        }

        public static final class Builder {
            private java.util.Map<String, ?> answerPresentation; 
            private java.util.List<Blocks> blocks; 
            private CommandSelection commandSelection; 
            private String content; 
            private String createdAt; 
            private String id; 
            private String projectName; 
            private String role; 
            private String status; 
            private java.util.List<java.util.Map<String, ?>> timeline; 
            private String turnId; 
            private java.util.Map<String, ?> workflowResult; 
            private Integer workflowResultVersion; 

            private Builder() {
            } 

            private Builder(Messages model) {
                this.answerPresentation = model.answerPresentation;
                this.blocks = model.blocks;
                this.commandSelection = model.commandSelection;
                this.content = model.content;
                this.createdAt = model.createdAt;
                this.id = model.id;
                this.projectName = model.projectName;
                this.role = model.role;
                this.status = model.status;
                this.timeline = model.timeline;
                this.turnId = model.turnId;
                this.workflowResult = model.workflowResult;
                this.workflowResultVersion = model.workflowResultVersion;
            } 

            /**
             * <p>The presentation snapshot of the final reply, which includes segmented content and reference information used to render the final answer.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;version&quot;:1,&quot;answerId&quot;:&quot;answer:9f8e7d6c5b4a39281706f5e4d3c2b1a0&quot;,&quot;revision&quot;:1,&quot;status&quot;:&quot;completed&quot;,&quot;segments&quot;:[{&quot;id&quot;:&quot;answer:9f8e7d6c5b4a39281706f5e4d3c2b1a0:0&quot;,&quot;type&quot;:&quot;markdown&quot;,&quot;text&quot;:&quot;The analysis of sales trends over the past 30 days is as follows.\n\n&quot;},{&quot;id&quot;:&quot;answer:9f8e7d6c5b4a39281706f5e4d3c2b1a0:1&quot;,&quot;type&quot;:&quot;artifact_ref&quot;,&quot;state&quot;:&quot;resolved&quot;,&quot;title&quot;:&quot;Sales Trend Analysis Report for the Past 30 Days&quot;,&quot;artifactId&quot;:&quot;01J5ZKQ8M7N2P4R6T8V0W2X4Y6&quot;,&quot;blockId&quot;:&quot;report_0123456789abcdef0123456789abcdef&quot;,&quot;sha256&quot;:&quot;a1b2c3d4e5f60718293a4b5c6d7e8f90123456789abcdef0123456789abcdef0&quot;}]}</p>
             */
            public Builder answerPresentation(java.util.Map<String, ?> answerPresentation) {
                this.answerPresentation = answerPresentation;
                return this;
            }

            /**
             * <p>The list of structured content blocks of the message, which carry the reasoning process, execution progress, pending confirmation operations, and analysis artifacts.</p>
             */
            public Builder blocks(java.util.List<Blocks> blocks) {
                this.blocks = blocks;
                return this;
            }

            /**
             * <p>The task command and display status selected by the server for this turn, which is used to restore the task entry point during history playback.</p>
             */
            public Builder commandSelection(CommandSelection commandSelection) {
                this.commandSelection = commandSelection;
                return this;
            }

            /**
             * <p>The text content of the message.</p>
             * 
             * <strong>example:</strong>
             * <p>The analysis of sales trends over the past 30 days is complete. See the chart below for the results</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The time when the message was created. The time is displayed in UTC and follows the RFC 3339 format, such as 2026-08-27T08:53:38.000Z.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-27T08:53:38.000Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The message ID.</p>
             * 
             * <strong>example:</strong>
             * <p>msg_assistant_0123456789abcdef0123456789abcdef</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the MaxCompute project associated with the message. This field is an empty string if no project is associated.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The role of the message. Valid values:</p>
             * <ul>
             * <li>user: User message.</li>
             * <li>assistant: Agent reply.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The status of the message. Valid values:</p>
             * <ul>
             * <li>running: Generating.</li>
             * <li>completed: Completed.</li>
             * <li>failed: Failed.</li>
             * <li>cancelled: Cancelled.</li>
             * <li>partial: Partially completed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>completed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The list of message timeline entries, which record text snippets and content block references in chronological order to restore the complete display of the message.</p>
             */
            public Builder timeline(java.util.List<java.util.Map<String, ?>> timeline) {
                this.timeline = timeline;
                return this;
            }

            /**
             * <p>The ID of the turn to which the message belongs. Messages generated by the same request share the same turn.</p>
             * 
             * <strong>example:</strong>
             * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
             */
            public Builder turnId(String turnId) {
                this.turnId = turnId;
                return this;
            }

            /**
             * <p>The workflow stage results associated with the current message. The workflowId field identifies the workflow, and the stage field identifies the stage. The remaining fields are determined by the workflow and stage. For example, text deduplication returns the collected configurations and the parameters that still need to be supplemented during the planning stage.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;workflowId&quot;:&quot;text-dedup&quot;,&quot;stage&quot;:&quot;plan&quot;,&quot;plan&quot;:{&quot;project&quot;:&quot;demo_project&quot;,&quot;schema&quot;:&quot;default&quot;,&quot;mode&quot;:&quot;training&quot;},&quot;missing&quot;:[&quot;table&quot;,&quot;id&quot;,&quot;text&quot;]}</p>
             */
            public Builder workflowResult(java.util.Map<String, ?> workflowResult) {
                this.workflowResult = workflowResult;
                return this;
            }

            /**
             * <p>The data format version of the workflow results, which is used to parse workflowResult. The current version is 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder workflowResultVersion(Integer workflowResultVersion) {
                this.workflowResultVersion = workflowResultVersion;
                return this;
            }

            public Messages build() {
                return new Messages(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConversationMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>GetConversationMessagesResponseBody</p>
     */
    public static class RunRefresh extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("refreshedRunIds")
        private java.util.List<String> refreshedRunIds;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("unconfirmedRunIds")
        private java.util.List<String> unconfirmedRunIds;

        private RunRefresh(Builder builder) {
            this.refreshedRunIds = builder.refreshedRunIds;
            this.status = builder.status;
            this.unconfirmedRunIds = builder.unconfirmedRunIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RunRefresh create() {
            return builder().build();
        }

        /**
         * @return refreshedRunIds
         */
        public java.util.List<String> getRefreshedRunIds() {
            return this.refreshedRunIds;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return unconfirmedRunIds
         */
        public java.util.List<String> getUnconfirmedRunIds() {
            return this.unconfirmedRunIds;
        }

        public static final class Builder {
            private java.util.List<String> refreshedRunIds; 
            private String status; 
            private java.util.List<String> unconfirmedRunIds; 

            private Builder() {
            } 

            private Builder(RunRefresh model) {
                this.refreshedRunIds = model.refreshedRunIds;
                this.status = model.status;
                this.unconfirmedRunIds = model.unconfirmedRunIds;
            } 

            /**
             * <p>The list of IDs of the runs that were successfully refreshed. A maximum of five IDs are returned.</p>
             */
            public Builder refreshedRunIds(java.util.List<String> refreshedRunIds) {
                this.refreshedRunIds = refreshedRunIds;
                return this;
            }

            /**
             * <p>The refresh status. Valid values:</p>
             * <ul>
             * <li>refreshed: Refreshed.</li>
             * <li>partial: Partially refreshed.</li>
             * <li>unconfirmed: Unconfirmed.</li>
             * <li>not_needed: No refresh needed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>refreshed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The list of IDs of the runs whose latest status could not be confirmed. A maximum of five IDs are returned.</p>
             */
            public Builder unconfirmedRunIds(java.util.List<String> unconfirmedRunIds) {
                this.unconfirmedRunIds = unconfirmedRunIds;
                return this;
            }

            public RunRefresh build() {
                return new RunRefresh(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConversationMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>GetConversationMessagesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("executionError")
        private ExecutionError executionError;

        @com.aliyun.core.annotation.NameInMap("maxResults")
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("messages")
        private java.util.List<Messages> messages;

        @com.aliyun.core.annotation.NameInMap("nextToken")
        private String nextToken;

        @com.aliyun.core.annotation.NameInMap("runRefresh")
        private RunRefresh runRefresh;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Data(Builder builder) {
            this.executionError = builder.executionError;
            this.maxResults = builder.maxResults;
            this.messages = builder.messages;
            this.nextToken = builder.nextToken;
            this.runRefresh = builder.runRefresh;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return executionError
         */
        public ExecutionError getExecutionError() {
            return this.executionError;
        }

        /**
         * @return maxResults
         */
        public Integer getMaxResults() {
            return this.maxResults;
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
         * @return runRefresh
         */
        public RunRefresh getRunRefresh() {
            return this.runRefresh;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private ExecutionError executionError; 
            private Integer maxResults; 
            private java.util.List<Messages> messages; 
            private String nextToken; 
            private RunRefresh runRefresh; 
            private String status; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.executionError = model.executionError;
                this.maxResults = model.maxResults;
                this.messages = model.messages;
                this.nextToken = model.nextToken;
                this.runRefresh = model.runRefresh;
                this.status = model.status;
            } 

            /**
             * <p>The public failure information of the execution when reading a shared system scheduled task conversation.</p>
             */
            public Builder executionError(ExecutionError executionError) {
                this.executionError = executionError;
                return this;
            }

            /**
             * <p>The maximum number of entries to return for this request.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>The list of messages, sorted by creation time.</p>
             */
            public Builder messages(java.util.List<Messages> messages) {
                this.messages = messages;
                return this;
            }

            /**
             * <p>The pagination token for the next page. An empty string indicates that no more data is available.</p>
             * 
             * <strong>example:</strong>
             * <p>eyJvZmZzZXQiOjUwfQ==</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            /**
             * <p>The refresh results of the analysis runs for this read operation. This field is returned only when the refreshRuns request parameter is set to true. It indicates the freshness of the refresh for this read operation and does not represent the execution results of the analysis jobs themselves.</p>
             */
            public Builder runRefresh(RunRefresh runRefresh) {
                this.runRefresh = runRefresh;
                return this;
            }

            /**
             * <p>The current status of the conversation. Valid values:</p>
             * <ul>
             * <li>idle: Idle.</li>
             * <li>running: Running.</li>
             * <li>waiting_approval: Waiting for confirmation.</li>
             * <li>completed: Completed.</li>
             * <li>failed: Failed.</li>
             * <li>cancelled: Cancelled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>idle</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
