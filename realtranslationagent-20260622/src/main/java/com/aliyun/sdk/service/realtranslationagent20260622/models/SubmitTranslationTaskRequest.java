// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.realtranslationagent20260622.models;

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
 * {@link SubmitTranslationTaskRequest} extends {@link RequestModel}
 *
 * <p>SubmitTranslationTaskRequest</p>
 */
public class SubmitTranslationTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("APIKey")
    private String APIKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BaseTaskId")
    private String baseTaskId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Config")
    @com.aliyun.core.annotation.Validation(required = true)
    private Config config;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomTerms")
    private java.util.List<CustomTerms> customTerms;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UseNewCommercialFlow")
    private Boolean useNewCommercialFlow;

    private SubmitTranslationTaskRequest(Builder builder) {
        super(builder);
        this.APIKey = builder.APIKey;
        this.baseTaskId = builder.baseTaskId;
        this.config = builder.config;
        this.customTerms = builder.customTerms;
        this.taskId = builder.taskId;
        this.useNewCommercialFlow = builder.useNewCommercialFlow;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitTranslationTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return APIKey
     */
    public String getAPIKey() {
        return this.APIKey;
    }

    /**
     * @return baseTaskId
     */
    public String getBaseTaskId() {
        return this.baseTaskId;
    }

    /**
     * @return config
     */
    public Config getConfig() {
        return this.config;
    }

    /**
     * @return customTerms
     */
    public java.util.List<CustomTerms> getCustomTerms() {
        return this.customTerms;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return useNewCommercialFlow
     */
    public Boolean getUseNewCommercialFlow() {
        return this.useNewCommercialFlow;
    }

    public static final class Builder extends Request.Builder<SubmitTranslationTaskRequest, Builder> {
        private String APIKey; 
        private String baseTaskId; 
        private Config config; 
        private java.util.List<CustomTerms> customTerms; 
        private String taskId; 
        private Boolean useNewCommercialFlow; 

        private Builder() {
            super();
        } 

        private Builder(SubmitTranslationTaskRequest request) {
            super(request);
            this.APIKey = request.APIKey;
            this.baseTaskId = request.baseTaskId;
            this.config = request.config;
            this.customTerms = request.customTerms;
            this.taskId = request.taskId;
            this.useNewCommercialFlow = request.useNewCommercialFlow;
        } 

        /**
         * <p>The API key for the identity of member accounts. You can obtain the API key from the Ruiyibao console.</p>
         * 
         * <strong>example:</strong>
         * <p>sk-0123456789ab****0123456789abcdef</p>
         */
        public Builder APIKey(String APIKey) {
            this.putQueryParameter("APIKey", APIKey);
            this.APIKey = APIKey;
            return this;
        }

        /**
         * <p>The ID of a previously submitted translation task. Specify this parameter when you resubmit a translation task.</p>
         * <ul>
         * <li>Specify either this parameter or TaskId.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>f9c35b0453b</p>
         */
        public Builder baseTaskId(String baseTaskId) {
            this.putBodyParameter("BaseTaskId", baseTaskId);
            this.baseTaskId = baseTaskId;
            return this;
        }

        /**
         * <p>The translation configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *         &quot;SourceLanguage&quot;: &quot;zh&quot;,
         *         &quot;TargetLanguage&quot;: &quot;en&quot;,
         *         &quot;Style&quot;: &quot;minimal&quot;,
         *         &quot;Font&quot;: &quot;Arial&quot;
         *     }</p>
         */
        public Builder config(Config config) {
            String configShrink = shrink(config, "Config", "json");
            this.putBodyParameter("Config", configShrink);
            this.config = config;
            return this;
        }

        /**
         * <p>The custom terms.</p>
         * <blockquote>
         * <p>Notice: Custom terms are for reference only. The actual translation results may vary. The final output shall prevail.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;SourceTerm&quot;:&quot;dog&quot;, &quot;TargetTerm&quot;:&quot;dog&quot;}]</p>
         */
        public Builder customTerms(java.util.List<CustomTerms> customTerms) {
            String customTermsShrink = shrink(customTerms, "CustomTerms", "json");
            this.putQueryParameter("CustomTerms", customTermsShrink);
            this.customTerms = customTerms;
            return this;
        }

        /**
         * <p>The translation task ID.</p>
         * <ul>
         * <li>The task ID obtained from UploadTranslationFile.</li>
         * <li>Specify either this parameter or BaseTaskId.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>f9c35b0453b</p>
         */
        public Builder taskId(String taskId) {
            this.putBodyParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        /**
         * UseNewCommercialFlow.
         */
        public Builder useNewCommercialFlow(Boolean useNewCommercialFlow) {
            this.putBodyParameter("UseNewCommercialFlow", useNewCommercialFlow);
            this.useNewCommercialFlow = useNewCommercialFlow;
            return this;
        }

        @Override
        public SubmitTranslationTaskRequest build() {
            return new SubmitTranslationTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link SubmitTranslationTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitTranslationTaskRequest</p>
     */
    public static class Config extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Agent")
        private String agent;

        @com.aliyun.core.annotation.NameInMap("AgentId")
        private String agentId;

        @com.aliyun.core.annotation.NameInMap("Font")
        private String font;

        @com.aliyun.core.annotation.NameInMap("SourceLanguage")
        @com.aliyun.core.annotation.Validation(required = true)
        private String sourceLanguage;

        @com.aliyun.core.annotation.NameInMap("Style")
        private String style;

        @com.aliyun.core.annotation.NameInMap("TargetLanguage")
        @com.aliyun.core.annotation.Validation(required = true)
        private String targetLanguage;

        private Config(Builder builder) {
            this.agent = builder.agent;
            this.agentId = builder.agentId;
            this.font = builder.font;
            this.sourceLanguage = builder.sourceLanguage;
            this.style = builder.style;
            this.targetLanguage = builder.targetLanguage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Config create() {
            return builder().build();
        }

        /**
         * @return agent
         */
        public String getAgent() {
            return this.agent;
        }

        /**
         * @return agentId
         */
        public String getAgentId() {
            return this.agentId;
        }

        /**
         * @return font
         */
        public String getFont() {
            return this.font;
        }

        /**
         * @return sourceLanguage
         */
        public String getSourceLanguage() {
            return this.sourceLanguage;
        }

        /**
         * @return style
         */
        public String getStyle() {
            return this.style;
        }

        /**
         * @return targetLanguage
         */
        public String getTargetLanguage() {
            return this.targetLanguage;
        }

        public static final class Builder {
            private String agent; 
            private String agentId; 
            private String font; 
            private String sourceLanguage; 
            private String style; 
            private String targetLanguage; 

            private Builder() {
            } 

            private Builder(Config model) {
                this.agent = model.agent;
                this.agentId = model.agentId;
                this.font = model.font;
                this.sourceLanguage = model.sourceLanguage;
                this.style = model.style;
                this.targetLanguage = model.targetLanguage;
            } 

            /**
             * Agent.
             */
            public Builder agent(String agent) {
                this.agent = agent;
                return this;
            }

            /**
             * <p>The agent ID of the Agent Console platform.</p>
             * 
             * <strong>example:</strong>
             * <p>app-11111111</p>
             */
            public Builder agentId(String agentId) {
                this.agentId = agentId;
                return this;
            }

            /**
             * <p>The font.</p>
             * <ul>
             * <li>For a new task, obtain the font from UploadTranslationFile.</li>
             * <li>For a resubmitted historical task, obtain the font from GetTranslationTask.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Arial</p>
             */
            public Builder font(String font) {
                this.font = font;
                return this;
            }

            /**
             * <p>The source language of the file.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>zh</p>
             */
            public Builder sourceLanguage(String sourceLanguage) {
                this.sourceLanguage = sourceLanguage;
                return this;
            }

            /**
             * <p>The translation style. This parameter takes effect only when the file to be translated is a PPT file.</p>
             * 
             * <strong>example:</strong>
             * <p>minimal</p>
             */
            public Builder style(String style) {
                this.style = style;
                return this;
            }

            /**
             * <p>The target language.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>en</p>
             */
            public Builder targetLanguage(String targetLanguage) {
                this.targetLanguage = targetLanguage;
                return this;
            }

            public Config build() {
                return new Config(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitTranslationTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitTranslationTaskRequest</p>
     */
    public static class CustomTerms extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SourceTerm")
        private String sourceTerm;

        @com.aliyun.core.annotation.NameInMap("TargetTerm")
        private String targetTerm;

        private CustomTerms(Builder builder) {
            this.sourceTerm = builder.sourceTerm;
            this.targetTerm = builder.targetTerm;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CustomTerms create() {
            return builder().build();
        }

        /**
         * @return sourceTerm
         */
        public String getSourceTerm() {
            return this.sourceTerm;
        }

        /**
         * @return targetTerm
         */
        public String getTargetTerm() {
            return this.targetTerm;
        }

        public static final class Builder {
            private String sourceTerm; 
            private String targetTerm; 

            private Builder() {
            } 

            private Builder(CustomTerms model) {
                this.sourceTerm = model.sourceTerm;
                this.targetTerm = model.targetTerm;
            } 

            /**
             * <p>The source term.</p>
             * 
             * <strong>example:</strong>
             * <p>dog</p>
             */
            public Builder sourceTerm(String sourceTerm) {
                this.sourceTerm = sourceTerm;
                return this;
            }

            /**
             * <p>The target term.</p>
             * 
             * <strong>example:</strong>
             * <p>dog</p>
             */
            public Builder targetTerm(String targetTerm) {
                this.targetTerm = targetTerm;
                return this;
            }

            public CustomTerms build() {
                return new CustomTerms(this);
            } 

        } 

    }
}
