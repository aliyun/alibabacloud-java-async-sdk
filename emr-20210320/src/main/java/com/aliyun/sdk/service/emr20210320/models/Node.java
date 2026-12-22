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
 * {@link Node} extends {@link TeaModel}
 *
 * <p>Node</p>
 */
public class Node extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AutoRenew")
    private Boolean autoRenew;

    @com.aliyun.core.annotation.NameInMap("AutoRenewDuration")
    private Integer autoRenewDuration;

    @com.aliyun.core.annotation.NameInMap("AutoRenewDurationUnit")
    private String autoRenewDurationUnit;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("ExpireTime")
    private Long expireTime;

    @com.aliyun.core.annotation.NameInMap("InstanceType")
    private String instanceType;

    @com.aliyun.core.annotation.NameInMap("MaintenanceStatus")
    private String maintenanceStatus;

    @com.aliyun.core.annotation.NameInMap("NodeGroupId")
    private String nodeGroupId;

    @com.aliyun.core.annotation.NameInMap("NodeGroupType")
    private String nodeGroupType;

    @com.aliyun.core.annotation.NameInMap("NodeId")
    private String nodeId;

    @com.aliyun.core.annotation.NameInMap("NodeName")
    private String nodeName;

    @com.aliyun.core.annotation.NameInMap("NodeState")
    private String nodeState;

    @com.aliyun.core.annotation.NameInMap("PrivateIp")
    private String privateIp;

    @com.aliyun.core.annotation.NameInMap("PublicIp")
    private String publicIp;

    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    private Node(Builder builder) {
        this.autoRenew = builder.autoRenew;
        this.autoRenewDuration = builder.autoRenewDuration;
        this.autoRenewDurationUnit = builder.autoRenewDurationUnit;
        this.createTime = builder.createTime;
        this.expireTime = builder.expireTime;
        this.instanceType = builder.instanceType;
        this.maintenanceStatus = builder.maintenanceStatus;
        this.nodeGroupId = builder.nodeGroupId;
        this.nodeGroupType = builder.nodeGroupType;
        this.nodeId = builder.nodeId;
        this.nodeName = builder.nodeName;
        this.nodeState = builder.nodeState;
        this.privateIp = builder.privateIp;
        this.publicIp = builder.publicIp;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Node create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoRenew
     */
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    /**
     * @return autoRenewDuration
     */
    public Integer getAutoRenewDuration() {
        return this.autoRenewDuration;
    }

    /**
     * @return autoRenewDurationUnit
     */
    public String getAutoRenewDurationUnit() {
        return this.autoRenewDurationUnit;
    }

    /**
     * @return createTime
     */
    public Long getCreateTime() {
        return this.createTime;
    }

    /**
     * @return expireTime
     */
    public Long getExpireTime() {
        return this.expireTime;
    }

    /**
     * @return instanceType
     */
    public String getInstanceType() {
        return this.instanceType;
    }

    /**
     * @return maintenanceStatus
     */
    public String getMaintenanceStatus() {
        return this.maintenanceStatus;
    }

    /**
     * @return nodeGroupId
     */
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    /**
     * @return nodeGroupType
     */
    public String getNodeGroupType() {
        return this.nodeGroupType;
    }

    /**
     * @return nodeId
     */
    public String getNodeId() {
        return this.nodeId;
    }

    /**
     * @return nodeName
     */
    public String getNodeName() {
        return this.nodeName;
    }

    /**
     * @return nodeState
     */
    public String getNodeState() {
        return this.nodeState;
    }

    /**
     * @return privateIp
     */
    public String getPrivateIp() {
        return this.privateIp;
    }

    /**
     * @return publicIp
     */
    public String getPublicIp() {
        return this.publicIp;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder {
        private Boolean autoRenew; 
        private Integer autoRenewDuration; 
        private String autoRenewDurationUnit; 
        private Long createTime; 
        private Long expireTime; 
        private String instanceType; 
        private String maintenanceStatus; 
        private String nodeGroupId; 
        private String nodeGroupType; 
        private String nodeId; 
        private String nodeName; 
        private String nodeState; 
        private String privateIp; 
        private String publicIp; 
        private String zoneId; 

        private Builder() {
        } 

        private Builder(Node model) {
            this.autoRenew = model.autoRenew;
            this.autoRenewDuration = model.autoRenewDuration;
            this.autoRenewDurationUnit = model.autoRenewDurationUnit;
            this.createTime = model.createTime;
            this.expireTime = model.expireTime;
            this.instanceType = model.instanceType;
            this.maintenanceStatus = model.maintenanceStatus;
            this.nodeGroupId = model.nodeGroupId;
            this.nodeGroupType = model.nodeGroupType;
            this.nodeId = model.nodeId;
            this.nodeName = model.nodeName;
            this.nodeState = model.nodeState;
            this.privateIp = model.privateIp;
            this.publicIp = model.publicIp;
            this.zoneId = model.zoneId;
        } 

        /**
         * <p>Specifies whether auto-renewal is enabled for the node. Valid values:</p>
         * <ul>
         * <li>true: Auto-renewal is enabled.</li>
         * <li>false: Auto-renewal is disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoRenew(Boolean autoRenew) {
            this.autoRenew = autoRenew;
            return this;
        }

        /**
         * <p>The auto-renewal duration for the node.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder autoRenewDuration(Integer autoRenewDuration) {
            this.autoRenewDuration = autoRenewDuration;
            return this;
        }

        /**
         * <p>The unit of the auto-renewal duration for the node.</p>
         * 
         * <strong>example:</strong>
         * <p>Month</p>
         */
        public Builder autoRenewDurationUnit(String autoRenewDurationUnit) {
            this.autoRenewDurationUnit = autoRenewDurationUnit;
            return this;
        }

        /**
         * <p>The time when the node was created.</p>
         * 
         * <strong>example:</strong>
         * <p>1603728394857</p>
         */
        public Builder createTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The time when the node expires.</p>
         * 
         * <strong>example:</strong>
         * <p>1603728394857</p>
         */
        public Builder expireTime(Long expireTime) {
            this.expireTime = expireTime;
            return this;
        }

        /**
         * <p>The instance type, which corresponds to the ECS instance type. You can call the <a href="https://help.aliyun.com/document_detail/25620.html">DescribeInstanceTypes</a> operation of ECS to retrieve available instance types.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.g7.xlarge</p>
         */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        /**
         * <p>The O&amp;M mode status. Valid values:</p>
         * <ul>
         * <li>ON: The node is in O&amp;M mode.</li>
         * <li>OFF: The node is not in O&amp;M mode.</li>
         * </ul>
         * <p>An empty value indicates that the node is not in O&amp;M mode.</p>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        public Builder maintenanceStatus(String maintenanceStatus) {
            this.maintenanceStatus = maintenanceStatus;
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
         * <p>The type of the node group. Valid values:</p>
         * <ul>
         * <li>MASTER: master node group</li>
         * <li>CORE: core node group</li>
         * <li>TASK: task node group</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CORE</p>
         */
        public Builder nodeGroupType(String nodeGroupType) {
            this.nodeGroupType = nodeGroupType;
            return this;
        }

        /**
         * <p>The ID of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1cudc25w2bfwl5****</p>
         */
        public Builder nodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }

        /**
         * <p>The name of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>core1-1</p>
         */
        public Builder nodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }

        /**
         * <p>The status of the node. Valid values:</p>
         * <ul>
         * <li>Pending: The node is being created.</li>
         * <li>Starting: The node is starting.</li>
         * <li>Running: The node is running.</li>
         * <li>Stopping: The node is stopping.</li>
         * <li>Stopped: The node is stopped.</li>
         * <li>Terminated: The node is terminated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder nodeState(String nodeState) {
            this.nodeState = nodeState;
            return this;
        }

        /**
         * <p>The private IP address.</p>
         * 
         * <strong>example:</strong>
         * <p><code>10.10.**.**</code></p>
         */
        public Builder privateIp(String privateIp) {
            this.privateIp = privateIp;
            return this;
        }

        /**
         * <p>The public IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>42.1.1.**</p>
         */
        public Builder publicIp(String publicIp) {
            this.publicIp = publicIp;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing-h</p>
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        public Node build() {
            return new Node(this);
        } 

    } 

}
