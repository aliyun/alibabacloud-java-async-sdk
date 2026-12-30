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
 * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
 *
 * <p>ListLogicalModelsResponseBody</p>
 */
public class ListLogicalModelsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListLogicalModelsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListLogicalModelsResponseBody create() {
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

        private Builder(ListLogicalModelsResponseBody model) {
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
         * <p>The response data.</p>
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
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>393E2630-DBE7-5221-AB35-9E740675491A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListLogicalModelsResponseBody build() {
            return new ListLogicalModelsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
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
             * <p>The target path for conversion. This field is set to /v1/chat/completions only when the new Messages conversion is used.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder convertTo(String convertTo) {
                this.convertTo = convertTo;
                return this;
            }

            /**
             * <p>The call path.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The path type.</p>
             * 
             * <strong>example:</strong>
             * <p>type-xxxxxxxx</p>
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
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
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
             * <p>The unit price per million cache hit tokens, in credits. The value cannot be less than 0.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder cacheCost(Float cacheCost) {
                this.cacheCost = cacheCost;
                return this;
            }

            /**
             * <p>The unit price per million input tokens, in credits. Cache hits are billed based on cacheCost. The value cannot be less than 0.</p>
             * 
             * <strong>example:</strong>
             * <p>17</p>
             */
            public Builder inputCost(Float inputCost) {
                this.inputCost = inputCost;
                return this;
            }

            /**
             * <p>The unit price per million output tokens, in credits. The value cannot be less than 0.</p>
             * 
             * <strong>example:</strong>
             * <p>23</p>
             */
            public Builder outputCost(Float outputCost) {
                this.outputCost = outputCost;
                return this;
            }

            /**
             * <p>The pricing type. Valid value: fixed, which indicates that credits are deducted based on a fixed unit price.</p>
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
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
     */
    public static class Deployment extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("operationId")
        private String operationId;

        @com.aliyun.core.annotation.NameInMap("revision")
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Deployment(Builder builder) {
            this.operationId = builder.operationId;
            this.revision = builder.revision;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Deployment create() {
            return builder().build();
        }

        /**
         * @return operationId
         */
        public String getOperationId() {
            return this.operationId;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String operationId; 
            private Long revision; 
            private String status; 

            private Builder() {
            } 

            private Builder(Deployment model) {
                this.operationId = model.operationId;
                this.revision = model.revision;
                this.status = model.status;
            } 

            /**
             * <p>The ID of the current configuration delivery operation.</p>
             * 
             * <strong>example:</strong>
             * <p>op-xxxxxxxx</p>
             */
            public Builder operationId(String operationId) {
                this.operationId = operationId;
                return this;
            }

            /**
             * <p>The configuration version of the object.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>The configuration deployment status. Valid values: Pending, Running, Succeeded, PartiallyFailed, and Failed. This status is unrelated to the API release status.</p>
             * 
             * <strong>example:</strong>
             * <p>Succeeded</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Deployment build() {
                return new Deployment(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
     */
    public static class FallbackTargets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelCardId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String modelCardId;

        private FallbackTargets(Builder builder) {
            this.modelCardId = builder.modelCardId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FallbackTargets create() {
            return builder().build();
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        public static final class Builder {
            private String modelCardId; 

            private Builder() {
            } 

            private Builder(FallbackTargets model) {
                this.modelCardId = model.modelCardId;
            } 

            /**
             * <p>The ID of the actual source card within the same instance.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-xxxxxxxx</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            public FallbackTargets build() {
                return new FallbackTargets(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
     */
    public static class Meta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("maxInputTokens")
        private Long maxInputTokens;

        @com.aliyun.core.annotation.NameInMap("maxOutputTokens")
        private Long maxOutputTokens;

        @com.aliyun.core.annotation.NameInMap("maxTokens")
        private Long maxTokens;

        @com.aliyun.core.annotation.NameInMap("supportedInputModalities")
        private java.util.List<String> supportedInputModalities;

        @com.aliyun.core.annotation.NameInMap("supportedOutputModalities")
        private java.util.List<String> supportedOutputModalities;

        private Meta(Builder builder) {
            this.maxInputTokens = builder.maxInputTokens;
            this.maxOutputTokens = builder.maxOutputTokens;
            this.maxTokens = builder.maxTokens;
            this.supportedInputModalities = builder.supportedInputModalities;
            this.supportedOutputModalities = builder.supportedOutputModalities;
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

        public static final class Builder {
            private Long maxInputTokens; 
            private Long maxOutputTokens; 
            private Long maxTokens; 
            private java.util.List<String> supportedInputModalities; 
            private java.util.List<String> supportedOutputModalities; 

            private Builder() {
            } 

            private Builder(Meta model) {
                this.maxInputTokens = model.maxInputTokens;
                this.maxOutputTokens = model.maxOutputTokens;
                this.maxTokens = model.maxTokens;
                this.supportedInputModalities = model.supportedInputModalities;
                this.supportedOutputModalities = model.supportedOutputModalities;
            } 

            /**
             * <p>The minimum input token limit when all primary targets declare it. This field is not returned if any target is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>128000</p>
             */
            public Builder maxInputTokens(Long maxInputTokens) {
                this.maxInputTokens = maxInputTokens;
                return this;
            }

            /**
             * <p>The minimum output token limit when all primary targets declare it. This field is not returned if any target is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>16384</p>
             */
            public Builder maxOutputTokens(Long maxOutputTokens) {
                this.maxOutputTokens = maxOutputTokens;
                return this;
            }

            /**
             * <p>The minimum total token limit when all primary targets declare it. This field is not returned if any target is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>16384</p>
             */
            public Builder maxTokens(Long maxTokens) {
                this.maxTokens = maxTokens;
                return this;
            }

            /**
             * <p>The input modalities commonly supported by all primary targets.</p>
             */
            public Builder supportedInputModalities(java.util.List<String> supportedInputModalities) {
                this.supportedInputModalities = supportedInputModalities;
                return this;
            }

            /**
             * <p>The output modalities commonly supported by all primary targets.</p>
             */
            public Builder supportedOutputModalities(java.util.List<String> supportedOutputModalities) {
                this.supportedOutputModalities = supportedOutputModalities;
                return this;
            }

            public Meta build() {
                return new Meta(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
     */
    public static class Complex extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelCardId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String modelCardId;

        private Complex(Builder builder) {
            this.modelCardId = builder.modelCardId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Complex create() {
            return builder().build();
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        public static final class Builder {
            private String modelCardId; 

            private Builder() {
            } 

            private Builder(Complex model) {
                this.modelCardId = model.modelCardId;
            } 

            /**
             * <p>The ID of the actual source card within the same instance. The ID starts with msc-. VM or service overrides are not supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-xxxxxxxx</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            public Complex build() {
                return new Complex(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
     */
    public static class Simple extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelCardId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String modelCardId;

        private Simple(Builder builder) {
            this.modelCardId = builder.modelCardId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Simple create() {
            return builder().build();
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        public static final class Builder {
            private String modelCardId; 

            private Builder() {
            } 

            private Builder(Simple model) {
                this.modelCardId = model.modelCardId;
            } 

            /**
             * <p>The ID of the actual source card within the same instance. The ID starts with msc-. VM or service overrides are not supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-xxxxxxxx</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            public Simple build() {
                return new Simple(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
     */
    public static class Standard extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelCardId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String modelCardId;

        private Standard(Builder builder) {
            this.modelCardId = builder.modelCardId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Standard create() {
            return builder().build();
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        public static final class Builder {
            private String modelCardId; 

            private Builder() {
            } 

            private Builder(Standard model) {
                this.modelCardId = model.modelCardId;
            } 

            /**
             * <p>The ID of the actual source card within the same instance. The ID starts with msc-. VM or service overrides are not supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-xxxxxxxx</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            public Standard build() {
                return new Standard(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
     */
    public static class Slots extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("complex")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Complex> complex;

        @com.aliyun.core.annotation.NameInMap("simple")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Simple> simple;

        @com.aliyun.core.annotation.NameInMap("standard")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Standard> standard;

        private Slots(Builder builder) {
            this.complex = builder.complex;
            this.simple = builder.simple;
            this.standard = builder.standard;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Slots create() {
            return builder().build();
        }

        /**
         * @return complex
         */
        public java.util.List<Complex> getComplex() {
            return this.complex;
        }

        /**
         * @return simple
         */
        public java.util.List<Simple> getSimple() {
            return this.simple;
        }

        /**
         * @return standard
         */
        public java.util.List<Standard> getStandard() {
            return this.standard;
        }

        public static final class Builder {
            private java.util.List<Complex> complex; 
            private java.util.List<Simple> simple; 
            private java.util.List<Standard> standard; 

            private Builder() {
            } 

            private Builder(Slots model) {
                this.complex = model.complex;
                this.simple = model.simple;
                this.standard = model.standard;
            } 

            /**
             * <p>The complex slot, which contains 1 to 3 source cards. The three slots are globally deduplicated by modelCardId.</p>
             * <p>This parameter is required.</p>
             */
            public Builder complex(java.util.List<Complex> complex) {
                this.complex = complex;
                return this;
            }

            /**
             * <p>The simple slot, which contains 1 to 3 source cards. The three slots are globally deduplicated by modelCardId.</p>
             * <p>This parameter is required.</p>
             */
            public Builder simple(java.util.List<Simple> simple) {
                this.simple = simple;
                return this;
            }

            /**
             * <p>The standard slot, which contains 1 to 3 source cards. The three slots are globally deduplicated by modelCardId.</p>
             * <p>This parameter is required.</p>
             */
            public Builder standard(java.util.List<Standard> standard) {
                this.standard = standard;
                return this;
            }

            public Slots build() {
                return new Slots(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
     */
    public static class Targets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelCardId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String modelCardId;

        @com.aliyun.core.annotation.NameInMap("weight")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer weight;

        private Targets(Builder builder) {
            this.modelCardId = builder.modelCardId;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Targets create() {
            return builder().build();
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        /**
         * @return weight
         */
        public Integer getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private String modelCardId; 
            private Integer weight; 

            private Builder() {
            } 

            private Builder(Targets model) {
                this.modelCardId = model.modelCardId;
                this.weight = model.weight;
            } 

            /**
             * <p>The ID of the actual source model card within the same instance. The ID starts with msc-. VM or service overrides are not supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-xxxxxxxx</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            /**
             * <p>The weight. It must be an integer from 0 to 10000 and is saved as the original value. A value of 0 is allowed for Mapping.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder weight(Integer weight) {
                this.weight = weight;
                return this;
            }

            public Targets build() {
                return new Targets(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("availablePaths")
        private java.util.List<AvailablePaths> availablePaths;

        @com.aliyun.core.annotation.NameInMap("billingMode")
        private String billingMode;

        @com.aliyun.core.annotation.NameInMap("callStrategy")
        private String callStrategy;

        @com.aliyun.core.annotation.NameInMap("credit")
        private Credit credit;

        @com.aliyun.core.annotation.NameInMap("deployment")
        private Deployment deployment;

        @com.aliyun.core.annotation.NameInMap("fallbackTargets")
        private java.util.List<FallbackTargets> fallbackTargets;

        @com.aliyun.core.annotation.NameInMap("features")
        private java.util.Map<String, ?> features;

        @com.aliyun.core.annotation.NameInMap("gatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("logicalModelId")
        private String logicalModelId;

        @com.aliyun.core.annotation.NameInMap("meta")
        private Meta meta;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("requiresActivation")
        private Boolean requiresActivation;

        @com.aliyun.core.annotation.NameInMap("responseModel")
        private String responseModel;

        @com.aliyun.core.annotation.NameInMap("revision")
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("routingPolicy")
        private String routingPolicy;

        @com.aliyun.core.annotation.NameInMap("slots")
        private Slots slots;

        @com.aliyun.core.annotation.NameInMap("targets")
        private java.util.List<Targets> targets;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        private String updateTime;

        private Items(Builder builder) {
            this.availablePaths = builder.availablePaths;
            this.billingMode = builder.billingMode;
            this.callStrategy = builder.callStrategy;
            this.credit = builder.credit;
            this.deployment = builder.deployment;
            this.fallbackTargets = builder.fallbackTargets;
            this.features = builder.features;
            this.gatewayId = builder.gatewayId;
            this.logicalModelId = builder.logicalModelId;
            this.meta = builder.meta;
            this.name = builder.name;
            this.requiresActivation = builder.requiresActivation;
            this.responseModel = builder.responseModel;
            this.revision = builder.revision;
            this.routingPolicy = builder.routingPolicy;
            this.slots = builder.slots;
            this.targets = builder.targets;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return availablePaths
         */
        public java.util.List<AvailablePaths> getAvailablePaths() {
            return this.availablePaths;
        }

        /**
         * @return billingMode
         */
        public String getBillingMode() {
            return this.billingMode;
        }

        /**
         * @return callStrategy
         */
        public String getCallStrategy() {
            return this.callStrategy;
        }

        /**
         * @return credit
         */
        public Credit getCredit() {
            return this.credit;
        }

        /**
         * @return deployment
         */
        public Deployment getDeployment() {
            return this.deployment;
        }

        /**
         * @return fallbackTargets
         */
        public java.util.List<FallbackTargets> getFallbackTargets() {
            return this.fallbackTargets;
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
         * @return logicalModelId
         */
        public String getLogicalModelId() {
            return this.logicalModelId;
        }

        /**
         * @return meta
         */
        public Meta getMeta() {
            return this.meta;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return requiresActivation
         */
        public Boolean getRequiresActivation() {
            return this.requiresActivation;
        }

        /**
         * @return responseModel
         */
        public String getResponseModel() {
            return this.responseModel;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return routingPolicy
         */
        public String getRoutingPolicy() {
            return this.routingPolicy;
        }

        /**
         * @return slots
         */
        public Slots getSlots() {
            return this.slots;
        }

        /**
         * @return targets
         */
        public java.util.List<Targets> getTargets() {
            return this.targets;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private java.util.List<AvailablePaths> availablePaths; 
            private String billingMode; 
            private String callStrategy; 
            private Credit credit; 
            private Deployment deployment; 
            private java.util.List<FallbackTargets> fallbackTargets; 
            private java.util.Map<String, ?> features; 
            private String gatewayId; 
            private String logicalModelId; 
            private Meta meta; 
            private String name; 
            private Boolean requiresActivation; 
            private String responseModel; 
            private Long revision; 
            private String routingPolicy; 
            private Slots slots; 
            private java.util.List<Targets> targets; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.availablePaths = model.availablePaths;
                this.billingMode = model.billingMode;
                this.callStrategy = model.callStrategy;
                this.credit = model.credit;
                this.deployment = model.deployment;
                this.fallbackTargets = model.fallbackTargets;
                this.features = model.features;
                this.gatewayId = model.gatewayId;
                this.logicalModelId = model.logicalModelId;
                this.meta = model.meta;
                this.name = model.name;
                this.requiresActivation = model.requiresActivation;
                this.responseModel = model.responseModel;
                this.revision = model.revision;
                this.routingPolicy = model.routingPolicy;
                this.slots = model.slots;
                this.targets = model.targets;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The list of call paths commonly supported by all primary targets.</p>
             */
            public Builder availablePaths(java.util.List<AvailablePaths> availablePaths) {
                this.availablePaths = availablePaths;
                return this;
            }

            /**
             * <p>The billing basis for FinOps credits. Logical applies unified pricing based on the entry. Actual applies pricing based on the actual executed model. The default value for creation is Actual. If omitted during an update, the original configuration is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>Logical</p>
             */
            public Builder billingMode(String billingMode) {
                this.billingMode = billingMode;
                return this;
            }

            /**
             * <p>The call strategy returned only for Auto. Valid values: balanced, cheap, fast, and quality. This field can be omitted. If omitted, the default strategy is balanced. This field is not returned for Mapping or Weighted.</p>
             * 
             * <strong>example:</strong>
             * <p>balanced</p>
             */
            public Builder callStrategy(String callStrategy) {
                this.callStrategy = callStrategy;
                return this;
            }

            /**
             * <p>The credit configuration, which is provided only for Logical. It specifies the credits per million tokens for input, output, and cache hits. All three fields are required and can be zero.</p>
             */
            public Builder credit(Credit credit) {
                this.credit = credit;
                return this;
            }

            /**
             * <p>The configuration delivery record. A successful API response only indicates that the request is accepted, not that the configuration has taken effect.</p>
             */
            public Builder deployment(Deployment deployment) {
                this.deployment = deployment;
                return this;
            }

            /**
             * <p>The ordered fallback targets. A maximum of 5 targets are supported. They are deduplicated by the actual card ID and can be an empty array.</p>
             */
            public Builder fallbackTargets(java.util.List<FallbackTargets> fallbackTargets) {
                this.fallbackTargets = fallbackTargets;
                return this;
            }

            /**
             * <p>The intersection of the Boolean capabilities of all primary targets.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;nativeStreaming&quot;:true}</p>
             */
            public Builder features(java.util.Map<String, ?> features) {
                this.features = features;
                return this;
            }

            /**
             * <p>The ID of the gateway instance to which the logical model belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-xxxxxxxx</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>The logical model ID, which starts with vm-.</p>
             * 
             * <strong>example:</strong>
             * <p>vm-xxxxxxxx</p>
             */
            public Builder logicalModelId(String logicalModelId) {
                this.logicalModelId = logicalModelId;
                return this;
            }

            /**
             * <p>The aggregated information of the primary target capabilities.</p>
             */
            public Builder meta(Meta meta) {
                this.meta = meta;
                return this;
            }

            /**
             * <p>The client logical call name. It supports up to 256 bytes in UTF-8, must not contain spaces or slashes, and must not start with auto.</p>
             * 
             * <strong>example:</strong>
             * <p>chat-entry</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Returned only for Auto. The value is true if the AI Credits Router commodity is not activated, and false if it is activated. This field is omitted if the read operation fails or the status is unknown. This field is also omitted for Mapping or Weighted.</p>
             */
            public Builder requiresActivation(Boolean requiresActivation) {
                this.requiresActivation = requiresActivation;
                return this;
            }

            /**
             * <p>The response model type. Actual returns the public name of the actual model. Logical returns the entry name of the logical model.</p>
             * 
             * <strong>example:</strong>
             * <p>Logical</p>
             */
            public Builder responseModel(String responseModel) {
                this.responseModel = responseModel;
                return this;
            }

            /**
             * <p>The object version number. It is set to 1 upon creation and increments with each successful update.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>The routing policy. Valid values: Mapping, Weighted, or Auto. If Auto is specified, targets must be an empty array and slots is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Mapping</p>
             */
            public Builder routingPolicy(String routingPolicy) {
                this.routingPolicy = routingPolicy;
                return this;
            }

            /**
             * <p>The slots. This field is returned only for Auto. Each of the simple, standard, and complex slots contains 1 to 3 source cards. The three slots are globally deduplicated by modelCardId. This field is omitted for Mapping and Weighted.</p>
             */
            public Builder slots(Slots slots) {
                this.slots = slots;
                return this;
            }

            /**
             * <p>The primary targets. For Mapping, exactly one item is allowed. For Weighted, the sum of original relative weights must be greater than 0. For Auto, it must be an empty array.</p>
             */
            public Builder targets(java.util.List<Targets> targets) {
                this.targets = targets;
                return this;
            }

            /**
             * <p>The last modification time in ISO 8601 (RFC 3339) format in the UTC time zone, such as 2026-05-15T10:00:00Z.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-15T10:00:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLogicalModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLogicalModelsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("items")
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("maxResults")
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("nextToken")
        private String nextToken;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.items = builder.items;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        /**
         * @return maxResults
         */
        public Integer getMaxResults() {
            return this.maxResults;
        }

        /**
         * @return nextToken
         */
        public String getNextToken() {
            return this.nextToken;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<Items> items; 
            private Integer maxResults; 
            private String nextToken; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.items = model.items;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of logical models.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The maximum number of entries returned in this request.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>The cursor token for querying the next page. This field is not returned when no more data is available.</p>
             * 
             * <strong>example:</strong>
             * <p>next-token-xxxxxxxx</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            /**
             * <p>The total number of items.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
