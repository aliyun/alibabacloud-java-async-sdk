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
 * {@link Table} extends {@link TeaModel}
 *
 * <p>Table</p>
 */
public class Table extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("createdBy")
    private String createdBy;

    @com.aliyun.core.annotation.NameInMap("icebergTableMetadata")
    private IcebergTableMetadata icebergTableMetadata;

    @com.aliyun.core.annotation.NameInMap("id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("isExternal")
    private Boolean isExternal;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("owner")
    private String owner;

    @com.aliyun.core.annotation.NameInMap("path")
    private String path;

    @com.aliyun.core.annotation.NameInMap("schema")
    private Schema schema;

    @com.aliyun.core.annotation.NameInMap("schemaId")
    private Long schemaId;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("storageAction")
    private String storageAction;

    @com.aliyun.core.annotation.NameInMap("storageActionParams")
    private java.util.Map<String, String> storageActionParams;

    @com.aliyun.core.annotation.NameInMap("storageActionTimestamp")
    private Long storageActionTimestamp;

    @com.aliyun.core.annotation.NameInMap("storageClass")
    private String storageClass;

    @com.aliyun.core.annotation.NameInMap("storageRefreshStatus")
    private String storageRefreshStatus;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private Long updatedAt;

    @com.aliyun.core.annotation.NameInMap("updatedBy")
    private String updatedBy;

    private Table(Builder builder) {
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.icebergTableMetadata = builder.icebergTableMetadata;
        this.id = builder.id;
        this.isExternal = builder.isExternal;
        this.name = builder.name;
        this.owner = builder.owner;
        this.path = builder.path;
        this.schema = builder.schema;
        this.schemaId = builder.schemaId;
        this.status = builder.status;
        this.storageAction = builder.storageAction;
        this.storageActionParams = builder.storageActionParams;
        this.storageActionTimestamp = builder.storageActionTimestamp;
        this.storageClass = builder.storageClass;
        this.storageRefreshStatus = builder.storageRefreshStatus;
        this.type = builder.type;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Table create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return icebergTableMetadata
     */
    public IcebergTableMetadata getIcebergTableMetadata() {
        return this.icebergTableMetadata;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return isExternal
     */
    public Boolean getIsExternal() {
        return this.isExternal;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return owner
     */
    public String getOwner() {
        return this.owner;
    }

    /**
     * @return path
     */
    public String getPath() {
        return this.path;
    }

    /**
     * @return schema
     */
    public Schema getSchema() {
        return this.schema;
    }

    /**
     * @return schemaId
     */
    public Long getSchemaId() {
        return this.schemaId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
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
     * @return storageActionTimestamp
     */
    public Long getStorageActionTimestamp() {
        return this.storageActionTimestamp;
    }

    /**
     * @return storageClass
     */
    public String getStorageClass() {
        return this.storageClass;
    }

    /**
     * @return storageRefreshStatus
     */
    public String getStorageRefreshStatus() {
        return this.storageRefreshStatus;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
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
        private Long createdAt; 
        private String createdBy; 
        private IcebergTableMetadata icebergTableMetadata; 
        private String id; 
        private Boolean isExternal; 
        private String name; 
        private String owner; 
        private String path; 
        private Schema schema; 
        private Long schemaId; 
        private String status; 
        private String storageAction; 
        private java.util.Map<String, String> storageActionParams; 
        private Long storageActionTimestamp; 
        private String storageClass; 
        private String storageRefreshStatus; 
        private String type; 
        private Long updatedAt; 
        private String updatedBy; 

        private Builder() {
        } 

        private Builder(Table model) {
            this.createdAt = model.createdAt;
            this.createdBy = model.createdBy;
            this.icebergTableMetadata = model.icebergTableMetadata;
            this.id = model.id;
            this.isExternal = model.isExternal;
            this.name = model.name;
            this.owner = model.owner;
            this.path = model.path;
            this.schema = model.schema;
            this.schemaId = model.schemaId;
            this.status = model.status;
            this.storageAction = model.storageAction;
            this.storageActionParams = model.storageActionParams;
            this.storageActionTimestamp = model.storageActionTimestamp;
            this.storageClass = model.storageClass;
            this.storageRefreshStatus = model.storageRefreshStatus;
            this.type = model.type;
            this.updatedAt = model.updatedAt;
            this.updatedBy = model.updatedBy;
        } 

        /**
         * <p>The time when the table was created.</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The user who created the table.</p>
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * icebergTableMetadata.
         */
        public Builder icebergTableMetadata(IcebergTableMetadata icebergTableMetadata) {
            this.icebergTableMetadata = icebergTableMetadata;
            return this;
        }

        /**
         * <p>The UUID of the table.</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>Indicates whether the table is an external table.</p>
         */
        public Builder isExternal(Boolean isExternal) {
            this.isExternal = isExternal;
            return this;
        }

        /**
         * <p>The name of the table.</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The owner of the table.</p>
         */
        public Builder owner(String owner) {
            this.owner = owner;
            return this;
        }

        /**
         * <p>The path of the table.</p>
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * <p>The table schema.</p>
         */
        public Builder schema(Schema schema) {
            this.schema = schema;
            return this;
        }

        /**
         * <p>The ID of the table schema.</p>
         */
        public Builder schemaId(Long schemaId) {
            this.schemaId = schemaId;
            return this;
        }

        /**
         * status.
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * storageAction.
         */
        public Builder storageAction(String storageAction) {
            this.storageAction = storageAction;
            return this;
        }

        /**
         * storageActionParams.
         */
        public Builder storageActionParams(java.util.Map<String, String> storageActionParams) {
            this.storageActionParams = storageActionParams;
            return this;
        }

        /**
         * storageActionTimestamp.
         */
        public Builder storageActionTimestamp(Long storageActionTimestamp) {
            this.storageActionTimestamp = storageActionTimestamp;
            return this;
        }

        /**
         * storageClass.
         */
        public Builder storageClass(String storageClass) {
            this.storageClass = storageClass;
            return this;
        }

        /**
         * storageRefreshStatus.
         */
        public Builder storageRefreshStatus(String storageRefreshStatus) {
            this.storageRefreshStatus = storageRefreshStatus;
            return this;
        }

        /**
         * type.
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The time when the table was last updated.</p>
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>The user who last updated the table.</p>
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
            return this;
        }

        public Table build() {
            return new Table(this);
        } 

    } 

}
