// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sfmmultimodalapp20250909.models;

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
 * {@link UpdateAudioAppAndBindingRequest} extends {@link RequestModel}
 *
 * <p>UpdateAudioAppAndBindingRequest</p>
 */
public class UpdateAudioAppAndBindingRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppId")
    private String appId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppName")
    private String appName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelConfig")
    private ModelConfig modelConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Prompt")
    private String prompt;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private UpdateAudioAppAndBindingRequest(Builder builder) {
        super(builder);
        this.appId = builder.appId;
        this.appName = builder.appName;
        this.modelConfig = builder.modelConfig;
        this.prompt = builder.prompt;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAudioAppAndBindingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appId
     */
    public String getAppId() {
        return this.appId;
    }

    /**
     * @return appName
     */
    public String getAppName() {
        return this.appName;
    }

    /**
     * @return modelConfig
     */
    public ModelConfig getModelConfig() {
        return this.modelConfig;
    }

    /**
     * @return prompt
     */
    public String getPrompt() {
        return this.prompt;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<UpdateAudioAppAndBindingRequest, Builder> {
        private String appId; 
        private String appName; 
        private ModelConfig modelConfig; 
        private String prompt; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAudioAppAndBindingRequest request) {
            super(request);
            this.appId = request.appId;
            this.appName = request.appName;
            this.modelConfig = request.modelConfig;
            this.prompt = request.prompt;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * AppId.
         */
        public Builder appId(String appId) {
            this.putQueryParameter("AppId", appId);
            this.appId = appId;
            return this;
        }

        /**
         * AppName.
         */
        public Builder appName(String appName) {
            this.putQueryParameter("AppName", appName);
            this.appName = appName;
            return this;
        }

        /**
         * ModelConfig.
         */
        public Builder modelConfig(ModelConfig modelConfig) {
            String modelConfigShrink = shrink(modelConfig, "ModelConfig", "json");
            this.putQueryParameter("ModelConfig", modelConfigShrink);
            this.modelConfig = modelConfig;
            return this;
        }

        /**
         * Prompt.
         */
        public Builder prompt(String prompt) {
            this.putQueryParameter("Prompt", prompt);
            this.prompt = prompt;
            return this;
        }

        /**
         * WorkspaceId.
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public UpdateAudioAppAndBindingRequest build() {
            return new UpdateAudioAppAndBindingRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateAudioAppAndBindingRequest} extends {@link TeaModel}
     *
     * <p>UpdateAudioAppAndBindingRequest</p>
     */
    public static class Parameters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Properties")
        private java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties;

        @com.aliyun.core.annotation.NameInMap("Required")
        private java.util.List<String> required;

        private Parameters(Builder builder) {
            this.properties = builder.properties;
            this.required = builder.required;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parameters create() {
            return builder().build();
        }

        /**
         * @return properties
         */
        public java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> getProperties() {
            return this.properties;
        }

        /**
         * @return required
         */
        public java.util.List<String> getRequired() {
            return this.required;
        }

        public static final class Builder {
            private java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties; 
            private java.util.List<String> required; 

            private Builder() {
            } 

            private Builder(Parameters model) {
                this.properties = model.properties;
                this.required = model.required;
            } 

            /**
             * Properties.
             */
            public Builder properties(java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties) {
                this.properties = properties;
                return this;
            }

            /**
             * Required.
             */
            public Builder required(java.util.List<String> required) {
                this.required = required;
                return this;
            }

            public Parameters build() {
                return new Parameters(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateAudioAppAndBindingRequest} extends {@link TeaModel}
     *
     * <p>UpdateAudioAppAndBindingRequest</p>
     */
    public static class Function extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Parameters")
        private Parameters parameters;

        private Function(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.parameters = builder.parameters;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Function create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return parameters
         */
        public Parameters getParameters() {
            return this.parameters;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private Parameters parameters; 

            private Builder() {
            } 

            private Builder(Function model) {
                this.description = model.description;
                this.name = model.name;
                this.parameters = model.parameters;
            } 

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * Parameters.
             */
            public Builder parameters(Parameters parameters) {
                this.parameters = parameters;
                return this;
            }

            public Function build() {
                return new Function(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateAudioAppAndBindingRequest} extends {@link TeaModel}
     *
     * <p>UpdateAudioAppAndBindingRequest</p>
     */
    public static class FunctionCalling extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Function")
        private Function function;

        private FunctionCalling(Builder builder) {
            this.function = builder.function;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FunctionCalling create() {
            return builder().build();
        }

        /**
         * @return function
         */
        public Function getFunction() {
            return this.function;
        }

        public static final class Builder {
            private Function function; 

            private Builder() {
            } 

            private Builder(FunctionCalling model) {
                this.function = model.function;
            } 

            /**
             * Function.
             */
            public Builder function(Function function) {
                this.function = function;
                return this;
            }

            public FunctionCalling build() {
                return new FunctionCalling(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateAudioAppAndBindingRequest} extends {@link TeaModel}
     *
     * <p>UpdateAudioAppAndBindingRequest</p>
     */
    public static class McpServers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowedTools")
        private java.util.List<String> allowedTools;

        @com.aliyun.core.annotation.NameInMap("Authorization")
        private String authorization;

        @com.aliyun.core.annotation.NameInMap("Headers")
        private java.util.Map<String, String> headers;

        @com.aliyun.core.annotation.NameInMap("ServerLabel")
        private String serverLabel;

        @com.aliyun.core.annotation.NameInMap("ServerUrl")
        private String serverUrl;

        private McpServers(Builder builder) {
            this.allowedTools = builder.allowedTools;
            this.authorization = builder.authorization;
            this.headers = builder.headers;
            this.serverLabel = builder.serverLabel;
            this.serverUrl = builder.serverUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static McpServers create() {
            return builder().build();
        }

        /**
         * @return allowedTools
         */
        public java.util.List<String> getAllowedTools() {
            return this.allowedTools;
        }

        /**
         * @return authorization
         */
        public String getAuthorization() {
            return this.authorization;
        }

        /**
         * @return headers
         */
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        /**
         * @return serverLabel
         */
        public String getServerLabel() {
            return this.serverLabel;
        }

        /**
         * @return serverUrl
         */
        public String getServerUrl() {
            return this.serverUrl;
        }

        public static final class Builder {
            private java.util.List<String> allowedTools; 
            private String authorization; 
            private java.util.Map<String, String> headers; 
            private String serverLabel; 
            private String serverUrl; 

            private Builder() {
            } 

            private Builder(McpServers model) {
                this.allowedTools = model.allowedTools;
                this.authorization = model.authorization;
                this.headers = model.headers;
                this.serverLabel = model.serverLabel;
                this.serverUrl = model.serverUrl;
            } 

            /**
             * AllowedTools.
             */
            public Builder allowedTools(java.util.List<String> allowedTools) {
                this.allowedTools = allowedTools;
                return this;
            }

            /**
             * Authorization.
             */
            public Builder authorization(String authorization) {
                this.authorization = authorization;
                return this;
            }

            /**
             * Headers.
             */
            public Builder headers(java.util.Map<String, String> headers) {
                this.headers = headers;
                return this;
            }

            /**
             * ServerLabel.
             */
            public Builder serverLabel(String serverLabel) {
                this.serverLabel = serverLabel;
                return this;
            }

            /**
             * ServerUrl.
             */
            public Builder serverUrl(String serverUrl) {
                this.serverUrl = serverUrl;
                return this;
            }

            public McpServers build() {
                return new McpServers(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateAudioAppAndBindingRequest} extends {@link TeaModel}
     *
     * <p>UpdateAudioAppAndBindingRequest</p>
     */
    public static class UserPromptParams extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DefaultValue")
        private String defaultValue;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private UserPromptParams(Builder builder) {
            this.defaultValue = builder.defaultValue;
            this.description = builder.description;
            this.name = builder.name;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserPromptParams create() {
            return builder().build();
        }

        /**
         * @return defaultValue
         */
        public String getDefaultValue() {
            return this.defaultValue;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String defaultValue; 
            private String description; 
            private String name; 
            private String type; 

            private Builder() {
            } 

            private Builder(UserPromptParams model) {
                this.defaultValue = model.defaultValue;
                this.description = model.description;
                this.name = model.name;
                this.type = model.type;
            } 

            /**
             * DefaultValue.
             */
            public Builder defaultValue(String defaultValue) {
                this.defaultValue = defaultValue;
                return this;
            }

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * Type.
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public UserPromptParams build() {
                return new UserPromptParams(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateAudioAppAndBindingRequest} extends {@link TeaModel}
     *
     * <p>UpdateAudioAppAndBindingRequest</p>
     */
    public static class ModelConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AudioModel")
        private String audioModel;

        @com.aliyun.core.annotation.NameInMap("FunctionCalling")
        private java.util.List<FunctionCalling> functionCalling;

        @com.aliyun.core.annotation.NameInMap("HistoryLimit")
        private Integer historyLimit;

        @com.aliyun.core.annotation.NameInMap("Language")
        private String language;

        @com.aliyun.core.annotation.NameInMap("McpServers")
        private java.util.List<McpServers> mcpServers;

        @com.aliyun.core.annotation.NameInMap("OpenFunctionCalling")
        private Boolean openFunctionCalling;

        @com.aliyun.core.annotation.NameInMap("OpenMcp")
        private Boolean openMcp;

        @com.aliyun.core.annotation.NameInMap("OpenWebSearch")
        private Boolean openWebSearch;

        @com.aliyun.core.annotation.NameInMap("UserPromptParams")
        private java.util.List<UserPromptParams> userPromptParams;

        private ModelConfig(Builder builder) {
            this.audioModel = builder.audioModel;
            this.functionCalling = builder.functionCalling;
            this.historyLimit = builder.historyLimit;
            this.language = builder.language;
            this.mcpServers = builder.mcpServers;
            this.openFunctionCalling = builder.openFunctionCalling;
            this.openMcp = builder.openMcp;
            this.openWebSearch = builder.openWebSearch;
            this.userPromptParams = builder.userPromptParams;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelConfig create() {
            return builder().build();
        }

        /**
         * @return audioModel
         */
        public String getAudioModel() {
            return this.audioModel;
        }

        /**
         * @return functionCalling
         */
        public java.util.List<FunctionCalling> getFunctionCalling() {
            return this.functionCalling;
        }

        /**
         * @return historyLimit
         */
        public Integer getHistoryLimit() {
            return this.historyLimit;
        }

        /**
         * @return language
         */
        public String getLanguage() {
            return this.language;
        }

        /**
         * @return mcpServers
         */
        public java.util.List<McpServers> getMcpServers() {
            return this.mcpServers;
        }

        /**
         * @return openFunctionCalling
         */
        public Boolean getOpenFunctionCalling() {
            return this.openFunctionCalling;
        }

        /**
         * @return openMcp
         */
        public Boolean getOpenMcp() {
            return this.openMcp;
        }

        /**
         * @return openWebSearch
         */
        public Boolean getOpenWebSearch() {
            return this.openWebSearch;
        }

        /**
         * @return userPromptParams
         */
        public java.util.List<UserPromptParams> getUserPromptParams() {
            return this.userPromptParams;
        }

        public static final class Builder {
            private String audioModel; 
            private java.util.List<FunctionCalling> functionCalling; 
            private Integer historyLimit; 
            private String language; 
            private java.util.List<McpServers> mcpServers; 
            private Boolean openFunctionCalling; 
            private Boolean openMcp; 
            private Boolean openWebSearch; 
            private java.util.List<UserPromptParams> userPromptParams; 

            private Builder() {
            } 

            private Builder(ModelConfig model) {
                this.audioModel = model.audioModel;
                this.functionCalling = model.functionCalling;
                this.historyLimit = model.historyLimit;
                this.language = model.language;
                this.mcpServers = model.mcpServers;
                this.openFunctionCalling = model.openFunctionCalling;
                this.openMcp = model.openMcp;
                this.openWebSearch = model.openWebSearch;
                this.userPromptParams = model.userPromptParams;
            } 

            /**
             * AudioModel.
             */
            public Builder audioModel(String audioModel) {
                this.audioModel = audioModel;
                return this;
            }

            /**
             * FunctionCalling.
             */
            public Builder functionCalling(java.util.List<FunctionCalling> functionCalling) {
                this.functionCalling = functionCalling;
                return this;
            }

            /**
             * HistoryLimit.
             */
            public Builder historyLimit(Integer historyLimit) {
                this.historyLimit = historyLimit;
                return this;
            }

            /**
             * Language.
             */
            public Builder language(String language) {
                this.language = language;
                return this;
            }

            /**
             * McpServers.
             */
            public Builder mcpServers(java.util.List<McpServers> mcpServers) {
                this.mcpServers = mcpServers;
                return this;
            }

            /**
             * OpenFunctionCalling.
             */
            public Builder openFunctionCalling(Boolean openFunctionCalling) {
                this.openFunctionCalling = openFunctionCalling;
                return this;
            }

            /**
             * OpenMcp.
             */
            public Builder openMcp(Boolean openMcp) {
                this.openMcp = openMcp;
                return this;
            }

            /**
             * OpenWebSearch.
             */
            public Builder openWebSearch(Boolean openWebSearch) {
                this.openWebSearch = openWebSearch;
                return this;
            }

            /**
             * UserPromptParams.
             */
            public Builder userPromptParams(java.util.List<UserPromptParams> userPromptParams) {
                this.userPromptParams = userPromptParams;
                return this;
            }

            public ModelConfig build() {
                return new ModelConfig(this);
            } 

        } 

    }
}
