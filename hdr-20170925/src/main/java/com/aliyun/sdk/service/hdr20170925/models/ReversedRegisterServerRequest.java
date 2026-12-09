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
 * {@link ReversedRegisterServerRequest} extends {@link RequestModel}
 *
 * <p>ReversedRegisterServerRequest</p>
 */
public class ReversedRegisterServerRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentVersion")
    private String agentVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BootMode")
    private String bootMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Cpu")
    private Integer cpu;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Disks")
    private String disks;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Hostname")
    private String hostname;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpAddress")
    private String ipAddress;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Memory")
    private Long memory;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OsDetail")
    private String osDetail;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OsType")
    private String osType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerId")
    private String serverId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserUid")
    private Long userUid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Volumes")
    private String volumes;

    private ReversedRegisterServerRequest(Builder builder) {
        super(builder);
        this.agentVersion = builder.agentVersion;
        this.bootMode = builder.bootMode;
        this.cpu = builder.cpu;
        this.disks = builder.disks;
        this.gatewayId = builder.gatewayId;
        this.hostname = builder.hostname;
        this.ipAddress = builder.ipAddress;
        this.memory = builder.memory;
        this.osDetail = builder.osDetail;
        this.osType = builder.osType;
        this.securityToken = builder.securityToken;
        this.serverId = builder.serverId;
        this.userUid = builder.userUid;
        this.volumes = builder.volumes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReversedRegisterServerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentVersion
     */
    public String getAgentVersion() {
        return this.agentVersion;
    }

    /**
     * @return bootMode
     */
    public String getBootMode() {
        return this.bootMode;
    }

    /**
     * @return cpu
     */
    public Integer getCpu() {
        return this.cpu;
    }

    /**
     * @return disks
     */
    public String getDisks() {
        return this.disks;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return hostname
     */
    public String getHostname() {
        return this.hostname;
    }

    /**
     * @return ipAddress
     */
    public String getIpAddress() {
        return this.ipAddress;
    }

    /**
     * @return memory
     */
    public Long getMemory() {
        return this.memory;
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

    /**
     * @return userUid
     */
    public Long getUserUid() {
        return this.userUid;
    }

    /**
     * @return volumes
     */
    public String getVolumes() {
        return this.volumes;
    }

    public static final class Builder extends Request.Builder<ReversedRegisterServerRequest, Builder> {
        private String agentVersion; 
        private String bootMode; 
        private Integer cpu; 
        private String disks; 
        private String gatewayId; 
        private String hostname; 
        private String ipAddress; 
        private Long memory; 
        private String osDetail; 
        private String osType; 
        private String securityToken; 
        private String serverId; 
        private Long userUid; 
        private String volumes; 

        private Builder() {
            super();
        } 

        private Builder(ReversedRegisterServerRequest request) {
            super(request);
            this.agentVersion = request.agentVersion;
            this.bootMode = request.bootMode;
            this.cpu = request.cpu;
            this.disks = request.disks;
            this.gatewayId = request.gatewayId;
            this.hostname = request.hostname;
            this.ipAddress = request.ipAddress;
            this.memory = request.memory;
            this.osDetail = request.osDetail;
            this.osType = request.osType;
            this.securityToken = request.securityToken;
            this.serverId = request.serverId;
            this.userUid = request.userUid;
            this.volumes = request.volumes;
        } 

        /**
         * <p>The agent version.</p>
         * 
         * <strong>example:</strong>
         * <p>3.7.3</p>
         */
        public Builder agentVersion(String agentVersion) {
            this.putQueryParameter("AgentVersion", agentVersion);
            this.agentVersion = agentVersion;
            return this;
        }

        /**
         * <p>The boot mode.</p>
         * 
         * <strong>example:</strong>
         * <p>bios</p>
         */
        public Builder bootMode(String bootMode) {
            this.putQueryParameter("BootMode", bootMode);
            this.bootMode = bootMode;
            return this;
        }

        /**
         * <p>The number of CPU cores.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder cpu(Integer cpu) {
            this.putQueryParameter("Cpu", cpu);
            this.cpu = cpu;
            return this;
        }

        /**
         * <p>The disk information.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;id&quot;:&quot;/dev/vda&quot;,&quot;boot&quot;:true,&quot;size&quot;:21474836480}]</p>
         */
        public Builder disks(String disks) {
            this.putQueryParameter("Disks", disks);
            this.disks = disks;
            return this;
        }

        /**
         * <p>The ID of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-0004ka624vrxrkwvnerl</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The hostname.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder hostname(String hostname) {
            this.putQueryParameter("Hostname", hostname);
            this.hostname = hostname;
            return this;
        }

        /**
         * <p>The internal IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.2.2</p>
         */
        public Builder ipAddress(String ipAddress) {
            this.putQueryParameter("IpAddress", ipAddress);
            this.ipAddress = ipAddress;
            return this;
        }

        /**
         * <p>The memory size.</p>
         * 
         * <strong>example:</strong>
         * <p>4294967295</p>
         */
        public Builder memory(Long memory) {
            this.putQueryParameter("Memory", memory);
            this.memory = memory;
            return this;
        }

        /**
         * <p>The operating system details.</p>
         * 
         * <strong>example:</strong>
         * <p>CentOS;7.8.2003</p>
         */
        public Builder osDetail(String osDetail) {
            this.putQueryParameter("OsDetail", osDetail);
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
            this.putQueryParameter("OsType", osType);
            this.osType = osType;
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
         * <p>The ID of the protected server.</p>
         * 
         * <strong>example:</strong>
         * <p>sr-000ikcyl8ucxtxl5f7pi</p>
         */
        public Builder serverId(String serverId) {
            this.putQueryParameter("ServerId", serverId);
            this.serverId = serverId;
            return this;
        }

        /**
         * <p>The UID of the Alibaba Cloud account to which the protected instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder userUid(Long userUid) {
            this.putQueryParameter("UserUid", userUid);
            this.userUid = userUid;
            return this;
        }

        /**
         * <p>The data volume information.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;capacity&quot;:21473787904,&quot;fsType&quot;:&quot;ext4&quot;,&quot;label&quot;:&quot;&quot;,&quot;used&quot;:-1}]</p>
         */
        public Builder volumes(String volumes) {
            this.putQueryParameter("Volumes", volumes);
            this.volumes = volumes;
            return this;
        }

        @Override
        public ReversedRegisterServerRequest build() {
            return new ReversedRegisterServerRequest(this);
        } 

    } 

}
