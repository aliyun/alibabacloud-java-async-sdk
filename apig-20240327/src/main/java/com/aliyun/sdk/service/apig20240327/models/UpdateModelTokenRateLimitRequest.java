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
 * {@link UpdateModelTokenRateLimitRequest} extends {@link RequestModel}
 *
 * <p>UpdateModelTokenRateLimitRequest</p>
 */
public class UpdateModelTokenRateLimitRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("modelId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String modelId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("consumerGroups")
    private java.util.List<ConsumerGroups> consumerGroups;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("consumers")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Consumers> consumers;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("expectedRevision")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long expectedRevision;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("globalTpm")
    private Long globalTpm;

    private UpdateModelTokenRateLimitRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.modelId = builder.modelId;
        this.consumerGroups = builder.consumerGroups;
        this.consumers = builder.consumers;
        this.expectedRevision = builder.expectedRevision;
        this.globalTpm = builder.globalTpm;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateModelTokenRateLimitRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return modelId
     */
    public String getModelId() {
        return this.modelId;
    }

    /**
     * @return consumerGroups
     */
    public java.util.List<ConsumerGroups> getConsumerGroups() {
        return this.consumerGroups;
    }

    /**
     * @return consumers
     */
    public java.util.List<Consumers> getConsumers() {
        return this.consumers;
    }

    /**
     * @return expectedRevision
     */
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }

    /**
     * @return globalTpm
     */
    public Long getGlobalTpm() {
        return this.globalTpm;
    }

    public static final class Builder extends Request.Builder<UpdateModelTokenRateLimitRequest, Builder> {
        private String gatewayId; 
        private String modelId; 
        private java.util.List<ConsumerGroups> consumerGroups; 
        private java.util.List<Consumers> consumers; 
        private Long expectedRevision; 
        private Long globalTpm; 

        private Builder() {
            super();
        } 

        private Builder(UpdateModelTokenRateLimitRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.modelId = request.modelId;
            this.consumerGroups = request.consumerGroups;
            this.consumers = request.consumers;
            this.expectedRevision = request.expectedRevision;
            this.globalTpm = request.globalTpm;
        } 

        /**
         * <p>The instance ID of the dedicated AI gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-example01</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putPathParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The actual model card ID (starting with msc-) or the logical model ID (starting with vm-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-example01</p>
         */
        public Builder modelId(String modelId) {
            this.putPathParameter("modelId", modelId);
            this.modelId = modelId;
            return this;
        }

        /**
         * <p>The list of per-member limits for API consumer groups. Members of the same group are counted independently. If omitted, the original configuration is retained. Pass an empty array to clear all group rules for this model.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;tpm&quot;:300}]</p>
         */
        public Builder consumerGroups(java.util.List<ConsumerGroups> consumerGroups) {
            this.putBodyParameter("consumerGroups", consumerGroups);
            this.consumerGroups = consumerGroups;
            return this;
        }

        /**
         * <p>The complete list of API consumer limits. Pass an empty array to clear the API consumer limits for this model.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;tpm&quot;:300}]</p>
         */
        public Builder consumers(java.util.List<Consumers> consumers) {
            this.putBodyParameter("consumers", consumers);
            this.consumers = consumers;
            return this;
        }

        /**
         * <p>The revision returned from the last query. Set this parameter to 0 for the first configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder expectedRevision(Long expectedRevision) {
            this.putBodyParameter("expectedRevision", expectedRevision);
            this.expectedRevision = expectedRevision;
            return this;
        }

        /**
         * <p>The total tokens per minute (TPM) limit for the model within the instance. If omitted, the global limit is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        public Builder globalTpm(Long globalTpm) {
            this.putBodyParameter("globalTpm", globalTpm);
            this.globalTpm = globalTpm;
            return this;
        }

        @Override
        public UpdateModelTokenRateLimitRequest build() {
            return new UpdateModelTokenRateLimitRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateModelTokenRateLimitRequest} extends {@link TeaModel}
     *
     * <p>UpdateModelTokenRateLimitRequest</p>
     */
    public static class ConsumerGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerGroupId")
        private String consumerGroupId;

        @com.aliyun.core.annotation.NameInMap("tpm")
        private Long tpm;

        private ConsumerGroups(Builder builder) {
            this.consumerGroupId = builder.consumerGroupId;
            this.tpm = builder.tpm;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConsumerGroups create() {
            return builder().build();
        }

        /**
         * @return consumerGroupId
         */
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        /**
         * @return tpm
         */
        public Long getTpm() {
            return this.tpm;
        }

        public static final class Builder {
            private String consumerGroupId; 
            private Long tpm; 

            private Builder() {
            } 

            private Builder(ConsumerGroups model) {
                this.consumerGroupId = model.consumerGroupId;
                this.tpm = model.tpm;
            } 

            /**
             * <p>The ID of the API consumer group. This parameter is required when submitting rules for this group.</p>
             * 
             * <strong>example:</strong>
             * <p>csg-example01</p>
             */
            public Builder consumerGroupId(String consumerGroupId) {
                this.consumerGroupId = consumerGroupId;
                return this;
            }

            /**
             * <p>The tokens per minute (TPM) limit for each member of the group using this model. This parameter is required when submitting rules for this group.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder tpm(Long tpm) {
                this.tpm = tpm;
                return this;
            }

            public ConsumerGroups build() {
                return new ConsumerGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateModelTokenRateLimitRequest} extends {@link TeaModel}
     *
     * <p>UpdateModelTokenRateLimitRequest</p>
     */
    public static class Consumers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String consumerId;

        @com.aliyun.core.annotation.NameInMap("tpm")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long tpm;

        private Consumers(Builder builder) {
            this.consumerId = builder.consumerId;
            this.tpm = builder.tpm;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Consumers create() {
            return builder().build();
        }

        /**
         * @return consumerId
         */
        public String getConsumerId() {
            return this.consumerId;
        }

        /**
         * @return tpm
         */
        public Long getTpm() {
            return this.tpm;
        }

        public static final class Builder {
            private String consumerId; 
            private Long tpm; 

            private Builder() {
            } 

            private Builder(Consumers model) {
                this.consumerId = model.consumerId;
                this.tpm = model.tpm;
            } 

            /**
             * <p>The ID of the API consumer.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cs-example01</p>
             */
            public Builder consumerId(String consumerId) {
                this.consumerId = consumerId;
                return this;
            }

            /**
             * <p>The tokens per minute (TPM) limit for the API consumer using this model.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder tpm(Long tpm) {
                this.tpm = tpm;
                return this;
            }

            public Consumers build() {
                return new Consumers(this);
            } 

        } 

    }
}
