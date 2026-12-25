// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link Database} extends {@link TeaModel}
 *
 * <p>Database</p>
 */
public class Database extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Comment")
    private String comment;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("LocationUri")
    private String locationUri;

    @com.aliyun.core.annotation.NameInMap("ModifyTime")
    private Long modifyTime;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("ParentMetaEntityId")
    private String parentMetaEntityId;

    private Database(Builder builder) {
        this.comment = builder.comment;
        this.createTime = builder.createTime;
        this.id = builder.id;
        this.locationUri = builder.locationUri;
        this.modifyTime = builder.modifyTime;
        this.name = builder.name;
        this.parentMetaEntityId = builder.parentMetaEntityId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Database create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return comment
     */
    public String getComment() {
        return this.comment;
    }

    /**
     * @return createTime
     */
    public Long getCreateTime() {
        return this.createTime;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return locationUri
     */
    public String getLocationUri() {
        return this.locationUri;
    }

    /**
     * @return modifyTime
     */
    public Long getModifyTime() {
        return this.modifyTime;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return parentMetaEntityId
     */
    public String getParentMetaEntityId() {
        return this.parentMetaEntityId;
    }

    public static final class Builder {
        private String comment; 
        private Long createTime; 
        private String id; 
        private String locationUri; 
        private Long modifyTime; 
        private String name; 
        private String parentMetaEntityId; 

        private Builder() {
        } 

        private Builder(Database model) {
            this.comment = model.comment;
            this.createTime = model.createTime;
            this.id = model.id;
            this.locationUri = model.locationUri;
            this.modifyTime = model.modifyTime;
            this.name = model.name;
            this.parentMetaEntityId = model.parentMetaEntityId;
        } 

        /**
         * <p>The comments.</p>
         * 
         * <strong>example:</strong>
         * <p>test comment</p>
         */
        public Builder comment(String comment) {
            this.comment = comment;
            return this;
        }

        /**
         * <p>The creation time. This value is a UNIX timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1736852168000</p>
         */
        public Builder createTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The database ID. For more information, see <a href="https://help.aliyun.com/document_detail/2880092.html">Concepts related to metadata entities</a>.</p>
         * <p>The common format of this parameter is <code>${Entity type}:${Instance ID or escaped URL}:${Catalog identifier}:${Database name}</code>. If a level does not exist, specify an empty string as a placeholder.</p>
         * <blockquote>
         * <p> For StarRocks data sources, specify a catalog name at the Catalog identifier level. For DLF data sources, specify a catalog ID at the Catalog identifier level. Other types of data sources do not support the Catalog identifier level. You can specify an empty string as a placeholder.</p>
         * </blockquote>
         * <p>You can configure this parameter in one of the following formats based on your data source type:</p>
         * <p><code>dlf-database::catalog_id:database_name</code></p>
         * <p><code>holo-database:instance_id::database_name</code></p>
         * <p><code>mysql-database:(instance_id|encoded_jdbc_url)::database_name</code></p>
         * <blockquote>
         * <p><br><code>catalog_id</code>: the ID of a DLF catalog.<br><code>instance_id</code>: the ID of an instance. If the related data source is added to DataWorks in Alibaba Cloud instance mode, you must configure this parameter.<br><code>encoded_jdbc_url</code>: the JDBC connection string that is URL-encoded. If the related data source is added to DataWorks in connection string mode, you must configure this parameter.<br><code>database_name</code>: the name of a database.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>holo-database:h-xxxx::test_db</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The uniform resource identifier (URI) of the storage location.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://test-bucket/test_db</p>
         */
        public Builder locationUri(String locationUri) {
            this.locationUri = locationUri;
            return this;
        }

        /**
         * <p>The update time. This value is a UNIX timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1736852168000</p>
         */
        public Builder modifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }

        /**
         * <p>The database name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_db</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The parent entity ID. For more information, see <a href="https://help.aliyun.com/document_detail/2880092.html">Concepts related to metadata entities</a>.</p>
         * <p>You can call the ListCrawlerTypes operation to query the parent entity types.</p>
         * <ul>
         * <li>If the parent entity is a catalog, you can configure the <code>ParentMetaEntityId</code> parameter by referring to the <code>Catalog</code> topic.</li>
         * <li>If the parent entity is a metadata crawler, you can configure the <code>ParentMetaEntityId</code> parameter in the <code>${Crawler type}:${Instance ID or escaped URL}</code> format.</li>
         * </ul>
         * <p>You can configure the ParentMetaEntityId parameter in one of the following formats based on your data source type:</p>
         * <p><code>dlf-catalog::catalog_id</code></p>
         * <p><code>holo:instance_id</code></p>
         * <p><code>mysql:(instance_id|encoded_jdbc_url)</code></p>
         * <blockquote>
         * <p><br><code>catalog_id</code>: the ID of a DLF catalog.<br><code>instance_id</code>: the ID of an instance. If the related data source is added to DataWorks in Alibaba Cloud instance mode, you must configure this parameter.<br><code>encoded_jdbc_url</code>: the JDBC connection string that is URL-encoded. If the related data source is added to DataWorks in connection string mode, you must configure this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>holo:h-xxxx</p>
         */
        public Builder parentMetaEntityId(String parentMetaEntityId) {
            this.parentMetaEntityId = parentMetaEntityId;
            return this;
        }

        public Database build() {
            return new Database(this);
        } 

    } 

}
