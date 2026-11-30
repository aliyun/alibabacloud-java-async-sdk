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
 * {@link TableResult} extends {@link TeaModel}
 *
 * <p>TableResult</p>
 */
public class TableResult extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("collectSinkOperatorId")
    private String collectSinkOperatorId;

    @com.aliyun.core.annotation.NameInMap("rowUpdates")
    private java.util.List<RowUpdate> rowUpdates;

    @com.aliyun.core.annotation.NameInMap("tableName")
    private String tableName;

    private TableResult(Builder builder) {
        this.collectSinkOperatorId = builder.collectSinkOperatorId;
        this.rowUpdates = builder.rowUpdates;
        this.tableName = builder.tableName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TableResult create() {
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
     * @return rowUpdates
     */
    public java.util.List<RowUpdate> getRowUpdates() {
        return this.rowUpdates;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    public static final class Builder {
        private String collectSinkOperatorId; 
        private java.util.List<RowUpdate> rowUpdates; 
        private String tableName; 

        private Builder() {
        } 

        private Builder(TableResult model) {
            this.collectSinkOperatorId = model.collectSinkOperatorId;
            this.rowUpdates = model.rowUpdates;
            this.tableName = model.tableName;
        } 

        /**
         * <p>The ID of the collect sink operator corresponding to the result table.</p>
         * 
         * <strong>example:</strong>
         * <p>7b9d2965-0716-46d3-b0c2-673e245943a2</p>
         */
        public Builder collectSinkOperatorId(String collectSinkOperatorId) {
            this.collectSinkOperatorId = collectSinkOperatorId;
            return this;
        }

        /**
         * <p>The change information for each row in the result table.</p>
         */
        public Builder rowUpdates(java.util.List<RowUpdate> rowUpdates) {
            this.rowUpdates = rowUpdates;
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

        public TableResult build() {
            return new TableResult(this);
        } 

    } 

}
