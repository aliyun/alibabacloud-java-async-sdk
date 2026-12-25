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
 * {@link TableKnowledgeInfo} extends {@link TeaModel}
 *
 * <p>TableKnowledgeInfo</p>
 */
public class TableKnowledgeInfo extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AssetDescription")
    private String assetDescription;

    @com.aliyun.core.annotation.NameInMap("AssetModifiedGmt")
    private String assetModifiedGmt;

    @com.aliyun.core.annotation.NameInMap("ColumnList")
    private java.util.List<ColumnKnowledgeInfo> columnList;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("Level")
    private Integer level;

    @com.aliyun.core.annotation.NameInMap("Summary")
    private String summary;

    @com.aliyun.core.annotation.NameInMap("TableName")
    private String tableName;

    private TableKnowledgeInfo(Builder builder) {
        this.assetDescription = builder.assetDescription;
        this.assetModifiedGmt = builder.assetModifiedGmt;
        this.columnList = builder.columnList;
        this.description = builder.description;
        this.level = builder.level;
        this.summary = builder.summary;
        this.tableName = builder.tableName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TableKnowledgeInfo create() {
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
     * @return columnList
     */
    public java.util.List<ColumnKnowledgeInfo> getColumnList() {
        return this.columnList;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return level
     */
    public Integer getLevel() {
        return this.level;
    }

    /**
     * @return summary
     */
    public String getSummary() {
        return this.summary;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    public static final class Builder {
        private String assetDescription; 
        private String assetModifiedGmt; 
        private java.util.List<ColumnKnowledgeInfo> columnList; 
        private String description; 
        private Integer level; 
        private String summary; 
        private String tableName; 

        private Builder() {
        } 

        private Builder(TableKnowledgeInfo model) {
            this.assetDescription = model.assetDescription;
            this.assetModifiedGmt = model.assetModifiedGmt;
            this.columnList = model.columnList;
            this.description = model.description;
            this.level = model.level;
            this.summary = model.summary;
            this.tableName = model.tableName;
        } 

        /**
         * <p>The usage instructions for the table.</p>
         * 
         * <strong>example:</strong>
         * <p>Use order_id to locate orders when querying orders</p>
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
         * <p>The column list information.</p>
         */
        public Builder columnList(java.util.List<ColumnKnowledgeInfo> columnList) {
            this.columnList = columnList;
            return this;
        }

        /**
         * <p>The table description in the table creation statement.</p>
         * 
         * <strong>example:</strong>
         * <p>Order table</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The knowledge level. It is used to distinguish the generation, confirmation, and lock statuses of the knowledge. A value greater than 3 indicates the locked status.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder level(Integer level) {
            this.level = level;
            return this;
        }

        /**
         * <p>The business description of the table, which can be edited by calling EditMetaKnowledgeAsset.</p>
         * 
         * <strong>example:</strong>
         * <p>Stores order business data</p>
         */
        public Builder summary(String summary) {
            this.summary = summary;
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

        public TableKnowledgeInfo build() {
            return new TableKnowledgeInfo(this);
        } 

    } 

}
