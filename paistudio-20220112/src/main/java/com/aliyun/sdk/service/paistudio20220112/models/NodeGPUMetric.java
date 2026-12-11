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
 * {@link NodeGPUMetric} extends {@link TeaModel}
 *
 * <p>NodeGPUMetric</p>
 */
public class NodeGPUMetric extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AcceleratorType")
    private String acceleratorType;

    @com.aliyun.core.annotation.NameInMap("GPUCount")
    private Integer GPUCount;

    @com.aliyun.core.annotation.NameInMap("GPUMetrics")
    private java.util.List<GPUMetric> GPUMetrics;

    @com.aliyun.core.annotation.NameInMap("GPUType")
    private String GPUType;

    @com.aliyun.core.annotation.NameInMap("HyperNodeName")
    private String hyperNodeName;

    @com.aliyun.core.annotation.NameInMap("HyperNodeType")
    private String hyperNodeType;

    @com.aliyun.core.annotation.NameInMap("MemoryUtil")
    private Float memoryUtil;

    @com.aliyun.core.annotation.NameInMap("NodeId")
    private String nodeId;

    @com.aliyun.core.annotation.NameInMap("NodeName")
    private String nodeName;

    @com.aliyun.core.annotation.NameInMap("NodeType")
    private String nodeType;

    @com.aliyun.core.annotation.NameInMap("PodNum")
    private Integer podNum;

    @com.aliyun.core.annotation.NameInMap("TotalMemory")
    private Float totalMemory;

    @com.aliyun.core.annotation.NameInMap("UsedMemory")
    private Float usedMemory;

    private NodeGPUMetric(Builder builder) {
        this.acceleratorType = builder.acceleratorType;
        this.GPUCount = builder.GPUCount;
        this.GPUMetrics = builder.GPUMetrics;
        this.GPUType = builder.GPUType;
        this.hyperNodeName = builder.hyperNodeName;
        this.hyperNodeType = builder.hyperNodeType;
        this.memoryUtil = builder.memoryUtil;
        this.nodeId = builder.nodeId;
        this.nodeName = builder.nodeName;
        this.nodeType = builder.nodeType;
        this.podNum = builder.podNum;
        this.totalMemory = builder.totalMemory;
        this.usedMemory = builder.usedMemory;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static NodeGPUMetric create() {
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
     * @return GPUCount
     */
    public Integer getGPUCount() {
        return this.GPUCount;
    }

    /**
     * @return GPUMetrics
     */
    public java.util.List<GPUMetric> getGPUMetrics() {
        return this.GPUMetrics;
    }

    /**
     * @return GPUType
     */
    public String getGPUType() {
        return this.GPUType;
    }

    /**
     * @return hyperNodeName
     */
    public String getHyperNodeName() {
        return this.hyperNodeName;
    }

    /**
     * @return hyperNodeType
     */
    public String getHyperNodeType() {
        return this.hyperNodeType;
    }

    /**
     * @return memoryUtil
     */
    public Float getMemoryUtil() {
        return this.memoryUtil;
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
     * @return nodeType
     */
    public String getNodeType() {
        return this.nodeType;
    }

    /**
     * @return podNum
     */
    public Integer getPodNum() {
        return this.podNum;
    }

    /**
     * @return totalMemory
     */
    public Float getTotalMemory() {
        return this.totalMemory;
    }

    /**
     * @return usedMemory
     */
    public Float getUsedMemory() {
        return this.usedMemory;
    }

    public static final class Builder {
        private String acceleratorType; 
        private Integer GPUCount; 
        private java.util.List<GPUMetric> GPUMetrics; 
        private String GPUType; 
        private String hyperNodeName; 
        private String hyperNodeType; 
        private Float memoryUtil; 
        private String nodeId; 
        private String nodeName; 
        private String nodeType; 
        private Integer podNum; 
        private Float totalMemory; 
        private Float usedMemory; 

        private Builder() {
        } 

        private Builder(NodeGPUMetric model) {
            this.acceleratorType = model.acceleratorType;
            this.GPUCount = model.GPUCount;
            this.GPUMetrics = model.GPUMetrics;
            this.GPUType = model.GPUType;
            this.hyperNodeName = model.hyperNodeName;
            this.hyperNodeType = model.hyperNodeType;
            this.memoryUtil = model.memoryUtil;
            this.nodeId = model.nodeId;
            this.nodeName = model.nodeName;
            this.nodeType = model.nodeType;
            this.podNum = model.podNum;
            this.totalMemory = model.totalMemory;
            this.usedMemory = model.usedMemory;
        } 

        /**
         * <p>The accelerator type.</p>
         * 
         * <strong>example:</strong>
         * <p>GPU</p>
         */
        public Builder acceleratorType(String acceleratorType) {
            this.acceleratorType = acceleratorType;
            return this;
        }

        /**
         * <p>The number of GPUs.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder GPUCount(Integer GPUCount) {
            this.GPUCount = GPUCount;
            return this;
        }

        /**
         * <p>The GPU metrics.</p>
         */
        public Builder GPUMetrics(java.util.List<GPUMetric> GPUMetrics) {
            this.GPUMetrics = GPUMetrics;
            return this;
        }

        /**
         * <p>The GPU type.</p>
         * 
         * <strong>example:</strong>
         * <p>V100</p>
         */
        public Builder GPUType(String GPUType) {
            this.GPUType = GPUType;
            return this;
        }

        /**
         * <p>The hypernode name.</p>
         * 
         * <strong>example:</strong>
         * <p>lingjrev4snwupny-mggap81z7lkpz11q-hyper</p>
         */
        public Builder hyperNodeName(String hyperNodeName) {
            this.hyperNodeName = hyperNodeName;
            return this;
        }

        /**
         * <p>The hypernode specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>ml.abc.def</p>
         */
        public Builder hyperNodeType(String hyperNodeType) {
            this.hyperNodeType = hyperNodeType;
            return this;
        }

        /**
         * <p>The memory utilization.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder memoryUtil(Float memoryUtil) {
            this.memoryUtil = memoryUtil;
            return this;
        }

        /**
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>lingj19q90jp66nq-mg1a2kc92f9nn8yd-20</p>
         */
        public Builder nodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }

        /**
         * <p>The node name.</p>
         * 
         * <strong>example:</strong>
         * <p>lingjrev4snwupny-mggap81z7lkpz11q-33</p>
         */
        public Builder nodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }

        /**
         * <p>The node type.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.c8i.xlarge</p>
         */
        public Builder nodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }

        /**
         * <p>The number of pods on the node.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder podNum(Integer podNum) {
            this.podNum = podNum;
            return this;
        }

        /**
         * <p>The total memory.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        public Builder totalMemory(Float totalMemory) {
            this.totalMemory = totalMemory;
            return this;
        }

        /**
         * <p>The used memory.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder usedMemory(Float usedMemory) {
            this.usedMemory = usedMemory;
            return this;
        }

        public NodeGPUMetric build() {
            return new NodeGPUMetric(this);
        } 

    } 

}
