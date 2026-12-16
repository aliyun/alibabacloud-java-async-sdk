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
 * {@link UpdateModelRequestRateLimitRequest} extends {@link RequestModel}
 *
 * <p>UpdateModelRequestRateLimitRequest</p>
 */
public class UpdateModelRequestRateLimitRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("globalRpm")
    private Long globalRpm;

    private UpdateModelRequestRateLimitRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.modelId = builder.modelId;
        this.consumerGroups = builder.consumerGroups;
        this.consumers = builder.consumers;
        this.expectedRevision = builder.expectedRevision;
        this.globalRpm = builder.globalRpm;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateModelRequestRateLimitRequest create() {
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
     * @return globalRpm
     */
    public Long getGlobalRpm() {
        return this.globalRpm;
    }

    public static final class Builder extends Request.Builder<UpdateModelRequestRateLimitRequest, Builder> {
        private String gatewayId; 
        private String modelId; 
        private java.util.List<ConsumerGroups> consumerGroups; 
        private java.util.List<Consumers> consumers; 
        private Long expectedRevision; 
        private Long globalRpm; 

        private Builder() {
            super();
        } 

        private Builder(UpdateModelRequestRateLimitRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.modelId = request.modelId;
            this.consumerGroups = request.consumerGroups;
            this.consumers = request.consumers;
            this.expectedRevision = request.expectedRevision;
            this.globalRpm = request.globalRpm;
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
         * <p>The actual model card ID that starts with mc- or msc-, or the logical model ID that starts with vm-.</p>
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
         * <p>The list of per-member quotas for consumer groups. Members in the same group are counted independently. Omitting this parameter or passing an empty array clears all RPM group rules for the model.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;rpm&quot;:300}]</p>
         */
        public Builder consumerGroups(java.util.List<ConsumerGroups> consumerGroups) {
            this.putBodyParameter("consumerGroups", consumerGroups);
            this.consumerGroups = consumerGroups;
            return this;
        }

        /**
         * <p>The complete list of consumer quotas. Pass an empty array to clear the consumer quotas for the model.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;rpm&quot;:300}]</p>
         */
        public Builder consumers(java.util.List<Consumers> consumers) {
            this.putBodyParameter("consumers", consumers);
            this.consumers = consumers;
            return this;
        }

        /**
         * <p>The revision returned by the last query. Set this parameter to 0 for the initial configuration.</p>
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
         * <p>The global requests per minute (RPM) limit for the model within the instance. Omitting this parameter disables the global quota.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        public Builder globalRpm(Long globalRpm) {
            this.putBodyParameter("globalRpm", globalRpm);
            this.globalRpm = globalRpm;
            return this;
        }

        @Override
        public UpdateModelRequestRateLimitRequest build() {
            return new UpdateModelRequestRateLimitRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateModelRequestRateLimitRequest} extends {@link TeaModel}
     *
     * <p>UpdateModelRequestRateLimitRequest</p>
     */
    public static class ConsumerGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerGroupId")
        private String consumerGroupId;

        @com.aliyun.core.annotation.NameInMap("rpm")
        private Long rpm;

        private ConsumerGroups(Builder builder) {
            this.consumerGroupId = builder.consumerGroupId;
            this.rpm = builder.rpm;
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
         * @return rpm
         */
        public Long getRpm() {
            return this.rpm;
        }

        public static final class Builder {
            private String consumerGroupId; 
            private Long rpm; 

            private Builder() {
            } 

            private Builder(ConsumerGroups model) {
                this.consumerGroupId = model.consumerGroupId;
                this.rpm = model.rpm;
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

            /**
             * <p>The requests per minute (RPM) limit for each member of the group using the model. This parameter is required when submitting rules for the group.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder rpm(Long rpm) {
                this.rpm = rpm;
                return this;
            }

            public ConsumerGroups build() {
                return new ConsumerGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateModelRequestRateLimitRequest} extends {@link TeaModel}
     *
     * <p>UpdateModelRequestRateLimitRequest</p>
     */
    public static class Consumers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String consumerId;

        @com.aliyun.core.annotation.NameInMap("rpm")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long rpm;

        private Consumers(Builder builder) {
            this.consumerId = builder.consumerId;
            this.rpm = builder.rpm;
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
         * @return rpm
         */
        public Long getRpm() {
            return this.rpm;
        }

        public static final class Builder {
            private String consumerId; 
            private Long rpm; 

            private Builder() {
            } 

            private Builder(Consumers model) {
                this.consumerId = model.consumerId;
                this.rpm = model.rpm;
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

            /**
             * <p>The requests per minute (RPM) limit for the consumer using the model.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder rpm(Long rpm) {
                this.rpm = rpm;
                return this;
            }

            public Consumers build() {
                return new Consumers(this);
            } 

        } 

    }
}
