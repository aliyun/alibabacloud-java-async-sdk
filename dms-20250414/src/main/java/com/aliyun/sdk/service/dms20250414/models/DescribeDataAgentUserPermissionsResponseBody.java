// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms20250414.models;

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
 * {@link DescribeDataAgentUserPermissionsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDataAgentUserPermissionsResponseBody</p>
 */
public class DescribeDataAgentUserPermissionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeDataAgentUserPermissionsResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDataAgentUserPermissionsResponseBody create() {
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
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMessage; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeDataAgentUserPermissionsResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The computed data permissions of the user, including the default data access policy, table permissions, and row and column permissions.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The returned status code. A value of Success indicates success, and other values indicate errors.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Specified parameter is not valid.</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>E0D2-*****-A63B6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values: true and false.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeDataAgentUserPermissionsResponseBody build() {
            return new DescribeDataAgentUserPermissionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDataAgentUserPermissionsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDataAgentUserPermissionsResponseBody</p>
     */
    public static class RowColumnPermissions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowedColumns")
        private java.util.List<String> allowedColumns;

        @com.aliyun.core.annotation.NameInMap("DatabaseKey")
        private String databaseKey;

        @com.aliyun.core.annotation.NameInMap("DeniedColumns")
        private java.util.List<String> deniedColumns;

        @com.aliyun.core.annotation.NameInMap("RowFilter")
        private String rowFilter;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        private RowColumnPermissions(Builder builder) {
            this.allowedColumns = builder.allowedColumns;
            this.databaseKey = builder.databaseKey;
            this.deniedColumns = builder.deniedColumns;
            this.rowFilter = builder.rowFilter;
            this.tableName = builder.tableName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RowColumnPermissions create() {
            return builder().build();
        }

        /**
         * @return allowedColumns
         */
        public java.util.List<String> getAllowedColumns() {
            return this.allowedColumns;
        }

        /**
         * @return databaseKey
         */
        public String getDatabaseKey() {
            return this.databaseKey;
        }

        /**
         * @return deniedColumns
         */
        public java.util.List<String> getDeniedColumns() {
            return this.deniedColumns;
        }

        /**
         * @return rowFilter
         */
        public String getRowFilter() {
            return this.rowFilter;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        public static final class Builder {
            private java.util.List<String> allowedColumns; 
            private String databaseKey; 
            private java.util.List<String> deniedColumns; 
            private String rowFilter; 
            private String tableName; 

            private Builder() {
            } 

            private Builder(RowColumnPermissions model) {
                this.allowedColumns = model.allowedColumns;
                this.databaseKey = model.databaseKey;
                this.deniedColumns = model.deniedColumns;
                this.rowFilter = model.rowFilter;
                this.tableName = model.tableName;
            } 

            /**
             * <p>The list of column names that are allowed to be accessed in this row and column permission record. Wildcard <code>*</code> is supported. An empty value indicates that this list is not configured.</p>
             */
            public Builder allowedColumns(java.util.List<String> allowedColumns) {
                this.allowedColumns = allowedColumns;
                return this;
            }

            /**
             * <p>The database identifier for this row and column permission. Wildcard <code>*</code> is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder databaseKey(String databaseKey) {
                this.databaseKey = databaseKey;
                return this;
            }

            /**
             * <p>The list of column names that are denied access in this row and column permission record. Wildcard <code>*</code> is supported. An empty value indicates that this list is not configured.</p>
             */
            public Builder deniedColumns(java.util.List<String> deniedColumns) {
                this.deniedColumns = deniedColumns;
                return this;
            }

            /**
             * <p>The row filter condition for this row and column permission. For example, <code>month=\&quot;b\&quot;</code> indicates filtering by the month field. An empty value indicates that no row filtering is performed.</p>
             * 
             * <strong>example:</strong>
             * <p>month=&quot;b&quot;</p>
             */
            public Builder rowFilter(String rowFilter) {
                this.rowFilter = rowFilter;
                return this;
            }

            /**
             * <p>The table name for this row and column permission. Wildcard <code>*</code> is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>sales</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            public RowColumnPermissions build() {
                return new RowColumnPermissions(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDataAgentUserPermissionsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDataAgentUserPermissionsResponseBody</p>
     */
    public static class TablePermissions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowedTables")
        private java.util.List<String> allowedTables;

        @com.aliyun.core.annotation.NameInMap("DatabaseKey")
        private String databaseKey;

        @com.aliyun.core.annotation.NameInMap("DeniedTables")
        private java.util.List<String> deniedTables;

        private TablePermissions(Builder builder) {
            this.allowedTables = builder.allowedTables;
            this.databaseKey = builder.databaseKey;
            this.deniedTables = builder.deniedTables;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TablePermissions create() {
            return builder().build();
        }

        /**
         * @return allowedTables
         */
        public java.util.List<String> getAllowedTables() {
            return this.allowedTables;
        }

        /**
         * @return databaseKey
         */
        public String getDatabaseKey() {
            return this.databaseKey;
        }

        /**
         * @return deniedTables
         */
        public java.util.List<String> getDeniedTables() {
            return this.deniedTables;
        }

        public static final class Builder {
            private java.util.List<String> allowedTables; 
            private String databaseKey; 
            private java.util.List<String> deniedTables; 

            private Builder() {
            } 

            private Builder(TablePermissions model) {
                this.allowedTables = model.allowedTables;
                this.databaseKey = model.databaseKey;
                this.deniedTables = model.deniedTables;
            } 

            /**
             * <p>The list of table names that are allowed to be accessed in this database permission record. Wildcard <code>*</code> is supported. An empty value indicates that this list is not configured.</p>
             */
            public Builder allowedTables(java.util.List<String> allowedTables) {
                this.allowedTables = allowedTables;
                return this;
            }

            /**
             * <p>The database identifier for this table permission. Wildcard <code>*</code> is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder databaseKey(String databaseKey) {
                this.databaseKey = databaseKey;
                return this;
            }

            /**
             * <p>The list of table names that are denied access in this database permission record. Wildcard <code>*</code> is supported. An empty value indicates that this list is not configured.</p>
             */
            public Builder deniedTables(java.util.List<String> deniedTables) {
                this.deniedTables = deniedTables;
                return this;
            }

            public TablePermissions build() {
                return new TablePermissions(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDataAgentUserPermissionsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDataAgentUserPermissionsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataPermissionDefaultPolicy")
        private String dataPermissionDefaultPolicy;

        @com.aliyun.core.annotation.NameInMap("RowColumnPermissions")
        private java.util.List<RowColumnPermissions> rowColumnPermissions;

        @com.aliyun.core.annotation.NameInMap("TablePermissions")
        private java.util.List<TablePermissions> tablePermissions;

        private Data(Builder builder) {
            this.dataPermissionDefaultPolicy = builder.dataPermissionDefaultPolicy;
            this.rowColumnPermissions = builder.rowColumnPermissions;
            this.tablePermissions = builder.tablePermissions;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return dataPermissionDefaultPolicy
         */
        public String getDataPermissionDefaultPolicy() {
            return this.dataPermissionDefaultPolicy;
        }

        /**
         * @return rowColumnPermissions
         */
        public java.util.List<RowColumnPermissions> getRowColumnPermissions() {
            return this.rowColumnPermissions;
        }

        /**
         * @return tablePermissions
         */
        public java.util.List<TablePermissions> getTablePermissions() {
            return this.tablePermissions;
        }

        public static final class Builder {
            private String dataPermissionDefaultPolicy; 
            private java.util.List<RowColumnPermissions> rowColumnPermissions; 
            private java.util.List<TablePermissions> tablePermissions; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.dataPermissionDefaultPolicy = model.dataPermissionDefaultPolicy;
                this.rowColumnPermissions = model.rowColumnPermissions;
                this.tablePermissions = model.tablePermissions;
            } 

            /**
             * <p>The default data access policy. Valid values: DENY and ALLOW. This policy is used only when the database has no explicit table permission records.</p>
             * 
             * <strong>example:</strong>
             * <p>DENY</p>
             */
            public Builder dataPermissionDefaultPolicy(String dataPermissionDefaultPolicy) {
                this.dataPermissionDefaultPolicy = dataPermissionDefaultPolicy;
                return this;
            }

            /**
             * <p>The list of row and column permissions organized by database and table. If a column matches both allow and deny rules, the deny rule takes precedence.</p>
             */
            public Builder rowColumnPermissions(java.util.List<RowColumnPermissions> rowColumnPermissions) {
                this.rowColumnPermissions = rowColumnPermissions;
                return this;
            }

            /**
             * <p>The list of table permissions organized by database. If a table matches both allow and deny rules, the deny rule takes precedence.</p>
             */
            public Builder tablePermissions(java.util.List<TablePermissions> tablePermissions) {
                this.tablePermissions = tablePermissions;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
