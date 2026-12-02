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
 * {@link DescribeSpecificationsRequest} extends {@link RequestModel}
 *
 * <p>DescribeSpecificationsRequest</p>
 */
public class DescribeSpecificationsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileSystemType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fileSystemType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProtocolType")
    private String protocolType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StorageType")
    private String storageType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    private DescribeSpecificationsRequest(Builder builder) {
        super(builder);
        this.fileSystemType = builder.fileSystemType;
        this.protocolType = builder.protocolType;
        this.regionId = builder.regionId;
        this.storageType = builder.storageType;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSpecificationsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileSystemType
     */
    public String getFileSystemType() {
        return this.fileSystemType;
    }

    /**
     * @return protocolType
     */
    public String getProtocolType() {
        return this.protocolType;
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

    public static final class Builder extends Request.Builder<DescribeSpecificationsRequest, Builder> {
        private String fileSystemType; 
        private String protocolType; 
        private String regionId; 
        private String storageType; 
        private String zoneId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSpecificationsRequest request) {
            super(request);
            this.fileSystemType = request.fileSystemType;
            this.protocolType = request.protocolType;
            this.regionId = request.regionId;
            this.storageType = request.storageType;
            this.zoneId = request.zoneId;
        } 

        /**
         * <p>The file system type.</p>
         * <p>Valid values:</p>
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
         * <p>The protocol type. If you do not specify this parameter, all optional protocol types under the current FileSystemType and ZoneId are returned.</p>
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
         * <p>The region ID. You can call the DescribeRegions operation to query the region list.</p>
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
         * <p>The storage type. If you do not specify this parameter, all optional storage types under the current FileSystemType and ZoneId are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>bm_advance_400</p>
         */
        public Builder storageType(String storageType) {
            this.putQueryParameter("StorageType", storageType);
            this.storageType = storageType;
            return this;
        }

        /**
         * <p>The zone ID. You can call the DescribeZones operation to query the zone list. If you do not specify this parameter, the resource information of all zones in the current RegionId and FileSystemType is returned.</p>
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
        public DescribeSpecificationsRequest build() {
            return new DescribeSpecificationsRequest(this);
        } 

    } 

}
