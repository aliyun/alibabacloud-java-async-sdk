// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link RefreshTableMetadataRequest} extends {@link RequestModel}
 *
 * <p>RefreshTableMetadataRequest</p>
 */
public class RefreshTableMetadataRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RefreshCommand")
    @com.aliyun.core.annotation.Validation(required = true)
    private RefreshCommand refreshCommand;

    private RefreshTableMetadataRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.refreshCommand = builder.refreshCommand;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RefreshTableMetadataRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    /**
     * @return refreshCommand
     */
    public RefreshCommand getRefreshCommand() {
        return this.refreshCommand;
    }

    public static final class Builder extends Request.Builder<RefreshTableMetadataRequest, Builder> {
        private String regionId; 
        private Long opTenantId; 
        private String opUserId; 
        private RefreshCommand refreshCommand; 

        private Builder() {
            super();
        } 

        private Builder(RefreshTableMetadataRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.refreshCommand = request.refreshCommand;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The ID of the operator user.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        /**
         * <p>Refreshes a single table at a time, which can be used for source tables that are not yet recorded. Specify only one of ProjectName, CatalogName, or BizUnitName based on the table type. If the source table has been deleted, residual records in the asset inventory may be cleared and a response indicating that the table does not exist may be returned.</p>
         * <p>This parameter is required.</p>
         */
        public Builder refreshCommand(RefreshCommand refreshCommand) {
            String refreshCommandShrink = shrink(refreshCommand, "RefreshCommand", "json");
            this.putBodyParameter("RefreshCommand", refreshCommandShrink);
            this.refreshCommand = refreshCommand;
            return this;
        }

        @Override
        public RefreshTableMetadataRequest build() {
            return new RefreshTableMetadataRequest(this);
        } 

    } 

    /**
     * 
     * {@link RefreshTableMetadataRequest} extends {@link TeaModel}
     *
     * <p>RefreshTableMetadataRequest</p>
     */
    public static class RefreshCommand extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizUnitName")
        private String bizUnitName;

        @com.aliyun.core.annotation.NameInMap("CatalogName")
        private String catalogName;

        @com.aliyun.core.annotation.NameInMap("ProjectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("TableName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String tableName;

        @com.aliyun.core.annotation.NameInMap("TableType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String tableType;

        private RefreshCommand(Builder builder) {
            this.bizUnitName = builder.bizUnitName;
            this.catalogName = builder.catalogName;
            this.projectName = builder.projectName;
            this.tableName = builder.tableName;
            this.tableType = builder.tableType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RefreshCommand create() {
            return builder().build();
        }

        /**
         * @return bizUnitName
         */
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        /**
         * @return catalogName
         */
        public String getCatalogName() {
            return this.catalogName;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        /**
         * @return tableType
         */
        public String getTableType() {
            return this.tableType;
        }

        public static final class Builder {
            private String bizUnitName; 
            private String catalogName; 
            private String projectName; 
            private String tableName; 
            private String tableType; 

            private Builder() {
            } 

            private Builder(RefreshCommand model) {
                this.bizUnitName = model.bizUnitName;
                this.catalogName = model.catalogName;
                this.projectName = model.projectName;
                this.tableName = model.tableName;
                this.tableType = model.tableType;
            } 

            /**
             * <p>Required only for the three types of logical tables. Specify the business unit name.</p>
             * 
             * <strong>example:</strong>
             * <p>sales</p>
             */
            public Builder bizUnitName(String bizUnitName) {
                this.bizUnitName = bizUnitName;
                return this;
            }

            /**
             * <p>Required only for CATALOG_TABLE. Specify the catalog name.</p>
             * 
             * <strong>example:</strong>
             * <p>demo_catalog</p>
             */
            public Builder catalogName(String catalogName) {
                this.catalogName = catalogName;
                return this;
            }

            /**
             * <p>Required only for PHYSICAL_TABLE. Specify the project name.</p>
             * 
             * <strong>example:</strong>
             * <p>demo_dev</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The table name. For Catalog tables, specify the value in the schema.table format.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>orders</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * <p>The table type is case-sensitive. Use PHYSICAL_TABLE for physical tables and views in regular projects, and CATALOG_TABLE for OneCatalog tables. If logical table synchronization is supported, you can select DIM_NORMAL, FACT_PROCESS, or SUM_BIZ_UNIT.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>PHYSICAL_TABLE</p>
             */
            public Builder tableType(String tableType) {
                this.tableType = tableType;
                return this;
            }

            public RefreshCommand build() {
                return new RefreshCommand(this);
            } 

        } 

    }
}
