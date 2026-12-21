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
 * {@link UpdateModelConcurrencyLimitRequest} extends {@link RequestModel}
 *
 * <p>UpdateModelConcurrencyLimitRequest</p>
 */
public class UpdateModelConcurrencyLimitRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("globalConcurrency")
    private Long globalConcurrency;

    private UpdateModelConcurrencyLimitRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.modelId = builder.modelId;
        this.consumerGroups = builder.consumerGroups;
        this.consumers = builder.consumers;
        this.expectedRevision = builder.expectedRevision;
        this.globalConcurrency = builder.globalConcurrency;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateModelConcurrencyLimitRequest create() {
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
     * @return globalConcurrency
     */
    public Long getGlobalConcurrency() {
        return this.globalConcurrency;
    }

    public static final class Builder extends Request.Builder<UpdateModelConcurrencyLimitRequest, Builder> {
        private String gatewayId; 
        private String modelId; 
        private java.util.List<ConsumerGroups> consumerGroups; 
        private java.util.List<Consumers> consumers; 
        private Long expectedRevision; 
        private Long globalConcurrency; 

        private Builder() {
            super();
        } 

        private Builder(UpdateModelConcurrencyLimitRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.modelId = request.modelId;
            this.consumerGroups = request.consumerGroups;
            this.consumers = request.consumers;
            this.expectedRevision = request.expectedRevision;
            this.globalConcurrency = request.globalConcurrency;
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
         * <p>The actual model card ID, which starts with mc- or msc-, or the logical model ID, which starts with vm-.</p>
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
         * <p>The list of per-member limits for consumer groups. Members of the same group are counted independently. If this parameter is omitted or an empty array is passed, all concurrency rules for the model are cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;concurrency&quot;:300}]</p>
         */
        public Builder consumerGroups(java.util.List<ConsumerGroups> consumerGroups) {
            this.putBodyParameter("consumerGroups", consumerGroups);
            this.consumerGroups = consumerGroups;
            return this;
        }

        /**
         * <p>The complete list of consumer limits. Pass an empty array to clear the consumer limits for the model.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;concurrency&quot;:300}]</p>
         */
        public Builder consumers(java.util.List<Consumers> consumers) {
            this.putBodyParameter("consumers", consumers);
            this.consumers = consumers;
            return this;
        }

        /**
         * <p>The revision returned by the last query. Set this parameter to 0 for the first configuration.</p>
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
         * <p>The maximum total number of concurrent requests for the model within the instance. If this parameter is omitted, the global limit is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        public Builder globalConcurrency(Long globalConcurrency) {
            this.putBodyParameter("globalConcurrency", globalConcurrency);
            this.globalConcurrency = globalConcurrency;
            return this;
        }

        @Override
        public UpdateModelConcurrencyLimitRequest build() {
            return new UpdateModelConcurrencyLimitRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateModelConcurrencyLimitRequest} extends {@link TeaModel}
     *
     * <p>UpdateModelConcurrencyLimitRequest</p>
     */
    public static class ConsumerGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("concurrency")
        private Long concurrency;

        @com.aliyun.core.annotation.NameInMap("consumerGroupId")
        private String consumerGroupId;

        private ConsumerGroups(Builder builder) {
            this.concurrency = builder.concurrency;
            this.consumerGroupId = builder.consumerGroupId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConsumerGroups create() {
            return builder().build();
        }

        /**
         * @return concurrency
         */
        public Long getConcurrency() {
            return this.concurrency;
        }

        /**
         * @return consumerGroupId
         */
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        public static final class Builder {
            private Long concurrency; 
            private String consumerGroupId; 

            private Builder() {
            } 

            private Builder(ConsumerGroups model) {
                this.concurrency = model.concurrency;
                this.consumerGroupId = model.consumerGroupId;
            } 

            /**
             * <p>The maximum number of concurrent requests for each member of the group using the model. This parameter is required when submitting rules for the group.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder concurrency(Long concurrency) {
                this.concurrency = concurrency;
                return this;
            }

            /**
             * <p>The consumer group ID. This parameter is required when submitting rules for the group.</p>
             * 
             * <strong>example:</strong>
             * <p>csg-example01</p>
             */
            public Builder consumerGroupId(String consumerGroupId) {
                this.consumerGroupId = consumerGroupId;
                return this;
            }

            public ConsumerGroups build() {
                return new ConsumerGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateModelConcurrencyLimitRequest} extends {@link TeaModel}
     *
     * <p>UpdateModelConcurrencyLimitRequest</p>
     */
    public static class Consumers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("concurrency")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long concurrency;

        @com.aliyun.core.annotation.NameInMap("consumerId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String consumerId;

        private Consumers(Builder builder) {
            this.concurrency = builder.concurrency;
            this.consumerId = builder.consumerId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Consumers create() {
            return builder().build();
        }

        /**
         * @return concurrency
         */
        public Long getConcurrency() {
            return this.concurrency;
        }

        /**
         * @return consumerId
         */
        public String getConsumerId() {
            return this.consumerId;
        }

        public static final class Builder {
            private Long concurrency; 
            private String consumerId; 

            private Builder() {
            } 

            private Builder(Consumers model) {
                this.concurrency = model.concurrency;
                this.consumerId = model.consumerId;
            } 

            /**
             * <p>The maximum number of concurrent requests for the consumer using the model.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder concurrency(Long concurrency) {
                this.concurrency = concurrency;
                return this;
            }

            /**
             * <p>The consumer ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cs-example01</p>
             */
            public Builder consumerId(String consumerId) {
                this.consumerId = consumerId;
                return this;
            }

            public Consumers build() {
                return new Consumers(this);
            } 

        } 

    }
}
