// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link MetaCategoryTableEntity} extends {@link TeaModel}
 *
 * <p>MetaCategoryTableEntity</p>
 */
public class MetaCategoryTableEntity extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CatalogName")
    private String catalogName;

    @com.aliyun.core.annotation.NameInMap("CategoryId")
    private Long categoryId;

    @com.aliyun.core.annotation.NameInMap("DatabaseSearchName")
    private String databaseSearchName;

    @com.aliyun.core.annotation.NameInMap("DbId")
    private Integer dbId;

    @com.aliyun.core.annotation.NameInMap("DbType")
    private String dbType;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private Integer instanceId;

    @com.aliyun.core.annotation.NameInMap("SchemaName")
    private String schemaName;

    @com.aliyun.core.annotation.NameInMap("TableName")
    private String tableName;

    @com.aliyun.core.annotation.NameInMap("TableSchemaName")
    private String tableSchemaName;

    private MetaCategoryTableEntity(Builder builder) {
        this.catalogName = builder.catalogName;
        this.categoryId = builder.categoryId;
        this.databaseSearchName = builder.databaseSearchName;
        this.dbId = builder.dbId;
        this.dbType = builder.dbType;
        this.description = builder.description;
        this.instanceId = builder.instanceId;
        this.schemaName = builder.schemaName;
        this.tableName = builder.tableName;
        this.tableSchemaName = builder.tableSchemaName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MetaCategoryTableEntity create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return catalogName
     */
    public String getCatalogName() {
        return this.catalogName;
    }

    /**
     * @return categoryId
     */
    public Long getCategoryId() {
        return this.categoryId;
    }

    /**
     * @return databaseSearchName
     */
    public String getDatabaseSearchName() {
        return this.databaseSearchName;
    }

    /**
     * @return dbId
     */
    public Integer getDbId() {
        return this.dbId;
    }

    /**
     * @return dbType
     */
    public String getDbType() {
        return this.dbType;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return instanceId
     */
    public Integer getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return schemaName
     */
    public String getSchemaName() {
        return this.schemaName;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * @return tableSchemaName
     */
    public String getTableSchemaName() {
        return this.tableSchemaName;
    }

    public static final class Builder {
        private String catalogName; 
        private Long categoryId; 
        private String databaseSearchName; 
        private Integer dbId; 
        private String dbType; 
        private String description; 
        private Integer instanceId; 
        private String schemaName; 
        private String tableName; 
        private String tableSchemaName; 

        private Builder() {
        } 

        private Builder(MetaCategoryTableEntity model) {
            this.catalogName = model.catalogName;
            this.categoryId = model.categoryId;
            this.databaseSearchName = model.databaseSearchName;
            this.dbId = model.dbId;
            this.dbType = model.dbType;
            this.description = model.description;
            this.instanceId = model.instanceId;
            this.schemaName = model.schemaName;
            this.tableName = model.tableName;
            this.tableSchemaName = model.tableSchemaName;
        } 

        /**
         * <p>The catalog name. For PostgreSQL databases, this parameter represents the database name.</p>
         * 
         * <strong>example:</strong>
         * <p>hive</p>
         */
        public Builder catalogName(String catalogName) {
            this.catalogName = catalogName;
            return this;
        }

        /**
         * <p>The category ID.</p>
         * 
         * <strong>example:</strong>
         * <p>30000254257</p>
         */
        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        /**
         * <p>The database search name.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:xxx@yyy.zzz">xxx@yyy.zzz</a></p>
         */
        public Builder databaseSearchName(String databaseSearchName) {
            this.databaseSearchName = databaseSearchName;
            return this;
        }

        /**
         * <p>The database ID. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the ID of a physical database, or call the <a href="https://help.aliyun.com/document_detail/141874.html">ListLogicDatabases</a> operation to obtain the ID of a logical database.</p>
         * <blockquote>
         * <p>The value of DatabaseId is the same as the value of DbId.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>123***</p>
         */
        public Builder dbId(Integer dbId) {
            this.dbId = dbId;
            return this;
        }

        /**
         * <p>The database type. Valid values include but are not limited to:</p>
         * <ul>
         * <li><strong>MySQL</strong></li>
         * <li><strong>SQLServer</strong></li>
         * <li><strong>PostgreSQL</strong></li>
         * <li><strong>Oracle</strong></li>
         * <li><strong>DRDS</strong></li>
         * <li><strong>OceanBase</strong></li>
         * <li><strong>Mongo</strong></li>
         * <li><strong>Redis</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        public Builder dbType(String dbType) {
            this.dbType = dbType;
            return this;
        }

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>ga_platform_alb</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The instance ID. You can call the <a href="https://help.aliyun.com/document_detail/141936.html">ListInstances</a> or <a href="https://help.aliyun.com/document_detail/141567.html">GetInstance</a> operation to obtain the value of this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>174****</p>
         */
        public Builder instanceId(Integer instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The database name. For PostgreSQL databases, this parameter represents the schema name. You can call the <a href="https://help.aliyun.com/document_detail/141876.html">SearchDatabase</a> operation to obtain the value of this parameter.</p>
         * <blockquote>
         * <p>You can also call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the SchemaName value of a physical database, or call the <a href="https://help.aliyun.com/document_detail/141874.html">ListLogicDatabases</a> operation to obtain the SchemaName value of a logical database.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>test_schema</p>
         */
        public Builder schemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }

        /**
         * <p>The table name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_table</p>
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
            return this;
        }

        /**
         * <p>The table schema name. This parameter applies only to SQL Server, where it represents the schema name.</p>
         * 
         * <strong>example:</strong>
         * <p>dbo</p>
         */
        public Builder tableSchemaName(String tableSchemaName) {
            this.tableSchemaName = tableSchemaName;
            return this;
        }

        public MetaCategoryTableEntity build() {
            return new MetaCategoryTableEntity(this);
        } 

    } 

}
