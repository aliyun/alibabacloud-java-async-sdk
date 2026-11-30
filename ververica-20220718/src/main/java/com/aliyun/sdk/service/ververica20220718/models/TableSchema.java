// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link TableSchema} extends {@link TeaModel}
 *
 * <p>TableSchema</p>
 */
public class TableSchema extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("collectSinkOperatorId")
    private String collectSinkOperatorId;

    @com.aliyun.core.annotation.NameInMap("schema")
    private Schema schema;

    @com.aliyun.core.annotation.NameInMap("tableName")
    private String tableName;

    private TableSchema(Builder builder) {
        this.collectSinkOperatorId = builder.collectSinkOperatorId;
        this.schema = builder.schema;
        this.tableName = builder.tableName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TableSchema create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return collectSinkOperatorId
     */
    public String getCollectSinkOperatorId() {
        return this.collectSinkOperatorId;
    }

    /**
     * @return schema
     */
    public Schema getSchema() {
        return this.schema;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    public static final class Builder {
        private String collectSinkOperatorId; 
        private Schema schema; 
        private String tableName; 

        private Builder() {
        } 

        private Builder(TableSchema model) {
            this.collectSinkOperatorId = model.collectSinkOperatorId;
            this.schema = model.schema;
            this.tableName = model.tableName;
        } 

        /**
         * <p>The ID of the collection operator corresponding to the result table.</p>
         * 
         * <strong>example:</strong>
         * <p>7b9d2965-0716-46d3-b0c2-673e245943a2</p>
         */
        public Builder collectSinkOperatorId(String collectSinkOperatorId) {
            this.collectSinkOperatorId = collectSinkOperatorId;
            return this;
        }

        /**
         * <p>The structural information of the result table, such as columns and data types.</p>
         */
        public Builder schema(Schema schema) {
            this.schema = schema;
            return this;
        }

        /**
         * <p>The name of the result table.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
            return this;
        }

        public TableSchema build() {
            return new TableSchema(this);
        } 

    } 

}
