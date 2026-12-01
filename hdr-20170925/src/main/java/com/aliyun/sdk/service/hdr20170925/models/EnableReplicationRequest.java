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
 * {@link EnableReplicationRequest} extends {@link RequestModel}
 *
 * <p>EnableReplicationRequest</p>
 */
public class EnableReplicationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrashConsistentPointPolicy")
    private String crashConsistentPointPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecoveryNetwork")
    private String recoveryNetwork;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationNetwork")
    private String replicationNetwork;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationUseEssd")
    private Boolean replicationUseEssd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationUseSsd")
    private Boolean replicationUseSsd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerId")
    private String serverId;

    private EnableReplicationRequest(Builder builder) {
        super(builder);
        this.crashConsistentPointPolicy = builder.crashConsistentPointPolicy;
        this.recoveryNetwork = builder.recoveryNetwork;
        this.replicationNetwork = builder.replicationNetwork;
        this.replicationUseEssd = builder.replicationUseEssd;
        this.replicationUseSsd = builder.replicationUseSsd;
        this.serverId = builder.serverId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EnableReplicationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return replicationNetwork
     */
    public String getReplicationNetwork() {
        return this.replicationNetwork;
    }

    /**
     * @return replicationUseEssd
     */
    public Boolean getReplicationUseEssd() {
        return this.replicationUseEssd;
    }

    /**
     * @return replicationUseSsd
     */
    public Boolean getReplicationUseSsd() {
        return this.replicationUseSsd;
    }

    /**
     * @return serverId
     */
    public String getServerId() {
        return this.serverId;
    }

    public static final class Builder extends Request.Builder<EnableReplicationRequest, Builder> {
        private String crashConsistentPointPolicy; 
        private String recoveryNetwork; 
        private String replicationNetwork; 
        private Boolean replicationUseEssd; 
        private Boolean replicationUseSsd; 
        private String serverId; 

        private Builder() {
            super();
        } 

        private Builder(EnableReplicationRequest request) {
            super(request);
            this.crashConsistentPointPolicy = request.crashConsistentPointPolicy;
            this.recoveryNetwork = request.recoveryNetwork;
            this.replicationNetwork = request.replicationNetwork;
            this.replicationUseEssd = request.replicationUseEssd;
            this.replicationUseSsd = request.replicationUseSsd;
            this.serverId = request.serverId;
        } 

        /**
         * <p>The recovery point policy.</p>
         */
        public Builder crashConsistentPointPolicy(String crashConsistentPointPolicy) {
            this.putQueryParameter("CrashConsistentPointPolicy", crashConsistentPointPolicy);
            this.crashConsistentPointPolicy = crashConsistentPointPolicy;
            return this;
        }

        /**
         * <p>The ID of the vSwitch for the recovery network.</p>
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
         * <p>The ID of the vSwitch for the replication network.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1g0s2u3b2kbn46kiy53</p>
         */
        public Builder replicationNetwork(String replicationNetwork) {
            this.putQueryParameter("ReplicationNetwork", replicationNetwork);
            this.replicationNetwork = replicationNetwork;
            return this;
        }

        /**
         * <p>Specifies whether the replica instance uses an ESSD.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder replicationUseEssd(Boolean replicationUseEssd) {
            this.putQueryParameter("ReplicationUseEssd", replicationUseEssd);
            this.replicationUseEssd = replicationUseEssd;
            return this;
        }

        /**
         * <p>Specifies whether the replication instance uses standard SSDs.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder replicationUseSsd(Boolean replicationUseSsd) {
            this.putQueryParameter("ReplicationUseSsd", replicationUseSsd);
            this.replicationUseSsd = replicationUseSsd;
            return this;
        }

        /**
         * <p>The ID of the protected server.</p>
         * 
         * <strong>example:</strong>
         * <p>sr-0005qxusucbo6yomzb9x</p>
         */
        public Builder serverId(String serverId) {
            this.putQueryParameter("ServerId", serverId);
            this.serverId = serverId;
            return this;
        }

        @Override
        public EnableReplicationRequest build() {
            return new EnableReplicationRequest(this);
        } 

    } 

}
