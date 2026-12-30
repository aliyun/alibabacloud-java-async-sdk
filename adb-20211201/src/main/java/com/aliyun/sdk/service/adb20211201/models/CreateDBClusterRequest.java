// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link CreateDBClusterRequest} extends {@link RequestModel}
 *
 * <p>CreateDBClusterRequest</p>
 */
public class CreateDBClusterRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AINodeNumber")
    private Integer AINodeNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AINodeSpec")
    private String AINodeSpec;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupSetId")
    private String backupSetId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloneSourceRegionId")
    private String cloneSourceRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ComputeResource")
    private String computeResource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterDescription")
    private String DBClusterDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterNetworkType")
    private String DBClusterNetworkType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DiskEncryption")
    private Boolean diskEncryption;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableDefaultResourcePool")
    private Boolean enableDefaultResourcePool;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableSSL")
    private Boolean enableSSL;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KmsId")
    private String kmsId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PayType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String payType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Period")
    private String period;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductForm")
    private String productForm;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductVersion")
    private String productVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReservedNodeCount")
    private Integer reservedNodeCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReservedNodeSize")
    private String reservedNodeSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RestoreToTime")
    private String restoreToTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RestoreType")
    private String restoreType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoutingControllerNodeCountPaid")
    private String routingControllerNodeCountPaid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoutingControllerNodeSize")
    private String routingControllerNodeSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecondaryVSwitchId")
    private String secondaryVSwitchId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecondaryZoneId")
    private String secondaryZoneId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceDbClusterId")
    private String sourceDbClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StorageResource")
    private String storageResource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tag")
    private java.util.List<Tag> tag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UsedTime")
    private String usedTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VPCId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String VPCId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String vSwitchId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String zoneId;

    private CreateDBClusterRequest(Builder builder) {
        super(builder);
        this.AINodeNumber = builder.AINodeNumber;
        this.AINodeSpec = builder.AINodeSpec;
        this.backupSetId = builder.backupSetId;
        this.cloneSourceRegionId = builder.cloneSourceRegionId;
        this.computeResource = builder.computeResource;
        this.DBClusterDescription = builder.DBClusterDescription;
        this.DBClusterNetworkType = builder.DBClusterNetworkType;
        this.DBClusterVersion = builder.DBClusterVersion;
        this.diskEncryption = builder.diskEncryption;
        this.enableDefaultResourcePool = builder.enableDefaultResourcePool;
        this.enableSSL = builder.enableSSL;
        this.kmsId = builder.kmsId;
        this.payType = builder.payType;
        this.period = builder.period;
        this.productForm = builder.productForm;
        this.productVersion = builder.productVersion;
        this.regionId = builder.regionId;
        this.reservedNodeCount = builder.reservedNodeCount;
        this.reservedNodeSize = builder.reservedNodeSize;
        this.resourceGroupId = builder.resourceGroupId;
        this.restoreToTime = builder.restoreToTime;
        this.restoreType = builder.restoreType;
        this.routingControllerNodeCountPaid = builder.routingControllerNodeCountPaid;
        this.routingControllerNodeSize = builder.routingControllerNodeSize;
        this.secondaryVSwitchId = builder.secondaryVSwitchId;
        this.secondaryZoneId = builder.secondaryZoneId;
        this.sourceDbClusterId = builder.sourceDbClusterId;
        this.storageResource = builder.storageResource;
        this.tag = builder.tag;
        this.usedTime = builder.usedTime;
        this.VPCId = builder.VPCId;
        this.vSwitchId = builder.vSwitchId;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDBClusterRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return AINodeNumber
     */
    public Integer getAINodeNumber() {
        return this.AINodeNumber;
    }

    /**
     * @return AINodeSpec
     */
    public String getAINodeSpec() {
        return this.AINodeSpec;
    }

    /**
     * @return backupSetId
     */
    public String getBackupSetId() {
        return this.backupSetId;
    }

    /**
     * @return cloneSourceRegionId
     */
    public String getCloneSourceRegionId() {
        return this.cloneSourceRegionId;
    }

    /**
     * @return computeResource
     */
    public String getComputeResource() {
        return this.computeResource;
    }

    /**
     * @return DBClusterDescription
     */
    public String getDBClusterDescription() {
        return this.DBClusterDescription;
    }

    /**
     * @return DBClusterNetworkType
     */
    public String getDBClusterNetworkType() {
        return this.DBClusterNetworkType;
    }

    /**
     * @return DBClusterVersion
     */
    public String getDBClusterVersion() {
        return this.DBClusterVersion;
    }

    /**
     * @return diskEncryption
     */
    public Boolean getDiskEncryption() {
        return this.diskEncryption;
    }

    /**
     * @return enableDefaultResourcePool
     */
    public Boolean getEnableDefaultResourcePool() {
        return this.enableDefaultResourcePool;
    }

    /**
     * @return enableSSL
     */
    public Boolean getEnableSSL() {
        return this.enableSSL;
    }

    /**
     * @return kmsId
     */
    public String getKmsId() {
        return this.kmsId;
    }

    /**
     * @return payType
     */
    public String getPayType() {
        return this.payType;
    }

    /**
     * @return period
     */
    public String getPeriod() {
        return this.period;
    }

    /**
     * @return productForm
     */
    public String getProductForm() {
        return this.productForm;
    }

    /**
     * @return productVersion
     */
    public String getProductVersion() {
        return this.productVersion;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return reservedNodeCount
     */
    public Integer getReservedNodeCount() {
        return this.reservedNodeCount;
    }

    /**
     * @return reservedNodeSize
     */
    public String getReservedNodeSize() {
        return this.reservedNodeSize;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return restoreToTime
     */
    public String getRestoreToTime() {
        return this.restoreToTime;
    }

    /**
     * @return restoreType
     */
    public String getRestoreType() {
        return this.restoreType;
    }

    /**
     * @return routingControllerNodeCountPaid
     */
    public String getRoutingControllerNodeCountPaid() {
        return this.routingControllerNodeCountPaid;
    }

    /**
     * @return routingControllerNodeSize
     */
    public String getRoutingControllerNodeSize() {
        return this.routingControllerNodeSize;
    }

    /**
     * @return secondaryVSwitchId
     */
    public String getSecondaryVSwitchId() {
        return this.secondaryVSwitchId;
    }

    /**
     * @return secondaryZoneId
     */
    public String getSecondaryZoneId() {
        return this.secondaryZoneId;
    }

    /**
     * @return sourceDbClusterId
     */
    public String getSourceDbClusterId() {
        return this.sourceDbClusterId;
    }

    /**
     * @return storageResource
     */
    public String getStorageResource() {
        return this.storageResource;
    }

    /**
     * @return tag
     */
    public java.util.List<Tag> getTag() {
        return this.tag;
    }

    /**
     * @return usedTime
     */
    public String getUsedTime() {
        return this.usedTime;
    }

    /**
     * @return VPCId
     */
    public String getVPCId() {
        return this.VPCId;
    }

    /**
     * @return vSwitchId
     */
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder extends Request.Builder<CreateDBClusterRequest, Builder> {
        private Integer AINodeNumber; 
        private String AINodeSpec; 
        private String backupSetId; 
        private String cloneSourceRegionId; 
        private String computeResource; 
        private String DBClusterDescription; 
        private String DBClusterNetworkType; 
        private String DBClusterVersion; 
        private Boolean diskEncryption; 
        private Boolean enableDefaultResourcePool; 
        private Boolean enableSSL; 
        private String kmsId; 
        private String payType; 
        private String period; 
        private String productForm; 
        private String productVersion; 
        private String regionId; 
        private Integer reservedNodeCount; 
        private String reservedNodeSize; 
        private String resourceGroupId; 
        private String restoreToTime; 
        private String restoreType; 
        private String routingControllerNodeCountPaid; 
        private String routingControllerNodeSize; 
        private String secondaryVSwitchId; 
        private String secondaryZoneId; 
        private String sourceDbClusterId; 
        private String storageResource; 
        private java.util.List<Tag> tag; 
        private String usedTime; 
        private String VPCId; 
        private String vSwitchId; 
        private String zoneId; 

        private Builder() {
            super();
        } 

        private Builder(CreateDBClusterRequest request) {
            super(request);
            this.AINodeNumber = request.AINodeNumber;
            this.AINodeSpec = request.AINodeSpec;
            this.backupSetId = request.backupSetId;
            this.cloneSourceRegionId = request.cloneSourceRegionId;
            this.computeResource = request.computeResource;
            this.DBClusterDescription = request.DBClusterDescription;
            this.DBClusterNetworkType = request.DBClusterNetworkType;
            this.DBClusterVersion = request.DBClusterVersion;
            this.diskEncryption = request.diskEncryption;
            this.enableDefaultResourcePool = request.enableDefaultResourcePool;
            this.enableSSL = request.enableSSL;
            this.kmsId = request.kmsId;
            this.payType = request.payType;
            this.period = request.period;
            this.productForm = request.productForm;
            this.productVersion = request.productVersion;
            this.regionId = request.regionId;
            this.reservedNodeCount = request.reservedNodeCount;
            this.reservedNodeSize = request.reservedNodeSize;
            this.resourceGroupId = request.resourceGroupId;
            this.restoreToTime = request.restoreToTime;
            this.restoreType = request.restoreType;
            this.routingControllerNodeCountPaid = request.routingControllerNodeCountPaid;
            this.routingControllerNodeSize = request.routingControllerNodeSize;
            this.secondaryVSwitchId = request.secondaryVSwitchId;
            this.secondaryZoneId = request.secondaryZoneId;
            this.sourceDbClusterId = request.sourceDbClusterId;
            this.storageResource = request.storageResource;
            this.tag = request.tag;
            this.usedTime = request.usedTime;
            this.VPCId = request.VPCId;
            this.vSwitchId = request.vSwitchId;
            this.zoneId = request.zoneId;
        } 

        /**
         * <p>The number of AI nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder AINodeNumber(Integer AINodeNumber) {
            this.putQueryParameter("AINodeNumber", AINodeNumber);
            this.AINodeNumber = AINodeNumber;
            return this;
        }

        /**
         * <p>The AI node specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>ADB.MLPlus.4</p>
         */
        public Builder AINodeSpec(String AINodeSpec) {
            this.putQueryParameter("AINodeSpec", AINodeSpec);
            this.AINodeSpec = AINodeSpec;
            return this;
        }

        /**
         * <p>The ID of the backup set used for restoration.
         * You can call the <a href="https://help.aliyun.com/document_detail/612318.html">DescribeBackups</a> operation to query the backup sets of the cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>1880808684</p>
         */
        public Builder backupSetId(String backupSetId) {
            this.putQueryParameter("BackupSetId", backupSetId);
            this.backupSetId = backupSetId;
            return this;
        }

        /**
         * <p>The region of the source cluster.
         * This parameter is required for cross-region cloning.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder cloneSourceRegionId(String cloneSourceRegionId) {
            this.putQueryParameter("CloneSourceRegionId", cloneSourceRegionId);
            this.cloneSourceRegionId = cloneSourceRegionId;
            return this;
        }

        /**
         * <p>The reserved computing resources. Valid values: 0 ACU to 4096 ACU. Step: 16. 1 ACU is approximately equal to 1 core and 4 GB of memory. Specify the unit when you set this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>16ACU</p>
         */
        public Builder computeResource(String computeResource) {
            this.putQueryParameter("ComputeResource", computeResource);
            this.computeResource = computeResource;
            return this;
        }

        /**
         * <p>The description of the cluster.</p>
         * <ul>
         * <li>The description cannot start with <code>http://</code> or <code>https://</code>.</li>
         * <li>The description must be 2 to 256 characters in length.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder DBClusterDescription(String DBClusterDescription) {
            this.putQueryParameter("DBClusterDescription", DBClusterDescription);
            this.DBClusterDescription = DBClusterDescription;
            return this;
        }

        /**
         * <p>The network type of the cluster. Only <strong>VPC</strong> is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>VPC</p>
         */
        public Builder DBClusterNetworkType(String DBClusterNetworkType) {
            this.putQueryParameter("DBClusterNetworkType", DBClusterNetworkType);
            this.DBClusterNetworkType = DBClusterNetworkType;
            return this;
        }

        /**
         * <p>The version of the Data Lakehouse Edition cluster. Valid value: <strong>5.0</strong>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5.0</p>
         */
        public Builder DBClusterVersion(String DBClusterVersion) {
            this.putQueryParameter("DBClusterVersion", DBClusterVersion);
            this.DBClusterVersion = DBClusterVersion;
            return this;
        }

        /**
         * <p>Specifies whether to enable cloud disk encryption.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder diskEncryption(Boolean diskEncryption) {
            this.putQueryParameter("DiskEncryption", diskEncryption);
            this.diskEncryption = diskEncryption;
            return this;
        }

        /**
         * <p>Specifies whether to allocate all reserved computing resources to the default resource group (user_default). Valid values:</p>
         * <ul>
         * <li><strong>true</strong> (default): yes.</li>
         * <li><strong>false</strong>: no.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableDefaultResourcePool(Boolean enableDefaultResourcePool) {
            this.putQueryParameter("EnableDefaultResourcePool", enableDefaultResourcePool);
            this.enableDefaultResourcePool = enableDefaultResourcePool;
            return this;
        }

        /**
         * <p>Specifies whether to enable SSL encryption. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enables SSL encryption.</li>
         * <li><strong>false</strong>: disables SSL encryption.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableSSL(Boolean enableSSL) {
            this.putQueryParameter("EnableSSL", enableSSL);
            this.enableSSL = enableSSL;
            return this;
        }

        /**
         * <p>The ID of the key used to encrypt cloud disk data.
         * This parameter is used only when cloud disk encryption is enabled for the AnalyticDB for MySQL cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>e1935511-cf88-1123-a0f8-1be8d251****</p>
         */
        public Builder kmsId(String kmsId) {
            this.putQueryParameter("KmsId", kmsId);
            this.kmsId = kmsId;
            return this;
        }

        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li><strong>Postpaid</strong>: pay-as-you-go.</li>
         * <li><strong>Prepaid</strong>: subscription.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Prepaid</p>
         */
        public Builder payType(String payType) {
            this.putQueryParameter("PayType", payType);
            this.payType = payType;
            return this;
        }

        /**
         * <p>The subscription period of the subscription cluster. Valid values:</p>
         * <ul>
         * <li><strong>Year</strong>: yearly subscription.</li>
         * <li><strong>Month</strong>: monthly subscription.
         * This parameter is required when PayType is set to <strong>Prepaid</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Month</p>
         */
        public Builder period(String period) {
            this.putQueryParameter("Period", period);
            this.period = period;
            return this;
        }

        /**
         * <p>The product form. Valid values:</p>
         * <ul>
         * <li><strong>IntegrationForm</strong>: integrated form.</li>
         * <li><strong>LegacyForm</strong>: Data Lakehouse Edition.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>LegacyForm</p>
         */
        public Builder productForm(String productForm) {
            this.putQueryParameter("ProductForm", productForm);
            this.productForm = productForm;
            return this;
        }

        /**
         * <p>The product edition. Valid values:</p>
         * <ul>
         * <li><strong>BasicVersion</strong>: Basic Edition.</li>
         * <li><strong>EnterpriseVersion</strong>: Enterprise Edition.
         * This parameter is required only when ProductForm is set to IntegrationForm.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BasicVersion</p>
         */
        public Builder productVersion(String productVersion) {
            this.putQueryParameter("ProductVersion", productVersion);
            this.productVersion = productVersion;
            return this;
        }

        /**
         * <p>The region ID. You can call the <a href="https://help.aliyun.com/document_detail/454314.html">DescribeRegions</a> operation to query the region ID of a specified Data Lakehouse Edition cluster.</p>
         * <p>This parameter is required.</p>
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
         * <p>The number of reserved nodes. </p>
         * <ul>
         * <li>For Enterprise Edition, the default value is 3 and the step is 3.</li>
         * <li>For Basic Edition, the default value is 1.
         * This parameter is required only when ProductForm is set to IntegrationForm.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder reservedNodeCount(Integer reservedNodeCount) {
            this.putQueryParameter("ReservedNodeCount", reservedNodeCount);
            this.reservedNodeCount = reservedNodeCount;
            return this;
        }

        /**
         * <p>The reserved node specifications. Unit: ACU.</p>
         * 
         * <strong>example:</strong>
         * <p>8ACU</p>
         */
        public Builder reservedNodeSize(String reservedNodeSize) {
            this.putQueryParameter("ReservedNodeSize", reservedNodeSize);
            this.reservedNodeSize = reservedNodeSize;
            return this;
        }

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-4690g37929****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The point in time to which you want to restore the cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-09-20T03:13:56Z</p>
         */
        public Builder restoreToTime(String restoreToTime) {
            this.putQueryParameter("RestoreToTime", restoreToTime);
            this.restoreToTime = restoreToTime;
            return this;
        }

        /**
         * <p>The restoration method. Valid values:</p>
         * <ul>
         * <li><strong>backup</strong>: restores the cluster from a backup set. You must also specify the <strong>BackupSetId</strong> and <strong>SourceDBClusterId</strong> parameters.</li>
         * <li><strong>timepoint</strong>: restores the cluster to a specific point in time. You must also specify the <strong>RestoreToTime</strong> and <strong>SourceDBClusterId</strong> parameters.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>backup</p>
         */
        public Builder restoreType(String restoreType) {
            this.putQueryParameter("RestoreType", restoreType);
            this.restoreType = restoreType;
            return this;
        }

        /**
         * <p>The number of purchased routing controller (RC) nodes. Pass an integer string with a value from 1 to 128. This parameter is required when public cloud customers purchase instances that support RC purchases, and must be passed together with RoutingControllerNodeSize.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder routingControllerNodeCountPaid(String routingControllerNodeCountPaid) {
            this.putQueryParameter("RoutingControllerNodeCountPaid", routingControllerNodeCountPaid);
            this.routingControllerNodeCountPaid = routingControllerNodeCountPaid;
            return this;
        }

        /**
         * <p>The specifications of a single routing controller (RC) node. Unit: ACU. Pass a pure numeric string, such as 4 for 4 ACUs. The available specifications are subject to the sales configurations in the target region. This parameter is required when public cloud customers purchase instances that support RC purchases, and must be passed together with RoutingControllerNodeCountPaid.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder routingControllerNodeSize(String routingControllerNodeSize) {
            this.putQueryParameter("RoutingControllerNodeSize", routingControllerNodeSize);
            this.routingControllerNodeSize = routingControllerNodeSize;
            return this;
        }

        /**
         * <p>The ID of the secondary vSwitch.
         * The value of this parameter cannot be the same as the value of the VSwitchId parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1aadw9k19x451gx****</p>
         */
        public Builder secondaryVSwitchId(String secondaryVSwitchId) {
            this.putQueryParameter("SecondaryVSwitchId", secondaryVSwitchId);
            this.secondaryVSwitchId = secondaryVSwitchId;
            return this;
        }

        /**
         * <p>The ID of the secondary zone.
         * The value of this parameter cannot be the same as the value of the ZoneId parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing-h</p>
         */
        public Builder secondaryZoneId(String secondaryZoneId) {
            this.putQueryParameter("SecondaryZoneId", secondaryZoneId);
            this.secondaryZoneId = secondaryZoneId;
            return this;
        }

        /**
         * <p>The source instance ID of the AnalyticDB for MySQL Data Warehouse Edition cluster. If you specify this parameter, a Data Lakehouse Edition cluster is recovered from the Data Warehouse Edition cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>amv-bp1r053byu48p****</p>
         */
        public Builder sourceDbClusterId(String sourceDbClusterId) {
            this.putQueryParameter("SourceDbClusterId", sourceDbClusterId);
            this.sourceDbClusterId = sourceDbClusterId;
            return this;
        }

        /**
         * <p>The reserved storage resources. Valid values: 0 ACU to 2064 ACU. Step: 24. 1 ACU is approximately equal to 1 core and 4 GB of memory. Specify the unit when you set this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>24ACU</p>
         */
        public Builder storageResource(String storageResource) {
            this.putQueryParameter("StorageResource", storageResource);
            this.storageResource = storageResource;
            return this;
        }

        /**
         * <p>The tags.</p>
         */
        public Builder tag(java.util.List<Tag> tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        /**
         * <p>The subscription duration of the subscription cluster. Valid values:</p>
         * <ul>
         * <li>If <strong>Period</strong> is set to Year, valid values are 1 to 3.</li>
         * <li>If <strong>Period</strong> is set to Month, valid values are 1 to 9.
         * This parameter is required when PayType is set to <strong>Prepaid</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder usedTime(String usedTime) {
            this.putQueryParameter("UsedTime", usedTime);
            this.usedTime = usedTime;
            return this;
        }

        /**
         * <p>The ID of the virtual private cloud (VPC).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1at5ze0t5u3xtqn****</p>
         */
        public Builder VPCId(String VPCId) {
            this.putQueryParameter("VPCId", VPCId);
            this.VPCId = VPCId;
            return this;
        }

        /**
         * <p>The ID of the vSwitch.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1aadw9k19x6cis9****</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.putQueryParameter("VSwitchId", vSwitchId);
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * <p>The zone ID. You can call the <a href="https://help.aliyun.com/document_detail/454314.html">DescribeRegions</a> operation to query the zone ID of a specified Data Lakehouse Edition cluster.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        public Builder zoneId(String zoneId) {
            this.putQueryParameter("ZoneId", zoneId);
            this.zoneId = zoneId;
            return this;
        }

        @Override
        public CreateDBClusterRequest build() {
            return new CreateDBClusterRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateDBClusterRequest} extends {@link TeaModel}
     *
     * <p>CreateDBClusterRequest</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tag create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key. You can use tags to filter the cluster list. You can specify up to 20 tag key-value pairs. The number N in each tag pair must be unique and must be a consecutive integer starting from 1. The value of Tag.N.Key corresponds to Tag.N.Value.
             * The tag key can be up to 64 characters in length and cannot start with <code>aliyun</code>, <code>acs:</code>, <code>http://</code>, or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>testkey1</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value. You can use tags to filter the cluster list. You can specify up to 20 tag key-value pairs. The number N in each tag pair must be unique and must be a consecutive integer starting from 1. The value of Tag.N.Key corresponds to Tag.N.Value.
             * The tag value can be up to 64 characters in length and cannot start with <code>aliyun</code>, <code>acs:</code>, <code>http://</code>, or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>test1</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tag build() {
                return new Tag(this);
            } 

        } 

    }
}
