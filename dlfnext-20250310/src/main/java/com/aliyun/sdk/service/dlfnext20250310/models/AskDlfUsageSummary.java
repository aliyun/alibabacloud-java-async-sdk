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
         * <p>本次查询时间，Unix 毫秒。</p>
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
         * <p>已确认用量的分组明细。</p>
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
             * <p>缓存写入输入 Token，十进制整数字符串。未知时可为空。</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder cacheCreationTokens(String cacheCreationTokens) {
                this.cacheCreationTokens = cacheCreationTokens;
                return this;
            }

            /**
             * <p>缓存模式。</p>
             * 
             * <strong>example:</strong>
             * <p>IMPLICIT</p>
             */
            public Builder cacheMode(String cacheMode) {
                this.cacheMode = cacheMode;
                return this;
            }

            /**
             * <p>缓存命中输入 Token，十进制整数字符串。未知时可为空。</p>
             * 
             * <strong>example:</strong>
             * <p>256</p>
             */
            public Builder cachedTokens(String cachedTokens) {
                this.cachedTokens = cachedTokens;
                return this;
            }

            /**
             * <p>按日分组时返回 UTC+8 的自然日，格式为 YYYY-MM-DD。</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02</p>
             */
            public Builder date(String date) {
                this.date = date;
                return this;
            }

            /**
             * <p>百炼部署范围。</p>
             * 
             * <strong>example:</strong>
             * <p>MAINLAND_CHINA</p>
             */
            public Builder deploymentScope(String deploymentScope) {
                this.deploymentScope = deploymentScope;
                return this;
            }

            /**
             * <p>图像输入 Token，十进制整数字符串。未知时可为空。</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder imageTokens(String imageTokens) {
                this.imageTokens = imageTokens;
                return this;
            }

            /**
             * <p>单次调用的输入量区间。</p>
             * 
             * <strong>example:</strong>
             * <p>0_TO_1M</p>
             */
            public Builder inputTier(String inputTier) {
                this.inputTier = inputTier;
                return this;
            }

            /**
             * <p>总输入 Token，十进制整数字符串。未知时可为空。</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder inputTokens(String inputTokens) {
                this.inputTokens = inputTokens;
                return this;
            }

            /**
             * <p>回包模型名，缺省时使用请求模型名。</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3.8-max</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>输出 Token，十进制整数字符串。未知时可为空。</p>
             * 
             * <strong>example:</strong>
             * <p>128</p>
             */
            public Builder outputTokens(String outputTokens) {
                this.outputTokens = outputTokens;
                return this;
            }

            /**
             * <p>调用协议。</p>
             * 
             * <strong>example:</strong>
             * <p>CHAT</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>百炼服务地域。</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder providerRegion(String providerRegion) {
                this.providerRegion = providerRegion;
                return this;
            }

            /**
             * <p>普通输入 Token，十进制整数字符串，未知时可为空。</p>
             * 
             * <strong>example:</strong>
             * <p>768</p>
             */
            public Builder regularInputTokens(String regularInputTokens) {
                this.regularInputTokens = regularInputTokens;
                return this;
            }

            /**
             * <p>此分组的确认调用次数，十进制整数字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder requestCount(String requestCount) {
                this.requestCount = requestCount;
                return this;
            }

            /**
             * <p>使用百炼的服务来源。</p>
             * 
             * <strong>example:</strong>
             * <p>MORAX</p>
             */
            public Builder sourceSystem(String sourceSystem) {
                this.sourceSystem = sourceSystem;
                return this;
            }

            /**
             * <p>文本输入 Token，十进制整数字符串。未知时可为空。</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder textTokens(String textTokens) {
                this.textTokens = textTokens;
                return this;
            }

            /**
             * <p>按场景分组时返回业务场景，未分类返回 UNCLASSIFIED。</p>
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
