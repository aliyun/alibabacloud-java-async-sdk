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
 * {@link CreateLogicalModelRequest} extends {@link RequestModel}
 *
 * <p>CreateLogicalModelRequest</p>
 */
public class CreateLogicalModelRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("billingMode")
    private String billingMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("callStrategy")
    private String callStrategy;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("credit")
    private Credit credit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("fallbackTargets")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<FallbackTargets> fallbackTargets;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("responseModel")
    @com.aliyun.core.annotation.Validation(required = true)
    private String responseModel;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("routingPolicy")
    @com.aliyun.core.annotation.Validation(required = true)
    private String routingPolicy;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("slots")
    private Slots slots;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("targets")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Targets> targets;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateLogicalModelRequest(Builder builder) {
        super(builder);
        this.billingMode = builder.billingMode;
        this.callStrategy = builder.callStrategy;
        this.credit = builder.credit;
        this.fallbackTargets = builder.fallbackTargets;
        this.gatewayId = builder.gatewayId;
        this.name = builder.name;
        this.responseModel = builder.responseModel;
        this.routingPolicy = builder.routingPolicy;
        this.slots = builder.slots;
        this.targets = builder.targets;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLogicalModelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return fallbackTargets
     */
    public java.util.List<FallbackTargets> getFallbackTargets() {
        return this.fallbackTargets;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return responseModel
     */
    public String getResponseModel() {
        return this.responseModel;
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
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateLogicalModelRequest, Builder> {
        private String billingMode; 
        private String callStrategy; 
        private Credit credit; 
        private java.util.List<FallbackTargets> fallbackTargets; 
        private String gatewayId; 
        private String name; 
        private String responseModel; 
        private String routingPolicy; 
        private Slots slots; 
        private java.util.List<Targets> targets; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateLogicalModelRequest request) {
            super(request);
            this.billingMode = request.billingMode;
            this.callStrategy = request.callStrategy;
            this.credit = request.credit;
            this.fallbackTargets = request.fallbackTargets;
            this.gatewayId = request.gatewayId;
            this.name = request.name;
            this.responseModel = request.responseModel;
            this.routingPolicy = request.routingPolicy;
            this.slots = request.slots;
            this.targets = request.targets;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The billing basis for FinOps credits. If you set this parameter to Logical, unified pricing is applied based on the entry. If you set this parameter to Actual, pricing is applied based on the actual executed model. The default value for creation is Actual. If this parameter is omitted during an update, the original configuration is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>Logical</p>
         */
        public Builder billingMode(String billingMode) {
            this.putBodyParameter("billingMode", billingMode);
            this.billingMode = billingMode;
            return this;
        }

        /**
         * <p>The call strategy. This parameter is required for new write requests using the Auto policy. Valid values: balanced, cheap, fast, and quality. The new version uses only the basic call name. Do not submit this parameter for the Mapping and Weighted policies. The server performs conditional validation.</p>
         * 
         * <strong>example:</strong>
         * <p>balanced</p>
         */
        public Builder callStrategy(String callStrategy) {
            this.putBodyParameter("callStrategy", callStrategy);
            this.callStrategy = callStrategy;
            return this;
        }

        /**
         * <p>The credit configuration. This parameter is provided only when the billingMode parameter is set to Logical. You must specify the credits per million tokens for input, output, and cache hits. The value 0 is allowed.</p>
         */
        public Builder credit(Credit credit) {
            this.putBodyParameter("credit", credit);
            this.credit = credit;
            return this;
        }

        /**
         * <p>The ordered fallback targets. You can specify up to 5 fallback targets. They are deduplicated by the actual card ID and can be an empty array.</p>
         * <p>This parameter is required.</p>
         */
        public Builder fallbackTargets(java.util.List<FallbackTargets> fallbackTargets) {
            this.putBodyParameter("fallbackTargets", fallbackTargets);
            this.fallbackTargets = fallbackTargets;
            return this;
        }

        /**
         * <p>The AI gateway to which the logical model belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-d00000000000000000000</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putBodyParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The client logical call name. The name can be up to 256 bytes in UTF-8 encoding, and cannot contain spaces or slashes or start with auto.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>beta-chat</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The response model. If you set this parameter to Actual, the public name of the actual model is returned. If you set this parameter to Logical, the entry name is returned, including Server-Sent Events (SSE).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Actual</p>
         */
        public Builder responseModel(String responseModel) {
            this.putBodyParameter("responseModel", responseModel);
            this.responseModel = responseModel;
            return this;
        }

        /**
         * <p>The routing policy. Valid values: Mapping, Weighted, and Auto. If you set this parameter to Auto, the targets parameter must be an empty array and the slots parameter is required.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Weighted</p>
         */
        public Builder routingPolicy(String routingPolicy) {
            this.putBodyParameter("routingPolicy", routingPolicy);
            this.routingPolicy = routingPolicy;
            return this;
        }

        /**
         * <p>The slots. This parameter is submitted only for the Auto policy. Each of the simple, standard, and complex slots can contain 1 to 3 source cards. The three slots are globally deduplicated by modelCardId. Omit this parameter for the Mapping and Weighted policies.</p>
         */
        public Builder slots(Slots slots) {
            this.putBodyParameter("slots", slots);
            this.slots = slots;
            return this;
        }

        /**
         * <p>The primary targets. For the Mapping policy, exactly one target is allowed. For the Weighted policy, the sum of the original relative weights must be greater than 0. For the Auto policy, this parameter must be an empty array.</p>
         * <p>This parameter is required.</p>
         */
        public Builder targets(java.util.List<Targets> targets) {
            this.putBodyParameter("targets", targets);
            this.targets = targets;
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
        public CreateLogicalModelRequest build() {
            return new CreateLogicalModelRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateLogicalModelRequest} extends {@link TeaModel}
     *
     * <p>CreateLogicalModelRequest</p>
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
             * <p>The unit price per million input tokens, in credits. The cached portion is billed based on the cacheCost parameter. The value cannot be less than 0.</p>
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
     * {@link CreateLogicalModelRequest} extends {@link TeaModel}
     *
     * <p>CreateLogicalModelRequest</p>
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
             * <p>The ID of the actual source card in the same instance.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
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
     * {@link CreateLogicalModelRequest} extends {@link TeaModel}
     *
     * <p>CreateLogicalModelRequest</p>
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
             * <p>The ID of the actual source card in the same instance. The ID starts with msc-. VMs or service overrides are not supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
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
     * {@link CreateLogicalModelRequest} extends {@link TeaModel}
     *
     * <p>CreateLogicalModelRequest</p>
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
             * <p>The ID of the actual source card in the same instance. The ID starts with msc-. VMs or service overrides are not supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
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
     * {@link CreateLogicalModelRequest} extends {@link TeaModel}
     *
     * <p>CreateLogicalModelRequest</p>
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
             * <p>The ID of the actual source card in the same instance. The ID starts with msc-. VMs or service overrides are not supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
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
     * {@link CreateLogicalModelRequest} extends {@link TeaModel}
     *
     * <p>CreateLogicalModelRequest</p>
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
             * <p>The complex slot, which can contain 1 to 3 source cards. The three slots are globally deduplicated by modelCardId.</p>
             * <p>This parameter is required.</p>
             */
            public Builder complex(java.util.List<Complex> complex) {
                this.complex = complex;
                return this;
            }

            /**
             * <p>The simple slot, which can contain 1 to 3 source cards. The three slots are globally deduplicated by modelCardId.</p>
             * <p>This parameter is required.</p>
             */
            public Builder simple(java.util.List<Simple> simple) {
                this.simple = simple;
                return this;
            }

            /**
             * <p>The standard slot, which can contain 1 to 3 source cards. The three slots are globally deduplicated by modelCardId.</p>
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
     * {@link CreateLogicalModelRequest} extends {@link TeaModel}
     *
     * <p>CreateLogicalModelRequest</p>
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
             * <p>The ID of the actual source model card in the same instance. The ID starts with msc-. Virtual machines (VMs) or service overrides are not supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            /**
             * <p>The weight. The value must be an integer from 0 to 10000 and is saved as is. For the Mapping policy, 0 is allowed.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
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
}
