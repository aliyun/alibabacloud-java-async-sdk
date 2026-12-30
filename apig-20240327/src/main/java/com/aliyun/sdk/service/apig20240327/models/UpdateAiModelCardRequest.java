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
 * {@link UpdateAiModelCardRequest} extends {@link RequestModel}
 *
 * <p>UpdateAiModelCardRequest</p>
 */
public class UpdateAiModelCardRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("modelCardId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String modelCardId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("availablePaths")
    private java.util.List<AvailablePaths> availablePaths;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("credit")
    private Credit credit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("features")
    private java.util.Map<String, ?> features;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("meta")
    private Meta meta;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("modelName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String modelName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("modelProvider")
    @com.aliyun.core.annotation.Validation(required = true)
    private String modelProvider;

    private UpdateAiModelCardRequest(Builder builder) {
        super(builder);
        this.modelCardId = builder.modelCardId;
        this.availablePaths = builder.availablePaths;
        this.credit = builder.credit;
        this.features = builder.features;
        this.meta = builder.meta;
        this.modelName = builder.modelName;
        this.modelProvider = builder.modelProvider;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAiModelCardRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return modelCardId
     */
    public String getModelCardId() {
        return this.modelCardId;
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
     * @return meta
     */
    public Meta getMeta() {
        return this.meta;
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

    public static final class Builder extends Request.Builder<UpdateAiModelCardRequest, Builder> {
        private String modelCardId; 
        private java.util.List<AvailablePaths> availablePaths; 
        private Credit credit; 
        private java.util.Map<String, ?> features; 
        private Meta meta; 
        private String modelName; 
        private String modelProvider; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAiModelCardRequest request) {
            super(request);
            this.modelCardId = request.modelCardId;
            this.availablePaths = request.availablePaths;
            this.credit = request.credit;
            this.features = request.features;
            this.meta = request.meta;
            this.modelName = request.modelName;
            this.modelProvider = request.modelProvider;
        } 

        /**
         * <p>The ID of the model card to update. This ID is returned by the model creation operation, and the format starts with mc-.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-8c13d2b4f8a1</p>
         */
        public Builder modelCardId(String modelCardId) {
            this.putPathParameter("modelCardId", modelCardId);
            this.modelCardId = modelCardId;
            return this;
        }

        /**
         * <p>The list of invocation paths supported by the model. Each item must include both path and type. The entire list is overwritten during an update.</p>
         */
        public Builder availablePaths(java.util.List<AvailablePaths> availablePaths) {
            this.putBodyParameter("availablePaths", availablePaths);
            this.availablePaths = availablePaths;
            return this;
        }

        /**
         * <p>The credit billing information of the model. Currently, only the fixed type is supported, and the billing unit is credits per million tokens. If not specified, all fees default to 0.</p>
         */
        public Builder credit(Credit credit) {
            this.putBodyParameter("credit", credit);
            this.credit = credit;
            return this;
        }

        /**
         * <p>The model capability switches. The keys must be the names of model capabilities supported by the API gateway, and the values are Boolean.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;functionCalling&quot;:true,&quot;toolChoice&quot;:true,&quot;promptCaching&quot;:false}</p>
         */
        public Builder features(java.util.Map<String, ?> features) {
            this.putBodyParameter("features", features);
            this.features = features;
            return this;
        }

        /**
         * <p>The token limits and input and output modality information of the model.</p>
         */
        public Builder meta(Meta meta) {
            this.putBodyParameter("meta", meta);
            this.meta = meta;
            return this;
        }

        /**
         * <p>The model name. It must be unique within the same AI gateway instance and model provider, and be up to 256 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        public Builder modelName(String modelName) {
            this.putBodyParameter("modelName", modelName);
            this.modelName = modelName;
            return this;
        }

        /**
         * <p>The model provider identifier. It must reference an existing model provider in the target AI gateway instance and be up to 128 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen</p>
         */
        public Builder modelProvider(String modelProvider) {
            this.putBodyParameter("modelProvider", modelProvider);
            this.modelProvider = modelProvider;
            return this;
        }

        @Override
        public UpdateAiModelCardRequest build() {
            return new UpdateAiModelCardRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateAiModelCardRequest} extends {@link TeaModel}
     *
     * <p>UpdateAiModelCardRequest</p>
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
             * <p>The model invocation path, up to 2,048 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The protocol type corresponding to the path, up to 64 characters in length.</p>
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
     * {@link UpdateAiModelCardRequest} extends {@link TeaModel}
     *
     * <p>UpdateAiModelCardRequest</p>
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
             * <p>The cache hit token fee, in credits per million tokens. The value must be greater than or equal to 0. If not specified, the default value is 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0.5</p>
             */
            public Builder cacheCost(Float cacheCost) {
                this.cacheCost = cacheCost;
                return this;
            }

            /**
             * <p>The input token fee, in credits per million tokens. The value must be greater than or equal to 0. If not specified, the default value is 0.</p>
             * 
             * <strong>example:</strong>
             * <p>1.5</p>
             */
            public Builder inputCost(Float inputCost) {
                this.inputCost = inputCost;
                return this;
            }

            /**
             * <p>The output token fee, in credits per million tokens. The value must be greater than or equal to 0. If not specified, the default value is 0.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder outputCost(Float outputCost) {
                this.outputCost = outputCost;
                return this;
            }

            /**
             * <p>The billing type. Currently, only fixed is supported. If not specified, the default value is fixed.</p>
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
     * {@link UpdateAiModelCardRequest} extends {@link TeaModel}
     *
     * <p>UpdateAiModelCardRequest</p>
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
             * <p>The display name of each metering metric. The keys must match the metric names in dimensions.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;pages&quot;:&quot;页数&quot;}</p>
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The JSON object submitted to retain the original field names and nested structure of the rules. strategy specifies the reservation method, and dimensions defines the actual usage actual and the on-demand estimated usage estimate by metric. For fixed reservation, use fixed_micros, in millionths of a credit.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;strategy&quot;:&quot;fixed&quot;,&quot;fixed_micros&quot;:1000000,&quot;dimensions&quot;:{&quot;pages&quot;:{&quot;actual&quot;:{&quot;op&quot;:&quot;count&quot;,&quot;path&quot;:&quot;output.pages&quot;}}}}</p>
             */
            public Builder program(java.util.Map<String, ?> program) {
                this.program = program;
                return this;
            }

            /**
             * <p>The custom pricing tiers. Omit this field if no tiers are used.</p>
             */
            public Builder tiers(java.util.List<String> tiers) {
                this.tiers = tiers;
                return this;
            }

            /**
             * <p>The billing unit of each metering metric. The keys must match the metric names in dimensions.</p>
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
     * {@link UpdateAiModelCardRequest} extends {@link TeaModel}
     *
     * <p>UpdateAiModelCardRequest</p>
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
             * <p>The maximum number of input tokens supported by the model. The value must be greater than or equal to 0.</p>
             * 
             * <strong>example:</strong>
             * <p>131072</p>
             */
            public Builder maxInputTokens(Long maxInputTokens) {
                this.maxInputTokens = maxInputTokens;
                return this;
            }

            /**
             * <p>The maximum number of output tokens supported by the model. The value must be greater than or equal to 0.</p>
             * 
             * <strong>example:</strong>
             * <p>8192</p>
             */
            public Builder maxOutputTokens(Long maxOutputTokens) {
                this.maxOutputTokens = maxOutputTokens;
                return this;
            }

            /**
             * <p>The maximum total number of context tokens supported by the model. The value must be greater than or equal to 0.</p>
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
             * <p>The standard model name from the same provider reused for out-of-catalog models. Use it together with usageWeights. Omit this field for standard models.</p>
             * 
             * <strong>example:</strong>
             * <p>wan2.7-image-pro</p>
             */
            public Builder mediaTemplate(String mediaTemplate) {
                this.mediaTemplate = mediaTemplate;
                return this;
            }

            /**
             * <p>The list of input modalities supported by the model. It can contain up to 16 items, and each item cannot be empty.</p>
             */
            public Builder supportedInputModalities(java.util.List<String> supportedInputModalities) {
                this.supportedInputModalities = supportedInputModalities;
                return this;
            }

            /**
             * <p>The list of output modalities supported by the model. It can contain up to 16 items, and each item cannot be empty.</p>
             */
            public Builder supportedOutputModalities(java.util.List<String> supportedOutputModalities) {
                this.supportedOutputModalities = supportedOutputModalities;
                return this;
            }

            /**
             * <p>The itemized unit prices. The key is the metric name or metric name:tier, and the value is an integer from 0 to 1000000000000, in millionths of a credit.</p>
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
}
