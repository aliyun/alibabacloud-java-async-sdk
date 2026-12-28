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
 * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeMmAppResponseBody</p>
 */
public class DescribeMmAppResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppConfig")
    private AppConfig appConfig;

    @com.aliyun.core.annotation.NameInMap("AppId")
    private String appId;

    @com.aliyun.core.annotation.NameInMap("AppName")
    private String appName;

    @com.aliyun.core.annotation.NameInMap("BindingConfig")
    private BindingConfig bindingConfig;

    @com.aliyun.core.annotation.NameInMap("ConversationConfig")
    private ConversationConfig conversationConfig;

    @com.aliyun.core.annotation.NameInMap("CreateUserId")
    private String createUserId;

    @com.aliyun.core.annotation.NameInMap("CreateUserName")
    private String createUserName;

    @com.aliyun.core.annotation.NameInMap("GmtCreate")
    private String gmtCreate;

    @com.aliyun.core.annotation.NameInMap("GmtModified")
    private String gmtModified;

    @com.aliyun.core.annotation.NameInMap("ModelConfig")
    private ModelConfig modelConfig;

    @com.aliyun.core.annotation.NameInMap("ModifyUserId")
    private String modifyUserId;

    @com.aliyun.core.annotation.NameInMap("ModifyUserName")
    private String modifyUserName;

    @com.aliyun.core.annotation.NameInMap("Prompt")
    private String prompt;

    @com.aliyun.core.annotation.NameInMap("PublishVersion")
    private Long publishVersion;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private DescribeMmAppResponseBody(Builder builder) {
        this.appConfig = builder.appConfig;
        this.appId = builder.appId;
        this.appName = builder.appName;
        this.bindingConfig = builder.bindingConfig;
        this.conversationConfig = builder.conversationConfig;
        this.createUserId = builder.createUserId;
        this.createUserName = builder.createUserName;
        this.gmtCreate = builder.gmtCreate;
        this.gmtModified = builder.gmtModified;
        this.modelConfig = builder.modelConfig;
        this.modifyUserId = builder.modifyUserId;
        this.modifyUserName = builder.modifyUserName;
        this.prompt = builder.prompt;
        this.publishVersion = builder.publishVersion;
        this.requestId = builder.requestId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeMmAppResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appConfig
     */
    public AppConfig getAppConfig() {
        return this.appConfig;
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
     * @return bindingConfig
     */
    public BindingConfig getBindingConfig() {
        return this.bindingConfig;
    }

    /**
     * @return conversationConfig
     */
    public ConversationConfig getConversationConfig() {
        return this.conversationConfig;
    }

    /**
     * @return createUserId
     */
    public String getCreateUserId() {
        return this.createUserId;
    }

    /**
     * @return createUserName
     */
    public String getCreateUserName() {
        return this.createUserName;
    }

    /**
     * @return gmtCreate
     */
    public String getGmtCreate() {
        return this.gmtCreate;
    }

    /**
     * @return gmtModified
     */
    public String getGmtModified() {
        return this.gmtModified;
    }

    /**
     * @return modelConfig
     */
    public ModelConfig getModelConfig() {
        return this.modelConfig;
    }

    /**
     * @return modifyUserId
     */
    public String getModifyUserId() {
        return this.modifyUserId;
    }

    /**
     * @return modifyUserName
     */
    public String getModifyUserName() {
        return this.modifyUserName;
    }

    /**
     * @return prompt
     */
    public String getPrompt() {
        return this.prompt;
    }

    /**
     * @return publishVersion
     */
    public Long getPublishVersion() {
        return this.publishVersion;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private AppConfig appConfig; 
        private String appId; 
        private String appName; 
        private BindingConfig bindingConfig; 
        private ConversationConfig conversationConfig; 
        private String createUserId; 
        private String createUserName; 
        private String gmtCreate; 
        private String gmtModified; 
        private ModelConfig modelConfig; 
        private String modifyUserId; 
        private String modifyUserName; 
        private String prompt; 
        private Long publishVersion; 
        private String requestId; 
        private String status; 

        private Builder() {
        } 

        private Builder(DescribeMmAppResponseBody model) {
            this.appConfig = model.appConfig;
            this.appId = model.appId;
            this.appName = model.appName;
            this.bindingConfig = model.bindingConfig;
            this.conversationConfig = model.conversationConfig;
            this.createUserId = model.createUserId;
            this.createUserName = model.createUserName;
            this.gmtCreate = model.gmtCreate;
            this.gmtModified = model.gmtModified;
            this.modelConfig = model.modelConfig;
            this.modifyUserId = model.modifyUserId;
            this.modifyUserName = model.modifyUserName;
            this.prompt = model.prompt;
            this.publishVersion = model.publishVersion;
            this.requestId = model.requestId;
            this.status = model.status;
        } 

        /**
         * AppConfig.
         */
        public Builder appConfig(AppConfig appConfig) {
            this.appConfig = appConfig;
            return this;
        }

        /**
         * AppId.
         */
        public Builder appId(String appId) {
            this.appId = appId;
            return this;
        }

        /**
         * AppName.
         */
        public Builder appName(String appName) {
            this.appName = appName;
            return this;
        }

        /**
         * BindingConfig.
         */
        public Builder bindingConfig(BindingConfig bindingConfig) {
            this.bindingConfig = bindingConfig;
            return this;
        }

        /**
         * ConversationConfig.
         */
        public Builder conversationConfig(ConversationConfig conversationConfig) {
            this.conversationConfig = conversationConfig;
            return this;
        }

        /**
         * CreateUserId.
         */
        public Builder createUserId(String createUserId) {
            this.createUserId = createUserId;
            return this;
        }

        /**
         * CreateUserName.
         */
        public Builder createUserName(String createUserName) {
            this.createUserName = createUserName;
            return this;
        }

        /**
         * GmtCreate.
         */
        public Builder gmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }

        /**
         * GmtModified.
         */
        public Builder gmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }

        /**
         * ModelConfig.
         */
        public Builder modelConfig(ModelConfig modelConfig) {
            this.modelConfig = modelConfig;
            return this;
        }

        /**
         * ModifyUserId.
         */
        public Builder modifyUserId(String modifyUserId) {
            this.modifyUserId = modifyUserId;
            return this;
        }

        /**
         * ModifyUserName.
         */
        public Builder modifyUserName(String modifyUserName) {
            this.modifyUserName = modifyUserName;
            return this;
        }

        /**
         * Prompt.
         */
        public Builder prompt(String prompt) {
            this.prompt = prompt;
            return this;
        }

        /**
         * PublishVersion.
         */
        public Builder publishVersion(Long publishVersion) {
            this.publishVersion = publishVersion;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Status.
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public DescribeMmAppResponseBody build() {
            return new DescribeMmAppResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
     */
    public static class AppConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnableTransition")
        private Boolean enableTransition;

        private AppConfig(Builder builder) {
            this.enableTransition = builder.enableTransition;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AppConfig create() {
            return builder().build();
        }

        /**
         * @return enableTransition
         */
        public Boolean getEnableTransition() {
            return this.enableTransition;
        }

        public static final class Builder {
            private Boolean enableTransition; 

            private Builder() {
            } 

            private Builder(AppConfig model) {
                this.enableTransition = model.enableTransition;
            } 

            /**
             * EnableTransition.
             */
            public Builder enableTransition(Boolean enableTransition) {
                this.enableTransition = enableTransition;
                return this;
            }

            public AppConfig build() {
                return new AppConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
     */
    public static class Commands extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DomainCode")
        private String domainCode;

        @com.aliyun.core.annotation.NameInMap("Tools")
        private java.util.List<String> tools;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Commands(Builder builder) {
            this.domainCode = builder.domainCode;
            this.tools = builder.tools;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Commands create() {
            return builder().build();
        }

        /**
         * @return domainCode
         */
        public String getDomainCode() {
            return this.domainCode;
        }

        /**
         * @return tools
         */
        public java.util.List<String> getTools() {
            return this.tools;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String domainCode; 
            private java.util.List<String> tools; 
            private String type; 

            private Builder() {
            } 

            private Builder(Commands model) {
                this.domainCode = model.domainCode;
                this.tools = model.tools;
                this.type = model.type;
            } 

            /**
             * DomainCode.
             */
            public Builder domainCode(String domainCode) {
                this.domainCode = domainCode;
                return this;
            }

            /**
             * Tools.
             */
            public Builder tools(java.util.List<String> tools) {
                this.tools = tools;
                return this;
            }

            /**
             * Type.
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Commands build() {
                return new Commands(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
     */
    public static class Mcps extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("ToolList")
        private java.util.List<String> toolList;

        private Mcps(Builder builder) {
            this.code = builder.code;
            this.toolList = builder.toolList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Mcps create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return toolList
         */
        public java.util.List<String> getToolList() {
            return this.toolList;
        }

        public static final class Builder {
            private String code; 
            private java.util.List<String> toolList; 

            private Builder() {
            } 

            private Builder(Mcps model) {
                this.code = model.code;
                this.toolList = model.toolList;
            } 

            /**
             * Code.
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * ToolList.
             */
            public Builder toolList(java.util.List<String> toolList) {
                this.toolList = toolList;
                return this;
            }

            public Mcps build() {
                return new Mcps(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
     */
    public static class RagConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnableSearch")
        private String enableSearch;

        @com.aliyun.core.annotation.NameInMap("KnowledgeBaseCodeList")
        private java.util.List<String> knowledgeBaseCodeList;

        @com.aliyun.core.annotation.NameInMap("PromptStrategy")
        private String promptStrategy;

        @com.aliyun.core.annotation.NameInMap("RankWeights")
        private java.util.Map<String, Double> rankWeights;

        @com.aliyun.core.annotation.NameInMap("RetrieveMaxLength")
        private Integer retrieveMaxLength;

        @com.aliyun.core.annotation.NameInMap("TopK")
        private Integer topK;

        private RagConfig(Builder builder) {
            this.enableSearch = builder.enableSearch;
            this.knowledgeBaseCodeList = builder.knowledgeBaseCodeList;
            this.promptStrategy = builder.promptStrategy;
            this.rankWeights = builder.rankWeights;
            this.retrieveMaxLength = builder.retrieveMaxLength;
            this.topK = builder.topK;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RagConfig create() {
            return builder().build();
        }

        /**
         * @return enableSearch
         */
        public String getEnableSearch() {
            return this.enableSearch;
        }

        /**
         * @return knowledgeBaseCodeList
         */
        public java.util.List<String> getKnowledgeBaseCodeList() {
            return this.knowledgeBaseCodeList;
        }

        /**
         * @return promptStrategy
         */
        public String getPromptStrategy() {
            return this.promptStrategy;
        }

        /**
         * @return rankWeights
         */
        public java.util.Map<String, Double> getRankWeights() {
            return this.rankWeights;
        }

        /**
         * @return retrieveMaxLength
         */
        public Integer getRetrieveMaxLength() {
            return this.retrieveMaxLength;
        }

        /**
         * @return topK
         */
        public Integer getTopK() {
            return this.topK;
        }

        public static final class Builder {
            private String enableSearch; 
            private java.util.List<String> knowledgeBaseCodeList; 
            private String promptStrategy; 
            private java.util.Map<String, Double> rankWeights; 
            private Integer retrieveMaxLength; 
            private Integer topK; 

            private Builder() {
            } 

            private Builder(RagConfig model) {
                this.enableSearch = model.enableSearch;
                this.knowledgeBaseCodeList = model.knowledgeBaseCodeList;
                this.promptStrategy = model.promptStrategy;
                this.rankWeights = model.rankWeights;
                this.retrieveMaxLength = model.retrieveMaxLength;
                this.topK = model.topK;
            } 

            /**
             * EnableSearch.
             */
            public Builder enableSearch(String enableSearch) {
                this.enableSearch = enableSearch;
                return this;
            }

            /**
             * KnowledgeBaseCodeList.
             */
            public Builder knowledgeBaseCodeList(java.util.List<String> knowledgeBaseCodeList) {
                this.knowledgeBaseCodeList = knowledgeBaseCodeList;
                return this;
            }

            /**
             * PromptStrategy.
             */
            public Builder promptStrategy(String promptStrategy) {
                this.promptStrategy = promptStrategy;
                return this;
            }

            /**
             * RankWeights.
             */
            public Builder rankWeights(java.util.Map<String, Double> rankWeights) {
                this.rankWeights = rankWeights;
                return this;
            }

            /**
             * RetrieveMaxLength.
             */
            public Builder retrieveMaxLength(Integer retrieveMaxLength) {
                this.retrieveMaxLength = retrieveMaxLength;
                return this;
            }

            /**
             * TopK.
             */
            public Builder topK(Integer topK) {
                this.topK = topK;
                return this;
            }

            public RagConfig build() {
                return new RagConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
     */
    public static class BindingConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Commands")
        private java.util.List<Commands> commands;

        @com.aliyun.core.annotation.NameInMap("Mcps")
        private java.util.List<Mcps> mcps;

        @com.aliyun.core.annotation.NameInMap("RagConfig")
        private RagConfig ragConfig;

        private BindingConfig(Builder builder) {
            this.commands = builder.commands;
            this.mcps = builder.mcps;
            this.ragConfig = builder.ragConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BindingConfig create() {
            return builder().build();
        }

        /**
         * @return commands
         */
        public java.util.List<Commands> getCommands() {
            return this.commands;
        }

        /**
         * @return mcps
         */
        public java.util.List<Mcps> getMcps() {
            return this.mcps;
        }

        /**
         * @return ragConfig
         */
        public RagConfig getRagConfig() {
            return this.ragConfig;
        }

        public static final class Builder {
            private java.util.List<Commands> commands; 
            private java.util.List<Mcps> mcps; 
            private RagConfig ragConfig; 

            private Builder() {
            } 

            private Builder(BindingConfig model) {
                this.commands = model.commands;
                this.mcps = model.mcps;
                this.ragConfig = model.ragConfig;
            } 

            /**
             * Commands.
             */
            public Builder commands(java.util.List<Commands> commands) {
                this.commands = commands;
                return this;
            }

            /**
             * Mcps.
             */
            public Builder mcps(java.util.List<Mcps> mcps) {
                this.mcps = mcps;
                return this;
            }

            /**
             * RagConfig.
             */
            public Builder ragConfig(RagConfig ragConfig) {
                this.ragConfig = ragConfig;
                return this;
            }

            public BindingConfig build() {
                return new BindingConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
     */
    public static class ConversationConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AsrModel")
        private String asrModel;

        @com.aliyun.core.annotation.NameInMap("OpenAsr")
        private Boolean openAsr;

        @com.aliyun.core.annotation.NameInMap("OpenTts")
        private Boolean openTts;

        @com.aliyun.core.annotation.NameInMap("TtsModel")
        private String ttsModel;

        private ConversationConfig(Builder builder) {
            this.asrModel = builder.asrModel;
            this.openAsr = builder.openAsr;
            this.openTts = builder.openTts;
            this.ttsModel = builder.ttsModel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConversationConfig create() {
            return builder().build();
        }

        /**
         * @return asrModel
         */
        public String getAsrModel() {
            return this.asrModel;
        }

        /**
         * @return openAsr
         */
        public Boolean getOpenAsr() {
            return this.openAsr;
        }

        /**
         * @return openTts
         */
        public Boolean getOpenTts() {
            return this.openTts;
        }

        /**
         * @return ttsModel
         */
        public String getTtsModel() {
            return this.ttsModel;
        }

        public static final class Builder {
            private String asrModel; 
            private Boolean openAsr; 
            private Boolean openTts; 
            private String ttsModel; 

            private Builder() {
            } 

            private Builder(ConversationConfig model) {
                this.asrModel = model.asrModel;
                this.openAsr = model.openAsr;
                this.openTts = model.openTts;
                this.ttsModel = model.ttsModel;
            } 

            /**
             * AsrModel.
             */
            public Builder asrModel(String asrModel) {
                this.asrModel = asrModel;
                return this;
            }

            /**
             * OpenAsr.
             */
            public Builder openAsr(Boolean openAsr) {
                this.openAsr = openAsr;
                return this;
            }

            /**
             * OpenTts.
             */
            public Builder openTts(Boolean openTts) {
                this.openTts = openTts;
                return this;
            }

            /**
             * TtsModel.
             */
            public Builder ttsModel(String ttsModel) {
                this.ttsModel = ttsModel;
                return this;
            }

            public ConversationConfig build() {
                return new ConversationConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
     */
    public static class Parameters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Properties")
        private java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties;

        @com.aliyun.core.annotation.NameInMap("Required")
        private java.util.List<String> required;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Parameters(Builder builder) {
            this.properties = builder.properties;
            this.required = builder.required;
            this.type = builder.type;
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

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private java.util.Map<String, ModelConfigFunctionCallingFunctionParametersPropertiesValue> properties; 
            private java.util.List<String> required; 
            private String type; 

            private Builder() {
            } 

            private Builder(Parameters model) {
                this.properties = model.properties;
                this.required = model.required;
                this.type = model.type;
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

            /**
             * Type.
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Parameters build() {
                return new Parameters(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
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
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
     */
    public static class FunctionCalling extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Function")
        private Function function;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private FunctionCalling(Builder builder) {
            this.function = builder.function;
            this.type = builder.type;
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

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Function function; 
            private String type; 

            private Builder() {
            } 

            private Builder(FunctionCalling model) {
                this.function = model.function;
                this.type = model.type;
            } 

            /**
             * Function.
             */
            public Builder function(Function function) {
                this.function = function;
                return this;
            }

            /**
             * Type.
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public FunctionCalling build() {
                return new FunctionCalling(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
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
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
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
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
     */
    public static class UserQueryParams extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DefaultValue")
        private String defaultValue;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private UserQueryParams(Builder builder) {
            this.defaultValue = builder.defaultValue;
            this.description = builder.description;
            this.name = builder.name;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserQueryParams create() {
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

            private Builder(UserQueryParams model) {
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

            public UserQueryParams build() {
                return new UserQueryParams(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMmAppResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMmAppResponseBody</p>
     */
    public static class ModelConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AudioModel")
        private String audioModel;

        @com.aliyun.core.annotation.NameInMap("EnableIntentRecognize")
        private Boolean enableIntentRecognize;

        @com.aliyun.core.annotation.NameInMap("EnableTransition")
        private Boolean enableTransition;

        @com.aliyun.core.annotation.NameInMap("FunctionCalling")
        private java.util.List<FunctionCalling> functionCalling;

        @com.aliyun.core.annotation.NameInMap("HistoryLimit")
        private Integer historyLimit;

        @com.aliyun.core.annotation.NameInMap("IntentOnlySwitch")
        private Boolean intentOnlySwitch;

        @com.aliyun.core.annotation.NameInMap("Language")
        private String language;

        @com.aliyun.core.annotation.NameInMap("McpServers")
        private java.util.List<McpServers> mcpServers;

        @com.aliyun.core.annotation.NameInMap("ModelType")
        private String modelType;

        @com.aliyun.core.annotation.NameInMap("OpenFunctionCalling")
        private Boolean openFunctionCalling;

        @com.aliyun.core.annotation.NameInMap("OpenMcp")
        private Boolean openMcp;

        @com.aliyun.core.annotation.NameInMap("OpenMemory")
        private Boolean openMemory;

        @com.aliyun.core.annotation.NameInMap("OpenWebSearch")
        private Boolean openWebSearch;

        @com.aliyun.core.annotation.NameInMap("SearchModel")
        private String searchModel;

        @com.aliyun.core.annotation.NameInMap("SearchStrategy")
        private String searchStrategy;

        @com.aliyun.core.annotation.NameInMap("TextModal")
        private String textModal;

        @com.aliyun.core.annotation.NameInMap("UserPromptParams")
        private java.util.List<UserPromptParams> userPromptParams;

        @com.aliyun.core.annotation.NameInMap("UserQueryParams")
        private java.util.List<UserQueryParams> userQueryParams;

        private ModelConfig(Builder builder) {
            this.audioModel = builder.audioModel;
            this.enableIntentRecognize = builder.enableIntentRecognize;
            this.enableTransition = builder.enableTransition;
            this.functionCalling = builder.functionCalling;
            this.historyLimit = builder.historyLimit;
            this.intentOnlySwitch = builder.intentOnlySwitch;
            this.language = builder.language;
            this.mcpServers = builder.mcpServers;
            this.modelType = builder.modelType;
            this.openFunctionCalling = builder.openFunctionCalling;
            this.openMcp = builder.openMcp;
            this.openMemory = builder.openMemory;
            this.openWebSearch = builder.openWebSearch;
            this.searchModel = builder.searchModel;
            this.searchStrategy = builder.searchStrategy;
            this.textModal = builder.textModal;
            this.userPromptParams = builder.userPromptParams;
            this.userQueryParams = builder.userQueryParams;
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
         * @return enableIntentRecognize
         */
        public Boolean getEnableIntentRecognize() {
            return this.enableIntentRecognize;
        }

        /**
         * @return enableTransition
         */
        public Boolean getEnableTransition() {
            return this.enableTransition;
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
         * @return intentOnlySwitch
         */
        public Boolean getIntentOnlySwitch() {
            return this.intentOnlySwitch;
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
         * @return modelType
         */
        public String getModelType() {
            return this.modelType;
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
         * @return openMemory
         */
        public Boolean getOpenMemory() {
            return this.openMemory;
        }

        /**
         * @return openWebSearch
         */
        public Boolean getOpenWebSearch() {
            return this.openWebSearch;
        }

        /**
         * @return searchModel
         */
        public String getSearchModel() {
            return this.searchModel;
        }

        /**
         * @return searchStrategy
         */
        public String getSearchStrategy() {
            return this.searchStrategy;
        }

        /**
         * @return textModal
         */
        public String getTextModal() {
            return this.textModal;
        }

        /**
         * @return userPromptParams
         */
        public java.util.List<UserPromptParams> getUserPromptParams() {
            return this.userPromptParams;
        }

        /**
         * @return userQueryParams
         */
        public java.util.List<UserQueryParams> getUserQueryParams() {
            return this.userQueryParams;
        }

        public static final class Builder {
            private String audioModel; 
            private Boolean enableIntentRecognize; 
            private Boolean enableTransition; 
            private java.util.List<FunctionCalling> functionCalling; 
            private Integer historyLimit; 
            private Boolean intentOnlySwitch; 
            private String language; 
            private java.util.List<McpServers> mcpServers; 
            private String modelType; 
            private Boolean openFunctionCalling; 
            private Boolean openMcp; 
            private Boolean openMemory; 
            private Boolean openWebSearch; 
            private String searchModel; 
            private String searchStrategy; 
            private String textModal; 
            private java.util.List<UserPromptParams> userPromptParams; 
            private java.util.List<UserQueryParams> userQueryParams; 

            private Builder() {
            } 

            private Builder(ModelConfig model) {
                this.audioModel = model.audioModel;
                this.enableIntentRecognize = model.enableIntentRecognize;
                this.enableTransition = model.enableTransition;
                this.functionCalling = model.functionCalling;
                this.historyLimit = model.historyLimit;
                this.intentOnlySwitch = model.intentOnlySwitch;
                this.language = model.language;
                this.mcpServers = model.mcpServers;
                this.modelType = model.modelType;
                this.openFunctionCalling = model.openFunctionCalling;
                this.openMcp = model.openMcp;
                this.openMemory = model.openMemory;
                this.openWebSearch = model.openWebSearch;
                this.searchModel = model.searchModel;
                this.searchStrategy = model.searchStrategy;
                this.textModal = model.textModal;
                this.userPromptParams = model.userPromptParams;
                this.userQueryParams = model.userQueryParams;
            } 

            /**
             * AudioModel.
             */
            public Builder audioModel(String audioModel) {
                this.audioModel = audioModel;
                return this;
            }

            /**
             * EnableIntentRecognize.
             */
            public Builder enableIntentRecognize(Boolean enableIntentRecognize) {
                this.enableIntentRecognize = enableIntentRecognize;
                return this;
            }

            /**
             * EnableTransition.
             */
            public Builder enableTransition(Boolean enableTransition) {
                this.enableTransition = enableTransition;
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
             * IntentOnlySwitch.
             */
            public Builder intentOnlySwitch(Boolean intentOnlySwitch) {
                this.intentOnlySwitch = intentOnlySwitch;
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
             * ModelType.
             */
            public Builder modelType(String modelType) {
                this.modelType = modelType;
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
             * OpenMemory.
             */
            public Builder openMemory(Boolean openMemory) {
                this.openMemory = openMemory;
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
             * SearchModel.
             */
            public Builder searchModel(String searchModel) {
                this.searchModel = searchModel;
                return this;
            }

            /**
             * SearchStrategy.
             */
            public Builder searchStrategy(String searchStrategy) {
                this.searchStrategy = searchStrategy;
                return this;
            }

            /**
             * TextModal.
             */
            public Builder textModal(String textModal) {
                this.textModal = textModal;
                return this;
            }

            /**
             * UserPromptParams.
             */
            public Builder userPromptParams(java.util.List<UserPromptParams> userPromptParams) {
                this.userPromptParams = userPromptParams;
                return this;
            }

            /**
             * UserQueryParams.
             */
            public Builder userQueryParams(java.util.List<UserQueryParams> userQueryParams) {
                this.userQueryParams = userQueryParams;
                return this;
            }

            public ModelConfig build() {
                return new ModelConfig(this);
            } 

        } 

    }
}
