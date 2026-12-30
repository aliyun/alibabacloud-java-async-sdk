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
 * {@link CreateAiModelSourceModelRequest} extends {@link RequestModel}
 *
 * <p>CreateAiModelSourceModelRequest</p>
 */
public class CreateAiModelSourceModelRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("availablePaths")
    private java.util.List<AvailablePaths> availablePaths;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("credit")
    private Credit credit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("endpointSchemaVersion")
    private Integer endpointSchemaVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("expectedEndpointBasis")
    private String expectedEndpointBasis;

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
    @com.aliyun.core.annotation.NameInMap("modelSourceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String modelSourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateAiModelSourceModelRequest(Builder builder) {
        super(builder);
        this.availablePaths = builder.availablePaths;
        this.credit = builder.credit;
        this.endpointSchemaVersion = builder.endpointSchemaVersion;
        this.expectedEndpointBasis = builder.expectedEndpointBasis;
        this.features = builder.features;
        this.meta = builder.meta;
        this.modelName = builder.modelName;
        this.modelSourceId = builder.modelSourceId;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAiModelSourceModelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return endpointSchemaVersion
     */
    public Integer getEndpointSchemaVersion() {
        return this.endpointSchemaVersion;
    }

    /**
     * @return expectedEndpointBasis
     */
    public String getExpectedEndpointBasis() {
        return this.expectedEndpointBasis;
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
     * @return modelSourceId
     */
    public String getModelSourceId() {
        return this.modelSourceId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateAiModelSourceModelRequest, Builder> {
        private java.util.List<AvailablePaths> availablePaths; 
        private Credit credit; 
        private Integer endpointSchemaVersion; 
        private String expectedEndpointBasis; 
        private java.util.Map<String, ?> features; 
        private Meta meta; 
        private String modelName; 
        private String modelSourceId; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateAiModelSourceModelRequest request) {
            super(request);
            this.availablePaths = request.availablePaths;
            this.credit = request.credit;
            this.endpointSchemaVersion = request.endpointSchemaVersion;
            this.expectedEndpointBasis = request.expectedEndpointBasis;
            this.features = request.features;
            this.meta = request.meta;
            this.modelName = request.modelName;
            this.modelSourceId = request.modelSourceId;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The protocols and invocation paths supported by the model.</p>
         */
        public Builder availablePaths(java.util.List<AvailablePaths> availablePaths) {
            this.putBodyParameter("availablePaths", availablePaths);
            this.availablePaths = availablePaths;
            return this;
        }

        /**
         * <p>The credit pricing configuration for the model.</p>
         */
        public Builder credit(Credit credit) {
            this.putBodyParameter("credit", credit);
            this.credit = credit;
            return this;
        }

        /**
         * <p>The endpoint schema version. If this parameter is left empty or set to 1, the original rules are used. If this parameter is set to 2, the confirmed invocation method is used.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder endpointSchemaVersion(Integer endpointSchemaVersion) {
            this.putBodyParameter("endpointSchemaVersion", endpointSchemaVersion);
            this.endpointSchemaVersion = endpointSchemaVersion;
            return this;
        }

        /**
         * <p>The confirmation basis returned in the preview after binding the model source. Submit this parameter together with the complete endpoint list when using the new schema.</p>
         * 
         * <strong>example:</strong>
         * <p>c3a9ef417bd28e6081f502db7a3649eaf2b804cd93a16f7e48d5b03cb7926ef1</p>
         */
        public Builder expectedEndpointBasis(String expectedEndpointBasis) {
            this.putBodyParameter("expectedEndpointBasis", expectedEndpointBasis);
            this.expectedEndpointBasis = expectedEndpointBasis;
            return this;
        }

        /**
         * <p>The set of capabilities declared for the model. The key is the capability name, and the value indicates whether the capability is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;nativeStreaming&quot;:true}</p>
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
         * <p>The actual model name used by the upstream service.</p>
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
         * <p>The model source ID. Use the modelSourceId returned by CreateAiModelSource.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ms-d00000000000000000000</p>
         */
        public Builder modelSourceId(String modelSourceId) {
            this.putBodyParameter("modelSourceId", modelSourceId);
            this.modelSourceId = modelSourceId;
            return this;
        }

        /**
         * <p>The idempotency token generated by the caller to identify the same creation or retry operation.</p>
         * 
         * <strong>example:</strong>
         * <p>b1907ca4-952c-4c5f-8d1f-0aa6ae339c96</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateAiModelSourceModelRequest build() {
            return new CreateAiModelSourceModelRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAiModelSourceModelRequest} extends {@link TeaModel}
     *
     * <p>CreateAiModelSourceModelRequest</p>
     */
    public static class AvailablePaths extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("convertTo")
        private String convertTo;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private AvailablePaths(Builder builder) {
            this.convertTo = builder.convertTo;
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
         * @return convertTo
         */
        public String getConvertTo() {
            return this.convertTo;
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
            private String convertTo; 
            private String path; 
            private String type; 

            private Builder() {
            } 

            private Builder(AvailablePaths model) {
                this.convertTo = model.convertTo;
                this.path = model.path;
                this.type = model.type;
            } 

            /**
             * <p>Specify /v1/chat/completions only when converting to the new Messages format.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder convertTo(String convertTo) {
                this.convertTo = convertTo;
                return this;
            }

            /**
             * <p>The invocation path of the model.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The protocol type used by the invocation path.</p>
             * 
             * <strong>example:</strong>
             * <p>OpenAI/v1</p>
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
     * {@link CreateAiModelSourceModelRequest} extends {@link TeaModel}
     *
     * <p>CreateAiModelSourceModelRequest</p>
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
             * <p>The number of credits per million cached input tokens. The value must be a non-negative number. A value of 0 indicates that cached input is free of charge.</p>
             * 
             * <strong>example:</strong>
             * <p>0.1</p>
             */
            public Builder cacheCost(Float cacheCost) {
                this.cacheCost = cacheCost;
                return this;
            }

            /**
             * <p>The number of credits per million input tokens. The value must be a non-negative number. A value of 0 indicates that the input is free of charge.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder inputCost(Float inputCost) {
                this.inputCost = inputCost;
                return this;
            }

            /**
             * <p>The number of credits per million output tokens. The value must be a non-negative number. A value of 0 indicates that the output is free of charge.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder outputCost(Float outputCost) {
                this.outputCost = outputCost;
                return this;
            }

            /**
             * <p>The pricing method. Valid values: fixed (fixed credit pricing).</p>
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
     * {@link CreateAiModelSourceModelRequest} extends {@link TeaModel}
     *
     * <p>CreateAiModelSourceModelRequest</p>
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
             * <p>The display name of each metering metric. The key must match the metric name in dimensions.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;pages&quot;:&quot;页数&quot;}</p>
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>Submit a JSON object and retain the original field names and nested structure of the rules. strategy specifies the pre-authorization method. dimensions defines the actual usage actual and the on-demand estimated usage estimate by metric. For fixed pre-authorization, use fixed_micros, in microcredits.</p>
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
             * <p>The pricing unit of each metering metric. The key must match the metric name in dimensions.</p>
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
     * {@link CreateAiModelSourceModelRequest} extends {@link TeaModel}
     *
     * <p>CreateAiModelSourceModelRequest</p>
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
             * <p>32768</p>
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
             * <p>The maximum number of context tokens supported by the model.</p>
             * 
             * <strong>example:</strong>
             * <p>40960</p>
             */
            public Builder maxTokens(Long maxTokens) {
                this.maxTokens = maxTokens;
                return this;
            }

            /**
             * <p>The custom metering rules for non-catalog models. Both mediaTemplate and usageWeights must be configured.</p>
             */
            public Builder mediaMetering(MediaMetering mediaMetering) {
                this.mediaMetering = mediaMetering;
                return this;
            }

            /**
             * <p>The standard model name from the same provider reused for non-catalog models. Use this parameter together with usageWeights. Omit this parameter for standard models.</p>
             * 
             * <strong>example:</strong>
             * <p>wan2.7-image-pro</p>
             */
            public Builder mediaTemplate(String mediaTemplate) {
                this.mediaTemplate = mediaTemplate;
                return this;
            }

            /**
             * <p>The input modalities supported by the model.</p>
             */
            public Builder supportedInputModalities(java.util.List<String> supportedInputModalities) {
                this.supportedInputModalities = supportedInputModalities;
                return this;
            }

            /**
             * <p>The output modalities supported by the model.</p>
             */
            public Builder supportedOutputModalities(java.util.List<String> supportedOutputModalities) {
                this.supportedOutputModalities = supportedOutputModalities;
                return this;
            }

            /**
             * <p>The itemized unit prices. The key is the metric name or &quot;metric name:tier&quot;, and the value is an integer from 0 to 1000000000000, in microcredits.</p>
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
