// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link CreateModelConnectionRequest} extends {@link RequestModel}
 *
 * <p>CreateModelConnectionRequest</p>
 */
public class CreateModelConnectionRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private CreateModelConnectionRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateModelConnectionRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.body = builder.body;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateModelConnectionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return body
     */
    public CreateModelConnectionRequestBody getBody() {
        return this.body;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateModelConnectionRequest, Builder> {
        private String workspaceId; 
        private CreateModelConnectionRequestBody body; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateModelConnectionRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.body = request.body;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-1</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The request body.</p>
         */
        public Builder body(CreateModelConnectionRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        /**
         * <p>The client token used for idempotence. This parameter is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>client-token-1</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateModelConnectionRequest build() {
            return new CreateModelConnectionRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateModelConnectionRequest} extends {@link TeaModel}
     *
     * <p>CreateModelConnectionRequest</p>
     */
    public static class Target extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("connectionId")
        private String connectionId;

        @com.aliyun.core.annotation.NameInMap("modelId")
        private String modelId;

        private Target(Builder builder) {
            this.connectionId = builder.connectionId;
            this.modelId = builder.modelId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Target create() {
            return builder().build();
        }

        /**
         * @return connectionId
         */
        public String getConnectionId() {
            return this.connectionId;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        public static final class Builder {
            private String connectionId; 
            private String modelId; 

            private Builder() {
            } 

            private Builder(Target model) {
                this.connectionId = model.connectionId;
                this.modelId = model.modelId;
            } 

            /**
             * <p>The ID of the fallback connection in the same workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>mc-2</p>
             */
            public Builder connectionId(String connectionId) {
                this.connectionId = connectionId;
                return this;
            }

            /**
             * <p>The ID of the model in the fallback connection.</p>
             * 
             * <strong>example:</strong>
             * <p>model-1</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            public Target build() {
                return new Target(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateModelConnectionRequest} extends {@link TeaModel}
     *
     * <p>CreateModelConnectionRequest</p>
     */
    public static class Config extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("target")
        private Target target;

        @com.aliyun.core.annotation.NameInMap("triggerScope")
        private String triggerScope;

        private Config(Builder builder) {
            this.target = builder.target;
            this.triggerScope = builder.triggerScope;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Config create() {
            return builder().build();
        }

        /**
         * @return target
         */
        public Target getTarget() {
            return this.target;
        }

        /**
         * @return triggerScope
         */
        public String getTriggerScope() {
            return this.triggerScope;
        }

        public static final class Builder {
            private Target target; 
            private String triggerScope; 

            private Builder() {
            } 

            private Builder(Config model) {
                this.target = model.target;
                this.triggerScope = model.triggerScope;
            } 

            /**
             * <p>The fallback target. A value of null indicates that the target is cleared, but the switch is retained.</p>
             */
            public Builder target(Target target) {
                this.target = target;
                return this;
            }

            /**
             * <p>The trigger scope. UPSTREAM_ONLY indicates upstream errors only. GATEWAY_AND_UPSTREAM indicates both gateway and upstream errors.</p>
             * 
             * <strong>example:</strong>
             * <p>UPSTREAM_ONLY</p>
             */
            public Builder triggerScope(String triggerScope) {
                this.triggerScope = triggerScope;
                return this;
            }

            public Config build() {
                return new Config(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateModelConnectionRequest} extends {@link TeaModel}
     *
     * <p>CreateModelConnectionRequest</p>
     */
    public static class Fallback extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("config")
        private Config config;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private Fallback(Builder builder) {
            this.config = builder.config;
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Fallback create() {
            return builder().build();
        }

        /**
         * @return config
         */
        public Config getConfig() {
            return this.config;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private Config config; 
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(Fallback model) {
                this.config = model.config;
                this.enabled = model.enabled;
            } 

            /**
             * <p>The fallback parameters. When this parameter is passed, the entire configuration is replaced. Null values are not accepted.</p>
             */
            public Builder config(Config config) {
                this.config = config;
                return this;
            }

            /**
             * <p>Specifies whether to enable the feature. If the feature is disabled, the parameters are retained. If the feature is enabled and the target is empty, the fallback is not executed.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public Fallback build() {
                return new Fallback(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateModelConnectionRequest} extends {@link TeaModel}
     *
     * <p>CreateModelConnectionRequest</p>
     */
    public static class RetryConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("maxRetries")
        private Integer maxRetries;

        private RetryConfig(Builder builder) {
            this.maxRetries = builder.maxRetries;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RetryConfig create() {
            return builder().build();
        }

        /**
         * @return maxRetries
         */
        public Integer getMaxRetries() {
            return this.maxRetries;
        }

        public static final class Builder {
            private Integer maxRetries; 

            private Builder() {
            } 

            private Builder(RetryConfig model) {
                this.maxRetries = model.maxRetries;
            } 

            /**
             * <p>The maximum number of retries. Valid values: 1 to 10. This number does not include the initial call.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder maxRetries(Integer maxRetries) {
                this.maxRetries = maxRetries;
                return this;
            }

            public RetryConfig build() {
                return new RetryConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateModelConnectionRequest} extends {@link TeaModel}
     *
     * <p>CreateModelConnectionRequest</p>
     */
    public static class Retry extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("config")
        private RetryConfig config;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private Retry(Builder builder) {
            this.config = builder.config;
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Retry create() {
            return builder().build();
        }

        /**
         * @return config
         */
        public RetryConfig getConfig() {
            return this.config;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private RetryConfig config; 
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(Retry model) {
                this.config = model.config;
                this.enabled = model.enabled;
            } 

            /**
             * <p>The basic retry parameters. When this parameter is passed, the entire configuration is replaced. Null values are not accepted.</p>
             */
            public Builder config(RetryConfig config) {
                this.config = config;
                return this;
            }

            /**
             * <p>Specifies whether to enable the feature. If this parameter is missing, the original value is retained.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public Retry build() {
                return new Retry(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateModelConnectionRequest} extends {@link TeaModel}
     *
     * <p>CreateModelConnectionRequest</p>
     */
    public static class TimeoutConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("seconds")
        private Integer seconds;

        private TimeoutConfig(Builder builder) {
            this.seconds = builder.seconds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TimeoutConfig create() {
            return builder().build();
        }

        /**
         * @return seconds
         */
        public Integer getSeconds() {
            return this.seconds;
        }

        public static final class Builder {
            private Integer seconds; 

            private Builder() {
            } 

            private Builder(TimeoutConfig model) {
                this.seconds = model.seconds;
            } 

            /**
             * <p>The timeout period in seconds. The value must be a non-negative integer. A value of 0 indicates no limit.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder seconds(Integer seconds) {
                this.seconds = seconds;
                return this;
            }

            public TimeoutConfig build() {
                return new TimeoutConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateModelConnectionRequest} extends {@link TeaModel}
     *
     * <p>CreateModelConnectionRequest</p>
     */
    public static class Timeout extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("config")
        private TimeoutConfig config;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private Timeout(Builder builder) {
            this.config = builder.config;
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Timeout create() {
            return builder().build();
        }

        /**
         * @return config
         */
        public TimeoutConfig getConfig() {
            return this.config;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private TimeoutConfig config; 
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(Timeout model) {
                this.config = model.config;
                this.enabled = model.enabled;
            } 

            /**
             * <p>The request timeout parameters. When this parameter is passed, the entire configuration is replaced. Null values are not accepted.</p>
             */
            public Builder config(TimeoutConfig config) {
                this.config = config;
                return this;
            }

            /**
             * <p>Specifies whether to enable the feature. If this parameter is missing, the original value is retained.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public Timeout build() {
                return new Timeout(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateModelConnectionRequest} extends {@link TeaModel}
     *
     * <p>CreateModelConnectionRequest</p>
     */
    public static class Governance extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fallback")
        private Fallback fallback;

        @com.aliyun.core.annotation.NameInMap("retry")
        private Retry retry;

        @com.aliyun.core.annotation.NameInMap("timeout")
        private Timeout timeout;

        private Governance(Builder builder) {
            this.fallback = builder.fallback;
            this.retry = builder.retry;
            this.timeout = builder.timeout;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Governance create() {
            return builder().build();
        }

        /**
         * @return fallback
         */
        public Fallback getFallback() {
            return this.fallback;
        }

        /**
         * @return retry
         */
        public Retry getRetry() {
            return this.retry;
        }

        /**
         * @return timeout
         */
        public Timeout getTimeout() {
            return this.timeout;
        }

        public static final class Builder {
            private Fallback fallback; 
            private Retry retry; 
            private Timeout timeout; 

            private Builder() {
            } 

            private Builder(Governance model) {
                this.fallback = model.fallback;
                this.retry = model.retry;
                this.timeout = model.timeout;
            } 

            /**
             * <p>The fallback model configuration.</p>
             */
            public Builder fallback(Fallback fallback) {
                this.fallback = fallback;
                return this;
            }

            /**
             * <p>The basic retry configuration.</p>
             */
            public Builder retry(Retry retry) {
                this.retry = retry;
                return this;
            }

            /**
             * <p>The request timeout configuration.</p>
             */
            public Builder timeout(Timeout timeout) {
                this.timeout = timeout;
                return this;
            }

            public Governance build() {
                return new Governance(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateModelConnectionRequest} extends {@link TeaModel}
     *
     * <p>CreateModelConnectionRequest</p>
     */
    public static class CreateModelConnectionRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("apiKeys")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> apiKeys;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("endpoint")
        @com.aliyun.core.annotation.Validation(required = true)
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("governance")
        private Governance governance;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("providerType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String providerType;

        private CreateModelConnectionRequestBody(Builder builder) {
            this.apiKeys = builder.apiKeys;
            this.description = builder.description;
            this.endpoint = builder.endpoint;
            this.governance = builder.governance;
            this.name = builder.name;
            this.protocol = builder.protocol;
            this.providerType = builder.providerType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateModelConnectionRequestBody create() {
            return builder().build();
        }

        /**
         * @return apiKeys
         */
        public java.util.List<String> getApiKeys() {
            return this.apiKeys;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return endpoint
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return governance
         */
        public Governance getGovernance() {
            return this.governance;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return providerType
         */
        public String getProviderType() {
            return this.providerType;
        }

        public static final class Builder {
            private java.util.List<String> apiKeys; 
            private String description; 
            private String endpoint; 
            private Governance governance; 
            private String name; 
            private String protocol; 
            private String providerType; 

            private Builder() {
            } 

            private Builder(CreateModelConnectionRequestBody model) {
                this.apiKeys = model.apiKeys;
                this.description = model.description;
                this.endpoint = model.endpoint;
                this.governance = model.governance;
                this.name = model.name;
                this.protocol = model.protocol;
                this.providerType = model.providerType;
            } 

            /**
             * <p>The list of API keys used to access the upstream model service. The list must contain at least one non-empty value.</p>
             * <p>This parameter is required.</p>
             */
            public Builder apiKeys(java.util.List<String> apiKeys) {
                this.apiKeys = apiKeys;
                return this;
            }

            /**
             * <p>The description of the model connection. The description can be up to 255 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>description</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The absolute HTTP or HTTPS URL of the upstream model service. The URL can be up to 1,024 characters in length.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://dashscope.aliyuncs.com/compatible-mode/v1">https://dashscope.aliyuncs.com/compatible-mode/v1</a></p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The model governance configuration. You can configure throttling, request timeout, basic retry, and fallback model policies when you create a connection. Policies that are not provided are not enabled.</p>
             */
            public Builder governance(Governance governance) {
                this.governance = governance;
                return this;
            }

            /**
             * <p>The name of the model connection. The name must be 1 to 128 non-whitespace characters in length.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>name</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The model invoke protocol. Currently, only OpenAI/v1 is supported. If the Settings are not specified during model creation, this default value is used.</p>
             * 
             * <strong>example:</strong>
             * <p>OpenAI/v1</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The model provider type. Predefined providers can be queried by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListPredefinedModelProviders">ListPredefinedModelProviders</a>. The custom, anthropic, and gemini types are also supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen</p>
             */
            public Builder providerType(String providerType) {
                this.providerType = providerType;
                return this;
            }

            public CreateModelConnectionRequestBody build() {
                return new CreateModelConnectionRequestBody(this);
            } 

        } 

    }
}
