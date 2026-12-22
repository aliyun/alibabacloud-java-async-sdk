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
 * {@link NodeGroup} extends {@link TeaModel}
 *
 * <p>NodeGroup</p>
 */
public class NodeGroup extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AdditionalSecurityGroupIds")
    private java.util.List<String> additionalSecurityGroupIds;

    @com.aliyun.core.annotation.NameInMap("CompensateWithOnDemand")
    private Boolean compensateWithOnDemand;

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

    @com.aliyun.core.annotation.NameInMap("NodeGroupId")
    private String nodeGroupId;

    @com.aliyun.core.annotation.NameInMap("NodeGroupName")
    private String nodeGroupName;

    @com.aliyun.core.annotation.NameInMap("NodeGroupState")
    private String nodeGroupState;

    @com.aliyun.core.annotation.NameInMap("NodeGroupType")
    private String nodeGroupType;

    @com.aliyun.core.annotation.NameInMap("NodeResizeStrategy")
    private String nodeResizeStrategy;

    @com.aliyun.core.annotation.NameInMap("PaymentType")
    private String paymentType;

    @com.aliyun.core.annotation.NameInMap("PrivatePoolOptions")
    private PrivatePoolOptions privatePoolOptions;

    @com.aliyun.core.annotation.NameInMap("RunningNodeCount")
    private Integer runningNodeCount;

    @com.aliyun.core.annotation.NameInMap("SpotBidPrices")
    private java.util.List<SpotBidPrice> spotBidPrices;

    @com.aliyun.core.annotation.NameInMap("SpotInstanceRemedy")
    private Boolean spotInstanceRemedy;

    @com.aliyun.core.annotation.NameInMap("SpotStrategy")
    private String spotStrategy;

    @com.aliyun.core.annotation.NameInMap("StateChangeReason")
    private NodeGroupStateChangeReason stateChangeReason;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("SystemDisk")
    private SystemDisk systemDisk;

    @com.aliyun.core.annotation.NameInMap("VSwitchIds")
    private java.util.List<String> vSwitchIds;

    @com.aliyun.core.annotation.NameInMap("WithPublicIp")
    private Boolean withPublicIp;

    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    private NodeGroup(Builder builder) {
        this.additionalSecurityGroupIds = builder.additionalSecurityGroupIds;
        this.compensateWithOnDemand = builder.compensateWithOnDemand;
        this.costOptimizedConfig = builder.costOptimizedConfig;
        this.dataDisks = builder.dataDisks;
        this.deploymentSetStrategy = builder.deploymentSetStrategy;
        this.gracefulShutdown = builder.gracefulShutdown;
        this.instanceTypes = builder.instanceTypes;
        this.nodeGroupId = builder.nodeGroupId;
        this.nodeGroupName = builder.nodeGroupName;
        this.nodeGroupState = builder.nodeGroupState;
        this.nodeGroupType = builder.nodeGroupType;
        this.nodeResizeStrategy = builder.nodeResizeStrategy;
        this.paymentType = builder.paymentType;
        this.privatePoolOptions = builder.privatePoolOptions;
        this.runningNodeCount = builder.runningNodeCount;
        this.spotBidPrices = builder.spotBidPrices;
        this.spotInstanceRemedy = builder.spotInstanceRemedy;
        this.spotStrategy = builder.spotStrategy;
        this.stateChangeReason = builder.stateChangeReason;
        this.status = builder.status;
        this.systemDisk = builder.systemDisk;
        this.vSwitchIds = builder.vSwitchIds;
        this.withPublicIp = builder.withPublicIp;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static NodeGroup create() {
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
     * @return compensateWithOnDemand
     */
    public Boolean getCompensateWithOnDemand() {
        return this.compensateWithOnDemand;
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
     * @return nodeGroupId
     */
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    /**
     * @return nodeGroupName
     */
    public String getNodeGroupName() {
        return this.nodeGroupName;
    }

    /**
     * @return nodeGroupState
     */
    public String getNodeGroupState() {
        return this.nodeGroupState;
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
     * @return runningNodeCount
     */
    public Integer getRunningNodeCount() {
        return this.runningNodeCount;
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
     * @return stateChangeReason
     */
    public NodeGroupStateChangeReason getStateChangeReason() {
        return this.stateChangeReason;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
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

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder {
        private java.util.List<String> additionalSecurityGroupIds; 
        private Boolean compensateWithOnDemand; 
        private CostOptimizedConfig costOptimizedConfig; 
        private java.util.List<DataDisk> dataDisks; 
        private String deploymentSetStrategy; 
        private Boolean gracefulShutdown; 
        private java.util.List<String> instanceTypes; 
        private String nodeGroupId; 
        private String nodeGroupName; 
        private String nodeGroupState; 
        private String nodeGroupType; 
        private String nodeResizeStrategy; 
        private String paymentType; 
        private PrivatePoolOptions privatePoolOptions; 
        private Integer runningNodeCount; 
        private java.util.List<SpotBidPrice> spotBidPrices; 
        private Boolean spotInstanceRemedy; 
        private String spotStrategy; 
        private NodeGroupStateChangeReason stateChangeReason; 
        private String status; 
        private SystemDisk systemDisk; 
        private java.util.List<String> vSwitchIds; 
        private Boolean withPublicIp; 
        private String zoneId; 

        private Builder() {
        } 

        private Builder(NodeGroup model) {
            this.additionalSecurityGroupIds = model.additionalSecurityGroupIds;
            this.compensateWithOnDemand = model.compensateWithOnDemand;
            this.costOptimizedConfig = model.costOptimizedConfig;
            this.dataDisks = model.dataDisks;
            this.deploymentSetStrategy = model.deploymentSetStrategy;
            this.gracefulShutdown = model.gracefulShutdown;
            this.instanceTypes = model.instanceTypes;
            this.nodeGroupId = model.nodeGroupId;
            this.nodeGroupName = model.nodeGroupName;
            this.nodeGroupState = model.nodeGroupState;
            this.nodeGroupType = model.nodeGroupType;
            this.nodeResizeStrategy = model.nodeResizeStrategy;
            this.paymentType = model.paymentType;
            this.privatePoolOptions = model.privatePoolOptions;
            this.runningNodeCount = model.runningNodeCount;
            this.spotBidPrices = model.spotBidPrices;
            this.spotInstanceRemedy = model.spotInstanceRemedy;
            this.spotStrategy = model.spotStrategy;
            this.stateChangeReason = model.stateChangeReason;
            this.status = model.status;
            this.systemDisk = model.systemDisk;
            this.vSwitchIds = model.vSwitchIds;
            this.withPublicIp = model.withPublicIp;
            this.zoneId = model.zoneId;
        } 

        /**
         * <p>The security group IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sg-hp3abbae8lb6lmb1****&quot;]</p>
         */
        public Builder additionalSecurityGroupIds(java.util.List<String> additionalSecurityGroupIds) {
            this.additionalSecurityGroupIds = additionalSecurityGroupIds;
            return this;
        }

        /**
         * <p>Specifies whether to automatically create pay-as-you-go instances to meet the required number of ECS instances when the nodeResizeStrategy parameter is set to COST_OPTIMIZED and sufficient spot instances cannot be created due to price or inventory constraints.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder compensateWithOnDemand(Boolean compensateWithOnDemand) {
            this.compensateWithOnDemand = compensateWithOnDemand;
            return this;
        }

        /**
         * <p>The configuration of the cost optimization mode.</p>
         */
        public Builder costOptimizedConfig(CostOptimizedConfig costOptimizedConfig) {
            this.costOptimizedConfig = costOptimizedConfig;
            return this;
        }

        /**
         * <p>The data cloud disks.</p>
         */
        public Builder dataDisks(java.util.List<DataDisk> dataDisks) {
            this.dataDisks = dataDisks;
            return this;
        }

        /**
         * <p>The deployment set strategy. Valid values:</p>
         * <ul>
         * <li>NONE: Does not use a deployment set.</li>
         * <li>CLUSTER: Uses a cluster-level deployment set.</li>
         * <li>NODE_GROUP: Uses a node group-level deployment set.</li>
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
         * <p>Specifies whether to enable graceful shutdown for components deployed on the node group. Valid values:</p>
         * <ul>
         * <li>true: Enables graceful shutdown.</li>
         * <li>false: Disables graceful shutdown.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder gracefulShutdown(Boolean gracefulShutdown) {
            this.gracefulShutdown = gracefulShutdown;
            return this;
        }

        /**
         * <p>The collection of instance types.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ecs.g6.4xlarge&quot;]</p>
         */
        public Builder instanceTypes(java.util.List<String> instanceTypes) {
            this.instanceTypes = instanceTypes;
            return this;
        }

        /**
         * <p>The ID of the node group.</p>
         * 
         * <strong>example:</strong>
         * <p>ng-869471354ecd****</p>
         */
        public Builder nodeGroupId(String nodeGroupId) {
            this.nodeGroupId = nodeGroupId;
            return this;
        }

        /**
         * <p>The name of the node group.</p>
         * 
         * <strong>example:</strong>
         * <p>core-1</p>
         */
        public Builder nodeGroupName(String nodeGroupName) {
            this.nodeGroupName = nodeGroupName;
            return this;
        }

        /**
         * <p>The state of the node group.</p>
         * 
         * <strong>example:</strong>
         * <p>RESIZING</p>
         */
        public Builder nodeGroupState(String nodeGroupState) {
            this.nodeGroupState = nodeGroupState;
            return this;
        }

        /**
         * <p>The type of the node group. Valid values:</p>
         * <ul>
         * <li>MASTER: Master node.</li>
         * <li>CORE: Core node.</li>
         * <li>TASK: Task node.</li>
         * <li>GATEWAY: Gateway node. This value is not supported for DATALAKE, OLAP, and DATASERVING.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MASTER</p>
         */
        public Builder nodeGroupType(String nodeGroupType) {
            this.nodeGroupType = nodeGroupType;
            return this;
        }

        /**
         * <p>The node scale-out strategy. Valid values:</p>
         * <ul>
         * <li>COST_OPTIMIZED: Cost optimization strategy.</li>
         * <li>PRIORITY: Priority strategy.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PRIORITY</p>
         */
        public Builder nodeResizeStrategy(String nodeResizeStrategy) {
            this.nodeResizeStrategy = nodeResizeStrategy;
            return this;
        }

        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li>Subscription: Subscription.</li>
         * <li>PayAsYouGo: Pay-as-you-go.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Subscription</p>
         */
        public Builder paymentType(String paymentType) {
            this.paymentType = paymentType;
            return this;
        }

        /**
         * <p>The private pool settings for the node group.</p>
         */
        public Builder privatePoolOptions(PrivatePoolOptions privatePoolOptions) {
            this.privatePoolOptions = privatePoolOptions;
            return this;
        }

        /**
         * <p>The number of running nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder runningNodeCount(Integer runningNodeCount) {
            this.runningNodeCount = runningNodeCount;
            return this;
        }

        /**
         * <p>The bid prices for spot instances. This parameter takes effect only when the SpotStrategy parameter is set to SpotWithPriceLimit. The number of array elements N ranges from 0 to 100.</p>
         */
        public Builder spotBidPrices(java.util.List<SpotBidPrice> spotBidPrices) {
            this.spotBidPrices = spotBidPrices;
            return this;
        }

        /**
         * <p>Specifies whether to enable spot instance replenishment. If this feature is enabled, the scaling group attempts to create new instances to replace spot instances that are about to be reclaimed when a system message about the reclamation is received. Valid values:</p>
         * <ul>
         * <li>true: Enables spot instance replenishment.</li>
         * <li>false: Disables spot instance replenishment.</li>
         * </ul>
         * <p>Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder spotInstanceRemedy(Boolean spotInstanceRemedy) {
            this.spotInstanceRemedy = spotInstanceRemedy;
            return this;
        }

        /**
         * <p>The usage policy for spot instances. Valid values:</p>
         * <ul>
         * <li>NoSpot: Does not use spot instances.</li>
         * <li>SpotWithPriceLimit: Uses spot instances with a custom maximum price.</li>
         * <li>SpotAsPriceGo: Uses spot instances with an automatically adjusted maximum price that does not exceed the price of pay-as-you-go instances.</li>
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
         * <p>The reason for the state change.</p>
         * 
         * <strong>example:</strong>
         * <p>Manual restart</p>
         */
        public Builder stateChangeReason(NodeGroupStateChangeReason stateChangeReason) {
            this.stateChangeReason = stateChangeReason;
            return this;
        }

        /**
         * <p>The state of the node group.</p>
         * 
         * <strong>example:</strong>
         * <p>CREATED</p>
         */
        public Builder status(String status) {
            this.status = status;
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
         * <p>The collection of vSwitch IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;vsw-hp35g7ya5ymw68mmg****&quot;]</p>
         */
        public Builder vSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }

        /**
         * <p>Specifies whether to assign a public IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder withPublicIp(Boolean withPublicIp) {
            this.withPublicIp = withPublicIp;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        public NodeGroup build() {
            return new NodeGroup(this);
        } 

    } 

}
