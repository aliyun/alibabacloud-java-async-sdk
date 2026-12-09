// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link CreateVaultReplicationRequest} extends {@link RequestModel}
 *
 * <p>CreateVaultReplicationRequest</p>
 */
public class CreateVaultReplicationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationSourceRegionId")
    private String replicationSourceRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationSourceVaultId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String replicationSourceVaultId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationTargetVaultId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String replicationTargetVaultId;

    private CreateVaultReplicationRequest(Builder builder) {
        super(builder);
        this.replicationSourceRegionId = builder.replicationSourceRegionId;
        this.replicationSourceVaultId = builder.replicationSourceVaultId;
        this.replicationTargetVaultId = builder.replicationTargetVaultId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateVaultReplicationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return replicationSourceRegionId
     */
    public String getReplicationSourceRegionId() {
        return this.replicationSourceRegionId;
    }

    /**
     * @return replicationSourceVaultId
     */
    public String getReplicationSourceVaultId() {
        return this.replicationSourceVaultId;
    }

    /**
     * @return replicationTargetVaultId
     */
    public String getReplicationTargetVaultId() {
        return this.replicationTargetVaultId;
    }

    public static final class Builder extends Request.Builder<CreateVaultReplicationRequest, Builder> {
        private String replicationSourceRegionId; 
        private String replicationSourceVaultId; 
        private String replicationTargetVaultId; 

        private Builder() {
            super();
        } 

        private Builder(CreateVaultReplicationRequest request) {
            super(request);
            this.replicationSourceRegionId = request.replicationSourceRegionId;
            this.replicationSourceVaultId = request.replicationSourceVaultId;
            this.replicationTargetVaultId = request.replicationTargetVaultId;
        } 

        /**
         * <p>The region ID of the replication source. If you do not specify this parameter, the default value is the region where the API operation is called.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder replicationSourceRegionId(String replicationSourceRegionId) {
            this.putQueryParameter("ReplicationSourceRegionId", replicationSourceRegionId);
            this.replicationSourceRegionId = replicationSourceRegionId;
            return this;
        }

        /**
         * <p>The ID of the replication source vault.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>v-*********************</p>
         */
        public Builder replicationSourceVaultId(String replicationSourceVaultId) {
            this.putQueryParameter("ReplicationSourceVaultId", replicationSourceVaultId);
            this.replicationSourceVaultId = replicationSourceVaultId;
            return this;
        }

        /**
         * <p>The ID of the replication target vault.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>r-*********************</p>
         */
        public Builder replicationTargetVaultId(String replicationTargetVaultId) {
            this.putQueryParameter("ReplicationTargetVaultId", replicationTargetVaultId);
            this.replicationTargetVaultId = replicationTargetVaultId;
            return this;
        }

        @Override
        public CreateVaultReplicationRequest build() {
            return new CreateVaultReplicationRequest(this);
        } 

    } 

}
