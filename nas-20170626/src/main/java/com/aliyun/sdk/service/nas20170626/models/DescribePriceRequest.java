// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nas20170626.models;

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
 * {@link DescribePriceRequest} extends {@link RequestModel}
 *
 * <p>DescribePriceRequest</p>
 */
public class DescribePriceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Capacity")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long capacity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableLifecycleRules")
    private Boolean enableLifecycleRules;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableRecycleBin")
    private Boolean enableRecycleBin;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EncryptType")
    private Integer encryptType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileSystemType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fileSystemType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HpnZone")
    private String hpnZone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProtocolType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String protocolType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReadCacheCapacity")
    private Long readCacheCapacity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StorageType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String storageType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    private DescribePriceRequest(Builder builder) {
        super(builder);
        this.capacity = builder.capacity;
        this.dryRun = builder.dryRun;
        this.enableLifecycleRules = builder.enableLifecycleRules;
        this.enableRecycleBin = builder.enableRecycleBin;
        this.encryptType = builder.encryptType;
        this.fileSystemType = builder.fileSystemType;
        this.hpnZone = builder.hpnZone;
        this.protocolType = builder.protocolType;
        this.readCacheCapacity = builder.readCacheCapacity;
        this.regionId = builder.regionId;
        this.storageType = builder.storageType;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribePriceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return capacity
     */
    public Long getCapacity() {
        return this.capacity;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return enableLifecycleRules
     */
    public Boolean getEnableLifecycleRules() {
        return this.enableLifecycleRules;
    }

    /**
     * @return enableRecycleBin
     */
    public Boolean getEnableRecycleBin() {
        return this.enableRecycleBin;
    }

    /**
     * @return encryptType
     */
    public Integer getEncryptType() {
        return this.encryptType;
    }

    /**
     * @return fileSystemType
     */
    public String getFileSystemType() {
        return this.fileSystemType;
    }

    /**
     * @return hpnZone
     */
    public String getHpnZone() {
        return this.hpnZone;
    }

    /**
     * @return protocolType
     */
    public String getProtocolType() {
        return this.protocolType;
    }

    /**
     * @return readCacheCapacity
     */
    public Long getReadCacheCapacity() {
        return this.readCacheCapacity;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return storageType
     */
    public String getStorageType() {
        return this.storageType;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder extends Request.Builder<DescribePriceRequest, Builder> {
        private Long capacity; 
        private Boolean dryRun; 
        private Boolean enableLifecycleRules; 
        private Boolean enableRecycleBin; 
        private Integer encryptType; 
        private String fileSystemType; 
        private String hpnZone; 
        private String protocolType; 
        private Long readCacheCapacity; 
        private String regionId; 
        private String storageType; 
        private String zoneId; 

        private Builder() {
            super();
        } 

        private Builder(DescribePriceRequest request) {
            super(request);
            this.capacity = request.capacity;
            this.dryRun = request.dryRun;
            this.enableLifecycleRules = request.enableLifecycleRules;
            this.enableRecycleBin = request.enableRecycleBin;
            this.encryptType = request.encryptType;
            this.fileSystemType = request.fileSystemType;
            this.hpnZone = request.hpnZone;
            this.protocolType = request.protocolType;
            this.readCacheCapacity = request.readCacheCapacity;
            this.regionId = request.regionId;
            this.storageType = request.storageType;
            this.zoneId = request.zoneId;
        } 

        /**
         * <p>The capacity of the file system. Unit: GiB. The value must be a positive integer and meet the capacity constraints (minimum, maximum, and step size) of the corresponding StorageType.</p>
         * <p>The minimum capacity is 500 GiB for General-purpose NAS, 100 GiB for Extreme NAS, and 10240 GiB for General-purpose CPFS. For CPFS for Lingjun, the capacity tiers vary based on StorageType. You can call DescribeSpecifications to query the capacity tiers.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        public Builder capacity(Long capacity) {
            this.putQueryParameter("Capacity", capacity);
            this.capacity = capacity;
            return this;
        }

        /**
         * <p>Specifies whether to perform a trial calculation (lightweight price inquiry). Valid values:</p>
         * <ul>
         * <li>true: Trial calculation mode. Only the display price is returned as an estimated bill. Price.Order.OrderLines.ModuleInstance and Price.Rules are empty arrays. This mode is applicable to pure display scenarios such as calculators.</li>
         * <li>false (default): Order price inquiry mode. The pricing result is completely consistent with the order placement process, and the billing module details and discount rules are returned.</li>
         * </ul>
         * <p>Neither mode verifies inventory.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>Specifies whether to enable lifecycle management rules. Default value: false. This parameter is supported only for Capacity NAS.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableLifecycleRules(Boolean enableLifecycleRules) {
            this.putQueryParameter("EnableLifecycleRules", enableLifecycleRules);
            this.enableLifecycleRules = enableLifecycleRules;
            return this;
        }

        /**
         * <p>Specifies whether to enable the recycle bin feature. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableRecycleBin(Boolean enableRecycleBin) {
            this.putQueryParameter("EnableRecycleBin", enableRecycleBin);
            this.enableRecycleBin = enableRecycleBin;
            return this;
        }

        /**
         * <p>The encryption type of the file system. Valid values:</p>
         * <ul>
         * <li>0 (default): Not encrypted.</li>
         * <li>1: NAS-managed key. Supported when FileSystemType is set to standard or extreme.</li>
         * <li>2: Custom Key (KMS). Supported when FileSystemType is set to standard or extreme.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder encryptType(Integer encryptType) {
            this.putQueryParameter("EncryptType", encryptType);
            this.encryptType = encryptType;
            return this;
        }

        /**
         * <p>The file system type. Valid values:</p>
         * <ul>
         * <li>standard: General-purpose NAS.</li>
         * <li>extreme: Extreme NAS.</li>
         * <li>cpfs: General-purpose CPFS.</li>
         * <li>bmcpfs: CPFS for Lingjun.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        public Builder fileSystemType(String fileSystemType) {
            this.putQueryParameter("FileSystemType", fileSystemType);
            this.fileSystemType = fileSystemType;
            return this;
        }

        /**
         * <p>The cluster ID (high-performance network zone). This parameter is required when FileSystemType is set to bmcpfs. You can call DescribeSpecifications to query the available values.</p>
         * 
         * <strong>example:</strong>
         * <p>B1</p>
         */
        public Builder hpnZone(String hpnZone) {
            this.putQueryParameter("HpnZone", hpnZone);
            this.hpnZone = hpnZone;
            return this;
        }

        /**
         * <p>The file transfer protocol type.</p>
         * <ul>
         * <li>If FileSystemType is set to standard, valid values are NFS and SMB.</li>
         * <li>If FileSystemType is set to extreme, the valid value is NFS.</li>
         * <li>If FileSystemType is set to cpfs or bmcpfs, the valid value is cpfs.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>NFS</p>
         */
        public Builder protocolType(String protocolType) {
            this.putQueryParameter("ProtocolType", protocolType);
            this.protocolType = protocolType;
            return this;
        }

        /**
         * <p>The read cache capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>10240</p>
         */
        public Builder readCacheCapacity(Long readCacheCapacity) {
            this.putQueryParameter("ReadCacheCapacity", readCacheCapacity);
            this.readCacheCapacity = readCacheCapacity;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>You can call DescribeRegions to query the most recent region list.</p>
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
         * <p>The storage type. The valid values vary based on the file system type:</p>
         * <ul>
         * <li>If FileSystemType is set to standard, valid values are Performance, Capacity, Premium, and AgenticFS.</li>
         * <li>If FileSystemType is set to extreme, valid values are Standard and Advanced.</li>
         * <li>If FileSystemType is set to cpfs, valid values are Standard, Advanced, Economic, and different baseline specifications.</li>
         * <li>If FileSystemType is set to bmcpfs, valid values are storage specifications for CPFS for Lingjun.</li>
         * </ul>
         * <p>You can call DescribeSpecifications to query the available storage types for the current configurations.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Capacity</p>
         */
        public Builder storageType(String storageType) {
            this.putQueryParameter("StorageType", storageType);
            this.storageType = storageType;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * <p>You can call DescribeZones to query the zone list. If this parameter is not specified, the price is queried based on the RegionId dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-a</p>
         */
        public Builder zoneId(String zoneId) {
            this.putQueryParameter("ZoneId", zoneId);
            this.zoneId = zoneId;
            return this;
        }

        @Override
        public DescribePriceRequest build() {
            return new DescribePriceRequest(this);
        } 

    } 

}
