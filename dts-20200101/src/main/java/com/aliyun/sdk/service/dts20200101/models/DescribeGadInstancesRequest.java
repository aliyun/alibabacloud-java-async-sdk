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
 * {@link DescribeGadInstancesRequest} extends {@link RequestModel}
 *
 * <p>DescribeGadInstancesRequest</p>
 */
public class DescribeGadInstancesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DbEngineTypes")
    private String dbEngineTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceName")
    private String instanceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MasterDbInstanceId")
    private String masterDbInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private String ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SlaveDbInstanceId")
    private String slaveDbInstanceId;

    private DescribeGadInstancesRequest(Builder builder) {
        super(builder);
        this.dbEngineTypes = builder.dbEngineTypes;
        this.instanceName = builder.instanceName;
        this.masterDbInstanceId = builder.masterDbInstanceId;
        this.ownerId = builder.ownerId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.slaveDbInstanceId = builder.slaveDbInstanceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGadInstancesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dbEngineTypes
     */
    public String getDbEngineTypes() {
        return this.dbEngineTypes;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return masterDbInstanceId
     */
    public String getMasterDbInstanceId() {
        return this.masterDbInstanceId;
    }

    /**
     * @return ownerId
     */
    public String getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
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
     * @return slaveDbInstanceId
     */
    public String getSlaveDbInstanceId() {
        return this.slaveDbInstanceId;
    }

    public static final class Builder extends Request.Builder<DescribeGadInstancesRequest, Builder> {
        private String dbEngineTypes; 
        private String instanceName; 
        private String masterDbInstanceId; 
        private String ownerId; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String regionId; 
        private String resourceGroupId; 
        private String slaveDbInstanceId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeGadInstancesRequest request) {
            super(request);
            this.dbEngineTypes = request.dbEngineTypes;
            this.instanceName = request.instanceName;
            this.masterDbInstanceId = request.masterDbInstanceId;
            this.ownerId = request.ownerId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
            this.slaveDbInstanceId = request.slaveDbInstanceId;
        } 

        /**
         * <p>The database engine types. Separate multiple types with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL,PostgreSQL,SQLServer</p>
         */
        public Builder dbEngineTypes(String dbEngineTypes) {
            this.putQueryParameter("DbEngineTypes", dbEngineTypes);
            this.dbEngineTypes = dbEngineTypes;
            return this;
        }

        /**
         * <p>The name of the active geo-redundancy instance group.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder instanceName(String instanceName) {
            this.putQueryParameter("InstanceName", instanceName);
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>The ID of the primary database instance. This parameter is used to filter global active instances by the primary instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-example1234567890</p>
         */
        public Builder masterDbInstanceId(String masterDbInstanceId) {
            this.putQueryParameter("MasterDbInstanceId", masterDbInstanceId);
            this.masterDbInstanceId = masterDbInstanceId;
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
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: <strong>1</strong> to <strong>100</strong>. Default value: <strong>20</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The region ID. Specify this parameter to indicate the region where the instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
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
         * <p>rg-acfmzawhxxc****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The ID of the secondary database instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-a1b2c3d4e5f6g7h8i</p>
         */
        public Builder slaveDbInstanceId(String slaveDbInstanceId) {
            this.putQueryParameter("SlaveDbInstanceId", slaveDbInstanceId);
            this.slaveDbInstanceId = slaveDbInstanceId;
            return this;
        }

        @Override
        public DescribeGadInstancesRequest build() {
            return new DescribeGadInstancesRequest(this);
        } 

    } 

}
