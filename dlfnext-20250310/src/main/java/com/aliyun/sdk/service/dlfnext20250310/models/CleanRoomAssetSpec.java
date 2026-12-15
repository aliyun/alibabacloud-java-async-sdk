// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link CleanRoomAssetSpec} extends {@link TeaModel}
 *
 * <p>CleanRoomAssetSpec</p>
 */
public class CleanRoomAssetSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alias")
    @com.aliyun.core.annotation.Validation(required = true)
    private String alias;

    @com.aliyun.core.annotation.NameInMap("allColumns")
    private Boolean allColumns;

    @com.aliyun.core.annotation.NameInMap("assetType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String assetType;

    @com.aliyun.core.annotation.NameInMap("catalogId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String catalogId;

    @com.aliyun.core.annotation.NameInMap("columns")
    private java.util.List<String> columns;

    @com.aliyun.core.annotation.NameInMap("dataLevel")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dataLevel;

    @com.aliyun.core.annotation.NameInMap("databaseName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String databaseName;

    @com.aliyun.core.annotation.NameInMap("tableName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String tableName;

    private CleanRoomAssetSpec(Builder builder) {
        this.alias = builder.alias;
        this.allColumns = builder.allColumns;
        this.assetType = builder.assetType;
        this.catalogId = builder.catalogId;
        this.columns = builder.columns;
        this.dataLevel = builder.dataLevel;
        this.databaseName = builder.databaseName;
        this.tableName = builder.tableName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomAssetSpec create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alias
     */
    public String getAlias() {
        return this.alias;
    }

    /**
     * @return allColumns
     */
    public Boolean getAllColumns() {
        return this.allColumns;
    }

    /**
     * @return assetType
     */
    public String getAssetType() {
        return this.assetType;
    }

    /**
     * @return catalogId
     */
    public String getCatalogId() {
        return this.catalogId;
    }

    /**
     * @return columns
     */
    public java.util.List<String> getColumns() {
        return this.columns;
    }

    /**
     * @return dataLevel
     */
    public String getDataLevel() {
        return this.dataLevel;
    }

    /**
     * @return databaseName
     */
    public String getDatabaseName() {
        return this.databaseName;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    public static final class Builder {
        private String alias; 
        private Boolean allColumns; 
        private String assetType; 
        private String catalogId; 
        private java.util.List<String> columns; 
        private String dataLevel; 
        private String databaseName; 
        private String tableName; 

        private Builder() {
        } 

        private Builder(CleanRoomAssetSpec model) {
            this.alias = model.alias;
            this.allColumns = model.allColumns;
            this.assetType = model.assetType;
            this.catalogId = model.catalogId;
            this.columns = model.columns;
            this.dataLevel = model.dataLevel;
            this.databaseName = model.databaseName;
            this.tableName = model.tableName;
        } 

        /**
         * <p>The alias of the asset in the Clean Room. The alias must be unique within the same participant and match the regular expression [a-z][a-z0-9_]{0,63}.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>users</p>
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * <p>Specifies whether to authorize all columns of the source table. Valid values:</p>
         * <ul>
         * <li>true: Authorizes all columns. The columns parameter must be empty.</li>
         * <li>false: Authorizes only the columns specified by the columns parameter.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder allColumns(Boolean allColumns) {
            this.allColumns = allColumns;
            return this;
        }

        /**
         * <p>The object type of the asset to register. Currently, only TABLE is supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        public Builder assetType(String assetType) {
            this.assetType = assetType;
            return this;
        }

        /**
         * <p>The ID of the DLF Paimon catalog where the source table resides. The catalog must belong to the caller&quot;s account, be in the RUNNING state, and be a non-shared Paimon catalog.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
         */
        public Builder catalogId(String catalogId) {
            this.catalogId = catalogId;
            return this;
        }

        /**
         * <p>The subset of column names authorized to be visible in the Clean Room. This parameter must be omitted or left empty when allColumns is set to true, and must not be empty when allColumns is set to false. If both allColumns and columns are omitted, all columns are authorized by default.</p>
         */
        public Builder columns(java.util.List<String> columns) {
            this.columns = columns;
            return this;
        }

        /**
         * <p>The data security level of the asset. Currently, only L1 is supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>L1</p>
         */
        public Builder dataLevel(String dataLevel) {
            this.dataLevel = dataLevel;
            return this;
        }

        /**
         * <p>The name of the database where the source table resides.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_db</p>
         */
        public Builder databaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }

        /**
         * <p>The name of the source managed Paimon table. External tables, branch tables, SSE-KMS encrypted tables, and tables containing BLOB columns are not supported. The caller must have the SELECT permission on the table.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user_profiles</p>
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
            return this;
        }

        public CleanRoomAssetSpec build() {
            return new CleanRoomAssetSpec(this);
        } 

    } 

}
