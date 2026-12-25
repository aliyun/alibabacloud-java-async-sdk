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
 * {@link TableKnowledgeVO} extends {@link TeaModel}
 *
 * <p>TableKnowledgeVO</p>
 */
public class TableKnowledgeVO extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AssetCreatedGmt")
    private String assetCreatedGmt;

    @com.aliyun.core.annotation.NameInMap("AssetDescription")
    private String assetDescription;

    @com.aliyun.core.annotation.NameInMap("AssetModifiedGmt")
    private String assetModifiedGmt;

    @com.aliyun.core.annotation.NameInMap("DbId")
    private Integer dbId;

    @com.aliyun.core.annotation.NameInMap("DbName")
    private String dbName;

    @com.aliyun.core.annotation.NameInMap("DbType")
    private String dbType;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("EnvType")
    private String envType;

    @com.aliyun.core.annotation.NameInMap("HotLevel")
    private Integer hotLevel;

    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private Integer instanceId;

    @com.aliyun.core.annotation.NameInMap("InstanceName")
    private String instanceName;

    @com.aliyun.core.annotation.NameInMap("Level")
    private Integer level;

    @com.aliyun.core.annotation.NameInMap("LevelType")
    private String levelType;

    @com.aliyun.core.annotation.NameInMap("Logic")
    private Boolean logic;

    @com.aliyun.core.annotation.NameInMap("NumRows")
    private Long numRows;

    @com.aliyun.core.annotation.NameInMap("SchemaName")
    private String schemaName;

    @com.aliyun.core.annotation.NameInMap("Size")
    private Long size;

    @com.aliyun.core.annotation.NameInMap("Summary")
    private String summary;

    @com.aliyun.core.annotation.NameInMap("TableId")
    private Long tableId;

    @com.aliyun.core.annotation.NameInMap("TableName")
    private String tableName;

    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    private TableKnowledgeVO(Builder builder) {
        this.assetCreatedGmt = builder.assetCreatedGmt;
        this.assetDescription = builder.assetDescription;
        this.assetModifiedGmt = builder.assetModifiedGmt;
        this.dbId = builder.dbId;
        this.dbName = builder.dbName;
        this.dbType = builder.dbType;
        this.description = builder.description;
        this.envType = builder.envType;
        this.hotLevel = builder.hotLevel;
        this.instanceId = builder.instanceId;
        this.instanceName = builder.instanceName;
        this.level = builder.level;
        this.levelType = builder.levelType;
        this.logic = builder.logic;
        this.numRows = builder.numRows;
        this.schemaName = builder.schemaName;
        this.size = builder.size;
        this.summary = builder.summary;
        this.tableId = builder.tableId;
        this.tableName = builder.tableName;
        this.title = builder.title;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TableKnowledgeVO create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assetCreatedGmt
     */
    public String getAssetCreatedGmt() {
        return this.assetCreatedGmt;
    }

    /**
     * @return assetDescription
     */
    public String getAssetDescription() {
        return this.assetDescription;
    }

    /**
     * @return assetModifiedGmt
     */
    public String getAssetModifiedGmt() {
        return this.assetModifiedGmt;
    }

    /**
     * @return dbId
     */
    public Integer getDbId() {
        return this.dbId;
    }

    /**
     * @return dbName
     */
    public String getDbName() {
        return this.dbName;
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
     * @return envType
     */
    public String getEnvType() {
        return this.envType;
    }

    /**
     * @return hotLevel
     */
    public Integer getHotLevel() {
        return this.hotLevel;
    }

    /**
     * @return instanceId
     */
    public Integer getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return level
     */
    public Integer getLevel() {
        return this.level;
    }

    /**
     * @return levelType
     */
    public String getLevelType() {
        return this.levelType;
    }

    /**
     * @return logic
     */
    public Boolean getLogic() {
        return this.logic;
    }

    /**
     * @return numRows
     */
    public Long getNumRows() {
        return this.numRows;
    }

    /**
     * @return schemaName
     */
    public String getSchemaName() {
        return this.schemaName;
    }

    /**
     * @return size
     */
    public Long getSize() {
        return this.size;
    }

    /**
     * @return summary
     */
    public String getSummary() {
        return this.summary;
    }

    /**
     * @return tableId
     */
    public Long getTableId() {
        return this.tableId;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    public static final class Builder {
        private String assetCreatedGmt; 
        private String assetDescription; 
        private String assetModifiedGmt; 
        private Integer dbId; 
        private String dbName; 
        private String dbType; 
        private String description; 
        private String envType; 
        private Integer hotLevel; 
        private Integer instanceId; 
        private String instanceName; 
        private Integer level; 
        private String levelType; 
        private Boolean logic; 
        private Long numRows; 
        private String schemaName; 
        private Long size; 
        private String summary; 
        private Long tableId; 
        private String tableName; 
        private String title; 

        private Builder() {
        } 

        private Builder(TableKnowledgeVO model) {
            this.assetCreatedGmt = model.assetCreatedGmt;
            this.assetDescription = model.assetDescription;
            this.assetModifiedGmt = model.assetModifiedGmt;
            this.dbId = model.dbId;
            this.dbName = model.dbName;
            this.dbType = model.dbType;
            this.description = model.description;
            this.envType = model.envType;
            this.hotLevel = model.hotLevel;
            this.instanceId = model.instanceId;
            this.instanceName = model.instanceName;
            this.level = model.level;
            this.levelType = model.levelType;
            this.logic = model.logic;
            this.numRows = model.numRows;
            this.schemaName = model.schemaName;
            this.size = model.size;
            this.summary = model.summary;
            this.tableId = model.tableId;
            this.tableName = model.tableName;
            this.title = model.title;
        } 

        /**
         * <p>The creation time of the business knowledge. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-22 10:00:00</p>
         */
        public Builder assetCreatedGmt(String assetCreatedGmt) {
            this.assetCreatedGmt = assetCreatedGmt;
            return this;
        }

        /**
         * <p>The business knowledge content of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>Stores orders and their associated business information</p>
         */
        public Builder assetDescription(String assetDescription) {
            this.assetDescription = assetDescription;
            return this;
        }

        /**
         * <p>The last modification time of the business knowledge. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-22 10:30:00</p>
         */
        public Builder assetModifiedGmt(String assetModifiedGmt) {
            this.assetModifiedGmt = assetModifiedGmt;
            return this;
        }

        /**
         * <p>The database ID in DMS.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        public Builder dbId(Integer dbId) {
            this.dbId = dbId;
            return this;
        }

        /**
         * <p>The database name.</p>
         * 
         * <strong>example:</strong>
         * <p>business_db</p>
         */
        public Builder dbName(String dbName) {
            this.dbName = dbName;
            return this;
        }

        /**
         * <p>The database type. For example, mysql indicates MySQL.</p>
         * 
         * <strong>example:</strong>
         * <p>mysql</p>
         */
        public Builder dbType(String dbType) {
            this.dbType = dbType;
            return this;
        }

        /**
         * <p>The table comment in the CREATE TABLE statement.</p>
         * 
         * <strong>example:</strong>
         * <p>Order table</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The environment type of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>product</p>
         */
        public Builder envType(String envType) {
            this.envType = envType;
            return this;
        }

        /**
         * <p>The knowledge popularity level. A value of 0 indicates that no popularity score is available. Values from 1 to 5 indicate popularity levels from low to high.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder hotLevel(Integer hotLevel) {
            this.hotLevel = hotLevel;
            return this;
        }

        /**
         * <p>The instance ID in DMS.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder instanceId(Integer instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>Business database instance</p>
         */
        public Builder instanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>The knowledge level. This parameter is used to distinguish the generation, confirmation, and lock statuses of the knowledge. A value greater than 3 indicates the locked status.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder level(Integer level) {
            this.level = level;
            return this;
        }

        /**
         * <p>The knowledge status. Valid values:</p>
         * <ul>
         * <li>to_completed: To be supplemented.</li>
         * <li>to_verify: To be verified.</li>
         * <li>verified: Verified.</li>
         * <li>verify_failed: Verification failed.</li>
         * <li>is_delete: Deleted.</li>
         * <li>unlocked: Unlocked.</li>
         * <li>locked: Locked.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>locked</p>
         */
        public Builder levelType(String levelType) {
            this.levelType = levelType;
            return this;
        }

        /**
         * <p>Specifies whether the table is a logical table. Valid values:</p>
         * <ul>
         * <li>true: The table is a logical table.</li>
         * <li>false: The table is a physical table.</li>
         * </ul>
         */
        public Builder logic(Boolean logic) {
            this.logic = logic;
            return this;
        }

        /**
         * <p>The number of rows in the table.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder numRows(Long numRows) {
            this.numRows = numRows;
            return this;
        }

        /**
         * <p>The schema name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>business_db</p>
         */
        public Builder schemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }

        /**
         * <p>The storage capacity of the table. Unit: MB.</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        public Builder size(Long size) {
            this.size = size;
            return this;
        }

        /**
         * <p>The summary of the business knowledge for the table.</p>
         * 
         * <strong>example:</strong>
         * <p>Order business data</p>
         */
        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        /**
         * <p>The table ID in DMS.</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        public Builder tableId(Long tableId) {
            this.tableId = tableId;
            return this;
        }

        /**
         * <p>The table name.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
            return this;
        }

        /**
         * <p>The business title of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>Order information</p>
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public TableKnowledgeVO build() {
            return new TableKnowledgeVO(this);
        } 

    } 

}
