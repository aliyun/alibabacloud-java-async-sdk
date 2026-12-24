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
 * {@link AlterPartitionStorageRequest} extends {@link RequestModel}
 *
 * <p>AlterPartitionStorageRequest</p>
 */
public class AlterPartitionStorageRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("catalogId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String catalogId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("database")
    private String database;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("table")
    private String table;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("partitionName")
    private String partitionName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("storageAction")
    private String storageAction;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("storageActionParams")
    private java.util.Map<String, String> storageActionParams;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("storageClass")
    private String storageClass;

    private AlterPartitionStorageRequest(Builder builder) {
        super(builder);
        this.catalogId = builder.catalogId;
        this.database = builder.database;
        this.table = builder.table;
        this.partitionName = builder.partitionName;
        this.storageAction = builder.storageAction;
        this.storageActionParams = builder.storageActionParams;
        this.storageClass = builder.storageClass;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlterPartitionStorageRequest create() {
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

    /**
     * @return storageAction
     */
    public String getStorageAction() {
        return this.storageAction;
    }

    /**
     * @return storageActionParams
     */
    public java.util.Map<String, String> getStorageActionParams() {
        return this.storageActionParams;
    }

    /**
     * @return storageClass
     */
    public String getStorageClass() {
        return this.storageClass;
    }

    public static final class Builder extends Request.Builder<AlterPartitionStorageRequest, Builder> {
        private String catalogId; 
        private String database; 
        private String table; 
        private String partitionName; 
        private String storageAction; 
        private java.util.Map<String, String> storageActionParams; 
        private String storageClass; 

        private Builder() {
            super();
        } 

        private Builder(AlterPartitionStorageRequest request) {
            super(request);
            this.catalogId = request.catalogId;
            this.database = request.database;
            this.table = request.table;
            this.partitionName = request.partitionName;
            this.storageAction = request.storageAction;
            this.storageActionParams = request.storageActionParams;
            this.storageClass = request.storageClass;
        } 

        /**
         * <p>The data catalog ID.</p>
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
         * <p>The database name. This path parameter is required.</p>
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
         * <p>The table name. This path parameter is required.</p>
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
         * <p>The name of the target partition. This parameter is required. Concatenate the partition keys in the order of the table partition keys in the key=value format, and separate multi-level partitions with a forward slash (/).</p>
         * 
         * <strong>example:</strong>
         * <p>dt=2026-12-01/hr=10</p>
         */
        public Builder partitionName(String partitionName) {
            this.putBodyParameter("partitionName", partitionName);
            this.partitionName = partitionName;
            return this;
        }

        /**
         * <p>The storage action to be executed. This parameter is required. Valid values:</p>
         * <ul>
         * <li>TO_RESTORE: Restores an archive or cold archive partition.</li>
         * <li>TO_STANDARD: Transitions the partition to standard storage.</li>
         * <li>TO_IA: Transitions the partition to Infrequent Access storage.</li>
         * <li>TO_ARCHIVE: Transitions the partition to archive storage.</li>
         * <li>TO_COLD_ARCHIVE: Transitions the partition to cold archive storage.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>TO_RESTORE</p>
         */
        public Builder storageAction(String storageAction) {
            this.putBodyParameter("storageAction", storageAction);
            this.storageAction = storageAction;
            return this;
        }

        /**
         * <p>The extended parameters for the storage action in key-value pairs. Only when storageAction is set to TO_RESTORE, you can optionally pass the key storage-lifecycle.restore-state.duration-day to specify the restore duration in days. Archive storage supports 1 to 7 days, and cold archive storage supports 1 to 365 days. The default value is 1 if this parameter is not specified. Do not pass this parameter when executing other storage class transition actions.</p>
         */
        public Builder storageActionParams(java.util.Map<String, String> storageActionParams) {
            this.putBodyParameter("storageActionParams", storageActionParams);
            this.storageActionParams = storageActionParams;
            return this;
        }

        /**
         * <p>A reserved field. Do not pass an actual storage class enumeration when calling this operation. Leave it empty or pass NONE. Specify the target operation uniformly through storageAction.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        public Builder storageClass(String storageClass) {
            this.putBodyParameter("storageClass", storageClass);
            this.storageClass = storageClass;
            return this;
        }

        @Override
        public AlterPartitionStorageRequest build() {
            return new AlterPartitionStorageRequest(this);
        } 

    } 

}
