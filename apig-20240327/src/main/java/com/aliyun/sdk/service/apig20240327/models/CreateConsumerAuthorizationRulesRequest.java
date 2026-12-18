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
 * {@link CreateConsumerAuthorizationRulesRequest} extends {@link RequestModel}
 *
 * <p>CreateConsumerAuthorizationRulesRequest</p>
 */
public class CreateConsumerAuthorizationRulesRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("authorizationRules")
    private java.util.List<AuthorizationRules> authorizationRules;

    private CreateConsumerAuthorizationRulesRequest(Builder builder) {
        super(builder);
        this.authorizationRules = builder.authorizationRules;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateConsumerAuthorizationRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authorizationRules
     */
    public java.util.List<AuthorizationRules> getAuthorizationRules() {
        return this.authorizationRules;
    }

    public static final class Builder extends Request.Builder<CreateConsumerAuthorizationRulesRequest, Builder> {
        private java.util.List<AuthorizationRules> authorizationRules; 

        private Builder() {
            super();
        } 

        private Builder(CreateConsumerAuthorizationRulesRequest request) {
            super(request);
            this.authorizationRules = request.authorizationRules;
        } 

        /**
         * <p>The consumer authorization rules.</p>
         */
        public Builder authorizationRules(java.util.List<AuthorizationRules> authorizationRules) {
            this.putBodyParameter("authorizationRules", authorizationRules);
            this.authorizationRules = authorizationRules;
            return this;
        }

        @Override
        public CreateConsumerAuthorizationRulesRequest build() {
            return new CreateConsumerAuthorizationRulesRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateConsumerAuthorizationRulesRequest} extends {@link TeaModel}
     *
     * <p>CreateConsumerAuthorizationRulesRequest</p>
     */
    public static class ResourceIdentifier extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("environmentId")
        @Deprecated
        private String environmentId;

        @com.aliyun.core.annotation.NameInMap("gatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("parentResourceId")
        private String parentResourceId;

        @com.aliyun.core.annotation.NameInMap("resourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("resources")
        private java.util.List<String> resources;

        private ResourceIdentifier(Builder builder) {
            this.environmentId = builder.environmentId;
            this.gatewayId = builder.gatewayId;
            this.parentResourceId = builder.parentResourceId;
            this.resourceId = builder.resourceId;
            this.resources = builder.resources;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResourceIdentifier create() {
            return builder().build();
        }

        /**
         * @return environmentId
         */
        public String getEnvironmentId() {
            return this.environmentId;
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return parentResourceId
         */
        public String getParentResourceId() {
            return this.parentResourceId;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resources
         */
        public java.util.List<String> getResources() {
            return this.resources;
        }

        public static final class Builder {
            private String environmentId; 
            private String gatewayId; 
            private String parentResourceId; 
            private String resourceId; 
            private java.util.List<String> resources; 

            private Builder() {
            } 

            private Builder(ResourceIdentifier model) {
                this.environmentId = model.environmentId;
                this.gatewayId = model.gatewayId;
                this.parentResourceId = model.parentResourceId;
                this.resourceId = model.resourceId;
                this.resources = model.resources;
            } 

            /**
             * <p>The ID of the environment to which the target resource belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>env-d00000000000000000000</p>
             */
            public Builder environmentId(String environmentId) {
                this.environmentId = environmentId;
                return this;
            }

            /**
             * <p>The ID of the gateway. If this field is provided, the server verifies the ownership and resolves the unique active default environment of the gateway. If this field and environmentId are provided at the same time, both must belong to the same gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-example01</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>The ID of the parent resource of the target resource. For example, if resourceType is set to HttpApiRoute, this parameter specifies the ID of the HTTP API to which the route belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>api-example01</p>
             */
            public Builder parentResourceId(String parentResourceId) {
                this.parentResourceId = parentResourceId;
                return this;
            }

            /**
             * <p>The ID of the target resource to be authorized. The required ID type is determined by resourceType, and the prefix must match.</p>
             * 
             * <strong>example:</strong>
             * <p>ha-cn-li942gy8p03</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The list of resource information attached to the resource identifier.</p>
             */
            public Builder resources(java.util.List<String> resources) {
                this.resources = resources;
                return this;
            }

            public ResourceIdentifier build() {
                return new ResourceIdentifier(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateConsumerAuthorizationRulesRequest} extends {@link TeaModel}
     *
     * <p>CreateConsumerAuthorizationRulesRequest</p>
     */
    public static class AuthorizationRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumerGroupId")
        private String consumerGroupId;

        @com.aliyun.core.annotation.NameInMap("consumerId")
        private String consumerId;

        @com.aliyun.core.annotation.NameInMap("expireMode")
        private String expireMode;

        @com.aliyun.core.annotation.NameInMap("expireTimestamp")
        private Long expireTimestamp;

        @com.aliyun.core.annotation.NameInMap("principalType")
        private String principalType;

        @com.aliyun.core.annotation.NameInMap("resourceIdentifier")
        private ResourceIdentifier resourceIdentifier;

        @com.aliyun.core.annotation.NameInMap("resourceType")
        private String resourceType;

        private AuthorizationRules(Builder builder) {
            this.consumerGroupId = builder.consumerGroupId;
            this.consumerId = builder.consumerId;
            this.expireMode = builder.expireMode;
            this.expireTimestamp = builder.expireTimestamp;
            this.principalType = builder.principalType;
            this.resourceIdentifier = builder.resourceIdentifier;
            this.resourceType = builder.resourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AuthorizationRules create() {
            return builder().build();
        }

        /**
         * @return consumerGroupId
         */
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        /**
         * @return consumerId
         */
        public String getConsumerId() {
            return this.consumerId;
        }

        /**
         * @return expireMode
         */
        public String getExpireMode() {
            return this.expireMode;
        }

        /**
         * @return expireTimestamp
         */
        public Long getExpireTimestamp() {
            return this.expireTimestamp;
        }

        /**
         * @return principalType
         */
        public String getPrincipalType() {
            return this.principalType;
        }

        /**
         * @return resourceIdentifier
         */
        public ResourceIdentifier getResourceIdentifier() {
            return this.resourceIdentifier;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        public static final class Builder {
            private String consumerGroupId; 
            private String consumerId; 
            private String expireMode; 
            private Long expireTimestamp; 
            private String principalType; 
            private ResourceIdentifier resourceIdentifier; 
            private String resourceType; 

            private Builder() {
            } 

            private Builder(AuthorizationRules model) {
                this.consumerGroupId = model.consumerGroupId;
                this.consumerId = model.consumerId;
                this.expireMode = model.expireMode;
                this.expireTimestamp = model.expireTimestamp;
                this.principalType = model.principalType;
                this.resourceIdentifier = model.resourceIdentifier;
                this.resourceType = model.resourceType;
            } 

            /**
             * <p>The ID of the consumer group. The ID must have the csg- prefix. This parameter is required when principalType is set to ConsumerGroup.</p>
             * 
             * <strong>example:</strong>
             * <p>csg-8c13d2b4f8a1</p>
             */
            public Builder consumerGroupId(String consumerGroupId) {
                this.consumerGroupId = consumerGroupId;
                return this;
            }

            /**
             * <p>The ID of the authorized consumer. The ID must have the cs- prefix. Specify either this parameter or consumerGroupId.</p>
             * 
             * <strong>example:</strong>
             * <p>cs-example01</p>
             */
            public Builder consumerId(String consumerId) {
                this.consumerId = consumerId;
                return this;
            }

            /**
             * <p>The expiration mode. Currently, only LongTerm is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>LongTerm</p>
             */
            public Builder expireMode(String expireMode) {
                this.expireMode = expireMode;
                return this;
            }

            /**
             * <p>The expiration timestamp. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1741162221</p>
             */
            public Builder expireTimestamp(Long expireTimestamp) {
                this.expireTimestamp = expireTimestamp;
                return this;
            }

            /**
             * <p>The type of the authorization principal. Valid values: Consumer and ConsumerGroup. If this parameter is left empty, the default value Consumer is used for compatibility.</p>
             * 
             * <strong>example:</strong>
             * <p>ConsumerGroup</p>
             */
            public Builder principalType(String principalType) {
                this.principalType = principalType;
                return this;
            }

            /**
             * <p>The resource identifier, which is provided to non-standard code sources as a unique identifier for space reuse.</p>
             */
            public Builder resourceIdentifier(ResourceIdentifier resourceIdentifier) {
                this.resourceIdentifier = resourceIdentifier;
                return this;
            }

            /**
             * <p>The type of the target resource to be authorized. This parameter determines the ID type of resourceId in resourceIdentifier.</p>
             * 
             * <strong>example:</strong>
             * <p>HttpApiRoute</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            public AuthorizationRules build() {
                return new AuthorizationRules(this);
            } 

        } 

    }
}
