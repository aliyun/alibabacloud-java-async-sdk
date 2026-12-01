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
 * {@link ReversedEnableReplicationRequest} extends {@link RequestModel}
 *
 * <p>ReversedEnableReplicationRequest</p>
 */
public class ReversedEnableReplicationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppConsistentPointPolicy")
    private String appConsistentPointPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrashConsistentPointPolicy")
    private String crashConsistentPointPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryNetwork")
    private String recoveryNetwork;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationComputeResource")
    private String replicationComputeResource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationDatastore")
    private String replicationDatastore;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationDns")
    private String replicationDns;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationGateway")
    private String replicationGateway;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationInfrastructureId")
    private String replicationInfrastructureId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationIpAddress")
    private String replicationIpAddress;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationLocation")
    private String replicationLocation;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationNetMask")
    private String replicationNetMask;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationNetwork")
    private String replicationNetwork;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationUseDhcp")
    private Boolean replicationUseDhcp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationUseOriginalInstance")
    private Boolean replicationUseOriginalInstance;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerId")
    private String serverId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ShadowInstanceType")
    private String shadowInstanceType;

    private ReversedEnableReplicationRequest(Builder builder) {
        super(builder);
        this.appConsistentPointPolicy = builder.appConsistentPointPolicy;
        this.crashConsistentPointPolicy = builder.crashConsistentPointPolicy;
        this.recoveryNetwork = builder.recoveryNetwork;
        this.replicationComputeResource = builder.replicationComputeResource;
        this.replicationDatastore = builder.replicationDatastore;
        this.replicationDns = builder.replicationDns;
        this.replicationGateway = builder.replicationGateway;
        this.replicationInfrastructureId = builder.replicationInfrastructureId;
        this.replicationIpAddress = builder.replicationIpAddress;
        this.replicationLocation = builder.replicationLocation;
        this.replicationNetMask = builder.replicationNetMask;
        this.replicationNetwork = builder.replicationNetwork;
        this.replicationUseDhcp = builder.replicationUseDhcp;
        this.replicationUseOriginalInstance = builder.replicationUseOriginalInstance;
        this.securityToken = builder.securityToken;
        this.serverId = builder.serverId;
        this.shadowInstanceType = builder.shadowInstanceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReversedEnableReplicationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appConsistentPointPolicy
     */
    public String getAppConsistentPointPolicy() {
        return this.appConsistentPointPolicy;
    }

    /**
     * @return crashConsistentPointPolicy
     */
    public String getCrashConsistentPointPolicy() {
        return this.crashConsistentPointPolicy;
    }

    /**
     * @return recoveryNetwork
     */
    public String getRecoveryNetwork() {
        return this.recoveryNetwork;
    }

    /**
     * @return replicationComputeResource
     */
    public String getReplicationComputeResource() {
        return this.replicationComputeResource;
    }

    /**
     * @return replicationDatastore
     */
    public String getReplicationDatastore() {
        return this.replicationDatastore;
    }

    /**
     * @return replicationDns
     */
    public String getReplicationDns() {
        return this.replicationDns;
    }

    /**
     * @return replicationGateway
     */
    public String getReplicationGateway() {
        return this.replicationGateway;
    }

    /**
     * @return replicationInfrastructureId
     */
    public String getReplicationInfrastructureId() {
        return this.replicationInfrastructureId;
    }

    /**
     * @return replicationIpAddress
     */
    public String getReplicationIpAddress() {
        return this.replicationIpAddress;
    }

    /**
     * @return replicationLocation
     */
    public String getReplicationLocation() {
        return this.replicationLocation;
    }

    /**
     * @return replicationNetMask
     */
    public String getReplicationNetMask() {
        return this.replicationNetMask;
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
     * @return replicationUseOriginalInstance
     */
    public Boolean getReplicationUseOriginalInstance() {
        return this.replicationUseOriginalInstance;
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
     * @return shadowInstanceType
     */
    public String getShadowInstanceType() {
        return this.shadowInstanceType;
    }

    public static final class Builder extends Request.Builder<ReversedEnableReplicationRequest, Builder> {
        private String appConsistentPointPolicy; 
        private String crashConsistentPointPolicy; 
        private String recoveryNetwork; 
        private String replicationComputeResource; 
        private String replicationDatastore; 
        private String replicationDns; 
        private String replicationGateway; 
        private String replicationInfrastructureId; 
        private String replicationIpAddress; 
        private String replicationLocation; 
        private String replicationNetMask; 
        private String replicationNetwork; 
        private Boolean replicationUseDhcp; 
        private Boolean replicationUseOriginalInstance; 
        private String securityToken; 
        private String serverId; 
        private String shadowInstanceType; 

        private Builder() {
            super();
        } 

        private Builder(ReversedEnableReplicationRequest request) {
            super(request);
            this.appConsistentPointPolicy = request.appConsistentPointPolicy;
            this.crashConsistentPointPolicy = request.crashConsistentPointPolicy;
            this.recoveryNetwork = request.recoveryNetwork;
            this.replicationComputeResource = request.replicationComputeResource;
            this.replicationDatastore = request.replicationDatastore;
            this.replicationDns = request.replicationDns;
            this.replicationGateway = request.replicationGateway;
            this.replicationInfrastructureId = request.replicationInfrastructureId;
            this.replicationIpAddress = request.replicationIpAddress;
            this.replicationLocation = request.replicationLocation;
            this.replicationNetMask = request.replicationNetMask;
            this.replicationNetwork = request.replicationNetwork;
            this.replicationUseDhcp = request.replicationUseDhcp;
            this.replicationUseOriginalInstance = request.replicationUseOriginalInstance;
            this.securityToken = request.securityToken;
            this.serverId = request.serverId;
            this.shadowInstanceType = request.shadowInstanceType;
        } 

        /**
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder appConsistentPointPolicy(String appConsistentPointPolicy) {
            this.putQueryParameter("AppConsistentPointPolicy", appConsistentPointPolicy);
            this.appConsistentPointPolicy = appConsistentPointPolicy;
            return this;
        }

        /**
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder crashConsistentPointPolicy(String crashConsistentPointPolicy) {
            this.putQueryParameter("CrashConsistentPointPolicy", crashConsistentPointPolicy);
            this.crashConsistentPointPolicy = crashConsistentPointPolicy;
            return this;
        }

        /**
         * <p>VSwitch ID of the recovery network for reverse replication.</p>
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
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder replicationComputeResource(String replicationComputeResource) {
            this.putQueryParameter("ReplicationComputeResource", replicationComputeResource);
            this.replicationComputeResource = replicationComputeResource;
            return this;
        }

        /**
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder replicationDatastore(String replicationDatastore) {
            this.putQueryParameter("ReplicationDatastore", replicationDatastore);
            this.replicationDatastore = replicationDatastore;
            return this;
        }

        /**
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder replicationDns(String replicationDns) {
            this.putQueryParameter("ReplicationDns", replicationDns);
            this.replicationDns = replicationDns;
            return this;
        }

        /**
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder replicationGateway(String replicationGateway) {
            this.putQueryParameter("ReplicationGateway", replicationGateway);
            this.replicationGateway = replicationGateway;
            return this;
        }

        /**
         * <p>Target site infrastructure ID.</p>
         * 
         * <strong>example:</strong>
         * <p>is-000bzkmmlwgibbduuoff</p>
         */
        public Builder replicationInfrastructureId(String replicationInfrastructureId) {
            this.putQueryParameter("ReplicationInfrastructureId", replicationInfrastructureId);
            this.replicationInfrastructureId = replicationInfrastructureId;
            return this;
        }

        /**
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder replicationIpAddress(String replicationIpAddress) {
            this.putQueryParameter("ReplicationIpAddress", replicationIpAddress);
            this.replicationIpAddress = replicationIpAddress;
            return this;
        }

        /**
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder replicationLocation(String replicationLocation) {
            this.putQueryParameter("ReplicationLocation", replicationLocation);
            this.replicationLocation = replicationLocation;
            return this;
        }

        /**
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder replicationNetMask(String replicationNetMask) {
            this.putQueryParameter("ReplicationNetMask", replicationNetMask);
            this.replicationNetMask = replicationNetMask;
            return this;
        }

        /**
         * <p>VSwitch ID of the replication network for reverse replication.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1ii4x07tey6sisg4blp</p>
         */
        public Builder replicationNetwork(String replicationNetwork) {
            this.putQueryParameter("ReplicationNetwork", replicationNetwork);
            this.replicationNetwork = replicationNetwork;
            return this;
        }

        /**
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder replicationUseDhcp(Boolean replicationUseDhcp) {
            this.putQueryParameter("ReplicationUseDhcp", replicationUseDhcp);
            this.replicationUseDhcp = replicationUseDhcp;
            return this;
        }

        /**
         * <p>Use the source instance for reverse replication.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder replicationUseOriginalInstance(Boolean replicationUseOriginalInstance) {
            this.putQueryParameter("ReplicationUseOriginalInstance", replicationUseOriginalInstance);
            this.replicationUseOriginalInstance = replicationUseOriginalInstance;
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
         * <p>Protected server ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sr-000cm9ax8sh2381wa7kv</p>
         */
        public Builder serverId(String serverId) {
            this.putQueryParameter("ServerId", serverId);
            this.serverId = serverId;
            return this;
        }

        /**
         * <ul>
         * <li></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder shadowInstanceType(String shadowInstanceType) {
            this.putQueryParameter("ShadowInstanceType", shadowInstanceType);
            this.shadowInstanceType = shadowInstanceType;
            return this;
        }

        @Override
        public ReversedEnableReplicationRequest build() {
            return new ReversedEnableReplicationRequest(this);
        } 

    } 

}
