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
 * {@link GetModelConnectionResponseBody} extends {@link TeaModel}
 *
 * <p>GetModelConnectionResponseBody</p>
 */
public class GetModelConnectionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private GetModelConnectionResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetModelConnectionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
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
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetModelConnectionResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business status code. A value of SUCCESS indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The detailed information about the model connection.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code. A value of 200 indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The request processing result message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>request-1</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request succeeded.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetModelConnectionResponseBody build() {
            return new GetModelConnectionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetModelConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelConnectionResponseBody</p>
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
             * <p>The model ID in the fallback connection.</p>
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
     * {@link GetModelConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelConnectionResponseBody</p>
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
             * <p>The fallback target. A value of null clears the target but retains the switch.</p>
             */
            public Builder target(Target target) {
                this.target = target;
                return this;
            }

            /**
             * <p>The trigger scope. Valid values: UPSTREAM_ONLY for upstream errors only, and GATEWAY_AND_UPSTREAM for both gateway and upstream errors.</p>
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
     * {@link GetModelConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelConnectionResponseBody</p>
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
             * <p>The fallback parameters. The entire configuration is replaced when this parameter is passed. Null values are not accepted.</p>
             */
            public Builder config(Config config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The switch. Parameters are retained when the feature is disabled. Fallback is not executed when the feature is enabled and the target is empty.</p>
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
     * {@link GetModelConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelConnectionResponseBody</p>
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
             * <p>The number of retries. Valid values: 1 to 10, excluding the initial call.</p>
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
     * {@link GetModelConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelConnectionResponseBody</p>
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
             * <p>The basic retry parameters. The entire configuration is replaced when this parameter is passed. Null values are not accepted.</p>
             */
            public Builder config(RetryConfig config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The switch. The original value is retained if this parameter is missing.</p>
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
     * {@link GetModelConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelConnectionResponseBody</p>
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
             * <p>The timeout period in seconds. The value must be a non-negative integer. A value of 0 indicates no limit for this item.</p>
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
     * {@link GetModelConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelConnectionResponseBody</p>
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
             * <p>The request timeout parameters. The entire configuration is replaced when this parameter is passed. Null values are not accepted.</p>
             */
            public Builder config(TimeoutConfig config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The switch. The original value is retained if this parameter is missing.</p>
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
     * {@link GetModelConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelConnectionResponseBody</p>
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
     * {@link GetModelConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>GetModelConnectionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("apiKeyCount")
        private Integer apiKeyCount;

        @com.aliyun.core.annotation.NameInMap("apiKeys")
        private java.util.List<String> apiKeys;

        @com.aliyun.core.annotation.NameInMap("connectionId")
        private String connectionId;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("credentialConfigured")
        private Boolean credentialConfigured;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("endpoint")
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("governance")
        private Governance governance;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("providerType")
        private String providerType;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("statusReason")
        private String statusReason;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private String updatedAt;

        @com.aliyun.core.annotation.NameInMap("workspaceId")
        private String workspaceId;

        private Data(Builder builder) {
            this.apiKeyCount = builder.apiKeyCount;
            this.apiKeys = builder.apiKeys;
            this.connectionId = builder.connectionId;
            this.createdAt = builder.createdAt;
            this.credentialConfigured = builder.credentialConfigured;
            this.description = builder.description;
            this.endpoint = builder.endpoint;
            this.governance = builder.governance;
            this.name = builder.name;
            this.protocol = builder.protocol;
            this.providerType = builder.providerType;
            this.regionId = builder.regionId;
            this.status = builder.status;
            this.statusReason = builder.statusReason;
            this.updatedAt = builder.updatedAt;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return apiKeyCount
         */
        public Integer getApiKeyCount() {
            return this.apiKeyCount;
        }

        /**
         * @return apiKeys
         */
        public java.util.List<String> getApiKeys() {
            return this.apiKeys;
        }

        /**
         * @return connectionId
         */
        public String getConnectionId() {
            return this.connectionId;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return credentialConfigured
         */
        public Boolean getCredentialConfigured() {
            return this.credentialConfigured;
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

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return statusReason
         */
        public String getStatusReason() {
            return this.statusReason;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public static final class Builder {
            private Integer apiKeyCount; 
            private java.util.List<String> apiKeys; 
            private String connectionId; 
            private String createdAt; 
            private Boolean credentialConfigured; 
            private String description; 
            private String endpoint; 
            private Governance governance; 
            private String name; 
            private String protocol; 
            private String providerType; 
            private String regionId; 
            private String status; 
            private String statusReason; 
            private String updatedAt; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.apiKeyCount = model.apiKeyCount;
                this.apiKeys = model.apiKeys;
                this.connectionId = model.connectionId;
                this.createdAt = model.createdAt;
                this.credentialConfigured = model.credentialConfigured;
                this.description = model.description;
                this.endpoint = model.endpoint;
                this.governance = model.governance;
                this.name = model.name;
                this.protocol = model.protocol;
                this.providerType = model.providerType;
                this.regionId = model.regionId;
                this.status = model.status;
                this.statusReason = model.statusReason;
                this.updatedAt = model.updatedAt;
                this.workspaceId = model.workspaceId;
            } 

            /**
             * <p>The number of API keys configured in the model connection.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder apiKeyCount(Integer apiKeyCount) {
                this.apiKeyCount = apiKeyCount;
                return this;
            }

            /**
             * <p>The list of API keys used to access the upstream model service. The list must contain at least one non-empty value.</p>
             */
            public Builder apiKeys(java.util.List<String> apiKeys) {
                this.apiKeys = apiKeys;
                return this;
            }

            /**
             * <p>The model connection ID.</p>
             * 
             * <strong>example:</strong>
             * <p>mc-1</p>
             */
            public Builder connectionId(String connectionId) {
                this.connectionId = connectionId;
                return this;
            }

            /**
             * <p>The time when the resource was created. The time follows the RFC 3339 UTC format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-09T00:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>Indicates whether access credentials are configured for the model connection.</p>
             */
            public Builder credentialConfigured(Boolean credentialConfigured) {
                this.credentialConfigured = credentialConfigured;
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
             * 
             * <strong>example:</strong>
             * <p><a href="https://dashscope.aliyuncs.com/compatible-mode/v1">https://dashscope.aliyuncs.com/compatible-mode/v1</a></p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The current governance configuration saved for the model connection, including rate limiting, request timeout, basic retry, and fallback model policies.</p>
             */
            public Builder governance(Governance governance) {
                this.governance = governance;
                return this;
            }

            /**
             * <p>The name of the model connection. The name must be 1 to 128 non-whitespace characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>name</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The protocol to invoke the model. Currently, only OpenAI/v1 is supported. If Settings are not specified during model creation for the connection, this default value is used.</p>
             * 
             * <strong>example:</strong>
             * <p>OpenAI/v1</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The model provider type.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen</p>
             */
            public Builder providerType(String providerType) {
                this.providerType = providerType;
                return this;
            }

            /**
             * <p>The region ID of the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The resource status.</p>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The failure summary returned when the model connection fails to be published or when deletion fails but the connection remains in the Deleting state. This field is empty for other states.</p>
             * 
             * <strong>example:</strong>
             * <p>GatewayOperationException</p>
             */
            public Builder statusReason(String statusReason) {
                this.statusReason = statusReason;
                return this;
            }

            /**
             * <p>The time when the resource was last updated. The time follows the RFC 3339 UTC format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-09T00:00:00Z</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            /**
             * <p>The workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ws-1</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
