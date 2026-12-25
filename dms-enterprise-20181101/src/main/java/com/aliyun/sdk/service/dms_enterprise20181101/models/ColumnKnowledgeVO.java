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
 * {@link ColumnKnowledgeVO} extends {@link TeaModel}
 *
 * <p>ColumnKnowledgeVO</p>
 */
public class ColumnKnowledgeVO extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AssetDescription")
    private String assetDescription;

    @com.aliyun.core.annotation.NameInMap("AssetModifiedGmt")
    private String assetModifiedGmt;

    @com.aliyun.core.annotation.NameInMap("AutoIncrement")
    private Boolean autoIncrement;

    @com.aliyun.core.annotation.NameInMap("ColumnId")
    private Long columnId;

    @com.aliyun.core.annotation.NameInMap("ColumnKeyType")
    private String columnKeyType;

    @com.aliyun.core.annotation.NameInMap("ColumnName")
    private String columnName;

    @com.aliyun.core.annotation.NameInMap("ColumnType")
    private String columnType;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("HotLevel")
    private Integer hotLevel;

    @com.aliyun.core.annotation.NameInMap("Level")
    private Integer level;

    @com.aliyun.core.annotation.NameInMap("LevelType")
    private String levelType;

    @com.aliyun.core.annotation.NameInMap("Nullable")
    private Boolean nullable;

    @com.aliyun.core.annotation.NameInMap("Plain")
    private Boolean plain;

    @com.aliyun.core.annotation.NameInMap("Position")
    private Integer position;

    @com.aliyun.core.annotation.NameInMap("SecurityLevel")
    private String securityLevel;

    @com.aliyun.core.annotation.NameInMap("TableId")
    private Long tableId;

    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    @com.aliyun.core.annotation.NameInMap("UserSensitivityLevel")
    private String userSensitivityLevel;

    private ColumnKnowledgeVO(Builder builder) {
        this.assetDescription = builder.assetDescription;
        this.assetModifiedGmt = builder.assetModifiedGmt;
        this.autoIncrement = builder.autoIncrement;
        this.columnId = builder.columnId;
        this.columnKeyType = builder.columnKeyType;
        this.columnName = builder.columnName;
        this.columnType = builder.columnType;
        this.description = builder.description;
        this.hotLevel = builder.hotLevel;
        this.level = builder.level;
        this.levelType = builder.levelType;
        this.nullable = builder.nullable;
        this.plain = builder.plain;
        this.position = builder.position;
        this.securityLevel = builder.securityLevel;
        this.tableId = builder.tableId;
        this.title = builder.title;
        this.userSensitivityLevel = builder.userSensitivityLevel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ColumnKnowledgeVO create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return autoIncrement
     */
    public Boolean getAutoIncrement() {
        return this.autoIncrement;
    }

    /**
     * @return columnId
     */
    public Long getColumnId() {
        return this.columnId;
    }

    /**
     * @return columnKeyType
     */
    public String getColumnKeyType() {
        return this.columnKeyType;
    }

    /**
     * @return columnName
     */
    public String getColumnName() {
        return this.columnName;
    }

    /**
     * @return columnType
     */
    public String getColumnType() {
        return this.columnType;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return hotLevel
     */
    public Integer getHotLevel() {
        return this.hotLevel;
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
     * @return nullable
     */
    public Boolean getNullable() {
        return this.nullable;
    }

    /**
     * @return plain
     */
    public Boolean getPlain() {
        return this.plain;
    }

    /**
     * @return position
     */
    public Integer getPosition() {
        return this.position;
    }

    /**
     * @return securityLevel
     */
    public String getSecurityLevel() {
        return this.securityLevel;
    }

    /**
     * @return tableId
     */
    public Long getTableId() {
        return this.tableId;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return userSensitivityLevel
     */
    public String getUserSensitivityLevel() {
        return this.userSensitivityLevel;
    }

    public static final class Builder {
        private String assetDescription; 
        private String assetModifiedGmt; 
        private Boolean autoIncrement; 
        private Long columnId; 
        private String columnKeyType; 
        private String columnName; 
        private String columnType; 
        private String description; 
        private Integer hotLevel; 
        private Integer level; 
        private String levelType; 
        private Boolean nullable; 
        private Boolean plain; 
        private Integer position; 
        private String securityLevel; 
        private Long tableId; 
        private String title; 
        private String userSensitivityLevel; 

        private Builder() {
        } 

        private Builder(ColumnKnowledgeVO model) {
            this.assetDescription = model.assetDescription;
            this.assetModifiedGmt = model.assetModifiedGmt;
            this.autoIncrement = model.autoIncrement;
            this.columnId = model.columnId;
            this.columnKeyType = model.columnKeyType;
            this.columnName = model.columnName;
            this.columnType = model.columnType;
            this.description = model.description;
            this.hotLevel = model.hotLevel;
            this.level = model.level;
            this.levelType = model.levelType;
            this.nullable = model.nullable;
            this.plain = model.plain;
            this.position = model.position;
            this.securityLevel = model.securityLevel;
            this.tableId = model.tableId;
            this.title = model.title;
            this.userSensitivityLevel = model.userSensitivityLevel;
        } 

        /**
         * <p>The business knowledge content of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>Uniquely identifies an order</p>
         */
        public Builder assetDescription(String assetDescription) {
            this.assetDescription = assetDescription;
            return this;
        }

        /**
         * <p>The last modification time of the business knowledge, in the yyyy-MM-dd HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-22 10:30:00</p>
         */
        public Builder assetModifiedGmt(String assetModifiedGmt) {
            this.assetModifiedGmt = assetModifiedGmt;
            return this;
        }

        /**
         * <p>Specifies whether the column is auto-incremented. Valid values:</p>
         * <ul>
         * <li>true: The column is auto-incremented.</li>
         * <li>false: The column is not auto-incremented.</li>
         * </ul>
         */
        public Builder autoIncrement(Boolean autoIncrement) {
            this.autoIncrement = autoIncrement;
            return this;
        }

        /**
         * <p>The ID of the column in DMS.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder columnId(Long columnId) {
            this.columnId = columnId;
            return this;
        }

        /**
         * <p>The key type of the column. Valid values:</p>
         * <ul>
         * <li>PRIMARY: Primary key.</li>
         * <li>UNIQUE: Unique key.</li>
         * <li>INDEX: Index column.</li>
         * <li>FOREIGN: Foreign key.
         * If the column has multiple key attributes, the value is returned based on the preceding priority order.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PRIMARY</p>
         */
        public Builder columnKeyType(String columnKeyType) {
            this.columnKeyType = columnKeyType;
            return this;
        }

        /**
         * <p>The name of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>order_id</p>
         */
        public Builder columnName(String columnName) {
            this.columnName = columnName;
            return this;
        }

        /**
         * <p>The data type of the column, including the length or precision of the type.</p>
         * 
         * <strong>example:</strong>
         * <p>bigint</p>
         */
        public Builder columnType(String columnType) {
            this.columnType = columnType;
            return this;
        }

        /**
         * <p>The column comment in the table creation statement.</p>
         * 
         * <strong>example:</strong>
         * <p>Order number</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The knowledge popularity level. A value of 0 indicates no popularity score. Values from 1 to 5 indicate popularity levels from low to high.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder hotLevel(Integer hotLevel) {
            this.hotLevel = hotLevel;
            return this;
        }

        /**
         * <p>The knowledge level. This level is used to distinguish the generation, confirmation, and lock statuses of the knowledge. A value greater than 3 indicates the locked status.</p>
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
         * <li>to_completed: Pending completion.</li>
         * <li>to_verify: Pending verification.</li>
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
         * <p>Specifies whether the column allows null values. Valid values:</p>
         * <ul>
         * <li>true: Null values are allowed.</li>
         * <li>false: Null values are not allowed.</li>
         * </ul>
         */
        public Builder nullable(Boolean nullable) {
            this.nullable = nullable;
            return this;
        }

        /**
         * <p>Specifies whether the current user has plaintext access permissions for the column. Valid values:</p>
         * <ul>
         * <li>true: Plaintext access is allowed.</li>
         * <li>false: Plaintext access is not allowed.</li>
         * </ul>
         */
        public Builder plain(Boolean plain) {
            this.plain = plain;
            return this;
        }

        /**
         * <p>The ordinal position of the column in the table definition.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder position(Integer position) {
            this.position = position;
            return this;
        }

        /**
         * <p>The security level of the column. Valid values:</p>
         * <ul>
         * <li>UNKNOWN: Unknown.</li>
         * <li>INNER: Internal.</li>
         * <li>SENSITIVE: Sensitive.</li>
         * <li>CONFIDENTIAL: Confidential.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>INNER</p>
         */
        public Builder securityLevel(String securityLevel) {
            this.securityLevel = securityLevel;
            return this;
        }

        /**
         * <p>The ID of the table in DMS.</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        public Builder tableId(Long tableId) {
            this.tableId = tableId;
            return this;
        }

        /**
         * <p>The Chinese business name of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>Order number</p>
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * <p>The sensitivity level identifier of the column configured by the tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>S1</p>
         */
        public Builder userSensitivityLevel(String userSensitivityLevel) {
            this.userSensitivityLevel = userSensitivityLevel;
            return this;
        }

        public ColumnKnowledgeVO build() {
            return new ColumnKnowledgeVO(this);
        } 

    } 

}
