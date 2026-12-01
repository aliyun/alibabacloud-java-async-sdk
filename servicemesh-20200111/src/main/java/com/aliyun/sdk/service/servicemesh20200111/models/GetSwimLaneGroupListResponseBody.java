// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.servicemesh20200111.models;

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
 * {@link GetSwimLaneGroupListResponseBody} extends {@link TeaModel}
 *
 * <p>GetSwimLaneGroupListResponseBody</p>
 */
public class GetSwimLaneGroupListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SwimLaneGroupList")
    private java.util.List<SwimLaneGroupList> swimLaneGroupList;

    private GetSwimLaneGroupListResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.swimLaneGroupList = builder.swimLaneGroupList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSwimLaneGroupListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return swimLaneGroupList
     */
    public java.util.List<SwimLaneGroupList> getSwimLaneGroupList() {
        return this.swimLaneGroupList;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<SwimLaneGroupList> swimLaneGroupList; 

        private Builder() {
        } 

        private Builder(GetSwimLaneGroupListResponseBody model) {
            this.requestId = model.requestId;
            this.swimLaneGroupList = model.swimLaneGroupList;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>yyyy</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>A list of traffic lane groups.</p>
         */
        public Builder swimLaneGroupList(java.util.List<SwimLaneGroupList> swimLaneGroupList) {
            this.swimLaneGroupList = swimLaneGroupList;
            return this;
        }

        public GetSwimLaneGroupListResponseBody build() {
            return new GetSwimLaneGroupListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSwimLaneGroupListResponseBody} extends {@link TeaModel}
     *
     * <p>GetSwimLaneGroupListResponseBody</p>
     */
    public static class SwimLaneGroupList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FallbackTarget")
        private String fallbackTarget;

        @com.aliyun.core.annotation.NameInMap("GroupName")
        private String groupName;

        @com.aliyun.core.annotation.NameInMap("IngressGatewayName")
        private String ingressGatewayName;

        @com.aliyun.core.annotation.NameInMap("IngressRoutingStrategy")
        private String ingressRoutingStrategy;

        @com.aliyun.core.annotation.NameInMap("IngressType")
        private String ingressType;

        @com.aliyun.core.annotation.NameInMap("IsPermissive")
        private Boolean isPermissive;

        @com.aliyun.core.annotation.NameInMap("RouteHeader")
        private String routeHeader;

        @com.aliyun.core.annotation.NameInMap("ServiceLevelFallbackTarget")
        private String serviceLevelFallbackTarget;

        @com.aliyun.core.annotation.NameInMap("ServiceList")
        private String serviceList;

        @com.aliyun.core.annotation.NameInMap("SwimLaneLabels")
        private String swimLaneLabels;

        @com.aliyun.core.annotation.NameInMap("TraceHeader")
        private String traceHeader;

        @com.aliyun.core.annotation.NameInMap("WeightedIngressRule")
        private String weightedIngressRule;

        private SwimLaneGroupList(Builder builder) {
            this.fallbackTarget = builder.fallbackTarget;
            this.groupName = builder.groupName;
            this.ingressGatewayName = builder.ingressGatewayName;
            this.ingressRoutingStrategy = builder.ingressRoutingStrategy;
            this.ingressType = builder.ingressType;
            this.isPermissive = builder.isPermissive;
            this.routeHeader = builder.routeHeader;
            this.serviceLevelFallbackTarget = builder.serviceLevelFallbackTarget;
            this.serviceList = builder.serviceList;
            this.swimLaneLabels = builder.swimLaneLabels;
            this.traceHeader = builder.traceHeader;
            this.weightedIngressRule = builder.weightedIngressRule;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SwimLaneGroupList create() {
            return builder().build();
        }

        /**
         * @return fallbackTarget
         */
        public String getFallbackTarget() {
            return this.fallbackTarget;
        }

        /**
         * @return groupName
         */
        public String getGroupName() {
            return this.groupName;
        }

        /**
         * @return ingressGatewayName
         */
        public String getIngressGatewayName() {
            return this.ingressGatewayName;
        }

        /**
         * @return ingressRoutingStrategy
         */
        public String getIngressRoutingStrategy() {
            return this.ingressRoutingStrategy;
        }

        /**
         * @return ingressType
         */
        public String getIngressType() {
            return this.ingressType;
        }

        /**
         * @return isPermissive
         */
        public Boolean getIsPermissive() {
            return this.isPermissive;
        }

        /**
         * @return routeHeader
         */
        public String getRouteHeader() {
            return this.routeHeader;
        }

        /**
         * @return serviceLevelFallbackTarget
         */
        public String getServiceLevelFallbackTarget() {
            return this.serviceLevelFallbackTarget;
        }

        /**
         * @return serviceList
         */
        public String getServiceList() {
            return this.serviceList;
        }

        /**
         * @return swimLaneLabels
         */
        public String getSwimLaneLabels() {
            return this.swimLaneLabels;
        }

        /**
         * @return traceHeader
         */
        public String getTraceHeader() {
            return this.traceHeader;
        }

        /**
         * @return weightedIngressRule
         */
        public String getWeightedIngressRule() {
            return this.weightedIngressRule;
        }

        public static final class Builder {
            private String fallbackTarget; 
            private String groupName; 
            private String ingressGatewayName; 
            private String ingressRoutingStrategy; 
            private String ingressType; 
            private Boolean isPermissive; 
            private String routeHeader; 
            private String serviceLevelFallbackTarget; 
            private String serviceList; 
            private String swimLaneLabels; 
            private String traceHeader; 
            private String weightedIngressRule; 

            private Builder() {
            } 

            private Builder(SwimLaneGroupList model) {
                this.fallbackTarget = model.fallbackTarget;
                this.groupName = model.groupName;
                this.ingressGatewayName = model.ingressGatewayName;
                this.ingressRoutingStrategy = model.ingressRoutingStrategy;
                this.ingressType = model.ingressType;
                this.isPermissive = model.isPermissive;
                this.routeHeader = model.routeHeader;
                this.serviceLevelFallbackTarget = model.serviceLevelFallbackTarget;
                this.serviceList = model.serviceList;
                this.swimLaneLabels = model.swimLaneLabels;
                this.traceHeader = model.traceHeader;
                this.weightedIngressRule = model.weightedIngressRule;
            } 

            /**
             * <p>The name of the baseline traffic lane for the traffic lane group. This parameter applies only if the group is in loose mode (<code>IsPermissive</code> is <code>true</code>).</p>
             * 
             * <strong>example:</strong>
             * <p>s1</p>
             */
            public Builder fallbackTarget(String fallbackTarget) {
                this.fallbackTarget = fallbackTarget;
                return this;
            }

            /**
             * <p>The name of the traffic lane group.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder groupName(String groupName) {
                this.groupName = groupName;
                return this;
            }

            /**
             * <p>The name of the ASM gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>ingressgateway</p>
             */
            public Builder ingressGatewayName(String ingressGatewayName) {
                this.ingressGatewayName = ingressGatewayName;
                return this;
            }

            /**
             * <p>The policy for shifting traffic to different traffic lanes within the traffic lane group. Valid values:</p>
             * <ul>
             * <li><p><code>weighted</code>: A policy that distributes traffic based on weights. A single rule matches requests, and the policy then distributes matched requests to different traffic lanes based on specified proportions.</p>
             * </li>
             * <li><p><code>rule-based</code>: A policy that routes traffic based on specific rules. Each traffic lane has a unique matching rule, and a request is routed to a lane only if it matches that lane&quot;s rule.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>weighted</p>
             */
            public Builder ingressRoutingStrategy(String ingressRoutingStrategy) {
                this.ingressRoutingStrategy = ingressRoutingStrategy;
                return this;
            }

            /**
             * <p>The type of ingress gateway. Only ASM gateways support traffic shifting. The value must be <code>ASM</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>ASM</p>
             */
            public Builder ingressType(String ingressType) {
                this.ingressType = ingressType;
                return this;
            }

            /**
             * <p>Specifies whether the traffic lane group is in loose mode.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isPermissive(Boolean isPermissive) {
                this.isPermissive = isPermissive;
                return this;
            }

            /**
             * <p>The request header for traffic shifting when the traffic lane group is in loose mode.</p>
             * 
             * <strong>example:</strong>
             * <p>x-asm-prefer-tag</p>
             */
            public Builder routeHeader(String routeHeader) {
                this.routeHeader = routeHeader;
                return this;
            }

            /**
             * <p>Specifies a fallback version for each service. This setting overrides the group-level fallback policy.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;bbbbbbb/ccccccc&quot;:&quot;v9&quot;,&quot;bbbbbbb/ddddddddddd&quot;:&quot;v9&quot;,&quot;bbbbbbb/eeeeeee&quot;:&quot;v9&quot;,&quot;bbbbbbb/fffffff&quot;:&quot;v9&quot;}</p>
             */
            public Builder serviceLevelFallbackTarget(String serviceLevelFallbackTarget) {
                this.serviceLevelFallbackTarget = serviceLevelFallbackTarget;
                return this;
            }

            /**
             * <p>A serialized JSON string that lists the services associated with the traffic lane group.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;sh01/c089443ea9e50403fa4f0a6237d11e0a9/default/mocka&quot;,&quot;sh01/c089443ea9e50403fa4f0a6237d11e0a9/default/mockb&quot;,&quot;sh01/c089443ea9e50403fa4f0a6237d11e0a9/default/mockc&quot;]</p>
             */
            public Builder serviceList(String serviceList) {
                this.serviceList = serviceList;
                return this;
            }

            /**
             * <p>A serialized JSON string. Each key represents a label key that is common to all services in the traffic lane group. The corresponding value is an array of all possible values for that label key.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;ASM_TRAFFIC_TAG&quot;:[&quot;v2&quot;,&quot;v3&quot;,&quot;v1&quot;],&quot;version&quot;:[&quot;v3&quot;,&quot;v1&quot;,&quot;v2&quot;]}</p>
             */
            public Builder swimLaneLabels(String swimLaneLabels) {
                this.swimLaneLabels = swimLaneLabels;
                return this;
            }

            /**
             * <p>The request header for trace pass-through in a traffic lane group that is in loose mode.</p>
             * 
             * <strong>example:</strong>
             * <p>my-request-id</p>
             */
            public Builder traceHeader(String traceHeader) {
                this.traceHeader = traceHeader;
                return this;
            }

            /**
             * <p>The traffic shifting rule for the entire traffic lane group. This parameter applies only when the traffic shifting policy is <code>weighted</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Domains&quot;:[&quot;*&quot;],&quot;MatchRequests&quot;:[{&quot;URI&quot;:{&quot;MatchingMode&quot;:&quot;exact&quot;,&quot;MatchingContent&quot;:&quot;/mock&quot;},&quot;Headers&quot;:[{&quot;Name&quot;:&quot;test&quot;,&quot;MatchingMode&quot;:&quot;exact&quot;,&quot;MatchingContent&quot;:&quot;yes&quot;}]}]}</p>
             */
            public Builder weightedIngressRule(String weightedIngressRule) {
                this.weightedIngressRule = weightedIngressRule;
                return this;
            }

            public SwimLaneGroupList build() {
                return new SwimLaneGroupList(this);
            } 

        } 

    }
}
