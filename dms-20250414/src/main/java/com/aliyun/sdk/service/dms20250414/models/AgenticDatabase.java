// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms20250414.models;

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
 * {@link AgenticDatabase} extends {@link TeaModel}
 *
 * <p>AgenticDatabase</p>
 */
public class AgenticDatabase extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CatalogName")
    private String catalogName;

    @com.aliyun.core.annotation.NameInMap("CatalogType")
    private String catalogType;

    @com.aliyun.core.annotation.NameInMap("CatalogUuid")
    private String catalogUuid;

    @com.aliyun.core.annotation.NameInMap("DatabaseBizAttrs")
    private java.util.Map<String, ?> databaseBizAttrs;

    @com.aliyun.core.annotation.NameInMap("DatabaseUuid")
    private String databaseUuid;

    @com.aliyun.core.annotation.NameInMap("DbType")
    private String dbType;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("EngineMeta")
    private AgenticDatabaseEngineMeta engineMeta;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("Properties")
    private java.util.Map<String, ?> properties;

    @com.aliyun.core.annotation.NameInMap("QualifiedName")
    private String qualifiedName;

    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("SearchName")
    private String searchName;

    @com.aliyun.core.annotation.NameInMap("State")
    private Integer state;

    @com.aliyun.core.annotation.NameInMap("StorageLocation")
    private String storageLocation;

    private AgenticDatabase(Builder builder) {
        this.catalogName = builder.catalogName;
        this.catalogType = builder.catalogType;
        this.catalogUuid = builder.catalogUuid;
        this.databaseBizAttrs = builder.databaseBizAttrs;
        this.databaseUuid = builder.databaseUuid;
        this.dbType = builder.dbType;
        this.description = builder.description;
        this.engineMeta = builder.engineMeta;
        this.name = builder.name;
        this.properties = builder.properties;
        this.qualifiedName = builder.qualifiedName;
        this.regionId = builder.regionId;
        this.searchName = builder.searchName;
        this.state = builder.state;
        this.storageLocation = builder.storageLocation;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AgenticDatabase create() {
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
     * @return catalogType
     */
    public String getCatalogType() {
        return this.catalogType;
    }

    /**
     * @return catalogUuid
     */
    public String getCatalogUuid() {
        return this.catalogUuid;
    }

    /**
     * @return databaseBizAttrs
     */
    public java.util.Map<String, ?> getDatabaseBizAttrs() {
        return this.databaseBizAttrs;
    }

    /**
     * @return databaseUuid
     */
    public String getDatabaseUuid() {
        return this.databaseUuid;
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
     * @return engineMeta
     */
    public AgenticDatabaseEngineMeta getEngineMeta() {
        return this.engineMeta;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return properties
     */
    public java.util.Map<String, ?> getProperties() {
        return this.properties;
    }

    /**
     * @return qualifiedName
     */
    public String getQualifiedName() {
        return this.qualifiedName;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return searchName
     */
    public String getSearchName() {
        return this.searchName;
    }

    /**
     * @return state
     */
    public Integer getState() {
        return this.state;
    }

    /**
     * @return storageLocation
     */
    public String getStorageLocation() {
        return this.storageLocation;
    }

    public static final class Builder {
        private String catalogName; 
        private String catalogType; 
        private String catalogUuid; 
        private java.util.Map<String, ?> databaseBizAttrs; 
        private String databaseUuid; 
        private String dbType; 
        private String description; 
        private AgenticDatabaseEngineMeta engineMeta; 
        private String name; 
        private java.util.Map<String, ?> properties; 
        private String qualifiedName; 
        private String regionId; 
        private String searchName; 
        private Integer state; 
        private String storageLocation; 

        private Builder() {
        } 

        private Builder(AgenticDatabase model) {
            this.catalogName = model.catalogName;
            this.catalogType = model.catalogType;
            this.catalogUuid = model.catalogUuid;
            this.databaseBizAttrs = model.databaseBizAttrs;
            this.databaseUuid = model.databaseUuid;
            this.dbType = model.dbType;
            this.description = model.description;
            this.engineMeta = model.engineMeta;
            this.name = model.name;
            this.properties = model.properties;
            this.qualifiedName = model.qualifiedName;
            this.regionId = model.regionId;
            this.searchName = model.searchName;
            this.state = model.state;
            this.storageLocation = model.storageLocation;
        } 

        /**
         * <p>The name of the catalog to which the database belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>prod_mysql_order</p>
         */
        public Builder catalogName(String catalogName) {
            this.catalogName = catalogName;
            return this;
        }

        /**
         * <p>The type of the catalog to which the database belongs. Valid values:</p>
         * <ul>
         * <li><strong>JDBC</strong>: relational database catalog.</li>
         * <li><strong>DataLake</strong>: data lake catalog.</li>
         * <li><strong>Dataset</strong>: knowledge base catalog.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>JDBC</p>
         */
        public Builder catalogType(String catalogType) {
            this.catalogType = catalogType;
            return this;
        }

        /**
         * <p>The UUID of the catalog to which the database belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-HZ-OfjcNc2z***</p>
         */
        public Builder catalogUuid(String catalogUuid) {
            this.catalogUuid = catalogUuid;
            return this;
        }

        /**
         * <p>The business attributes of the database, returned as key-value pairs. Currently, this may include <strong>ENV_TYPE</strong>, which indicates the environment type of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ENV_TYPE&quot;:&quot;dev&quot;}</p>
         */
        public Builder databaseBizAttrs(java.util.Map<String, ?> databaseBizAttrs) {
            this.databaseBizAttrs = databaseBizAttrs;
            return this;
        }

        /**
         * <p>The unique identifier of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>md-HZ-fp9K7r***</p>
         */
        public Builder databaseUuid(String databaseUuid) {
            this.databaseUuid = databaseUuid;
            return this;
        }

        /**
         * <p>The database type inherited from the catalog to which the database belongs. The value is the uppercase name of the database type, such as MYSQL.</p>
         * 
         * <strong>example:</strong>
         * <p>MYSQL</p>
         */
        public Builder dbType(String dbType) {
            this.dbType = dbType;
            return this;
        }

        /**
         * <p>The description of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>Order database</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The metadata of the database engine. This parameter is returned only for databases under JDBC catalogs.</p>
         */
        public Builder engineMeta(AgenticDatabaseEngineMeta engineMeta) {
            this.engineMeta = engineMeta;
            return this;
        }

        /**
         * <p>The name of the database. For databases that distinguish schemas, such as PostgreSQL, this is the schema name.</p>
         * 
         * <strong>example:</strong>
         * <p>order_db</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The extended properties of the database, returned as key-value pairs. This parameter is returned only for databases under DataLake catalogs.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder properties(java.util.Map<String, ?> properties) {
            this.properties = properties;
            return this;
        }

        /**
         * <p>The fully qualified name of the database. For databases that distinguish schemas, such as PostgreSQL, the format is database name.schema name.</p>
         * 
         * <strong>example:</strong>
         * <p>order_db</p>
         */
        public Builder qualifiedName(String qualifiedName) {
            this.qualifiedName = qualifiedName;
            return this;
        }

        /**
         * <p>The region ID of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The search name of the database. SearchAgenticDatabase matches search keywords based on this name.</p>
         * 
         * <strong>example:</strong>
         * <p>order_db</p>
         */
        public Builder searchName(String searchName) {
            this.searchName = searchName;
            return this;
        }

        /**
         * <p>The status of the database. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: normal.</li>
         * <li><strong>-1</strong>: deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder state(Integer state) {
            this.state = state;
            return this;
        }

        /**
         * <p>The storage location. This parameter is returned only for databases under DataLake catalogs.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://examplebucket/datalake/order_db/</p>
         */
        public Builder storageLocation(String storageLocation) {
            this.storageLocation = storageLocation;
            return this;
        }

        public AgenticDatabase build() {
            return new AgenticDatabase(this);
        } 

    } 

}
