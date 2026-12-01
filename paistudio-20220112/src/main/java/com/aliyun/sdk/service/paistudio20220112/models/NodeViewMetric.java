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
 * {@link NodeViewMetric} extends {@link TeaModel}
 *
 * <p>NodeViewMetric</p>
 */
public class NodeViewMetric extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CPUUsageRate")
    private String CPUUsageRate;

    @com.aliyun.core.annotation.NameInMap("CreatedTime")
    private String createdTime;

    @com.aliyun.core.annotation.NameInMap("DiskReadRate")
    private String diskReadRate;

    @com.aliyun.core.annotation.NameInMap("DiskWriteRate")
    private String diskWriteRate;

    @com.aliyun.core.annotation.NameInMap("GPUType")
    private String GPUType;

    @com.aliyun.core.annotation.NameInMap("MachineGroupID")
    private String machineGroupID;

    @com.aliyun.core.annotation.NameInMap("MemoryUsageRate")
    private String memoryUsageRate;

    @com.aliyun.core.annotation.NameInMap("NetworkInputRate")
    private String networkInputRate;

    @com.aliyun.core.annotation.NameInMap("NetworkOutputRate")
    private String networkOutputRate;

    @com.aliyun.core.annotation.NameInMap("NodeID")
    private String nodeID;

    @com.aliyun.core.annotation.NameInMap("NodeStatus")
    private String nodeStatus;

    @com.aliyun.core.annotation.NameInMap("NodeType")
    private String nodeType;

    @com.aliyun.core.annotation.NameInMap("RequestCPU")
    private Long requestCPU;

    @com.aliyun.core.annotation.NameInMap("RequestGPU")
    private Long requestGPU;

    @com.aliyun.core.annotation.NameInMap("RequestMemory")
    private Long requestMemory;

    @com.aliyun.core.annotation.NameInMap("TaskIdMap")
    private java.util.Map<String, ?> taskIdMap;

    @com.aliyun.core.annotation.NameInMap("TotalCPU")
    private Long totalCPU;

    @com.aliyun.core.annotation.NameInMap("TotalGPU")
    private Long totalGPU;

    @com.aliyun.core.annotation.NameInMap("TotalMemory")
    private Long totalMemory;

    @com.aliyun.core.annotation.NameInMap("TotalTasks")
    private Long totalTasks;

    @com.aliyun.core.annotation.NameInMap("UserIDs")
    private java.util.List<String> userIDs;

    @com.aliyun.core.annotation.NameInMap("UserNumber")
    private String userNumber;

    private NodeViewMetric(Builder builder) {
        this.CPUUsageRate = builder.CPUUsageRate;
        this.createdTime = builder.createdTime;
        this.diskReadRate = builder.diskReadRate;
        this.diskWriteRate = builder.diskWriteRate;
        this.GPUType = builder.GPUType;
        this.machineGroupID = builder.machineGroupID;
        this.memoryUsageRate = builder.memoryUsageRate;
        this.networkInputRate = builder.networkInputRate;
        this.networkOutputRate = builder.networkOutputRate;
        this.nodeID = builder.nodeID;
        this.nodeStatus = builder.nodeStatus;
        this.nodeType = builder.nodeType;
        this.requestCPU = builder.requestCPU;
        this.requestGPU = builder.requestGPU;
        this.requestMemory = builder.requestMemory;
        this.taskIdMap = builder.taskIdMap;
        this.totalCPU = builder.totalCPU;
        this.totalGPU = builder.totalGPU;
        this.totalMemory = builder.totalMemory;
        this.totalTasks = builder.totalTasks;
        this.userIDs = builder.userIDs;
        this.userNumber = builder.userNumber;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static NodeViewMetric create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return CPUUsageRate
     */
    public String getCPUUsageRate() {
        return this.CPUUsageRate;
    }

    /**
     * @return createdTime
     */
    public String getCreatedTime() {
        return this.createdTime;
    }

    /**
     * @return diskReadRate
     */
    public String getDiskReadRate() {
        return this.diskReadRate;
    }

    /**
     * @return diskWriteRate
     */
    public String getDiskWriteRate() {
        return this.diskWriteRate;
    }

    /**
     * @return GPUType
     */
    public String getGPUType() {
        return this.GPUType;
    }

    /**
     * @return machineGroupID
     */
    public String getMachineGroupID() {
        return this.machineGroupID;
    }

    /**
     * @return memoryUsageRate
     */
    public String getMemoryUsageRate() {
        return this.memoryUsageRate;
    }

    /**
     * @return networkInputRate
     */
    public String getNetworkInputRate() {
        return this.networkInputRate;
    }

    /**
     * @return networkOutputRate
     */
    public String getNetworkOutputRate() {
        return this.networkOutputRate;
    }

    /**
     * @return nodeID
     */
    public String getNodeID() {
        return this.nodeID;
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
     * @return requestCPU
     */
    public Long getRequestCPU() {
        return this.requestCPU;
    }

    /**
     * @return requestGPU
     */
    public Long getRequestGPU() {
        return this.requestGPU;
    }

    /**
     * @return requestMemory
     */
    public Long getRequestMemory() {
        return this.requestMemory;
    }

    /**
     * @return taskIdMap
     */
    public java.util.Map<String, ?> getTaskIdMap() {
        return this.taskIdMap;
    }

    /**
     * @return totalCPU
     */
    public Long getTotalCPU() {
        return this.totalCPU;
    }

    /**
     * @return totalGPU
     */
    public Long getTotalGPU() {
        return this.totalGPU;
    }

    /**
     * @return totalMemory
     */
    public Long getTotalMemory() {
        return this.totalMemory;
    }

    /**
     * @return totalTasks
     */
    public Long getTotalTasks() {
        return this.totalTasks;
    }

    /**
     * @return userIDs
     */
    public java.util.List<String> getUserIDs() {
        return this.userIDs;
    }

    /**
     * @return userNumber
     */
    public String getUserNumber() {
        return this.userNumber;
    }

    public static final class Builder {
        private String CPUUsageRate; 
        private String createdTime; 
        private String diskReadRate; 
        private String diskWriteRate; 
        private String GPUType; 
        private String machineGroupID; 
        private String memoryUsageRate; 
        private String networkInputRate; 
        private String networkOutputRate; 
        private String nodeID; 
        private String nodeStatus; 
        private String nodeType; 
        private Long requestCPU; 
        private Long requestGPU; 
        private Long requestMemory; 
        private java.util.Map<String, ?> taskIdMap; 
        private Long totalCPU; 
        private Long totalGPU; 
        private Long totalMemory; 
        private Long totalTasks; 
        private java.util.List<String> userIDs; 
        private String userNumber; 

        private Builder() {
        } 

        private Builder(NodeViewMetric model) {
            this.CPUUsageRate = model.CPUUsageRate;
            this.createdTime = model.createdTime;
            this.diskReadRate = model.diskReadRate;
            this.diskWriteRate = model.diskWriteRate;
            this.GPUType = model.GPUType;
            this.machineGroupID = model.machineGroupID;
            this.memoryUsageRate = model.memoryUsageRate;
            this.networkInputRate = model.networkInputRate;
            this.networkOutputRate = model.networkOutputRate;
            this.nodeID = model.nodeID;
            this.nodeStatus = model.nodeStatus;
            this.nodeType = model.nodeType;
            this.requestCPU = model.requestCPU;
            this.requestGPU = model.requestGPU;
            this.requestMemory = model.requestMemory;
            this.taskIdMap = model.taskIdMap;
            this.totalCPU = model.totalCPU;
            this.totalGPU = model.totalGPU;
            this.totalMemory = model.totalMemory;
            this.totalTasks = model.totalTasks;
            this.userIDs = model.userIDs;
            this.userNumber = model.userNumber;
        } 

        /**
         * <p>The CPU utilization.</p>
         * 
         * <strong>example:</strong>
         * <p>59</p>
         */
        public Builder CPUUsageRate(String CPUUsageRate) {
            this.CPUUsageRate = CPUUsageRate;
            return this;
        }

        /**
         * <p>The node import time.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-08-25T15:20:56Z</p>
         */
        public Builder createdTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }

        /**
         * <p>The disk read rate.</p>
         * 
         * <strong>example:</strong>
         * <p>22</p>
         */
        public Builder diskReadRate(String diskReadRate) {
            this.diskReadRate = diskReadRate;
            return this;
        }

        /**
         * <p>The disk write rate.</p>
         * 
         * <strong>example:</strong>
         * <p>22</p>
         */
        public Builder diskWriteRate(String diskWriteRate) {
            this.diskWriteRate = diskWriteRate;
            return this;
        }

        /**
         * <p>The GPU model.</p>
         * 
         * <strong>example:</strong>
         * <p>V100</p>
         */
        public Builder GPUType(String GPUType) {
            this.GPUType = GPUType;
            return this;
        }

        /**
         * <p>The machine group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mg1</p>
         */
        public Builder machineGroupID(String machineGroupID) {
            this.machineGroupID = machineGroupID;
            return this;
        }

        /**
         * <p>The memory utilization.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder memoryUsageRate(String memoryUsageRate) {
            this.memoryUsageRate = memoryUsageRate;
            return this;
        }

        /**
         * <p>The network inbound rate.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder networkInputRate(String networkInputRate) {
            this.networkInputRate = networkInputRate;
            return this;
        }

        /**
         * <p>The network outbound rate.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder networkOutputRate(String networkOutputRate) {
            this.networkOutputRate = networkOutputRate;
            return this;
        }

        /**
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>-i121212node</p>
         */
        public Builder nodeID(String nodeID) {
            this.nodeID = nodeID;
            return this;
        }

        /**
         * <p>The node status.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        public Builder nodeStatus(String nodeStatus) {
            this.nodeStatus = nodeStatus;
            return this;
        }

        /**
         * <p>The GPU type.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.g6.large</p>
         */
        public Builder nodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }

        /**
         * <p>The requested CPU.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder requestCPU(Long requestCPU) {
            this.requestCPU = requestCPU;
            return this;
        }

        /**
         * <p>The requested GPU.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder requestGPU(Long requestGPU) {
            this.requestGPU = requestGPU;
            return this;
        }

        /**
         * <p>The requested memory.</p>
         * 
         * <strong>example:</strong>
         * <p>102400000</p>
         */
        public Builder requestMemory(Long requestMemory) {
            this.requestMemory = requestMemory;
            return this;
        }

        /**
         * <p>The node tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;dlc&quot;:[&quot;dlcbt6j2b52k8b7v&quot;,&quot;dlc9ua96ri1kzj54&quot;],&quot;dsw&quot;:[&quot;dsw-16132&quot;]}</p>
         */
        public Builder taskIdMap(java.util.Map<String, ?> taskIdMap) {
            this.taskIdMap = taskIdMap;
            return this;
        }

        /**
         * <p>The total CPU.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder totalCPU(Long totalCPU) {
            this.totalCPU = totalCPU;
            return this;
        }

        /**
         * <p>The total GPU.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalGPU(Long totalGPU) {
            this.totalGPU = totalGPU;
            return this;
        }

        /**
         * <p>The total memory.</p>
         * 
         * <strong>example:</strong>
         * <p>10240</p>
         */
        public Builder totalMemory(Long totalMemory) {
            this.totalMemory = totalMemory;
            return this;
        }

        /**
         * <p>The total number of node tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalTasks(Long totalTasks) {
            this.totalTasks = totalTasks;
            return this;
        }

        /**
         * <p>The user list.</p>
         */
        public Builder userIDs(java.util.List<String> userIDs) {
            this.userIDs = userIDs;
            return this;
        }

        /**
         * <p>The total number of users.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder userNumber(String userNumber) {
            this.userNumber = userNumber;
            return this;
        }

        public NodeViewMetric build() {
            return new NodeViewMetric(this);
        } 

    } 

}
