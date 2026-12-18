// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dts20200101.models;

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
 * {@link PreCheckCreateGadOrderRequest} extends {@link RequestModel}
 *
 * <p>PreCheckCreateGadOrderRequest</p>
 */
public class PreCheckCreateGadOrderRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MasterDatabaseName")
    private String masterDatabaseName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MasterEngineArchType")
    private String masterEngineArchType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MasterShardAccountName")
    private String masterShardAccountName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MasterShardAccountPassword")
    private String masterShardAccountPassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private String ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SlaveDatabaseName")
    private String slaveDatabaseName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SlaveDbInstanceId")
    private String slaveDbInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SlaveDbInstanceRegion")
    private String slaveDbInstanceRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SlaveEngineArchType")
    private String slaveEngineArchType;

    private PreCheckCreateGadOrderRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.masterDatabaseName = builder.masterDatabaseName;
        this.masterEngineArchType = builder.masterEngineArchType;
        this.masterShardAccountName = builder.masterShardAccountName;
        this.masterShardAccountPassword = builder.masterShardAccountPassword;
        this.ownerId = builder.ownerId;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.slaveDatabaseName = builder.slaveDatabaseName;
        this.slaveDbInstanceId = builder.slaveDbInstanceId;
        this.slaveDbInstanceRegion = builder.slaveDbInstanceRegion;
        this.slaveEngineArchType = builder.slaveEngineArchType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PreCheckCreateGadOrderRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return masterDatabaseName
     */
    public String getMasterDatabaseName() {
        return this.masterDatabaseName;
    }

    /**
     * @return masterEngineArchType
     */
    public String getMasterEngineArchType() {
        return this.masterEngineArchType;
    }

    /**
     * @return masterShardAccountName
     */
    public String getMasterShardAccountName() {
        return this.masterShardAccountName;
    }

    /**
     * @return masterShardAccountPassword
     */
    public String getMasterShardAccountPassword() {
        return this.masterShardAccountPassword;
    }

    /**
     * @return ownerId
     */
    public String getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return slaveDatabaseName
     */
    public String getSlaveDatabaseName() {
        return this.slaveDatabaseName;
    }

    /**
     * @return slaveDbInstanceId
     */
    public String getSlaveDbInstanceId() {
        return this.slaveDbInstanceId;
    }

    /**
     * @return slaveDbInstanceRegion
     */
    public String getSlaveDbInstanceRegion() {
        return this.slaveDbInstanceRegion;
    }

    /**
     * @return slaveEngineArchType
     */
    public String getSlaveEngineArchType() {
        return this.slaveEngineArchType;
    }

    public static final class Builder extends Request.Builder<PreCheckCreateGadOrderRequest, Builder> {
        private String instanceId; 
        private String masterDatabaseName; 
        private String masterEngineArchType; 
        private String masterShardAccountName; 
        private String masterShardAccountPassword; 
        private String ownerId; 
        private String regionId; 
        private String resourceGroupId; 
        private String slaveDatabaseName; 
        private String slaveDbInstanceId; 
        private String slaveDbInstanceRegion; 
        private String slaveEngineArchType; 

        private Builder() {
            super();
        } 

        private Builder(PreCheckCreateGadOrderRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.masterDatabaseName = request.masterDatabaseName;
            this.masterEngineArchType = request.masterEngineArchType;
            this.masterShardAccountName = request.masterShardAccountName;
            this.masterShardAccountPassword = request.masterShardAccountPassword;
            this.ownerId = request.ownerId;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
            this.slaveDatabaseName = request.slaveDatabaseName;
            this.slaveDbInstanceId = request.slaveDbInstanceId;
            this.slaveDbInstanceRegion = request.slaveDbInstanceRegion;
            this.slaveEngineArchType = request.slaveEngineArchType;
        } 

        /**
         * <p>The ID of the global active instance group.</p>
         * 
         * <strong>example:</strong>
         * <p>gad-bp1i99e8l7913****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The name of the primary database.</p>
         * 
         * <strong>example:</strong>
         * <p>demo1</p>
         */
        public Builder masterDatabaseName(String masterDatabaseName) {
            this.putQueryParameter("MasterDatabaseName", masterDatabaseName);
            this.masterDatabaseName = masterDatabaseName;
            return this;
        }

        /**
         * <p>The architecture type of the primary database. Valid values:</p>
         * <ul>
         * <li>1: replica set</li>
         * <li>2: sharded cluster</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder masterEngineArchType(String masterEngineArchType) {
            this.putQueryParameter("MasterEngineArchType", masterEngineArchType);
            this.masterEngineArchType = masterEngineArchType;
            return this;
        }

        /**
         * <p>The shard account of the primary database.</p>
         * 
         * <strong>example:</strong>
         * <p>dts_shard_user</p>
         */
        public Builder masterShardAccountName(String masterShardAccountName) {
            this.putQueryParameter("MasterShardAccountName", masterShardAccountName);
            this.masterShardAccountName = masterShardAccountName;
            return this;
        }

        /**
         * <p>The password of the shard account for the primary database.</p>
         * 
         * <strong>example:</strong>
         * <p>DtsShard****2026</p>
         */
        public Builder masterShardAccountPassword(String masterShardAccountPassword) {
            this.putQueryParameter("MasterShardAccountPassword", masterShardAccountPassword);
            this.masterShardAccountPassword = masterShardAccountPassword;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(String ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The region where the DTS instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfntftbiobqyky</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The name of the secondary database.</p>
         * 
         * <strong>example:</strong>
         * <p>demo1</p>
         */
        public Builder slaveDatabaseName(String slaveDatabaseName) {
            this.putQueryParameter("SlaveDatabaseName", slaveDatabaseName);
            this.slaveDatabaseName = slaveDatabaseName;
            return this;
        }

        /**
         * <p>The instance ID of the secondary database.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp17562h64****</p>
         */
        public Builder slaveDbInstanceId(String slaveDbInstanceId) {
            this.putQueryParameter("SlaveDbInstanceId", slaveDbInstanceId);
            this.slaveDbInstanceId = slaveDbInstanceId;
            return this;
        }

        /**
         * <p>The region of the secondary database instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder slaveDbInstanceRegion(String slaveDbInstanceRegion) {
            this.putQueryParameter("SlaveDbInstanceRegion", slaveDbInstanceRegion);
            this.slaveDbInstanceRegion = slaveDbInstanceRegion;
            return this;
        }

        /**
         * <p>The architecture type of the secondary database engine.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder slaveEngineArchType(String slaveEngineArchType) {
            this.putQueryParameter("SlaveEngineArchType", slaveEngineArchType);
            this.slaveEngineArchType = slaveEngineArchType;
            return this;
        }

        @Override
        public PreCheckCreateGadOrderRequest build() {
            return new PreCheckCreateGadOrderRequest(this);
        } 

    } 

}
