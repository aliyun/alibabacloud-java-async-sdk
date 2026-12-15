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
 * {@link Permission} extends {@link TeaModel}
 *
 * <p>Permission</p>
 */
public class Permission extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("access")
    private String access;

    @com.aliyun.core.annotation.NameInMap("columnMasking")
    private java.util.Map<String, ColumnMask> columnMasking;

    @com.aliyun.core.annotation.NameInMap("columns")
    private Columns columns;

    @com.aliyun.core.annotation.NameInMap("database")
    private String database;

    @com.aliyun.core.annotation.NameInMap("expireTime")
    private String expireTime;

    @com.aliyun.core.annotation.NameInMap("function")
    private String function;

    @com.aliyun.core.annotation.NameInMap("principal")
    private String principal;

    @com.aliyun.core.annotation.NameInMap("resourceType")
    private String resourceType;

    @com.aliyun.core.annotation.NameInMap("rowFilter")
    private RowFilter rowFilter;

    @com.aliyun.core.annotation.NameInMap("table")
    private String table;

    @com.aliyun.core.annotation.NameInMap("view")
    private String view;

    private Permission(Builder builder) {
        this.access = builder.access;
        this.columnMasking = builder.columnMasking;
        this.columns = builder.columns;
        this.database = builder.database;
        this.expireTime = builder.expireTime;
        this.function = builder.function;
        this.principal = builder.principal;
        this.resourceType = builder.resourceType;
        this.rowFilter = builder.rowFilter;
        this.table = builder.table;
        this.view = builder.view;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Permission create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return access
     */
    public String getAccess() {
        return this.access;
    }

    /**
     * @return columnMasking
     */
    public java.util.Map<String, ColumnMask> getColumnMasking() {
        return this.columnMasking;
    }

    /**
     * @return columns
     */
    public Columns getColumns() {
        return this.columns;
    }

    /**
     * @return database
     */
    public String getDatabase() {
        return this.database;
    }

    /**
     * @return expireTime
     */
    public String getExpireTime() {
        return this.expireTime;
    }

    /**
     * @return function
     */
    public String getFunction() {
        return this.function;
    }

    /**
     * @return principal
     */
    public String getPrincipal() {
        return this.principal;
    }

    /**
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    /**
     * @return rowFilter
     */
    public RowFilter getRowFilter() {
        return this.rowFilter;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    /**
     * @return view
     */
    public String getView() {
        return this.view;
    }

    public static final class Builder {
        private String access; 
        private java.util.Map<String, ColumnMask> columnMasking; 
        private Columns columns; 
        private String database; 
        private String expireTime; 
        private String function; 
        private String principal; 
        private String resourceType; 
        private RowFilter rowFilter; 
        private String table; 
        private String view; 

        private Builder() {
        } 

        private Builder(Permission model) {
            this.access = model.access;
            this.columnMasking = model.columnMasking;
            this.columns = model.columns;
            this.database = model.database;
            this.expireTime = model.expireTime;
            this.function = model.function;
            this.principal = model.principal;
            this.resourceType = model.resourceType;
            this.rowFilter = model.rowFilter;
            this.table = model.table;
            this.view = model.view;
        } 

        /**
         * <p>The access type.</p>
         * 
         * <strong>example:</strong>
         * <p>DROP</p>
         */
        public Builder access(String access) {
            this.access = access;
            return this;
        }

        /**
         * <p>The column masking transformation rules mapped by column name. The key is the column name, and the value is the corresponding masking transformation configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;phone&quot;: {
         *     &quot;expression&quot;: &quot;CONCAT(&quot;<em><strong>-</strong>-</em>***&quot;)&quot;
         *   }
         * }</p>
         */
        public Builder columnMasking(java.util.Map<String, ColumnMask> columnMasking) {
            this.columnMasking = columnMasking;
            return this;
        }

        /**
         * <p>The custom columns.</p>
         */
        public Builder columns(Columns columns) {
            this.columns = columns;
            return this;
        }

        /**
         * <p>The database name.</p>
         * 
         * <strong>example:</strong>
         * <p>database_name</p>
         */
        public Builder database(String database) {
            this.database = database;
            return this;
        }

        /**
         * <p>The expiration time.</p>
         * 
         * <strong>example:</strong>
         * <p>1762398431157</p>
         */
        public Builder expireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }

        /**
         * <p>The function name.</p>
         * 
         * <strong>example:</strong>
         * <p>function_name</p>
         */
        public Builder function(String function) {
            this.function = function;
            return this;
        }

        /**
         * <p>The user resource descriptor.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::[accountId]:user/user_name</p>
         */
        public Builder principal(String principal) {
            this.principal = principal;
            return this;
        }

        /**
         * <p>The permission resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>CATALOG</p>
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <p>The row filter.</p>
         */
        public Builder rowFilter(RowFilter rowFilter) {
            this.rowFilter = rowFilter;
            return this;
        }

        /**
         * <p>The table name.</p>
         * 
         * <strong>example:</strong>
         * <p>table_name</p>
         */
        public Builder table(String table) {
            this.table = table;
            return this;
        }

        /**
         * <p>The view name.</p>
         * 
         * <strong>example:</strong>
         * <p>view_name</p>
         */
        public Builder view(String view) {
            this.view = view;
            return this;
        }

        public Permission build() {
            return new Permission(this);
        } 

    } 

    /**
     * 
     * {@link Permission} extends {@link TeaModel}
     *
     * <p>Permission</p>
     */
    public static class Columns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("columnNames")
        private java.util.List<String> columnNames;

        @com.aliyun.core.annotation.NameInMap("excludedColumnNames")
        private java.util.List<String> excludedColumnNames;

        private Columns(Builder builder) {
            this.columnNames = builder.columnNames;
            this.excludedColumnNames = builder.excludedColumnNames;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Columns create() {
            return builder().build();
        }

        /**
         * @return columnNames
         */
        public java.util.List<String> getColumnNames() {
            return this.columnNames;
        }

        /**
         * @return excludedColumnNames
         */
        public java.util.List<String> getExcludedColumnNames() {
            return this.excludedColumnNames;
        }

        public static final class Builder {
            private java.util.List<String> columnNames; 
            private java.util.List<String> excludedColumnNames; 

            private Builder() {
            } 

            private Builder(Columns model) {
                this.columnNames = model.columnNames;
                this.excludedColumnNames = model.excludedColumnNames;
            } 

            /**
             * <p>The list of included column names.</p>
             */
            public Builder columnNames(java.util.List<String> columnNames) {
                this.columnNames = columnNames;
                return this;
            }

            /**
             * <p>The list of excluded column names.</p>
             */
            public Builder excludedColumnNames(java.util.List<String> excludedColumnNames) {
                this.excludedColumnNames = excludedColumnNames;
                return this;
            }

            public Columns build() {
                return new Columns(this);
            } 

        } 

    }
}
