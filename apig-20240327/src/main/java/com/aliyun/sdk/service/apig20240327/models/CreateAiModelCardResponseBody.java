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
 * {@link CreateAiModelCardResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAiModelCardResponseBody</p>
 */
public class CreateAiModelCardResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private CreateAiModelCardResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAiModelCardResponseBody create() {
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

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateAiModelCardResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response status code.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The model card information returned upon successful creation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;modelCardId&quot;:&quot;mc-8c13d2b4f8a1&quot;,&quot;gatewayId&quot;:&quot;gw-8c13d2b4f8a1&quot;,&quot;modelProvider&quot;:&quot;qwen&quot;,&quot;modelName&quot;:&quot;qwen-plus&quot;,&quot;source&quot;:&quot;user&quot;,&quot;credit&quot;:{&quot;type&quot;:&quot;fixed&quot;,&quot;inputCost&quot;:1.5,&quot;outputCost&quot;:3,&quot;cacheCost&quot;:0.5},&quot;features&quot;:{&quot;functionCalling&quot;:true,&quot;toolChoice&quot;:true},&quot;meta&quot;:{&quot;maxInputTokens&quot;:131072,&quot;maxOutputTokens&quot;:8192,&quot;maxTokens&quot;:131072,&quot;supportedInputModalities&quot;:[&quot;text&quot;,&quot;image&quot;],&quot;supportedOutputModalities&quot;:[&quot;text&quot;]},&quot;availablePaths&quot;:[{&quot;path&quot;:&quot;/v1/chat/completions&quot;,&quot;type&quot;:&quot;OpenAICompatible&quot;}],&quot;updateTime&quot;:&quot;2026-07-14 18:30:00&quot;}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateAiModelCardResponseBody build() {
            return new CreateAiModelCardResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateAiModelCardResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAiModelCardResponseBody</p>
     */
    public static class AvailablePaths extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private AvailablePaths(Builder builder) {
            this.path = builder.path;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AvailablePaths create() {
            return builder().build();
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String path; 
            private String type; 

            private Builder() {
            } 

            private Builder(AvailablePaths model) {
                this.path = model.path;
                this.type = model.type;
            } 

            /**
             * <p>The model invocation path.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The protocol type corresponding to the path.</p>
             * 
             * <strong>example:</strong>
             * <p>OpenAICompatible</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public AvailablePaths build() {
                return new AvailablePaths(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAiModelCardResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAiModelCardResponseBody</p>
     */
    public static class Credit extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cacheCost")
        private Float cacheCost;

        @com.aliyun.core.annotation.NameInMap("inputCost")
        private Float inputCost;

        @com.aliyun.core.annotation.NameInMap("outputCost")
        private Float outputCost;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Credit(Builder builder) {
            this.cacheCost = builder.cacheCost;
            this.inputCost = builder.inputCost;
            this.outputCost = builder.outputCost;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Credit create() {
            return builder().build();
        }

        /**
         * @return cacheCost
         */
        public Float getCacheCost() {
            return this.cacheCost;
        }

        /**
         * @return inputCost
         */
        public Float getInputCost() {
            return this.inputCost;
        }

        /**
         * @return outputCost
         */
        public Float getOutputCost() {
            return this.outputCost;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Float cacheCost; 
            private Float inputCost; 
            private Float outputCost; 
            private String type; 

            private Builder() {
            } 

            private Builder(Credit model) {
                this.cacheCost = model.cacheCost;
                this.inputCost = model.inputCost;
                this.outputCost = model.outputCost;
                this.type = model.type;
            } 

            /**
             * <p>The cache hit token cost, in Credits per million tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>0.5</p>
             */
            public Builder cacheCost(Float cacheCost) {
                this.cacheCost = cacheCost;
                return this;
            }

            /**
             * <p>The input token cost, in Credits per million tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>1.5</p>
             */
            public Builder inputCost(Float inputCost) {
                this.inputCost = inputCost;
                return this;
            }

            /**
             * <p>The output token cost, in Credits per million tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder outputCost(Float outputCost) {
                this.outputCost = outputCost;
                return this;
            }

            /**
             * <p>The billing type. The current value is fixed.</p>
             * 
             * <strong>example:</strong>
             * <p>fixed</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Credit build() {
                return new Credit(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAiModelCardResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAiModelCardResponseBody</p>
     */
    public static class MediaMetering extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.Map<String, String> labels;

        @com.aliyun.core.annotation.NameInMap("program")
        private java.util.Map<String, ?> program;

        @com.aliyun.core.annotation.NameInMap("tiers")
        private java.util.List<String> tiers;

        @com.aliyun.core.annotation.NameInMap("units")
        private java.util.Map<String, String> units;

        private MediaMetering(Builder builder) {
            this.labels = builder.labels;
            this.program = builder.program;
            this.tiers = builder.tiers;
            this.units = builder.units;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MediaMetering create() {
            return builder().build();
        }

        /**
         * @return labels
         */
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        /**
         * @return program
         */
        public java.util.Map<String, ?> getProgram() {
            return this.program;
        }

        /**
         * @return tiers
         */
        public java.util.List<String> getTiers() {
            return this.tiers;
        }

        /**
         * @return units
         */
        public java.util.Map<String, String> getUnits() {
            return this.units;
        }

        public static final class Builder {
            private java.util.Map<String, String> labels; 
            private java.util.Map<String, ?> program; 
            private java.util.List<String> tiers; 
            private java.util.Map<String, String> units; 

            private Builder() {
            } 

            private Builder(MediaMetering model) {
                this.labels = model.labels;
                this.program = model.program;
                this.tiers = model.tiers;
                this.units = model.units;
            } 

            /**
             * <p>The display name of each metering metric. The key must be consistent with the metric name in dimensions.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;pages&quot;:&quot;页数&quot;}</p>
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The custom usage extraction rules. Submit a JSON object and retain the original field names and nested structure of the rules. The strategy field specifies the reservation method. The dimensions field defines the actual usage as actual and the on-demand estimated usage as estimate based on metrics. For fixed reservation, use fixed_micros, in millionths of a Credit.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;strategy&quot;:&quot;fixed&quot;,&quot;fixed_micros&quot;:1000000,&quot;dimensions&quot;:{&quot;pages&quot;:{&quot;actual&quot;:{&quot;op&quot;:&quot;count&quot;,&quot;path&quot;:&quot;output.pages&quot;}}}}</p>
             */
            public Builder program(java.util.Map<String, ?> program) {
                this.program = program;
                return this;
            }

            /**
             * <p>The custom pricing tiers. Omit this parameter if no tiers are defined.</p>
             */
            public Builder tiers(java.util.List<String> tiers) {
                this.tiers = tiers;
                return this;
            }

            /**
             * <p>The pricing unit of each metering metric. The key must be consistent with the metric name in dimensions.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;pages&quot;:&quot;页&quot;}</p>
             */
            public Builder units(java.util.Map<String, String> units) {
                this.units = units;
                return this;
            }

            public MediaMetering build() {
                return new MediaMetering(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAiModelCardResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAiModelCardResponseBody</p>
     */
    public static class Meta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("maxInputTokens")
        private Long maxInputTokens;

        @com.aliyun.core.annotation.NameInMap("maxOutputTokens")
        private Long maxOutputTokens;

        @com.aliyun.core.annotation.NameInMap("maxTokens")
        private Long maxTokens;

        @com.aliyun.core.annotation.NameInMap("mediaMetering")
        private MediaMetering mediaMetering;

        @com.aliyun.core.annotation.NameInMap("mediaTemplate")
        private String mediaTemplate;

        @com.aliyun.core.annotation.NameInMap("supportedInputModalities")
        private java.util.List<String> supportedInputModalities;

        @com.aliyun.core.annotation.NameInMap("supportedOutputModalities")
        private java.util.List<String> supportedOutputModalities;

        @com.aliyun.core.annotation.NameInMap("usageWeights")
        private java.util.Map<String, Long> usageWeights;

        private Meta(Builder builder) {
            this.maxInputTokens = builder.maxInputTokens;
            this.maxOutputTokens = builder.maxOutputTokens;
            this.maxTokens = builder.maxTokens;
            this.mediaMetering = builder.mediaMetering;
            this.mediaTemplate = builder.mediaTemplate;
            this.supportedInputModalities = builder.supportedInputModalities;
            this.supportedOutputModalities = builder.supportedOutputModalities;
            this.usageWeights = builder.usageWeights;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Meta create() {
            return builder().build();
        }

        /**
         * @return maxInputTokens
         */
        public Long getMaxInputTokens() {
            return this.maxInputTokens;
        }

        /**
         * @return maxOutputTokens
         */
        public Long getMaxOutputTokens() {
            return this.maxOutputTokens;
        }

        /**
         * @return maxTokens
         */
        public Long getMaxTokens() {
            return this.maxTokens;
        }

        /**
         * @return mediaMetering
         */
        public MediaMetering getMediaMetering() {
            return this.mediaMetering;
        }

        /**
         * @return mediaTemplate
         */
        public String getMediaTemplate() {
            return this.mediaTemplate;
        }

        /**
         * @return supportedInputModalities
         */
        public java.util.List<String> getSupportedInputModalities() {
            return this.supportedInputModalities;
        }

        /**
         * @return supportedOutputModalities
         */
        public java.util.List<String> getSupportedOutputModalities() {
            return this.supportedOutputModalities;
        }

        /**
         * @return usageWeights
         */
        public java.util.Map<String, Long> getUsageWeights() {
            return this.usageWeights;
        }

        public static final class Builder {
            private Long maxInputTokens; 
            private Long maxOutputTokens; 
            private Long maxTokens; 
            private MediaMetering mediaMetering; 
            private String mediaTemplate; 
            private java.util.List<String> supportedInputModalities; 
            private java.util.List<String> supportedOutputModalities; 
            private java.util.Map<String, Long> usageWeights; 

            private Builder() {
            } 

            private Builder(Meta model) {
                this.maxInputTokens = model.maxInputTokens;
                this.maxOutputTokens = model.maxOutputTokens;
                this.maxTokens = model.maxTokens;
                this.mediaMetering = model.mediaMetering;
                this.mediaTemplate = model.mediaTemplate;
                this.supportedInputModalities = model.supportedInputModalities;
                this.supportedOutputModalities = model.supportedOutputModalities;
                this.usageWeights = model.usageWeights;
            } 

            /**
             * <p>The maximum number of input tokens supported by the model.</p>
             * 
             * <strong>example:</strong>
             * <p>131072</p>
             */
            public Builder maxInputTokens(Long maxInputTokens) {
                this.maxInputTokens = maxInputTokens;
                return this;
            }

            /**
             * <p>The maximum number of output tokens supported by the model.</p>
             * 
             * <strong>example:</strong>
             * <p>8192</p>
             */
            public Builder maxOutputTokens(Long maxOutputTokens) {
                this.maxOutputTokens = maxOutputTokens;
                return this;
            }

            /**
             * <p>The maximum total number of context tokens supported by the model.</p>
             * 
             * <strong>example:</strong>
             * <p>131072</p>
             */
            public Builder maxTokens(Long maxTokens) {
                this.maxTokens = maxTokens;
                return this;
            }

            /**
             * <p>The custom metering rules for out-of-catalog models. Both mediaTemplate and usageWeights must be configured.</p>
             */
            public Builder mediaMetering(MediaMetering mediaMetering) {
                this.mediaMetering = mediaMetering;
                return this;
            }

            /**
             * <p>The standard model name of the same provider reused for out-of-catalog models. Use this parameter together with usageWeights. Omit this parameter for standard models.</p>
             * 
             * <strong>example:</strong>
             * <p>wan2.7-image-pro</p>
             */
            public Builder mediaTemplate(String mediaTemplate) {
                this.mediaTemplate = mediaTemplate;
                return this;
            }

            /**
             * <p>The list of input modalities supported by the model.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;text&quot;,&quot;image&quot;]</p>
             */
            public Builder supportedInputModalities(java.util.List<String> supportedInputModalities) {
                this.supportedInputModalities = supportedInputModalities;
                return this;
            }

            /**
             * <p>The list of output modalities supported by the model.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;text&quot;]</p>
             */
            public Builder supportedOutputModalities(java.util.List<String> supportedOutputModalities) {
                this.supportedOutputModalities = supportedOutputModalities;
                return this;
            }

            /**
             * <p>The itemized unit prices. The key is the metric name or &quot;metric name:tier&quot;, and the value is an integer from 0 to 1,000,000,000,000, in millionths of a Credit.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;output_images&quot;:500000}</p>
             */
            public Builder usageWeights(java.util.Map<String, Long> usageWeights) {
                this.usageWeights = usageWeights;
                return this;
            }

            public Meta build() {
                return new Meta(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAiModelCardResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAiModelCardResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("availablePaths")
        private java.util.List<AvailablePaths> availablePaths;

        @com.aliyun.core.annotation.NameInMap("credit")
        private Credit credit;

        @com.aliyun.core.annotation.NameInMap("features")
        private java.util.Map<String, ?> features;

        @com.aliyun.core.annotation.NameInMap("gatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("meta")
        private Meta meta;

        @com.aliyun.core.annotation.NameInMap("modelCardId")
        private String modelCardId;

        @com.aliyun.core.annotation.NameInMap("modelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("modelProvider")
        private String modelProvider;

        @com.aliyun.core.annotation.NameInMap("source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        private String updateTime;

        private Data(Builder builder) {
            this.availablePaths = builder.availablePaths;
            this.credit = builder.credit;
            this.features = builder.features;
            this.gatewayId = builder.gatewayId;
            this.meta = builder.meta;
            this.modelCardId = builder.modelCardId;
            this.modelName = builder.modelName;
            this.modelProvider = builder.modelProvider;
            this.source = builder.source;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return availablePaths
         */
        public java.util.List<AvailablePaths> getAvailablePaths() {
            return this.availablePaths;
        }

        /**
         * @return credit
         */
        public Credit getCredit() {
            return this.credit;
        }

        /**
         * @return features
         */
        public java.util.Map<String, ?> getFeatures() {
            return this.features;
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return meta
         */
        public Meta getMeta() {
            return this.meta;
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return modelProvider
         */
        public String getModelProvider() {
            return this.modelProvider;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private java.util.List<AvailablePaths> availablePaths; 
            private Credit credit; 
            private java.util.Map<String, ?> features; 
            private String gatewayId; 
            private Meta meta; 
            private String modelCardId; 
            private String modelName; 
            private String modelProvider; 
            private String source; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.availablePaths = model.availablePaths;
                this.credit = model.credit;
                this.features = model.features;
                this.gatewayId = model.gatewayId;
                this.meta = model.meta;
                this.modelCardId = model.modelCardId;
                this.modelName = model.modelName;
                this.modelProvider = model.modelProvider;
                this.source = model.source;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The list of invocation paths supported by the model.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;path&quot;:&quot;/v1/chat/completions&quot;,&quot;type&quot;:&quot;OpenAICompatible&quot;}]</p>
             */
            public Builder availablePaths(java.util.List<AvailablePaths> availablePaths) {
                this.availablePaths = availablePaths;
                return this;
            }

            /**
             * <p>The credit billing information of the model.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;type&quot;:&quot;fixed&quot;,&quot;inputCost&quot;:1.5,&quot;outputCost&quot;:3,&quot;cacheCost&quot;:0.5}</p>
             */
            public Builder credit(Credit credit) {
                this.credit = credit;
                return this;
            }

            /**
             * <p>The model feature switches.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;functionCalling&quot;:true,&quot;toolChoice&quot;:true}</p>
             */
            public Builder features(java.util.Map<String, ?> features) {
                this.features = features;
                return this;
            }

            /**
             * <p>The instance ID of the AI gateway to which the model card belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-8c13d2b4f8a1</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>The token limits and input and output modality information of the model.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;maxInputTokens&quot;:131072,&quot;maxOutputTokens&quot;:8192,&quot;maxTokens&quot;:131072,&quot;supportedInputModalities&quot;:[&quot;text&quot;,&quot;image&quot;],&quot;supportedOutputModalities&quot;:[&quot;text&quot;]}</p>
             */
            public Builder meta(Meta meta) {
                this.meta = meta;
                return this;
            }

            /**
             * <p>The model card ID.</p>
             * 
             * <strong>example:</strong>
             * <p>mc-8c13d2b4f8a1</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            /**
             * <p>The model name.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-plus</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The identifier of the model provider.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen</p>
             */
            public Builder modelProvider(String modelProvider) {
                this.modelProvider = modelProvider;
                return this;
            }

            /**
             * <p>The source of the model card. The current value is user.</p>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The last update time of the model card, in the yyyy-MM-dd HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-07-14 18:30:00</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
