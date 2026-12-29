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
 * {@link GetJobResponseBody} extends {@link TeaModel}
 *
 * <p>GetJobResponseBody</p>
 */
public class GetJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Accessibility")
    private String accessibility;

    @com.aliyun.core.annotation.NameInMap("ClusterId")
    private String clusterId;

    @com.aliyun.core.annotation.NameInMap("CodeSource")
    private CodeSource codeSource;

    @com.aliyun.core.annotation.NameInMap("CredentialConfig")
    private CredentialConfig credentialConfig;

    @com.aliyun.core.annotation.NameInMap("CustomEnvs")
    private java.util.List<CustomEnvs> customEnvs;

    @com.aliyun.core.annotation.NameInMap("DataSources")
    private java.util.List<DataSources> dataSources;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("DisplayName")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("Duration")
    private Long duration;

    @com.aliyun.core.annotation.NameInMap("ElasticSpec")
    private JobElasticSpec elasticSpec;

    @com.aliyun.core.annotation.NameInMap("EnabledDebugger")
    private Boolean enabledDebugger;

    @com.aliyun.core.annotation.NameInMap("Envs")
    private java.util.Map<String, String> envs;

    @com.aliyun.core.annotation.NameInMap("GPUProfilingInjected")
    private Boolean GPUProfilingInjected;

    @com.aliyun.core.annotation.NameInMap("GmtCreateTime")
    private String gmtCreateTime;

    @com.aliyun.core.annotation.NameInMap("GmtFailedTime")
    private String gmtFailedTime;

    @com.aliyun.core.annotation.NameInMap("GmtFinishTime")
    private String gmtFinishTime;

    @com.aliyun.core.annotation.NameInMap("GmtRunningTime")
    private String gmtRunningTime;

    @com.aliyun.core.annotation.NameInMap("GmtStoppedTime")
    private String gmtStoppedTime;

    @com.aliyun.core.annotation.NameInMap("GmtSubmittedTime")
    private String gmtSubmittedTime;

    @com.aliyun.core.annotation.NameInMap("GmtSuccessedTime")
    private String gmtSuccessedTime;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("JobReplicaStatuses")
    private java.util.List<JobReplicaStatus> jobReplicaStatuses;

    @com.aliyun.core.annotation.NameInMap("JobSpecs")
    private java.util.List<JobSpec> jobSpecs;

    @com.aliyun.core.annotation.NameInMap("JobType")
    private String jobType;

    @com.aliyun.core.annotation.NameInMap("Pods")
    private java.util.List<Pods> pods;

    @com.aliyun.core.annotation.NameInMap("Priority")
    private Integer priority;

    @com.aliyun.core.annotation.NameInMap("ProfileSpec")
    private ProfileSpec profileSpec;

    @com.aliyun.core.annotation.NameInMap("ReasonCode")
    private String reasonCode;

    @com.aliyun.core.annotation.NameInMap("ReasonMessage")
    private String reasonMessage;

    @com.aliyun.core.annotation.NameInMap("RequestCPU")
    private Integer requestCPU;

    @com.aliyun.core.annotation.NameInMap("RequestGPU")
    private Double requestGPU;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RequestMemory")
    private Double requestMemory;

    @com.aliyun.core.annotation.NameInMap("ResourceId")
    private String resourceId;

    @com.aliyun.core.annotation.NameInMap("ResourceLevel")
    private String resourceLevel;

    @com.aliyun.core.annotation.NameInMap("ResourceType")
    private String resourceType;

    @com.aliyun.core.annotation.NameInMap("RestartRecord")
    private java.util.List<RestartRecord> restartRecord;

    @com.aliyun.core.annotation.NameInMap("RestartTimes")
    private String restartTimes;

    @com.aliyun.core.annotation.NameInMap("RoleSystemEnvs")
    private java.util.Map<String, java.util.Map<String, ?>> roleSystemEnvs;

    @com.aliyun.core.annotation.NameInMap("RunningDuration")
    private Double runningDuration;

    @com.aliyun.core.annotation.NameInMap("SchedulingStrategy")
    private String schedulingStrategy;

    @com.aliyun.core.annotation.NameInMap("Settings")
    private JobSettings settings;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("StatusHistory")
    private java.util.List<StatusTransitionItem> statusHistory;

    @com.aliyun.core.annotation.NameInMap("SubStatus")
    private String subStatus;

    @com.aliyun.core.annotation.NameInMap("SuccessPolicy")
    private String successPolicy;

    @com.aliyun.core.annotation.NameInMap("TenantId")
    private String tenantId;

    @com.aliyun.core.annotation.NameInMap("ThirdpartyLibDir")
    private String thirdpartyLibDir;

    @com.aliyun.core.annotation.NameInMap("ThirdpartyLibs")
    private java.util.List<String> thirdpartyLibs;

    @com.aliyun.core.annotation.NameInMap("UpdateJobContext")
    private UpdateJobContext updateJobContext;

    @com.aliyun.core.annotation.NameInMap("UserCommand")
    private String userCommand;

    @com.aliyun.core.annotation.NameInMap("UserId")
    private String userId;

    @com.aliyun.core.annotation.NameInMap("UserVpc")
    private UserVpc userVpc;

    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    @com.aliyun.core.annotation.NameInMap("WorkspaceName")
    private String workspaceName;

    @com.aliyun.core.annotation.NameInMap("supportedProfilingTypes")
    @Deprecated
    private String supportedProfilingTypes;

    private GetJobResponseBody(Builder builder) {
        this.accessibility = builder.accessibility;
        this.clusterId = builder.clusterId;
        this.codeSource = builder.codeSource;
        this.credentialConfig = builder.credentialConfig;
        this.customEnvs = builder.customEnvs;
        this.dataSources = builder.dataSources;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.duration = builder.duration;
        this.elasticSpec = builder.elasticSpec;
        this.enabledDebugger = builder.enabledDebugger;
        this.envs = builder.envs;
        this.GPUProfilingInjected = builder.GPUProfilingInjected;
        this.gmtCreateTime = builder.gmtCreateTime;
        this.gmtFailedTime = builder.gmtFailedTime;
        this.gmtFinishTime = builder.gmtFinishTime;
        this.gmtRunningTime = builder.gmtRunningTime;
        this.gmtStoppedTime = builder.gmtStoppedTime;
        this.gmtSubmittedTime = builder.gmtSubmittedTime;
        this.gmtSuccessedTime = builder.gmtSuccessedTime;
        this.jobId = builder.jobId;
        this.jobReplicaStatuses = builder.jobReplicaStatuses;
        this.jobSpecs = builder.jobSpecs;
        this.jobType = builder.jobType;
        this.pods = builder.pods;
        this.priority = builder.priority;
        this.profileSpec = builder.profileSpec;
        this.reasonCode = builder.reasonCode;
        this.reasonMessage = builder.reasonMessage;
        this.requestCPU = builder.requestCPU;
        this.requestGPU = builder.requestGPU;
        this.requestId = builder.requestId;
        this.requestMemory = builder.requestMemory;
        this.resourceId = builder.resourceId;
        this.resourceLevel = builder.resourceLevel;
        this.resourceType = builder.resourceType;
        this.restartRecord = builder.restartRecord;
        this.restartTimes = builder.restartTimes;
        this.roleSystemEnvs = builder.roleSystemEnvs;
        this.runningDuration = builder.runningDuration;
        this.schedulingStrategy = builder.schedulingStrategy;
        this.settings = builder.settings;
        this.status = builder.status;
        this.statusHistory = builder.statusHistory;
        this.subStatus = builder.subStatus;
        this.successPolicy = builder.successPolicy;
        this.tenantId = builder.tenantId;
        this.thirdpartyLibDir = builder.thirdpartyLibDir;
        this.thirdpartyLibs = builder.thirdpartyLibs;
        this.updateJobContext = builder.updateJobContext;
        this.userCommand = builder.userCommand;
        this.userId = builder.userId;
        this.userVpc = builder.userVpc;
        this.workspaceId = builder.workspaceId;
        this.workspaceName = builder.workspaceName;
        this.supportedProfilingTypes = builder.supportedProfilingTypes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessibility
     */
    public String getAccessibility() {
        return this.accessibility;
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return codeSource
     */
    public CodeSource getCodeSource() {
        return this.codeSource;
    }

    /**
     * @return credentialConfig
     */
    public CredentialConfig getCredentialConfig() {
        return this.credentialConfig;
    }

    /**
     * @return customEnvs
     */
    public java.util.List<CustomEnvs> getCustomEnvs() {
        return this.customEnvs;
    }

    /**
     * @return dataSources
     */
    public java.util.List<DataSources> getDataSources() {
        return this.dataSources;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return duration
     */
    public Long getDuration() {
        return this.duration;
    }

    /**
     * @return elasticSpec
     */
    public JobElasticSpec getElasticSpec() {
        return this.elasticSpec;
    }

    /**
     * @return enabledDebugger
     */
    public Boolean getEnabledDebugger() {
        return this.enabledDebugger;
    }

    /**
     * @return envs
     */
    public java.util.Map<String, String> getEnvs() {
        return this.envs;
    }

    /**
     * @return GPUProfilingInjected
     */
    public Boolean getGPUProfilingInjected() {
        return this.GPUProfilingInjected;
    }

    /**
     * @return gmtCreateTime
     */
    public String getGmtCreateTime() {
        return this.gmtCreateTime;
    }

    /**
     * @return gmtFailedTime
     */
    public String getGmtFailedTime() {
        return this.gmtFailedTime;
    }

    /**
     * @return gmtFinishTime
     */
    public String getGmtFinishTime() {
        return this.gmtFinishTime;
    }

    /**
     * @return gmtRunningTime
     */
    public String getGmtRunningTime() {
        return this.gmtRunningTime;
    }

    /**
     * @return gmtStoppedTime
     */
    public String getGmtStoppedTime() {
        return this.gmtStoppedTime;
    }

    /**
     * @return gmtSubmittedTime
     */
    public String getGmtSubmittedTime() {
        return this.gmtSubmittedTime;
    }

    /**
     * @return gmtSuccessedTime
     */
    public String getGmtSuccessedTime() {
        return this.gmtSuccessedTime;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return jobReplicaStatuses
     */
    public java.util.List<JobReplicaStatus> getJobReplicaStatuses() {
        return this.jobReplicaStatuses;
    }

    /**
     * @return jobSpecs
     */
    public java.util.List<JobSpec> getJobSpecs() {
        return this.jobSpecs;
    }

    /**
     * @return jobType
     */
    public String getJobType() {
        return this.jobType;
    }

    /**
     * @return pods
     */
    public java.util.List<Pods> getPods() {
        return this.pods;
    }

    /**
     * @return priority
     */
    public Integer getPriority() {
        return this.priority;
    }

    /**
     * @return profileSpec
     */
    public ProfileSpec getProfileSpec() {
        return this.profileSpec;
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
    public Integer getRequestCPU() {
        return this.requestCPU;
    }

    /**
     * @return requestGPU
     */
    public Double getRequestGPU() {
        return this.requestGPU;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return requestMemory
     */
    public Double getRequestMemory() {
        return this.requestMemory;
    }

    /**
     * @return resourceId
     */
    public String getResourceId() {
        return this.resourceId;
    }

    /**
     * @return resourceLevel
     */
    public String getResourceLevel() {
        return this.resourceLevel;
    }

    /**
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    /**
     * @return restartRecord
     */
    public java.util.List<RestartRecord> getRestartRecord() {
        return this.restartRecord;
    }

    /**
     * @return restartTimes
     */
    public String getRestartTimes() {
        return this.restartTimes;
    }

    /**
     * @return roleSystemEnvs
     */
    public java.util.Map<String, java.util.Map<String, ?>> getRoleSystemEnvs() {
        return this.roleSystemEnvs;
    }

    /**
     * @return runningDuration
     */
    public Double getRunningDuration() {
        return this.runningDuration;
    }

    /**
     * @return schedulingStrategy
     */
    public String getSchedulingStrategy() {
        return this.schedulingStrategy;
    }

    /**
     * @return settings
     */
    public JobSettings getSettings() {
        return this.settings;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return statusHistory
     */
    public java.util.List<StatusTransitionItem> getStatusHistory() {
        return this.statusHistory;
    }

    /**
     * @return subStatus
     */
    public String getSubStatus() {
        return this.subStatus;
    }

    /**
     * @return successPolicy
     */
    public String getSuccessPolicy() {
        return this.successPolicy;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    /**
     * @return thirdpartyLibDir
     */
    public String getThirdpartyLibDir() {
        return this.thirdpartyLibDir;
    }

    /**
     * @return thirdpartyLibs
     */
    public java.util.List<String> getThirdpartyLibs() {
        return this.thirdpartyLibs;
    }

    /**
     * @return updateJobContext
     */
    public UpdateJobContext getUpdateJobContext() {
        return this.updateJobContext;
    }

    /**
     * @return userCommand
     */
    public String getUserCommand() {
        return this.userCommand;
    }

    /**
     * @return userId
     */
    public String getUserId() {
        return this.userId;
    }

    /**
     * @return userVpc
     */
    public UserVpc getUserVpc() {
        return this.userVpc;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return workspaceName
     */
    public String getWorkspaceName() {
        return this.workspaceName;
    }

    /**
     * @return supportedProfilingTypes
     */
    public String getSupportedProfilingTypes() {
        return this.supportedProfilingTypes;
    }

    public static final class Builder {
        private String accessibility; 
        private String clusterId; 
        private CodeSource codeSource; 
        private CredentialConfig credentialConfig; 
        private java.util.List<CustomEnvs> customEnvs; 
        private java.util.List<DataSources> dataSources; 
        private String description; 
        private String displayName; 
        private Long duration; 
        private JobElasticSpec elasticSpec; 
        private Boolean enabledDebugger; 
        private java.util.Map<String, String> envs; 
        private Boolean GPUProfilingInjected; 
        private String gmtCreateTime; 
        private String gmtFailedTime; 
        private String gmtFinishTime; 
        private String gmtRunningTime; 
        private String gmtStoppedTime; 
        private String gmtSubmittedTime; 
        private String gmtSuccessedTime; 
        private String jobId; 
        private java.util.List<JobReplicaStatus> jobReplicaStatuses; 
        private java.util.List<JobSpec> jobSpecs; 
        private String jobType; 
        private java.util.List<Pods> pods; 
        private Integer priority; 
        private ProfileSpec profileSpec; 
        private String reasonCode; 
        private String reasonMessage; 
        private Integer requestCPU; 
        private Double requestGPU; 
        private String requestId; 
        private Double requestMemory; 
        private String resourceId; 
        private String resourceLevel; 
        private String resourceType; 
        private java.util.List<RestartRecord> restartRecord; 
        private String restartTimes; 
        private java.util.Map<String, java.util.Map<String, ?>> roleSystemEnvs; 
        private Double runningDuration; 
        private String schedulingStrategy; 
        private JobSettings settings; 
        private String status; 
        private java.util.List<StatusTransitionItem> statusHistory; 
        private String subStatus; 
        private String successPolicy; 
        private String tenantId; 
        private String thirdpartyLibDir; 
        private java.util.List<String> thirdpartyLibs; 
        private UpdateJobContext updateJobContext; 
        private String userCommand; 
        private String userId; 
        private UserVpc userVpc; 
        private String workspaceId; 
        private String workspaceName; 
        private String supportedProfilingTypes; 

        private Builder() {
        } 

        private Builder(GetJobResponseBody model) {
            this.accessibility = model.accessibility;
            this.clusterId = model.clusterId;
            this.codeSource = model.codeSource;
            this.credentialConfig = model.credentialConfig;
            this.customEnvs = model.customEnvs;
            this.dataSources = model.dataSources;
            this.description = model.description;
            this.displayName = model.displayName;
            this.duration = model.duration;
            this.elasticSpec = model.elasticSpec;
            this.enabledDebugger = model.enabledDebugger;
            this.envs = model.envs;
            this.GPUProfilingInjected = model.GPUProfilingInjected;
            this.gmtCreateTime = model.gmtCreateTime;
            this.gmtFailedTime = model.gmtFailedTime;
            this.gmtFinishTime = model.gmtFinishTime;
            this.gmtRunningTime = model.gmtRunningTime;
            this.gmtStoppedTime = model.gmtStoppedTime;
            this.gmtSubmittedTime = model.gmtSubmittedTime;
            this.gmtSuccessedTime = model.gmtSuccessedTime;
            this.jobId = model.jobId;
            this.jobReplicaStatuses = model.jobReplicaStatuses;
            this.jobSpecs = model.jobSpecs;
            this.jobType = model.jobType;
            this.pods = model.pods;
            this.priority = model.priority;
            this.profileSpec = model.profileSpec;
            this.reasonCode = model.reasonCode;
            this.reasonMessage = model.reasonMessage;
            this.requestCPU = model.requestCPU;
            this.requestGPU = model.requestGPU;
            this.requestId = model.requestId;
            this.requestMemory = model.requestMemory;
            this.resourceId = model.resourceId;
            this.resourceLevel = model.resourceLevel;
            this.resourceType = model.resourceType;
            this.restartRecord = model.restartRecord;
            this.restartTimes = model.restartTimes;
            this.roleSystemEnvs = model.roleSystemEnvs;
            this.runningDuration = model.runningDuration;
            this.schedulingStrategy = model.schedulingStrategy;
            this.settings = model.settings;
            this.status = model.status;
            this.statusHistory = model.statusHistory;
            this.subStatus = model.subStatus;
            this.successPolicy = model.successPolicy;
            this.tenantId = model.tenantId;
            this.thirdpartyLibDir = model.thirdpartyLibDir;
            this.thirdpartyLibs = model.thirdpartyLibs;
            this.updateJobContext = model.updateJobContext;
            this.userCommand = model.userCommand;
            this.userId = model.userId;
            this.userVpc = model.userVpc;
            this.workspaceId = model.workspaceId;
            this.workspaceName = model.workspaceName;
            this.supportedProfilingTypes = model.supportedProfilingTypes;
        } 

        /**
         * <p>The visibility of the job. Valid values:</p>
         * <ul>
         * <li>PUBLIC: Visible to all users in the workspace.</li>
         * <li>PRIVATE (default): Visible only to you and administrators in the workspace.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PRIVATE</p>
         */
        public Builder accessibility(String accessibility) {
            this.accessibility = accessibility;
            return this;
        }

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>a*****</p>
         */
        public Builder clusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The code source.</p>
         */
        public Builder codeSource(CodeSource codeSource) {
            this.codeSource = codeSource;
            return this;
        }

        /**
         * <p>The access credential configuration.</p>
         */
        public Builder credentialConfig(CredentialConfig credentialConfig) {
            this.credentialConfig = credentialConfig;
            return this;
        }

        /**
         * <p>The list of custom environment variables.</p>
         */
        public Builder customEnvs(java.util.List<CustomEnvs> customEnvs) {
            this.customEnvs = customEnvs;
            return this;
        }

        /**
         * <p>The list of data sources.</p>
         */
        public Builder dataSources(java.util.List<DataSources> dataSources) {
            this.dataSources = dataSources;
            return this;
        }

        /**
         * <p>The description of the job.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a training job</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The job name.</p>
         * 
         * <strong>example:</strong>
         * <p>tf-mnist-test</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The job runtime, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3602</p>
         */
        public Builder duration(Long duration) {
            this.duration = duration;
            return this;
        }

        /**
         * <p>The elastic job parameters.</p>
         */
        public Builder elasticSpec(JobElasticSpec elasticSpec) {
            this.elasticSpec = elasticSpec;
            return this;
        }

        /**
         * <p>Indicates whether the debugger job is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enabledDebugger(Boolean enabledDebugger) {
            this.enabledDebugger = enabledDebugger;
            return this;
        }

        /**
         * <p>The environment variable configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ENABLE_DEBUG_MODE&quot;:&quot;true&quot;}</p>
         */
        public Builder envs(java.util.Map<String, String> envs) {
            this.envs = envs;
            return this;
        }

        /**
         * <p>Indicates whether the GPU profiling collector was successfully injected into at least one training pod in the job. A value of true indicates that a successful injection record exists. A value of false indicates that no successful injection record exists. This field is not returned if the injection history cannot be queried. This field does not reflect the current collection status.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder GPUProfilingInjected(Boolean GPUProfilingInjected) {
            this.GPUProfilingInjected = GPUProfilingInjected;
            return this;
        }

        /**
         * <p>The time when the job was created (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T14:35:01Z</p>
         */
        public Builder gmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }

        /**
         * <p>The time when the job failed (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T15:36:08Z</p>
         */
        public Builder gmtFailedTime(String gmtFailedTime) {
            this.gmtFailedTime = gmtFailedTime;
            return this;
        }

        /**
         * <p>The end time of the job in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T15:36:08Z</p>
         */
        public Builder gmtFinishTime(String gmtFinishTime) {
            this.gmtFinishTime = gmtFinishTime;
            return this;
        }

        /**
         * <p>The time when the job started running (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T14:36:21Z</p>
         */
        public Builder gmtRunningTime(String gmtRunningTime) {
            this.gmtRunningTime = gmtRunningTime;
            return this;
        }

        /**
         * <p>The time when the job was stopped (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T15:36:08Z</p>
         */
        public Builder gmtStoppedTime(String gmtStoppedTime) {
            this.gmtStoppedTime = gmtStoppedTime;
            return this;
        }

        /**
         * <p>The time when the job was submitted to the cluster (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T14:36:01Z</p>
         */
        public Builder gmtSubmittedTime(String gmtSubmittedTime) {
            this.gmtSubmittedTime = gmtSubmittedTime;
            return this;
        }

        /**
         * <p>The time when the job completed successfully (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T15:36:08Z</p>
         */
        public Builder gmtSuccessedTime(String gmtSuccessedTime) {
            this.gmtSuccessedTime = gmtSuccessedTime;
            return this;
        }

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dlc*******</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The job replica statuses.</p>
         */
        public Builder jobReplicaStatuses(java.util.List<JobReplicaStatus> jobReplicaStatuses) {
            this.jobReplicaStatuses = jobReplicaStatuses;
            return this;
        }

        /**
         * <p>The node configurations in the job. For more information, see <strong>JobSpecs</strong> in the CreateJob API.</p>
         */
        public Builder jobSpecs(java.util.List<JobSpec> jobSpecs) {
            this.jobSpecs = jobSpecs;
            return this;
        }

        /**
         * <p>The job type. It is specified by the JobType parameter in the <a href="https://help.aliyun.com/document_detail/459672.html">CreateJob</a> API.</p>
         * 
         * <strong>example:</strong>
         * <p>TFJob</p>
         */
        public Builder jobType(String jobType) {
            this.jobType = jobType;
            return this;
        }

        /**
         * <p>All nodes running the job.</p>
         */
        public Builder pods(java.util.List<Pods> pods) {
            this.pods = pods;
            return this;
        }

        /**
         * <p>The priority of the job. Valid values: 1 to 9.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder priority(Integer priority) {
            this.priority = priority;
            return this;
        }

        /**
         * <p>The GPU profiling collection configuration submitted when the job was created.</p>
         */
        public Builder profileSpec(ProfileSpec profileSpec) {
            this.profileSpec = profileSpec;
            return this;
        }

        /**
         * <p>The reason code, which categorizes the sub-status under the current status.</p>
         * 
         * <strong>example:</strong>
         * <p>JobStoppedByUser</p>
         */
        public Builder reasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }

        /**
         * <p>The detailed description of the status.</p>
         * 
         * <strong>example:</strong>
         * <p>Job is stopped by user.</p>
         */
        public Builder reasonMessage(String reasonMessage) {
            this.reasonMessage = reasonMessage;
            return this;
        }

        /**
         * <p>The amount of CPU resources requested by the job.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder requestCPU(Integer requestCPU) {
            this.requestCPU = requestCPU;
            return this;
        }

        /**
         * <p>The amount of GPU resources requested by the job.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder requestGPU(Double requestGPU) {
            this.requestGPU = requestGPU;
            return this;
        }

        /**
         * <p>The request ID, which is used for troubleshooting and diagnostics.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-xxxxxxxx</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The amount of memory resources requested by the job.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder requestMemory(Double requestMemory) {
            this.requestMemory = requestMemory;
            return this;
        }

        /**
         * <p>The ID of the resource group where the job runs.</p>
         * 
         * <strong>example:</strong>
         * <p>r******</p>
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * <p>The resource level used when the job runs.</p>
         * 
         * <strong>example:</strong>
         * <p>L0</p>
         */
        public Builder resourceLevel(String resourceLevel) {
            this.resourceLevel = resourceLevel;
            return this;
        }

        /**
         * <p>The resource type. Valid values: ECS, Lingjun, and ACS.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS</p>
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <p>The job restart records.</p>
         */
        public Builder restartRecord(java.util.List<RestartRecord> restartRecord) {
            this.restartRecord = restartRecord;
            return this;
        }

        /**
         * <p>The number of retries used and the maximum number of retries for the job.</p>
         * 
         * <strong>example:</strong>
         * <p>0/10</p>
         */
        public Builder restartTimes(String restartTimes) {
            this.restartTimes = restartTimes;
            return this;
        }

        /**
         * <p>The system environment variables grouped by job role.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Worker&quot;:{&quot;OMP_NUM_THREADS&quot;:&quot;4&quot;}}</p>
         */
        public Builder roleSystemEnvs(java.util.Map<String, java.util.Map<String, ?>> roleSystemEnvs) {
            this.roleSystemEnvs = roleSystemEnvs;
            return this;
        }

        /**
         * <p>The cumulative running and scaling duration of the job based on its status history, in seconds. Decimals are supported. Queuing and environment preparation time are not included. A value of 0 indicates that the cumulative duration is zero. A value of -1 indicates that the duration cannot be calculated or the calculation is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>473.5</p>
         */
        public Builder runningDuration(Double runningDuration) {
            this.runningDuration = runningDuration;
            return this;
        }

        /**
         * <p>The scheduling strategy configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>Auto</p>
         */
        public Builder schedulingStrategy(String schedulingStrategy) {
            this.schedulingStrategy = schedulingStrategy;
            return this;
        }

        /**
         * <p>The additional parameter settings for the job.</p>
         */
        public Builder settings(JobSettings settings) {
            this.settings = settings;
            return this;
        }

        /**
         * <p>The running status of the job. Valid values:</p>
         * <ul>
         * <li>Creating</li>
         * <li>Queuing</li>
         * <li>Bidding (currently only applicable to Lingjun spot jobs)</li>
         * <li>EnvPreparing</li>
         * <li>SanityChecking</li>
         * <li>Running</li>
         * <li>Restarting</li>
         * <li>Stopping</li>
         * <li>SucceededReserving</li>
         * <li>FailedReserving</li>
         * <li>Succeeded</li>
         * <li>Failed</li>
         * <li>Stopped</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Stopped</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The status history.</p>
         */
        public Builder statusHistory(java.util.List<StatusTransitionItem> statusHistory) {
            this.statusHistory = statusHistory;
            return this;
        }

        /**
         * <p>The substatus of the job, such as the preemption retry status.</p>
         * 
         * <strong>example:</strong>
         * <p>Restarting</p>
         */
        public Builder subStatus(String subStatus) {
            this.subStatus = subStatus;
            return this;
        }

        /**
         * <p>The job success policy.</p>
         * 
         * <strong>example:</strong>
         * <p>AllWorkers</p>
         */
        public Builder successPolicy(String successPolicy) {
            this.successPolicy = successPolicy;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * 
         * <strong>example:</strong>
         * <p>GAR***W134</p>
         */
        public Builder tenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }

        /**
         * <p>The folder where the third-party library file (requirements.txt) is located.</p>
         * 
         * <strong>example:</strong>
         * <p>/root/code/</p>
         */
        public Builder thirdpartyLibDir(String thirdpartyLibDir) {
            this.thirdpartyLibDir = thirdpartyLibDir;
            return this;
        }

        /**
         * <p>The list of third-party Python libraries to be installed.</p>
         */
        public Builder thirdpartyLibs(java.util.List<String> thirdpartyLibs) {
            this.thirdpartyLibs = thirdpartyLibs;
            return this;
        }

        /**
         * <p>The UpdateJob asynchronous operation record.</p>
         */
        public Builder updateJobContext(UpdateJobContext updateJobContext) {
            this.updateJobContext = updateJobContext;
            return this;
        }

        /**
         * <p>The startup command for each node.</p>
         * 
         * <strong>example:</strong>
         * <p>python /root/code/mnist.py</p>
         */
        public Builder userCommand(String userCommand) {
            this.userCommand = userCommand;
            return this;
        }

        /**
         * <p>The Alibaba Cloud UID of the user who submitted the job.</p>
         * 
         * <strong>example:</strong>
         * <p>12*********</p>
         */
        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        /**
         * <p>The user VPC.</p>
         */
        public Builder userVpc(UserVpc userVpc) {
            this.userVpc = userVpc;
            return this;
        }

        /**
         * <p>The ID of the workspace to which the job belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>268</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The name of the workspace to which the job belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>dlc-workspace</p>
         */
        public Builder workspaceName(String workspaceName) {
            this.workspaceName = workspaceName;
            return this;
        }

        /**
         * <p>The list of supported profiling types, separated by commas, such as sysom. An empty string indicates that profiling is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>sysom</p>
         */
        public Builder supportedProfilingTypes(String supportedProfilingTypes) {
            this.supportedProfilingTypes = supportedProfilingTypes;
            return this;
        }

        public GetJobResponseBody build() {
            return new GetJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class CodeSource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Branch")
        private String branch;

        @com.aliyun.core.annotation.NameInMap("CodeSourceId")
        private String codeSourceId;

        @com.aliyun.core.annotation.NameInMap("Commit")
        private String commit;

        @com.aliyun.core.annotation.NameInMap("MountPath")
        private String mountPath;

        private CodeSource(Builder builder) {
            this.branch = builder.branch;
            this.codeSourceId = builder.codeSourceId;
            this.commit = builder.commit;
            this.mountPath = builder.mountPath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CodeSource create() {
            return builder().build();
        }

        /**
         * @return branch
         */
        public String getBranch() {
            return this.branch;
        }

        /**
         * @return codeSourceId
         */
        public String getCodeSourceId() {
            return this.codeSourceId;
        }

        /**
         * @return commit
         */
        public String getCommit() {
            return this.commit;
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        public static final class Builder {
            private String branch; 
            private String codeSourceId; 
            private String commit; 
            private String mountPath; 

            private Builder() {
            } 

            private Builder(CodeSource model) {
                this.branch = model.branch;
                this.codeSourceId = model.codeSourceId;
                this.commit = model.commit;
                this.mountPath = model.mountPath;
            } 

            /**
             * <p>The code branch.</p>
             * 
             * <strong>example:</strong>
             * <p>master</p>
             */
            public Builder branch(String branch) {
                this.branch = branch;
                return this;
            }

            /**
             * <p>The ID of the code source.</p>
             * 
             * <strong>example:</strong>
             * <p>code******</p>
             */
            public Builder codeSourceId(String codeSourceId) {
                this.codeSourceId = codeSourceId;
                return this;
            }

            /**
             * <p>The commit ID of the code.</p>
             * 
             * <strong>example:</strong>
             * <p>44da109b59f8596152987eaa8f3b2487xxxxxx</p>
             */
            public Builder commit(String commit) {
                this.commit = commit;
                return this;
            }

            /**
             * <p>The local mount path.</p>
             * 
             * <strong>example:</strong>
             * <p>/mnt/data</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            public CodeSource build() {
                return new CodeSource(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class CustomEnvs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        @com.aliyun.core.annotation.NameInMap("Visible")
        private String visible;

        private CustomEnvs(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
            this.visible = builder.visible;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CustomEnvs create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        /**
         * @return visible
         */
        public String getVisible() {
            return this.visible;
        }

        public static final class Builder {
            private String key; 
            private String value; 
            private String visible; 

            private Builder() {
            } 

            private Builder(CustomEnvs model) {
                this.key = model.key;
                this.value = model.value;
                this.visible = model.visible;
            } 

            /**
             * <p>The name of the environment variable.</p>
             * 
             * <strong>example:</strong>
             * <p>PUB</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the environment variable.</p>
             * 
             * <strong>example:</strong>
             * <p>keep</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            /**
             * <p>The visibility of the environment variable. Valid values: public and private.</p>
             * 
             * <strong>example:</strong>
             * <p>public</p>
             */
            public Builder visible(String visible) {
                this.visible = visible;
                return this;
            }

            public CustomEnvs build() {
                return new CustomEnvs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class DataSources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataSourceId")
        private String dataSourceId;

        @com.aliyun.core.annotation.NameInMap("MountPath")
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("Uri")
        private String uri;

        private DataSources(Builder builder) {
            this.dataSourceId = builder.dataSourceId;
            this.mountPath = builder.mountPath;
            this.uri = builder.uri;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataSources create() {
            return builder().build();
        }

        /**
         * @return dataSourceId
         */
        public String getDataSourceId() {
            return this.dataSourceId;
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return uri
         */
        public String getUri() {
            return this.uri;
        }

        public static final class Builder {
            private String dataSourceId; 
            private String mountPath; 
            private String uri; 

            private Builder() {
            } 

            private Builder(DataSources model) {
                this.dataSourceId = model.dataSourceId;
                this.mountPath = model.mountPath;
                this.uri = model.uri;
            } 

            /**
             * <p>The ID of the data source.</p>
             * 
             * <strong>example:</strong>
             * <p>d*******</p>
             */
            public Builder dataSourceId(String dataSourceId) {
                this.dataSourceId = dataSourceId;
                return this;
            }

            /**
             * <p>The local mount path. This parameter is optional. Default value: empty (indicating that the mount path in the data source is used).</p>
             * 
             * <strong>example:</strong>
             * <p>/mnt/data/</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The path of the data source.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://bucket.oss-cn-hangzhou-internal.aliyuncs.com/path/</p>
             */
            public Builder uri(String uri) {
                this.uri = uri;
                return this;
            }

            public DataSources build() {
                return new DataSources(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class HistoryPods extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private Double duration;

        @com.aliyun.core.annotation.NameInMap("GmtCreateTime")
        private String gmtCreateTime;

        @com.aliyun.core.annotation.NameInMap("GmtFinishTime")
        private String gmtFinishTime;

        @com.aliyun.core.annotation.NameInMap("GmtStartTime")
        private String gmtStartTime;

        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("NodeName")
        private String nodeName;

        @com.aliyun.core.annotation.NameInMap("PodId")
        private String podId;

        @com.aliyun.core.annotation.NameInMap("PodIps")
        private java.util.List<PodNetworkInterface> podIps;

        @com.aliyun.core.annotation.NameInMap("PodUid")
        private String podUid;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SubStatus")
        private String subStatus;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("supportedProfilingTypes")
        @Deprecated
        private String supportedProfilingTypes;

        private HistoryPods(Builder builder) {
            this.duration = builder.duration;
            this.gmtCreateTime = builder.gmtCreateTime;
            this.gmtFinishTime = builder.gmtFinishTime;
            this.gmtStartTime = builder.gmtStartTime;
            this.ip = builder.ip;
            this.nodeName = builder.nodeName;
            this.podId = builder.podId;
            this.podIps = builder.podIps;
            this.podUid = builder.podUid;
            this.resourceType = builder.resourceType;
            this.status = builder.status;
            this.subStatus = builder.subStatus;
            this.type = builder.type;
            this.supportedProfilingTypes = builder.supportedProfilingTypes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HistoryPods create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public Double getDuration() {
            return this.duration;
        }

        /**
         * @return gmtCreateTime
         */
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        /**
         * @return gmtFinishTime
         */
        public String getGmtFinishTime() {
            return this.gmtFinishTime;
        }

        /**
         * @return gmtStartTime
         */
        public String getGmtStartTime() {
            return this.gmtStartTime;
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return nodeName
         */
        public String getNodeName() {
            return this.nodeName;
        }

        /**
         * @return podId
         */
        public String getPodId() {
            return this.podId;
        }

        /**
         * @return podIps
         */
        public java.util.List<PodNetworkInterface> getPodIps() {
            return this.podIps;
        }

        /**
         * @return podUid
         */
        public String getPodUid() {
            return this.podUid;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return subStatus
         */
        public String getSubStatus() {
            return this.subStatus;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return supportedProfilingTypes
         */
        public String getSupportedProfilingTypes() {
            return this.supportedProfilingTypes;
        }

        public static final class Builder {
            private Double duration; 
            private String gmtCreateTime; 
            private String gmtFinishTime; 
            private String gmtStartTime; 
            private String ip; 
            private String nodeName; 
            private String podId; 
            private java.util.List<PodNetworkInterface> podIps; 
            private String podUid; 
            private String resourceType; 
            private String status; 
            private String subStatus; 
            private String type; 
            private String supportedProfilingTypes; 

            private Builder() {
            } 

            private Builder(HistoryPods model) {
                this.duration = model.duration;
                this.gmtCreateTime = model.gmtCreateTime;
                this.gmtFinishTime = model.gmtFinishTime;
                this.gmtStartTime = model.gmtStartTime;
                this.ip = model.ip;
                this.nodeName = model.nodeName;
                this.podId = model.podId;
                this.podIps = model.podIps;
                this.podUid = model.podUid;
                this.resourceType = model.resourceType;
                this.status = model.status;
                this.subStatus = model.subStatus;
                this.type = model.type;
                this.supportedProfilingTypes = model.supportedProfilingTypes;
            } 

            /**
             * <p>The runtime of the pod.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder duration(Double duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The time when the pod was created (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>2021-01-12T14:36:01Z</p>
             */
            public Builder gmtCreateTime(String gmtCreateTime) {
                this.gmtCreateTime = gmtCreateTime;
                return this;
            }

            /**
             * <p>The time when the pod completed (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>2021-01-12T14:36:01Z</p>
             */
            public Builder gmtFinishTime(String gmtFinishTime) {
                this.gmtFinishTime = gmtFinishTime;
                return this;
            }

            /**
             * <p>The time when the pod was started (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>2021-01-12T14:36:01Z</p>
             */
            public Builder gmtStartTime(String gmtStartTime) {
                this.gmtStartTime = gmtStartTime;
                return this;
            }

            /**
             * <p>The Pod IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.1.3</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The name of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>i-a</p>
             */
            public Builder nodeName(String nodeName) {
                this.nodeName = nodeName;
                return this;
            }

            /**
             * <p>The Pod ID.</p>
             * 
             * <strong>example:</strong>
             * <p>Worker</p>
             */
            public Builder podId(String podId) {
                this.podId = podId;
                return this;
            }

            /**
             * <p>The IP addresses of the pod.</p>
             */
            public Builder podIps(java.util.List<PodNetworkInterface> podIps) {
                this.podIps = podIps;
                return this;
            }

            /**
             * <p>The Pod UID.</p>
             * 
             * <strong>example:</strong>
             * <p>fe846462-af2c-4521-bd6f-96787a57591d</p>
             */
            public Builder podUid(String podUid) {
                this.podUid = podUid;
                return this;
            }

            /**
             * <p>The resource usage type of the pod.</p>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The pod status.</p>
             * 
             * <strong>example:</strong>
             * <p>Failed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The pod substatus, such as the preemption status. Valid values:</p>
             * <ul>
             * <li>Normal</li>
             * <li>Evicted</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder subStatus(String subStatus) {
                this.subStatus = subStatus;
                return this;
            }

            /**
             * <p>The pod type.</p>
             * 
             * <strong>example:</strong>
             * <p>Worker</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The list of supported profiling types, separated by commas, such as sysom. An empty string indicates that profiling is not supported.</p>
             * 
             * <strong>example:</strong>
             * <p>sysom</p>
             */
            public Builder supportedProfilingTypes(String supportedProfilingTypes) {
                this.supportedProfilingTypes = supportedProfilingTypes;
                return this;
            }

            public HistoryPods build() {
                return new HistoryPods(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class Pods extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private Double duration;

        @com.aliyun.core.annotation.NameInMap("GmtCreateTime")
        private String gmtCreateTime;

        @com.aliyun.core.annotation.NameInMap("GmtFinishTime")
        private String gmtFinishTime;

        @com.aliyun.core.annotation.NameInMap("GmtStartTime")
        private String gmtStartTime;

        @com.aliyun.core.annotation.NameInMap("HistoryPods")
        private java.util.List<HistoryPods> historyPods;

        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("NodeName")
        private String nodeName;

        @com.aliyun.core.annotation.NameInMap("PodId")
        private String podId;

        @com.aliyun.core.annotation.NameInMap("PodIps")
        private java.util.List<PodNetworkInterface> podIps;

        @com.aliyun.core.annotation.NameInMap("PodUid")
        private String podUid;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SubStatus")
        private String subStatus;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("supportedProfilingTypes")
        @Deprecated
        private String supportedProfilingTypes;

        private Pods(Builder builder) {
            this.duration = builder.duration;
            this.gmtCreateTime = builder.gmtCreateTime;
            this.gmtFinishTime = builder.gmtFinishTime;
            this.gmtStartTime = builder.gmtStartTime;
            this.historyPods = builder.historyPods;
            this.ip = builder.ip;
            this.nodeName = builder.nodeName;
            this.podId = builder.podId;
            this.podIps = builder.podIps;
            this.podUid = builder.podUid;
            this.resourceType = builder.resourceType;
            this.status = builder.status;
            this.subStatus = builder.subStatus;
            this.type = builder.type;
            this.supportedProfilingTypes = builder.supportedProfilingTypes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Pods create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public Double getDuration() {
            return this.duration;
        }

        /**
         * @return gmtCreateTime
         */
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        /**
         * @return gmtFinishTime
         */
        public String getGmtFinishTime() {
            return this.gmtFinishTime;
        }

        /**
         * @return gmtStartTime
         */
        public String getGmtStartTime() {
            return this.gmtStartTime;
        }

        /**
         * @return historyPods
         */
        public java.util.List<HistoryPods> getHistoryPods() {
            return this.historyPods;
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return nodeName
         */
        public String getNodeName() {
            return this.nodeName;
        }

        /**
         * @return podId
         */
        public String getPodId() {
            return this.podId;
        }

        /**
         * @return podIps
         */
        public java.util.List<PodNetworkInterface> getPodIps() {
            return this.podIps;
        }

        /**
         * @return podUid
         */
        public String getPodUid() {
            return this.podUid;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return subStatus
         */
        public String getSubStatus() {
            return this.subStatus;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return supportedProfilingTypes
         */
        public String getSupportedProfilingTypes() {
            return this.supportedProfilingTypes;
        }

        public static final class Builder {
            private Double duration; 
            private String gmtCreateTime; 
            private String gmtFinishTime; 
            private String gmtStartTime; 
            private java.util.List<HistoryPods> historyPods; 
            private String ip; 
            private String nodeName; 
            private String podId; 
            private java.util.List<PodNetworkInterface> podIps; 
            private String podUid; 
            private String resourceType; 
            private String status; 
            private String subStatus; 
            private String type; 
            private String supportedProfilingTypes; 

            private Builder() {
            } 

            private Builder(Pods model) {
                this.duration = model.duration;
                this.gmtCreateTime = model.gmtCreateTime;
                this.gmtFinishTime = model.gmtFinishTime;
                this.gmtStartTime = model.gmtStartTime;
                this.historyPods = model.historyPods;
                this.ip = model.ip;
                this.nodeName = model.nodeName;
                this.podId = model.podId;
                this.podIps = model.podIps;
                this.podUid = model.podUid;
                this.resourceType = model.resourceType;
                this.status = model.status;
                this.subStatus = model.subStatus;
                this.type = model.type;
                this.supportedProfilingTypes = model.supportedProfilingTypes;
            } 

            /**
             * <p>The runtime of the pod.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder duration(Double duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The time when the pod was created (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>2021-01-12T14:36:01Z</p>
             */
            public Builder gmtCreateTime(String gmtCreateTime) {
                this.gmtCreateTime = gmtCreateTime;
                return this;
            }

            /**
             * <p>The time when the node completed (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>2021-01-12T15:36:05Z</p>
             */
            public Builder gmtFinishTime(String gmtFinishTime) {
                this.gmtFinishTime = gmtFinishTime;
                return this;
            }

            /**
             * <p>The time when the node was started (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>2021-01-12T14:36:01Z</p>
             */
            public Builder gmtStartTime(String gmtStartTime) {
                this.gmtStartTime = gmtStartTime;
                return this;
            }

            /**
             * <p>The historical pods.</p>
             */
            public Builder historyPods(java.util.List<HistoryPods> historyPods) {
                this.historyPods = historyPods;
                return this;
            }

            /**
             * <p>The network IP address of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.1.2</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The name of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>i-a</p>
             */
            public Builder nodeName(String nodeName) {
                this.nodeName = nodeName;
                return this;
            }

            /**
             * <p>The node ID. You can use this ID to call the GetPodLogs and GetPodEvents operations to obtain detailed logs and events of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>Worker</p>
             */
            public Builder podId(String podId) {
                this.podId = podId;
                return this;
            }

            /**
             * <p>The IP addresses of the pod.</p>
             */
            public Builder podIps(java.util.List<PodNetworkInterface> podIps) {
                this.podIps = podIps;
                return this;
            }

            /**
             * <p>The Pod UID.</p>
             * 
             * <strong>example:</strong>
             * <p>fe846462-af2c-4521-bd6f-96787a57591d</p>
             */
            public Builder podUid(String podUid) {
                this.podUid = podUid;
                return this;
            }

            /**
             * <p>The resource usage type of the pod.</p>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The node status. Valid values:</p>
             * <ul>
             * <li>Pending</li>
             * <li>Running</li>
             * <li>Succeeded</li>
             * <li>Failed</li>
             * <li>Unknown</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The pod substatus, such as the preemption status. Valid values:</p>
             * <ul>
             * <li>Normal</li>
             * <li>Evicted</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder subStatus(String subStatus) {
                this.subStatus = subStatus;
                return this;
            }

            /**
             * <p>The node type, which corresponds to a JobSpec in the JobSpecs parameter of the CreateJob operation.</p>
             * 
             * <strong>example:</strong>
             * <p>Worker</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The list of supported profiling types, separated by commas, such as sysom. An empty string indicates that profiling is not supported.</p>
             * 
             * <strong>example:</strong>
             * <p>sysom</p>
             */
            public Builder supportedProfilingTypes(String supportedProfilingTypes) {
                this.supportedProfilingTypes = supportedProfilingTypes;
                return this;
            }

            public Pods build() {
                return new Pods(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class Params extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Params(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Params create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Params model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The name of the module parameter. The name must be unique within the same module.</p>
             * 
             * <strong>example:</strong>
             * <p>backend</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the module parameter corresponding to the key. The value constraints of the collection configuration are verified by DLC Service.</p>
             * 
             * <strong>example:</strong>
             * <p>NonCupti</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Params build() {
                return new Params(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class Modules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Params")
        private java.util.List<Params> params;

        private Modules(Builder builder) {
            this.name = builder.name;
            this.params = builder.params;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Modules create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return params
         */
        public java.util.List<Params> getParams() {
            return this.params;
        }

        public static final class Builder {
            private String name; 
            private java.util.List<Params> params; 

            private Builder() {
            } 

            private Builder(Modules model) {
                this.name = model.name;
                this.params = model.params;
            } 

            /**
             * <p>The name of the collection module. Valid values: gpucuda-metric, cpu-stack, and gpu-kernel. GpuKernel is an alias for gpu-kernel.</p>
             * 
             * <strong>example:</strong>
             * <p>gpu-kernel</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The gpu-kernel module supports parameter configuration.</p>
             */
            public Builder params(java.util.List<Params> params) {
                this.params = params;
                return this;
            }

            public Modules build() {
                return new Modules(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class ProfileSpec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Modules")
        private java.util.List<Modules> modules;

        @com.aliyun.core.annotation.NameInMap("WindowSeconds")
        @com.aliyun.core.annotation.Validation(maximum = 300, minimum = 5)
        private Integer windowSeconds;

        private ProfileSpec(Builder builder) {
            this.modules = builder.modules;
            this.windowSeconds = builder.windowSeconds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProfileSpec create() {
            return builder().build();
        }

        /**
         * @return modules
         */
        public java.util.List<Modules> getModules() {
            return this.modules;
        }

        /**
         * @return windowSeconds
         */
        public Integer getWindowSeconds() {
            return this.windowSeconds;
        }

        public static final class Builder {
            private java.util.List<Modules> modules; 
            private Integer windowSeconds; 

            private Builder() {
            } 

            private Builder(ProfileSpec model) {
                this.modules = model.modules;
                this.windowSeconds = model.windowSeconds;
            } 

            /**
             * <p>If this parameter is not specified, cpu-stack and gpu-kernel are used. When you specify a module, you must provide the Name parameter. When you specify a parameter item, you must provide both the Key and Value parameters.</p>
             */
            public Builder modules(java.util.List<Modules> modules) {
                this.modules = modules;
                return this;
            }

            /**
             * <p>The capture window for continuous profiling, in seconds. Valid values: 5 to 300. If this parameter is not specified, the default value 30 is used.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder windowSeconds(Integer windowSeconds) {
                this.windowSeconds = windowSeconds;
                return this;
            }

            public ProfileSpec build() {
                return new ProfileSpec(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class DetailErrorInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddJobLevelBlacklist")
        private Boolean addJobLevelBlacklist;

        @com.aliyun.core.annotation.NameInMap("AddNodeToBlacklist")
        private Boolean addNodeToBlacklist;

        @com.aliyun.core.annotation.NameInMap("DetailErrorMsg")
        private String detailErrorMsg;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMsg")
        private String errorMsg;

        @com.aliyun.core.annotation.NameInMap("ErrorSource")
        private String errorSource;

        @com.aliyun.core.annotation.NameInMap("Node")
        private String node;

        @com.aliyun.core.annotation.NameInMap("Pod")
        private String pod;

        @com.aliyun.core.annotation.NameInMap("TriggerRestart")
        private Boolean triggerRestart;

        private DetailErrorInfoList(Builder builder) {
            this.addJobLevelBlacklist = builder.addJobLevelBlacklist;
            this.addNodeToBlacklist = builder.addNodeToBlacklist;
            this.detailErrorMsg = builder.detailErrorMsg;
            this.errorCode = builder.errorCode;
            this.errorMsg = builder.errorMsg;
            this.errorSource = builder.errorSource;
            this.node = builder.node;
            this.pod = builder.pod;
            this.triggerRestart = builder.triggerRestart;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DetailErrorInfoList create() {
            return builder().build();
        }

        /**
         * @return addJobLevelBlacklist
         */
        public Boolean getAddJobLevelBlacklist() {
            return this.addJobLevelBlacklist;
        }

        /**
         * @return addNodeToBlacklist
         */
        public Boolean getAddNodeToBlacklist() {
            return this.addNodeToBlacklist;
        }

        /**
         * @return detailErrorMsg
         */
        public String getDetailErrorMsg() {
            return this.detailErrorMsg;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMsg
         */
        public String getErrorMsg() {
            return this.errorMsg;
        }

        /**
         * @return errorSource
         */
        public String getErrorSource() {
            return this.errorSource;
        }

        /**
         * @return node
         */
        public String getNode() {
            return this.node;
        }

        /**
         * @return pod
         */
        public String getPod() {
            return this.pod;
        }

        /**
         * @return triggerRestart
         */
        public Boolean getTriggerRestart() {
            return this.triggerRestart;
        }

        public static final class Builder {
            private Boolean addJobLevelBlacklist; 
            private Boolean addNodeToBlacklist; 
            private String detailErrorMsg; 
            private String errorCode; 
            private String errorMsg; 
            private String errorSource; 
            private String node; 
            private String pod; 
            private Boolean triggerRestart; 

            private Builder() {
            } 

            private Builder(DetailErrorInfoList model) {
                this.addJobLevelBlacklist = model.addJobLevelBlacklist;
                this.addNodeToBlacklist = model.addNodeToBlacklist;
                this.detailErrorMsg = model.detailErrorMsg;
                this.errorCode = model.errorCode;
                this.errorMsg = model.errorMsg;
                this.errorSource = model.errorSource;
                this.node = model.node;
                this.pod = model.pod;
                this.triggerRestart = model.triggerRestart;
            } 

            /**
             * <p>The job blacklist.</p>
             */
            public Builder addJobLevelBlacklist(Boolean addJobLevelBlacklist) {
                this.addJobLevelBlacklist = addJobLevelBlacklist;
                return this;
            }

            /**
             * <p>The node blacklist.</p>
             */
            public Builder addNodeToBlacklist(Boolean addNodeToBlacklist) {
                this.addNodeToBlacklist = addNodeToBlacklist;
                return this;
            }

            /**
             * <p>The detailed error message.</p>
             * 
             * <strong>example:</strong>
             * <p>The training process exited with a non-zero status.</p>
             */
            public Builder detailErrorMsg(String detailErrorMsg) {
                this.detailErrorMsg = detailErrorMsg;
                return this;
            }

            /**
             * <p>The error code.</p>
             * 
             * <strong>example:</strong>
             * <p>499</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The fault message.</p>
             * 
             * <strong>example:</strong>
             * <p>Training process exited unexpectedly.</p>
             */
            public Builder errorMsg(String errorMsg) {
                this.errorMsg = errorMsg;
                return this;
            }

            /**
             * <p>The error source.</p>
             * 
             * <strong>example:</strong>
             * <p>AIMaster</p>
             */
            public Builder errorSource(String errorSource) {
                this.errorSource = errorSource;
                return this;
            }

            /**
             * <p>The node.</p>
             * 
             * <strong>example:</strong>
             * <p>i-a</p>
             */
            public Builder node(String node) {
                this.node = node;
                return this;
            }

            /**
             * <p>The instance.</p>
             * 
             * <strong>example:</strong>
             * <p>dlc-example-master-0</p>
             */
            public Builder pod(String pod) {
                this.pod = pod;
                return this;
            }

            /**
             * <p>Indicates whether a restart is triggered.</p>
             */
            public Builder triggerRestart(Boolean triggerRestart) {
                this.triggerRestart = triggerRestart;
                return this;
            }

            public DetailErrorInfoList build() {
                return new DetailErrorInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class RestartRecord extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DetailErrorInfoList")
        private java.util.List<DetailErrorInfoList> detailErrorInfoList;

        @com.aliyun.core.annotation.NameInMap("JobRestartCount")
        private Long jobRestartCount;

        @com.aliyun.core.annotation.NameInMap("OccurPhase")
        private String occurPhase;

        @com.aliyun.core.annotation.NameInMap("OccurTime")
        private String occurTime;

        @com.aliyun.core.annotation.NameInMap("Reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("RestartDurationInSec")
        private Long restartDurationInSec;

        @com.aliyun.core.annotation.NameInMap("RestartFailReason")
        private String restartFailReason;

        @com.aliyun.core.annotation.NameInMap("RestartLevelType")
        private String restartLevelType;

        @com.aliyun.core.annotation.NameInMap("RestartPods")
        private java.util.List<String> restartPods;

        @com.aliyun.core.annotation.NameInMap("RestartRoles")
        private java.util.List<String> restartRoles;

        @com.aliyun.core.annotation.NameInMap("RestartStatus")
        private String restartStatus;

        @com.aliyun.core.annotation.NameInMap("TriggerID")
        private String triggerID;

        private RestartRecord(Builder builder) {
            this.detailErrorInfoList = builder.detailErrorInfoList;
            this.jobRestartCount = builder.jobRestartCount;
            this.occurPhase = builder.occurPhase;
            this.occurTime = builder.occurTime;
            this.reason = builder.reason;
            this.restartDurationInSec = builder.restartDurationInSec;
            this.restartFailReason = builder.restartFailReason;
            this.restartLevelType = builder.restartLevelType;
            this.restartPods = builder.restartPods;
            this.restartRoles = builder.restartRoles;
            this.restartStatus = builder.restartStatus;
            this.triggerID = builder.triggerID;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RestartRecord create() {
            return builder().build();
        }

        /**
         * @return detailErrorInfoList
         */
        public java.util.List<DetailErrorInfoList> getDetailErrorInfoList() {
            return this.detailErrorInfoList;
        }

        /**
         * @return jobRestartCount
         */
        public Long getJobRestartCount() {
            return this.jobRestartCount;
        }

        /**
         * @return occurPhase
         */
        public String getOccurPhase() {
            return this.occurPhase;
        }

        /**
         * @return occurTime
         */
        public String getOccurTime() {
            return this.occurTime;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return restartDurationInSec
         */
        public Long getRestartDurationInSec() {
            return this.restartDurationInSec;
        }

        /**
         * @return restartFailReason
         */
        public String getRestartFailReason() {
            return this.restartFailReason;
        }

        /**
         * @return restartLevelType
         */
        public String getRestartLevelType() {
            return this.restartLevelType;
        }

        /**
         * @return restartPods
         */
        public java.util.List<String> getRestartPods() {
            return this.restartPods;
        }

        /**
         * @return restartRoles
         */
        public java.util.List<String> getRestartRoles() {
            return this.restartRoles;
        }

        /**
         * @return restartStatus
         */
        public String getRestartStatus() {
            return this.restartStatus;
        }

        /**
         * @return triggerID
         */
        public String getTriggerID() {
            return this.triggerID;
        }

        public static final class Builder {
            private java.util.List<DetailErrorInfoList> detailErrorInfoList; 
            private Long jobRestartCount; 
            private String occurPhase; 
            private String occurTime; 
            private String reason; 
            private Long restartDurationInSec; 
            private String restartFailReason; 
            private String restartLevelType; 
            private java.util.List<String> restartPods; 
            private java.util.List<String> restartRoles; 
            private String restartStatus; 
            private String triggerID; 

            private Builder() {
            } 

            private Builder(RestartRecord model) {
                this.detailErrorInfoList = model.detailErrorInfoList;
                this.jobRestartCount = model.jobRestartCount;
                this.occurPhase = model.occurPhase;
                this.occurTime = model.occurTime;
                this.reason = model.reason;
                this.restartDurationInSec = model.restartDurationInSec;
                this.restartFailReason = model.restartFailReason;
                this.restartLevelType = model.restartLevelType;
                this.restartPods = model.restartPods;
                this.restartRoles = model.restartRoles;
                this.restartStatus = model.restartStatus;
                this.triggerID = model.triggerID;
            } 

            /**
             * <p>The fault message list.</p>
             */
            public Builder detailErrorInfoList(java.util.List<DetailErrorInfoList> detailErrorInfoList) {
                this.detailErrorInfoList = detailErrorInfoList;
                return this;
            }

            /**
             * <p>The number of job restarts.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder jobRestartCount(Long jobRestartCount) {
                this.jobRestartCount = jobRestartCount;
                return this;
            }

            /**
             * <p>The phase in which the event occurred.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder occurPhase(String occurPhase) {
                this.occurPhase = occurPhase;
                return this;
            }

            /**
             * <p>The time when the event occurred.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-01T00:00:00Z</p>
             */
            public Builder occurTime(String occurTime) {
                this.occurTime = occurTime;
                return this;
            }

            /**
             * <p>The reason.</p>
             * 
             * <strong>example:</strong>
             * <p>Training process exited unexpectedly.</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The restart duration in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder restartDurationInSec(Long restartDurationInSec) {
                this.restartDurationInSec = restartDurationInSec;
                return this;
            }

            /**
             * <p>The reason for the restart failure.</p>
             * 
             * <strong>example:</strong>
             * <p>Timed out waiting for the replacement pod.</p>
             */
            public Builder restartFailReason(String restartFailReason) {
                this.restartFailReason = restartFailReason;
                return this;
            }

            /**
             * <p>The restart level, such as pod-level restart or job-level restart.</p>
             * 
             * <strong>example:</strong>
             * <p>JobLevel</p>
             */
            public Builder restartLevelType(String restartLevelType) {
                this.restartLevelType = restartLevelType;
                return this;
            }

            /**
             * <p>The list of instance names that are individually rebuilt by pod in the same recovery batch.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;dlc1234567890abc-rollout-0&quot;]</p>
             */
            public Builder restartPods(java.util.List<String> restartPods) {
                this.restartPods = restartPods;
                return this;
            }

            /**
             * <p>The list of role names that are rebuilt as a whole group by role in the current recovery batch.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;trainer&quot;]</p>
             */
            public Builder restartRoles(java.util.List<String> restartRoles) {
                this.restartRoles = restartRoles;
                return this;
            }

            /**
             * <p>The restart status.</p>
             * 
             * <strong>example:</strong>
             * <p>Succeeded</p>
             */
            public Builder restartStatus(String restartStatus) {
                this.restartStatus = restartStatus;
                return this;
            }

            /**
             * <p>TriggerID</p>
             * 
             * <strong>example:</strong>
             * <p>trigger-example-001</p>
             */
            public Builder triggerID(String triggerID) {
                this.triggerID = triggerID;
                return this;
            }

            public RestartRecord build() {
                return new RestartRecord(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobResponseBody</p>
     */
    public static class UserVpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DefaultRoute")
        private String defaultRoute;

        @com.aliyun.core.annotation.NameInMap("ExtendedCidrs")
        private java.util.List<String> extendedCidrs;

        @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
        private String securityGroupId;

        @com.aliyun.core.annotation.NameInMap("SwitchId")
        private String switchId;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        private UserVpc(Builder builder) {
            this.defaultRoute = builder.defaultRoute;
            this.extendedCidrs = builder.extendedCidrs;
            this.securityGroupId = builder.securityGroupId;
            this.switchId = builder.switchId;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserVpc create() {
            return builder().build();
        }

        /**
         * @return defaultRoute
         */
        public String getDefaultRoute() {
            return this.defaultRoute;
        }

        /**
         * @return extendedCidrs
         */
        public java.util.List<String> getExtendedCidrs() {
            return this.extendedCidrs;
        }

        /**
         * @return securityGroupId
         */
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        /**
         * @return switchId
         */
        public String getSwitchId() {
            return this.switchId;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private String defaultRoute; 
            private java.util.List<String> extendedCidrs; 
            private String securityGroupId; 
            private String switchId; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(UserVpc model) {
                this.defaultRoute = model.defaultRoute;
                this.extendedCidrs = model.extendedCidrs;
                this.securityGroupId = model.securityGroupId;
                this.switchId = model.switchId;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The default route. This parameter is valid only for general-purpose compute resources. Valid values:</p>
             * <p>eth0: Uses the default network interface controller (NIC) to access external networks through the public gateway.
             * eth1: Uses the user elastic network interfaces (ENIs) to access external networks through the private gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>eth0</p>
             */
            public Builder defaultRoute(String defaultRoute) {
                this.defaultRoute = defaultRoute;
                return this;
            }

            /**
             * <p>The extended CIDR block. Example: 192.168.0.1/24.</p>
             */
            public Builder extendedCidrs(java.util.List<String> extendedCidrs) {
                this.extendedCidrs = extendedCidrs;
                return this;
            }

            /**
             * <p>The ID of the user security group.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-abcdef****</p>
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * <p>The ID of the user vSwitch.</p>
             * 
             * <strong>example:</strong>
             * <p>vs-abcdef****</p>
             */
            public Builder switchId(String switchId) {
                this.switchId = switchId;
                return this;
            }

            /**
             * <p>The ID of the user VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-abcdef****</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public UserVpc build() {
                return new UserVpc(this);
            } 

        } 

    }
}
