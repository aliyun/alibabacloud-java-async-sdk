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
 * {@link CleanRoomOutputDestinationSpec} extends {@link TeaModel}
 *
 * <p>CleanRoomOutputDestinationSpec</p>
 */
public class CleanRoomOutputDestinationSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("catalogId")
    private String catalogId;

    @com.aliyun.core.annotation.NameInMap("databaseName")
    private String databaseName;

    @com.aliyun.core.annotation.NameInMap("destinationType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String destinationType;

    @com.aliyun.core.annotation.NameInMap("tableFormat")
    private String tableFormat;

    private CleanRoomOutputDestinationSpec(Builder builder) {
        this.catalogId = builder.catalogId;
        this.databaseName = builder.databaseName;
        this.destinationType = builder.destinationType;
        this.tableFormat = builder.tableFormat;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomOutputDestinationSpec create() {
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

    public static final class Builder {
        private String catalogId; 
        private String databaseName; 
        private String destinationType; 
        private String tableFormat; 

        private Builder() {
        } 

        private Builder(CleanRoomOutputDestinationSpec model) {
            this.catalogId = model.catalogId;
            this.databaseName = model.databaseName;
            this.destinationType = model.destinationType;
            this.tableFormat = model.tableFormat;
        } 

        /**
         * <p>创建者账号下的非共享托管 Paimon catalog ID（最长 64 个字符；destinationType 为 TABLE 时必填）。</p>
         * 
         * <strong>example:</strong>
         * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
         */
        public Builder catalogId(String catalogId) {
            this.catalogId = catalogId;
            return this;
        }

        /**
         * <p>目标 Paimon catalog 中已存在的非 system 数据库名称（最长 128 个字符；destinationType 为 TABLE 时必填）。</p>
         * 
         * <strong>example:</strong>
         * <p>cleanroom_outputs</p>
         */
        public Builder databaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }

        /**
         * <p>输出目标类型，当前仅支持 TABLE。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        public Builder destinationType(String destinationType) {
            this.destinationType = destinationType;
            return this;
        }

        /**
         * <p>目标表格式（可选），仅支持 PAIMON，省略时默认为 PAIMON。</p>
         * 
         * <strong>example:</strong>
         * <p>PAIMON</p>
         */
        public Builder tableFormat(String tableFormat) {
            this.tableFormat = tableFormat;
            return this;
        }

        public CleanRoomOutputDestinationSpec build() {
            return new CleanRoomOutputDestinationSpec(this);
        } 

    } 

}
