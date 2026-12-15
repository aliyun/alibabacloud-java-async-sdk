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
 * {@link SavedQuerySummary} extends {@link TeaModel}
 *
 * <p>SavedQuerySummary</p>
 */
public class SavedQuerySummary extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("categoryId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String categoryId;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("createdBy")
    @com.aliyun.core.annotation.Validation(required = true)
    private String createdBy;

    @com.aliyun.core.annotation.NameInMap("defaultCatalog")
    @com.aliyun.core.annotation.Validation(required = true)
    private String defaultCatalog;

    @com.aliyun.core.annotation.NameInMap("defaultDatabase")
    @com.aliyun.core.annotation.Validation(required = true)
    private String defaultDatabase;

    @com.aliyun.core.annotation.NameInMap("id")
    @com.aliyun.core.annotation.Validation(required = true)
    private String id;

    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.NameInMap("resource")
    @com.aliyun.core.annotation.Validation(required = true)
    private SavedQueryResource resource;

    @com.aliyun.core.annotation.NameInMap("type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long updatedAt;

    @com.aliyun.core.annotation.NameInMap("updatedBy")
    @com.aliyun.core.annotation.Validation(required = true)
    private String updatedBy;

    @com.aliyun.core.annotation.NameInMap("version")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long version;

    private SavedQuerySummary(Builder builder) {
        this.categoryId = builder.categoryId;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.defaultCatalog = builder.defaultCatalog;
        this.defaultDatabase = builder.defaultDatabase;
        this.id = builder.id;
        this.name = builder.name;
        this.resource = builder.resource;
        this.type = builder.type;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SavedQuerySummary create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return categoryId
     */
    public String getCategoryId() {
        return this.categoryId;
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
     * @return defaultCatalog
     */
    public String getDefaultCatalog() {
        return this.defaultCatalog;
    }

    /**
     * @return defaultDatabase
     */
    public String getDefaultDatabase() {
        return this.defaultDatabase;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return resource
     */
    public SavedQueryResource getResource() {
        return this.resource;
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

    /**
     * @return version
     */
    public Long getVersion() {
        return this.version;
    }

    public static final class Builder {
        private String categoryId; 
        private Long createdAt; 
        private String createdBy; 
        private String defaultCatalog; 
        private String defaultDatabase; 
        private String id; 
        private String name; 
        private SavedQueryResource resource; 
        private String type; 
        private Long updatedAt; 
        private String updatedBy; 
        private Long version; 

        private Builder() {
        } 

        private Builder(SavedQuerySummary model) {
            this.categoryId = model.categoryId;
            this.createdAt = model.createdAt;
            this.createdBy = model.createdBy;
            this.defaultCatalog = model.defaultCatalog;
            this.defaultDatabase = model.defaultDatabase;
            this.id = model.id;
            this.name = model.name;
            this.resource = model.resource;
            this.type = model.type;
            this.updatedAt = model.updatedAt;
            this.updatedBy = model.updatedBy;
            this.version = model.version;
        } 

        /**
         * <p>The ID of the parent folder. Currently, only an empty string is supported, which indicates the root directory.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder categoryId(String categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        /**
         * <p>The creation time. The value is a UNIX epoch timestamp in milliseconds, generated by the server, and remains unchanged after creation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1795590000000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The Alibaba Cloud UID of the creator. The value is obtained by the server from the authenticated identity and remains unchanged after creation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000001</p>
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * <p>The default catalog name, which follows the SubmitQuery operation. If the value is not null, it must be 1 to 128 Unicode characters in length and cannot consist entirely of whitespace. The value is saved as-is. When updating the catalog, you must also submit defaultDatabase or null.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_catalog</p>
         */
        public Builder defaultCatalog(String defaultCatalog) {
            this.defaultCatalog = defaultCatalog;
            return this;
        }

        /**
         * <p>The default database name. If the value is not null, it must be 1 to 128 Unicode characters in length and cannot consist entirely of whitespace. If defaultCatalog is null, this value must also be null.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_database</p>
         */
        public Builder defaultDatabase(String defaultDatabase) {
            this.defaultDatabase = defaultDatabase;
            return this;
        }

        /**
         * <p>The script ID. The format is sq_ followed by a 32-character lowercase hexadecimal UUID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sq_0123456789abcdef0123456789abcdef</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The script name. After trimming leading and trailing whitespace, the name must be 1 to 128 Unicode characters in length. It cannot contain control characters. Duplicate names are allowed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales overview</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The Data Lake Formation (DLF) query resource. You must provide both provider and spec when submitting.</p>
         * <p>This parameter is required.</p>
         */
        public Builder resource(SavedQueryResource resource) {
            this.resource = resource;
            return this;
        }

        /**
         * <p>The script type. The value is fixed to SQL.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SQL</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The last modification time. The value is a UNIX epoch timestamp in milliseconds, generated by the server.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1795590060000</p>
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>The Alibaba Cloud UID of the last modifier. The value is obtained by the server from the authenticated identity.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000001</p>
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
            return this;
        }

        /**
         * <p>The script version. The initial version is 1 upon creation, and it increments after each successful update. An update request must carry the version returned from the most recent read or the last update.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder version(Long version) {
            this.version = version;
            return this;
        }

        public SavedQuerySummary build() {
            return new SavedQuerySummary(this);
        } 

    } 

}
