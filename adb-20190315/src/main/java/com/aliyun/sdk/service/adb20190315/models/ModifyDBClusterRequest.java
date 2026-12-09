// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20190315.models;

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
 * {@link ModifyDBClusterRequest} extends {@link RequestModel}
 *
 * <p>ModifyDBClusterRequest</p>
 */
public class ModifyDBClusterRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ComputeResource")
    private String computeResource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterCategory")
    private String DBClusterCategory;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBNodeClass")
    private String DBNodeClass;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBNodeGroupCount")
    private String DBNodeGroupCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBNodeStorage")
    private String DBNodeStorage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DiskPerformanceLevel")
    private String diskPerformanceLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticIOResource")
    @com.aliyun.core.annotation.Validation(maximum = 200)
    private Integer elasticIOResource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticIOResourceSize")
    private String elasticIOResourceSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExecutorCount")
    private String executorCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Mode")
    private String mode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModifyType")
    private String modifyType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StorageResource")
    private String storageResource;

    private ModifyDBClusterRequest(Builder builder) {
        super(builder);
        this.computeResource = builder.computeResource;
        this.DBClusterCategory = builder.DBClusterCategory;
        this.DBClusterId = builder.DBClusterId;
        this.DBNodeClass = builder.DBNodeClass;
        this.DBNodeGroupCount = builder.DBNodeGroupCount;
        this.DBNodeStorage = builder.DBNodeStorage;
        this.diskPerformanceLevel = builder.diskPerformanceLevel;
        this.elasticIOResource = builder.elasticIOResource;
        this.elasticIOResourceSize = builder.elasticIOResourceSize;
        this.executorCount = builder.executorCount;
        this.mode = builder.mode;
        this.modifyType = builder.modifyType;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.regionId = builder.regionId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.storageResource = builder.storageResource;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyDBClusterRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return computeResource
     */
    public String getComputeResource() {
        return this.computeResource;
    }

    /**
     * @return DBClusterCategory
     */
    public String getDBClusterCategory() {
        return this.DBClusterCategory;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return DBNodeClass
     */
    public String getDBNodeClass() {
        return this.DBNodeClass;
    }

    /**
     * @return DBNodeGroupCount
     */
    public String getDBNodeGroupCount() {
        return this.DBNodeGroupCount;
    }

    /**
     * @return DBNodeStorage
     */
    public String getDBNodeStorage() {
        return this.DBNodeStorage;
    }

    /**
     * @return diskPerformanceLevel
     */
    public String getDiskPerformanceLevel() {
        return this.diskPerformanceLevel;
    }

    /**
     * @return elasticIOResource
     */
    public Integer getElasticIOResource() {
        return this.elasticIOResource;
    }

    /**
     * @return elasticIOResourceSize
     */
    public String getElasticIOResourceSize() {
        return this.elasticIOResourceSize;
    }

    /**
     * @return executorCount
     */
    public String getExecutorCount() {
        return this.executorCount;
    }

    /**
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return modifyType
     */
    public String getModifyType() {
        return this.modifyType;
    }

    /**
     * @return ownerAccount
     */
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return storageResource
     */
    public String getStorageResource() {
        return this.storageResource;
    }

    public static final class Builder extends Request.Builder<ModifyDBClusterRequest, Builder> {
        private String computeResource; 
        private String DBClusterCategory; 
        private String DBClusterId; 
        private String DBNodeClass; 
        private String DBNodeGroupCount; 
        private String DBNodeStorage; 
        private String diskPerformanceLevel; 
        private Integer elasticIOResource; 
        private String elasticIOResourceSize; 
        private String executorCount; 
        private String mode; 
        private String modifyType; 
        private String ownerAccount; 
        private Long ownerId; 
        private String regionId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String storageResource; 

        private Builder() {
            super();
        } 

        private Builder(ModifyDBClusterRequest request) {
            super(request);
            this.computeResource = request.computeResource;
            this.DBClusterCategory = request.DBClusterCategory;
            this.DBClusterId = request.DBClusterId;
            this.DBNodeClass = request.DBNodeClass;
            this.DBNodeGroupCount = request.DBNodeGroupCount;
            this.DBNodeStorage = request.DBNodeStorage;
            this.diskPerformanceLevel = request.diskPerformanceLevel;
            this.elasticIOResource = request.elasticIOResource;
            this.elasticIOResourceSize = request.elasticIOResourceSize;
            this.executorCount = request.executorCount;
            this.mode = request.mode;
            this.modifyType = request.modifyType;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.regionId = request.regionId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.storageResource = request.storageResource;
        } 

        /**
         * <p>The compute resource. You can call the <a href="https://help.aliyun.com/document_detail/190632.html">DescribeAvailableResource</a> operation to query available compute resources in a specified region.</p>
         * <blockquote>
         * <p>This parameter is required when Mode is set to Flexible (elastic mode).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>32Core128GBNEW</p>
         */
        public Builder computeResource(String computeResource) {
            this.putQueryParameter("ComputeResource", computeResource);
            this.computeResource = computeResource;
            return this;
        }

        /**
         * <p>The edition. Valid values:</p>
         * <ul>
         * <li><strong>Cluster</strong>: Cluster Edition in reserved mode.</li>
         * </ul>
         * <p>&lt;props=&quot;china&quot;&gt;</p>
         * <blockquote>
         * <p>You can purchase Cluster Edition in reserved mode only in regions in the Chinese mainland and the Singapore region. In the Singapore region, you can purchase Cluster Edition in reserved mode only in pay-as-you-go mode.</p>
         * </blockquote>
         * <ul>
         * <li><strong>MixedStorage</strong>: Cluster Edition in elastic mode (new version).<blockquote>
         * <p>If DBClusterCategory is set to Cluster, Mode must be set to Reserver. If DBClusterCategory is set to MixedStorage, Mode must be set to Flexible. Otherwise, the cluster fails to be created.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MixedStorage</p>
         */
        public Builder DBClusterCategory(String DBClusterCategory) {
            this.putQueryParameter("DBClusterCategory", DBClusterCategory);
            this.DBClusterCategory = DBClusterCategory;
            return this;
        }

        /**
         * <p>The ID of the Data Warehouse Edition cluster.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>am-bp1u8c0mgfg58****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The node specifications. Valid values:</p>
         * <ul>
         * <li><strong>C8</strong></li>
         * <li><strong>C32</strong><blockquote>
         * <p>This parameter is required when Mode is set to Reserver (reserved mode).</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>C32</p>
         */
        public Builder DBNodeClass(String DBNodeClass) {
            this.putQueryParameter("DBNodeClass", DBNodeClass);
            this.DBNodeClass = DBNodeClass;
            return this;
        }

        /**
         * <p>The number of node groups. Valid values: 1 to 200.</p>
         * <blockquote>
         * <p>This parameter is required when Mode is set to Reserver (reserved mode).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder DBNodeGroupCount(String DBNodeGroupCount) {
            this.putQueryParameter("DBNodeGroupCount", DBNodeGroupCount);
            this.DBNodeGroupCount = DBNodeGroupCount;
            return this;
        }

        /**
         * <p>The storage space of a node. Valid values:
         * &lt;props=&quot;china&quot;&gt;</p>
         * <ul>
         * <li>If the node class is C8, valid values are 100 to 1000 GB.
         * &lt;props=&quot;intl&quot;&gt;</li>
         * <li>If the node class is C8, valid values are 100 to 2000 GB.</li>
         * <li>If the node class is C32, valid values are 100 to 8000 GB.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This parameter is required when Mode is set to Reserver (reserved mode).</li>
         * <li>The step size is 100 GB for values less than 1000 GB, and 1000 GB for values of 1000 GB or greater.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder DBNodeStorage(String DBNodeStorage) {
            this.putQueryParameter("DBNodeStorage", DBNodeStorage);
            this.DBNodeStorage = DBNodeStorage;
            return this;
        }

        /**
         * <p>The performance level (PL) of the cloud disk. Valid values:</p>
         * <ul>
         * <li>PL0</li>
         * <li>PL1</li>
         * <li>PL2</li>
         * <li>PL3</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        public Builder diskPerformanceLevel(String diskPerformanceLevel) {
            this.putQueryParameter("DiskPerformanceLevel", diskPerformanceLevel);
            this.diskPerformanceLevel = diskPerformanceLevel;
            return this;
        }

        /**
         * <p>The number of elastic I/O resources. The maximum number of elastic I/O resources that you can purchase varies based on the specification.</p>
         * <ul>
         * <li>If the elastic I/O resource specification is 8 cores and 64 GB, you can purchase up to 32 groups.</li>
         * <li>If the elastic I/O resource specification is 12 cores and 96 GB, you can purchase up to 16 groups.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder elasticIOResource(Integer elasticIOResource) {
            this.putQueryParameter("ElasticIOResource", elasticIOResource);
            this.elasticIOResource = elasticIOResource;
            return this;
        }

        /**
         * <p>The node specifications for a single node of elastic I/O resources. Valid values:</p>
         * <ul>
         * <li><strong>8Core64GB</strong>: If the node specifications for a single node are set to <strong>8Core64GB</strong>, the specifications of a group of elastic I/O resources are 24 cores and 192 GB.</li>
         * <li><strong>12Core96GB</strong>: If the node specifications for a single node are set to <strong>12Core96GB</strong>, the specifications of a group of elastic I/O resources are 36 cores and 288 GB.</li>
         * </ul>
         * <blockquote>
         * <p>This configuration is supported only when the cluster meets the following conditions:</p>
         * <ul>
         * <li>The cluster must be in elastic mode.</li>
         * <li>The cluster is in the China (Guangzhou), China (Shenzhen), China (Hangzhou), China (Shanghai), China (Qingdao), China (Beijing), or China (Zhangjiakou) region, and has a compute resource of 16 cores and 64 GB (Cluster Edition) or higher specifications.</li>
         * <li>The cluster is in other regions and has a compute resource of 32 cores and 128 GB or higher specifications.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>8Core64GB</p>
         */
        public Builder elasticIOResourceSize(String elasticIOResourceSize) {
            this.putQueryParameter("ElasticIOResourceSize", elasticIOResourceSize);
            this.elasticIOResourceSize = elasticIOResourceSize;
            return this;
        }

        /**
         * <p>Not applicable.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder executorCount(String executorCount) {
            this.putQueryParameter("ExecutorCount", executorCount);
            this.executorCount = executorCount;
            return this;
        }

        /**
         * <p>The mode. Valid values:</p>
         * <ul>
         * <li><strong>Reserver</strong>: reserved mode.</li>
         * <li><strong>Flexible</strong>: elastic mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Flexible</p>
         */
        public Builder mode(String mode) {
            this.putQueryParameter("Mode", mode);
            this.mode = mode;
            return this;
        }

        /**
         * <p>The modification type. Valid values:</p>
         * <ul>
         * <li><strong>Upgrade</strong>: Upgrades the cluster.</li>
         * <li><strong>Downgrade</strong>: Downgrades the cluster.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Upgrade</p>
         */
        public Builder modifyType(String modifyType) {
            this.putQueryParameter("ModifyType", modifyType);
            this.modifyType = modifyType;
            return this;
        }

        /**
         * OwnerAccount.
         */
        public Builder ownerAccount(String ownerAccount) {
            this.putQueryParameter("OwnerAccount", ownerAccount);
            this.ownerAccount = ownerAccount;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The region ID. You can call the <a href="https://help.aliyun.com/document_detail/143074.html">DescribeRegions</a> operation to query available regions.</p>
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
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>Not applicable.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder storageResource(String storageResource) {
            this.putQueryParameter("StorageResource", storageResource);
            this.storageResource = storageResource;
            return this;
        }

        @Override
        public ModifyDBClusterRequest build() {
            return new ModifyDBClusterRequest(this);
        } 

    } 

}
