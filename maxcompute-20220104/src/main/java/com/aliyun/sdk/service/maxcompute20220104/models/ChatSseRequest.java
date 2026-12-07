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
 * {@link ChatSseRequest} extends {@link RequestModel}
 *
 * <p>ChatSseRequest</p>
 */
public class ChatSseRequest extends Request {
    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("AkProven")
    private String akProven;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("agentType")
    private String agentType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("analysisMode")
    private String analysisMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("analysisRunId")
    private String analysisRunId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("chatId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String chatId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("commandId")
    private String commandId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dashboardContext")
    private String dashboardContext;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("projectName")
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("projectSchemaModel")
    private String projectSchemaModel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("prompt")
    private String prompt;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("reportOnCompletion")
    private Boolean reportOnCompletion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schemaName")
    private String schemaName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("semanticPackId")
    private String semanticPackId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("source")
    private String source;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workflowRequest")
    private String workflowRequest;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("x-acs-accept-language")
    private String xAcsAcceptLanguage;

    private ChatSseRequest(Builder builder) {
        super(builder);
        this.akProven = builder.akProven;
        this.agentType = builder.agentType;
        this.analysisMode = builder.analysisMode;
        this.analysisRunId = builder.analysisRunId;
        this.chatId = builder.chatId;
        this.commandId = builder.commandId;
        this.dashboardContext = builder.dashboardContext;
        this.projectName = builder.projectName;
        this.projectSchemaModel = builder.projectSchemaModel;
        this.prompt = builder.prompt;
        this.reportOnCompletion = builder.reportOnCompletion;
        this.schemaName = builder.schemaName;
        this.semanticPackId = builder.semanticPackId;
        this.source = builder.source;
        this.workflowRequest = builder.workflowRequest;
        this.xAcsAcceptLanguage = builder.xAcsAcceptLanguage;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChatSseRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return akProven
     */
    public String getAkProven() {
        return this.akProven;
    }

    /**
     * @return agentType
     */
    public String getAgentType() {
        return this.agentType;
    }

    /**
     * @return analysisMode
     */
    public String getAnalysisMode() {
        return this.analysisMode;
    }

    /**
     * @return analysisRunId
     */
    public String getAnalysisRunId() {
        return this.analysisRunId;
    }

    /**
     * @return chatId
     */
    public String getChatId() {
        return this.chatId;
    }

    /**
     * @return commandId
     */
    public String getCommandId() {
        return this.commandId;
    }

    /**
     * @return dashboardContext
     */
    public String getDashboardContext() {
        return this.dashboardContext;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return projectSchemaModel
     */
    public String getProjectSchemaModel() {
        return this.projectSchemaModel;
    }

    /**
     * @return prompt
     */
    public String getPrompt() {
        return this.prompt;
    }

    /**
     * @return reportOnCompletion
     */
    public Boolean getReportOnCompletion() {
        return this.reportOnCompletion;
    }

    /**
     * @return schemaName
     */
    public String getSchemaName() {
        return this.schemaName;
    }

    /**
     * @return semanticPackId
     */
    public String getSemanticPackId() {
        return this.semanticPackId;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return workflowRequest
     */
    public String getWorkflowRequest() {
        return this.workflowRequest;
    }

    /**
     * @return xAcsAcceptLanguage
     */
    public String getXAcsAcceptLanguage() {
        return this.xAcsAcceptLanguage;
    }

    public static final class Builder extends Request.Builder<ChatSseRequest, Builder> {
        private String akProven; 
        private String agentType; 
        private String analysisMode; 
        private String analysisRunId; 
        private String chatId; 
        private String commandId; 
        private String dashboardContext; 
        private String projectName; 
        private String projectSchemaModel; 
        private String prompt; 
        private Boolean reportOnCompletion; 
        private String schemaName; 
        private String semanticPackId; 
        private String source; 
        private String workflowRequest; 
        private String xAcsAcceptLanguage; 

        private Builder() {
            super();
        } 

        private Builder(ChatSseRequest request) {
            super(request);
            this.akProven = request.akProven;
            this.agentType = request.agentType;
            this.analysisMode = request.analysisMode;
            this.analysisRunId = request.analysisRunId;
            this.chatId = request.chatId;
            this.commandId = request.commandId;
            this.dashboardContext = request.dashboardContext;
            this.projectName = request.projectName;
            this.projectSchemaModel = request.projectSchemaModel;
            this.prompt = request.prompt;
            this.reportOnCompletion = request.reportOnCompletion;
            this.schemaName = request.schemaName;
            this.semanticPackId = request.semanticPackId;
            this.source = request.source;
            this.workflowRequest = request.workflowRequest;
            this.xAcsAcceptLanguage = request.xAcsAcceptLanguage;
        } 

        /**
         * <p>The credential used to verify the AccessKey identity ownership. This parameter is automatically injected by the POP gateway when forwarding requests. Callers do not need to specify this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>auto-injected-by-pop</p>
         */
        public Builder akProven(String akProven) {
            this.putHeaderParameter("AkProven", akProven);
            this.akProven = akProven;
            return this;
        }

        /**
         * <p>The type of the agent. Valid values: MaxAgent (default, MaxCompute intelligent assistant) and DataAgent (data analytics agent).</p>
         * 
         * <strong>example:</strong>
         * <p>DataAgent</p>
         */
        public Builder agentType(String agentType) {
            this.putQueryParameter("agentType", agentType);
            this.agentType = agentType;
            return this;
        }

        /**
         * <p>The analysis mode of DataAgent. Valid values: standard (standard mode, where the agent directly reasons and calls tools to complete the analysis) and deep (deep analysis mode, which delegates execution to the deep analysis engine). If you leave this parameter empty, the default mode is used.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        public Builder analysisMode(String analysisMode) {
            this.putQueryParameter("analysisMode", analysisMode);
            this.analysisMode = analysisMode;
            return this;
        }

        /**
         * <p>The ID of an existing analysis run. The value is a 32-character lowercase hexadecimal string. This parameter is used only to re-initiate an interpretation for a completed analysis run. This parameter cannot be used together with prompt, commandId, reportOnCompletion, or the deep mode. Otherwise, a 400 error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
         */
        public Builder analysisRunId(String analysisRunId) {
            this.putQueryParameter("analysisRunId", analysisRunId);
            this.analysisRunId = analysisRunId;
            return this;
        }

        /**
         * <p>The unique identifier for a multi-turn conversation. Conversations with the same chatId share the same context. The value must start with a lowercase letter or a digit, and can contain lowercase letters, digits, underscores (_), and hyphens (-). The length is 1 to 64 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
         */
        public Builder chatId(String chatId) {
            this.putQueryParameter("chatId", chatId);
            this.chatId = chatId;
            return this;
        }

        /**
         * <p>The ID of the preset command. This parameter is used to directly trigger a published command or Solutions workflow. You can call the GetAgentCommands operation to query active commands. When commandId is specified, the analysis pattern and node input are determined by the command definition.</p>
         * 
         * <strong>example:</strong>
         * <p>task.analyze</p>
         */
        public Builder commandId(String commandId) {
            this.putQueryParameter("commandId", commandId);
            this.commandId = commandId;
            return this;
        }

        /**
         * <p>The JSON string passed when starting a new standard DataAgent conversation in a dashboard. The value can be up to 32,768 characters in length. It includes the dashboard ID <code>dashboardId</code>, current version <code>version</code>, operation intent <code>intent</code> (<code>read</code> for interpretation, <code>modify</code> for modification), and optional <code>clientFilters</code> (up to 40 items). You must also provide <code>prompt</code>, set <code>agentType</code> to <code>DataAgent</code>, and omit the command, run ID, and automatic report options.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;dashboardId&quot;:&quot;01J8ZYK0Q4M5N6P7R8S9T0V1W2&quot;,&quot;version&quot;:1,&quot;intent&quot;:&quot;read&quot;}</p>
         */
        public Builder dashboardContext(String dashboardContext) {
            this.putQueryParameter("dashboardContext", dashboardContext);
            this.dashboardContext = dashboardContext;
            return this;
        }

        /**
         * <p>The name of the MaxCompute project. This parameter is used to specify the project context for the current conversation.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        public Builder projectName(String projectName) {
            this.putQueryParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The identifier of the project schema model. The server does not use this parameter in the current version. Specifying this parameter does not affect the call result.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder projectSchemaModel(String projectSchemaModel) {
            this.putQueryParameter("projectSchemaModel", projectSchemaModel);
            this.projectSchemaModel = projectSchemaModel;
            return this;
        }

        /**
         * <p>The user&quot;s question. This parameter can be left empty when used with commandId, as the task input is provided by the preset command.</p>
         * 
         * <strong>example:</strong>
         * <p>What projects do I have</p>
         */
        public Builder prompt(String prompt) {
            this.putQueryParameter("prompt", prompt);
            this.prompt = prompt;
            return this;
        }

        /**
         * <p>Specifies whether to automatically generate an interpretation report after the command execute is completed. If you set this parameter to true, commandId must point to a Solutions workflow. Otherwise, a 400 error is returned. Default value: false.</p>
         */
        public Builder reportOnCompletion(Boolean reportOnCompletion) {
            this.putQueryParameter("reportOnCompletion", reportOnCompletion);
            this.reportOnCompletion = reportOnCompletion;
            return this;
        }

        /**
         * <p>The name of the MaxCompute schema. This parameter is used to specify the schema context for the current conversation in the three-level model (project.schema.table).</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder schemaName(String schemaName) {
            this.putQueryParameter("schemaName", schemaName);
            this.schemaName = schemaName;
            return this;
        }

        /**
         * <p>The ID of the semantic pack. This parameter is used to specify the semantic pack context for DataAgent analysis. This parameter is optional. If you leave this parameter empty, no semantic pack is specified.</p>
         * 
         * <strong>example:</strong>
         * <p>pack-sales</p>
         */
        public Builder semanticPackId(String semanticPackId) {
            this.putQueryParameter("semanticPackId", semanticPackId);
            this.semanticPackId = semanticPackId;
            return this;
        }

        /**
         * <p>The identifier of the call source. This parameter is passed to the agent context along with the request to mark the channel from which the current conversation is initiated.</p>
         * 
         * <strong>example:</strong>
         * <p>openapi</p>
         */
        public Builder source(String source) {
            this.putQueryParameter("source", source);
            this.source = source;
            return this;
        }

        /**
         * <p>The workflow operation request. The value is a JSON string. This parameter is used to submit structured confirmation information for trial runs or full executions. The gateway verifies the confirmation ID, plan version, and source run record. This parameter is not required for regular conversations.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;action&quot;:&quot;sample&quot;,&quot;confirmation&quot;:{&quot;id&quot;:&quot;550e8400-e29b-41d4-a716-446655440000&quot;,&quot;planVersion&quot;:&quot;<saved plan version>&quot;}}</p>
         */
        public Builder workflowRequest(String workflowRequest) {
            this.putQueryParameter("workflowRequest", workflowRequest);
            this.workflowRequest = workflowRequest;
            return this;
        }

        /**
         * <p>The language of the reply. Valid values: zh-CN (default, Chinese) and en (English). Language values starting with en are processed as English. Values such as zh, zh-CN, zh-Hans, and zh-SG are processed as Chinese. Other values fall back to Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        public Builder xAcsAcceptLanguage(String xAcsAcceptLanguage) {
            this.putHeaderParameter("x-acs-accept-language", xAcsAcceptLanguage);
            this.xAcsAcceptLanguage = xAcsAcceptLanguage;
            return this;
        }

        @Override
        public ChatSseRequest build() {
            return new ChatSseRequest(this);
        } 

    } 

}
