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
 * {@link ListModelCardsResponseBody} extends {@link TeaModel}
 *
 * <p>ListModelCardsResponseBody</p>
 */
public class ListModelCardsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListModelCardsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListModelCardsResponseBody create() {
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
    public java.util.List<Data> getData() {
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
        private java.util.List<Data> data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListModelCardsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response status code. Returns Ok when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response data, which contains the list of model cards.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message, used to describe the request processing result.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID used to track the call.</p>
         * 
         * <strong>example:</strong>
         * <p>393E2630-DBE7-5221-AB35-9E740675491A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListModelCardsResponseBody build() {
            return new ListModelCardsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListModelCardsResponseBody} extends {@link TeaModel}
     *
     * <p>ListModelCardsResponseBody</p>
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
             * <p>Specify /v1/chat/completions only during the conversion of new Messages.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder convertTo(String convertTo) {
                this.convertTo = convertTo;
                return this;
            }

            /**
             * <p>The request path of the API.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The type identifier of this availablePaths record. The set of valid values is not declared in the API definition.</p>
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
     * {@link ListModelCardsResponseBody} extends {@link TeaModel}
     *
     * <p>ListModelCardsResponseBody</p>
     */
    public static class MediaPricing extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("divisors")
        private java.util.Map<String, Long> divisors;

        @com.aliyun.core.annotation.NameInMap("kind")
        private String kind;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.Map<String, String> labels;

        @com.aliyun.core.annotation.NameInMap("metrics")
        private java.util.Map<String, String> metrics;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("note")
        private String note;

        @com.aliyun.core.annotation.NameInMap("sources")
        private java.util.Map<String, String> sources;

        @com.aliyun.core.annotation.NameInMap("tiers")
        private java.util.List<String> tiers;

        @com.aliyun.core.annotation.NameInMap("units")
        private java.util.Map<String, String> units;

        private MediaPricing(Builder builder) {
            this.divisors = builder.divisors;
            this.kind = builder.kind;
            this.labels = builder.labels;
            this.metrics = builder.metrics;
            this.mode = builder.mode;
            this.note = builder.note;
            this.sources = builder.sources;
            this.tiers = builder.tiers;
            this.units = builder.units;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MediaPricing create() {
            return builder().build();
        }

        /**
         * @return divisors
         */
        public java.util.Map<String, Long> getDivisors() {
            return this.divisors;
        }

        /**
         * @return kind
         */
        public String getKind() {
            return this.kind;
        }

        /**
         * @return labels
         */
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        /**
         * @return metrics
         */
        public java.util.Map<String, String> getMetrics() {
            return this.metrics;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return note
         */
        public String getNote() {
            return this.note;
        }

        /**
         * @return sources
         */
        public java.util.Map<String, String> getSources() {
            return this.sources;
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
            private java.util.Map<String, Long> divisors; 
            private String kind; 
            private java.util.Map<String, String> labels; 
            private java.util.Map<String, String> metrics; 
            private String mode; 
            private String note; 
            private java.util.Map<String, String> sources; 
            private java.util.List<String> tiers; 
            private java.util.Map<String, String> units; 

            private Builder() {
            } 

            private Builder(MediaPricing model) {
                this.divisors = model.divisors;
                this.kind = model.kind;
                this.labels = model.labels;
                this.metrics = model.metrics;
                this.mode = model.mode;
                this.note = model.note;
                this.sources = model.sources;
                this.tiers = model.tiers;
                this.units = model.units;
            } 

            /**
             * <p>Divides the extracted usage by the corresponding divisor to obtain the billable quantity used to calculate credits. The default value is 1.</p>
             */
            public Builder divisors(java.util.Map<String, Long> divisors) {
                this.divisors = divisors;
                return this;
            }

            /**
             * <p>The model type corresponding to the template. Valid values: image, video, audio, and text.</p>
             * 
             * <strong>example:</strong>
             * <p>image</p>
             */
            public Builder kind(String kind) {
                this.kind = kind;
                return this;
            }

            /**
             * <p>The display names of the metrics.</p>
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The key is the metric name used when configuring usageWeights, and the value is the usage field path or extraction method.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;output_images&quot;:&quot;image_count&quot;}</p>
             */
            public Builder metrics(java.util.Map<String, String> metrics) {
                this.metrics = metrics;
                return this;
            }

            /**
             * <p>Valid values: sync for synchronous, async for asynchronous, and both for both modes. The actual available modes depend on the published endpoints.</p>
             * 
             * <strong>example:</strong>
             * <p>sync</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The template description.</p>
             * 
             * <strong>example:</strong>
             * <p>Billed by the number of generated images</p>
             */
            public Builder note(String note) {
                this.note = note;
                return this;
            }

            /**
             * <p>The source description of the usage or tiers.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;output_images&quot;:&quot;usage.image_count&quot;}</p>
             */
            public Builder sources(java.util.Map<String, String> sources) {
                this.sources = sources;
                return this;
            }

            /**
             * <p>When tiers exist, metric name:tier is used as the unit price key, preserving the original case. When no tiers exist, only the metric name is used.</p>
             */
            public Builder tiers(java.util.List<String> tiers) {
                this.tiers = tiers;
                return this;
            }

            /**
             * <p>The pricing units of the metrics.</p>
             */
            public Builder units(java.util.Map<String, String> units) {
                this.units = units;
                return this;
            }

            public MediaPricing build() {
                return new MediaPricing(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListModelCardsResponseBody} extends {@link TeaModel}
     *
     * <p>ListModelCardsResponseBody</p>
     */
    public static class Meta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        private Meta(Builder builder) {
            this.description = builder.description;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Meta create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        public static final class Builder {
            private String description; 

            private Builder() {
            } 

            private Builder(Meta model) {
                this.description = model.description;
            } 

            /**
             * <p>The description text of the model card.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample description text for this model card</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            public Meta build() {
                return new Meta(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListModelCardsResponseBody} extends {@link TeaModel}
     *
     * <p>ListModelCardsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("availablePaths")
        private java.util.List<AvailablePaths> availablePaths;

        @com.aliyun.core.annotation.NameInMap("endpointSchemaVersion")
        private Integer endpointSchemaVersion;

        @com.aliyun.core.annotation.NameInMap("features")
        private java.util.Map<String, ?> features;

        @com.aliyun.core.annotation.NameInMap("mediaPricing")
        private MediaPricing mediaPricing;

        @com.aliyun.core.annotation.NameInMap("meta")
        private Meta meta;

        @com.aliyun.core.annotation.NameInMap("modelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("pricing")
        @Deprecated
        private java.util.Map<String, ?> pricing;

        @com.aliyun.core.annotation.NameInMap("pricingPerMillionTokens")
        private java.util.Map<String, DataPricingPerMillionTokensValue> pricingPerMillionTokens;

        @com.aliyun.core.annotation.NameInMap("provider")
        private String provider;

        @com.aliyun.core.annotation.NameInMap("snapshots")
        private java.util.List<java.util.Map<String, ?>> snapshots;

        @com.aliyun.core.annotation.NameInMap("source")
        private String source;

        private Data(Builder builder) {
            this.availablePaths = builder.availablePaths;
            this.endpointSchemaVersion = builder.endpointSchemaVersion;
            this.features = builder.features;
            this.mediaPricing = builder.mediaPricing;
            this.meta = builder.meta;
            this.modelName = builder.modelName;
            this.pricing = builder.pricing;
            this.pricingPerMillionTokens = builder.pricingPerMillionTokens;
            this.provider = builder.provider;
            this.snapshots = builder.snapshots;
            this.source = builder.source;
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
         * @return endpointSchemaVersion
         */
        public Integer getEndpointSchemaVersion() {
            return this.endpointSchemaVersion;
        }

        /**
         * @return features
         */
        public java.util.Map<String, ?> getFeatures() {
            return this.features;
        }

        /**
         * @return mediaPricing
         */
        public MediaPricing getMediaPricing() {
            return this.mediaPricing;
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
         * @return pricing
         */
        public java.util.Map<String, ?> getPricing() {
            return this.pricing;
        }

        /**
         * @return pricingPerMillionTokens
         */
        public java.util.Map<String, DataPricingPerMillionTokensValue> getPricingPerMillionTokens() {
            return this.pricingPerMillionTokens;
        }

        /**
         * @return provider
         */
        public String getProvider() {
            return this.provider;
        }

        /**
         * @return snapshots
         */
        public java.util.List<java.util.Map<String, ?>> getSnapshots() {
            return this.snapshots;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        public static final class Builder {
            private java.util.List<AvailablePaths> availablePaths; 
            private Integer endpointSchemaVersion; 
            private java.util.Map<String, ?> features; 
            private MediaPricing mediaPricing; 
            private Meta meta; 
            private String modelName; 
            private java.util.Map<String, ?> pricing; 
            private java.util.Map<String, DataPricingPerMillionTokensValue> pricingPerMillionTokens; 
            private String provider; 
            private java.util.List<java.util.Map<String, ?>> snapshots; 
            private String source; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.availablePaths = model.availablePaths;
                this.endpointSchemaVersion = model.endpointSchemaVersion;
                this.features = model.features;
                this.mediaPricing = model.mediaPricing;
                this.meta = model.meta;
                this.modelName = model.modelName;
                this.pricing = model.pricing;
                this.pricingPerMillionTokens = model.pricingPerMillionTokens;
                this.provider = model.provider;
                this.snapshots = model.snapshots;
                this.source = model.source;
            } 

            /**
             * <p>The list of availablePaths for the model card. Each element consists of the path and type members. The API definition does not specify the criteria for availability.</p>
             */
            public Builder availablePaths(java.util.List<AvailablePaths> availablePaths) {
                this.availablePaths = availablePaths;
                return this;
            }

            /**
             * <p>The endpoint declaration version. A value of default or 1 follows the original rules, and 2 uses the confirmed invocation method.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder endpointSchemaVersion(Integer endpointSchemaVersion) {
                this.endpointSchemaVersion = endpointSchemaVersion;
                return this;
            }

            /**
             * <p>The feature configuration of the model card. This is a key-value pair mapping structure. The set of keys is not declared in the API definition.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;functionCall&quot;:true}</p>
             */
            public Builder features(java.util.Map<String, ?> features) {
                this.features = features;
                return this;
            }

            /**
             * <p>The read-only pricing template. Omitted when no matching metering template is found.</p>
             */
            public Builder mediaPricing(MediaPricing mediaPricing) {
                this.mediaPricing = mediaPricing;
                return this;
            }

            /**
             * <p>The metadata container of the model card. The API definition in this document only declares the description member.</p>
             */
            public Builder meta(Meta meta) {
                this.meta = meta;
                return this;
            }

            /**
             * <p>The model name, such as qwen-plus.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-plus</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The pricing information of the model card. This is a key-value pair mapping structure. The set of keys and billing criteria are not declared in the API definition.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;input&quot;:0.004,&quot;output&quot;:0.012}</p>
             */
            public Builder pricing(java.util.Map<String, ?> pricing) {
                this.pricing = pricing;
                return this;
            }

            /**
             * <p>The default credits unit price per million tokens, grouped by CNY and USD. The unit price for a new model card is previewed in this currency only when modelCardDualCurrencyPricingEnabled returned by GetGateway is true and modelCardDefaultCurrency is present. Unquoted items are omitted, and 0 indicates free.</p>
             */
            public Builder pricingPerMillionTokens(java.util.Map<String, DataPricingPerMillionTokensValue> pricingPerMillionTokens) {
                this.pricingPerMillionTokens = pricingPerMillionTokens;
                return this;
            }

            /**
             * <p>The model provider identifier corresponding to the model card.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen</p>
             */
            public Builder provider(String provider) {
                this.provider = provider;
                return this;
            }

            /**
             * <p>The list of snapshots for the model card. The array items are mapping structures with undeclared members. The API definition does not specify the snapshot content and generation rules.</p>
             */
            public Builder snapshots(java.util.List<java.util.Map<String, ?>> snapshots) {
                this.snapshots = snapshots;
                return this;
            }

            /**
             * <p>The source identifier of the model card. The set of valid values is not declared in the API definition.</p>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
