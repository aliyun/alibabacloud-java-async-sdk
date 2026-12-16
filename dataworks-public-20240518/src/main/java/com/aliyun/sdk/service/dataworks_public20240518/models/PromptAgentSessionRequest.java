// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link PromptAgentSessionRequest} extends {@link RequestModel}
 *
 * <p>PromptAgentSessionRequest</p>
 */
public class PromptAgentSessionRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Jsonrpc")
    private String jsonrpc;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Params")
    private Params params;

    private PromptAgentSessionRequest(Builder builder) {
        super(builder);
        this.id = builder.id;
        this.jsonrpc = builder.jsonrpc;
        this.params = builder.params;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PromptAgentSessionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return jsonrpc
     */
    public String getJsonrpc() {
        return this.jsonrpc;
    }

    /**
     * @return params
     */
    public Params getParams() {
        return this.params;
    }

    public static final class Builder extends Request.Builder<PromptAgentSessionRequest, Builder> {
        private String id; 
        private String jsonrpc; 
        private Params params; 

        private Builder() {
            super();
        } 

        private Builder(PromptAgentSessionRequest request) {
            super(request);
            this.id = request.id;
            this.jsonrpc = request.jsonrpc;
            this.params = request.params;
        } 

        /**
         * <p>The ID passed by the requester. This value is echoed back as is.</p>
         * 
         * <strong>example:</strong>
         * <p>1021418411</p>
         */
        public Builder id(String id) {
            this.putBodyParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>The JSON-RPC version. Fixed to 2.0.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0</p>
         */
        public Builder jsonrpc(String jsonrpc) {
            this.putBodyParameter("Jsonrpc", jsonrpc);
            this.jsonrpc = jsonrpc;
            return this;
        }

        /**
         * <p>The business parameters.</p>
         */
        public Builder params(Params params) {
            String paramsShrink = shrink(params, "Params", "json");
            this.putBodyParameter("Params", paramsShrink);
            this.params = params;
            return this;
        }

        @Override
        public PromptAgentSessionRequest build() {
            return new PromptAgentSessionRequest(this);
        } 

    } 

    /**
     * 
     * {@link PromptAgentSessionRequest} extends {@link TeaModel}
     *
     * <p>PromptAgentSessionRequest</p>
     */
    public static class InitialConfigOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("Model")
        private String model;

        @com.aliyun.core.annotation.NameInMap("ReasoningEffort")
        private String reasoningEffort;

        private InitialConfigOptions(Builder builder) {
            this.mode = builder.mode;
            this.model = builder.model;
            this.reasoningEffort = builder.reasoningEffort;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InitialConfigOptions create() {
            return builder().build();
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return model
         */
        public String getModel() {
            return this.model;
        }

        /**
         * @return reasoningEffort
         */
        public String getReasoningEffort() {
            return this.reasoningEffort;
        }

        public static final class Builder {
            private String mode; 
            private String model; 
            private String reasoningEffort; 

            private Builder() {
            } 

            private Builder(InitialConfigOptions model) {
                this.mode = model.mode;
                this.model = model.model;
                this.reasoningEffort = model.reasoningEffort;
            } 

            /**
             * <p>Supports plan, default, auto-edit, auto, and yolo. The permission mode is not changed due to model downgrade.</p>
             * 
             * <strong>example:</strong>
             * <p>plan</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>Specifies the model identifier to use for the current turn. If the model is offline, the runtime attempts to use the currently available default model.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen4-max</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>Supports none, default, low, medium, high, xhigh, and max. If the selected model does not support the specified reasoning effort, the default value of the model is used.</p>
             * 
             * <strong>example:</strong>
             * <p>high</p>
             */
            public Builder reasoningEffort(String reasoningEffort) {
                this.reasoningEffort = reasoningEffort;
                return this;
            }

            public InitialConfigOptions build() {
                return new InitialConfigOptions(this);
            } 

        } 

    }
    /**
     * 
     * {@link PromptAgentSessionRequest} extends {@link TeaModel}
     *
     * <p>PromptAgentSessionRequest</p>
     */
    public static class Meta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Context")
        private Object context;

        @com.aliyun.core.annotation.NameInMap("EnableFollowupSuggestions")
        private Boolean enableFollowupSuggestions;

        @com.aliyun.core.annotation.NameInMap("InitialConfigOptions")
        private InitialConfigOptions initialConfigOptions;

        private Meta(Builder builder) {
            this.context = builder.context;
            this.enableFollowupSuggestions = builder.enableFollowupSuggestions;
            this.initialConfigOptions = builder.initialConfigOptions;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Meta create() {
            return builder().build();
        }

        /**
         * @return context
         */
        public Object getContext() {
            return this.context;
        }

        /**
         * @return enableFollowupSuggestions
         */
        public Boolean getEnableFollowupSuggestions() {
            return this.enableFollowupSuggestions;
        }

        /**
         * @return initialConfigOptions
         */
        public InitialConfigOptions getInitialConfigOptions() {
            return this.initialConfigOptions;
        }

        public static final class Builder {
            private Object context; 
            private Boolean enableFollowupSuggestions; 
            private InitialConfigOptions initialConfigOptions; 

            private Builder() {
            } 

            private Builder(Meta model) {
                this.context = model.context;
                this.enableFollowupSuggestions = model.enableFollowupSuggestions;
                this.initialConfigOptions = model.initialConfigOptions;
            } 

            /**
             * <p>The map type. In custom agent scenarios, some placeholder parameters can be replaced by using this value.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *    &quot;key1&quot;: &quot;value1&quot;,
             *    &quot;key2&quot;: &quot;value2&quot;
             * }</p>
             */
            public Builder context(Object context) {
                this.context = context;
                return this;
            }

            /**
             * <p>Applies only to Data Agent runtimes that support turn-level configuration. A value of true requests up to three suggestions, false disables suggestions for the current turn, and omitting or passing null inherits the runtime settings. This value applies only to the current turn and is not saved as a session configuration. Subscribe to followup_suggestion through GetAgentSessionEvents, and display the suggestions for the current turn after receiving the successful final state of the Prompt. The absence of suggestions does not affect the completion of the response.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableFollowupSuggestions(Boolean enableFollowupSuggestions) {
                this.enableFollowupSuggestions = enableFollowupSuggestions;
                return this;
            }

            /**
             * <p>Model, Mode, and ReasoningEffort can be specified independently to overwrite the session and agent default configurations by field. These values participate only in the configuration parse for the current turn and are not saved as default values for the session or agent.</p>
             */
            public Builder initialConfigOptions(InitialConfigOptions initialConfigOptions) {
                this.initialConfigOptions = initialConfigOptions;
                return this;
            }

            public Meta build() {
                return new Meta(this);
            } 

        } 

    }
    /**
     * 
     * {@link PromptAgentSessionRequest} extends {@link TeaModel}
     *
     * <p>PromptAgentSessionRequest</p>
     */
    public static class PromptMeta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Hide")
        private Boolean hide;

        private PromptMeta(Builder builder) {
            this.hide = builder.hide;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PromptMeta create() {
            return builder().build();
        }

        /**
         * @return hide
         */
        public Boolean getHide() {
            return this.hide;
        }

        public static final class Builder {
            private Boolean hide; 

            private Builder() {
            } 

            private Builder(PromptMeta model) {
                this.hide = model.hide;
            } 

            /**
             * <p>Specifies whether to hide the prompt from the user. For example, if a user asks a question in the chat dialog box, such as &quot;Sales in the last 7 days&quot;, and the calling system retrieves some business domain knowledge through RAG before calling the API operation, this knowledge needs to be added to the agent context but not displayed to the user. In this case, you can set this value to true.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hide(Boolean hide) {
                this.hide = hide;
                return this;
            }

            public PromptMeta build() {
                return new PromptMeta(this);
            } 

        } 

    }
    /**
     * 
     * {@link PromptAgentSessionRequest} extends {@link TeaModel}
     *
     * <p>PromptAgentSessionRequest</p>
     */
    public static class Prompt extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Meta")
        private PromptMeta meta;

        @com.aliyun.core.annotation.NameInMap("MimeType")
        private String mimeType;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Long size;

        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Uri")
        private String uri;

        private Prompt(Builder builder) {
            this.description = builder.description;
            this.meta = builder.meta;
            this.mimeType = builder.mimeType;
            this.name = builder.name;
            this.size = builder.size;
            this.text = builder.text;
            this.title = builder.title;
            this.type = builder.type;
            this.uri = builder.uri;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Prompt create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return meta
         */
        public PromptMeta getMeta() {
            return this.meta;
        }

        /**
         * @return mimeType
         */
        public String getMimeType() {
            return this.mimeType;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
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

        /**
         * @return uri
         */
        public String getUri() {
            return this.uri;
        }

        public static final class Builder {
            private String description; 
            private PromptMeta meta; 
            private String mimeType; 
            private String name; 
            private Long size; 
            private String text; 
            private String title; 
            private String type; 
            private String uri; 

            private Builder() {
            } 

            private Builder(Prompt model) {
                this.description = model.description;
                this.meta = model.meta;
                this.mimeType = model.mimeType;
                this.name = model.name;
                this.size = model.size;
                this.text = model.text;
                this.title = model.title;
                this.type = model.type;
                this.uri = model.uri;
            } 

            /**
             * <p>The file description.</p>
             * 
             * <strong>example:</strong>
             * <p>Takes effect when Type is set to resource_link. Example value: Sales order details.csv</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The prompt metadata extended by DataWorks.</p>
             */
            public Builder meta(PromptMeta meta) {
                this.meta = meta;
                return this;
            }

            /**
             * <p>The MIME type of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>Takes effect when Type is set to resource_link. Example value: text/csv</p>
             */
            public Builder mimeType(String mimeType) {
                this.mimeType = mimeType;
                return this;
            }

            /**
             * <p>The file name.</p>
             * 
             * <strong>example:</strong>
             * <p>Takes effect when Type is set to resource_link. Example value: xxx.csv</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The size of the file, in bytes.</p>
             * <p>Takes effect only when Type is set to <code>resource_link</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>1231231</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            /**
             * <p><strong>The text content.</strong></p>
             * 
             * <strong>example:</strong>
             * <p>Takes effect when Type is set to text. Example value: Sales in the last 7 days</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * <p>The file title.</p>
             * 
             * <strong>example:</strong>
             * <p>Takes effect when Type is set to resource_link. Example value: Sales order details.csv</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p><strong>The content block type.</strong></p>
             * 
             * <strong>example:</strong>
             * <p>Currently supported values: text and resource_link</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The URI of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>Takes effect when Type is set to resource_link. Example value: oss://${bucket}/${ossKey}</p>
             */
            public Builder uri(String uri) {
                this.uri = uri;
                return this;
            }

            public Prompt build() {
                return new Prompt(this);
            } 

        } 

    }
    /**
     * 
     * {@link PromptAgentSessionRequest} extends {@link TeaModel}
     *
     * <p>PromptAgentSessionRequest</p>
     */
    public static class Params extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Meta")
        private Meta meta;

        @com.aliyun.core.annotation.NameInMap("Prompt")
        private java.util.List<Prompt> prompt;

        @com.aliyun.core.annotation.NameInMap("SessionId")
        private String sessionId;

        private Params(Builder builder) {
            this.meta = builder.meta;
            this.prompt = builder.prompt;
            this.sessionId = builder.sessionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Params create() {
            return builder().build();
        }

        /**
         * @return meta
         */
        public Meta getMeta() {
            return this.meta;
        }

        /**
         * @return prompt
         */
        public java.util.List<Prompt> getPrompt() {
            return this.prompt;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        public static final class Builder {
            private Meta meta; 
            private java.util.List<Prompt> prompt; 
            private String sessionId; 

            private Builder() {
            } 

            private Builder(Params model) {
                this.meta = model.meta;
                this.prompt = model.prompt;
                this.sessionId = model.sessionId;
            } 

            /**
             * <p>The extended metadata.</p>
             * <blockquote>
             * <p>Notice: If the name of the agent bound to the specified session is dataworks_ai_assistant_agent (AI Assistant Service), you must provide the instance ID of the AI Assistant Service in the Context.agent.instanceId field of the extended metadata.</notice></p>
             * </blockquote>
             */
            public Builder meta(Meta meta) {
                this.meta = meta;
                return this;
            }

            /**
             * <p>The array of user message content blocks. For more information, see <a href="https://agentclientprotocol.com/protocol/content">https://agentclientprotocol.com/protocol/content</a>.</p>
             */
            public Builder prompt(java.util.List<Prompt> prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>The ID of the target session. If the session does not exist, an SSE error frame is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>sess_0f12abc34</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            public Params build() {
                return new Params(this);
            } 

        } 

    }
}
