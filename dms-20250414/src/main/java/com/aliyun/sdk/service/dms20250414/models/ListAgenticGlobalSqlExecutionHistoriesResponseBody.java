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
 * {@link ListAgenticGlobalSqlExecutionHistoriesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAgenticGlobalSqlExecutionHistoriesResponseBody</p>
 */
public class ListAgenticGlobalSqlExecutionHistoriesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private ListAgenticGlobalSqlExecutionHistoriesResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAgenticGlobalSqlExecutionHistoriesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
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

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private String errorCode; 
        private String errorMessage; 
        private String requestId; 
        private Boolean success; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListAgenticGlobalSqlExecutionHistoriesResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of SQL execution history.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This parameter is empty when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>INVALID_PARAMETER</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid endTime format, expected yyyy-MM-dd HH:mm:ss</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>34E01EDD-6A16-4CF0-9541-C644D1BE01AA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li>true: The request is successful.</li>
         * <li>false: The request fails.</li>
         * </ul>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of entries that meet the conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListAgenticGlobalSqlExecutionHistoriesResponseBody build() {
            return new ListAgenticGlobalSqlExecutionHistoriesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAgenticGlobalSqlExecutionHistoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgenticGlobalSqlExecutionHistoriesResponseBody</p>
     */
    public static class Columns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppliedMaskAlgoId")
        private String appliedMaskAlgoId;

        @com.aliyun.core.annotation.NameInMap("AppliedMaskAlgoName")
        private String appliedMaskAlgoName;

        @com.aliyun.core.annotation.NameInMap("AppliedMaskFuncParams")
        private java.util.Map<String, ?> appliedMaskFuncParams;

        @com.aliyun.core.annotation.NameInMap("AppliedMode")
        private String appliedMode;

        @com.aliyun.core.annotation.NameInMap("AppliedReason")
        private String appliedReason;

        @com.aliyun.core.annotation.NameInMap("CatalogUuid")
        private String catalogUuid;

        @com.aliyun.core.annotation.NameInMap("ColumnName")
        private String columnName;

        @com.aliyun.core.annotation.NameInMap("DatabaseUuid")
        private String databaseUuid;

        @com.aliyun.core.annotation.NameInMap("HasWritePermission")
        private Boolean hasWritePermission;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        @com.aliyun.core.annotation.NameInMap("UnauthorizedMaskAlgoId")
        private String unauthorizedMaskAlgoId;

        @com.aliyun.core.annotation.NameInMap("UnauthorizedMaskAlgoName")
        private String unauthorizedMaskAlgoName;

        private Columns(Builder builder) {
            this.appliedMaskAlgoId = builder.appliedMaskAlgoId;
            this.appliedMaskAlgoName = builder.appliedMaskAlgoName;
            this.appliedMaskFuncParams = builder.appliedMaskFuncParams;
            this.appliedMode = builder.appliedMode;
            this.appliedReason = builder.appliedReason;
            this.catalogUuid = builder.catalogUuid;
            this.columnName = builder.columnName;
            this.databaseUuid = builder.databaseUuid;
            this.hasWritePermission = builder.hasWritePermission;
            this.tableName = builder.tableName;
            this.unauthorizedMaskAlgoId = builder.unauthorizedMaskAlgoId;
            this.unauthorizedMaskAlgoName = builder.unauthorizedMaskAlgoName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Columns create() {
            return builder().build();
        }

        /**
         * @return appliedMaskAlgoId
         */
        public String getAppliedMaskAlgoId() {
            return this.appliedMaskAlgoId;
        }

        /**
         * @return appliedMaskAlgoName
         */
        public String getAppliedMaskAlgoName() {
            return this.appliedMaskAlgoName;
        }

        /**
         * @return appliedMaskFuncParams
         */
        public java.util.Map<String, ?> getAppliedMaskFuncParams() {
            return this.appliedMaskFuncParams;
        }

        /**
         * @return appliedMode
         */
        public String getAppliedMode() {
            return this.appliedMode;
        }

        /**
         * @return appliedReason
         */
        public String getAppliedReason() {
            return this.appliedReason;
        }

        /**
         * @return catalogUuid
         */
        public String getCatalogUuid() {
            return this.catalogUuid;
        }

        /**
         * @return columnName
         */
        public String getColumnName() {
            return this.columnName;
        }

        /**
         * @return databaseUuid
         */
        public String getDatabaseUuid() {
            return this.databaseUuid;
        }

        /**
         * @return hasWritePermission
         */
        public Boolean getHasWritePermission() {
            return this.hasWritePermission;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        /**
         * @return unauthorizedMaskAlgoId
         */
        public String getUnauthorizedMaskAlgoId() {
            return this.unauthorizedMaskAlgoId;
        }

        /**
         * @return unauthorizedMaskAlgoName
         */
        public String getUnauthorizedMaskAlgoName() {
            return this.unauthorizedMaskAlgoName;
        }

        public static final class Builder {
            private String appliedMaskAlgoId; 
            private String appliedMaskAlgoName; 
            private java.util.Map<String, ?> appliedMaskFuncParams; 
            private String appliedMode; 
            private String appliedReason; 
            private String catalogUuid; 
            private String columnName; 
            private String databaseUuid; 
            private Boolean hasWritePermission; 
            private String tableName; 
            private String unauthorizedMaskAlgoId; 
            private String unauthorizedMaskAlgoName; 

            private Builder() {
            } 

            private Builder(Columns model) {
                this.appliedMaskAlgoId = model.appliedMaskAlgoId;
                this.appliedMaskAlgoName = model.appliedMaskAlgoName;
                this.appliedMaskFuncParams = model.appliedMaskFuncParams;
                this.appliedMode = model.appliedMode;
                this.appliedReason = model.appliedReason;
                this.catalogUuid = model.catalogUuid;
                this.columnName = model.columnName;
                this.databaseUuid = model.databaseUuid;
                this.hasWritePermission = model.hasWritePermission;
                this.tableName = model.tableName;
                this.unauthorizedMaskAlgoId = model.unauthorizedMaskAlgoId;
                this.unauthorizedMaskAlgoName = model.unauthorizedMaskAlgoName;
            } 

            /**
             * <p>The ID of the masking algorithm that took effect at the time. A value of sys_none indicates that plaintext was returned.</p>
             * 
             * <strong>example:</strong>
             * <p>sys_none</p>
             */
            public Builder appliedMaskAlgoId(String appliedMaskAlgoId) {
                this.appliedMaskAlgoId = appliedMaskAlgoId;
                return this;
            }

            /**
             * <p>The name of the masking algorithm that took effect at the time.</p>
             * 
             * <strong>example:</strong>
             * <p>Plaintext</p>
             */
            public Builder appliedMaskAlgoName(String appliedMaskAlgoName) {
                this.appliedMaskAlgoName = appliedMaskAlgoName;
                return this;
            }

            /**
             * <p>The parameters of the masking algorithm that took effect at the time. The algorithm name and parameters use the values at the time of execution. Subsequent changes to the dictionary do not affect the historical display.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;maskStr&quot;:&quot;******&quot;}</p>
             */
            public Builder appliedMaskFuncParams(java.util.Map<String, ?> appliedMaskFuncParams) {
                this.appliedMaskFuncParams = appliedMaskFuncParams;
                return this;
            }

            /**
             * <p>The masking timing that took effect at the time. Valid values:</p>
             * <ul>
             * <li>PRE_QUERY: The source did not return plaintext.</li>
             * <li>POST_QUERY: Masking was performed after the data was loaded into memory.</li>
             * <li>PLAINTEXT: Plaintext was returned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PLAINTEXT</p>
             */
            public Builder appliedMode(String appliedMode) {
                this.appliedMode = appliedMode;
                return this;
            }

            /**
             * <p>The reason why the current masking algorithm took effect, such as UNAUTHORIZED_BASELINE or READ_GRANT_OVERRIDE. An empty value indicates that read permissions were not evaluated for the current execution, which does not mean that no permissions were granted.</p>
             * 
             * <strong>example:</strong>
             * <p>READ_GRANT_OVERRIDE</p>
             */
            public Builder appliedReason(String appliedReason) {
                this.appliedReason = appliedReason;
                return this;
            }

            /**
             * <p>The catalog UUID to which the sensitive column belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>mc-HZ-OfjcNc2z***</p>
             */
            public Builder catalogUuid(String catalogUuid) {
                this.catalogUuid = catalogUuid;
                return this;
            }

            /**
             * <p>The name of the sensitive column.</p>
             * 
             * <strong>example:</strong>
             * <p>phone</p>
             */
            public Builder columnName(String columnName) {
                this.columnName = columnName;
                return this;
            }

            /**
             * <p>The database UUID to which the sensitive column belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>md-HZ-fp9K7r***</p>
             */
            public Builder databaseUuid(String databaseUuid) {
                this.databaseUuid = databaseUuid;
                return this;
            }

            /**
             * <p>Indicates whether the current principal has write permissions on the protected column. A value of true or false indicates that the permission was evaluated for the current execution. An empty value indicates that the permission was not evaluated, such as SELECT statements that do not check write permissions.</p>
             */
            public Builder hasWritePermission(Boolean hasWritePermission) {
                this.hasWritePermission = hasWritePermission;
                return this;
            }

            /**
             * <p>The name of the table to which the sensitive column belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>users</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * <p>The ID of the default masking algorithm when column read authorization is not granted. The configuration at the time is retained even if the authorization is overridden to plaintext.</p>
             * 
             * <strong>example:</strong>
             * <p>sys_full_mask</p>
             */
            public Builder unauthorizedMaskAlgoId(String unauthorizedMaskAlgoId) {
                this.unauthorizedMaskAlgoId = unauthorizedMaskAlgoId;
                return this;
            }

            /**
             * <p>The name of the default masking algorithm when column read authorization is not granted.</p>
             * 
             * <strong>example:</strong>
             * <p>Full masking</p>
             */
            public Builder unauthorizedMaskAlgoName(String unauthorizedMaskAlgoName) {
                this.unauthorizedMaskAlgoName = unauthorizedMaskAlgoName;
                return this;
            }

            public Columns build() {
                return new Columns(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAgenticGlobalSqlExecutionHistoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgenticGlobalSqlExecutionHistoriesResponseBody</p>
     */
    public static class Rows extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CatalogUuid")
        private String catalogUuid;

        @com.aliyun.core.annotation.NameInMap("Database")
        private String database;

        @com.aliyun.core.annotation.NameInMap("DatabaseUuid")
        private String databaseUuid;

        @com.aliyun.core.annotation.NameInMap("FilterApplied")
        private Boolean filterApplied;

        @com.aliyun.core.annotation.NameInMap("InjectedPredicate")
        private String injectedPredicate;

        @com.aliyun.core.annotation.NameInMap("MatchType")
        private String matchType;

        @com.aliyun.core.annotation.NameInMap("PermissionStatus")
        private String permissionStatus;

        @com.aliyun.core.annotation.NameInMap("RowRuleId")
        private String rowRuleId;

        @com.aliyun.core.annotation.NameInMap("RuleName")
        private String ruleName;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        @com.aliyun.core.annotation.NameInMap("UnAuthorizedPredicate")
        private String unAuthorizedPredicate;

        private Rows(Builder builder) {
            this.catalogUuid = builder.catalogUuid;
            this.database = builder.database;
            this.databaseUuid = builder.databaseUuid;
            this.filterApplied = builder.filterApplied;
            this.injectedPredicate = builder.injectedPredicate;
            this.matchType = builder.matchType;
            this.permissionStatus = builder.permissionStatus;
            this.rowRuleId = builder.rowRuleId;
            this.ruleName = builder.ruleName;
            this.tableName = builder.tableName;
            this.unAuthorizedPredicate = builder.unAuthorizedPredicate;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rows create() {
            return builder().build();
        }

        /**
         * @return catalogUuid
         */
        public String getCatalogUuid() {
            return this.catalogUuid;
        }

        /**
         * @return database
         */
        public String getDatabase() {
            return this.database;
        }

        /**
         * @return databaseUuid
         */
        public String getDatabaseUuid() {
            return this.databaseUuid;
        }

        /**
         * @return filterApplied
         */
        public Boolean getFilterApplied() {
            return this.filterApplied;
        }

        /**
         * @return injectedPredicate
         */
        public String getInjectedPredicate() {
            return this.injectedPredicate;
        }

        /**
         * @return matchType
         */
        public String getMatchType() {
            return this.matchType;
        }

        /**
         * @return permissionStatus
         */
        public String getPermissionStatus() {
            return this.permissionStatus;
        }

        /**
         * @return rowRuleId
         */
        public String getRowRuleId() {
            return this.rowRuleId;
        }

        /**
         * @return ruleName
         */
        public String getRuleName() {
            return this.ruleName;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        /**
         * @return unAuthorizedPredicate
         */
        public String getUnAuthorizedPredicate() {
            return this.unAuthorizedPredicate;
        }

        public static final class Builder {
            private String catalogUuid; 
            private String database; 
            private String databaseUuid; 
            private Boolean filterApplied; 
            private String injectedPredicate; 
            private String matchType; 
            private String permissionStatus; 
            private String rowRuleId; 
            private String ruleName; 
            private String tableName; 
            private String unAuthorizedPredicate; 

            private Builder() {
            } 

            private Builder(Rows model) {
                this.catalogUuid = model.catalogUuid;
                this.database = model.database;
                this.databaseUuid = model.databaseUuid;
                this.filterApplied = model.filterApplied;
                this.injectedPredicate = model.injectedPredicate;
                this.matchType = model.matchType;
                this.permissionStatus = model.permissionStatus;
                this.rowRuleId = model.rowRuleId;
                this.ruleName = model.ruleName;
                this.tableName = model.tableName;
                this.unAuthorizedPredicate = model.unAuthorizedPredicate;
            } 

            /**
             * <p>The catalog UUID to which the protected row belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>mc-HZ-OfjcNc2z***</p>
             */
            public Builder catalogUuid(String catalogUuid) {
                this.catalogUuid = catalogUuid;
                return this;
            }

            /**
             * <p>The name of the database to which the protected row belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>user_db</p>
             */
            public Builder database(String database) {
                this.database = database;
                return this;
            }

            /**
             * <p>The database UUID to which the protected row belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>md-HZ-fp9K7r***</p>
             */
            public Builder databaseUuid(String databaseUuid) {
                this.databaseUuid = databaseUuid;
                return this;
            }

            /**
             * <p>Indicates whether the filter condition of the rule was injected for the current execution. A value of false indicates that the row was under control but the visitor was fully granted access.</p>
             */
            public Builder filterApplied(Boolean filterApplied) {
                this.filterApplied = filterApplied;
                return this;
            }

            /**
             * <p>The filter predicate injected by the rule at the time. This parameter is empty when access is fully granted, denied, or obligations are not executed. It does not include regular row-level authorization predicates and does not use the final predicate after table-level merging.</p>
             * 
             * <strong>example:</strong>
             * <p>name &lt;&gt; &quot;demo&quot;</p>
             */
            public Builder injectedPredicate(String injectedPredicate) {
                this.injectedPredicate = injectedPredicate;
                return this;
            }

            /**
             * <p>The rule match type, such as CONDITION or DIMENSION.</p>
             * 
             * <strong>example:</strong>
             * <p>CONDITION</p>
             */
            public Builder matchType(String matchType) {
                this.matchType = matchType;
                return this;
            }

            /**
             * <p>The row permission evaluation result for the current execution. For CONDITION, the value is FULL or NONE. For DIMENSION, the value is FULL, PARTIAL, or NONE. An empty value indicates that the permission was not evaluated.</p>
             * 
             * <strong>example:</strong>
             * <p>NONE</p>
             */
            public Builder permissionStatus(String permissionStatus) {
                this.permissionStatus = permissionStatus;
                return this;
            }

            /**
             * <p>The ID of the protected row rule.</p>
             * 
             * <strong>example:</strong>
             * <p>rule-1</p>
             */
            public Builder rowRuleId(String rowRuleId) {
                this.rowRuleId = rowRuleId;
                return this;
            }

            /**
             * <p>The name of the protected row rule.</p>
             * 
             * <strong>example:</strong>
             * <p>name-scope</p>
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            /**
             * <p>The name of the table to which the protected row belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>users</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * <p>The original rule configuration at the time of authentication. For CONDITION, it is the protection condition. For DIMENSION, it is an array of dimension columns. This is independent of whether the filter was injected. Regular row-level authorization does not have this configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>name &lt;&gt; &quot;demo&quot;</p>
             */
            public Builder unAuthorizedPredicate(String unAuthorizedPredicate) {
                this.unAuthorizedPredicate = unAuthorizedPredicate;
                return this;
            }

            public Rows build() {
                return new Rows(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAgenticGlobalSqlExecutionHistoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgenticGlobalSqlExecutionHistoriesResponseBody</p>
     */
    public static class ProtectedObjects extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Columns")
        private java.util.List<Columns> columns;

        @com.aliyun.core.annotation.NameInMap("Rows")
        private java.util.List<Rows> rows;

        private ProtectedObjects(Builder builder) {
            this.columns = builder.columns;
            this.rows = builder.rows;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProtectedObjects create() {
            return builder().build();
        }

        /**
         * @return columns
         */
        public java.util.List<Columns> getColumns() {
            return this.columns;
        }

        /**
         * @return rows
         */
        public java.util.List<Rows> getRows() {
            return this.rows;
        }

        public static final class Builder {
            private java.util.List<Columns> columns; 
            private java.util.List<Rows> rows; 

            private Builder() {
            } 

            private Builder(ProtectedObjects model) {
                this.columns = model.columns;
                this.rows = model.rows;
            } 

            /**
             * <p>The snapshot of sensitive columns referenced by the current SQL statement. If AppliedMaskAlgoId is sys_none, it indicates that the statement involves sensitive data but was returned in plaintext based on the authorization at the time.</p>
             */
            public Builder columns(java.util.List<Columns> columns) {
                this.columns = columns;
                return this;
            }

            /**
             * <p>The snapshot of protected rows hit by the current SQL statement. This list includes only protected rows with rule IDs. Regular row-level authorization is not included in this list.</p>
             */
            public Builder rows(java.util.List<Rows> rows) {
                this.rows = rows;
                return this;
            }

            public ProtectedObjects build() {
                return new ProtectedObjects(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAgenticGlobalSqlExecutionHistoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAgenticGlobalSqlExecutionHistoriesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActorId")
        private String actorId;

        @com.aliyun.core.annotation.NameInMap("ActorName")
        private String actorName;

        @com.aliyun.core.annotation.NameInMap("ActorType")
        private String actorType;

        @com.aliyun.core.annotation.NameInMap("AffectedRows")
        private Long affectedRows;

        @com.aliyun.core.annotation.NameInMap("AgentOwnerId")
        private String agentOwnerId;

        @com.aliyun.core.annotation.NameInMap("ApiId")
        private String apiId;

        @com.aliyun.core.annotation.NameInMap("ApiName")
        private String apiName;

        @com.aliyun.core.annotation.NameInMap("CatalogUuid")
        private String catalogUuid;

        @com.aliyun.core.annotation.NameInMap("ClientIp")
        private String clientIp;

        @com.aliyun.core.annotation.NameInMap("Cost")
        private Long cost;

        @com.aliyun.core.annotation.NameInMap("DatabaseSearchName")
        private String databaseSearchName;

        @com.aliyun.core.annotation.NameInMap("DatabaseUuid")
        private String databaseUuid;

        @com.aliyun.core.annotation.NameInMap("Error")
        private String error;

        @com.aliyun.core.annotation.NameInMap("ExecutedSql")
        private String executedSql;

        @com.aliyun.core.annotation.NameInMap("ExecutionStatus")
        private String executionStatus;

        @com.aliyun.core.annotation.NameInMap("NetworkType")
        private String networkType;

        @com.aliyun.core.annotation.NameInMap("OriginalSql")
        private String originalSql;

        @com.aliyun.core.annotation.NameInMap("ProtectedObjectInvolved")
        private Boolean protectedObjectInvolved;

        @com.aliyun.core.annotation.NameInMap("ProtectedObjects")
        private ProtectedObjects protectedObjects;

        @com.aliyun.core.annotation.NameInMap("QueryId")
        private String queryId;

        @com.aliyun.core.annotation.NameInMap("ReturnedRows")
        private Long returnedRows;

        @com.aliyun.core.annotation.NameInMap("Scenario")
        private String scenario;

        @com.aliyun.core.annotation.NameInMap("SqlType")
        private String sqlType;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("WorkflowId")
        private String workflowId;

        private Data(Builder builder) {
            this.actorId = builder.actorId;
            this.actorName = builder.actorName;
            this.actorType = builder.actorType;
            this.affectedRows = builder.affectedRows;
            this.agentOwnerId = builder.agentOwnerId;
            this.apiId = builder.apiId;
            this.apiName = builder.apiName;
            this.catalogUuid = builder.catalogUuid;
            this.clientIp = builder.clientIp;
            this.cost = builder.cost;
            this.databaseSearchName = builder.databaseSearchName;
            this.databaseUuid = builder.databaseUuid;
            this.error = builder.error;
            this.executedSql = builder.executedSql;
            this.executionStatus = builder.executionStatus;
            this.networkType = builder.networkType;
            this.originalSql = builder.originalSql;
            this.protectedObjectInvolved = builder.protectedObjectInvolved;
            this.protectedObjects = builder.protectedObjects;
            this.queryId = builder.queryId;
            this.returnedRows = builder.returnedRows;
            this.scenario = builder.scenario;
            this.sqlType = builder.sqlType;
            this.startTime = builder.startTime;
            this.workflowId = builder.workflowId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return actorId
         */
        public String getActorId() {
            return this.actorId;
        }

        /**
         * @return actorName
         */
        public String getActorName() {
            return this.actorName;
        }

        /**
         * @return actorType
         */
        public String getActorType() {
            return this.actorType;
        }

        /**
         * @return affectedRows
         */
        public Long getAffectedRows() {
            return this.affectedRows;
        }

        /**
         * @return agentOwnerId
         */
        public String getAgentOwnerId() {
            return this.agentOwnerId;
        }

        /**
         * @return apiId
         */
        public String getApiId() {
            return this.apiId;
        }

        /**
         * @return apiName
         */
        public String getApiName() {
            return this.apiName;
        }

        /**
         * @return catalogUuid
         */
        public String getCatalogUuid() {
            return this.catalogUuid;
        }

        /**
         * @return clientIp
         */
        public String getClientIp() {
            return this.clientIp;
        }

        /**
         * @return cost
         */
        public Long getCost() {
            return this.cost;
        }

        /**
         * @return databaseSearchName
         */
        public String getDatabaseSearchName() {
            return this.databaseSearchName;
        }

        /**
         * @return databaseUuid
         */
        public String getDatabaseUuid() {
            return this.databaseUuid;
        }

        /**
         * @return error
         */
        public String getError() {
            return this.error;
        }

        /**
         * @return executedSql
         */
        public String getExecutedSql() {
            return this.executedSql;
        }

        /**
         * @return executionStatus
         */
        public String getExecutionStatus() {
            return this.executionStatus;
        }

        /**
         * @return networkType
         */
        public String getNetworkType() {
            return this.networkType;
        }

        /**
         * @return originalSql
         */
        public String getOriginalSql() {
            return this.originalSql;
        }

        /**
         * @return protectedObjectInvolved
         */
        public Boolean getProtectedObjectInvolved() {
            return this.protectedObjectInvolved;
        }

        /**
         * @return protectedObjects
         */
        public ProtectedObjects getProtectedObjects() {
            return this.protectedObjects;
        }

        /**
         * @return queryId
         */
        public String getQueryId() {
            return this.queryId;
        }

        /**
         * @return returnedRows
         */
        public Long getReturnedRows() {
            return this.returnedRows;
        }

        /**
         * @return scenario
         */
        public String getScenario() {
            return this.scenario;
        }

        /**
         * @return sqlType
         */
        public String getSqlType() {
            return this.sqlType;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        /**
         * @return workflowId
         */
        public String getWorkflowId() {
            return this.workflowId;
        }

        public static final class Builder {
            private String actorId; 
            private String actorName; 
            private String actorType; 
            private Long affectedRows; 
            private String agentOwnerId; 
            private String apiId; 
            private String apiName; 
            private String catalogUuid; 
            private String clientIp; 
            private Long cost; 
            private String databaseSearchName; 
            private String databaseUuid; 
            private String error; 
            private String executedSql; 
            private String executionStatus; 
            private String networkType; 
            private String originalSql; 
            private Boolean protectedObjectInvolved; 
            private ProtectedObjects protectedObjects; 
            private String queryId; 
            private Long returnedRows; 
            private String scenario; 
            private String sqlType; 
            private String startTime; 
            private String workflowId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.actorId = model.actorId;
                this.actorName = model.actorName;
                this.actorType = model.actorType;
                this.affectedRows = model.affectedRows;
                this.agentOwnerId = model.agentOwnerId;
                this.apiId = model.apiId;
                this.apiName = model.apiName;
                this.catalogUuid = model.catalogUuid;
                this.clientIp = model.clientIp;
                this.cost = model.cost;
                this.databaseSearchName = model.databaseSearchName;
                this.databaseUuid = model.databaseUuid;
                this.error = model.error;
                this.executedSql = model.executedSql;
                this.executionStatus = model.executionStatus;
                this.networkType = model.networkType;
                this.originalSql = model.originalSql;
                this.protectedObjectInvolved = model.protectedObjectInvolved;
                this.protectedObjects = model.protectedObjects;
                this.queryId = model.queryId;
                this.returnedRows = model.returnedRows;
                this.scenario = model.scenario;
                this.sqlType = model.sqlType;
                this.startTime = model.startTime;
                this.workflowId = model.workflowId;
            } 

            /**
             * <p>The ID of the actor. A user ID starts with usr_, and an agent ID starts with agt_.</p>
             * 
             * <strong>example:</strong>
             * <p>usr_10001</p>
             */
            public Builder actorId(String actorId) {
                this.actorId = actorId;
                return this;
            }

            /**
             * <p>The name of the actor.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-user</p>
             */
            public Builder actorName(String actorName) {
                this.actorName = actorName;
                return this;
            }

            /**
             * <p>The type of the actor. Valid values:</p>
             * <ul>
             * <li>HUMAN: User.</li>
             * <li>AGENT: Agent.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>HUMAN</p>
             */
            public Builder actorType(String actorType) {
                this.actorType = actorType;
                return this;
            }

            /**
             * <p>The number of affected rows.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder affectedRows(Long affectedRows) {
                this.affectedRows = affectedRows;
                return this;
            }

            /**
             * <p>The ID of the user to which the agent belongs. The ID starts with usr_.</p>
             * 
             * <strong>example:</strong>
             * <p>usr_10001</p>
             */
            public Builder agentOwnerId(String agentOwnerId) {
                this.agentOwnerId = agentOwnerId;
                return this;
            }

            /**
             * <p>The API ID of the data service.</p>
             * 
             * <strong>example:</strong>
             * <p>api-hzkp1dtxxxxxx</p>
             */
            public Builder apiId(String apiId) {
                this.apiId = apiId;
                return this;
            }

            /**
             * <p>The name of the data service API.</p>
             * 
             * <strong>example:</strong>
             * <p>user_test_api</p>
             */
            public Builder apiName(String apiName) {
                this.apiName = apiName;
                return this;
            }

            /**
             * <p>The catalog UUID to which the current execution belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>mc-HZ-OfjcNc2z***</p>
             */
            public Builder catalogUuid(String catalogUuid) {
                this.catalogUuid = catalogUuid;
                return this;
            }

            /**
             * <p>The IP address of the client that initiates the execution, excluding the port. This parameter is empty in workflow scenarios or when it is not recorded.</p>
             * 
             * <strong>example:</strong>
             * <p>203.0.113.10</p>
             */
            public Builder clientIp(String clientIp) {
                this.clientIp = clientIp;
                return this;
            }

            /**
             * <p>The execution duration of the SQL statement.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder cost(Long cost) {
                this.cost = cost;
                return this;
            }

            /**
             * <p>The search name of the database.</p>
             * 
             * <strong>example:</strong>
             * <p>demo_db</p>
             */
            public Builder databaseSearchName(String databaseSearchName) {
                this.databaseSearchName = databaseSearchName;
                return this;
            }

            /**
             * <p>The database UUID to which the current execution belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>md-HZ-fp9K7r***</p>
             */
            public Builder databaseUuid(String databaseUuid) {
                this.databaseUuid = databaseUuid;
                return this;
            }

            /**
             * <p>The error message returned when the execution fails.</p>
             * 
             * <strong>example:</strong>
             * <p>syntax error</p>
             */
            public Builder error(String error) {
                this.error = error;
                return this;
            }

            /**
             * <p>The actually executed SQL statement.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT 1</p>
             */
            public Builder executedSql(String executedSql) {
                this.executedSql = executedSql;
                return this;
            }

            /**
             * <p>The execution status. Valid values:</p>
             * <ul>
             * <li>SUCCESS: The execution succeeded.</li>
             * <li>FAILED: The execution failed.</li>
             * <li>BLOCKED: The execution was blocked or not actually executed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder executionStatus(String executionStatus) {
                this.executionStatus = executionStatus;
                return this;
            }

            /**
             * <p>The network type of the client for the current execution. Valid values: public, private, and internal. This parameter is empty when it is not recorded or cannot be identified. It is not inferred based on the client IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>public</p>
             */
            public Builder networkType(String networkType) {
                this.networkType = networkType;
                return this;
            }

            /**
             * <p>The original SQL statement.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT 1</p>
             */
            public Builder originalSql(String originalSql) {
                this.originalSql = originalSql;
                return this;
            }

            /**
             * <p>Indicates whether the current SQL statement involves protected objects. Valid values:</p>
             * <ul>
             * <li>true: The statement involves sensitive data.</li>
             * <li>false: The statement explicitly does not involve sensitive data.
             * If this parameter is empty, it indicates that no authentication snapshot was available at the time or this field was not recorded in the history. An empty value cannot be considered as not involving sensitive data. Regular row-level authorization is not considered as involving sensitive data.</li>
             * </ul>
             */
            public Builder protectedObjectInvolved(Boolean protectedObjectInvolved) {
                this.protectedObjectInvolved = protectedObjectInvolved;
                return this;
            }

            /**
             * <p>The snapshot of protected objects at the time of the current execution, including sensitive columns and protected rows. This parameter is empty when no disposal list is available for auditing. If a list is available but no protected objects exist, Columns and Rows are empty arrays.</p>
             */
            public Builder protectedObjects(ProtectedObjects protectedObjects) {
                this.protectedObjects = protectedObjects;
                return this;
            }

            /**
             * <p>The query ID of the current execution.</p>
             * 
             * <strong>example:</strong>
             * <p>trace-10001</p>
             */
            public Builder queryId(String queryId) {
                this.queryId = queryId;
                return this;
            }

            /**
             * <p>The number of returned rows.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder returnedRows(Long returnedRows) {
                this.returnedRows = returnedRows;
                return this;
            }

            /**
             * <p>The execution scenario. Valid values:</p>
             * <ul>
             * <li>AGENT_QUERY: The agent directly executes the SQL statement.</li>
             * <li>WORKFLOW_QUERY: The SQL statement is asynchronously executed through a workflow.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AGENT_QUERY</p>
             */
            public Builder scenario(String scenario) {
                this.scenario = scenario;
                return this;
            }

            /**
             * <p>The SQL type.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT</p>
             */
            public Builder sqlType(String sqlType) {
                this.sqlType = sqlType;
                return this;
            }

            /**
             * <p>The start time of the execution. Format: yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01 00:00:00</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The workflow ID. This parameter may be empty in non-workflow scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>wf-10001</p>
             */
            public Builder workflowId(String workflowId) {
                this.workflowId = workflowId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
