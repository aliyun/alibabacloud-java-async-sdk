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
 * {@link InstanceType} extends {@link TeaModel}
 *
 * <p>InstanceType</p>
 */
public class InstanceType extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CpuArchitecture")
    private String cpuArchitecture;

    @com.aliyun.core.annotation.NameInMap("CpuCore")
    private Integer cpuCore;

    @com.aliyun.core.annotation.NameInMap("InstanceCategory")
    private String instanceCategory;

    @com.aliyun.core.annotation.NameInMap("InstanceType")
    private String instanceType;

    @com.aliyun.core.annotation.NameInMap("InstanceTypeFamily")
    private String instanceTypeFamily;

    @com.aliyun.core.annotation.NameInMap("LocalStorageAmount")
    private Integer localStorageAmount;

    @com.aliyun.core.annotation.NameInMap("LocalStorageCapacity")
    private Long localStorageCapacity;

    @com.aliyun.core.annotation.NameInMap("ModifyType")
    private String modifyType;

    @com.aliyun.core.annotation.NameInMap("Optimized")
    private Boolean optimized;

    private InstanceType(Builder builder) {
        this.cpuArchitecture = builder.cpuArchitecture;
        this.cpuCore = builder.cpuCore;
        this.instanceCategory = builder.instanceCategory;
        this.instanceType = builder.instanceType;
        this.instanceTypeFamily = builder.instanceTypeFamily;
        this.localStorageAmount = builder.localStorageAmount;
        this.localStorageCapacity = builder.localStorageCapacity;
        this.modifyType = builder.modifyType;
        this.optimized = builder.optimized;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InstanceType create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cpuArchitecture
     */
    public String getCpuArchitecture() {
        return this.cpuArchitecture;
    }

    /**
     * @return cpuCore
     */
    public Integer getCpuCore() {
        return this.cpuCore;
    }

    /**
     * @return instanceCategory
     */
    public String getInstanceCategory() {
        return this.instanceCategory;
    }

    /**
     * @return instanceType
     */
    public String getInstanceType() {
        return this.instanceType;
    }

    /**
     * @return instanceTypeFamily
     */
    public String getInstanceTypeFamily() {
        return this.instanceTypeFamily;
    }

    /**
     * @return localStorageAmount
     */
    public Integer getLocalStorageAmount() {
        return this.localStorageAmount;
    }

    /**
     * @return localStorageCapacity
     */
    public Long getLocalStorageCapacity() {
        return this.localStorageCapacity;
    }

    /**
     * @return modifyType
     */
    public String getModifyType() {
        return this.modifyType;
    }

    /**
     * @return optimized
     */
    public Boolean getOptimized() {
        return this.optimized;
    }

    public static final class Builder {
        private String cpuArchitecture; 
        private Integer cpuCore; 
        private String instanceCategory; 
        private String instanceType; 
        private String instanceTypeFamily; 
        private Integer localStorageAmount; 
        private Long localStorageCapacity; 
        private String modifyType; 
        private Boolean optimized; 

        private Builder() {
        } 

        private Builder(InstanceType model) {
            this.cpuArchitecture = model.cpuArchitecture;
            this.cpuCore = model.cpuCore;
            this.instanceCategory = model.instanceCategory;
            this.instanceType = model.instanceType;
            this.instanceTypeFamily = model.instanceTypeFamily;
            this.localStorageAmount = model.localStorageAmount;
            this.localStorageCapacity = model.localStorageCapacity;
            this.modifyType = model.modifyType;
            this.optimized = model.optimized;
        } 

        /**
         * <p>The CPU architecture. Valid values:</p>
         * <ul>
         * <li>X86: x86 architecture.</li>
         * <li>ARM: ARM architecture.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>X86</p>
         */
        public Builder cpuArchitecture(String cpuArchitecture) {
            this.cpuArchitecture = cpuArchitecture;
            return this;
        }

        /**
         * <p>The number of vCPU cores.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder cpuCore(Integer cpuCore) {
            this.cpuCore = cpuCore;
            return this;
        }

        /**
         * <p>The instance type category. Valid values:</p>
         * <ul>
         * <li>General-purpose: General-purpose.</li>
         * <li>Compute-optimized: Compute-optimized.</li>
         * <li>Memory-optimized: Memory-optimized.</li>
         * <li>Big data: Big data.</li>
         * <li>Local SSDs: Local SSD.</li>
         * <li>High Clock Speed: High frequency.</li>
         * <li>Enhanced: Enhanced.</li>
         * <li>Shared: Shared.</li>
         * <li>Compute-optimized with GPU: GPU computing.</li>
         * <li>Visual Compute-optimized: Visual compute-optimized.</li>
         * <li>Heterogeneous Service: Heterogeneous service.</li>
         * <li>Compute-optimized with FPGA: FPGA-accelerated compute-optimized.</li>
         * <li>Compute-optimized with NPU: NPU-accelerated compute-optimized.</li>
         * <li>ECS Bare Metal: Elastic Compute Service Bare Metal Server.</li>
         * <li>Super Computing Cluster: Super Computing Cluster.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Compute-optimized</p>
         */
        public Builder instanceCategory(String instanceCategory) {
            this.instanceCategory = instanceCategory;
            return this;
        }

        /**
         * <p>The ECS instance type. For more information, see ECS <a href="https://help.aliyun.com/document_detail/25378.html">instance families</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.g6.large</p>
         */
        public Builder instanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }

        /**
         * <p>The instance type family to which the instance type belongs. For valid values, see the ECS documentation <a href="https://help.aliyun.com/document_detail/25621.html">DescribeInstanceTypeFamilies</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.g6</p>
         */
        public Builder instanceTypeFamily(String instanceTypeFamily) {
            this.instanceTypeFamily = instanceTypeFamily;
            return this;
        }

        /**
         * <p>The number of local disks attached to the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        public Builder localStorageAmount(Integer localStorageAmount) {
            this.localStorageAmount = localStorageAmount;
            return this;
        }

        /**
         * <p>The capacity of a single local disk attached to the instance. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        public Builder localStorageCapacity(Long localStorageCapacity) {
            this.localStorageCapacity = localStorageCapacity;
            return this;
        }

        /**
         * <p>The modification type of the instance type compared to the original instance type. A value of UPGRADE indicates an upgrade, and a value of DOWNGRADE indicates a downgrade.</p>
         * 
         * <strong>example:</strong>
         * <p>UPGRADE</p>
         */
        public Builder modifyType(String modifyType) {
            this.modifyType = modifyType;
            return this;
        }

        /**
         * <p>Specifies whether the instance type is I/O optimized. Valid values:</p>
         * <ul>
         * <li>true: I/O optimized.</li>
         * <li>false: Not I/O optimized.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder optimized(Boolean optimized) {
            this.optimized = optimized;
            return this;
        }

        public InstanceType build() {
            return new InstanceType(this);
        } 

    } 

}
