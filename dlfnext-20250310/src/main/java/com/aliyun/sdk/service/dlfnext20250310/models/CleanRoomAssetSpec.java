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
         * <p>资产在 Clean Room 内的别名，在同一参与方内唯一，匹配 [a-z][a-z0-9_]{0,63}。</p>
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
         * <p>显式指定是否授权源表全部列（true 表示全部列且 columns 必须为空；false 表示仅授权 columns 指定的列）。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder allColumns(Boolean allColumns) {
            this.allColumns = allColumns;
            return this;
        }

        /**
         * <p>要注册的资产对象类型，当前仅支持 TABLE。</p>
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
         * <p>源表所在的 DLF Paimon catalog ID，必须属于调用方账号且处于 RUNNING 状态的非共享 Paimon catalog。</p>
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
         * <p>授权给 Clean Room 可见的列名子集。传入 allColumns=true 时必须省略或为空；传入 allColumns=false 时必须非空；省略 allColumns 且省略 columns 时默认授权全部列。</p>
         */
        public Builder columns(java.util.List<String> columns) {
            this.columns = columns;
            return this;
        }

        /**
         * <p>资产的数据等级，当前仅支持 L1。</p>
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
         * <p>源表所在的数据库名称。</p>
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
         * <p>源托管 Paimon 表名称（不支持外表、分支表、SSE-KMS 加密表及含 BLOB 列的表；调用方须具备该表的 SELECT 权限）。</p>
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
