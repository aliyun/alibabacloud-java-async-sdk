// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeServerResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeServerResponseBody</p>
 */
public class DescribeServerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AgentPort")
    private Integer agentPort;

    @com.aliyun.core.annotation.NameInMap("AgentVersion")
    private String agentVersion;

    @com.aliyun.core.annotation.NameInMap("Alias")
    private String alias;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("ConnectionStatus")
    private String connectionStatus;

    @com.aliyun.core.annotation.NameInMap("Consistent")
    private Boolean consistent;

    @com.aliyun.core.annotation.NameInMap("Cpu")
    private Integer cpu;

    @com.aliyun.core.annotation.NameInMap("CrashConsistentPointPolicy")
    private String crashConsistentPointPolicy;

    @com.aliyun.core.annotation.NameInMap("Disks")
    private String disks;

    @com.aliyun.core.annotation.NameInMap("Errno")
    private String errno;

    @com.aliyun.core.annotation.NameInMap("FullSyncCurrentSize")
    private Long fullSyncCurrentSize;

    @com.aliyun.core.annotation.NameInMap("FullSyncProgress")
    private Integer fullSyncProgress;

    @com.aliyun.core.annotation.NameInMap("FullSyncStartTime")
    private Long fullSyncStartTime;

    @com.aliyun.core.annotation.NameInMap("FullSyncTotalSize")
    private Long fullSyncTotalSize;

    @com.aliyun.core.annotation.NameInMap("Hostname")
    private String hostname;

    @com.aliyun.core.annotation.NameInMap("IncrementalSyncStartTime")
    private Long incrementalSyncStartTime;

    @com.aliyun.core.annotation.NameInMap("IpAddress")
    private String ipAddress;

    @com.aliyun.core.annotation.NameInMap("LatestRecoveryPointTime")
    private String latestRecoveryPointTime;

    @com.aliyun.core.annotation.NameInMap("Memory")
    private Long memory;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Operations")
    private String operations;

    @com.aliyun.core.annotation.NameInMap("OriginalInstanceId")
    private String originalInstanceId;

    @com.aliyun.core.annotation.NameInMap("OsDetail")
    private String osDetail;

    @com.aliyun.core.annotation.NameInMap("OsType")
    private String osType;

    @com.aliyun.core.annotation.NameInMap("PrimarySiteId")
    private String primarySiteId;

    @com.aliyun.core.annotation.NameInMap("RecoveredInstanceId")
    private String recoveredInstanceId;

    @com.aliyun.core.annotation.NameInMap("RecoveredIpAddress")
    private String recoveredIpAddress;

    @com.aliyun.core.annotation.NameInMap("RecoveryCpu")
    private Integer recoveryCpu;

    @com.aliyun.core.annotation.NameInMap("RecoveryEssdPerformanceLevel")
    private String recoveryEssdPerformanceLevel;

    @com.aliyun.core.annotation.NameInMap("RecoveryInstanceName")
    private String recoveryInstanceName;

    @com.aliyun.core.annotation.NameInMap("RecoveryInstanceType")
    private String recoveryInstanceType;

    @com.aliyun.core.annotation.NameInMap("RecoveryIpAddress")
    private String recoveryIpAddress;

    @com.aliyun.core.annotation.NameInMap("RecoveryMemory")
    private Long recoveryMemory;

    @com.aliyun.core.annotation.NameInMap("RecoveryNetwork")
    private String recoveryNetwork;

    @com.aliyun.core.annotation.NameInMap("RecoveryPostScriptContent")
    private String recoveryPostScriptContent;

    @com.aliyun.core.annotation.NameInMap("RecoveryPostScriptType")
    private String recoveryPostScriptType;

    @com.aliyun.core.annotation.NameInMap("RecoveryReserveIp")
    private Boolean recoveryReserveIp;

    @com.aliyun.core.annotation.NameInMap("RecoveryUseDhcp")
    private Boolean recoveryUseDhcp;

    @com.aliyun.core.annotation.NameInMap("RecoveryUseEssd")
    private Boolean recoveryUseEssd;

    @com.aliyun.core.annotation.NameInMap("RecoveryUseSsd")
    private Boolean recoveryUseSsd;

    @com.aliyun.core.annotation.NameInMap("ReplicationInfrastructureId")
    private String replicationInfrastructureId;

    @com.aliyun.core.annotation.NameInMap("ReplicationInfrastructureType")
    private String replicationInfrastructureType;

    @com.aliyun.core.annotation.NameInMap("ReplicationNetwork")
    private String replicationNetwork;

    @com.aliyun.core.annotation.NameInMap("ReplicationUseDhcp")
    private Boolean replicationUseDhcp;

    @com.aliyun.core.annotation.NameInMap("ReplicationUseEssd")
    private Boolean replicationUseEssd;

    @com.aliyun.core.annotation.NameInMap("ReplicationUseOriginalInstance")
    private Boolean replicationUseOriginalInstance;

    @com.aliyun.core.annotation.NameInMap("ReplicationUseSsd")
    private Boolean replicationUseSsd;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Rpo")
    private Integer rpo;

    @com.aliyun.core.annotation.NameInMap("SecondarySiteId")
    private String secondarySiteId;

    @com.aliyun.core.annotation.NameInMap("ServerId")
    private String serverId;

    @com.aliyun.core.annotation.NameInMap("SourceGatewayVersion")
    private String sourceGatewayVersion;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TargetGatewayVersion")
    private String targetGatewayVersion;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("TestFailoverStatus")
    private String testFailoverStatus;

    @com.aliyun.core.annotation.NameInMap("TestRecoveredInstanceId")
    private String testRecoveredInstanceId;

    @com.aliyun.core.annotation.NameInMap("TestRecoveredInstanceName")
    private String testRecoveredInstanceName;

    @com.aliyun.core.annotation.NameInMap("TestRecoveredIpAddress")
    private String testRecoveredIpAddress;

    private DescribeServerResponseBody(Builder builder) {
        this.agentPort = builder.agentPort;
        this.agentVersion = builder.agentVersion;
        this.alias = builder.alias;
        this.code = builder.code;
        this.connectionStatus = builder.connectionStatus;
        this.consistent = builder.consistent;
        this.cpu = builder.cpu;
        this.crashConsistentPointPolicy = builder.crashConsistentPointPolicy;
        this.disks = builder.disks;
        this.errno = builder.errno;
        this.fullSyncCurrentSize = builder.fullSyncCurrentSize;
        this.fullSyncProgress = builder.fullSyncProgress;
        this.fullSyncStartTime = builder.fullSyncStartTime;
        this.fullSyncTotalSize = builder.fullSyncTotalSize;
        this.hostname = builder.hostname;
        this.incrementalSyncStartTime = builder.incrementalSyncStartTime;
        this.ipAddress = builder.ipAddress;
        this.latestRecoveryPointTime = builder.latestRecoveryPointTime;
        this.memory = builder.memory;
        this.message = builder.message;
        this.operations = builder.operations;
        this.originalInstanceId = builder.originalInstanceId;
        this.osDetail = builder.osDetail;
        this.osType = builder.osType;
        this.primarySiteId = builder.primarySiteId;
        this.recoveredInstanceId = builder.recoveredInstanceId;
        this.recoveredIpAddress = builder.recoveredIpAddress;
        this.recoveryCpu = builder.recoveryCpu;
        this.recoveryEssdPerformanceLevel = builder.recoveryEssdPerformanceLevel;
        this.recoveryInstanceName = builder.recoveryInstanceName;
        this.recoveryInstanceType = builder.recoveryInstanceType;
        this.recoveryIpAddress = builder.recoveryIpAddress;
        this.recoveryMemory = builder.recoveryMemory;
        this.recoveryNetwork = builder.recoveryNetwork;
        this.recoveryPostScriptContent = builder.recoveryPostScriptContent;
        this.recoveryPostScriptType = builder.recoveryPostScriptType;
        this.recoveryReserveIp = builder.recoveryReserveIp;
        this.recoveryUseDhcp = builder.recoveryUseDhcp;
        this.recoveryUseEssd = builder.recoveryUseEssd;
        this.recoveryUseSsd = builder.recoveryUseSsd;
        this.replicationInfrastructureId = builder.replicationInfrastructureId;
        this.replicationInfrastructureType = builder.replicationInfrastructureType;
        this.replicationNetwork = builder.replicationNetwork;
        this.replicationUseDhcp = builder.replicationUseDhcp;
        this.replicationUseEssd = builder.replicationUseEssd;
        this.replicationUseOriginalInstance = builder.replicationUseOriginalInstance;
        this.replicationUseSsd = builder.replicationUseSsd;
        this.requestId = builder.requestId;
        this.rpo = builder.rpo;
        this.secondarySiteId = builder.secondarySiteId;
        this.serverId = builder.serverId;
        this.sourceGatewayVersion = builder.sourceGatewayVersion;
        this.status = builder.status;
        this.success = builder.success;
        this.targetGatewayVersion = builder.targetGatewayVersion;
        this.taskId = builder.taskId;
        this.testFailoverStatus = builder.testFailoverStatus;
        this.testRecoveredInstanceId = builder.testRecoveredInstanceId;
        this.testRecoveredInstanceName = builder.testRecoveredInstanceName;
        this.testRecoveredIpAddress = builder.testRecoveredIpAddress;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeServerResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentPort
     */
    public Integer getAgentPort() {
        return this.agentPort;
    }

    /**
     * @return agentVersion
     */
    public String getAgentVersion() {
        return this.agentVersion;
    }

    /**
     * @return alias
     */
    public String getAlias() {
        return this.alias;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return connectionStatus
     */
    public String getConnectionStatus() {
        return this.connectionStatus;
    }

    /**
     * @return consistent
     */
    public Boolean getConsistent() {
        return this.consistent;
    }

    /**
     * @return cpu
     */
    public Integer getCpu() {
        return this.cpu;
    }

    /**
     * @return crashConsistentPointPolicy
     */
    public String getCrashConsistentPointPolicy() {
        return this.crashConsistentPointPolicy;
    }

    /**
     * @return disks
     */
    public String getDisks() {
        return this.disks;
    }

    /**
     * @return errno
     */
    public String getErrno() {
        return this.errno;
    }

    /**
     * @return fullSyncCurrentSize
     */
    public Long getFullSyncCurrentSize() {
        return this.fullSyncCurrentSize;
    }

    /**
     * @return fullSyncProgress
     */
    public Integer getFullSyncProgress() {
        return this.fullSyncProgress;
    }

    /**
     * @return fullSyncStartTime
     */
    public Long getFullSyncStartTime() {
        return this.fullSyncStartTime;
    }

    /**
     * @return fullSyncTotalSize
     */
    public Long getFullSyncTotalSize() {
        return this.fullSyncTotalSize;
    }

    /**
     * @return hostname
     */
    public String getHostname() {
        return this.hostname;
    }

    /**
     * @return incrementalSyncStartTime
     */
    public Long getIncrementalSyncStartTime() {
        return this.incrementalSyncStartTime;
    }

    /**
     * @return ipAddress
     */
    public String getIpAddress() {
        return this.ipAddress;
    }

    /**
     * @return latestRecoveryPointTime
     */
    public String getLatestRecoveryPointTime() {
        return this.latestRecoveryPointTime;
    }

    /**
     * @return memory
     */
    public Long getMemory() {
        return this.memory;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return operations
     */
    public String getOperations() {
        return this.operations;
    }

    /**
     * @return originalInstanceId
     */
    public String getOriginalInstanceId() {
        return this.originalInstanceId;
    }

    /**
     * @return osDetail
     */
    public String getOsDetail() {
        return this.osDetail;
    }

    /**
     * @return osType
     */
    public String getOsType() {
        return this.osType;
    }

    /**
     * @return primarySiteId
     */
    public String getPrimarySiteId() {
        return this.primarySiteId;
    }

    /**
     * @return recoveredInstanceId
     */
    public String getRecoveredInstanceId() {
        return this.recoveredInstanceId;
    }

    /**
     * @return recoveredIpAddress
     */
    public String getRecoveredIpAddress() {
        return this.recoveredIpAddress;
    }

    /**
     * @return recoveryCpu
     */
    public Integer getRecoveryCpu() {
        return this.recoveryCpu;
    }

    /**
     * @return recoveryEssdPerformanceLevel
     */
    public String getRecoveryEssdPerformanceLevel() {
        return this.recoveryEssdPerformanceLevel;
    }

    /**
     * @return recoveryInstanceName
     */
    public String getRecoveryInstanceName() {
        return this.recoveryInstanceName;
    }

    /**
     * @return recoveryInstanceType
     */
    public String getRecoveryInstanceType() {
        return this.recoveryInstanceType;
    }

    /**
     * @return recoveryIpAddress
     */
    public String getRecoveryIpAddress() {
        return this.recoveryIpAddress;
    }

    /**
     * @return recoveryMemory
     */
    public Long getRecoveryMemory() {
        return this.recoveryMemory;
    }

    /**
     * @return recoveryNetwork
     */
    public String getRecoveryNetwork() {
        return this.recoveryNetwork;
    }

    /**
     * @return recoveryPostScriptContent
     */
    public String getRecoveryPostScriptContent() {
        return this.recoveryPostScriptContent;
    }

    /**
     * @return recoveryPostScriptType
     */
    public String getRecoveryPostScriptType() {
        return this.recoveryPostScriptType;
    }

    /**
     * @return recoveryReserveIp
     */
    public Boolean getRecoveryReserveIp() {
        return this.recoveryReserveIp;
    }

    /**
     * @return recoveryUseDhcp
     */
    public Boolean getRecoveryUseDhcp() {
        return this.recoveryUseDhcp;
    }

    /**
     * @return recoveryUseEssd
     */
    public Boolean getRecoveryUseEssd() {
        return this.recoveryUseEssd;
    }

    /**
     * @return recoveryUseSsd
     */
    public Boolean getRecoveryUseSsd() {
        return this.recoveryUseSsd;
    }

    /**
     * @return replicationInfrastructureId
     */
    public String getReplicationInfrastructureId() {
        return this.replicationInfrastructureId;
    }

    /**
     * @return replicationInfrastructureType
     */
    public String getReplicationInfrastructureType() {
        return this.replicationInfrastructureType;
    }

    /**
     * @return replicationNetwork
     */
    public String getReplicationNetwork() {
        return this.replicationNetwork;
    }

    /**
     * @return replicationUseDhcp
     */
    public Boolean getReplicationUseDhcp() {
        return this.replicationUseDhcp;
    }

    /**
     * @return replicationUseEssd
     */
    public Boolean getReplicationUseEssd() {
        return this.replicationUseEssd;
    }

    /**
     * @return replicationUseOriginalInstance
     */
    public Boolean getReplicationUseOriginalInstance() {
        return this.replicationUseOriginalInstance;
    }

    /**
     * @return replicationUseSsd
     */
    public Boolean getReplicationUseSsd() {
        return this.replicationUseSsd;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return rpo
     */
    public Integer getRpo() {
        return this.rpo;
    }

    /**
     * @return secondarySiteId
     */
    public String getSecondarySiteId() {
        return this.secondarySiteId;
    }

    /**
     * @return serverId
     */
    public String getServerId() {
        return this.serverId;
    }

    /**
     * @return sourceGatewayVersion
     */
    public String getSourceGatewayVersion() {
        return this.sourceGatewayVersion;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return targetGatewayVersion
     */
    public String getTargetGatewayVersion() {
        return this.targetGatewayVersion;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return testFailoverStatus
     */
    public String getTestFailoverStatus() {
        return this.testFailoverStatus;
    }

    /**
     * @return testRecoveredInstanceId
     */
    public String getTestRecoveredInstanceId() {
        return this.testRecoveredInstanceId;
    }

    /**
     * @return testRecoveredInstanceName
     */
    public String getTestRecoveredInstanceName() {
        return this.testRecoveredInstanceName;
    }

    /**
     * @return testRecoveredIpAddress
     */
    public String getTestRecoveredIpAddress() {
        return this.testRecoveredIpAddress;
    }

    public static final class Builder {
        private Integer agentPort; 
        private String agentVersion; 
        private String alias; 
        private String code; 
        private String connectionStatus; 
        private Boolean consistent; 
        private Integer cpu; 
        private String crashConsistentPointPolicy; 
        private String disks; 
        private String errno; 
        private Long fullSyncCurrentSize; 
        private Integer fullSyncProgress; 
        private Long fullSyncStartTime; 
        private Long fullSyncTotalSize; 
        private String hostname; 
        private Long incrementalSyncStartTime; 
        private String ipAddress; 
        private String latestRecoveryPointTime; 
        private Long memory; 
        private String message; 
        private String operations; 
        private String originalInstanceId; 
        private String osDetail; 
        private String osType; 
        private String primarySiteId; 
        private String recoveredInstanceId; 
        private String recoveredIpAddress; 
        private Integer recoveryCpu; 
        private String recoveryEssdPerformanceLevel; 
        private String recoveryInstanceName; 
        private String recoveryInstanceType; 
        private String recoveryIpAddress; 
        private Long recoveryMemory; 
        private String recoveryNetwork; 
        private String recoveryPostScriptContent; 
        private String recoveryPostScriptType; 
        private Boolean recoveryReserveIp; 
        private Boolean recoveryUseDhcp; 
        private Boolean recoveryUseEssd; 
        private Boolean recoveryUseSsd; 
        private String replicationInfrastructureId; 
        private String replicationInfrastructureType; 
        private String replicationNetwork; 
        private Boolean replicationUseDhcp; 
        private Boolean replicationUseEssd; 
        private Boolean replicationUseOriginalInstance; 
        private Boolean replicationUseSsd; 
        private String requestId; 
        private Integer rpo; 
        private String secondarySiteId; 
        private String serverId; 
        private String sourceGatewayVersion; 
        private String status; 
        private Boolean success; 
        private String targetGatewayVersion; 
        private String taskId; 
        private String testFailoverStatus; 
        private String testRecoveredInstanceId; 
        private String testRecoveredInstanceName; 
        private String testRecoveredIpAddress; 

        private Builder() {
        } 

        private Builder(DescribeServerResponseBody model) {
            this.agentPort = model.agentPort;
            this.agentVersion = model.agentVersion;
            this.alias = model.alias;
            this.code = model.code;
            this.connectionStatus = model.connectionStatus;
            this.consistent = model.consistent;
            this.cpu = model.cpu;
            this.crashConsistentPointPolicy = model.crashConsistentPointPolicy;
            this.disks = model.disks;
            this.errno = model.errno;
            this.fullSyncCurrentSize = model.fullSyncCurrentSize;
            this.fullSyncProgress = model.fullSyncProgress;
            this.fullSyncStartTime = model.fullSyncStartTime;
            this.fullSyncTotalSize = model.fullSyncTotalSize;
            this.hostname = model.hostname;
            this.incrementalSyncStartTime = model.incrementalSyncStartTime;
            this.ipAddress = model.ipAddress;
            this.latestRecoveryPointTime = model.latestRecoveryPointTime;
            this.memory = model.memory;
            this.message = model.message;
            this.operations = model.operations;
            this.originalInstanceId = model.originalInstanceId;
            this.osDetail = model.osDetail;
            this.osType = model.osType;
            this.primarySiteId = model.primarySiteId;
            this.recoveredInstanceId = model.recoveredInstanceId;
            this.recoveredIpAddress = model.recoveredIpAddress;
            this.recoveryCpu = model.recoveryCpu;
            this.recoveryEssdPerformanceLevel = model.recoveryEssdPerformanceLevel;
            this.recoveryInstanceName = model.recoveryInstanceName;
            this.recoveryInstanceType = model.recoveryInstanceType;
            this.recoveryIpAddress = model.recoveryIpAddress;
            this.recoveryMemory = model.recoveryMemory;
            this.recoveryNetwork = model.recoveryNetwork;
            this.recoveryPostScriptContent = model.recoveryPostScriptContent;
            this.recoveryPostScriptType = model.recoveryPostScriptType;
            this.recoveryReserveIp = model.recoveryReserveIp;
            this.recoveryUseDhcp = model.recoveryUseDhcp;
            this.recoveryUseEssd = model.recoveryUseEssd;
            this.recoveryUseSsd = model.recoveryUseSsd;
            this.replicationInfrastructureId = model.replicationInfrastructureId;
            this.replicationInfrastructureType = model.replicationInfrastructureType;
            this.replicationNetwork = model.replicationNetwork;
            this.replicationUseDhcp = model.replicationUseDhcp;
            this.replicationUseEssd = model.replicationUseEssd;
            this.replicationUseOriginalInstance = model.replicationUseOriginalInstance;
            this.replicationUseSsd = model.replicationUseSsd;
            this.requestId = model.requestId;
            this.rpo = model.rpo;
            this.secondarySiteId = model.secondarySiteId;
            this.serverId = model.serverId;
            this.sourceGatewayVersion = model.sourceGatewayVersion;
            this.status = model.status;
            this.success = model.success;
            this.targetGatewayVersion = model.targetGatewayVersion;
            this.taskId = model.taskId;
            this.testFailoverStatus = model.testFailoverStatus;
            this.testRecoveredInstanceId = model.testRecoveredInstanceId;
            this.testRecoveredInstanceName = model.testRecoveredInstanceName;
            this.testRecoveredIpAddress = model.testRecoveredIpAddress;
        } 

        /**
         * <p>The client agent port.</p>
         * 
         * <strong>example:</strong>
         * <p>9080</p>
         */
        public Builder agentPort(Integer agentPort) {
            this.agentPort = agentPort;
            return this;
        }

        /**
         * <p>The client version.</p>
         * 
         * <strong>example:</strong>
         * <p>3.7.3</p>
         */
        public Builder agentVersion(String agentVersion) {
            this.agentVersion = agentVersion;
            return this;
        }

        /**
         * <p>The alias.</p>
         * 
         * <strong>example:</strong>
         * <p>bsdewmpci_rz</p>
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The connection status.</p>
         * 
         * <strong>example:</strong>
         * <p>connected</p>
         */
        public Builder connectionStatus(String connectionStatus) {
            this.connectionStatus = connectionStatus;
            return this;
        }

        /**
         * <p>Indicates whether the instance is in a consistent state.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder consistent(Boolean consistent) {
            this.consistent = consistent;
            return this;
        }

        /**
         * <p>The number of CPU cores.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder cpu(Integer cpu) {
            this.cpu = cpu;
            return this;
        }

        /**
         * <p>The recovery point policy.</p>
         */
        public Builder crashConsistentPointPolicy(String crashConsistentPointPolicy) {
            this.crashConsistentPointPolicy = crashConsistentPointPolicy;
            return this;
        }

        /**
         * <p>The disk list.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;id&quot;:&quot;0&quot;,&quot;boot&quot;:true,&quot;size&quot;:500363689984}]</p>
         */
        public Builder disks(String disks) {
            this.disks = disks;
            return this;
        }

        /**
         * <p>The error cause.</p>
         * 
         * <strong>example:</strong>
         * <p>cdr.console.plugin.failed_to_connect</p>
         */
        public Builder errno(String errno) {
            this.errno = errno;
            return this;
        }

        /**
         * <p>The completed size of full replication, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>3285276688384</p>
         */
        public Builder fullSyncCurrentSize(Long fullSyncCurrentSize) {
            this.fullSyncCurrentSize = fullSyncCurrentSize;
            return this;
        }

        /**
         * <p>The progress percentage of full replication.</p>
         * 
         * <strong>example:</strong>
         * <p>17</p>
         */
        public Builder fullSyncProgress(Integer fullSyncProgress) {
            this.fullSyncProgress = fullSyncProgress;
            return this;
        }

        /**
         * <p>The start time of full replication.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder fullSyncStartTime(Long fullSyncStartTime) {
            this.fullSyncStartTime = fullSyncStartTime;
            return this;
        }

        /**
         * <p>The total size of full replication, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>365072220160</p>
         */
        public Builder fullSyncTotalSize(Long fullSyncTotalSize) {
            this.fullSyncTotalSize = fullSyncTotalSize;
            return this;
        }

        /**
         * <p>The hostname.</p>
         * 
         * <strong>example:</strong>
         * <p>iZ2ze0jazgwtuxettbk1ywZ</p>
         */
        public Builder hostname(String hostname) {
            this.hostname = hostname;
            return this;
        }

        /**
         * <p>The start time of incremental replication.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder incrementalSyncStartTime(Long incrementalSyncStartTime) {
            this.incrementalSyncStartTime = incrementalSyncStartTime;
            return this;
        }

        /**
         * <p>The IP address of the protected server.</p>
         * 
         * <strong>example:</strong>
         * <p>30.42.105.6</p>
         */
        public Builder ipAddress(String ipAddress) {
            this.ipAddress = ipAddress;
            return this;
        }

        /**
         * <p>The time when the latest recovery point was created.</p>
         * 
         * <strong>example:</strong>
         * <p>1661419052</p>
         */
        public Builder latestRecoveryPointTime(String latestRecoveryPointTime) {
            this.latestRecoveryPointTime = latestRecoveryPointTime;
            return this;
        }

        /**
         * <p>The memory size.</p>
         * 
         * <strong>example:</strong>
         * <p>8589934591</p>
         */
        public Builder memory(Long memory) {
            this.memory = memory;
            return this;
        }

        /**
         * <p>The returned message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The supported operations.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;{&quot;Resynchronize&quot;:true,&quot;TestFailover&quot;:true,&quot;TestCleanup&quot;:true,&quot;ChangeRecoveryPoint&quot;:true,&quot;UnregisterServer&quot;:true,&quot;ReversedEnableReplication&quot;:true,&quot;ReversedDisableReplication&quot;:true,&quot;DisableReplication&quot;:true,&quot;CommitFailover&quot;:true,&quot;RestartServer&quot;:true,&quot;UpgradeServer&quot;:true,&quot;ForcedFailover&quot;:true,&quot;RepairReplication&quot;:true,&quot;EnableReplication&quot;:true,&quot;TriggerReversedRegister&quot;:true,&quot;SetupAgent&quot;:true,&quot;TriggerRegister&quot;:true,&quot;CollectSupportBundle&quot;:true,&quot;Failback&quot;:true}&quot;</p>
         */
        public Builder operations(String operations) {
            this.operations = operations;
            return this;
        }

        /**
         * <p>The source instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp19axn91irnsi9204xg</p>
         */
        public Builder originalInstanceId(String originalInstanceId) {
            this.originalInstanceId = originalInstanceId;
            return this;
        }

        /**
         * <p>The operating system details.</p>
         * 
         * <strong>example:</strong>
         * <p>CentOS;7.9.2009</p>
         */
        public Builder osDetail(String osDetail) {
            this.osDetail = osDetail;
            return this;
        }

        /**
         * <p>The operating system type.</p>
         * 
         * <strong>example:</strong>
         * <p>linux</p>
         */
        public Builder osType(String osType) {
            this.osType = osType;
            return this;
        }

        /**
         * <p>The ID of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>si-0001jntih0phb0i2w1ya</p>
         */
        public Builder primarySiteId(String primarySiteId) {
            this.primarySiteId = primarySiteId;
            return this;
        }

        /**
         * <p>The ID of the failover instance.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp19axn91irnsi9204xg</p>
         */
        public Builder recoveredInstanceId(String recoveredInstanceId) {
            this.recoveredInstanceId = recoveredInstanceId;
            return this;
        }

        /**
         * <p>The IP address of the failover instance.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.2.2</p>
         */
        public Builder recoveredIpAddress(String recoveredIpAddress) {
            this.recoveredIpAddress = recoveredIpAddress;
            return this;
        }

        /**
         * <p>The number of CPU cores of the failover instance.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder recoveryCpu(Integer recoveryCpu) {
            this.recoveryCpu = recoveryCpu;
            return this;
        }

        /**
         * <p>The performance level of the ESSD used by the drill or failover instance.</p>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        public Builder recoveryEssdPerformanceLevel(String recoveryEssdPerformanceLevel) {
            this.recoveryEssdPerformanceLevel = recoveryEssdPerformanceLevel;
            return this;
        }

        /**
         * <p>The name of the instance used for failover.</p>
         * 
         * <strong>example:</strong>
         * <p>HDR_Recovery-sr-000bzkmmlwghq3soqry2</p>
         */
        public Builder recoveryInstanceName(String recoveryInstanceName) {
            this.recoveryInstanceName = recoveryInstanceName;
            return this;
        }

        /**
         * <p>The instance type used for failover.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.c5.2xlarge</p>
         */
        public Builder recoveryInstanceType(String recoveryInstanceType) {
            this.recoveryInstanceType = recoveryInstanceType;
            return this;
        }

        /**
         * <p>The manually configured IP address of the failover instance.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.2.2</p>
         */
        public Builder recoveryIpAddress(String recoveryIpAddress) {
            this.recoveryIpAddress = recoveryIpAddress;
            return this;
        }

        /**
         * <p>The memory size of the instance used for failover.</p>
         * 
         * <strong>example:</strong>
         * <p>4294967296</p>
         */
        public Builder recoveryMemory(Long recoveryMemory) {
            this.recoveryMemory = recoveryMemory;
            return this;
        }

        /**
         * <p>The vSwitch ID of the failover instance.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-uf61v3bg6r790ir22jqv4</p>
         */
        public Builder recoveryNetwork(String recoveryNetwork) {
            this.recoveryNetwork = recoveryNetwork;
            return this;
        }

        /**
         * <p>The content of the script executed after the failover instance is started.</p>
         * 
         * <strong>example:</strong>
         * <p>echo &quot;127.0.0.1 kubernetes.docker.internal&quot; &gt;&gt; /etc/hosts</p>
         */
        public Builder recoveryPostScriptContent(String recoveryPostScriptContent) {
            this.recoveryPostScriptContent = recoveryPostScriptContent;
            return this;
        }

        /**
         * <p>The type of the script executed after the drill instance is started. Valid value: SHELL.</p>
         * 
         * <strong>example:</strong>
         * <p>SHELL</p>
         */
        public Builder recoveryPostScriptType(String recoveryPostScriptType) {
            this.recoveryPostScriptType = recoveryPostScriptType;
            return this;
        }

        /**
         * <p>Specifies whether the drill instance retains the IP address of the source server. The vSwitch where the drill is performed must contain the corresponding CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder recoveryReserveIp(Boolean recoveryReserveIp) {
            this.recoveryReserveIp = recoveryReserveIp;
            return this;
        }

        /**
         * <p>Specifies whether DHCP is used to automatically assign an IP address during recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder recoveryUseDhcp(Boolean recoveryUseDhcp) {
            this.recoveryUseDhcp = recoveryUseDhcp;
            return this;
        }

        /**
         * <p>Specifies whether ESSDs are used as the cloud disk type for the failover instance.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder recoveryUseEssd(Boolean recoveryUseEssd) {
            this.recoveryUseEssd = recoveryUseEssd;
            return this;
        }

        /**
         * <p>Specifies whether standard SSDs are used as the cloud disk type for the failover instance.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder recoveryUseSsd(Boolean recoveryUseSsd) {
            this.recoveryUseSsd = recoveryUseSsd;
            return this;
        }

        /**
         * <p>The infrastructure ID of the destination site.</p>
         * 
         * <strong>example:</strong>
         * <p>is-000bzkmmlwgibbduuoff</p>
         */
        public Builder replicationInfrastructureId(String replicationInfrastructureId) {
            this.replicationInfrastructureId = replicationInfrastructureId;
            return this;
        }

        /**
         * <p>The infrastructure type used for replication.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun</p>
         */
        public Builder replicationInfrastructureType(String replicationInfrastructureType) {
            this.replicationInfrastructureType = replicationInfrastructureType;
            return this;
        }

        /**
         * <p>The vSwitch ID of the replication network.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1g0s2u3b2kbn46kiy53</p>
         */
        public Builder replicationNetwork(String replicationNetwork) {
            this.replicationNetwork = replicationNetwork;
            return this;
        }

        /**
         * <p>Specifies whether DHCP is used for replication.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder replicationUseDhcp(Boolean replicationUseDhcp) {
            this.replicationUseDhcp = replicationUseDhcp;
            return this;
        }

        /**
         * <p>Specifies whether ESSDs are used for the shadow instance.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder replicationUseEssd(Boolean replicationUseEssd) {
            this.replicationUseEssd = replicationUseEssd;
            return this;
        }

        /**
         * <p>Specifies whether the source server is used for reverse replication.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder replicationUseOriginalInstance(Boolean replicationUseOriginalInstance) {
            this.replicationUseOriginalInstance = replicationUseOriginalInstance;
            return this;
        }

        /**
         * <p>Specifies whether standard SSDs are used for the shadow instance.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder replicationUseSsd(Boolean replicationUseSsd) {
            this.replicationUseSsd = replicationUseSsd;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>BBCC4082-98DF-5804-96C6-0E74C37C5867</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The recovery point objective, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>45</p>
         */
        public Builder rpo(Integer rpo) {
            this.rpo = rpo;
            return this;
        }

        /**
         * <p>The ID of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>si-000imvpcegvbh6i5kd2u</p>
         */
        public Builder secondarySiteId(String secondarySiteId) {
            this.secondarySiteId = secondarySiteId;
            return this;
        }

        /**
         * <p>The ID of the protected server.</p>
         * 
         * <strong>example:</strong>
         * <p>sr-0005qxusucbiip0g6t93</p>
         */
        public Builder serverId(String serverId) {
            this.serverId = serverId;
            return this;
        }

        /**
         * <p>The gateway version of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>3.7.3</p>
         */
        public Builder sourceGatewayVersion(String sourceGatewayVersion) {
            this.sourceGatewayVersion = sourceGatewayVersion;
            return this;
        }

        /**
         * <p>The instance status.</p>
         * 
         * <strong>example:</strong>
         * <p>replicating</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The gateway version of the destination.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp13zgzv13am2n2z92lb</p>
         */
        public Builder targetGatewayVersion(String targetGatewayVersion) {
            this.targetGatewayVersion = targetGatewayVersion;
            return this;
        }

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>t-0004ka624vrza82g46ne</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The status of disaster recovery drills.</p>
         * 
         * <strong>example:</strong>
         * <p>testFailovered</p>
         */
        public Builder testFailoverStatus(String testFailoverStatus) {
            this.testFailoverStatus = testFailoverStatus;
            return this;
        }

        /**
         * <p>The ID of the instance used for disaster recovery drills.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp13zgzv13am2n2z92lb</p>
         */
        public Builder testRecoveredInstanceId(String testRecoveredInstanceId) {
            this.testRecoveredInstanceId = testRecoveredInstanceId;
            return this;
        }

        /**
         * <p>The name of the instance used for disaster recovery drills.</p>
         * 
         * <strong>example:</strong>
         * <p>HDR_Recovery-sr-000c2rz7q8tak59pt6sw</p>
         */
        public Builder testRecoveredInstanceName(String testRecoveredInstanceName) {
            this.testRecoveredInstanceName = testRecoveredInstanceName;
            return this;
        }

        /**
         * <p>The IP address of the instance used for disaster recovery drills.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.2.2</p>
         */
        public Builder testRecoveredIpAddress(String testRecoveredIpAddress) {
            this.testRecoveredIpAddress = testRecoveredIpAddress;
            return this;
        }

        public DescribeServerResponseBody build() {
            return new DescribeServerResponseBody(this);
        } 

    } 

}
