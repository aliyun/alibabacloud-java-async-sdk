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
 * {@link CleanRoomOutputDelivery} extends {@link TeaModel}
 *
 * <p>CleanRoomOutputDelivery</p>
 */
public class CleanRoomOutputDelivery extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("catalogId")
    private String catalogId;

    @com.aliyun.core.annotation.NameInMap("databaseName")
    private String databaseName;

    @com.aliyun.core.annotation.NameInMap("destinationType")
    private String destinationType;

    @com.aliyun.core.annotation.NameInMap("tableFormat")
    private String tableFormat;

    @com.aliyun.core.annotation.NameInMap("tableId")
    private String tableId;

    @com.aliyun.core.annotation.NameInMap("tableName")
    private String tableName;

    private CleanRoomOutputDelivery(Builder builder) {
        this.catalogId = builder.catalogId;
        this.databaseName = builder.databaseName;
        this.destinationType = builder.destinationType;
        this.tableFormat = builder.tableFormat;
        this.tableId = builder.tableId;
        this.tableName = builder.tableName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomOutputDelivery create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return catalogId
     */
    public String getCatalogId() {
        return this.catalogId;
    }

    /**
     * @return databaseName
     */
    public String getDatabaseName() {
        return this.databaseName;
    }

    /**
     * @return destinationType
     */
    public String getDestinationType() {
        return this.destinationType;
    }

    /**
     * @return tableFormat
     */
    public String getTableFormat() {
        return this.tableFormat;
    }

    /**
     * @return tableId
     */
    public String getTableId() {
        return this.tableId;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    public static final class Builder {
        private String catalogId; 
        private String databaseName; 
        private String destinationType; 
        private String tableFormat; 
        private String tableId; 
        private String tableName; 

        private Builder() {
        } 

        private Builder(CleanRoomOutputDelivery model) {
            this.catalogId = model.catalogId;
            this.databaseName = model.databaseName;
            this.destinationType = model.destinationType;
            this.tableFormat = model.tableFormat;
            this.tableId = model.tableId;
            this.tableName = model.tableName;
        } 

        /**
         * <p>结果表所在的创建者 DLF Paimon catalog ID。</p>
         * 
         * <strong>example:</strong>
         * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
         */
        public Builder catalogId(String catalogId) {
            this.catalogId = catalogId;
            return this;
        }

        /**
         * <p>结果表所在的数据库名称。</p>
         * 
         * <strong>example:</strong>
         * <p>cleanroom_outputs</p>
         */
        public Builder databaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }

        /**
         * <p>结果交付目标类型，当前取值：TABLE。</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        public Builder destinationType(String destinationType) {
            this.destinationType = destinationType;
            return this;
        }

        /**
         * <p>交付结果表的表格式，当前固定为 PAIMON。</p>
         * 
         * <strong>example:</strong>
         * <p>PAIMON</p>
         */
        public Builder tableFormat(String tableFormat) {
            this.tableFormat = tableFormat;
            return this;
        }

        /**
         * <p>DLF 中已发布结果表的 tableId。</p>
         * 
         * <strong>example:</strong>
         * <p>tbl-0123456789abcdef0123456789abcdef</p>
         */
        public Builder tableId(String tableId) {
            this.tableId = tableId;
            return this;
        }

        /**
         * <p>实际创建的结果表名称（由逻辑输出表名附加本次运行 ID 后缀生成）。</p>
         * 
         * <strong>example:</strong>
         * <p>overlap_summary_crr_123e4567e89b12d3a456426614174000</p>
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
            return this;
        }

        public CleanRoomOutputDelivery build() {
            return new CleanRoomOutputDelivery(this);
        } 

    } 

}
