// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link NodeGroupConfig} extends {@link TeaModel}
 *
 * <p>NodeGroupConfig</p>
 */
public class NodeGroupConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AdditionalSecurityGroupIds")
    private java.util.List<String> additionalSecurityGroupIds;

    @com.aliyun.core.annotation.NameInMap("AutoScalingPolicy")
    private AutoScalingPolicy autoScalingPolicy;

    @com.aliyun.core.annotation.NameInMap("CompensateWithOnDemand")
    private Boolean compensateWithOnDemand;

    @com.aliyun.core.annotation.NameInMap("ComponentTags")
    private java.util.List<String> componentTags;

    @com.aliyun.core.annotation.NameInMap("CostOptimizedConfig")
    private CostOptimizedConfig costOptimizedConfig;

    @com.aliyun.core.annotation.NameInMap("DataDisks")
    private java.util.List<DataDisk> dataDisks;

    @com.aliyun.core.annotation.NameInMap("DeploymentSetStrategy")
    private String deploymentSetStrategy;

    @com.aliyun.core.annotation.NameInMap("GracefulShutdown")
    private Boolean gracefulShutdown;

    @com.aliyun.core.annotation.NameInMap("InstanceTypes")
    private java.util.List<String> instanceTypes;

    @com.aliyun.core.annotation.NameInMap("NodeCount")
    private Integer nodeCount;

    @com.aliyun.core.annotation.NameInMap("NodeGroupName")
    private String nodeGroupName;

    @com.aliyun.core.annotation.NameInMap("NodeGroupType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String nodeGroupType;

    @com.aliyun.core.annotation.NameInMap("NodeResizeStrategy")
    private String nodeResizeStrategy;

    @com.aliyun.core.annotation.NameInMap("PaymentType")
    private String paymentType;

    @com.aliyun.core.annotation.NameInMap("PrivatePoolOptions")
    private PrivatePoolOptions privatePoolOptions;

    @com.aliyun.core.annotation.NameInMap("SpotBidPrices")
    private java.util.List<SpotBidPrice> spotBidPrices;

    @com.aliyun.core.annotation.NameInMap("SpotInstanceRemedy")
    private Boolean spotInstanceRemedy;

    @com.aliyun.core.annotation.NameInMap("SpotStrategy")
    private String spotStrategy;

    @com.aliyun.core.annotation.NameInMap("SubscriptionConfig")
    private SubscriptionConfig subscriptionConfig;

    @com.aliyun.core.annotation.NameInMap("SystemDisk")
    private SystemDisk systemDisk;

    @com.aliyun.core.annotation.NameInMap("VSwitchIds")
    private java.util.List<String> vSwitchIds;

    @com.aliyun.core.annotation.NameInMap("WithPublicIp")
    private Boolean withPublicIp;

    private NodeGroupConfig(Builder builder) {
        this.additionalSecurityGroupIds = builder.additionalSecurityGroupIds;
        this.autoScalingPolicy = builder.autoScalingPolicy;
        this.compensateWithOnDemand = builder.compensateWithOnDemand;
        this.componentTags = builder.componentTags;
        this.costOptimizedConfig = builder.costOptimizedConfig;
        this.dataDisks = builder.dataDisks;
        this.deploymentSetStrategy = builder.deploymentSetStrategy;
        this.gracefulShutdown = builder.gracefulShutdown;
        this.instanceTypes = builder.instanceTypes;
        this.nodeCount = builder.nodeCount;
        this.nodeGroupName = builder.nodeGroupName;
        this.nodeGroupType = builder.nodeGroupType;
        this.nodeResizeStrategy = builder.nodeResizeStrategy;
        this.paymentType = builder.paymentType;
        this.privatePoolOptions = builder.privatePoolOptions;
        this.spotBidPrices = builder.spotBidPrices;
        this.spotInstanceRemedy = builder.spotInstanceRemedy;
        this.spotStrategy = builder.spotStrategy;
        this.subscriptionConfig = builder.subscriptionConfig;
        this.systemDisk = builder.systemDisk;
        this.vSwitchIds = builder.vSwitchIds;
        this.withPublicIp = builder.withPublicIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static NodeGroupConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return additionalSecurityGroupIds
     */
    public java.util.List<String> getAdditionalSecurityGroupIds() {
        return this.additionalSecurityGroupIds;
    }

    /**
     * @return autoScalingPolicy
     */
    public AutoScalingPolicy getAutoScalingPolicy() {
        return this.autoScalingPolicy;
    }

    /**
     * @return compensateWithOnDemand
     */
    public Boolean getCompensateWithOnDemand() {
        return this.compensateWithOnDemand;
    }

    /**
     * @return componentTags
     */
    public java.util.List<String> getComponentTags() {
        return this.componentTags;
    }

    /**
     * @return costOptimizedConfig
     */
    public CostOptimizedConfig getCostOptimizedConfig() {
        return this.costOptimizedConfig;
    }

    /**
     * @return dataDisks
     */
    public java.util.List<DataDisk> getDataDisks() {
        return this.dataDisks;
    }

    /**
     * @return deploymentSetStrategy
     */
    public String getDeploymentSetStrategy() {
        return this.deploymentSetStrategy;
    }

    /**
     * @return gracefulShutdown
     */
    public Boolean getGracefulShutdown() {
        return this.gracefulShutdown;
    }

    /**
     * @return instanceTypes
     */
    public java.util.List<String> getInstanceTypes() {
        return this.instanceTypes;
    }

    /**
     * @return nodeCount
     */
    public Integer getNodeCount() {
        return this.nodeCount;
    }

    /**
     * @return nodeGroupName
     */
    public String getNodeGroupName() {
        return this.nodeGroupName;
    }

    /**
     * @return nodeGroupType
     */
    public String getNodeGroupType() {
        return this.nodeGroupType;
    }

    /**
     * @return nodeResizeStrategy
     */
    public String getNodeResizeStrategy() {
        return this.nodeResizeStrategy;
    }

    /**
     * @return paymentType
     */
    public String getPaymentType() {
        return this.paymentType;
    }

    /**
     * @return privatePoolOptions
     */
    public PrivatePoolOptions getPrivatePoolOptions() {
        return this.privatePoolOptions;
    }

    /**
     * @return spotBidPrices
     */
    public java.util.List<SpotBidPrice> getSpotBidPrices() {
        return this.spotBidPrices;
    }

    /**
     * @return spotInstanceRemedy
     */
    public Boolean getSpotInstanceRemedy() {
        return this.spotInstanceRemedy;
    }

    /**
     * @return spotStrategy
     */
    public String getSpotStrategy() {
        return this.spotStrategy;
    }

    /**
     * @return subscriptionConfig
     */
    public SubscriptionConfig getSubscriptionConfig() {
        return this.subscriptionConfig;
    }

    /**
     * @return systemDisk
     */
    public SystemDisk getSystemDisk() {
        return this.systemDisk;
    }

    /**
     * @return vSwitchIds
     */
    public java.util.List<String> getVSwitchIds() {
        return this.vSwitchIds;
    }

    /**
     * @return withPublicIp
     */
    public Boolean getWithPublicIp() {
        return this.withPublicIp;
    }

    public static final class Builder {
        private java.util.List<String> additionalSecurityGroupIds; 
        private AutoScalingPolicy autoScalingPolicy; 
        private Boolean compensateWithOnDemand; 
        private java.util.List<String> componentTags; 
        private CostOptimizedConfig costOptimizedConfig; 
        private java.util.List<DataDisk> dataDisks; 
        private String deploymentSetStrategy; 
        private Boolean gracefulShutdown; 
        private java.util.List<String> instanceTypes; 
        private Integer nodeCount; 
        private String nodeGroupName; 
        private String nodeGroupType; 
        private String nodeResizeStrategy; 
        private String paymentType; 
        private PrivatePoolOptions privatePoolOptions; 
        private java.util.List<SpotBidPrice> spotBidPrices; 
        private Boolean spotInstanceRemedy; 
        private String spotStrategy; 
        private SubscriptionConfig subscriptionConfig; 
        private SystemDisk systemDisk; 
        private java.util.List<String> vSwitchIds; 
        private Boolean withPublicIp; 

        private Builder() {
        } 

        private Builder(NodeGroupConfig model) {
            this.additionalSecurityGroupIds = model.additionalSecurityGroupIds;
            this.autoScalingPolicy = model.autoScalingPolicy;
            this.compensateWithOnDemand = model.compensateWithOnDemand;
            this.componentTags = model.componentTags;
            this.costOptimizedConfig = model.costOptimizedConfig;
            this.dataDisks = model.dataDisks;
            this.deploymentSetStrategy = model.deploymentSetStrategy;
            this.gracefulShutdown = model.gracefulShutdown;
            this.instanceTypes = model.instanceTypes;
            this.nodeCount = model.nodeCount;
            this.nodeGroupName = model.nodeGroupName;
            this.nodeGroupType = model.nodeGroupType;
            this.nodeResizeStrategy = model.nodeResizeStrategy;
            this.paymentType = model.paymentType;
            this.privatePoolOptions = model.privatePoolOptions;
            this.spotBidPrices = model.spotBidPrices;
            this.spotInstanceRemedy = model.spotInstanceRemedy;
            this.spotStrategy = model.spotStrategy;
            this.subscriptionConfig = model.subscriptionConfig;
            this.systemDisk = model.systemDisk;
            this.vSwitchIds = model.vSwitchIds;
            this.withPublicIp = model.withPublicIp;
        } 

        /**
         * <p>The additional security groups. These security groups are configured specifically for the node group in addition to the security groups configured for the cluster. Valid values of N: 0 to 2.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sg-hp3abbae8lb6lmb1****&quot;]</p>
         */
        public Builder additionalSecurityGroupIds(java.util.List<String> additionalSecurityGroupIds) {
            this.additionalSecurityGroupIds = additionalSecurityGroupIds;
            return this;
        }

        /**
         * <p>The elastic scaling rules.</p>
         */
        public Builder autoScalingPolicy(AutoScalingPolicy autoScalingPolicy) {
            this.autoScalingPolicy = autoScalingPolicy;
            return this;
        }

        /**
         * <p>Specifies whether to allow automatic creation of pay-as-you-go instances to meet the demand when nodeResizeStrategy is set to COST_OPTIMIZED and sufficient spot instances cannot be created due to price, inventory, or other reasons.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder compensateWithOnDemand(Boolean compensateWithOnDemand) {
            this.compensateWithOnDemand = compensateWithOnDemand;
            return this;
        }

        /**
         * <p>The custom components.</p>
         */
        public Builder componentTags(java.util.List<String> componentTags) {
            this.componentTags = componentTags;
            return this;
        }

        /**
         * <p>The cost optimization mode configuration.</p>
         */
        public Builder costOptimizedConfig(CostOptimizedConfig costOptimizedConfig) {
            this.costOptimizedConfig = costOptimizedConfig;
            return this;
        }

        /**
         * <p>The data cloud disks. Currently, only one disk type is supported for data cloud disks. Valid values of N: 1.</p>
         */
        public Builder dataDisks(java.util.List<DataDisk> dataDisks) {
            this.dataDisks = dataDisks;
            return this;
        }

        /**
         * <p>The deployment set strategy. Valid values:</p>
         * <ul>
         * <li>NONE: does not use a deployment set.</li>
         * <li>CLUSTER: uses a cluster-level deployment set.</li>
         * <li>NODE_GROUP: uses a node group-level deployment set.</li>
         * </ul>
         * <p>Default value: NONE.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        public Builder deploymentSetStrategy(String deploymentSetStrategy) {
            this.deploymentSetStrategy = deploymentSetStrategy;
            return this;
        }

        /**
         * <p>Specifies whether to enable graceful shutdown for the components deployed on the node group. Valid values:</p>
         * <ul>
         * <li>true: enables graceful shutdown.</li>
         * <li>false: disables graceful shutdown.</li>
         * </ul>
         * <p>Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder gracefulShutdown(Boolean gracefulShutdown) {
            this.gracefulShutdown = gracefulShutdown;
            return this;
        }

        /**
         * <p>The node instance types. Valid values of N: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ecs.g6.xlarge&quot;]</p>
         */
        public Builder instanceTypes(java.util.List<String> instanceTypes) {
            this.instanceTypes = instanceTypes;
            return this;
        }

        /**
         * <p>The number of nodes. Valid values: 1 to 1000.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder nodeCount(Integer nodeCount) {
            this.nodeCount = nodeCount;
            return this;
        }

        /**
         * <p>The node group name. The name can be up to 128 characters in length and must be unique within the cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>core-1</p>
         */
        public Builder nodeGroupName(String nodeGroupName) {
            this.nodeGroupName = nodeGroupName;
            return this;
        }

        /**
         * <p>The node group type. Valid values:</p>
         * <ul>
         * <li>MASTER: management node group.</li>
         * <li>CORE: storage node group.</li>
         * <li>TASK: compute node group.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CORE</p>
         */
        public Builder nodeGroupType(String nodeGroupType) {
            this.nodeGroupType = nodeGroupType;
            return this;
        }

        /**
         * <p>The node scale-out strategy. Valid values:</p>
         * <ul>
         * <li>COST_OPTIMIZED: cost optimization strategy.</li>
         * <li>PRIORITY: priority strategy.</li>
         * </ul>
         * <p>Default value: PRIORITY.</p>
         * 
         * <strong>example:</strong>
         * <p>PRIORITY</p>
         */
        public Builder nodeResizeStrategy(String nodeResizeStrategy) {
            this.nodeResizeStrategy = nodeResizeStrategy;
            return this;
        }

        /**
         * <p>The billing method of the node group. If you do not specify this parameter, the default value is the same as the billing method of the cluster. Valid values:</p>
         * <ul>
         * <li>PayAsYouGo: pay-as-you-go.</li>
         * <li>Subscription: subscription.</li>
         * </ul>
         * <p>Default value: PayAsYouGo.</p>
         * 
         * <strong>example:</strong>
         * <p>PayAsYouGo</p>
         */
        public Builder paymentType(String paymentType) {
            this.paymentType = paymentType;
            return this;
        }

        /**
         * <p>The resource pool strategy used when creating instances. This parameter takes effect only when creating pay-as-you-go instances.</p>
         */
        public Builder privatePoolOptions(PrivatePoolOptions privatePoolOptions) {
            this.privatePoolOptions = privatePoolOptions;
            return this;
        }

        /**
         * <p>The bid prices for spot instances. This parameter takes effect only when SpotStrategy is set to SpotWithPriceLimit. Valid values of N: 0 to 100.</p>
         */
        public Builder spotBidPrices(java.util.List<SpotBidPrice> spotBidPrices) {
            this.spotBidPrices = spotBidPrices;
            return this;
        }

        /**
         * <p>Specifies whether to enable spot instance replenishment. After this feature is enabled, when a system message indicating that a spot instance will be reclaimed is received, the scaling group attempts to create a new instance to replace the spot instance to be reclaimed. Valid values:</p>
         * <ul>
         * <li>true: enables spot instance replenishment.</li>
         * <li>false: disables spot instance replenishment.</li>
         * </ul>
         * <p>Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder spotInstanceRemedy(Boolean spotInstanceRemedy) {
            this.spotInstanceRemedy = spotInstanceRemedy;
            return this;
        }

        /**
         * <p>The spot instance strategy. Valid values:</p>
         * <ul>
         * <li>NoSpot: regular pay-as-you-go instance.</li>
         * <li>SpotWithPriceLimit: spot instance with a maximum bid price.</li>
         * <li>SpotAsPriceGo: spot instance with an automatic bid price up to the pay-as-you-go price.</li>
         * </ul>
         * <p>Default value: NoSpot.</p>
         * 
         * <strong>example:</strong>
         * <p>NoSpot</p>
         */
        public Builder spotStrategy(String spotStrategy) {
            this.spotStrategy = spotStrategy;
            return this;
        }

        /**
         * <p>The subscription configuration of the node group. If you do not specify this parameter, the default value is the same as the subscription configuration of the cluster.</p>
         */
        public Builder subscriptionConfig(SubscriptionConfig subscriptionConfig) {
            this.subscriptionConfig = subscriptionConfig;
            return this;
        }

        /**
         * <p>The system cloud disk.</p>
         */
        public Builder systemDisk(SystemDisk systemDisk) {
            this.systemDisk = systemDisk;
            return this;
        }

        /**
         * <p>The vSwitch IDs. Valid values of N: 1 to 20.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;vsw-hp35g7ya5ymw68mmg****&quot;]</p>
         */
        public Builder vSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }

        /**
         * <p>Specifies whether to assign public IP addresses. Valid values:</p>
         * <ul>
         * <li>true: assigns public IP addresses.</li>
         * <li>false: does not assign public IP addresses.</li>
         * </ul>
         * <p>Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder withPublicIp(Boolean withPublicIp) {
            this.withPublicIp = withPublicIp;
            return this;
        }

        public NodeGroupConfig build() {
            return new NodeGroupConfig(this);
        } 

    } 

}
