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
 * {@link BatchGetDataSourceTablesResponseBody} extends {@link TeaModel}
 *
 * <p>BatchGetDataSourceTablesResponseBody</p>
 */
public class BatchGetDataSourceTablesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DataSourceTables")
    private java.util.List<DataSourceTables> dataSourceTables;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private BatchGetDataSourceTablesResponseBody(Builder builder) {
        this.dataSourceTables = builder.dataSourceTables;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchGetDataSourceTablesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataSourceTables
     */
    public java.util.List<DataSourceTables> getDataSourceTables() {
        return this.dataSourceTables;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<DataSourceTables> dataSourceTables; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(BatchGetDataSourceTablesResponseBody model) {
            this.dataSourceTables = model.dataSourceTables;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of tables in the data source.</p>
         */
        public Builder dataSourceTables(java.util.List<DataSourceTables> dataSourceTables) {
            this.dataSourceTables = dataSourceTables;
            return this;
        }

        /**
         * <p>The ID of the request. You can use the ID to locate logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>E6F0DBDD-5AD****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public BatchGetDataSourceTablesResponseBody build() {
            return new BatchGetDataSourceTablesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link BatchGetDataSourceTablesResponseBody} extends {@link TeaModel}
     *
     * <p>BatchGetDataSourceTablesResponseBody</p>
     */
    public static class Columns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Nullable")
        private Boolean nullable;

        @com.aliyun.core.annotation.NameInMap("PartitionKey")
        private Boolean partitionKey;

        @com.aliyun.core.annotation.NameInMap("PrimaryKey")
        private Boolean primaryKey;

        private Columns(Builder builder) {
            this.comment = builder.comment;
            this.dataType = builder.dataType;
            this.name = builder.name;
            this.nullable = builder.nullable;
            this.partitionKey = builder.partitionKey;
            this.primaryKey = builder.primaryKey;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Columns create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return nullable
         */
        public Boolean getNullable() {
            return this.nullable;
        }

        /**
         * @return partitionKey
         */
        public Boolean getPartitionKey() {
            return this.partitionKey;
        }

        /**
         * @return primaryKey
         */
        public Boolean getPrimaryKey() {
            return this.primaryKey;
        }

        public static final class Builder {
            private String comment; 
            private String dataType; 
            private String name; 
            private Boolean nullable; 
            private Boolean partitionKey; 
            private Boolean primaryKey; 

            private Builder() {
            } 

            private Builder(Columns model) {
                this.comment = model.comment;
                this.dataType = model.dataType;
                this.name = model.name;
                this.nullable = model.nullable;
                this.partitionKey = model.partitionKey;
                this.primaryKey = model.primaryKey;
            } 

            /**
             * <p>The comment of the column.</p>
             * 
             * <strong>example:</strong>
             * <p>unique id</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The data type of the column.</p>
             * 
             * <strong>example:</strong>
             * <p>bigint</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>The name of the column.</p>
             * 
             * <strong>example:</strong>
             * <p>id</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Indicates whether the column is nullable.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder nullable(Boolean nullable) {
                this.nullable = nullable;
                return this;
            }

            /**
             * <p>Indicates whether the column is a partition key column. Valid values:</p>
             * <ul>
             * <li>true: Yes.</li>
             * <li>false: No.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder partitionKey(Boolean partitionKey) {
                this.partitionKey = partitionKey;
                return this;
            }

            /**
             * <p>Indicates whether the column is a primary key column. Valid values:</p>
             * <ul>
             * <li>true: Yes.</li>
             * <li>false: No.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder primaryKey(Boolean primaryKey) {
                this.primaryKey = primaryKey;
                return this;
            }

            public Columns build() {
                return new Columns(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchGetDataSourceTablesResponseBody} extends {@link TeaModel}
     *
     * <p>BatchGetDataSourceTablesResponseBody</p>
     */
    public static class Properties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Properties(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Properties create() {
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

            private Builder(Properties model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The name of the property.</p>
             * 
             * <strong>example:</strong>
             * <p>key1</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the property.</p>
             * 
             * <strong>example:</strong>
             * <p>value1</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Properties build() {
                return new Properties(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchGetDataSourceTablesResponseBody} extends {@link TeaModel}
     *
     * <p>BatchGetDataSourceTablesResponseBody</p>
     */
    public static class DataSourceTables extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Columns")
        private java.util.List<Columns> columns;

        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("Database")
        private String database;

        @com.aliyun.core.annotation.NameInMap("Exist")
        private String exist;

        @com.aliyun.core.annotation.NameInMap("Properties")
        private java.util.List<Properties> properties;

        @com.aliyun.core.annotation.NameInMap("Schema")
        private String schema;

        @com.aliyun.core.annotation.NameInMap("Table")
        private String table;

        private DataSourceTables(Builder builder) {
            this.columns = builder.columns;
            this.comment = builder.comment;
            this.database = builder.database;
            this.exist = builder.exist;
            this.properties = builder.properties;
            this.schema = builder.schema;
            this.table = builder.table;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataSourceTables create() {
            return builder().build();
        }

        /**
         * @return columns
         */
        public java.util.List<Columns> getColumns() {
            return this.columns;
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return database
         */
        public String getDatabase() {
            return this.database;
        }

        /**
         * @return exist
         */
        public String getExist() {
            return this.exist;
        }

        /**
         * @return properties
         */
        public java.util.List<Properties> getProperties() {
            return this.properties;
        }

        /**
         * @return schema
         */
        public String getSchema() {
            return this.schema;
        }

        /**
         * @return table
         */
        public String getTable() {
            return this.table;
        }

        public static final class Builder {
            private java.util.List<Columns> columns; 
            private String comment; 
            private String database; 
            private String exist; 
            private java.util.List<Properties> properties; 
            private String schema; 
            private String table; 

            private Builder() {
            } 

            private Builder(DataSourceTables model) {
                this.columns = model.columns;
                this.comment = model.comment;
                this.database = model.database;
                this.exist = model.exist;
                this.properties = model.properties;
                this.schema = model.schema;
                this.table = model.table;
            } 

            /**
             * <p>The column information.</p>
             */
            public Builder columns(java.util.List<Columns> columns) {
                this.columns = columns;
                return this;
            }

            /**
             * <p>The comment of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>table for testing</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The name of the database.</p>
             * 
             * <strong>example:</strong>
             * <p>test_db_1</p>
             */
            public Builder database(String database) {
                this.database = database;
                return this;
            }

            /**
             * <p>Indicates whether the table exists. Valid values:</p>
             * <ul>
             * <li>true: The table exists.</li>
             * <li>false: The table does not exist.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder exist(String exist) {
                this.exist = exist;
                return this;
            }

            /**
             * <p>The properties of the table.</p>
             */
            public Builder properties(java.util.List<Properties> properties) {
                this.properties = properties;
                return this;
            }

            /**
             * <p>The name of the schema.</p>
             * 
             * <strong>example:</strong>
             * <p>test_schema_1</p>
             */
            public Builder schema(String schema) {
                this.schema = schema;
                return this;
            }

            /**
             * <p>The name of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>test_table_1</p>
             */
            public Builder table(String table) {
                this.table = table;
                return this;
            }

            public DataSourceTables build() {
                return new DataSourceTables(this);
            } 

        } 

    }
}
