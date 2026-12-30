// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link GetLineageLogicalObjectResponseBody} extends {@link TeaModel}
 *
 * <p>GetLineageLogicalObjectResponseBody</p>
 */
public class GetLineageLogicalObjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetLineageLogicalObjectResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLineageLogicalObjectResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetLineageLogicalObjectResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The current logical information of the lineage object. If no matching metadata is found, only the object type is returned and the other names are left empty.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetLineageLogicalObjectResponseBody build() {
            return new GetLineageLogicalObjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetLineageLogicalObjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetLineageLogicalObjectResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Catalog")
        private String catalog;

        @com.aliyun.core.annotation.NameInMap("Column")
        private String column;

        @com.aliyun.core.annotation.NameInMap("ObjectType")
        private String objectType;

        @com.aliyun.core.annotation.NameInMap("Schema")
        private String schema;

        @com.aliyun.core.annotation.NameInMap("Table")
        private String table;

        private Data(Builder builder) {
            this.catalog = builder.catalog;
            this.column = builder.column;
            this.objectType = builder.objectType;
            this.schema = builder.schema;
            this.table = builder.table;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return catalog
         */
        public String getCatalog() {
            return this.catalog;
        }

        /**
         * @return column
         */
        public String getColumn() {
            return this.column;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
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
            private String catalog; 
            private String column; 
            private String objectType; 
            private String schema; 
            private String table; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.catalog = model.catalog;
                this.column = model.column;
                this.objectType = model.objectType;
                this.schema = model.schema;
                this.table = model.table;
            } 

            /**
             * <p>The name of the catalog to which the object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>adb</p>
             */
            public Builder catalog(String catalog) {
                this.catalog = catalog;
                return this;
            }

            /**
             * <p>The logical name of the column. This field is empty when a table or view is queried.</p>
             * 
             * <strong>example:</strong>
             * <p>order_id</p>
             */
            public Builder column(String column) {
                this.column = column;
                return this;
            }

            /**
             * <p>The object type. A value of TABLE indicates a table, TABLE_COLUMN indicates a column in a table, VIEW indicates a view, and VIEW_COLUMN indicates a column in a view.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE_COLUMN</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>The name of the database to which the object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>sales</p>
             */
            public Builder schema(String schema) {
                this.schema = schema;
                return this;
            }

            /**
             * <p>The name of the table or view that corresponds to the object.</p>
             * 
             * <strong>example:</strong>
             * <p>orders</p>
             */
            public Builder table(String table) {
                this.table = table;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
