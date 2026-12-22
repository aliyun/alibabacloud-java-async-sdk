// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link BatchGetDataSourceTablesRequest} extends {@link RequestModel}
 *
 * <p>BatchGetDataSourceTablesRequest</p>
 */
public class BatchGetDataSourceTablesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataSourceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long dataSourceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Tables")
    private java.util.List<Tables> tables;

    private BatchGetDataSourceTablesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dataSourceId = builder.dataSourceId;
        this.projectId = builder.projectId;
        this.resourceGroupId = builder.resourceGroupId;
        this.tables = builder.tables;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchGetDataSourceTablesRequest create() {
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
     * @return dataSourceId
     */
    public Long getDataSourceId() {
        return this.dataSourceId;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return tables
     */
    public java.util.List<Tables> getTables() {
        return this.tables;
    }

    public static final class Builder extends Request.Builder<BatchGetDataSourceTablesRequest, Builder> {
        private String regionId; 
        private Long dataSourceId; 
        private Long projectId; 
        private String resourceGroupId; 
        private java.util.List<Tables> tables; 

        private Builder() {
            super();
        } 

        private Builder(BatchGetDataSourceTablesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dataSourceId = request.dataSourceId;
            this.projectId = request.projectId;
            this.resourceGroupId = request.resourceGroupId;
            this.tables = request.tables;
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
         * <p>The ID of the data source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>144544</p>
         */
        public Builder dataSourceId(Long dataSourceId) {
            this.putBodyParameter("DataSourceId", dataSourceId);
            this.dataSourceId = dataSourceId;
            return this;
        }

        /**
         * <p>The ID of the DataWorks workspace. You can click the wrench icon in the upper-right corner of the page to go to the workspace management page and view the ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder projectId(Long projectId) {
            this.putBodyParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>The unique identifier of the resource group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Serverless_res_group_123456789012345_9876543210****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putBodyParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The table query conditions. Some data source types such as MySQL, Hologres, and MaxCompute support batch queries, with a maximum of 100 tables per batch. Some data source types support only single-table queries.</p>
         */
        public Builder tables(java.util.List<Tables> tables) {
            String tablesShrink = shrink(tables, "Tables", "json");
            this.putBodyParameter("Tables", tablesShrink);
            this.tables = tables;
            return this;
        }

        @Override
        public BatchGetDataSourceTablesRequest build() {
            return new BatchGetDataSourceTablesRequest(this);
        } 

    } 

    /**
     * 
     * {@link BatchGetDataSourceTablesRequest} extends {@link TeaModel}
     *
     * <p>BatchGetDataSourceTablesRequest</p>
     */
    public static class Tables extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Database")
        private String database;

        @com.aliyun.core.annotation.NameInMap("Schema")
        private String schema;

        @com.aliyun.core.annotation.NameInMap("Table")
        private String table;

        private Tables(Builder builder) {
            this.database = builder.database;
            this.schema = builder.schema;
            this.table = builder.table;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tables create() {
            return builder().build();
        }

        /**
         * @return database
         */
        public String getDatabase() {
            return this.database;
        }

        /**
         * @return schema
         */
        public String getSchema() {
            return this.schema;
        }

        /**
         * @return table
         */
        public String getTable() {
            return this.table;
        }

        public static final class Builder {
            private String database; 
            private String schema; 
            private String table; 

            private Builder() {
            } 

            private Builder(Tables model) {
                this.database = model.database;
                this.schema = model.schema;
                this.table = model.table;
            } 

            /**
             * <p>The name of the database. Exact match.</p>
             * 
             * <strong>example:</strong>
             * <p>test_db_1</p>
             */
            public Builder database(String database) {
                this.database = database;
                return this;
            }

            /**
             * <p>The name of the schema. Exact match.</p>
             * 
             * <strong>example:</strong>
             * <p>test_schema_1</p>
             */
            public Builder schema(String schema) {
                this.schema = schema;
                return this;
            }

            /**
             * <p>The name of the table. Exact match.</p>
             * 
             * <strong>example:</strong>
             * <p>test_table_1</p>
             */
            public Builder table(String table) {
                this.table = table;
                return this;
            }

            public Tables build() {
                return new Tables(this);
            } 

        } 

    }
}
