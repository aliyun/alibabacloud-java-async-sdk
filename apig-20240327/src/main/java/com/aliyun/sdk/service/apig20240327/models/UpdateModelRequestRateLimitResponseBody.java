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
 * {@link UpdateModelRequestRateLimitResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateModelRequestRateLimitResponseBody</p>
 */
public class UpdateModelRequestRateLimitResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private UpdateModelRequestRateLimitResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateModelRequestRateLimitResponseBody create() {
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

        private Builder(UpdateModelRequestRateLimitResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The result code of the request. The value is Ok if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The saved quotas, version, and rule IDs for the current model.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;revision&quot;:1,&quot;appliedRevision&quot;:1,&quot;globalRpm&quot;:1800,&quot;consumers&quot;:[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;rpm&quot;:300}],&quot;globalRuleId&quot;:&quot;model-rpm/gw-example01/msc-example01/global&quot;,&quot;consumerRuleIds&quot;:{&quot;cs-example01&quot;:&quot;model-rpm/gw-example01/msc-example01/consumer/cs-example01&quot;}}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The cause of the error. This parameter can be omitted if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified gateway does not exist.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>7A35E9B2-4C16-4E90-8A71-24F3BB508C01</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public UpdateModelRequestRateLimitResponseBody build() {
            return new UpdateModelRequestRateLimitResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link UpdateModelRequestRateLimitResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateModelRequestRateLimitResponseBody</p>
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
     * {@link UpdateModelRequestRateLimitResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateModelRequestRateLimitResponseBody</p>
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
    /**
     * 
     * {@link UpdateModelRequestRateLimitResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateModelRequestRateLimitResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("appliedRevision")
        private Long appliedRevision;

        @com.aliyun.core.annotation.NameInMap("consumerGroupRuleIds")
        private java.util.Map<String, String> consumerGroupRuleIds;

        @com.aliyun.core.annotation.NameInMap("consumerGroups")
        private java.util.List<ConsumerGroups> consumerGroups;

        @com.aliyun.core.annotation.NameInMap("consumerRuleIds")
        private java.util.Map<String, String> consumerRuleIds;

        @com.aliyun.core.annotation.NameInMap("consumers")
        private java.util.List<Consumers> consumers;

        @com.aliyun.core.annotation.NameInMap("gatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("globalRpm")
        private Long globalRpm;

        @com.aliyun.core.annotation.NameInMap("globalRuleId")
        private String globalRuleId;

        @com.aliyun.core.annotation.NameInMap("modelId")
        private String modelId;

        @com.aliyun.core.annotation.NameInMap("revision")
        private Long revision;

        private Data(Builder builder) {
            this.appliedRevision = builder.appliedRevision;
            this.consumerGroupRuleIds = builder.consumerGroupRuleIds;
            this.consumerGroups = builder.consumerGroups;
            this.consumerRuleIds = builder.consumerRuleIds;
            this.consumers = builder.consumers;
            this.gatewayId = builder.gatewayId;
            this.globalRpm = builder.globalRpm;
            this.globalRuleId = builder.globalRuleId;
            this.modelId = builder.modelId;
            this.revision = builder.revision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return appliedRevision
         */
        public Long getAppliedRevision() {
            return this.appliedRevision;
        }

        /**
         * @return consumerGroupRuleIds
         */
        public java.util.Map<String, String> getConsumerGroupRuleIds() {
            return this.consumerGroupRuleIds;
        }

        /**
         * @return consumerGroups
         */
        public java.util.List<ConsumerGroups> getConsumerGroups() {
            return this.consumerGroups;
        }

        /**
         * @return consumerRuleIds
         */
        public java.util.Map<String, String> getConsumerRuleIds() {
            return this.consumerRuleIds;
        }

        /**
         * @return consumers
         */
        public java.util.List<Consumers> getConsumers() {
            return this.consumers;
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return globalRpm
         */
        public Long getGlobalRpm() {
            return this.globalRpm;
        }

        /**
         * @return globalRuleId
         */
        public String getGlobalRuleId() {
            return this.globalRuleId;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        public static final class Builder {
            private Long appliedRevision; 
            private java.util.Map<String, String> consumerGroupRuleIds; 
            private java.util.List<ConsumerGroups> consumerGroups; 
            private java.util.Map<String, String> consumerRuleIds; 
            private java.util.List<Consumers> consumers; 
            private String gatewayId; 
            private Long globalRpm; 
            private String globalRuleId; 
            private String modelId; 
            private Long revision; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.appliedRevision = model.appliedRevision;
                this.consumerGroupRuleIds = model.consumerGroupRuleIds;
                this.consumerGroups = model.consumerGroups;
                this.consumerRuleIds = model.consumerRuleIds;
                this.consumers = model.consumers;
                this.gatewayId = model.gatewayId;
                this.globalRpm = model.globalRpm;
                this.globalRuleId = model.globalRuleId;
                this.modelId = model.modelId;
                this.revision = model.revision;
            } 

            /**
             * <p>The configuration version that was most recently and successfully delivered to the control plane.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder appliedRevision(Long appliedRevision) {
                this.appliedRevision = appliedRevision;
                return this;
            }

            /**
             * <p>The mapping of consumer group IDs to model rate limiting rule IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;csg-example01&quot;:&quot;model-rpm/gw-example01/msc-example01/consumer-group/csg-example01&quot;}</p>
             */
            public Builder consumerGroupRuleIds(java.util.Map<String, String> consumerGroupRuleIds) {
                this.consumerGroupRuleIds = consumerGroupRuleIds;
                return this;
            }

            /**
             * <p>The list of per-member quotas for consumer groups. Members in the same group are counted independently.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;rpm&quot;:300}]</p>
             */
            public Builder consumerGroups(java.util.List<ConsumerGroups> consumerGroups) {
                this.consumerGroups = consumerGroups;
                return this;
            }

            /**
             * <p>The mapping of consumer IDs to model rate limiting rule IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cs-example01&quot;:&quot;model-rpm/gw-example01/msc-example01/consumer/cs-example01&quot;}</p>
             */
            public Builder consumerRuleIds(java.util.Map<String, String> consumerRuleIds) {
                this.consumerRuleIds = consumerRuleIds;
                return this;
            }

            /**
             * <p>The list of configured consumer quotas for the model.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;consumerId&quot;:&quot;cs-example01&quot;,&quot;rpm&quot;:300}]</p>
             */
            public Builder consumers(java.util.List<Consumers> consumers) {
                this.consumers = consumers;
                return this;
            }

            /**
             * <p>The instance ID of the dedicated AI gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-example01</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>The global requests per minute (RPM) limit for the model shared by all consumers within the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>1800</p>
             */
            public Builder globalRpm(Long globalRpm) {
                this.globalRpm = globalRpm;
                return this;
            }

            /**
             * <p>The rule ID for the global model quota. This ID corresponds to the rule hits in the gateway throttling logs. This field is returned only when a global quota is configured.</p>
             * 
             * <strong>example:</strong>
             * <p>model-rpm/gw-example01/msc-example01/global</p>
             */
            public Builder globalRuleId(String globalRuleId) {
                this.globalRuleId = globalRuleId;
                return this;
            }

            /**
             * <p>The actual model card ID that starts with mc- or msc-, or the logical model ID that starts with vm-.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-example01</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The saved version shared by the model TPM and RPM configurations. Pass this value as expectedRevision for subsequent modifications.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
