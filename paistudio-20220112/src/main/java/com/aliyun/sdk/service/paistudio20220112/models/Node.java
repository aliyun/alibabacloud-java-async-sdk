// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.paistudio20220112.models;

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
    @com.aliyun.core.annotation.NameInMap("AcceleratorType")
    private String acceleratorType;

    @com.aliyun.core.annotation.NameInMap("AllocatableCPU")
    private String allocatableCPU;

    @com.aliyun.core.annotation.NameInMap("AllocatableMemory")
    private String allocatableMemory;

    @com.aliyun.core.annotation.NameInMap("AncestorQuotaWorkloadNum")
    private Long ancestorQuotaWorkloadNum;

    @com.aliyun.core.annotation.NameInMap("AvailabilityZone")
    private String availabilityZone;

    @com.aliyun.core.annotation.NameInMap("BoundQuotas")
    private java.util.List<QuotaIdName> boundQuotas;

    @com.aliyun.core.annotation.NameInMap("CPU")
    private String CPU;

    @com.aliyun.core.annotation.NameInMap("CreatorId")
    private String creatorId;

    @com.aliyun.core.annotation.NameInMap("DescendantQuotaWorkloadNum")
    private Long descendantQuotaWorkloadNum;

    @com.aliyun.core.annotation.NameInMap("DiskCapacity")
    private Long diskCapacity;

    @com.aliyun.core.annotation.NameInMap("DiskPL")
    private String diskPL;

    @com.aliyun.core.annotation.NameInMap("GPU")
    private String GPU;

    @com.aliyun.core.annotation.NameInMap("GPUMemory")
    private String GPUMemory;

    @com.aliyun.core.annotation.NameInMap("GPUType")
    private String GPUType;

    @com.aliyun.core.annotation.NameInMap("GmtCreateTime")
    @Deprecated
    private String gmtCreateTime;

    @com.aliyun.core.annotation.NameInMap("GmtCreatedTime")
    private String gmtCreatedTime;

    @com.aliyun.core.annotation.NameInMap("GmtExpiredTime")
    private String gmtExpiredTime;

    @com.aliyun.core.annotation.NameInMap("GmtModifiedTime")
    private String gmtModifiedTime;

    @com.aliyun.core.annotation.NameInMap("HyperZone")
    private String hyperZone;

    @com.aliyun.core.annotation.NameInMap("IsBound")
    private Boolean isBound;

    @com.aliyun.core.annotation.NameInMap("LimitCPU")
    private String limitCPU;

    @com.aliyun.core.annotation.NameInMap("LimitGPU")
    private String limitGPU;

    @com.aliyun.core.annotation.NameInMap("LimitMemory")
    private String limitMemory;

    @com.aliyun.core.annotation.NameInMap("MachineGroupId")
    private String machineGroupId;

    @com.aliyun.core.annotation.NameInMap("Memory")
    private String memory;

    @com.aliyun.core.annotation.NameInMap("NodeGPUMemory")
    private String nodeGPUMemory;

    @com.aliyun.core.annotation.NameInMap("NodeGPUMemoryBytes")
    private Long nodeGPUMemoryBytes;

    @com.aliyun.core.annotation.NameInMap("NodeName")
    private String nodeName;

    @com.aliyun.core.annotation.NameInMap("NodeStatus")
    private String nodeStatus;

    @com.aliyun.core.annotation.NameInMap("NodeType")
    private String nodeType;

    @com.aliyun.core.annotation.NameInMap("OrderStatus")
    private String orderStatus;

    @com.aliyun.core.annotation.NameInMap("PodNum")
    private Long podNum;

    @com.aliyun.core.annotation.NameInMap("ReasonCode")
    private String reasonCode;

    @com.aliyun.core.annotation.NameInMap("ReasonMessage")
    private String reasonMessage;

    @com.aliyun.core.annotation.NameInMap("RequestCPU")
    private String requestCPU;

    @com.aliyun.core.annotation.NameInMap("RequestGPU")
    private String requestGPU;

    @com.aliyun.core.annotation.NameInMap("RequestMemory")
    private String requestMemory;

    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("ResourceGroupName")
    private String resourceGroupName;

    @com.aliyun.core.annotation.NameInMap("SelfQuotaWorkloadNum")
    private Long selfQuotaWorkloadNum;

    @com.aliyun.core.annotation.NameInMap("SubNodes")
    private java.util.List<String> subNodes;

    @com.aliyun.core.annotation.NameInMap("SystemReservedCPU")
    private String systemReservedCPU;

    @com.aliyun.core.annotation.NameInMap("SystemReservedMemory")
    private String systemReservedMemory;

    @com.aliyun.core.annotation.NameInMap("Users")
    private java.util.List<UserInfo> users;

    @com.aliyun.core.annotation.NameInMap("WorkloadNum")
    private Long workloadNum;

    private Node(Builder builder) {
        this.acceleratorType = builder.acceleratorType;
        this.allocatableCPU = builder.allocatableCPU;
        this.allocatableMemory = builder.allocatableMemory;
        this.ancestorQuotaWorkloadNum = builder.ancestorQuotaWorkloadNum;
        this.availabilityZone = builder.availabilityZone;
        this.boundQuotas = builder.boundQuotas;
        this.CPU = builder.CPU;
        this.creatorId = builder.creatorId;
        this.descendantQuotaWorkloadNum = builder.descendantQuotaWorkloadNum;
        this.diskCapacity = builder.diskCapacity;
        this.diskPL = builder.diskPL;
        this.GPU = builder.GPU;
        this.GPUMemory = builder.GPUMemory;
        this.GPUType = builder.GPUType;
        this.gmtCreateTime = builder.gmtCreateTime;
        this.gmtCreatedTime = builder.gmtCreatedTime;
        this.gmtExpiredTime = builder.gmtExpiredTime;
        this.gmtModifiedTime = builder.gmtModifiedTime;
        this.hyperZone = builder.hyperZone;
        this.isBound = builder.isBound;
        this.limitCPU = builder.limitCPU;
        this.limitGPU = builder.limitGPU;
        this.limitMemory = builder.limitMemory;
        this.machineGroupId = builder.machineGroupId;
        this.memory = builder.memory;
        this.nodeGPUMemory = builder.nodeGPUMemory;
        this.nodeGPUMemoryBytes = builder.nodeGPUMemoryBytes;
        this.nodeName = builder.nodeName;
        this.nodeStatus = builder.nodeStatus;
        this.nodeType = builder.nodeType;
        this.orderStatus = builder.orderStatus;
        this.podNum = builder.podNum;
        this.reasonCode = builder.reasonCode;
        this.reasonMessage = builder.reasonMessage;
        this.requestCPU = builder.requestCPU;
        this.requestGPU = builder.requestGPU;
        this.requestMemory = builder.requestMemory;
        this.resourceGroupId = builder.resourceGroupId;
        this.resourceGroupName = builder.resourceGroupName;
        this.selfQuotaWorkloadNum = builder.selfQuotaWorkloadNum;
        this.subNodes = builder.subNodes;
        this.systemReservedCPU = builder.systemReservedCPU;
        this.systemReservedMemory = builder.systemReservedMemory;
        this.users = builder.users;
        this.workloadNum = builder.workloadNum;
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
     * @return acceleratorType
     */
    public String getAcceleratorType() {
        return this.acceleratorType;
    }

    /**
     * @return allocatableCPU
     */
    public String getAllocatableCPU() {
        return this.allocatableCPU;
    }

    /**
     * @return allocatableMemory
     */
    public String getAllocatableMemory() {
        return this.allocatableMemory;
    }

    /**
     * @return ancestorQuotaWorkloadNum
     */
    public Long getAncestorQuotaWorkloadNum() {
        return this.ancestorQuotaWorkloadNum;
    }

    /**
     * @return availabilityZone
     */
    public String getAvailabilityZone() {
        return this.availabilityZone;
    }

    /**
     * @return boundQuotas
     */
    public java.util.List<QuotaIdName> getBoundQuotas() {
        return this.boundQuotas;
    }

    /**
     * @return CPU
     */
    public String getCPU() {
        return this.CPU;
    }

    /**
     * @return creatorId
     */
    public String getCreatorId() {
        return this.creatorId;
    }

    /**
     * @return descendantQuotaWorkloadNum
     */
    public Long getDescendantQuotaWorkloadNum() {
        return this.descendantQuotaWorkloadNum;
    }

    /**
     * @return diskCapacity
     */
    public Long getDiskCapacity() {
        return this.diskCapacity;
    }

    /**
     * @return diskPL
     */
    public String getDiskPL() {
        return this.diskPL;
    }

    /**
     * @return GPU
     */
    public String getGPU() {
        return this.GPU;
    }

    /**
     * @return GPUMemory
     */
    public String getGPUMemory() {
        return this.GPUMemory;
    }

    /**
     * @return GPUType
     */
    public String getGPUType() {
        return this.GPUType;
    }

    /**
     * @return gmtCreateTime
     */
    public String getGmtCreateTime() {
        return this.gmtCreateTime;
    }

    /**
     * @return gmtCreatedTime
     */
    public String getGmtCreatedTime() {
        return this.gmtCreatedTime;
    }

    /**
     * @return gmtExpiredTime
     */
    public String getGmtExpiredTime() {
        return this.gmtExpiredTime;
    }

    /**
     * @return gmtModifiedTime
     */
    public String getGmtModifiedTime() {
        return this.gmtModifiedTime;
    }

    /**
     * @return hyperZone
     */
    public String getHyperZone() {
        return this.hyperZone;
    }

    /**
     * @return isBound
     */
    public Boolean getIsBound() {
        return this.isBound;
    }

    /**
     * @return limitCPU
     */
    public String getLimitCPU() {
        return this.limitCPU;
    }

    /**
     * @return limitGPU
     */
    public String getLimitGPU() {
        return this.limitGPU;
    }

    /**
     * @return limitMemory
     */
    public String getLimitMemory() {
        return this.limitMemory;
    }

    /**
     * @return machineGroupId
     */
    public String getMachineGroupId() {
        return this.machineGroupId;
    }

    /**
     * @return memory
     */
    public String getMemory() {
        return this.memory;
    }

    /**
     * @return nodeGPUMemory
     */
    public String getNodeGPUMemory() {
        return this.nodeGPUMemory;
    }

    /**
     * @return nodeGPUMemoryBytes
     */
    public Long getNodeGPUMemoryBytes() {
        return this.nodeGPUMemoryBytes;
    }

    /**
     * @return nodeName
     */
    public String getNodeName() {
        return this.nodeName;
    }

    /**
     * @return nodeStatus
     */
    public String getNodeStatus() {
        return this.nodeStatus;
    }

    /**
     * @return nodeType
     */
    public String getNodeType() {
        return this.nodeType;
    }

    /**
     * @return orderStatus
     */
    public String getOrderStatus() {
        return this.orderStatus;
    }

    /**
     * @return podNum
     */
    public Long getPodNum() {
        return this.podNum;
    }

    /**
     * @return reasonCode
     */
    public String getReasonCode() {
        return this.reasonCode;
    }

    /**
     * @return reasonMessage
     */
    public String getReasonMessage() {
        return this.reasonMessage;
    }

    /**
     * @return requestCPU
     */
    public String getRequestCPU() {
        return this.requestCPU;
    }

    /**
     * @return requestGPU
     */
    public String getRequestGPU() {
        return this.requestGPU;
    }

    /**
     * @return requestMemory
     */
    public String getRequestMemory() {
        return this.requestMemory;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return resourceGroupName
     */
    public String getResourceGroupName() {
        return this.resourceGroupName;
    }

    /**
     * @return selfQuotaWorkloadNum
     */
    public Long getSelfQuotaWorkloadNum() {
        return this.selfQuotaWorkloadNum;
    }

    /**
     * @return subNodes
     */
    public java.util.List<String> getSubNodes() {
        return this.subNodes;
    }

    /**
     * @return systemReservedCPU
     */
    public String getSystemReservedCPU() {
        return this.systemReservedCPU;
    }

    /**
     * @return systemReservedMemory
     */
    public String getSystemReservedMemory() {
        return this.systemReservedMemory;
    }

    /**
     * @return users
     */
    public java.util.List<UserInfo> getUsers() {
        return this.users;
    }

    /**
     * @return workloadNum
     */
    public Long getWorkloadNum() {
        return this.workloadNum;
    }

    public static final class Builder {
        private String acceleratorType; 
        private String allocatableCPU; 
        private String allocatableMemory; 
        private Long ancestorQuotaWorkloadNum; 
        private String availabilityZone; 
        private java.util.List<QuotaIdName> boundQuotas; 
        private String CPU; 
        private String creatorId; 
        private Long descendantQuotaWorkloadNum; 
        private Long diskCapacity; 
        private String diskPL; 
        private String GPU; 
        private String GPUMemory; 
        private String GPUType; 
        private String gmtCreateTime; 
        private String gmtCreatedTime; 
        private String gmtExpiredTime; 
        private String gmtModifiedTime; 
        private String hyperZone; 
        private Boolean isBound; 
        private String limitCPU; 
        private String limitGPU; 
        private String limitMemory; 
        private String machineGroupId; 
        private String memory; 
        private String nodeGPUMemory; 
        private Long nodeGPUMemoryBytes; 
        private String nodeName; 
        private String nodeStatus; 
        private String nodeType; 
        private String orderStatus; 
        private Long podNum; 
        private String reasonCode; 
        private String reasonMessage; 
        private String requestCPU; 
        private String requestGPU; 
        private String requestMemory; 
        private String resourceGroupId; 
        private String resourceGroupName; 
        private Long selfQuotaWorkloadNum; 
        private java.util.List<String> subNodes; 
        private String systemReservedCPU; 
        private String systemReservedMemory; 
        private java.util.List<UserInfo> users; 
        private Long workloadNum; 

        private Builder() {
        } 

        private Builder(Node model) {
            this.acceleratorType = model.acceleratorType;
            this.allocatableCPU = model.allocatableCPU;
            this.allocatableMemory = model.allocatableMemory;
            this.ancestorQuotaWorkloadNum = model.ancestorQuotaWorkloadNum;
            this.availabilityZone = model.availabilityZone;
            this.boundQuotas = model.boundQuotas;
            this.CPU = model.CPU;
            this.creatorId = model.creatorId;
            this.descendantQuotaWorkloadNum = model.descendantQuotaWorkloadNum;
            this.diskCapacity = model.diskCapacity;
            this.diskPL = model.diskPL;
            this.GPU = model.GPU;
            this.GPUMemory = model.GPUMemory;
            this.GPUType = model.GPUType;
            this.gmtCreateTime = model.gmtCreateTime;
            this.gmtCreatedTime = model.gmtCreatedTime;
            this.gmtExpiredTime = model.gmtExpiredTime;
            this.gmtModifiedTime = model.gmtModifiedTime;
            this.hyperZone = model.hyperZone;
            this.isBound = model.isBound;
            this.limitCPU = model.limitCPU;
            this.limitGPU = model.limitGPU;
            this.limitMemory = model.limitMemory;
            this.machineGroupId = model.machineGroupId;
            this.memory = model.memory;
            this.nodeGPUMemory = model.nodeGPUMemory;
            this.nodeGPUMemoryBytes = model.nodeGPUMemoryBytes;
            this.nodeName = model.nodeName;
            this.nodeStatus = model.nodeStatus;
            this.nodeType = model.nodeType;
            this.orderStatus = model.orderStatus;
            this.podNum = model.podNum;
            this.reasonCode = model.reasonCode;
            this.reasonMessage = model.reasonMessage;
            this.requestCPU = model.requestCPU;
            this.requestGPU = model.requestGPU;
            this.requestMemory = model.requestMemory;
            this.resourceGroupId = model.resourceGroupId;
            this.resourceGroupName = model.resourceGroupName;
            this.selfQuotaWorkloadNum = model.selfQuotaWorkloadNum;
            this.subNodes = model.subNodes;
            this.systemReservedCPU = model.systemReservedCPU;
            this.systemReservedMemory = model.systemReservedMemory;
            this.users = model.users;
            this.workloadNum = model.workloadNum;
        } 

        /**
         * <p>The accelerator type of the resource node specifications (CPU/GPU).</p>
         * 
         * <strong>example:</strong>
         * <p>CPU</p>
         */
        public Builder acceleratorType(String acceleratorType) {
            this.acceleratorType = acceleratorType;
            return this;
        }

        /**
         * <p>The number of allocatable CPU cores.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder allocatableCPU(String allocatableCPU) {
            this.allocatableCPU = allocatableCPU;
            return this;
        }

        /**
         * <p>The allocatable memory size.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder allocatableMemory(String allocatableMemory) {
            this.allocatableMemory = allocatableMemory;
            return this;
        }

        /**
         * <p>The number of workloads that use the ancestor quota.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder ancestorQuotaWorkloadNum(Long ancestorQuotaWorkloadNum) {
            this.ancestorQuotaWorkloadNum = ancestorQuotaWorkloadNum;
            return this;
        }

        /**
         * <p>The zone.</p>
         * 
         * <strong>example:</strong>
         * <p>C</p>
         */
        public Builder availabilityZone(String availabilityZone) {
            this.availabilityZone = availabilityZone;
            return this;
        }

        /**
         * <p>The list of bound quotas.</p>
         */
        public Builder boundQuotas(java.util.List<QuotaIdName> boundQuotas) {
            this.boundQuotas = boundQuotas;
            return this;
        }

        /**
         * <p>The number of CPU cores.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder CPU(String CPU) {
            this.CPU = CPU;
            return this;
        }

        /**
         * <p>The creator ID of the resource node.</p>
         * 
         * <strong>example:</strong>
         * <p>281044699048527748</p>
         */
        public Builder creatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }

        /**
         * <p>The number of workloads that use the descendant quota.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder descendantQuotaWorkloadNum(Long descendantQuotaWorkloadNum) {
            this.descendantQuotaWorkloadNum = descendantQuotaWorkloadNum;
            return this;
        }

        /**
         * <p>The data cloud disk capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder diskCapacity(Long diskCapacity) {
            this.diskCapacity = diskCapacity;
            return this;
        }

        /**
         * <p>The data cloud disk specification.</p>
         * 
         * <strong>example:</strong>
         * <p>PL2</p>
         */
        public Builder diskPL(String diskPL) {
            this.diskPL = diskPL;
            return this;
        }

        /**
         * <p>The number of GPUs.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder GPU(String GPU) {
            this.GPU = GPU;
            return this;
        }

        /**
         * <p>The GPU memory.</p>
         * 
         * <strong>example:</strong>
         * <p>32</p>
         */
        public Builder GPUMemory(String GPUMemory) {
            this.GPUMemory = GPUMemory;
            return this;
        }

        /**
         * <p>The GPU model.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder GPUType(String GPUType) {
            this.GPUType = GPUType;
            return this;
        }

        /**
         * <p>The time when the resource node was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-07-10T11:49:47Z</p>
         */
        public Builder gmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }

        /**
         * <p>The time when the resource node was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-06-22T00:00:00Z</p>
         */
        public Builder gmtCreatedTime(String gmtCreatedTime) {
            this.gmtCreatedTime = gmtCreatedTime;
            return this;
        }

        /**
         * <p>The time when the resource node expires.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-06-22T00:00:00Z</p>
         */
        public Builder gmtExpiredTime(String gmtExpiredTime) {
            this.gmtExpiredTime = gmtExpiredTime;
            return this;
        }

        /**
         * <p>The time when the resource node was updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-07-10T11:49:47Z</p>
         */
        public Builder gmtModifiedTime(String gmtModifiedTime) {
            this.gmtModifiedTime = gmtModifiedTime;
            return this;
        }

        /**
         * <p>The high-speed interconnect zone.</p>
         * 
         * <strong>example:</strong>
         * <p>C3</p>
         */
        public Builder hyperZone(String hyperZone) {
            this.hyperZone = hyperZone;
            return this;
        }

        /**
         * <p>Specifies whether a quota is bound.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isBound(Boolean isBound) {
            this.isBound = isBound;
            return this;
        }

        /**
         * <p>The limit on the number of CPU cores.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder limitCPU(String limitCPU) {
            this.limitCPU = limitCPU;
            return this;
        }

        /**
         * <p>The limit on the number of GPUs.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder limitGPU(String limitGPU) {
            this.limitGPU = limitGPU;
            return this;
        }

        /**
         * <p>The limit on the memory size.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        public Builder limitMemory(String limitMemory) {
            this.limitMemory = limitMemory;
            return this;
        }

        /**
         * <p>The ID of the machine group to which the resource node belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>mg1234456</p>
         */
        public Builder machineGroupId(String machineGroupId) {
            this.machineGroupId = machineGroupId;
            return this;
        }

        /**
         * <p>The memory size.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        public Builder memory(String memory) {
            this.memory = memory;
            return this;
        }

        /**
         * <p>The GPU memory of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>640G</p>
         */
        public Builder nodeGPUMemory(String nodeGPUMemory) {
            this.nodeGPUMemory = nodeGPUMemory;
            return this;
        }

        /**
         * <p>The GPU memory of the node in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>687194767360</p>
         */
        public Builder nodeGPUMemoryBytes(Long nodeGPUMemoryBytes) {
            this.nodeGPUMemoryBytes = nodeGPUMemoryBytes;
            return this;
        }

        /**
         * <p>The name of the resource node.</p>
         * 
         * <strong>example:</strong>
         * <p>lingjxxxx</p>
         */
        public Builder nodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }

        /**
         * <p>The status of the resource node.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        public Builder nodeStatus(String nodeStatus) {
            this.nodeStatus = nodeStatus;
            return this;
        }

        /**
         * <p>The type of the resource node specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.c8i.xlarge</p>
         */
        public Builder nodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }

        /**
         * <p>The order status of the resource node.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        public Builder orderStatus(String orderStatus) {
            this.orderStatus = orderStatus;
            return this;
        }

        /**
         * <p>The number of pods on the node.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder podNum(Long podNum) {
            this.podNum = podNum;
            return this;
        }

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder reasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder reasonMessage(String reasonMessage) {
            this.reasonMessage = reasonMessage;
            return this;
        }

        /**
         * <p>The number of requested CPU cores.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder requestCPU(String requestCPU) {
            this.requestCPU = requestCPU;
            return this;
        }

        /**
         * <p>The number of requested GPUs.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder requestGPU(String requestGPU) {
            this.requestGPU = requestGPU;
            return this;
        }

        /**
         * <p>The requested memory size.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        public Builder requestMemory(String requestMemory) {
            this.requestMemory = requestMemory;
            return this;
        }

        /**
         * <p>The ID of the resource group to which the resource node belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>rgf0zhfqn1d4ity2</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The name of the resource group to which the resource node belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder resourceGroupName(String resourceGroupName) {
            this.resourceGroupName = resourceGroupName;
            return this;
        }

        /**
         * <p>The number of workloads that use the current quota.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder selfQuotaWorkloadNum(Long selfQuotaWorkloadNum) {
            this.selfQuotaWorkloadNum = selfQuotaWorkloadNum;
            return this;
        }

        /**
         * <p>The names of the child nodes.</p>
         */
        public Builder subNodes(java.util.List<String> subNodes) {
            this.subNodes = subNodes;
            return this;
        }

        /**
         * <p>The number of CPU cores reserved for the system.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder systemReservedCPU(String systemReservedCPU) {
            this.systemReservedCPU = systemReservedCPU;
            return this;
        }

        /**
         * <p>The size of the system reserved memory.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder systemReservedMemory(String systemReservedMemory) {
            this.systemReservedMemory = systemReservedMemory;
            return this;
        }

        /**
         * <p>The user information.</p>
         */
        public Builder users(java.util.List<UserInfo> users) {
            this.users = users;
            return this;
        }

        /**
         * <p>The number of workloads on the node.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder workloadNum(Long workloadNum) {
            this.workloadNum = workloadNum;
            return this;
        }

        public Node build() {
            return new Node(this);
        } 

    } 

}
