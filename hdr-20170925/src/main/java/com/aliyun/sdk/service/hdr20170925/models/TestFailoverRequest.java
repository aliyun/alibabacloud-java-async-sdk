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
 * {@link TestFailoverRequest} extends {@link RequestModel}
 *
 * <p>TestFailoverRequest</p>
 */
public class TestFailoverRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EipAddressId")
    private String eipAddressId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryCpu")
    private Integer recoveryCpu;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryEssdPerformanceLevel")
    private String recoveryEssdPerformanceLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryInstanceName")
    private String recoveryInstanceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryInstanceType")
    private String recoveryInstanceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryIpAddress")
    private String recoveryIpAddress;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryMemory")
    private Long recoveryMemory;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryNetwork")
    private String recoveryNetwork;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryPointId")
    private String recoveryPointId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryPointTime")
    private Long recoveryPointTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryPostScriptContent")
    private String recoveryPostScriptContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryPostScriptType")
    private String recoveryPostScriptType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryReserveIp")
    private Boolean recoveryReserveIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryUseDhcp")
    private Boolean recoveryUseDhcp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryUseEssd")
    private Boolean recoveryUseEssd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryUseSsd")
    private Boolean recoveryUseSsd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerId")
    private String serverId;

    private TestFailoverRequest(Builder builder) {
        super(builder);
        this.eipAddressId = builder.eipAddressId;
        this.recoveryCpu = builder.recoveryCpu;
        this.recoveryEssdPerformanceLevel = builder.recoveryEssdPerformanceLevel;
        this.recoveryInstanceName = builder.recoveryInstanceName;
        this.recoveryInstanceType = builder.recoveryInstanceType;
        this.recoveryIpAddress = builder.recoveryIpAddress;
        this.recoveryMemory = builder.recoveryMemory;
        this.recoveryNetwork = builder.recoveryNetwork;
        this.recoveryPointId = builder.recoveryPointId;
        this.recoveryPointTime = builder.recoveryPointTime;
        this.recoveryPostScriptContent = builder.recoveryPostScriptContent;
        this.recoveryPostScriptType = builder.recoveryPostScriptType;
        this.recoveryReserveIp = builder.recoveryReserveIp;
        this.recoveryUseDhcp = builder.recoveryUseDhcp;
        this.recoveryUseEssd = builder.recoveryUseEssd;
        this.recoveryUseSsd = builder.recoveryUseSsd;
        this.securityToken = builder.securityToken;
        this.serverId = builder.serverId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TestFailoverRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eipAddressId
     */
    public String getEipAddressId() {
        return this.eipAddressId;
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
     * @return recoveryPointId
     */
    public String getRecoveryPointId() {
        return this.recoveryPointId;
    }

    /**
     * @return recoveryPointTime
     */
    public Long getRecoveryPointTime() {
        return this.recoveryPointTime;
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
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return serverId
     */
    public String getServerId() {
        return this.serverId;
    }

    public static final class Builder extends Request.Builder<TestFailoverRequest, Builder> {
        private String eipAddressId; 
        private Integer recoveryCpu; 
        private String recoveryEssdPerformanceLevel; 
        private String recoveryInstanceName; 
        private String recoveryInstanceType; 
        private String recoveryIpAddress; 
        private Long recoveryMemory; 
        private String recoveryNetwork; 
        private String recoveryPointId; 
        private Long recoveryPointTime; 
        private String recoveryPostScriptContent; 
        private String recoveryPostScriptType; 
        private Boolean recoveryReserveIp; 
        private Boolean recoveryUseDhcp; 
        private Boolean recoveryUseEssd; 
        private Boolean recoveryUseSsd; 
        private String securityToken; 
        private String serverId; 

        private Builder() {
            super();
        } 

        private Builder(TestFailoverRequest request) {
            super(request);
            this.eipAddressId = request.eipAddressId;
            this.recoveryCpu = request.recoveryCpu;
            this.recoveryEssdPerformanceLevel = request.recoveryEssdPerformanceLevel;
            this.recoveryInstanceName = request.recoveryInstanceName;
            this.recoveryInstanceType = request.recoveryInstanceType;
            this.recoveryIpAddress = request.recoveryIpAddress;
            this.recoveryMemory = request.recoveryMemory;
            this.recoveryNetwork = request.recoveryNetwork;
            this.recoveryPointId = request.recoveryPointId;
            this.recoveryPointTime = request.recoveryPointTime;
            this.recoveryPostScriptContent = request.recoveryPostScriptContent;
            this.recoveryPostScriptType = request.recoveryPostScriptType;
            this.recoveryReserveIp = request.recoveryReserveIp;
            this.recoveryUseDhcp = request.recoveryUseDhcp;
            this.recoveryUseEssd = request.recoveryUseEssd;
            this.recoveryUseSsd = request.recoveryUseSsd;
            this.securityToken = request.securityToken;
            this.serverId = request.serverId;
        } 

        /**
         * <p>Elastic IP Address ID bound to the drill instance</p>
         * 
         * <strong>example:</strong>
         * <p>eip-bp1nf283u9p060q4gim7m</p>
         */
        public Builder eipAddressId(String eipAddressId) {
            this.putQueryParameter("EipAddressId", eipAddressId);
            this.eipAddressId = eipAddressId;
            return this;
        }

        /**
         * <p>Number of CPU cores for the drill instance</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder recoveryCpu(Integer recoveryCpu) {
            this.putQueryParameter("RecoveryCpu", recoveryCpu);
            this.recoveryCpu = recoveryCpu;
            return this;
        }

        /**
         * <p>PL level of the ESSD disk. Supported PL levels are determined by the minimum cloud disk size.</p>
         * 
         * <strong>example:</strong>
         * <p>PL3</p>
         */
        public Builder recoveryEssdPerformanceLevel(String recoveryEssdPerformanceLevel) {
            this.putQueryParameter("RecoveryEssdPerformanceLevel", recoveryEssdPerformanceLevel);
            this.recoveryEssdPerformanceLevel = recoveryEssdPerformanceLevel;
            return this;
        }

        /**
         * <p>Instance name for the drill</p>
         * 
         * <strong>example:</strong>
         * <p>test-failover-instance</p>
         */
        public Builder recoveryInstanceName(String recoveryInstanceName) {
            this.putQueryParameter("RecoveryInstanceName", recoveryInstanceName);
            this.recoveryInstanceName = recoveryInstanceName;
            return this;
        }

        /**
         * <p>Instance type for the drill. If not specified, the system automatically finds an available instance type based on the specified number of CPU cores and memory size.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.c5.large</p>
         */
        public Builder recoveryInstanceType(String recoveryInstanceType) {
            this.putQueryParameter("RecoveryInstanceType", recoveryInstanceType);
            this.recoveryInstanceType = recoveryInstanceType;
            return this;
        }

        /**
         * <p>IP address of the drill instance</p>
         * 
         * <strong>example:</strong>
         * <p>10.10.10.10</p>
         */
        public Builder recoveryIpAddress(String recoveryIpAddress) {
            this.putQueryParameter("RecoveryIpAddress", recoveryIpAddress);
            this.recoveryIpAddress = recoveryIpAddress;
            return this;
        }

        /**
         * <p>Memory size of the drill instance, in MB</p>
         * 
         * <strong>example:</strong>
         * <p>4294967296</p>
         */
        public Builder recoveryMemory(Long recoveryMemory) {
            this.putQueryParameter("RecoveryMemory", recoveryMemory);
            this.recoveryMemory = recoveryMemory;
            return this;
        }

        /**
         * <p>VSwitch ID where the drill instance resides</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1g0s2u3b2kbn46kiy53</p>
         */
        public Builder recoveryNetwork(String recoveryNetwork) {
            this.putQueryParameter("RecoveryNetwork", recoveryNetwork);
            this.recoveryNetwork = recoveryNetwork;
            return this;
        }

        /**
         * <p>Recovery point ID used by the drill instance</p>
         * 
         * <strong>example:</strong>
         * <p>rp-0001cgurtbrvrkj2p2pp</p>
         */
        public Builder recoveryPointId(String recoveryPointId) {
            this.putQueryParameter("RecoveryPointId", recoveryPointId);
            this.recoveryPointId = recoveryPointId;
            return this;
        }

        /**
         * <p>Recovery point time. If the recovery point ID is not specified, query available recovery points based on the recovery point time.</p>
         * 
         * <strong>example:</strong>
         * <p>1646046000</p>
         */
        public Builder recoveryPointTime(Long recoveryPointTime) {
            this.putQueryParameter("RecoveryPointTime", recoveryPointTime);
            this.recoveryPointTime = recoveryPointTime;
            return this;
        }

        /**
         * <p>Script to execute after the drill instance starts</p>
         * 
         * <strong>example:</strong>
         * <p>echo &quot;127.0.0.1 kubernetes.docker.internal&quot; &gt;&gt; /etc/hosts</p>
         */
        public Builder recoveryPostScriptContent(String recoveryPostScriptContent) {
            this.putQueryParameter("RecoveryPostScriptContent", recoveryPostScriptContent);
            this.recoveryPostScriptContent = recoveryPostScriptContent;
            return this;
        }

        /**
         * <p>Script type to execute after the drill instance starts. Options: SHELL</p>
         * 
         * <strong>example:</strong>
         * <p>SHELL</p>
         */
        public Builder recoveryPostScriptType(String recoveryPostScriptType) {
            this.putQueryParameter("RecoveryPostScriptType", recoveryPostScriptType);
            this.recoveryPostScriptType = recoveryPostScriptType;
            return this;
        }

        /**
         * <p>Whether the drill instance retains the source machine&quot;s IP address (requires the VSwitch where the drill runs to include the corresponding CIDR block)</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder recoveryReserveIp(Boolean recoveryReserveIp) {
            this.putQueryParameter("RecoveryReserveIp", recoveryReserveIp);
            this.recoveryReserveIp = recoveryReserveIp;
            return this;
        }

        /**
         * <p>Whether the drill instance uses DHCP to assign an IP address</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder recoveryUseDhcp(Boolean recoveryUseDhcp) {
            this.putQueryParameter("RecoveryUseDhcp", recoveryUseDhcp);
            this.recoveryUseDhcp = recoveryUseDhcp;
            return this;
        }

        /**
         * <p>Whether the drill instance uses ESSD cloud disks</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder recoveryUseEssd(Boolean recoveryUseEssd) {
            this.putQueryParameter("RecoveryUseEssd", recoveryUseEssd);
            this.recoveryUseEssd = recoveryUseEssd;
            return this;
        }

        /**
         * <p>Whether the drill instance uses SSD cloud disks</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder recoveryUseSsd(Boolean recoveryUseSsd) {
            this.putQueryParameter("RecoveryUseSsd", recoveryUseSsd);
            this.recoveryUseSsd = recoveryUseSsd;
            return this;
        }

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        /**
         * <p>Protected server ID</p>
         * 
         * <strong>example:</strong>
         * <p>sr-000cvyfewfi7eudxml1a</p>
         */
        public Builder serverId(String serverId) {
            this.putQueryParameter("ServerId", serverId);
            this.serverId = serverId;
            return this;
        }

        @Override
        public TestFailoverRequest build() {
            return new TestFailoverRequest(this);
        } 

    } 

}
