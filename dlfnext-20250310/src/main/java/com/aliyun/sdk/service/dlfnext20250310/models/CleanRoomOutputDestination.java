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
 * {@link CleanRoomOutputDestination} extends {@link TeaModel}
 *
 * <p>CleanRoomOutputDestination</p>
 */
public class CleanRoomOutputDestination extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("catalogId")
    private String catalogId;

    @com.aliyun.core.annotation.NameInMap("catalogName")
    private String catalogName;

    @com.aliyun.core.annotation.NameInMap("databaseId")
    private String databaseId;

    @com.aliyun.core.annotation.NameInMap("databaseName")
    private String databaseName;

    @com.aliyun.core.annotation.NameInMap("destinationType")
    private String destinationType;

    @com.aliyun.core.annotation.NameInMap("tableFormat")
    private String tableFormat;

    private CleanRoomOutputDestination(Builder builder) {
        this.catalogId = builder.catalogId;
        this.catalogName = builder.catalogName;
        this.databaseId = builder.databaseId;
        this.databaseName = builder.databaseName;
        this.destinationType = builder.destinationType;
        this.tableFormat = builder.tableFormat;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomOutputDestination create() {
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
     * @return catalogName
     */
    public String getCatalogName() {
        return this.catalogName;
    }

    /**
     * @return databaseId
     */
    public String getDatabaseId() {
        return this.databaseId;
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
        private String catalogName; 
        private String databaseId; 
        private String databaseName; 
        private String destinationType; 
        private String tableFormat; 

        private Builder() {
        } 

        private Builder(CleanRoomOutputDestination model) {
            this.catalogId = model.catalogId;
            this.catalogName = model.catalogName;
            this.databaseId = model.databaseId;
            this.databaseName = model.databaseName;
            this.destinationType = model.destinationType;
            this.tableFormat = model.tableFormat;
        } 

        /**
         * <p>The ID of the managed Paimon catalog under the creator&quot;s account.</p>
         * 
         * <strong>example:</strong>
         * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
         */
        public Builder catalogId(String catalogId) {
            this.catalogId = catalogId;
            return this;
        }

        /**
         * <p>The name of the destination Paimon catalog under the creator&quot;s account.</p>
         * 
         * <strong>example:</strong>
         * <p>prod_paimon_catalog</p>
         */
        public Builder catalogName(String catalogName) {
            this.catalogName = catalogName;
            return this;
        }

        /**
         * <p>The ID of the destination Paimon database.</p>
         * 
         * <strong>example:</strong>
         * <p>db-0123456789abcdef0123456789abcdef</p>
         */
        public Builder databaseId(String databaseId) {
            this.databaseId = databaseId;
            return this;
        }

        /**
         * <p>The name of the destination Paimon database, which is located in the creator&quot;s account and is not the system database.</p>
         * 
         * <strong>example:</strong>
         * <p>cleanroom_outputs</p>
         */
        public Builder databaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }

        /**
         * <p>The output destination type. Valid values: TABLE.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        public Builder destinationType(String destinationType) {
            this.destinationType = destinationType;
            return this;
        }

        /**
         * <p>The result table format. The value is fixed to PAIMON.</p>
         * 
         * <strong>example:</strong>
         * <p>PAIMON</p>
         */
        public Builder tableFormat(String tableFormat) {
            this.tableFormat = tableFormat;
            return this;
        }

        public CleanRoomOutputDestination build() {
            return new CleanRoomOutputDestination(this);
        } 

    } 

}
