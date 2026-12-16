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
 * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
 *
 * <p>GetConsumerAccessOverviewResponseBody</p>
 */
public class GetConsumerAccessOverviewResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetConsumerAccessOverviewResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetConsumerAccessOverviewResponseBody create() {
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

        private Builder(GetConsumerAccessOverviewResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response status code. Ok indicates a successful request, and a specific business error code indicates a failed request.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The business result returned by the consumer operation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;gateway&quot;:{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;name&quot;:&quot;team-ai-gateway&quot;},&quot;identityDescription&quot;:&quot;对话服务使用的消费者&quot;,&quot;resources&quot;:[{&quot;resourceId&quot;:&quot;api-example01&quot;,&quot;name&quot;:&quot;team-chat&quot;,&quot;resourceType&quot;:&quot;ModelApi&quot;,&quot;models&quot;:[],&quot;modelGroups&quot;:[]}],&quot;quotas&quot;:[],&quot;impacts&quot;:[{&quot;gateway&quot;:{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;name&quot;:&quot;team-ai-gateway&quot;},&quot;resources&quot;:[&quot;team-chat&quot;],&quot;authorizationCounts&quot;:{&quot;modelApis&quot;:1,&quot;mcpServers&quot;:0,&quot;agentApis&quot;:0}}],&quot;modelTpmLimits&quot;:[{&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;consumerTpm&quot;:300,&quot;globalTpm&quot;:1800}],&quot;complete&quot;:true}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message that describes the request processing result.</p>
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

