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
 * {@link DescribeServersResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeServersResponseBody</p>
 */
public class DescribeServersResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Servers")
    private Servers servers;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeServersResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.servers = builder.servers;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeServersResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return servers
     */
    public Servers getServers() {
        return this.servers;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Servers servers; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeServersResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.servers = model.servers;
            this.success = model.success;
            this.totalCount = model.totalCount;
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
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page in a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>D2B255D3-9736-5169-B488-C735A8BBCD79</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Servers.
         */
        public Builder servers(Servers servers) {
            this.servers = servers;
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
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeServersResponseBody build() {
            return new DescribeServersResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeServersResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeServersResponseBody</p>
     */
    public static class Server extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AgentPort")
        private Integer agentPort;

        @com.aliyun.core.annotation.NameInMap("AgentVersion")
        private String agentVersion;

        @com.aliyun.core.annotation.NameInMap("Alias")
        private String alias;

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

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("IpAddress")
        private String ipAddress;

        @com.aliyun.core.annotation.NameInMap("LatestRecoveryPointTime")
        private Long latestRecoveryPointTime;

        @com.aliyun.core.annotation.NameInMap("Memory")
        private Long memory;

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

        @com.aliyun.core.annotation.NameInMap("RecoveredInstanceName")
        private String recoveredInstanceName;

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

        private Server(Builder builder) {
            this.agentPort = builder.agentPort;
            this.agentVersion = builder.agentVersion;
            this.alias = builder.alias;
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
            this.instanceId = builder.instanceId;
            this.ipAddress = builder.ipAddress;
            this.latestRecoveryPointTime = builder.latestRecoveryPointTime;
            this.memory = builder.memory;
            this.operations = builder.operations;
            this.originalInstanceId = builder.originalInstanceId;
            this.osDetail = builder.osDetail;
            this.osType = builder.osType;
            this.primarySiteId = builder.primarySiteId;
            this.recoveredInstanceId = builder.recoveredInstanceId;
            this.recoveredInstanceName = builder.recoveredInstanceName;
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
            this.rpo = builder.rpo;
            this.secondarySiteId = builder.secondarySiteId;
            this.serverId = builder.serverId;
            this.sourceGatewayVersion = builder.sourceGatewayVersion;
            this.status = builder.status;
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

        public static Server create() {
            return builder().build();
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
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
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
        public Long getLatestRecoveryPointTime() {
            return this.latestRecoveryPointTime;
        }

        /**
         * @return memory
         */
        public Long getMemory() {
            return this.memory;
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
         * @return recoveredInstanceName
         */
        public String getRecoveredInstanceName() {
            return this.recoveredInstanceName;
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
            private String instanceId; 
            private String ipAddress; 
            private Long latestRecoveryPointTime; 
            private Long memory; 
            private String operations; 
            private String originalInstanceId; 
            private String osDetail; 
            private String osType; 
            private String primarySiteId; 
            private String recoveredInstanceId; 
            private String recoveredInstanceName; 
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
            private Integer rpo; 
            private String secondarySiteId; 
            private String serverId; 
            private String sourceGatewayVersion; 
            private String status; 
            private String targetGatewayVersion; 
            private String taskId; 
            private String testFailoverStatus; 
            private String testRecoveredInstanceId; 
            private String testRecoveredInstanceName; 
            private String testRecoveredIpAddress; 

            private Builder() {
            } 

            private Builder(Server model) {
                this.agentPort = model.agentPort;
                this.agentVersion = model.agentVersion;
                this.alias = model.alias;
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
                this.instanceId = model.instanceId;
                this.ipAddress = model.ipAddress;
                this.latestRecoveryPointTime = model.latestRecoveryPointTime;
                this.memory = model.memory;
                this.operations = model.operations;
                this.originalInstanceId = model.originalInstanceId;
                this.osDetail = model.osDetail;
                this.osType = model.osType;
                this.primarySiteId = model.primarySiteId;
                this.recoveredInstanceId = model.recoveredInstanceId;
                this.recoveredInstanceName = model.recoveredInstanceName;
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
                this.rpo = model.rpo;
                this.secondarySiteId = model.secondarySiteId;
                this.serverId = model.serverId;
                this.sourceGatewayVersion = model.sourceGatewayVersion;
                this.status = model.status;
                this.targetGatewayVersion = model.targetGatewayVersion;
                this.taskId = model.taskId;
                this.testFailoverStatus = model.testFailoverStatus;
                this.testRecoveredInstanceId = model.testRecoveredInstanceId;
                this.testRecoveredInstanceName = model.testRecoveredInstanceName;
                this.testRecoveredIpAddress = model.testRecoveredIpAddress;
            } 

            /**
             * AgentPort.
             */
            public Builder agentPort(Integer agentPort) {
                this.agentPort = agentPort;
                return this;
            }

            /**
             * AgentVersion.
             */
            public Builder agentVersion(String agentVersion) {
                this.agentVersion = agentVersion;
                return this;
            }

            /**
             * Alias.
             */
            public Builder alias(String alias) {
                this.alias = alias;
                return this;
            }

            /**
             * ConnectionStatus.
             */
            public Builder connectionStatus(String connectionStatus) {
                this.connectionStatus = connectionStatus;
                return this;
            }

            /**
             * Consistent.
             */
            public Builder consistent(Boolean consistent) {
                this.consistent = consistent;
                return this;
            }

            /**
             * Cpu.
             */
            public Builder cpu(Integer cpu) {
                this.cpu = cpu;
                return this;
            }

            /**
             * CrashConsistentPointPolicy.
             */
            public Builder crashConsistentPointPolicy(String crashConsistentPointPolicy) {
                this.crashConsistentPointPolicy = crashConsistentPointPolicy;
                return this;
            }

            /**
             * Disks.
             */
            public Builder disks(String disks) {
                this.disks = disks;
                return this;
            }

            /**
             * Errno.
             */
            public Builder errno(String errno) {
                this.errno = errno;
                return this;
            }

            /**
             * FullSyncCurrentSize.
             */
            public Builder fullSyncCurrentSize(Long fullSyncCurrentSize) {
                this.fullSyncCurrentSize = fullSyncCurrentSize;
                return this;
            }

            /**
             * FullSyncProgress.
             */
            public Builder fullSyncProgress(Integer fullSyncProgress) {
                this.fullSyncProgress = fullSyncProgress;
                return this;
            }

            /**
             * FullSyncStartTime.
             */
            public Builder fullSyncStartTime(Long fullSyncStartTime) {
                this.fullSyncStartTime = fullSyncStartTime;
                return this;
            }

            /**
             * FullSyncTotalSize.
             */
            public Builder fullSyncTotalSize(Long fullSyncTotalSize) {
                this.fullSyncTotalSize = fullSyncTotalSize;
                return this;
            }

            /**
             * Hostname.
             */
            public Builder hostname(String hostname) {
                this.hostname = hostname;
                return this;
            }

            /**
             * IncrementalSyncStartTime.
             */
            public Builder incrementalSyncStartTime(Long incrementalSyncStartTime) {
                this.incrementalSyncStartTime = incrementalSyncStartTime;
                return this;
            }

            /**
             * InstanceId.
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * IpAddress.
             */
            public Builder ipAddress(String ipAddress) {
                this.ipAddress = ipAddress;
                return this;
            }

            /**
             * LatestRecoveryPointTime.
             */
            public Builder latestRecoveryPointTime(Long latestRecoveryPointTime) {
                this.latestRecoveryPointTime = latestRecoveryPointTime;
                return this;
            }

            /**
             * Memory.
             */
            public Builder memory(Long memory) {
                this.memory = memory;
                return this;
            }

            /**
             * Operations.
             */
            public Builder operations(String operations) {
                this.operations = operations;
                return this;
            }

            /**
             * OriginalInstanceId.
             */
            public Builder originalInstanceId(String originalInstanceId) {
                this.originalInstanceId = originalInstanceId;
                return this;
            }

            /**
             * OsDetail.
             */
            public Builder osDetail(String osDetail) {
                this.osDetail = osDetail;
                return this;
            }

            /**
             * OsType.
             */
            public Builder osType(String osType) {
                this.osType = osType;
                return this;
            }

            /**
             * PrimarySiteId.
             */
            public Builder primarySiteId(String primarySiteId) {
                this.primarySiteId = primarySiteId;
                return this;
            }

            /**
             * RecoveredInstanceId.
             */
            public Builder recoveredInstanceId(String recoveredInstanceId) {
                this.recoveredInstanceId = recoveredInstanceId;
                return this;
            }

            /**
             * RecoveredInstanceName.
             */
            public Builder recoveredInstanceName(String recoveredInstanceName) {
                this.recoveredInstanceName = recoveredInstanceName;
                return this;
            }

            /**
             * RecoveredIpAddress.
             */
            public Builder recoveredIpAddress(String recoveredIpAddress) {
                this.recoveredIpAddress = recoveredIpAddress;
                return this;
            }

            /**
             * RecoveryCpu.
             */
            public Builder recoveryCpu(Integer recoveryCpu) {
                this.recoveryCpu = recoveryCpu;
                return this;
            }

            /**
             * RecoveryEssdPerformanceLevel.
             */
            public Builder recoveryEssdPerformanceLevel(String recoveryEssdPerformanceLevel) {
                this.recoveryEssdPerformanceLevel = recoveryEssdPerformanceLevel;
                return this;
            }

            /**
             * RecoveryInstanceName.
             */
            public Builder recoveryInstanceName(String recoveryInstanceName) {
                this.recoveryInstanceName = recoveryInstanceName;
                return this;
            }

            /**
             * RecoveryInstanceType.
             */
            public Builder recoveryInstanceType(String recoveryInstanceType) {
                this.recoveryInstanceType = recoveryInstanceType;
                return this;
            }

            /**
             * RecoveryIpAddress.
             */
            public Builder recoveryIpAddress(String recoveryIpAddress) {
                this.recoveryIpAddress = recoveryIpAddress;
                return this;
            }

            /**
             * RecoveryMemory.
             */
            public Builder recoveryMemory(Long recoveryMemory) {
                this.recoveryMemory = recoveryMemory;
                return this;
            }

            /**
             * RecoveryNetwork.
             */
            public Builder recoveryNetwork(String recoveryNetwork) {
                this.recoveryNetwork = recoveryNetwork;
                return this;
            }

            /**
             * RecoveryPostScriptContent.
             */
            public Builder recoveryPostScriptContent(String recoveryPostScriptContent) {
                this.recoveryPostScriptContent = recoveryPostScriptContent;
                return this;
            }

            /**
             * RecoveryPostScriptType.
             */
            public Builder recoveryPostScriptType(String recoveryPostScriptType) {
                this.recoveryPostScriptType = recoveryPostScriptType;
                return this;
            }

            /**
             * RecoveryReserveIp.
             */
            public Builder recoveryReserveIp(Boolean recoveryReserveIp) {
                this.recoveryReserveIp = recoveryReserveIp;
                return this;
            }

            /**
             * RecoveryUseDhcp.
             */
            public Builder recoveryUseDhcp(Boolean recoveryUseDhcp) {
                this.recoveryUseDhcp = recoveryUseDhcp;
                return this;
            }

            /**
             * RecoveryUseEssd.
             */
            public Builder recoveryUseEssd(Boolean recoveryUseEssd) {
                this.recoveryUseEssd = recoveryUseEssd;
                return this;
            }

            /**
             * RecoveryUseSsd.
             */
            public Builder recoveryUseSsd(Boolean recoveryUseSsd) {
                this.recoveryUseSsd = recoveryUseSsd;
                return this;
            }

            /**
             * ReplicationInfrastructureId.
             */
            public Builder replicationInfrastructureId(String replicationInfrastructureId) {
                this.replicationInfrastructureId = replicationInfrastructureId;
                return this;
            }

            /**
             * ReplicationInfrastructureType.
             */
            public Builder replicationInfrastructureType(String replicationInfrastructureType) {
                this.replicationInfrastructureType = replicationInfrastructureType;
                return this;
            }

            /**
             * ReplicationNetwork.
             */
            public Builder replicationNetwork(String replicationNetwork) {
                this.replicationNetwork = replicationNetwork;
                return this;
            }

            /**
             * ReplicationUseDhcp.
             */
            public Builder replicationUseDhcp(Boolean replicationUseDhcp) {
                this.replicationUseDhcp = replicationUseDhcp;
                return this;
            }

            /**
             * ReplicationUseEssd.
             */
            public Builder replicationUseEssd(Boolean replicationUseEssd) {
                this.replicationUseEssd = replicationUseEssd;
                return this;
            }

            /**
             * ReplicationUseOriginalInstance.
             */
            public Builder replicationUseOriginalInstance(Boolean replicationUseOriginalInstance) {
                this.replicationUseOriginalInstance = replicationUseOriginalInstance;
                return this;
            }

            /**
             * ReplicationUseSsd.
             */
            public Builder replicationUseSsd(Boolean replicationUseSsd) {
                this.replicationUseSsd = replicationUseSsd;
                return this;
            }

            /**
             * Rpo.
             */
            public Builder rpo(Integer rpo) {
                this.rpo = rpo;
                return this;
            }

            /**
             * SecondarySiteId.
             */
            public Builder secondarySiteId(String secondarySiteId) {
                this.secondarySiteId = secondarySiteId;
                return this;
            }

            /**
             * ServerId.
             */
            public Builder serverId(String serverId) {
                this.serverId = serverId;
                return this;
            }

            /**
             * SourceGatewayVersion.
             */
            public Builder sourceGatewayVersion(String sourceGatewayVersion) {
                this.sourceGatewayVersion = sourceGatewayVersion;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * TargetGatewayVersion.
             */
            public Builder targetGatewayVersion(String targetGatewayVersion) {
                this.targetGatewayVersion = targetGatewayVersion;
                return this;
            }

            /**
             * TaskId.
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * TestFailoverStatus.
             */
            public Builder testFailoverStatus(String testFailoverStatus) {
                this.testFailoverStatus = testFailoverStatus;
                return this;
            }

            /**
             * TestRecoveredInstanceId.
             */
            public Builder testRecoveredInstanceId(String testRecoveredInstanceId) {
                this.testRecoveredInstanceId = testRecoveredInstanceId;
                return this;
            }

            /**
             * TestRecoveredInstanceName.
             */
            public Builder testRecoveredInstanceName(String testRecoveredInstanceName) {
                this.testRecoveredInstanceName = testRecoveredInstanceName;
                return this;
            }

            /**
             * TestRecoveredIpAddress.
             */
            public Builder testRecoveredIpAddress(String testRecoveredIpAddress) {
                this.testRecoveredIpAddress = testRecoveredIpAddress;
                return this;
            }

            public Server build() {
                return new Server(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeServersResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeServersResponseBody</p>
     */
    public static class Servers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("server")
        private java.util.List<Server> server;

        private Servers(Builder builder) {
            this.server = builder.server;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Servers create() {
            return builder().build();
        }

        /**
         * @return server
         */
        public java.util.List<Server> getServer() {
            return this.server;
        }

        public static final class Builder {
            private java.util.List<Server> server; 

            private Builder() {
            } 

            private Builder(Servers model) {
                this.server = model.server;
            } 

            /**
             * server.
             */
            public Builder server(java.util.List<Server> server) {
                this.server = server;
                return this;
            }

            public Servers build() {
                return new Servers(this);
            } 

        } 

    }
}
