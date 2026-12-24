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
 * {@link SavedQuery} extends {@link TeaModel}
 *
 * <p>SavedQuery</p>
 */
public class SavedQuery extends TeaModel {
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

    @com.aliyun.core.annotation.NameInMap("sql")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sql;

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

    private SavedQuery(Builder builder) {
        this.categoryId = builder.categoryId;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.defaultCatalog = builder.defaultCatalog;
        this.defaultDatabase = builder.defaultDatabase;
        this.id = builder.id;
        this.name = builder.name;
        this.resource = builder.resource;
        this.sql = builder.sql;
        this.type = builder.type;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SavedQuery create() {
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
     * @return sql
     */
    public String getSql() {
        return this.sql;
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
        private String sql; 
        private String type; 
        private Long updatedAt; 
        private String updatedBy; 
        private Long version; 

        private Builder() {
        } 

        private Builder(SavedQuery model) {
            this.categoryId = model.categoryId;
            this.createdAt = model.createdAt;
            this.createdBy = model.createdBy;
            this.defaultCatalog = model.defaultCatalog;
            this.defaultDatabase = model.defaultDatabase;
            this.id = model.id;
            this.name = model.name;
            this.resource = model.resource;
            this.sql = model.sql;
            this.type = model.type;
            this.updatedAt = model.updatedAt;
            this.updatedBy = model.updatedBy;
            this.version = model.version;
        } 

        /**
         * <p>归属文件夹 ID，首期仅支持空字符串，表示根目录。</p>
         * <p>This parameter is required.</p>
         */
        public Builder categoryId(String categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        /**
         * <p>创建时间，Unix epoch 毫秒，由服务端生成，创建后不变。</p>
         * <p>This parameter is required.</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>创建者阿里云 UID，由服务端从认证身份取得，创建后不变。</p>
         * <p>This parameter is required.</p>
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * <p>默认 Catalog 名称，沿用 SubmitQuery；非 null 时为 1–128 个 Unicode 字符，不能全为空白，原样保存。更新时改变 Catalog 须同时提交 defaultDatabase 或 null。</p>
         * <p>This parameter is required.</p>
         */
        public Builder defaultCatalog(String defaultCatalog) {
            this.defaultCatalog = defaultCatalog;
            return this;
        }

        /**
         * <p>默认 Database 名称；非 null 时为 1–128 个 Unicode 字符，不能全为空白。defaultCatalog 为 null 时必须为 null。</p>
         * <p>This parameter is required.</p>
         */
        public Builder defaultDatabase(String defaultDatabase) {
            this.defaultDatabase = defaultDatabase;
            return this;
        }

        /**
         * <p>脚本 ID，格式为 sq_ 加 32 位小写十六进制 UUID。</p>
         * <p>This parameter is required.</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>脚本名称；去除两端空白后为 1–128 个 Unicode 字符，不能含控制字符，允许重名。</p>
         * <p>This parameter is required.</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>DLF 查询资源；提交时必须同时提供 provider、spec。</p>
         * <p>This parameter is required.</p>
         */
        public Builder resource(SavedQueryResource resource) {
            this.resource = resource;
            return this;
        }

        /**
         * <p>SQL 原文，可为空字符串、DDL、DML、多条或未完成 SQL；最多 65536 个 UTF-8 字节。保存时不解析、不执行、不去除空白。</p>
         * <p>This parameter is required.</p>
         */
        public Builder sql(String sql) {
            this.sql = sql;
            return this;
        }

        /**
         * <p>脚本类型，固定为 SQL。</p>
         * <p>This parameter is required.</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>最后修改时间，Unix epoch 毫秒，由服务端生成。</p>
         * <p>This parameter is required.</p>
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>最后修改者阿里云 UID，由服务端从认证身份取得。</p>
         * <p>This parameter is required.</p>
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
            return this;
        }

        /**
         * <p>脚本版本；创建为 1，每次成功更新递增。更新请求携带最近读取或上次更新返回的版本。</p>
         * <p>This parameter is required.</p>
         */
        public Builder version(Long version) {
            this.version = version;
            return this;
        }

        public SavedQuery build() {
            return new SavedQuery(this);
        } 

    } 

}
