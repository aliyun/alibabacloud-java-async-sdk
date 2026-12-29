// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link JobSettings} extends {@link TeaModel}
 *
 * <p>JobSettings</p>
 */
public class JobSettings extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AdvancedSettings")
    private java.util.Map<String, ?> advancedSettings;

    @com.aliyun.core.annotation.NameInMap("AllocateAllRDMADevices")
    private Boolean allocateAllRDMADevices;

    @com.aliyun.core.annotation.NameInMap("AllowUnschedulableNodes")
    private Boolean allowUnschedulableNodes;

    @com.aliyun.core.annotation.NameInMap("BusinessUserId")
    private String businessUserId;

    @com.aliyun.core.annotation.NameInMap("Caller")
    private String caller;

    @com.aliyun.core.annotation.NameInMap("CrossAccountVpcs")
    private java.util.List<UserVpc> crossAccountVpcs;

    @com.aliyun.core.annotation.NameInMap("DataJuicerConfig")
    private DataJuicerConfig dataJuicerConfig;

    @com.aliyun.core.annotation.NameInMap("DisableEcsStockCheck")
    private Boolean disableEcsStockCheck;

    @com.aliyun.core.annotation.NameInMap("Driver")
    private String driver;

    @com.aliyun.core.annotation.NameInMap("ElasticSpotJobMaxRestartTimes")
    private Integer elasticSpotJobMaxRestartTimes;

    @com.aliyun.core.annotation.NameInMap("EnableCPUAffinity")
    private Boolean enableCPUAffinity;

    @com.aliyun.core.annotation.NameInMap("EnableDSWDev")
    private Boolean enableDSWDev;

    @com.aliyun.core.annotation.NameInMap("EnableErrorMonitoringInAIMaster")
    private Boolean enableErrorMonitoringInAIMaster;

    @com.aliyun.core.annotation.NameInMap("EnableIntraJobSSH")
    private Boolean enableIntraJobSSH;

    @com.aliyun.core.annotation.NameInMap("EnableOssAppend")
    private Boolean enableOssAppend;

    @com.aliyun.core.annotation.NameInMap("EnableRDMA")
    private Boolean enableRDMA;

    @com.aliyun.core.annotation.NameInMap("EnableSanityCheck")
    private Boolean enableSanityCheck;

    @com.aliyun.core.annotation.NameInMap("EnableTideResource")
    private Boolean enableTideResource;

    @com.aliyun.core.annotation.NameInMap("ErrorMonitoringArgs")
    private String errorMonitoringArgs;

    @com.aliyun.core.annotation.NameInMap("JobReservedMinutes")
    private Integer jobReservedMinutes;

    @com.aliyun.core.annotation.NameInMap("JobReservedPolicy")
    private String jobReservedPolicy;

    @com.aliyun.core.annotation.NameInMap("ModelConfig")
    private ModelConfig modelConfig;

    @com.aliyun.core.annotation.NameInMap("OversoldType")
    private String oversoldType;

    @com.aliyun.core.annotation.NameInMap("PerfTracker")
    private PerfTracker perfTracker;

    @com.aliyun.core.annotation.NameInMap("PipelineId")
    private String pipelineId;

    @com.aliyun.core.annotation.NameInMap("SanityCheckArgs")
    private String sanityCheckArgs;

    @com.aliyun.core.annotation.NameInMap("Shell")
    private String shell;

    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.Map<String, String> tags;

    @com.aliyun.core.annotation.NameInMap("TerminationGracePeriodSeconds")
    private Long terminationGracePeriodSeconds;

    private JobSettings(Builder builder) {
        this.advancedSettings = builder.advancedSettings;
        this.allocateAllRDMADevices = builder.allocateAllRDMADevices;
        this.allowUnschedulableNodes = builder.allowUnschedulableNodes;
        this.businessUserId = builder.businessUserId;
        this.caller = builder.caller;
        this.crossAccountVpcs = builder.crossAccountVpcs;
        this.dataJuicerConfig = builder.dataJuicerConfig;
        this.disableEcsStockCheck = builder.disableEcsStockCheck;
        this.driver = builder.driver;
        this.elasticSpotJobMaxRestartTimes = builder.elasticSpotJobMaxRestartTimes;
        this.enableCPUAffinity = builder.enableCPUAffinity;
        this.enableDSWDev = builder.enableDSWDev;
        this.enableErrorMonitoringInAIMaster = builder.enableErrorMonitoringInAIMaster;
        this.enableIntraJobSSH = builder.enableIntraJobSSH;
        this.enableOssAppend = builder.enableOssAppend;
        this.enableRDMA = builder.enableRDMA;
        this.enableSanityCheck = builder.enableSanityCheck;
        this.enableTideResource = builder.enableTideResource;
        this.errorMonitoringArgs = builder.errorMonitoringArgs;
        this.jobReservedMinutes = builder.jobReservedMinutes;
        this.jobReservedPolicy = builder.jobReservedPolicy;
        this.modelConfig = builder.modelConfig;
        this.oversoldType = builder.oversoldType;
        this.perfTracker = builder.perfTracker;
        this.pipelineId = builder.pipelineId;
        this.sanityCheckArgs = builder.sanityCheckArgs;
        this.shell = builder.shell;
        this.tags = builder.tags;
        this.terminationGracePeriodSeconds = builder.terminationGracePeriodSeconds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static JobSettings create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return advancedSettings
     */
    public java.util.Map<String, ?> getAdvancedSettings() {
        return this.advancedSettings;
    }

    /**
     * @return allocateAllRDMADevices
     */
    public Boolean getAllocateAllRDMADevices() {
        return this.allocateAllRDMADevices;
    }

    /**
     * @return allowUnschedulableNodes
     */
    public Boolean getAllowUnschedulableNodes() {
        return this.allowUnschedulableNodes;
    }

    /**
     * @return businessUserId
     */
    public String getBusinessUserId() {
        return this.businessUserId;
    }

    /**
     * @return caller
     */
    public String getCaller() {
        return this.caller;
    }

    /**
     * @return crossAccountVpcs
     */
    public java.util.List<UserVpc> getCrossAccountVpcs() {
        return this.crossAccountVpcs;
    }

    /**
     * @return dataJuicerConfig
     */
    public DataJuicerConfig getDataJuicerConfig() {
        return this.dataJuicerConfig;
    }

    /**
     * @return disableEcsStockCheck
     */
    public Boolean getDisableEcsStockCheck() {
        return this.disableEcsStockCheck;
    }

    /**
     * @return driver
     */
    public String getDriver() {
        return this.driver;
    }

    /**
     * @return elasticSpotJobMaxRestartTimes
     */
    public Integer getElasticSpotJobMaxRestartTimes() {
        return this.elasticSpotJobMaxRestartTimes;
    }

    /**
     * @return enableCPUAffinity
     */
    public Boolean getEnableCPUAffinity() {
        return this.enableCPUAffinity;
    }

    /**
     * @return enableDSWDev
     */
    public Boolean getEnableDSWDev() {
        return this.enableDSWDev;
    }

    /**
     * @return enableErrorMonitoringInAIMaster
     */
    public Boolean getEnableErrorMonitoringInAIMaster() {
        return this.enableErrorMonitoringInAIMaster;
    }

    /**
     * @return enableIntraJobSSH
     */
    public Boolean getEnableIntraJobSSH() {
        return this.enableIntraJobSSH;
    }

    /**
     * @return enableOssAppend
     */
    public Boolean getEnableOssAppend() {
        return this.enableOssAppend;
    }

    /**
     * @return enableRDMA
     */
    public Boolean getEnableRDMA() {
        return this.enableRDMA;
    }

    /**
     * @return enableSanityCheck
     */
    public Boolean getEnableSanityCheck() {
        return this.enableSanityCheck;
    }

    /**
     * @return enableTideResource
     */
    public Boolean getEnableTideResource() {
        return this.enableTideResource;
    }

    /**
     * @return errorMonitoringArgs
     */
    public String getErrorMonitoringArgs() {
        return this.errorMonitoringArgs;
    }

    /**
     * @return jobReservedMinutes
     */
    public Integer getJobReservedMinutes() {
        return this.jobReservedMinutes;
    }

    /**
     * @return jobReservedPolicy
     */
    public String getJobReservedPolicy() {
        return this.jobReservedPolicy;
    }

    /**
     * @return modelConfig
     */
    public ModelConfig getModelConfig() {
        return this.modelConfig;
    }

    /**
     * @return oversoldType
     */
    public String getOversoldType() {
        return this.oversoldType;
    }

    /**
     * @return perfTracker
     */
    public PerfTracker getPerfTracker() {
        return this.perfTracker;
    }

    /**
     * @return pipelineId
     */
    public String getPipelineId() {
        return this.pipelineId;
    }

    /**
     * @return sanityCheckArgs
     */
    public String getSanityCheckArgs() {
        return this.sanityCheckArgs;
    }

    /**
     * @return shell
     */
    public String getShell() {
        return this.shell;
    }

    /**
     * @return tags
     */
    public java.util.Map<String, String> getTags() {
        return this.tags;
    }

    /**
     * @return terminationGracePeriodSeconds
     */
    public Long getTerminationGracePeriodSeconds() {
        return this.terminationGracePeriodSeconds;
    }

    public static final class Builder {
        private java.util.Map<String, ?> advancedSettings; 
        private Boolean allocateAllRDMADevices; 
        private Boolean allowUnschedulableNodes; 
        private String businessUserId; 
        private String caller; 
        private java.util.List<UserVpc> crossAccountVpcs; 
        private DataJuicerConfig dataJuicerConfig; 
        private Boolean disableEcsStockCheck; 
        private String driver; 
        private Integer elasticSpotJobMaxRestartTimes; 
        private Boolean enableCPUAffinity; 
        private Boolean enableDSWDev; 
        private Boolean enableErrorMonitoringInAIMaster; 
        private Boolean enableIntraJobSSH; 
        private Boolean enableOssAppend; 
        private Boolean enableRDMA; 
        private Boolean enableSanityCheck; 
        private Boolean enableTideResource; 
        private String errorMonitoringArgs; 
        private Integer jobReservedMinutes; 
        private String jobReservedPolicy; 
        private ModelConfig modelConfig; 
        private String oversoldType; 
        private PerfTracker perfTracker; 
        private String pipelineId; 
        private String sanityCheckArgs; 
        private String shell; 
        private java.util.Map<String, String> tags; 
        private Long terminationGracePeriodSeconds; 

        private Builder() {
        } 

        private Builder(JobSettings model) {
            this.advancedSettings = model.advancedSettings;
            this.allocateAllRDMADevices = model.allocateAllRDMADevices;
            this.allowUnschedulableNodes = model.allowUnschedulableNodes;
            this.businessUserId = model.businessUserId;
            this.caller = model.caller;
            this.crossAccountVpcs = model.crossAccountVpcs;
            this.dataJuicerConfig = model.dataJuicerConfig;
            this.disableEcsStockCheck = model.disableEcsStockCheck;
            this.driver = model.driver;
            this.elasticSpotJobMaxRestartTimes = model.elasticSpotJobMaxRestartTimes;
            this.enableCPUAffinity = model.enableCPUAffinity;
            this.enableDSWDev = model.enableDSWDev;
            this.enableErrorMonitoringInAIMaster = model.enableErrorMonitoringInAIMaster;
            this.enableIntraJobSSH = model.enableIntraJobSSH;
            this.enableOssAppend = model.enableOssAppend;
            this.enableRDMA = model.enableRDMA;
            this.enableSanityCheck = model.enableSanityCheck;
            this.enableTideResource = model.enableTideResource;
            this.errorMonitoringArgs = model.errorMonitoringArgs;
            this.jobReservedMinutes = model.jobReservedMinutes;
            this.jobReservedPolicy = model.jobReservedPolicy;
            this.modelConfig = model.modelConfig;
            this.oversoldType = model.oversoldType;
            this.perfTracker = model.perfTracker;
            this.pipelineId = model.pipelineId;
            this.sanityCheckArgs = model.sanityCheckArgs;
            this.shell = model.shell;
            this.tags = model.tags;
            this.terminationGracePeriodSeconds = model.terminationGracePeriodSeconds;
        } 

        /**
         * <p>The additional advanced parameter settings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;vm.max_map_count&quot;:&quot;262144&quot;}</p>
         */
        public Builder advancedSettings(java.util.Map<String, ?> advancedSettings) {
            this.advancedSettings = advancedSettings;
            return this;
        }

        /**
         * <p>Specifies whether to mount all RDMA network interface controllers (NICs).</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder allocateAllRDMADevices(Boolean allocateAllRDMADevices) {
            this.allocateAllRDMADevices = allocateAllRDMADevices;
            return this;
        }

        /**
         * <p>Specifies whether to allow the job to be scheduled to nodes that are marked as unschedulable or included in the workspace blacklist. When enabled, node status checks are skipped and the corresponding bypass configurations are applied.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder allowUnschedulableNodes(Boolean allowUnschedulableNodes) {
            this.allowUnschedulableNodes = allowUnschedulableNodes;
            return this;
        }

        /**
         * <p>The ID of the business user associated with the job.</p>
         * 
         * <strong>example:</strong>
         * <p>16****</p>
         */
        public Builder businessUserId(String businessUserId) {
            this.businessUserId = businessUserId;
            return this;
        }

        /**
         * <p>The caller.</p>
         * 
         * <strong>example:</strong>
         * <p>SilkFlow</p>
         */
        public Builder caller(String caller) {
            this.caller = caller;
            return this;
        }

        /**
         * <p>The cross-account VPC configuration. Currently, only one VPC is allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *   {
         *     &quot;VpcId&quot;: &quot;vpc-xxx&quot;,
         *     &quot;SwitchId&quot;: &quot;vsw-xxx&quot;,
         *     &quot;SecurityGroupId&quot;: &quot;sg-xxx&quot;,
         *     &quot;RoleChain&quot;: &quot;[{&quot;roleType&quot;:&quot;service&quot;,&quot;roleArn&quot;:&quot;acs:ram::Bailian resource account UID:role/bailiantodlcrole&quot;,&quot;assumeRoleFor&quot;:&quot;Bailian resource account UID&quot;},{&quot;roleType&quot;:&quot;user&quot;,&quot;roleArn&quot;:&quot;acs:ram::Bailian service account UID:role/roletoassumecustomerrole&quot;},{&quot;roleType&quot;:&quot;service&quot;,&quot;roleArn&quot;:&quot;acs:ram::End user UID:role/user-role&quot;,&quot;assumeRoleFor&quot;:&quot;End user UID&quot;}]&quot;,
         *     &quot;ExtendedCIDRs&quot;: [
         *       &quot;192.168.0.0/24&quot;,
         *       &quot;192.168.1.0/24&quot;
         *     ]
         *   }
         * ]</p>
         */
        public Builder crossAccountVpcs(java.util.List<UserVpc> crossAccountVpcs) {
            this.crossAccountVpcs = crossAccountVpcs;
            return this;
        }

        /**
         * <p>The DataJuicer job configuration.</p>
         */
        public Builder dataJuicerConfig(DataJuicerConfig dataJuicerConfig) {
            this.dataJuicerConfig = dataJuicerConfig;
            return this;
        }

        /**
         * <p>Specifies whether to skip the ECS inventory check. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder disableEcsStockCheck(Boolean disableEcsStockCheck) {
            this.disableEcsStockCheck = disableEcsStockCheck;
            return this;
        }

        /**
         * <p>The NVIDIA driver configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>535.54.03</p>
         */
        public Builder driver(String driver) {
            this.driver = driver;
            return this;
        }

        /**
         * <p>The maximum number of restarts for an elastic spot job.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder elasticSpotJobMaxRestartTimes(Integer elasticSpotJobMaxRestartTimes) {
            this.elasticSpotJobMaxRestartTimes = elasticSpotJobMaxRestartTimes;
            return this;
        }

        /**
         * <p>The CPU affinity settings. This setting takes effect only when general-purpose computing subscription resources are used.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableCPUAffinity(Boolean enableCPUAffinity) {
            this.enableCPUAffinity = enableCPUAffinity;
            return this;
        }

        /**
         * <p>Specifies whether to enable the DSW development mode for the job. When enabled, a sidecar container is injected into the pod.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableDSWDev(Boolean enableDSWDev) {
            this.enableDSWDev = enableDSWDev;
            return this;
        }

        /**
         * <p>Specifies whether to enable fault tolerance monitoring for the job. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableErrorMonitoringInAIMaster(Boolean enableErrorMonitoringInAIMaster) {
            this.enableErrorMonitoringInAIMaster = enableErrorMonitoringInAIMaster;
            return this;
        }

        /**
         * <p>Specifies whether to allow job nodes to communicate with each other over SSH. The image must have SSHD built in. This parameter takes effect only for PyTorch jobs that use self-managed computing resources. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableIntraJobSSH(Boolean enableIntraJobSSH) {
            this.enableIntraJobSSH = enableIntraJobSSH;
            return this;
        }

        /**
         * <p>Specifies whether to allow OSS append writes. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableOssAppend(Boolean enableOssAppend) {
            this.enableOssAppend = enableOssAppend;
            return this;
        }

        /**
         * <p>Specifies whether to allow the job to use RDMA. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableRDMA(Boolean enableRDMA) {
            this.enableRDMA = enableRDMA;
            return this;
        }

        /**
         * <p>Specifies whether to enable the computing power health check for the job. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableSanityCheck(Boolean enableSanityCheck) {
            this.enableSanityCheck = enableSanityCheck;
            return this;
        }

        /**
         * <p>Specifies whether to allow the job to use tide resources. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableTideResource(Boolean enableTideResource) {
            this.enableTideResource = enableTideResource;
            return this;
        }

        /**
         * <p>The configuration parameters for fault tolerance monitoring after it is enabled, such as specifying whether to enable log hang-based detection.</p>
         * 
         * <strong>example:</strong>
         * <p>--enable-log-hang-detection true</p>
         */
        public Builder errorMonitoringArgs(String errorMonitoringArgs) {
            this.errorMonitoringArgs = errorMonitoringArgs;
            return this;
        }

        /**
         * <p>The retention duration after the job is completed, in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder jobReservedMinutes(Integer jobReservedMinutes) {
            this.jobReservedMinutes = jobReservedMinutes;
            return this;
        }

        /**
         * <p>The retention policy after the job is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>Always</p>
         */
        public Builder jobReservedPolicy(String jobReservedPolicy) {
            this.jobReservedPolicy = jobReservedPolicy;
            return this;
        }

        /**
         * <p>The output model configuration. This parameter takes effect only in joint training scenarios.</p>
         */
        public Builder modelConfig(ModelConfig modelConfig) {
            this.modelConfig = modelConfig;
            return this;
        }

        /**
         * <p>The oversold resource usage mode for the job (not accepted, accepted, or only accepted).</p>
         * 
         * <strong>example:</strong>
         * <p>AcceptQuotaOverSold</p>
         */
        public Builder oversoldType(String oversoldType) {
            this.oversoldType = oversoldType;
            return this;
        }

        /**
         * <p>The performance collection configuration for training jobs, which is used to control whether to enable PerfTracker and configure the collection step range and other collection parameters. Only PyTorchJob-type jobs are supported.</p>
         */
        public Builder perfTracker(PerfTracker perfTracker) {
            this.perfTracker = perfTracker;
            return this;
        }

        /**
         * <p>The pipeline ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pid-12****</p>
         */
        public Builder pipelineId(String pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }

        /**
         * <p>The configuration parameters for the computing power health check.</p>
         * 
         * <strong>example:</strong>
         * <p>--sanity-check-timing=AfterJobFaultTolerant --sanity-check-timeout-ops=MarkJobFail</p>
         */
        public Builder sanityCheckArgs(String sanityCheckArgs) {
            this.sanityCheckArgs = sanityCheckArgs;
            return this;
        }

        /**
         * <p>The shell used to execute job commands, which can be /bin/sh or /bin/bash.</p>
         * 
         * <strong>example:</strong>
         * <p>/bin/bash</p>
         */
        public Builder shell(String shell) {
            this.shell = shell;
            return this;
        }

        /**
         * <p>The custom tags.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;app&quot;:&quot;training&quot;}</p>
         */
        public Builder tags(java.util.Map<String, String> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * <p>The grace period to wait for the pod to exit when the job is terminated, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder terminationGracePeriodSeconds(Long terminationGracePeriodSeconds) {
            this.terminationGracePeriodSeconds = terminationGracePeriodSeconds;
            return this;
        }

        public JobSettings build() {
            return new JobSettings(this);
        } 

    } 

    /**
     * 
     * {@link JobSettings} extends {@link TeaModel}
     *
     * <p>JobSettings</p>
     */
    public static class PerfTracker extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("EndStep")
        private Long endStep;

        @com.aliyun.core.annotation.NameInMap("Params")
        private String params;

        @com.aliyun.core.annotation.NameInMap("StartStep")
        private Long startStep;

        private PerfTracker(Builder builder) {
            this.enabled = builder.enabled;
            this.endStep = builder.endStep;
            this.params = builder.params;
            this.startStep = builder.startStep;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PerfTracker create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return endStep
         */
        public Long getEndStep() {
            return this.endStep;
        }

        /**
         * @return params
         */
        public String getParams() {
            return this.params;
        }

        /**
         * @return startStep
         */
        public Long getStartStep() {
            return this.startStep;
        }

        public static final class Builder {
            private Boolean enabled; 
            private Long endStep; 
            private String params; 
            private Long startStep; 

            private Builder() {
            } 

            private Builder(PerfTracker model) {
                this.enabled = model.enabled;
                this.endStep = model.endStep;
                this.params = model.params;
                this.startStep = model.startStep;
            } 

            /**
             * <p>Specifies whether to enable PerfTracker performance collection. A value of true indicates that the collection is enabled, and a value of false indicates that the collection is disabled. Default value: false. If the collection is enabled but no collection policy is configured, you can manually trigger the collection during job execution.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The training step at which performance collection ends, excluding this step. The value must be greater than the actual start step of the collection. This parameter is not required in continuous collection mode.</p>
             * 
             * <strong>example:</strong>
             * <p>13</p>
             */
            public Builder endStep(Long endStep) {
                this.endStep = endStep;
                return this;
            }

            /**
             * <p>The additional startup parameters for PerfTracker. Separate multiple parameters with spaces. You can use this parameter to specify the rank for collection, continuous collection mode, and more. You cannot use this parameter to repeatedly specify the start and end steps for collection.</p>
             * 
             * <strong>example:</strong>
             * <p>--rank=0</p>
             */
            public Builder params(String params) {
                this.params = params;
                return this;
            }

            /**
             * <p>The training step at which performance collection starts, including this step. The value must be an integer greater than or equal to 1. If this parameter is set to 1, the collection actually starts from step 2.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder startStep(Long startStep) {
                this.startStep = startStep;
                return this;
            }

            public PerfTracker build() {
                return new PerfTracker(this);
            } 

        } 

    }
}
