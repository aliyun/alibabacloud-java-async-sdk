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
 * {@link Table} extends {@link TeaModel}
 *
 * <p>Table</p>
 */
public class Table extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BusinessMetadata")
    private BusinessMetadata businessMetadata;

    @com.aliyun.core.annotation.NameInMap("Comment")
    private String comment;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("ModifyTime")
    private Long modifyTime;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("ParentMetaEntityId")
    private String parentMetaEntityId;

    @com.aliyun.core.annotation.NameInMap("PartitionKeys")
    private java.util.List<String> partitionKeys;

    @com.aliyun.core.annotation.NameInMap("StatisticsInfos")
    private java.util.Map<String, String> statisticsInfos;

    @com.aliyun.core.annotation.NameInMap("TableType")
    private String tableType;

    @com.aliyun.core.annotation.NameInMap("TechnicalMetadata")
    private TechnicalMetadata technicalMetadata;

    private Table(Builder builder) {
        this.businessMetadata = builder.businessMetadata;
        this.comment = builder.comment;
        this.createTime = builder.createTime;
        this.id = builder.id;
        this.modifyTime = builder.modifyTime;
        this.name = builder.name;
        this.parentMetaEntityId = builder.parentMetaEntityId;
        this.partitionKeys = builder.partitionKeys;
        this.statisticsInfos = builder.statisticsInfos;
        this.tableType = builder.tableType;
        this.technicalMetadata = builder.technicalMetadata;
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
     * @return businessMetadata
     */
    public BusinessMetadata getBusinessMetadata() {
        return this.businessMetadata;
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

    /**
     * @return partitionKeys
     */
    public java.util.List<String> getPartitionKeys() {
        return this.partitionKeys;
    }

    /**
     * @return statisticsInfos
     */
    public java.util.Map<String, String> getStatisticsInfos() {
        return this.statisticsInfos;
    }

    /**
     * @return tableType
     */
    public String getTableType() {
        return this.tableType;
    }

    /**
     * @return technicalMetadata
     */
    public TechnicalMetadata getTechnicalMetadata() {
        return this.technicalMetadata;
    }

    public static final class Builder {
        private BusinessMetadata businessMetadata; 
        private String comment; 
        private Long createTime; 
        private String id; 
        private Long modifyTime; 
        private String name; 
        private String parentMetaEntityId; 
        private java.util.List<String> partitionKeys; 
        private java.util.Map<String, String> statisticsInfos; 
        private String tableType; 
        private TechnicalMetadata technicalMetadata; 

        private Builder() {
        } 

        private Builder(Table model) {
            this.businessMetadata = model.businessMetadata;
            this.comment = model.comment;
            this.createTime = model.createTime;
            this.id = model.id;
            this.modifyTime = model.modifyTime;
            this.name = model.name;
            this.parentMetaEntityId = model.parentMetaEntityId;
            this.partitionKeys = model.partitionKeys;
            this.statisticsInfos = model.statisticsInfos;
            this.tableType = model.tableType;
            this.technicalMetadata = model.technicalMetadata;
        } 

        /**
         * <p>The information about the business metadata that is related to DataWorks, including the usage notes, tags, categories, ancestor tasks, and extended information.</p>
         */
        public Builder businessMetadata(BusinessMetadata businessMetadata) {
            this.businessMetadata = businessMetadata;
            return this;
        }

        /**
         * <p>The comments.</p>
         * 
         * <strong>example:</strong>
         * <p>测试表</p>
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
         * <p>The table ID. For more information, see <a href="https://help.aliyun.com/document_detail/2880092.html">Concepts related to metadata entities</a>.</p>
         * <p>The common format of this parameter is <code>${Entity type}:${Instance ID or escaped URL}:${Catalog identifier}:${Database name}:${Schema name}:${Table name}</code>. If a level does not exist, specify an empty string as a placeholder.</p>
         * <blockquote>
         * <p> For MaxCompute and DLF tables, specify an empty string at the Instance ID level as a placeholder. For MaxCompute tables, specify a MaxCompute project name at the Database name level. If the three-layer model is enabled for your MaxCompute project, you must specify a schema name at the Schema name level. Otherwise, you can specify an empty string at the Schema name level as a placeholder.</p>
         * </blockquote>
         * <blockquote>
         * <p> For StarRocks tables, specify a catalog name at the Catalog identifier level. For DLF tables, specify a catalog ID at the Catalog identifier level. Other types of tables do not support the Catalog identifier level, and you can specify an empty string as a placeholder.</p>
         * </blockquote>
         * <p>You can configure this parameter in one of the following formats based on your table type:</p>
         * <p><code>maxcompute-table:::project_name:[schema_name]:table_name</code></p>
         * <p><code>dlf-table::catalog_id:database_name::table_name</code></p>
         * <p><code>hms-table:instance_id::database_name::table_name</code></p>
         * <p><code>holo-table:instance_id::database_name:schema_name:table_name</code></p>
         * <p><code>mysql-table:(instance_id|encoded_jdbc_url)::database_name::table_name</code></p>
         * <blockquote>
         * <p><br><code>instance_id</code>: the ID of an instance. If the related data source is added to DataWorks in Alibaba Cloud instance mode, you must configure this parameter.<br><code>encoded_jdbc_url</code>: the JDBC connection string that is URL-encoded. If the related data source is added to DataWorks in connection string mode, you must configure this parameter.<br><code>catalog_id</code>: the ID of a DLF catalog.<br><code>project_name</code>: the name of a MaxCompute project.<br><code>database_name</code>: the name of a database.<br><code>schema_name</code>: the name of a schema. For a MaxCompute table, this parameter is required only if the three-layer model is enabled for the MaxCompute project to which the table belongs. If the schema feature is not enabled for the MaxCompute project, specify an empty string for this parameter as a placeholder.<br><code>table_name</code>: the name of a table.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>maxcompute-table:123456XXX::test_project::test_tbl
         * dlf-table:123456XXX:test_catalog:test_db::test_tbl
         * hms-table:c-abc123xxx::test_db::test_tbl
         * holo-table:h-abc123xxx::test_db:test_schema:test_tbl</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The modification time. This value is a UNIX timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1736852168000</p>
         */
        public Builder modifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }

        /**
         * <p>The table name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_tbl</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of a parent metadata entity. For more information, see <a href="https://help.aliyun.com/document_detail/2880092.html">Concepts related to metadata entities</a>.</p>
         * <ul>
         * <li>For data source types that support schemas, such as <code>MaxCompute, Hologres, PostgreSQL, SQL Server, HybridDB for PostgreSQL, and Oracle</code>, the <code>ParentMetaEntityId</code> parameter specifies the schema of the database to which the table belongs. In this case, the common format of this parameter is <code>${Entity type}:${Instance ID or escaped URL}:${Catalog identifier}:${Database name}:${Schema name}</code>. If a level does not exist, leave the level empty. For a MaxCompute data table, you must make sure that the three-layer model is enabled for the MaxCompute project to which the table belongs.</li>
         * <li>For other data source types that do not support schemas, the <code>ParentMetaEntityId</code> parameter specifies the database to which the table belongs. In this case, the common format of this parameter is <code>${Entity type}:${Instance ID or escaped URL}:${Catalog identifier}:${Database name}</code>. If a level does not exist, leave the level empty.</li>
         * </ul>
         * <blockquote>
         * <p> For MaxCompute and DLF tables, specify an empty string at the Instance ID level as a placeholder. For MaxCompute tables, specify a MaxCompute project name at the Database name level.</p>
         * </blockquote>
         * <blockquote>
         * <p> For StarRocks tables, specify a catalog name at the Catalog identifier level. For DLF tables, specify a catalog ID at the Catalog identifier level. Other types of tables do not support the Catalog identifier level, and you can specify an empty string as a placeholder.</p>
         * </blockquote>
         * <p>You can configure this parameter in one of the following formats based on your table type:</p>
         * <p><code>maxcompute-project:::project_name</code></p>
         * <p><code>maxcompute-schema:::project_name:schema_name</code> (Three-layer model enabled for the MaxCompute project)</p>
         * <p><code>dlf-database::catalog_id:database_name</code></p>
         * <p><code>hms-database:instance_id::database_name</code></p>
         * <p><code>holo-schema:instance_id::database_name:schema_name</code></p>
         * <p><code>mysql-database:(instance_id|encoded_jdbc_url)::database_name</code></p>
         * <blockquote>
         * <p><br><code>instance_id</code>: the ID of an instance. If the related data source is added to DataWorks in Alibaba Cloud instance mode, you must configure this parameter.<br><code>encoded_jdbc_url</code>: the JDBC connection string that is URL-encoded. If the related data source is added to DataWorks in connection string mode, you must configure this parameter.<br><code>catalog_id</code>: the ID of a DLF catalog.<br><code>project_name</code>: the name of a MaxCompute project.<br><code>database_name</code>: the name of a database.<br><code>schema_name</code>: the name of a schema.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>maxcompute-schema:123456XXX::test_project_with_schema:default
         * maxcompute-project:123456XXX::test_project_without_schema
         * dlf-database:123456XXX:test_catalog:test_db
         * hms-database:c-abc123xxx::test_db
         * holo-schema:h-abc123xxx::test_db:test_schema</p>
         */
        public Builder parentMetaEntityId(String parentMetaEntityId) {
            this.parentMetaEntityId = parentMetaEntityId;
            return this;
        }

        /**
         * <p>The partition keys. If the table is a non-partitioned table, leave this parameter empty.</p>
         */
        public Builder partitionKeys(java.util.List<String> partitionKeys) {
            this.partitionKeys = partitionKeys;
            return this;
        }

        /**
         * StatisticsInfos.
         */
        public Builder statisticsInfos(java.util.Map<String, String> statisticsInfos) {
            this.statisticsInfos = statisticsInfos;
            return this;
        }

        /**
         * <p>The table type. The value of this parameter is related to the type of metadata crawler.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        public Builder tableType(String tableType) {
            this.tableType = tableType;
            return this;
        }

        /**
         * <p>The technical metadata.</p>
         */
        public Builder technicalMetadata(TechnicalMetadata technicalMetadata) {
            this.technicalMetadata = technicalMetadata;
            return this;
        }

        public Table build() {
            return new Table(this);
        } 

    } 

    /**
     * 
     * {@link Table} extends {@link TeaModel}
     *
     * <p>Table</p>
     */
    public static class Categories extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("ParentId")
        private String parentId;

        private Categories(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
            this.parentId = builder.parentId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Categories create() {
            return builder().build();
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
         * @return parentId
         */
        public String getParentId() {
            return this.parentId;
        }

        public static final class Builder {
            private String id; 
            private String name; 
            private String parentId; 

            private Builder() {
            } 

            private Builder(Categories model) {
                this.id = model.id;
                this.name = model.name;
                this.parentId = model.parentId;
            } 

            /**
             * <p>The category ID.</p>
             * 
             * <strong>example:</strong>
             * <p>CATEGORY.456</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The category name.</p>
             * 
             * <strong>example:</strong>
             * <p>测试类目</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The parent category ID. You can leave this parameter empty.</p>
             * 
             * <strong>example:</strong>
             * <p>CATEGORY.123</p>
             */
            public Builder parentId(String parentId) {
                this.parentId = parentId;
                return this;
            }

            public Categories build() {
                return new Categories(this);
            } 

        } 

    }
    /**
     * 
     * {@link Table} extends {@link TeaModel}
     *
     * <p>Table</p>
     */
    public static class Extension extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnvType")
        private String envType;

        @com.aliyun.core.annotation.NameInMap("FavorCount")
        private Long favorCount;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("ReadCount")
        private Long readCount;

        @com.aliyun.core.annotation.NameInMap("ViewCount")
        private Long viewCount;

        private Extension(Builder builder) {
            this.envType = builder.envType;
            this.favorCount = builder.favorCount;
            this.projectId = builder.projectId;
            this.readCount = builder.readCount;
            this.viewCount = builder.viewCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Extension create() {
            return builder().build();
        }

        /**
         * @return envType
         */
        public String getEnvType() {
            return this.envType;
        }

        /**
         * @return favorCount
         */
        public Long getFavorCount() {
            return this.favorCount;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return readCount
         */
        public Long getReadCount() {
            return this.readCount;
        }

        /**
         * @return viewCount
         */
        public Long getViewCount() {
            return this.viewCount;
        }

        public static final class Builder {
            private String envType; 
            private Long favorCount; 
            private Long projectId; 
            private Long readCount; 
            private Long viewCount; 

            private Builder() {
            } 

            private Builder(Extension model) {
                this.envType = model.envType;
                this.favorCount = model.favorCount;
                this.projectId = model.projectId;
                this.readCount = model.readCount;
                this.viewCount = model.viewCount;
            } 

            /**
             * <p>The type of the environment. Valid values:</p>
             * <ul>
             * <li>Prod</li>
             * <li>Dev</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Dev</p>
             */
            public Builder envType(String envType) {
                this.envType = envType;
                return this;
            }

            /**
             * <p>The number of times the table is added to favorites.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder favorCount(Long favorCount) {
                this.favorCount = favorCount;
                return this;
            }

            /**
             * <p>The DataWorks workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>234</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The number of times the table is read.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder readCount(Long readCount) {
                this.readCount = readCount;
                return this;
            }

            /**
             * <p>The number of times the table is viewed.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder viewCount(Long viewCount) {
                this.viewCount = viewCount;
                return this;
            }

            public Extension build() {
                return new Extension(this);
            } 

        } 

    }
    /**
     * 
     * {@link Table} extends {@link TeaModel}
     *
     * <p>Table</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key. You cannot leave this parameter empty.</p>
             * 
             * <strong>example:</strong>
             * <p>tag_key</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value. You can leave this parameter empty.</p>
             * 
             * <strong>example:</strong>
             * <p>tag_value</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link Table} extends {@link TeaModel}
     *
     * <p>Table</p>
     */
    public static class UpstreamTasks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private UpstreamTasks(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpstreamTasks create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long id; 
            private String name; 

            private Builder() {
            } 

            private Builder(UpstreamTasks model) {
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The ancestor task ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ancestor task name.</p>
             * 
             * <strong>example:</strong>
             * <p>test_task</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public UpstreamTasks build() {
                return new UpstreamTasks(this);
            } 

        } 

    }
    /**
     * 
     * {@link Table} extends {@link TeaModel}
     *
     * <p>Table</p>
     */
    public static class BusinessMetadata extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Categories")
        private java.util.List<java.util.List<Categories>> categories;

        @com.aliyun.core.annotation.NameInMap("CustomAttributes")
        private java.util.Map<String, java.util.List<String>> customAttributes;

        @com.aliyun.core.annotation.NameInMap("Extension")
        private Extension extension;

        @com.aliyun.core.annotation.NameInMap("Readme")
        private String readme;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<Tags> tags;

        @com.aliyun.core.annotation.NameInMap("UpstreamTasks")
        private java.util.List<UpstreamTasks> upstreamTasks;

        private BusinessMetadata(Builder builder) {
            this.categories = builder.categories;
            this.customAttributes = builder.customAttributes;
            this.extension = builder.extension;
            this.readme = builder.readme;
            this.tags = builder.tags;
            this.upstreamTasks = builder.upstreamTasks;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BusinessMetadata create() {
            return builder().build();
        }

        /**
         * @return categories
         */
        public java.util.List<java.util.List<Categories>> getCategories() {
            return this.categories;
        }

        /**
         * @return customAttributes
         */
        public java.util.Map<String, java.util.List<String>> getCustomAttributes() {
            return this.customAttributes;
        }

        /**
         * @return extension
         */
        public Extension getExtension() {
            return this.extension;
        }

        /**
         * @return readme
         */
        public String getReadme() {
            return this.readme;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        /**
         * @return upstreamTasks
         */
        public java.util.List<UpstreamTasks> getUpstreamTasks() {
            return this.upstreamTasks;
        }

        public static final class Builder {
            private java.util.List<java.util.List<Categories>> categories; 
            private java.util.Map<String, java.util.List<String>> customAttributes; 
            private Extension extension; 
            private String readme; 
            private java.util.List<Tags> tags; 
            private java.util.List<UpstreamTasks> upstreamTasks; 

            private Builder() {
            } 

            private Builder(BusinessMetadata model) {
                this.categories = model.categories;
                this.customAttributes = model.customAttributes;
                this.extension = model.extension;
                this.readme = model.readme;
                this.tags = model.tags;
                this.upstreamTasks = model.upstreamTasks;
            } 

            /**
             * <p>The categories.</p>
             */
            public Builder categories(java.util.List<java.util.List<Categories>> categories) {
                this.categories = categories;
                return this;
            }

            /**
             * CustomAttributes.
             */
            public Builder customAttributes(java.util.Map<String, java.util.List<String>> customAttributes) {
                this.customAttributes = customAttributes;
                return this;
            }

            /**
             * <p>The extended information. Only MaxCompute tables supports this parameter.</p>
             */
            public Builder extension(Extension extension) {
                this.extension = extension;
                return this;
            }

            /**
             * <p>The usage notes.</p>
             * 
             * <strong>example:</strong>
             * <h2>使用说明</h2>
             */
            public Builder readme(String readme) {
                this.readme = readme;
                return this;
            }

            /**
             * <p>The tags.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The ancestor tasks.</p>
             */
            public Builder upstreamTasks(java.util.List<UpstreamTasks> upstreamTasks) {
                this.upstreamTasks = upstreamTasks;
                return this;
            }

            public BusinessMetadata build() {
                return new BusinessMetadata(this);
            } 

        } 

    }
    /**
     * 
     * {@link Table} extends {@link TeaModel}
     *
     * <p>Table</p>
     */
    public static class TechnicalMetadata extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Compressed")
        private Boolean compressed;

        @com.aliyun.core.annotation.NameInMap("InputFormat")
        private String inputFormat;

        @com.aliyun.core.annotation.NameInMap("Location")
        private String location;

        @com.aliyun.core.annotation.NameInMap("OutputFormat")
        private String outputFormat;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("Parameters")
        private java.util.Map<String, String> parameters;

        @com.aliyun.core.annotation.NameInMap("SerializationLibrary")
        private String serializationLibrary;

        private TechnicalMetadata(Builder builder) {
            this.compressed = builder.compressed;
            this.inputFormat = builder.inputFormat;
            this.location = builder.location;
            this.outputFormat = builder.outputFormat;
            this.owner = builder.owner;
            this.parameters = builder.parameters;
            this.serializationLibrary = builder.serializationLibrary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TechnicalMetadata create() {
            return builder().build();
        }

        /**
         * @return compressed
         */
        public Boolean getCompressed() {
            return this.compressed;
        }

        /**
         * @return inputFormat
         */
        public String getInputFormat() {
            return this.inputFormat;
        }

        /**
         * @return location
         */
        public String getLocation() {
            return this.location;
        }

        /**
         * @return outputFormat
         */
        public String getOutputFormat() {
            return this.outputFormat;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return parameters
         */
        public java.util.Map<String, String> getParameters() {
            return this.parameters;
        }

        /**
         * @return serializationLibrary
         */
        public String getSerializationLibrary() {
            return this.serializationLibrary;
        }

        public static final class Builder {
            private Boolean compressed; 
            private String inputFormat; 
            private String location; 
            private String outputFormat; 
            private String owner; 
            private java.util.Map<String, String> parameters; 
            private String serializationLibrary; 

            private Builder() {
            } 

            private Builder(TechnicalMetadata model) {
                this.compressed = model.compressed;
                this.inputFormat = model.inputFormat;
                this.location = model.location;
                this.outputFormat = model.outputFormat;
                this.owner = model.owner;
                this.parameters = model.parameters;
                this.serializationLibrary = model.serializationLibrary;
            } 

            /**
             * <p>Specifies whether the table is a compressed table. Valid values: true and false.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder compressed(Boolean compressed) {
                this.compressed = compressed;
                return this;
            }

            /**
             * <p>The input format.</p>
             * 
             * <strong>example:</strong>
             * <p>org.apache.hadoop.hive.ql.io.parquet.MapredParquetInputFormat</p>
             */
            public Builder inputFormat(String inputFormat) {
                this.inputFormat = inputFormat;
                return this;
            }

            /**
             * <p>The storage location of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://test-bucket/test_tbl</p>
             */
            public Builder location(String location) {
                this.location = location;
                return this;
            }

            /**
             * <p>The output format.</p>
             * 
             * <strong>example:</strong>
             * <p>org.apache.hadoop.hive.ql.io.parquet.MapredParquetOutputFormat</p>
             */
            public Builder outputFormat(String outputFormat) {
                this.outputFormat = outputFormat;
                return this;
            }

            /**
             * <p>The table owner.</p>
             * 
             * <strong>example:</strong>
             * <p>test_user</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The information about parameters.</p>
             */
            public Builder parameters(java.util.Map<String, String> parameters) {
                this.parameters = parameters;
                return this;
            }

            /**
             * <p>The implementation class of SerDe.</p>
             * 
             * <strong>example:</strong>
             * <p>org.apache.hadoop.hive.ql.io.parquet.serde.ParquetHiveSerDe</p>
             */
            public Builder serializationLibrary(String serializationLibrary) {
                this.serializationLibrary = serializationLibrary;
                return this;
            }

            public TechnicalMetadata build() {
                return new TechnicalMetadata(this);
            } 

        } 

    }
}
