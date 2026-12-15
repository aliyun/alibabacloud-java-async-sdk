// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link AskDlfUsageSummary} extends {@link TeaModel}
 *
 * <p>AskDlfUsageSummary</p>
 */
public class AskDlfUsageSummary extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("dataAsOf")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long dataAsOf;

    @com.aliyun.core.annotation.NameInMap("groups")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Groups> groups;

    private AskDlfUsageSummary(Builder builder) {
        this.dataAsOf = builder.dataAsOf;
        this.groups = builder.groups;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AskDlfUsageSummary create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataAsOf
     */
    public Long getDataAsOf() {
        return this.dataAsOf;
    }

    /**
     * @return groups
     */
    public java.util.List<Groups> getGroups() {
        return this.groups;
    }

    public static final class Builder {
        private Long dataAsOf; 
        private java.util.List<Groups> groups; 

        private Builder() {
        } 

        private Builder(AskDlfUsageSummary model) {
            this.dataAsOf = model.dataAsOf;
            this.groups = model.groups;
        } 

        /**
         * <p>The time of this query, in UNIX milliseconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1796227200000</p>
         */
        public Builder dataAsOf(Long dataAsOf) {
            this.dataAsOf = dataAsOf;
            return this;
        }

        /**
         * <p>The grouping details of the confirmed usage.</p>
         * <p>This parameter is required.</p>
         */
        public Builder groups(java.util.List<Groups> groups) {
            this.groups = groups;
            return this;
        }

        public AskDlfUsageSummary build() {
            return new AskDlfUsageSummary(this);
        } 

    } 

    /**
     * 
     * {@link AskDlfUsageSummary} extends {@link TeaModel}
     *
     * <p>AskDlfUsageSummary</p>
     */
    public static class Groups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cacheCreationTokens")
        private String cacheCreationTokens;

        @com.aliyun.core.annotation.NameInMap("cacheMode")
        private String cacheMode;

        @com.aliyun.core.annotation.NameInMap("cachedTokens")
        private String cachedTokens;

        @com.aliyun.core.annotation.NameInMap("date")
        private String date;

        @com.aliyun.core.annotation.NameInMap("deploymentScope")
        private String deploymentScope;

        @com.aliyun.core.annotation.NameInMap("imageTokens")
        private String imageTokens;

        @com.aliyun.core.annotation.NameInMap("inputTier")
        private String inputTier;

        @com.aliyun.core.annotation.NameInMap("inputTokens")
        private String inputTokens;

        @com.aliyun.core.annotation.NameInMap("model")
        private String model;

        @com.aliyun.core.annotation.NameInMap("outputTokens")
        private String outputTokens;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("providerRegion")
        private String providerRegion;

        @com.aliyun.core.annotation.NameInMap("regularInputTokens")
        private String regularInputTokens;

        @com.aliyun.core.annotation.NameInMap("requestCount")
        private String requestCount;

        @com.aliyun.core.annotation.NameInMap("sourceSystem")
        private String sourceSystem;

        @com.aliyun.core.annotation.NameInMap("textTokens")
        private String textTokens;

        @com.aliyun.core.annotation.NameInMap("usageScene")
        private String usageScene;

        private Groups(Builder builder) {
            this.cacheCreationTokens = builder.cacheCreationTokens;
            this.cacheMode = builder.cacheMode;
            this.cachedTokens = builder.cachedTokens;
            this.date = builder.date;
            this.deploymentScope = builder.deploymentScope;
            this.imageTokens = builder.imageTokens;
            this.inputTier = builder.inputTier;
            this.inputTokens = builder.inputTokens;
            this.model = builder.model;
            this.outputTokens = builder.outputTokens;
            this.protocol = builder.protocol;
            this.providerRegion = builder.providerRegion;
            this.regularInputTokens = builder.regularInputTokens;
            this.requestCount = builder.requestCount;
            this.sourceSystem = builder.sourceSystem;
            this.textTokens = builder.textTokens;
            this.usageScene = builder.usageScene;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Groups create() {
            return builder().build();
        }

        /**
         * @return cacheCreationTokens
         */
        public String getCacheCreationTokens() {
            return this.cacheCreationTokens;
        }

        /**
         * @return cacheMode
         */
        public String getCacheMode() {
            return this.cacheMode;
        }

        /**
         * @return cachedTokens
         */
        public String getCachedTokens() {
            return this.cachedTokens;
        }

        /**
         * @return date
         */
        public String getDate() {
            return this.date;
        }

        /**
         * @return deploymentScope
         */
        public String getDeploymentScope() {
            return this.deploymentScope;
        }

        /**
         * @return imageTokens
         */
        public String getImageTokens() {
            return this.imageTokens;
        }

        /**
         * @return inputTier
         */
        public String getInputTier() {
            return this.inputTier;
        }

        /**
         * @return inputTokens
         */
        public String getInputTokens() {
            return this.inputTokens;
        }

        /**
         * @return model
         */
        public String getModel() {
            return this.model;
        }

        /**
         * @return outputTokens
         */
        public String getOutputTokens() {
            return this.outputTokens;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return providerRegion
         */
        public String getProviderRegion() {
            return this.providerRegion;
        }

        /**
         * @return regularInputTokens
         */
        public String getRegularInputTokens() {
            return this.regularInputTokens;
        }

        /**
         * @return requestCount
         */
        public String getRequestCount() {
            return this.requestCount;
        }

        /**
         * @return sourceSystem
         */
        public String getSourceSystem() {
            return this.sourceSystem;
        }

        /**
         * @return textTokens
         */
        public String getTextTokens() {
            return this.textTokens;
        }

        /**
         * @return usageScene
         */
        public String getUsageScene() {
            return this.usageScene;
        }

        public static final class Builder {
            private String cacheCreationTokens; 
            private String cacheMode; 
            private String cachedTokens; 
            private String date; 
            private String deploymentScope; 
            private String imageTokens; 
            private String inputTier; 
            private String inputTokens; 
            private String model; 
            private String outputTokens; 
            private String protocol; 
            private String providerRegion; 
            private String regularInputTokens; 
            private String requestCount; 
            private String sourceSystem; 
            private String textTokens; 
            private String usageScene; 

            private Builder() {
            } 

            private Builder(Groups model) {
                this.cacheCreationTokens = model.cacheCreationTokens;
                this.cacheMode = model.cacheMode;
                this.cachedTokens = model.cachedTokens;
                this.date = model.date;
                this.deploymentScope = model.deploymentScope;
                this.imageTokens = model.imageTokens;
                this.inputTier = model.inputTier;
                this.inputTokens = model.inputTokens;
                this.model = model.model;
                this.outputTokens = model.outputTokens;
                this.protocol = model.protocol;
                this.providerRegion = model.providerRegion;
                this.regularInputTokens = model.regularInputTokens;
                this.requestCount = model.requestCount;
                this.sourceSystem = model.sourceSystem;
                this.textTokens = model.textTokens;
                this.usageScene = model.usageScene;
            } 

            /**
             * <p>The number of cache creation input tokens, as a decimal integer string. This field can be empty if unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder cacheCreationTokens(String cacheCreationTokens) {
                this.cacheCreationTokens = cacheCreationTokens;
                return this;
            }

            /**
             * <p>The cache mode.</p>
             * 
             * <strong>example:</strong>
             * <p>IMPLICIT</p>
             */
            public Builder cacheMode(String cacheMode) {
                this.cacheMode = cacheMode;
                return this;
            }

            /**
             * <p>The number of cache hit input tokens, as a decimal integer string. This field can be empty if unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>256</p>
             */
            public Builder cachedTokens(String cachedTokens) {
                this.cachedTokens = cachedTokens;
                return this;
            }

            /**
             * <p>The calendar day in UTC+8 when grouped by day, in the YYYY-MM-DD format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02</p>
             */
            public Builder date(String date) {
                this.date = date;
                return this;
            }

            /**
             * <p>The deployment scope of Model Studio.</p>
             * 
             * <strong>example:</strong>
             * <p>MAINLAND_CHINA</p>
             */
            public Builder deploymentScope(String deploymentScope) {
                this.deploymentScope = deploymentScope;
                return this;
            }

            /**
             * <p>The number of image input tokens, as a decimal integer string. This field can be empty if unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder imageTokens(String imageTokens) {
                this.imageTokens = imageTokens;
                return this;
            }

            /**
             * <p>The input volume range for a single call.</p>
             * 
             * <strong>example:</strong>
             * <p>0_TO_1M</p>
             */
            public Builder inputTier(String inputTier) {
                this.inputTier = inputTier;
                return this;
            }

            /**
             * <p>The total number of input tokens, as a decimal integer string. This field can be empty if unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder inputTokens(String inputTokens) {
                this.inputTokens = inputTokens;
                return this;
            }

            /**
             * <p>The model name in the response. If omitted, the requested model name is used.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3.8-max</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The number of output tokens, as a decimal integer string. This field can be empty if unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>128</p>
             */
            public Builder outputTokens(String outputTokens) {
                this.outputTokens = outputTokens;
                return this;
            }

            /**
             * <p>The protocol used for the call.</p>
             * 
             * <strong>example:</strong>
             * <p>CHAT</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The region of the Model Studio service.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder providerRegion(String providerRegion) {
                this.providerRegion = providerRegion;
                return this;
            }

            /**
             * <p>The number of regular input tokens, as a decimal integer string. This field can be empty if unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>768</p>
             */
            public Builder regularInputTokens(String regularInputTokens) {
                this.regularInputTokens = regularInputTokens;
                return this;
            }

            /**
             * <p>The number of confirmed calls for this group, as a decimal integer string.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder requestCount(String requestCount) {
                this.requestCount = requestCount;
                return this;
            }

            /**
             * <p>The service source that uses Model Studio.</p>
             * 
             * <strong>example:</strong>
             * <p>MORAX</p>
             */
            public Builder sourceSystem(String sourceSystem) {
                this.sourceSystem = sourceSystem;
                return this;
            }

            /**
             * <p>The number of text input tokens, as a decimal integer string. This field can be empty if unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder textTokens(String textTokens) {
                this.textTokens = textTokens;
                return this;
            }

            /**
             * <p>The usage scenario returned when grouped by scenario, or UNCLASSIFIED if unclassified.</p>
             * 
             * <strong>example:</strong>
             * <p>CHAT</p>
             */
            public Builder usageScene(String usageScene) {
                this.usageScene = usageScene;
                return this;
            }

            public Groups build() {
                return new Groups(this);
            } 

        } 

    }
}
