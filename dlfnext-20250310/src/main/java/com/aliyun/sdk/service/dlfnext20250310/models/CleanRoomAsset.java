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
 * {@link CleanRoomAsset} extends {@link TeaModel}
 *
 * <p>CleanRoomAsset</p>
 */
public class CleanRoomAsset extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alias")
    private String alias;

    @com.aliyun.core.annotation.NameInMap("allColumns")
    private Boolean allColumns;

    @com.aliyun.core.annotation.NameInMap("assetId")
    private String assetId;

    @com.aliyun.core.annotation.NameInMap("assetType")
    private String assetType;

    @com.aliyun.core.annotation.NameInMap("assetVersion")
    private Integer assetVersion;

    @com.aliyun.core.annotation.NameInMap("cleanRoomId")
    private String cleanRoomId;

    @com.aliyun.core.annotation.NameInMap("columns")
    private java.util.List<CleanRoomAssetColumn> columns;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("createdBy")
    private String createdBy;

    @com.aliyun.core.annotation.NameInMap("dataLevel")
    private String dataLevel;

    @com.aliyun.core.annotation.NameInMap("ownerAlias")
    private String ownerAlias;

    @com.aliyun.core.annotation.NameInMap("sourceCatalogId")
    private String sourceCatalogId;

    @com.aliyun.core.annotation.NameInMap("sourceDatabaseName")
    private String sourceDatabaseName;

    @com.aliyun.core.annotation.NameInMap("sourceTableName")
    private String sourceTableName;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private Long updatedAt;

    @com.aliyun.core.annotation.NameInMap("updatedBy")
    private String updatedBy;

    private CleanRoomAsset(Builder builder) {
        this.alias = builder.alias;
        this.allColumns = builder.allColumns;
        this.assetId = builder.assetId;
        this.assetType = builder.assetType;
        this.assetVersion = builder.assetVersion;
        this.cleanRoomId = builder.cleanRoomId;
        this.columns = builder.columns;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.dataLevel = builder.dataLevel;
        this.ownerAlias = builder.ownerAlias;
        this.sourceCatalogId = builder.sourceCatalogId;
        this.sourceDatabaseName = builder.sourceDatabaseName;
        this.sourceTableName = builder.sourceTableName;
        this.status = builder.status;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomAsset create() {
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
     * @return assetId
     */
    public String getAssetId() {
        return this.assetId;
    }

    /**
     * @return assetType
     */
    public String getAssetType() {
        return this.assetType;
    }

    /**
     * @return assetVersion
     */
    public Integer getAssetVersion() {
        return this.assetVersion;
    }

    /**
     * @return cleanRoomId
     */
    public String getCleanRoomId() {
        return this.cleanRoomId;
    }

    /**
     * @return columns
     */
    public java.util.List<CleanRoomAssetColumn> getColumns() {
        return this.columns;
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return createdBy
     */
    public String getCreatedBy() {
        return this.createdBy;
    }

    /**
     * @return dataLevel
     */
    public String getDataLevel() {
        return this.dataLevel;
    }

    /**
     * @return ownerAlias
     */
    public String getOwnerAlias() {
        return this.ownerAlias;
    }

    /**
     * @return sourceCatalogId
     */
    public String getSourceCatalogId() {
        return this.sourceCatalogId;
    }

    /**
     * @return sourceDatabaseName
     */
    public String getSourceDatabaseName() {
        return this.sourceDatabaseName;
    }

    /**
     * @return sourceTableName
     */
    public String getSourceTableName() {
        return this.sourceTableName;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return updatedAt
     */
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    /**
     * @return updatedBy
     */
    public String getUpdatedBy() {
        return this.updatedBy;
    }

    public static final class Builder {
        private String alias; 
        private Boolean allColumns; 
        private String assetId; 
        private String assetType; 
        private Integer assetVersion; 
        private String cleanRoomId; 
        private java.util.List<CleanRoomAssetColumn> columns; 
        private Long createdAt; 
        private String createdBy; 
        private String dataLevel; 
        private String ownerAlias; 
        private String sourceCatalogId; 
        private String sourceDatabaseName; 
        private String sourceTableName; 
        private String status; 
        private Long updatedAt; 
        private String updatedBy; 

        private Builder() {
        } 

        private Builder(CleanRoomAsset model) {
            this.alias = model.alias;
            this.allColumns = model.allColumns;
            this.assetId = model.assetId;
            this.assetType = model.assetType;
            this.assetVersion = model.assetVersion;
            this.cleanRoomId = model.cleanRoomId;
            this.columns = model.columns;
            this.createdAt = model.createdAt;
            this.createdBy = model.createdBy;
            this.dataLevel = model.dataLevel;
            this.ownerAlias = model.ownerAlias;
            this.sourceCatalogId = model.sourceCatalogId;
            this.sourceDatabaseName = model.sourceDatabaseName;
            this.sourceTableName = model.sourceTableName;
            this.status = model.status;
            this.updatedAt = model.updatedAt;
            this.updatedBy = model.updatedBy;
        } 

        /**
         * <p>The alias of the asset in the Clean Room. It must be unique within the same participant and match the regular expression [a-z][a-z0-9_]{0,63}.</p>
         * 
         * <strong>example:</strong>
         * <p>users</p>
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * <p>Specifies whether all columns of the source table are authorized. Valid values:</p>
         * <ul>
         * <li>true: All columns are authorized.</li>
         * <li>false: Only the specified subset of columns is authorized.</li>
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
         * <p>The unique identifier of the asset, generated by the server in the format of crd- followed by a UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>crd-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder assetId(String assetId) {
            this.assetId = assetId;
            return this;
        }

        /**
         * <p>The object type of the asset. Valid values: TABLE.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        public Builder assetType(String assetType) {
            this.assetType = assetType;
            return this;
        }

        /**
         * <p>The version number of the asset visibility scope. It starts from 1 and increments each time the visible columns or the source table schema is changed. You must pass this value as an optimistic lock when modifying the visible columns of the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder assetVersion(Integer assetVersion) {
            this.assetVersion = assetVersion;
            return this;
        }

        /**
         * <p>The ID of the Clean Room to which the asset belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cr-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder cleanRoomId(String cleanRoomId) {
            this.cleanRoomId = cleanRoomId;
            return this;
        }

        /**
         * <p>The list of column names and data types that are authorized to be visible in the Clean Room.</p>
         */
        public Builder columns(java.util.List<CleanRoomAssetColumn> columns) {
            this.columns = columns;
            return this;
        }

        /**
         * <p>The time when the asset was registered. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The ARN of the caller principal that registered the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:root</p>
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * <p>The data level of the asset. Valid values: L1.</p>
         * 
         * <strong>example:</strong>
         * <p>L1</p>
         */
        public Builder dataLevel(String dataLevel) {
            this.dataLevel = dataLevel;
            return this;
        }

        /**
         * <p>The alias of the participant that registered the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>partner_a</p>
         */
        public Builder ownerAlias(String ownerAlias) {
            this.ownerAlias = ownerAlias;
            return this;
        }

        /**
         * <p>The DLF Paimon catalog ID to which the source table belongs. This parameter is returned only to the asset owner and is hidden from other participants.</p>
         * 
         * <strong>example:</strong>
         * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
         */
        public Builder sourceCatalogId(String sourceCatalogId) {
            this.sourceCatalogId = sourceCatalogId;
            return this;
        }

        /**
         * <p>The name of the database to which the source table belongs. This parameter is returned only to the asset owner and is hidden from other participants.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_db</p>
         */
        public Builder sourceDatabaseName(String sourceDatabaseName) {
            this.sourceDatabaseName = sourceDatabaseName;
            return this;
        }

        /**
         * <p>The name of the source table. This parameter is returned only to the asset owner and is hidden from other participants.</p>
         * 
         * <strong>example:</strong>
         * <p>user_profiles</p>
         */
        public Builder sourceTableName(String sourceTableName) {
            this.sourceTableName = sourceTableName;
            return this;
        }

        /**
         * <p>The current status of the asset. Valid values: ACTIVE.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The time when the asset was last updated. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735693200000</p>
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>The ARN of the caller principal that last updated the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:root</p>
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
            return this;
        }

        public CleanRoomAsset build() {
            return new CleanRoomAsset(this);
        } 

    } 

}