        public GetConsumerAccessOverviewResponseBody build() {
            return new GetConsumerAccessOverviewResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class Gateway extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("gatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private Gateway(Builder builder) {
            this.gatewayId = builder.gatewayId;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Gateway create() {
            return builder().build();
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

        public static final class Builder {
            private String gatewayId; 
            private String name; 

            private Builder() {
            } 

            private Builder(Gateway model) {
                this.gatewayId = model.gatewayId;
                this.name = model.name;
            } 

            /**
             * <p>The ID of the AI gateway instance to which the resource belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-d00000000000000000000</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>The name of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Gateway build() {
                return new Gateway(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class AuthorizationCounts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentApis")
        private Integer agentApis;

        @com.aliyun.core.annotation.NameInMap("mcpServers")
        private Integer mcpServers;

        @com.aliyun.core.annotation.NameInMap("modelApis")
        private Integer modelApis;

        private AuthorizationCounts(Builder builder) {
            this.agentApis = builder.agentApis;
            this.mcpServers = builder.mcpServers;
            this.modelApis = builder.modelApis;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AuthorizationCounts create() {
            return builder().build();
        }

        /**
         * @return agentApis
         */
        public Integer getAgentApis() {
            return this.agentApis;
        }

        /**
         * @return mcpServers
         */
        public Integer getMcpServers() {
            return this.mcpServers;
        }

        /**
         * @return modelApis
         */
        public Integer getModelApis() {
            return this.modelApis;
        }

        public static final class Builder {
            private Integer agentApis; 
            private Integer mcpServers; 
            private Integer modelApis; 

            private Builder() {
            } 

            private Builder(AuthorizationCounts model) {
                this.agentApis = model.agentApis;
                this.mcpServers = model.mcpServers;
                this.modelApis = model.modelApis;
            } 

            /**
             * <p>The number of agent APIs with configured authorizations.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder agentApis(Integer agentApis) {
                this.agentApis = agentApis;
                return this;
            }

            /**
             * <p>The number of MCP servers with configured authorizations.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder mcpServers(Integer mcpServers) {
                this.mcpServers = mcpServers;
                return this;
            }

            /**
             * <p>The number of model APIs with configured authorizations.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder modelApis(Integer modelApis) {
                this.modelApis = modelApis;
                return this;
            }

            public AuthorizationCounts build() {
                return new AuthorizationCounts(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class ImpactsGateway extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("gatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private ImpactsGateway(Builder builder) {
            this.gatewayId = builder.gatewayId;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ImpactsGateway create() {
            return builder().build();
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

        public static final class Builder {
            private String gatewayId; 
            private String name; 

            private Builder() {
            } 

            private Builder(ImpactsGateway model) {
                this.gatewayId = model.gatewayId;
                this.name = model.name;
            } 

            /**
             * <p>The ID of the AI gateway instance to which the resource belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-d00000000000000000000</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>The name of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ImpactsGateway build() {
                return new ImpactsGateway(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class Impacts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("authorizationCounts")
        private AuthorizationCounts authorizationCounts;

        @com.aliyun.core.annotation.NameInMap("gateway")
        private ImpactsGateway gateway;

        @com.aliyun.core.annotation.NameInMap("resources")
        private java.util.List<String> resources;

        private Impacts(Builder builder) {
            this.authorizationCounts = builder.authorizationCounts;
            this.gateway = builder.gateway;
            this.resources = builder.resources;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Impacts create() {
            return builder().build();
        }

        /**
         * @return authorizationCounts
         */
        public AuthorizationCounts getAuthorizationCounts() {
            return this.authorizationCounts;
        }

        /**
         * @return gateway
         */
        public ImpactsGateway getGateway() {
            return this.gateway;
        }

        /**
         * @return resources
         */
        public java.util.List<String> getResources() {
            return this.resources;
        }

        public static final class Builder {
            private AuthorizationCounts authorizationCounts; 
            private ImpactsGateway gateway; 
            private java.util.List<String> resources; 

            private Builder() {
            } 

            private Builder(Impacts model) {
                this.authorizationCounts = model.authorizationCounts;
                this.gateway = model.gateway;
                this.resources = model.resources;
            } 

            /**
             * <p>The number of authorization configurations grouped by resource type.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;modelApis&quot;:1,&quot;mcpServers&quot;:0,&quot;agentApis&quot;:0}</p>
             */
            public Builder authorizationCounts(AuthorizationCounts authorizationCounts) {
                this.authorizationCounts = authorizationCounts;
                return this;
            }

            /**
             * <p>The identifier and name of the gateway in the current context.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;name&quot;:&quot;team-ai-gateway&quot;}</p>
             */
            public Builder gateway(ImpactsGateway gateway) {
                this.gateway = gateway;
                return this;
            }

            /**
             * <p>The collection of resources for which the consumer is authorized.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;team-chat&quot;]</p>
             */
            public Builder resources(java.util.List<String> resources) {
                this.resources = resources;
                return this;
            }

            public Impacts build() {
                return new Impacts(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class ConsumerGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerGroupId")
        private String consumerGroupId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("rpm")
        private Long rpm;

        private ConsumerGroups(Builder builder) {
            this.consumerGroupId = builder.consumerGroupId;
            this.name = builder.name;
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
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return rpm
         */
        public Long getRpm() {
            return this.rpm;
        }

        public static final class Builder {
            private String consumerGroupId; 
            private String name; 
            private Long rpm; 

            private Builder() {
            } 

            private Builder(ConsumerGroups model) {
                this.consumerGroupId = model.consumerGroupId;
                this.name = model.name;
                this.rpm = model.rpm;
            } 

            /**
             * <p>The stable consumer group ID corresponding to the inherited rule.</p>
             * 
             * <strong>example:</strong>
             * <p>csg-example01</p>
             */
            public Builder consumerGroupId(String consumerGroupId) {
                this.consumerGroupId = consumerGroupId;
                return this;
            }

            /**
             * <p>The current name of the consumer group.</p>
             * 
             * <strong>example:</strong>
             * <p>team-apps</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The maximum requests per minute for each member of the group on this model.</p>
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
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class ModelRpmLimits extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerGroups")
        private java.util.List<ConsumerGroups> consumerGroups;

        @com.aliyun.core.annotation.NameInMap("consumerRpm")
        private Long consumerRpm;

        @com.aliyun.core.annotation.NameInMap("effectiveRpm")
        private Long effectiveRpm;

        @com.aliyun.core.annotation.NameInMap("globalRpm")
        private Long globalRpm;

        @com.aliyun.core.annotation.NameInMap("modelId")
        private String modelId;

        private ModelRpmLimits(Builder builder) {
            this.consumerGroups = builder.consumerGroups;
            this.consumerRpm = builder.consumerRpm;
            this.effectiveRpm = builder.effectiveRpm;
            this.globalRpm = builder.globalRpm;
            this.modelId = builder.modelId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelRpmLimits create() {
            return builder().build();
        }

        /**
         * @return consumerGroups
         */
        public java.util.List<ConsumerGroups> getConsumerGroups() {
            return this.consumerGroups;
        }

        /**
         * @return consumerRpm
         */
        public Long getConsumerRpm() {
            return this.consumerRpm;
        }

        /**
         * @return effectiveRpm
         */
        public Long getEffectiveRpm() {
            return this.effectiveRpm;
        }

        /**
         * @return globalRpm
         */
        public Long getGlobalRpm() {
            return this.globalRpm;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        public static final class Builder {
            private java.util.List<ConsumerGroups> consumerGroups; 
            private Long consumerRpm; 
            private Long effectiveRpm; 
            private Long globalRpm; 
            private String modelId; 

            private Builder() {
            } 

            private Builder(ModelRpmLimits model) {
                this.consumerGroups = model.consumerGroups;
                this.consumerRpm = model.consumerRpm;
                this.effectiveRpm = model.effectiveRpm;
                this.globalRpm = model.globalRpm;
                this.modelId = model.modelId;
            } 

            /**
             * <p>The groups to which the consumer currently belongs and that have configured limits for the model.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;name&quot;:&quot;team-apps&quot;,&quot;rpm&quot;:300}]</p>
             */
            public Builder consumerGroups(java.util.List<ConsumerGroups> consumerGroups) {
                this.consumerGroups = consumerGroups;
                return this;
            }

            /**
             * <p>The maximum requests per minute for the current consumer using this model. This field is returned only when a rule is configured for this consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder consumerRpm(Long consumerRpm) {
                this.consumerRpm = consumerRpm;
                return this;
            }

            /**
             * <p>The lowest requests per minute limit among individual and effective group rules. The global model limit applies separately.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder effectiveRpm(Long effectiveRpm) {
                this.effectiveRpm = effectiveRpm;
                return this;
            }

            /**
             * <p>The maximum requests per minute shared by all consumers for this model within the instance. This field is returned only when a global model limit is configured.</p>
             * 
             * <strong>example:</strong>
             * <p>1800</p>
             */
            public Builder globalRpm(Long globalRpm) {
                this.globalRpm = globalRpm;
                return this;
            }

            /**
             * <p>The actual model card ID (starting with mc- or msc-) or the logical model ID (starting with vm-).</p>
             * 
             * <strong>example:</strong>
             * <p>msc-example01</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            public ModelRpmLimits build() {
                return new ModelRpmLimits(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class ModelTpmLimitsConsumerGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerGroupId")
        private String consumerGroupId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("tpm")
        private Long tpm;

        private ModelTpmLimitsConsumerGroups(Builder builder) {
            this.consumerGroupId = builder.consumerGroupId;
            this.name = builder.name;
            this.tpm = builder.tpm;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelTpmLimitsConsumerGroups create() {
            return builder().build();
        }

        /**
         * @return consumerGroupId
         */
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return tpm
         */
        public Long getTpm() {
            return this.tpm;
        }

        public static final class Builder {
            private String consumerGroupId; 
            private String name; 
            private Long tpm; 

            private Builder() {
            } 

            private Builder(ModelTpmLimitsConsumerGroups model) {
                this.consumerGroupId = model.consumerGroupId;
                this.name = model.name;
                this.tpm = model.tpm;
            } 

            /**
             * <p>The stable consumer group ID corresponding to the inherited rule.</p>
             * 
             * <strong>example:</strong>
             * <p>csg-example01</p>
             */
            public Builder consumerGroupId(String consumerGroupId) {
                this.consumerGroupId = consumerGroupId;
                return this;
            }

            /**
             * <p>The current name of the consumer group.</p>
             * 
             * <strong>example:</strong>
             * <p>team-apps</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The maximum number of tokens per minute for each member of the group on this model.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder tpm(Long tpm) {
                this.tpm = tpm;
                return this;
            }

            public ModelTpmLimitsConsumerGroups build() {
                return new ModelTpmLimitsConsumerGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class ModelTpmLimits extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerGroups")
        private java.util.List<ModelTpmLimitsConsumerGroups> consumerGroups;

        @com.aliyun.core.annotation.NameInMap("consumerTpm")
        private Long consumerTpm;

        @com.aliyun.core.annotation.NameInMap("effectiveTpm")
        private Long effectiveTpm;

        @com.aliyun.core.annotation.NameInMap("globalTpm")
        private Long globalTpm;

        @com.aliyun.core.annotation.NameInMap("modelId")
        private String modelId;

        private ModelTpmLimits(Builder builder) {
            this.consumerGroups = builder.consumerGroups;
            this.consumerTpm = builder.consumerTpm;
            this.effectiveTpm = builder.effectiveTpm;
            this.globalTpm = builder.globalTpm;
            this.modelId = builder.modelId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelTpmLimits create() {
            return builder().build();
        }

        /**
         * @return consumerGroups
         */
        public java.util.List<ModelTpmLimitsConsumerGroups> getConsumerGroups() {
            return this.consumerGroups;
        }

        /**
         * @return consumerTpm
         */
        public Long getConsumerTpm() {
            return this.consumerTpm;
        }

        /**
         * @return effectiveTpm
         */
        public Long getEffectiveTpm() {
            return this.effectiveTpm;
        }

        /**
         * @return globalTpm
         */
        public Long getGlobalTpm() {
            return this.globalTpm;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        public static final class Builder {
            private java.util.List<ModelTpmLimitsConsumerGroups> consumerGroups; 
            private Long consumerTpm; 
            private Long effectiveTpm; 
            private Long globalTpm; 
            private String modelId; 

            private Builder() {
            } 

            private Builder(ModelTpmLimits model) {
                this.consumerGroups = model.consumerGroups;
                this.consumerTpm = model.consumerTpm;
                this.effectiveTpm = model.effectiveTpm;
                this.globalTpm = model.globalTpm;
                this.modelId = model.modelId;
            } 

            /**
             * <p>The groups to which the consumer currently belongs and that have configured limits for the model.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;consumerGroupId&quot;:&quot;csg-example01&quot;,&quot;name&quot;:&quot;team-apps&quot;,&quot;tpm&quot;:300}]</p>
             */
            public Builder consumerGroups(java.util.List<ModelTpmLimitsConsumerGroups> consumerGroups) {
                this.consumerGroups = consumerGroups;
                return this;
            }

            /**
             * <p>The maximum number of tokens per minute that the current consumer can use for the model. Returned only when a rule is configured for the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder consumerTpm(Long consumerTpm) {
                this.consumerTpm = consumerTpm;
                return this;
            }

            /**
             * <p>The lowest tokens per minute limit among individual and effective group rules. The global model limit applies separately.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder effectiveTpm(Long effectiveTpm) {
                this.effectiveTpm = effectiveTpm;
                return this;
            }

            /**
             * <p>The maximum number of tokens per minute shared by all consumers for the model within the instance. Returned only when a global limit is configured for the model.</p>
             * 
             * <strong>example:</strong>
             * <p>1800</p>
             */
            public Builder globalTpm(Long globalTpm) {
                this.globalTpm = globalTpm;
                return this;
            }

            /**
             * <p>The physical model card ID starting with msc- or the logical model ID starting with vm-.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-example01</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            public ModelTpmLimits build() {
                return new ModelTpmLimits(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class Quotas extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("limit")
        private Long limit;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("periodMultiplier")
        private Long periodMultiplier;

        @com.aliyun.core.annotation.NameInMap("periodType")
        private String periodType;

        @com.aliyun.core.annotation.NameInMap("ruleId")
        private String ruleId;

        @com.aliyun.core.annotation.NameInMap("subjectId")
        private String subjectId;

        @com.aliyun.core.annotation.NameInMap("subjectName")
        private String subjectName;

        @com.aliyun.core.annotation.NameInMap("subjectType")
        private String subjectType;

        @com.aliyun.core.annotation.NameInMap("unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("used")
        private Double used;

        @com.aliyun.core.annotation.NameInMap("windowAlignment")
        private String windowAlignment;

        private Quotas(Builder builder) {
            this.limit = builder.limit;
            this.name = builder.name;
            this.periodMultiplier = builder.periodMultiplier;
            this.periodType = builder.periodType;
            this.ruleId = builder.ruleId;
            this.subjectId = builder.subjectId;
            this.subjectName = builder.subjectName;
            this.subjectType = builder.subjectType;
            this.unit = builder.unit;
            this.used = builder.used;
            this.windowAlignment = builder.windowAlignment;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Quotas create() {
            return builder().build();
        }

        /**
         * @return limit
         */
        public Long getLimit() {
            return this.limit;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return periodMultiplier
         */
        public Long getPeriodMultiplier() {
            return this.periodMultiplier;
        }

        /**
         * @return periodType
         */
        public String getPeriodType() {
            return this.periodType;
        }

        /**
         * @return ruleId
         */
        public String getRuleId() {
            return this.ruleId;
        }

        /**
         * @return subjectId
         */
        public String getSubjectId() {
            return this.subjectId;
        }

        /**
         * @return subjectName
         */
        public String getSubjectName() {
            return this.subjectName;
        }

        /**
         * @return subjectType
         */
        public String getSubjectType() {
            return this.subjectType;
        }

        /**
         * @return unit
         */
        public String getUnit() {
            return this.unit;
        }

        /**
         * @return used
         */
        public Double getUsed() {
            return this.used;
        }

        /**
         * @return windowAlignment
         */
        public String getWindowAlignment() {
            return this.windowAlignment;
        }

        public static final class Builder {
            private Long limit; 
            private String name; 
            private Long periodMultiplier; 
            private String periodType; 
            private String ruleId; 
            private String subjectId; 
            private String subjectName; 
            private String subjectType; 
            private String unit; 
            private Double used; 
            private String windowAlignment; 

            private Builder() {
            } 

            private Builder(Quotas model) {
                this.limit = model.limit;
                this.name = model.name;
                this.periodMultiplier = model.periodMultiplier;
                this.periodType = model.periodType;
                this.ruleId = model.ruleId;
                this.subjectId = model.subjectId;
                this.subjectName = model.subjectName;
                this.subjectType = model.subjectType;
                this.unit = model.unit;
                this.used = model.used;
                this.windowAlignment = model.windowAlignment;
            } 

            /**
             * <p>The quota limit for the current rule. The unit of measurement is the same as the unit field.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000</p>
             */
            public Builder limit(Long limit) {
                this.limit = limit;
                return this;
            }

            /**
             * <p>The name of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The multiplier for the custom period.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder periodMultiplier(Long periodMultiplier) {
                this.periodMultiplier = periodMultiplier;
                return this;
            }

            /**
             * <p>The type of the quota period. Valid values: day, week, and month.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder periodType(String periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>The ID of the quota rule.</p>
             * 
             * <strong>example:</strong>
             * <p>qr-d00000000000000000000</p>
             */
            public Builder ruleId(String ruleId) {
                this.ruleId = ruleId;
                return this;
            }

            /**
             * <p>The ID of the subject to which the quota belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>cs-d00000000000000000000</p>
             */
            public Builder subjectId(String subjectId) {
                this.subjectId = subjectId;
                return this;
            }

            /**
             * <p>The name of the subject to which the quota belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer</p>
             */
            public Builder subjectName(String subjectName) {
                this.subjectName = subjectName;
                return this;
            }

            /**
             * <p>The type of the quota subject. Valid values: consumer and consumer_group.</p>
             * 
             * <strong>example:</strong>
             * <p>consumer</p>
             */
            public Builder subjectType(String subjectType) {
                this.subjectType = subjectType;
                return this;
            }

            /**
             * <p>The unit of measurement for the quota.</p>
             * 
             * <strong>example:</strong>
             * <p>token</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The used quota within the current period for the rule. The unit of measurement is the same as the unit field.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder used(Double used) {
                this.used = used;
                return this;
            }

            /**
             * <p>The alignment method for the period window. Valid values: calendar for natural periods and epoch for custom base periods.</p>
             * 
             * <strong>example:</strong>
             * <p>calendar</p>
             */
            public Builder windowAlignment(String windowAlignment) {
                this.windowAlignment = windowAlignment;
                return this;
            }

            public Quotas build() {
                return new Quotas(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class EntitlementState extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("appliedRevision")
        private Long appliedRevision;

        @com.aliyun.core.annotation.NameInMap("desiredRevision")
        private Long desiredRevision;

        @com.aliyun.core.annotation.NameInMap("errorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private EntitlementState(Builder builder) {
            this.appliedRevision = builder.appliedRevision;
            this.desiredRevision = builder.desiredRevision;
            this.errorMessage = builder.errorMessage;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EntitlementState create() {
            return builder().build();
        }

        /**
         * @return appliedRevision
         */
        public Long getAppliedRevision() {
            return this.appliedRevision;
        }

        /**
         * @return desiredRevision
         */
        public Long getDesiredRevision() {
            return this.desiredRevision;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Long appliedRevision; 
            private Long desiredRevision; 
            private String errorMessage; 
            private String status; 

            private Builder() {
            } 

            private Builder(EntitlementState model) {
                this.appliedRevision = model.appliedRevision;
                this.desiredRevision = model.desiredRevision;
                this.errorMessage = model.errorMessage;
                this.status = model.status;
            } 

            /**
             * <p>The applied authorization revision number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder appliedRevision(Long appliedRevision) {
                this.appliedRevision = appliedRevision;
                return this;
            }

            /**
             * <p>The expected authorization revision number to be delivered.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder desiredRevision(Long desiredRevision) {
                this.desiredRevision = desiredRevision;
                return this;
            }

            /**
             * <p>The error description when processing fails. Empty when no error occurs.</p>
             * 
             * <strong>example:</strong>
             * <p>Configuration delivery failed</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The entitlement delivery status. Valid values: Pending, Applying, Committed, and Failed.</p>
             * 
             * <strong>example:</strong>
             * <p>Committed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public EntitlementState build() {
                return new EntitlementState(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class Models extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerGroupName")
        private String consumerGroupName;

        @com.aliyun.core.annotation.NameInMap("modelCardId")
        private String modelCardId;

        @com.aliyun.core.annotation.NameInMap("modelSourceId")
        private String modelSourceId;

        @com.aliyun.core.annotation.NameInMap("modelSourceName")
        private String modelSourceName;

        @com.aliyun.core.annotation.NameInMap("modelType")
        private String modelType;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private Models(Builder builder) {
            this.consumerGroupName = builder.consumerGroupName;
            this.modelCardId = builder.modelCardId;
            this.modelSourceId = builder.modelSourceId;
            this.modelSourceName = builder.modelSourceName;
            this.modelType = builder.modelType;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Models create() {
            return builder().build();
        }

        /**
         * @return consumerGroupName
         */
        public String getConsumerGroupName() {
            return this.consumerGroupName;
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        /**
         * @return modelSourceId
         */
        public String getModelSourceId() {
            return this.modelSourceId;
        }

        /**
         * @return modelSourceName
         */
        public String getModelSourceName() {
            return this.modelSourceName;
        }

        /**
         * @return modelType
         */
        public String getModelType() {
            return this.modelType;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String consumerGroupName; 
            private String modelCardId; 
            private String modelSourceId; 
            private String modelSourceName; 
            private String modelType; 
            private String name; 

            private Builder() {
            } 

            private Builder(Models model) {
                this.consumerGroupName = model.consumerGroupName;
                this.modelCardId = model.modelCardId;
                this.modelSourceId = model.modelSourceId;
                this.modelSourceName = model.modelSourceName;
                this.modelType = model.modelType;
                this.name = model.name;
            } 

            /**
             * <p>The name of the consumer group that grants this authorization.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer-group</p>
             */
            public Builder consumerGroupName(String consumerGroupName) {
                this.consumerGroupName = consumerGroupName;
                return this;
            }

            /**
             * <p>The model identifier. A source model card ID is used for a standard model, and a vm- prefix identifier is used for a logical model endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            /**
             * <p>The model source ID, which is the modelSourceId returned by CreateAiModelSource.</p>
             * 
             * <strong>example:</strong>
             * <p>ms-d00000000000000000000</p>
             */
            public Builder modelSourceId(String modelSourceId) {
                this.modelSourceId = modelSourceId;
                return this;
            }

            /**
             * <p>The display name of the model source.</p>
             * 
             * <strong>example:</strong>
             * <p>Model Studio model source</p>
             */
            public Builder modelSourceName(String modelSourceName) {
                this.modelSourceName = modelSourceName;
                return this;
            }

            /**
             * <p>The model type. Valid values: Model and LogicalModel.</p>
             * 
             * <strong>example:</strong>
             * <p>Model</p>
             */
            public Builder modelType(String modelType) {
                this.modelType = modelType;
                return this;
            }

            /**
             * <p>The name of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Models build() {
                return new Models(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class ModelGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerGroupName")
        private String consumerGroupName;

        @com.aliyun.core.annotation.NameInMap("modelGroupId")
        private String modelGroupId;

        @com.aliyun.core.annotation.NameInMap("models")
        private java.util.List<Models> models;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private ModelGroups(Builder builder) {
            this.consumerGroupName = builder.consumerGroupName;
            this.modelGroupId = builder.modelGroupId;
            this.models = builder.models;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelGroups create() {
            return builder().build();
        }

        /**
         * @return consumerGroupName
         */
        public String getConsumerGroupName() {
            return this.consumerGroupName;
        }

        /**
         * @return modelGroupId
         */
        public String getModelGroupId() {
            return this.modelGroupId;
        }

        /**
         * @return models
         */
        public java.util.List<Models> getModels() {
            return this.models;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String consumerGroupName; 
            private String modelGroupId; 
            private java.util.List<Models> models; 
            private String name; 

            private Builder() {
            } 

            private Builder(ModelGroups model) {
                this.consumerGroupName = model.consumerGroupName;
                this.modelGroupId = model.modelGroupId;
                this.models = model.models;
                this.name = model.name;
            } 

            /**
             * <p>The name of the consumer group that grants this authorization.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer-group</p>
             */
            public Builder consumerGroupName(String consumerGroupName) {
                this.consumerGroupName = consumerGroupName;
                return this;
            }

            /**
             * <p>The model group ID, which is the modelGroupId returned by CreateModelGroup.</p>
             * 
             * <strong>example:</strong>
             * <p>mg-d00000000000000000000</p>
             */
            public Builder modelGroupId(String modelGroupId) {
                this.modelGroupId = modelGroupId;
                return this;
            }

            /**
             * <p>The list of accessible model endpoints within the current resource scope.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;modelCardId&quot;:&quot;msc-example01&quot;,&quot;name&quot;:&quot;text-chat&quot;,&quot;modelType&quot;:&quot;Model&quot;,&quot;modelSourceId&quot;:&quot;ms-example01&quot;,&quot;modelSourceName&quot;:&quot;team-model-source&quot;}]</p>
             */
            public Builder models(java.util.List<Models> models) {
                this.models = models;
                return this;
            }

            /**
             * <p>The name of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ModelGroups build() {
                return new ModelGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class ResourcesModels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerGroupName")
        private String consumerGroupName;

        @com.aliyun.core.annotation.NameInMap("modelCardId")
        private String modelCardId;

        @com.aliyun.core.annotation.NameInMap("modelSourceId")
        private String modelSourceId;

        @com.aliyun.core.annotation.NameInMap("modelSourceName")
        private String modelSourceName;

        @com.aliyun.core.annotation.NameInMap("modelType")
        private String modelType;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private ResourcesModels(Builder builder) {
            this.consumerGroupName = builder.consumerGroupName;
            this.modelCardId = builder.modelCardId;
            this.modelSourceId = builder.modelSourceId;
            this.modelSourceName = builder.modelSourceName;
            this.modelType = builder.modelType;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResourcesModels create() {
            return builder().build();
        }

        /**
         * @return consumerGroupName
         */
        public String getConsumerGroupName() {
            return this.consumerGroupName;
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        /**
         * @return modelSourceId
         */
        public String getModelSourceId() {
            return this.modelSourceId;
        }

        /**
         * @return modelSourceName
         */
        public String getModelSourceName() {
            return this.modelSourceName;
        }

        /**
         * @return modelType
         */
        public String getModelType() {
            return this.modelType;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String consumerGroupName; 
            private String modelCardId; 
            private String modelSourceId; 
            private String modelSourceName; 
            private String modelType; 
            private String name; 

            private Builder() {
            } 

            private Builder(ResourcesModels model) {
                this.consumerGroupName = model.consumerGroupName;
                this.modelCardId = model.modelCardId;
                this.modelSourceId = model.modelSourceId;
                this.modelSourceName = model.modelSourceName;
                this.modelType = model.modelType;
                this.name = model.name;
            } 

            /**
             * <p>The name of the consumer group that grants this authorization.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer-group</p>
             */
            public Builder consumerGroupName(String consumerGroupName) {
                this.consumerGroupName = consumerGroupName;
                return this;
            }

            /**
             * <p>The model identifier. A source model card ID is used for a standard model, and a vm- prefix identifier is used for a logical model endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            /**
             * <p>The model source ID, which is the modelSourceId returned by CreateAiModelSource.</p>
             * 
             * <strong>example:</strong>
             * <p>ms-d00000000000000000000</p>
             */
            public Builder modelSourceId(String modelSourceId) {
                this.modelSourceId = modelSourceId;
                return this;
            }

            /**
             * <p>The display name of the model source.</p>
             * 
             * <strong>example:</strong>
             * <p>Model Studio model source</p>
             */
            public Builder modelSourceName(String modelSourceName) {
                this.modelSourceName = modelSourceName;
                return this;
            }

            /**
             * <p>The model type. Valid values: Model and LogicalModel.</p>
             * 
             * <strong>example:</strong>
             * <p>Model</p>
             */
            public Builder modelType(String modelType) {
                this.modelType = modelType;
                return this;
            }

            /**
             * <p>The name of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ResourcesModels build() {
                return new ResourcesModels(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class Resources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("allModels")
        private Boolean allModels;

        @com.aliyun.core.annotation.NameInMap("allTools")
        private Boolean allTools;

        @com.aliyun.core.annotation.NameInMap("consumerGroupName")
        private String consumerGroupName;

        @com.aliyun.core.annotation.NameInMap("entitlementState")
        private EntitlementState entitlementState;

        @com.aliyun.core.annotation.NameInMap("expireTime")
        private String expireTime;

        @com.aliyun.core.annotation.NameInMap("modelGroups")
        private java.util.List<ModelGroups> modelGroups;

        @com.aliyun.core.annotation.NameInMap("models")
        private java.util.List<ResourcesModels> models;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("resourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("resourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("tools")
        private java.util.List<String> tools;

        private Resources(Builder builder) {
            this.allModels = builder.allModels;
            this.allTools = builder.allTools;
            this.consumerGroupName = builder.consumerGroupName;
            this.entitlementState = builder.entitlementState;
            this.expireTime = builder.expireTime;
            this.modelGroups = builder.modelGroups;
            this.models = builder.models;
            this.name = builder.name;
            this.resourceId = builder.resourceId;
            this.resourceType = builder.resourceType;
            this.tools = builder.tools;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resources create() {
            return builder().build();
        }

        /**
         * @return allModels
         */
        public Boolean getAllModels() {
            return this.allModels;
        }

        /**
         * @return allTools
         */
        public Boolean getAllTools() {
            return this.allTools;
        }

        /**
         * @return consumerGroupName
         */
        public String getConsumerGroupName() {
            return this.consumerGroupName;
        }

        /**
         * @return entitlementState
         */
        public EntitlementState getEntitlementState() {
            return this.entitlementState;
        }

        /**
         * @return expireTime
         */
        public String getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return modelGroups
         */
        public java.util.List<ModelGroups> getModelGroups() {
            return this.modelGroups;
        }

        /**
         * @return models
         */
        public java.util.List<ResourcesModels> getModels() {
            return this.models;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        /**
         * @return tools
         */
        public java.util.List<String> getTools() {
            return this.tools;
        }

        public static final class Builder {
            private Boolean allModels; 
            private Boolean allTools; 
            private String consumerGroupName; 
            private EntitlementState entitlementState; 
            private String expireTime; 
            private java.util.List<ModelGroups> modelGroups; 
            private java.util.List<ResourcesModels> models; 
            private String name; 
            private String resourceId; 
            private String resourceType; 
            private java.util.List<String> tools; 

            private Builder() {
            } 

            private Builder(Resources model) {
                this.allModels = model.allModels;
                this.allTools = model.allTools;
                this.consumerGroupName = model.consumerGroupName;
                this.entitlementState = model.entitlementState;
                this.expireTime = model.expireTime;
                this.modelGroups = model.modelGroups;
                this.models = model.models;
                this.name = model.name;
                this.resourceId = model.resourceId;
                this.resourceType = model.resourceType;
                this.tools = model.tools;
            } 

            /**
             * <p>Specifies whether the authorization scope of the resource includes all models.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder allModels(Boolean allModels) {
                this.allModels = allModels;
                return this;
            }

            /**
             * <p>Specifies whether the authorization scope of the MCP resource includes all tools.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder allTools(Boolean allTools) {
                this.allTools = allTools;
                return this;
            }

            /**
             * <p>The name of the consumer group that grants this authorization.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer-group</p>
             */
            public Builder consumerGroupName(String consumerGroupName) {
                this.consumerGroupName = consumerGroupName;
                return this;
            }

            /**
             * <p>The desired and applied states of the model entitlement projection. Omitted when no state row exists.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;desiredRevision&quot;:2,&quot;appliedRevision&quot;:1,&quot;status&quot;:&quot;Pending&quot;}</p>
             */
            public Builder entitlementState(EntitlementState entitlementState) {
                this.entitlementState = entitlementState;
                return this;
            }

            /**
             * <p>Null for long-term authorizations. Formatted as RFC3339 for short-term authorizations that support lossless projection. Omitted when unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-31T23:59:59Z</p>
             */
            public Builder expireTime(String expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The accessible model groups and their model collections.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;modelGroupId&quot;:&quot;mg-example01&quot;,&quot;name&quot;:&quot;chat-models&quot;,&quot;models&quot;:[{&quot;modelCardId&quot;:&quot;msc-example01&quot;,&quot;name&quot;:&quot;text-chat&quot;,&quot;modelType&quot;:&quot;Model&quot;,&quot;modelSourceId&quot;:&quot;ms-example01&quot;,&quot;modelSourceName&quot;:&quot;team-model-source&quot;}]}]</p>
             */
            public Builder modelGroups(java.util.List<ModelGroups> modelGroups) {
                this.modelGroups = modelGroups;
                return this;
            }

            /**
             * <p>The list of accessible model endpoints within the current resource scope.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;modelCardId&quot;:&quot;msc-example01&quot;,&quot;name&quot;:&quot;text-chat&quot;,&quot;modelType&quot;:&quot;Model&quot;,&quot;modelSourceId&quot;:&quot;ms-example01&quot;,&quot;modelSourceName&quot;:&quot;team-model-source&quot;}]</p>
             */
            public Builder models(java.util.List<ResourcesModels> models) {
                this.models = models;
                return this;
            }

            /**
             * <p>The name of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>beta-consumer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The immutable identifier of the authorized resource.</p>
             * 
             * <strong>example:</strong>
             * <p>api-d00000000000000000000</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The resource type. Valid values: ModelApi, MCP, and Agent.</p>
             * 
             * <strong>example:</strong>
             * <p>ModelApi</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The list of MCP tool names that can be called within the resource scope.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;search&quot;]</p>
             */
            public Builder tools(java.util.List<String> tools) {
                this.tools = tools;
                return this;
            }

            public Resources build() {
                return new Resources(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerAccessOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerAccessOverviewResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("complete")
        private Boolean complete;

        @com.aliyun.core.annotation.NameInMap("gateway")
        private Gateway gateway;

        @com.aliyun.core.annotation.NameInMap("identityDescription")
        private String identityDescription;

        @com.aliyun.core.annotation.NameInMap("impacts")
        private java.util.List<Impacts> impacts;

        @com.aliyun.core.annotation.NameInMap("modelRpmLimits")
        private java.util.List<ModelRpmLimits> modelRpmLimits;

        @com.aliyun.core.annotation.NameInMap("modelTpmLimits")
        private java.util.List<ModelTpmLimits> modelTpmLimits;

        @com.aliyun.core.annotation.NameInMap("quotas")
        private java.util.List<Quotas> quotas;

        @com.aliyun.core.annotation.NameInMap("resources")
        private java.util.List<Resources> resources;

        private Data(Builder builder) {
            this.complete = builder.complete;
            this.gateway = builder.gateway;
            this.identityDescription = builder.identityDescription;
            this.impacts = builder.impacts;
            this.modelRpmLimits = builder.modelRpmLimits;
            this.modelTpmLimits = builder.modelTpmLimits;
            this.quotas = builder.quotas;
            this.resources = builder.resources;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return complete
         */
        public Boolean getComplete() {
            return this.complete;
        }

        /**
         * @return gateway
         */
        public Gateway getGateway() {
            return this.gateway;
        }

        /**
         * @return identityDescription
         */
        public String getIdentityDescription() {
            return this.identityDescription;
        }

        /**
         * @return impacts
         */
        public java.util.List<Impacts> getImpacts() {
            return this.impacts;
        }

        /**
         * @return modelRpmLimits
         */
        public java.util.List<ModelRpmLimits> getModelRpmLimits() {
            return this.modelRpmLimits;
        }

        /**
         * @return modelTpmLimits
         */
        public java.util.List<ModelTpmLimits> getModelTpmLimits() {
            return this.modelTpmLimits;
        }

        /**
         * @return quotas
         */
        public java.util.List<Quotas> getQuotas() {
            return this.quotas;
        }

        /**
         * @return resources
         */
        public java.util.List<Resources> getResources() {
            return this.resources;
        }

        public static final class Builder {
            private Boolean complete; 
            private Gateway gateway; 
            private String identityDescription; 
            private java.util.List<Impacts> impacts; 
            private java.util.List<ModelRpmLimits> modelRpmLimits; 
            private java.util.List<ModelTpmLimits> modelTpmLimits; 
            private java.util.List<Quotas> quotas; 
            private java.util.List<Resources> resources; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.complete = model.complete;
                this.gateway = model.gateway;
                this.identityDescription = model.identityDescription;
                this.impacts = model.impacts;
                this.modelRpmLimits = model.modelRpmLimits;
                this.modelTpmLimits = model.modelTpmLimits;
                this.quotas = model.quotas;
                this.resources = model.resources;
            } 

            /**
             * <p>Indicates whether the query result is complete. A successful response returns a complete projection.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder complete(Boolean complete) {
                this.complete = complete;
                return this;
            }

            /**
             * <p>The identifier and name of the gateway in the current context.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;name&quot;:&quot;team-ai-gateway&quot;}</p>
             */
            public Builder gateway(Gateway gateway) {
                this.gateway = gateway;
                return this;
            }

            /**
             * <p>The description text of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>Consumer for business applications</p>
             */
            public Builder identityDescription(String identityDescription) {
                this.identityDescription = identityDescription;
                return this;
            }

            /**
             * <p>The impact of authorization configurations for the consumer in readable gateways within the local region.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;gateway&quot;:{&quot;gatewayId&quot;:&quot;gw-example01&quot;,&quot;name&quot;:&quot;team-ai-gateway&quot;},&quot;resources&quot;:[&quot;team-chat&quot;],&quot;authorizationCounts&quot;:{&quot;modelApis&quot;:1,&quot;mcpServers&quot;:0,&quot;agentApis&quot;:0}}]</p>
             */
            public Builder impacts(java.util.List<Impacts> impacts) {
                this.impacts = impacts;
                return this;
            }

            /**
             * <p>The list of models in the target dedicated instance that have a configured global limit or current consumer limit. Returned when includeModelRpm is set to true. An empty array is returned if no matching models are found.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;consumerRpm&quot;:300,&quot;globalRpm&quot;:1800}]</p>
             */
            public Builder modelRpmLimits(java.util.List<ModelRpmLimits> modelRpmLimits) {
                this.modelRpmLimits = modelRpmLimits;
                return this;
            }

            /**
             * <p>The list of models with configured global or consumer-specific TPM limits in the target dedicated instance. Returned when includeModelTpm is set to true. An empty array is returned if no matching models exist.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;modelId&quot;:&quot;msc-example01&quot;,&quot;consumerTpm&quot;:300,&quot;globalTpm&quot;:1800}]</p>
             */
            public Builder modelTpmLimits(java.util.List<ModelTpmLimits> modelTpmLimits) {
                this.modelTpmLimits = modelTpmLimits;
                return this;
            }

            /**
             * <p>The quota rules and usage for the consumer and its associated consumer groups.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;ruleId&quot;:&quot;rule-example01&quot;,&quot;subjectId&quot;:&quot;cs-example01&quot;,&quot;subjectType&quot;:&quot;consumer&quot;,&quot;subjectName&quot;:&quot;team-app&quot;,&quot;name&quot;:&quot;daily-tokens&quot;,&quot;limit&quot;:100000,&quot;used&quot;:1250,&quot;unit&quot;:&quot;Token&quot;,&quot;periodType&quot;:&quot;day&quot;,&quot;windowAlignment&quot;:&quot;calendar&quot;}]</p>
             */
            public Builder quotas(java.util.List<Quotas> quotas) {
                this.quotas = quotas;
                return this;
            }

            /**
             * <p>The collection of resources for which the consumer is authorized.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;resourceId&quot;:&quot;api-example01&quot;,&quot;name&quot;:&quot;team-chat&quot;,&quot;resourceType&quot;:&quot;ModelApi&quot;,&quot;models&quot;:[{&quot;modelCardId&quot;:&quot;msc-example01&quot;,&quot;name&quot;:&quot;text-chat&quot;,&quot;modelType&quot;:&quot;Model&quot;,&quot;modelSourceId&quot;:&quot;ms-example01&quot;,&quot;modelSourceName&quot;:&quot;team-model-source&quot;}],&quot;modelGroups&quot;:[]}]</p>
             */
            public Builder resources(java.util.List<Resources> resources) {
                this.resources = resources;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
