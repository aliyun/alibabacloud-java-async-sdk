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
 * {@link FailbackRequest} extends {@link RequestModel}
 *
 * <p>FailbackRequest</p>
 */
public class FailbackRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryCpu")
    private Integer recoveryCpu;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryInfrastructureId")
    private String recoveryInfrastructureId;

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
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerId")
    private String serverId;

    private FailbackRequest(Builder builder) {
        super(builder);
        this.recoveryCpu = builder.recoveryCpu;
        this.recoveryInfrastructureId = builder.recoveryInfrastructureId;
        this.recoveryInstanceName = builder.recoveryInstanceName;
        this.recoveryInstanceType = builder.recoveryInstanceType;
        this.recoveryIpAddress = builder.recoveryIpAddress;
        this.recoveryMemory = builder.recoveryMemory;
        this.recoveryNetwork = builder.recoveryNetwork;
        this.recoveryPointId = builder.recoveryPointId;
        this.recoveryPostScriptContent = builder.recoveryPostScriptContent;
        this.recoveryPostScriptType = builder.recoveryPostScriptType;
        this.recoveryReserveIp = builder.recoveryReserveIp;
        this.recoveryUseDhcp = builder.recoveryUseDhcp;
        this.securityToken = builder.securityToken;
        this.serverId = builder.serverId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FailbackRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return recoveryCpu
     */
    public Integer getRecoveryCpu() {
        return this.recoveryCpu;
    }

    /**
     * @return recoveryInfrastructureId
     */
    public String getRecoveryInfrastructureId() {
        return this.recoveryInfrastructureId;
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

    public static final class Builder extends Request.Builder<FailbackRequest, Builder> {
        private Integer recoveryCpu; 
        private String recoveryInfrastructureId; 
        private String recoveryInstanceName; 
        private String recoveryInstanceType; 
        private String recoveryIpAddress; 
        private Long recoveryMemory; 
        private String recoveryNetwork; 
        private String recoveryPointId; 
        private String recoveryPostScriptContent; 
        private String recoveryPostScriptType; 
        private Boolean recoveryReserveIp; 
        private Boolean recoveryUseDhcp; 
        private String securityToken; 
        private String serverId; 

        private Builder() {
            super();
        } 

        private Builder(FailbackRequest request) {
            super(request);
            this.recoveryCpu = request.recoveryCpu;
            this.recoveryInfrastructureId = request.recoveryInfrastructureId;
            this.recoveryInstanceName = request.recoveryInstanceName;
            this.recoveryInstanceType = request.recoveryInstanceType;
            this.recoveryIpAddress = request.recoveryIpAddress;
            this.recoveryMemory = request.recoveryMemory;
            this.recoveryNetwork = request.recoveryNetwork;
            this.recoveryPointId = request.recoveryPointId;
            this.recoveryPostScriptContent = request.recoveryPostScriptContent;
            this.recoveryPostScriptType = request.recoveryPostScriptType;
            this.recoveryReserveIp = request.recoveryReserveIp;
            this.recoveryUseDhcp = request.recoveryUseDhcp;
            this.securityToken = request.securityToken;
            this.serverId = request.serverId;
        } 

        /**
         * <p>Number of CPU cores for the disaster recovery instance</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder recoveryCpu(Integer recoveryCpu) {
            this.putQueryParameter("RecoveryCpu", recoveryCpu);
            this.recoveryCpu = recoveryCpu;
            return this;
        }

        /**
         * <p>Recovery site infrastructure ID</p>
         * 
         * <strong>example:</strong>
         * <p>is-0007rvzart0rz2byr2x0</p>
         */
        public Builder recoveryInfrastructureId(String recoveryInfrastructureId) {
            this.putQueryParameter("RecoveryInfrastructureId", recoveryInfrastructureId);
            this.recoveryInfrastructureId = recoveryInfrastructureId;
            return this;
        }

        /**
         * <p>Instance name for disaster recovery</p>
         * 
         * <strong>example:</strong>
         * <p>HDR_Recovery-sr-0007rvzart0rz2bv9fzm</p>
         */
        public Builder recoveryInstanceName(String recoveryInstanceName) {
            this.putQueryParameter("RecoveryInstanceName", recoveryInstanceName);
            this.recoveryInstanceName = recoveryInstanceName;
            return this;
        }

        /**
         * <p>Instance type for disaster recovery. If not specified, the system automatically selects an available instance type based on the number of CPU cores and memory size.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.c5.2xlarge</p>
         */
        public Builder recoveryInstanceType(String recoveryInstanceType) {
            this.putQueryParameter("RecoveryInstanceType", recoveryInstanceType);
            this.recoveryInstanceType = recoveryInstanceType;
            return this;
        }

        /**
         * <p>Manually set the IP address for the failback instance</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.2.2</p>
         */
        public Builder recoveryIpAddress(String recoveryIpAddress) {
            this.putQueryParameter("RecoveryIpAddress", recoveryIpAddress);
            this.recoveryIpAddress = recoveryIpAddress;
            return this;
        }

        /**
         * <p>Memory size for the disaster recovery instance, in MB</p>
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
         * <p>VSwitch ID of the failback instance</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1xmea0mkjtxqoubk7q8</p>
         */
        public Builder recoveryNetwork(String recoveryNetwork) {
            this.putQueryParameter("RecoveryNetwork", recoveryNetwork);
            this.recoveryNetwork = recoveryNetwork;
            return this;
        }

        /**
         * <p>Recovery point ID</p>
         * 
         * <strong>example:</strong>
         * <p>rp-0001625ljmig7ahibe0y</p>
         */
        public Builder recoveryPointId(String recoveryPointId) {
            this.putQueryParameter("RecoveryPointId", recoveryPointId);
            this.recoveryPointId = recoveryPointId;
            return this;
        }

        /**
         * <p>Script content to run after the failback instance starts</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;echo &quot;127.0.0.1 kubernetes.docker.internal&quot; &gt;&gt; /etc/hosts&quot;</p>
         */
        public Builder recoveryPostScriptContent(String recoveryPostScriptContent) {
            this.putQueryParameter("RecoveryPostScriptContent", recoveryPostScriptContent);
            this.recoveryPostScriptContent = recoveryPostScriptContent;
            return this;
        }

        /**
         * <p>Script type to run after the failback instance starts</p>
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
         * <p>Retain the original IP address for the failback instance</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder recoveryReserveIp(Boolean recoveryReserveIp) {
            this.putQueryParameter("RecoveryReserveIp", recoveryReserveIp);
            this.recoveryReserveIp = recoveryReserveIp;
            return this;
        }

        /**
         * <p>Use DHCP to assign an IP address to the failback instance</p>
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
         * <p>sr-000bzkmmlwghj95tnx15</p>
         */
        public Builder serverId(String serverId) {
            this.putQueryParameter("ServerId", serverId);
            this.serverId = serverId;
            return this;
        }

        @Override
        public FailbackRequest build() {
            return new FailbackRequest(this);
        } 

    } 

}
