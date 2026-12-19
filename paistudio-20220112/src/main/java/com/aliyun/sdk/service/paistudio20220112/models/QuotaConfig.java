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
 * {@link QuotaConfig} extends {@link TeaModel}
 *
 * <p>QuotaConfig</p>
 */
public class QuotaConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ACS")
    private ACS ACS;

    @com.aliyun.core.annotation.NameInMap("ClusterId")
    private String clusterId;

    @com.aliyun.core.annotation.NameInMap("ControlPlaneClusterId")
    private String controlPlaneClusterId;

    @com.aliyun.core.annotation.NameInMap("DefaultGPUDriver")
    private String defaultGPUDriver;

    @com.aliyun.core.annotation.NameInMap("EnableGPUShare")
    private Boolean enableGPUShare;

    @com.aliyun.core.annotation.NameInMap("EnablePreemptSubquotaWorkloads")
    private Boolean enablePreemptSubquotaWorkloads;

    @com.aliyun.core.annotation.NameInMap("EnableSelfQuotaPreemption")
    private Boolean enableSelfQuotaPreemption;

    @com.aliyun.core.annotation.NameInMap("EnableSubQuotaPreemption")
    private Boolean enableSubQuotaPreemption;

    @com.aliyun.core.annotation.NameInMap("EniCacheConfig")
    private EniCacheConfig eniCacheConfig;

    @com.aliyun.core.annotation.NameInMap("IsEncryptedResource")
    private Boolean isEncryptedResource;

    @com.aliyun.core.annotation.NameInMap("NodeBindingModes")
    private java.util.List<String> nodeBindingModes;

    @com.aliyun.core.annotation.NameInMap("NonBlockingScheduleConfig")
    private NonBlockingScheduleConfig nonBlockingScheduleConfig;

    @com.aliyun.core.annotation.NameInMap("OversoldUsageConfig")
    private OversoldUsageConfig oversoldUsageConfig;

    @com.aliyun.core.annotation.NameInMap("ResourceSpecs")
    private java.util.List<WorkspaceSpecs> resourceSpecs;

    @com.aliyun.core.annotation.NameInMap("SandboxCacheConfig")
    private SandboxCacheConfig sandboxCacheConfig;

    @com.aliyun.core.annotation.NameInMap("SelfQuotaPreemptionConfig")
    private SelfQuotaPreemptionConfig selfQuotaPreemptionConfig;

    @com.aliyun.core.annotation.NameInMap("SubQuotaPreemptionConfig")
    private SubQuotaPreemptionConfig subQuotaPreemptionConfig;

    @com.aliyun.core.annotation.NameInMap("SupportGPUDrivers")
    private java.util.List<String> supportGPUDrivers;

    @com.aliyun.core.annotation.NameInMap("SupportRDMA")
    private Boolean supportRDMA;

    @com.aliyun.core.annotation.NameInMap("UseCase")
    private String useCase;

    @com.aliyun.core.annotation.NameInMap("UserVpc")
    private UserVpc userVpc;

    @com.aliyun.core.annotation.NameInMap("WorkloadTypes")
    private java.util.List<String> workloadTypes;

    private QuotaConfig(Builder builder) {
        this.ACS = builder.ACS;
        this.clusterId = builder.clusterId;
        this.controlPlaneClusterId = builder.controlPlaneClusterId;
        this.defaultGPUDriver = builder.defaultGPUDriver;
        this.enableGPUShare = builder.enableGPUShare;
        this.enablePreemptSubquotaWorkloads = builder.enablePreemptSubquotaWorkloads;
        this.enableSelfQuotaPreemption = builder.enableSelfQuotaPreemption;
        this.enableSubQuotaPreemption = builder.enableSubQuotaPreemption;
        this.eniCacheConfig = builder.eniCacheConfig;
        this.isEncryptedResource = builder.isEncryptedResource;
        this.nodeBindingModes = builder.nodeBindingModes;
        this.nonBlockingScheduleConfig = builder.nonBlockingScheduleConfig;
        this.oversoldUsageConfig = builder.oversoldUsageConfig;
        this.resourceSpecs = builder.resourceSpecs;
        this.sandboxCacheConfig = builder.sandboxCacheConfig;
        this.selfQuotaPreemptionConfig = builder.selfQuotaPreemptionConfig;
        this.subQuotaPreemptionConfig = builder.subQuotaPreemptionConfig;
        this.supportGPUDrivers = builder.supportGPUDrivers;
        this.supportRDMA = builder.supportRDMA;
        this.useCase = builder.useCase;
        this.userVpc = builder.userVpc;
        this.workloadTypes = builder.workloadTypes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QuotaConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ACS
     */
    public ACS getACS() {
        return this.ACS;
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return controlPlaneClusterId
     */
    public String getControlPlaneClusterId() {
        return this.controlPlaneClusterId;
    }

    /**
     * @return defaultGPUDriver
     */
    public String getDefaultGPUDriver() {
        return this.defaultGPUDriver;
    }

    /**
     * @return enableGPUShare
     */
    public Boolean getEnableGPUShare() {
        return this.enableGPUShare;
    }

    /**
     * @return enablePreemptSubquotaWorkloads
     */
    public Boolean getEnablePreemptSubquotaWorkloads() {
        return this.enablePreemptSubquotaWorkloads;
    }

    /**
     * @return enableSelfQuotaPreemption
     */
    public Boolean getEnableSelfQuotaPreemption() {
        return this.enableSelfQuotaPreemption;
    }

    /**
     * @return enableSubQuotaPreemption
     */
    public Boolean getEnableSubQuotaPreemption() {
        return this.enableSubQuotaPreemption;
    }

    /**
     * @return eniCacheConfig
     */
    public EniCacheConfig getEniCacheConfig() {
        return this.eniCacheConfig;
    }

    /**
     * @return isEncryptedResource
     */
    public Boolean getIsEncryptedResource() {
        return this.isEncryptedResource;
    }

    /**
     * @return nodeBindingModes
     */
    public java.util.List<String> getNodeBindingModes() {
        return this.nodeBindingModes;
    }

    /**
     * @return nonBlockingScheduleConfig
     */
    public NonBlockingScheduleConfig getNonBlockingScheduleConfig() {
        return this.nonBlockingScheduleConfig;
    }

    /**
     * @return oversoldUsageConfig
     */
    public OversoldUsageConfig getOversoldUsageConfig() {
        return this.oversoldUsageConfig;
    }

    /**
     * @return resourceSpecs
     */
    public java.util.List<WorkspaceSpecs> getResourceSpecs() {
        return this.resourceSpecs;
    }

    /**
     * @return sandboxCacheConfig
     */
    public SandboxCacheConfig getSandboxCacheConfig() {
        return this.sandboxCacheConfig;
    }

    /**
     * @return selfQuotaPreemptionConfig
     */
    public SelfQuotaPreemptionConfig getSelfQuotaPreemptionConfig() {
        return this.selfQuotaPreemptionConfig;
    }

    /**
     * @return subQuotaPreemptionConfig
     */
    public SubQuotaPreemptionConfig getSubQuotaPreemptionConfig() {
        return this.subQuotaPreemptionConfig;
    }

    /**
     * @return supportGPUDrivers
     */
    public java.util.List<String> getSupportGPUDrivers() {
        return this.supportGPUDrivers;
    }

    /**
     * @return supportRDMA
     */
    public Boolean getSupportRDMA() {
        return this.supportRDMA;
    }

    /**
     * @return useCase
     */
    public String getUseCase() {
        return this.useCase;
    }

    /**
     * @return userVpc
     */
    public UserVpc getUserVpc() {
        return this.userVpc;
    }

    /**
     * @return workloadTypes
     */
    public java.util.List<String> getWorkloadTypes() {
        return this.workloadTypes;
    }

    public static final class Builder {
        private ACS ACS; 
        private String clusterId; 
        private String controlPlaneClusterId; 
        private String defaultGPUDriver; 
        private Boolean enableGPUShare; 
        private Boolean enablePreemptSubquotaWorkloads; 
        private Boolean enableSelfQuotaPreemption; 
        private Boolean enableSubQuotaPreemption; 
        private EniCacheConfig eniCacheConfig; 
        private Boolean isEncryptedResource; 
        private java.util.List<String> nodeBindingModes; 
        private NonBlockingScheduleConfig nonBlockingScheduleConfig; 
        private OversoldUsageConfig oversoldUsageConfig; 
        private java.util.List<WorkspaceSpecs> resourceSpecs; 
        private SandboxCacheConfig sandboxCacheConfig; 
        private SelfQuotaPreemptionConfig selfQuotaPreemptionConfig; 
        private SubQuotaPreemptionConfig subQuotaPreemptionConfig; 
        private java.util.List<String> supportGPUDrivers; 
        private Boolean supportRDMA; 
        private String useCase; 
        private UserVpc userVpc; 
        private java.util.List<String> workloadTypes; 

        private Builder() {
        } 

        private Builder(QuotaConfig model) {
            this.ACS = model.ACS;
            this.clusterId = model.clusterId;
            this.controlPlaneClusterId = model.controlPlaneClusterId;
            this.defaultGPUDriver = model.defaultGPUDriver;
            this.enableGPUShare = model.enableGPUShare;
            this.enablePreemptSubquotaWorkloads = model.enablePreemptSubquotaWorkloads;
            this.enableSelfQuotaPreemption = model.enableSelfQuotaPreemption;
            this.enableSubQuotaPreemption = model.enableSubQuotaPreemption;
            this.eniCacheConfig = model.eniCacheConfig;
            this.isEncryptedResource = model.isEncryptedResource;
            this.nodeBindingModes = model.nodeBindingModes;
            this.nonBlockingScheduleConfig = model.nonBlockingScheduleConfig;
            this.oversoldUsageConfig = model.oversoldUsageConfig;
            this.resourceSpecs = model.resourceSpecs;
            this.sandboxCacheConfig = model.sandboxCacheConfig;
            this.selfQuotaPreemptionConfig = model.selfQuotaPreemptionConfig;
            this.subQuotaPreemptionConfig = model.subQuotaPreemptionConfig;
            this.supportGPUDrivers = model.supportGPUDrivers;
            this.supportRDMA = model.supportRDMA;
            this.useCase = model.useCase;
            this.userVpc = model.userVpc;
            this.workloadTypes = model.workloadTypes;
        } 

        /**
         * <p>The ACS-related configuration.</p>
         */
        public Builder ACS(ACS ACS) {
            this.ACS = ACS;
            return this;
        }

        /**
         * <p>The cluster ID of the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>ceeb3724255364***</p>
         */
        public Builder clusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The control plane cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ceeb3724255364***</p>
         */
        public Builder controlPlaneClusterId(String controlPlaneClusterId) {
            this.controlPlaneClusterId = controlPlaneClusterId;
            return this;
        }

        /**
         * <p>The default GPU driver version of the resource quota.</p>
         * 
         * <strong>example:</strong>
         * <p>470.199.02</p>
         */
        public Builder defaultGPUDriver(String defaultGPUDriver) {
            this.defaultGPUDriver = defaultGPUDriver;
            return this;
        }

        /**
         * <p>Specifies whether GPU sharing is enabled.</p>
         */
        public Builder enableGPUShare(Boolean enableGPUShare) {
            this.enableGPUShare = enableGPUShare;
            return this;
        }

        /**
         * <p>Specifies whether sub-quota resources can be preempted.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enablePreemptSubquotaWorkloads(Boolean enablePreemptSubquotaWorkloads) {
            this.enablePreemptSubquotaWorkloads = enablePreemptSubquotaWorkloads;
            return this;
        }

        /**
         * <p>Specifies whether self-quota guaranteed resource preemption is enabled.</p>
         */
        public Builder enableSelfQuotaPreemption(Boolean enableSelfQuotaPreemption) {
            this.enableSelfQuotaPreemption = enableSelfQuotaPreemption;
            return this;
        }

        /**
         * <p>Specifies whether sub-quota resources can be preempted.</p>
         */
        public Builder enableSubQuotaPreemption(Boolean enableSubQuotaPreemption) {
            this.enableSubQuotaPreemption = enableSubQuotaPreemption;
            return this;
        }

        /**
         * <p>The elastic network interface controller (NIC) cache configuration.</p>
         */
        public Builder eniCacheConfig(EniCacheConfig eniCacheConfig) {
            this.eniCacheConfig = eniCacheConfig;
            return this;
        }

        /**
         * <p>Specifies whether the resource is encrypted.</p>
         * 
         * <strong>example:</strong>
         * <p>False</p>
         */
        public Builder isEncryptedResource(Boolean isEncryptedResource) {
            this.isEncryptedResource = isEncryptedResource;
            return this;
        }

        /**
         * NodeBindingModes.
         */
        public Builder nodeBindingModes(java.util.List<String> nodeBindingModes) {
            this.nodeBindingModes = nodeBindingModes;
            return this;
        }

        /**
         * NonBlockingScheduleConfig.
         */
        public Builder nonBlockingScheduleConfig(NonBlockingScheduleConfig nonBlockingScheduleConfig) {
            this.nonBlockingScheduleConfig = nonBlockingScheduleConfig;
            return this;
        }

        /**
         * <p>The oversold resource usage configuration.</p>
         */
        public Builder oversoldUsageConfig(OversoldUsageConfig oversoldUsageConfig) {
            this.oversoldUsageConfig = oversoldUsageConfig;
            return this;
        }

        /**
         * <p>The resource specification templates.</p>
         */
        public Builder resourceSpecs(java.util.List<WorkspaceSpecs> resourceSpecs) {
            this.resourceSpecs = resourceSpecs;
            return this;
        }

        /**
         * <p>The sandbox cache configuration.</p>
         */
        public Builder sandboxCacheConfig(SandboxCacheConfig sandboxCacheConfig) {
            this.sandboxCacheConfig = sandboxCacheConfig;
            return this;
        }

        /**
         * <p>The self-quota preemption configuration.</p>
         */
        public Builder selfQuotaPreemptionConfig(SelfQuotaPreemptionConfig selfQuotaPreemptionConfig) {
            this.selfQuotaPreemptionConfig = selfQuotaPreemptionConfig;
            return this;
        }

        /**
         * <p>The sub-quota task preemption configuration.</p>
         */
        public Builder subQuotaPreemptionConfig(SubQuotaPreemptionConfig subQuotaPreemptionConfig) {
            this.subQuotaPreemptionConfig = subQuotaPreemptionConfig;
            return this;
        }

        /**
         * <p>The GPU driver versions supported by the resource quota.</p>
         */
        public Builder supportGPUDrivers(java.util.List<String> supportGPUDrivers) {
            this.supportGPUDrivers = supportGPUDrivers;
            return this;
        }

        /**
         * <p>Specifies whether RDMA is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder supportRDMA(Boolean supportRDMA) {
            this.supportRDMA = supportRDMA;
            return this;
        }

        /**
         * <p>The usage scenarios of the resource quota.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        public Builder useCase(String useCase) {
            this.useCase = useCase;
            return this;
        }

        /**
         * <p>The user VPC information.</p>
         */
        public Builder userVpc(UserVpc userVpc) {
            this.userVpc = userVpc;
            return this;
        }

        /**
         * <p>The workload types supported by the quota.</p>
         */
        public Builder workloadTypes(java.util.List<String> workloadTypes) {
            this.workloadTypes = workloadTypes;
            return this;
        }

        public QuotaConfig build() {
            return new QuotaConfig(this);
        } 

    } 

}
