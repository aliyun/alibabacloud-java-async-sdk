// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link HttpApiPolicyConfigs} extends {@link TeaModel}
 *
 * <p>HttpApiPolicyConfigs</p>
 */
public class HttpApiPolicyConfigs extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("aiBasicGuardrailConfig")
    private AiBasicGuardrailConfig aiBasicGuardrailConfig;

    @com.aliyun.core.annotation.NameInMap("aiCacheConfig")
    private AiCacheConfig aiCacheConfig;

    @com.aliyun.core.annotation.NameInMap("aiFallbackConfig")
    private AiFallbackConfig aiFallbackConfig;

    @com.aliyun.core.annotation.NameInMap("aiNetworkSearchConfig")
    private AiNetworkSearchConfig aiNetworkSearchConfig;

    @com.aliyun.core.annotation.NameInMap("aiSecurityGuardConfig")
    private AiSecurityGuardConfig aiSecurityGuardConfig;

    @com.aliyun.core.annotation.NameInMap("aiStatisticsConfig")
    private AiStatisticsConfig aiStatisticsConfig;

    @com.aliyun.core.annotation.NameInMap("aiTokenRateLimitConfig")
    @Deprecated
    private AiTokenRateLimitConfig aiTokenRateLimitConfig;

    @com.aliyun.core.annotation.NameInMap("aiToolSelectionConfig")
    private AiToolSelectionConfig aiToolSelectionConfig;

    @com.aliyun.core.annotation.NameInMap("enable")
    private Boolean enable;

    @com.aliyun.core.annotation.NameInMap("policyReference")
    private HttpApiPolicyReference policyReference;

    @com.aliyun.core.annotation.NameInMap("semanticRouterConfig")
    private SemanticRouterConfig semanticRouterConfig;

    @com.aliyun.core.annotation.NameInMap("systemParametersConfig")
    private HttpRouteSystemParameters systemParametersConfig;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private HttpApiPolicyConfigs(Builder builder) {
        this.aiBasicGuardrailConfig = builder.aiBasicGuardrailConfig;
        this.aiCacheConfig = builder.aiCacheConfig;
        this.aiFallbackConfig = builder.aiFallbackConfig;
        this.aiNetworkSearchConfig = builder.aiNetworkSearchConfig;
        this.aiSecurityGuardConfig = builder.aiSecurityGuardConfig;
        this.aiStatisticsConfig = builder.aiStatisticsConfig;
        this.aiTokenRateLimitConfig = builder.aiTokenRateLimitConfig;
        this.aiToolSelectionConfig = builder.aiToolSelectionConfig;
        this.enable = builder.enable;
        this.policyReference = builder.policyReference;
        this.semanticRouterConfig = builder.semanticRouterConfig;
        this.systemParametersConfig = builder.systemParametersConfig;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static HttpApiPolicyConfigs create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aiBasicGuardrailConfig
     */
    public AiBasicGuardrailConfig getAiBasicGuardrailConfig() {
        return this.aiBasicGuardrailConfig;
    }

    /**
     * @return aiCacheConfig
     */
    public AiCacheConfig getAiCacheConfig() {
        return this.aiCacheConfig;
    }

    /**
     * @return aiFallbackConfig
     */
    public AiFallbackConfig getAiFallbackConfig() {
        return this.aiFallbackConfig;
    }

    /**
     * @return aiNetworkSearchConfig
     */
    public AiNetworkSearchConfig getAiNetworkSearchConfig() {
        return this.aiNetworkSearchConfig;
    }

    /**
     * @return aiSecurityGuardConfig
     */
    public AiSecurityGuardConfig getAiSecurityGuardConfig() {
        return this.aiSecurityGuardConfig;
    }

    /**
     * @return aiStatisticsConfig
     */
    public AiStatisticsConfig getAiStatisticsConfig() {
        return this.aiStatisticsConfig;
    }

    /**
     * @return aiTokenRateLimitConfig
     */
    public AiTokenRateLimitConfig getAiTokenRateLimitConfig() {
        return this.aiTokenRateLimitConfig;
    }

    /**
     * @return aiToolSelectionConfig
     */
    public AiToolSelectionConfig getAiToolSelectionConfig() {
        return this.aiToolSelectionConfig;
    }

    /**
     * @return enable
     */
    public Boolean getEnable() {
        return this.enable;
    }

    /**
     * @return policyReference
     */
    public HttpApiPolicyReference getPolicyReference() {
        return this.policyReference;
    }

    /**
     * @return semanticRouterConfig
     */
    public SemanticRouterConfig getSemanticRouterConfig() {
        return this.semanticRouterConfig;
    }

    /**
     * @return systemParametersConfig
     */
    public HttpRouteSystemParameters getSystemParametersConfig() {
        return this.systemParametersConfig;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private AiBasicGuardrailConfig aiBasicGuardrailConfig; 
        private AiCacheConfig aiCacheConfig; 
        private AiFallbackConfig aiFallbackConfig; 
        private AiNetworkSearchConfig aiNetworkSearchConfig; 
        private AiSecurityGuardConfig aiSecurityGuardConfig; 
        private AiStatisticsConfig aiStatisticsConfig; 
        private AiTokenRateLimitConfig aiTokenRateLimitConfig; 
        private AiToolSelectionConfig aiToolSelectionConfig; 
        private Boolean enable; 
        private HttpApiPolicyReference policyReference; 
        private SemanticRouterConfig semanticRouterConfig; 
        private HttpRouteSystemParameters systemParametersConfig; 
        private String type; 

        private Builder() {
        } 

        private Builder(HttpApiPolicyConfigs model) {
            this.aiBasicGuardrailConfig = model.aiBasicGuardrailConfig;
            this.aiCacheConfig = model.aiCacheConfig;
            this.aiFallbackConfig = model.aiFallbackConfig;
            this.aiNetworkSearchConfig = model.aiNetworkSearchConfig;
            this.aiSecurityGuardConfig = model.aiSecurityGuardConfig;
            this.aiStatisticsConfig = model.aiStatisticsConfig;
            this.aiTokenRateLimitConfig = model.aiTokenRateLimitConfig;
            this.aiToolSelectionConfig = model.aiToolSelectionConfig;
            this.enable = model.enable;
            this.policyReference = model.policyReference;
            this.semanticRouterConfig = model.semanticRouterConfig;
            this.systemParametersConfig = model.systemParametersConfig;
            this.type = model.type;
        } 

        /**
         * <p>The optional configuration object used only for the AiBasicGuardrail policy. This object is at the same level as the enable field of the policy item. The display field indicates read-only display eligibility. The responseEnabled field controls response detection, and the responseMode field only processes asynchronous requests. If an update omits the response fields or the configuration object, the saved values are retained. If no saved values exist, Detection and Response is enabled by default and no response pattern is declared. To only enable or disable protection, modify the outer enable field and retain other required API parameters. You do not need to pass this object.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;responseEnabled&quot;:true}</p>
         */
        public Builder aiBasicGuardrailConfig(AiBasicGuardrailConfig aiBasicGuardrailConfig) {
            this.aiBasicGuardrailConfig = aiBasicGuardrailConfig;
            return this;
        }

        /**
         * <p>The AI cache configuration.</p>
         */
        public Builder aiCacheConfig(AiCacheConfig aiCacheConfig) {
            this.aiCacheConfig = aiCacheConfig;
            return this;
        }

        /**
         * <p>The AI fallback configuration.</p>
         */
        public Builder aiFallbackConfig(AiFallbackConfig aiFallbackConfig) {
            this.aiFallbackConfig = aiFallbackConfig;
            return this;
        }

        /**
         * <p>The AI web search configuration.</p>
         */
        public Builder aiNetworkSearchConfig(AiNetworkSearchConfig aiNetworkSearchConfig) {
            this.aiNetworkSearchConfig = aiNetworkSearchConfig;
            return this;
        }

        /**
         * <p>The AI security Protection Settings.</p>
         */
        public Builder aiSecurityGuardConfig(AiSecurityGuardConfig aiSecurityGuardConfig) {
            this.aiSecurityGuardConfig = aiSecurityGuardConfig;
            return this;
        }

        /**
         * <p>The AI statistics configuration.</p>
         */
        public Builder aiStatisticsConfig(AiStatisticsConfig aiStatisticsConfig) {
            this.aiStatisticsConfig = aiStatisticsConfig;
            return this;
        }

        /**
         * <p>The AI token rate limit configuration.</p>
         */
        public Builder aiTokenRateLimitConfig(AiTokenRateLimitConfig aiTokenRateLimitConfig) {
            this.aiTokenRateLimitConfig = aiTokenRateLimitConfig;
            return this;
        }

        /**
         * <p>The AI tool selection configuration.</p>
         */
        public Builder aiToolSelectionConfig(AiToolSelectionConfig aiToolSelectionConfig) {
            this.aiToolSelectionConfig = aiToolSelectionConfig;
            return this;
        }

        /**
         * <p>Specifies whether the policy is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enable(Boolean enable) {
            this.enable = enable;
            return this;
        }

        /**
         * <p>The read-only compatibility reference. GetHttpApi returns the policyId or policyAttachmentId for ModelAPI AiTokenRateLimit. This reference must be removed before the write path is persisted and must not be used as a bind or unbind instruction.</p>
         */
        public Builder policyReference(HttpApiPolicyReference policyReference) {
            this.policyReference = policyReference;
            return this;
        }

        /**
         * <p>The semantic routing configuration.</p>
         */
        public Builder semanticRouterConfig(SemanticRouterConfig semanticRouterConfig) {
            this.semanticRouterConfig = semanticRouterConfig;
            return this;
        }

        /**
         * <p>The SystemParameters policy used only for standard HTTP routes of the dedicated gateway in the Professional Edition. You must provide the configuration object when the policy is enabled and can omit it when the policy is disabled. The policy takes effect when the route is published.</p>
         */
        public Builder systemParametersConfig(HttpRouteSystemParameters systemParametersConfig) {
            this.systemParametersConfig = systemParametersConfig;
            return this;
        }

        /**
         * <p>The policy templatetype.</p>
         * 
         * <strong>example:</strong>
         * <p>K8S</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public HttpApiPolicyConfigs build() {
            return new HttpApiPolicyConfigs(this);
        } 

    } 

    /**
     * 
     * {@link HttpApiPolicyConfigs} extends {@link TeaModel}
     *
     * <p>HttpApiPolicyConfigs</p>
     */
    public static class SemanticRouterConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("timeoutMillisecond")
        private Integer timeoutMillisecond;

        private SemanticRouterConfig(Builder builder) {
            this.timeoutMillisecond = builder.timeoutMillisecond;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SemanticRouterConfig create() {
            return builder().build();
        }

        /**
         * @return timeoutMillisecond
         */
        public Integer getTimeoutMillisecond() {
            return this.timeoutMillisecond;
        }

        public static final class Builder {
            private Integer timeoutMillisecond; 

            private Builder() {
            } 

            private Builder(SemanticRouterConfig model) {
                this.timeoutMillisecond = model.timeoutMillisecond;
            } 

            /**
             * <p>The timeout period in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2000</p>
             */
            public Builder timeoutMillisecond(Integer timeoutMillisecond) {
                this.timeoutMillisecond = timeoutMillisecond;
                return this;
            }

            public SemanticRouterConfig build() {
                return new SemanticRouterConfig(this);
            } 

        } 

    }
}
