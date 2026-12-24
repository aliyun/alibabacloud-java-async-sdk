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
 * {@link RefreshPartitionStorageRequest} extends {@link RequestModel}
 *
 * <p>RefreshPartitionStorageRequest</p>
 */
public class RefreshPartitionStorageRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("catalogId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String catalogId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("database")
    @com.aliyun.core.annotation.Validation(required = true)
    private String database;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("table")
    @com.aliyun.core.annotation.Validation(required = true)
    private String table;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("partitionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String partitionName;

    private RefreshPartitionStorageRequest(Builder builder) {
        super(builder);
        this.catalogId = builder.catalogId;
        this.database = builder.database;
        this.table = builder.table;
        this.partitionName = builder.partitionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RefreshPartitionStorageRequest create() {
        return builder().build();
    }

@Override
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
     * @return database
     */
    public String getDatabase() {
        return this.database;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    /**
     * @return partitionName
     */
    public String getPartitionName() {
        return this.partitionName;
    }

    public static final class Builder extends Request.Builder<RefreshPartitionStorageRequest, Builder> {
        private String catalogId; 
        private String database; 
        private String table; 
        private String partitionName; 

        private Builder() {
            super();
        } 

        private Builder(RefreshPartitionStorageRequest request) {
            super(request);
            this.catalogId = request.catalogId;
            this.database = request.database;
            this.table = request.table;
            this.partitionName = request.partitionName;
        } 

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>clg-paimon-xxx</p>
         */
        public Builder catalogId(String catalogId) {
            this.putPathParameter("catalogId", catalogId);
            this.catalogId = catalogId;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>database_name</p>
         */
        public Builder database(String database) {
            this.putPathParameter("database", database);
            this.database = database;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>table_name</p>
         */
        public Builder table(String table) {
            this.putPathParameter("table", table);
            this.table = table;
            return this;
        }

        /**
         * <p>要核查的一个分区名，例如 dt=2026-12-01/hour=09。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dt=2026-12-01/hr=10</p>
         */
        public Builder partitionName(String partitionName) {
            this.putBodyParameter("partitionName", partitionName);
            this.partitionName = partitionName;
            return this;
        }

        @Override
        public RefreshPartitionStorageRequest build() {
            return new RefreshPartitionStorageRequest(this);
        } 

    } 

}
