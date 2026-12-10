// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.das20200116.models;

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
 * {@link DescribeAuditLogsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAuditLogsResponseBody</p>
 */
public class DescribeAuditLogsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AsyncRequestId")
    private String asyncRequestId;

    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeAuditLogsResponseBody(Builder builder) {
        this.asyncRequestId = builder.asyncRequestId;
        this.currentPage = builder.currentPage;
        this.items = builder.items;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAuditLogsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return asyncRequestId
     */
    public String getAsyncRequestId() {
        return this.asyncRequestId;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String asyncRequestId; 
        private Integer currentPage; 
        private java.util.List<Items> items; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeAuditLogsResponseBody model) {
            this.asyncRequestId = model.asyncRequestId;
            this.currentPage = model.currentPage;
            this.items = model.items;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3926fba5-1774-44f4-af2d-ac7b33e86c3b</p>
         */
        public Builder asyncRequestId(String asyncRequestId) {
            this.asyncRequestId = asyncRequestId;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The IP addresses of the clients in the SQL log records.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The number of entries per page for paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A7021857-AFD9-5AD6-979D-AA7DFC5AFADF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of records. This parameter is valid only for the Redis engine.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeAuditLogsResponseBody build() {
            return new DescribeAuditLogsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAuditLogsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAuditLogsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClientIp")
        private String clientIp;

        @com.aliyun.core.annotation.NameInMap("ClientPort")
        private String clientPort;

        @com.aliyun.core.annotation.NameInMap("ClientUa")
        private String clientUa;

        @com.aliyun.core.annotation.NameInMap("ColumnName")
        private String columnName;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private Long creationTime;

        @com.aliyun.core.annotation.NameInMap("DatabaseName")
        private String databaseName;

        @com.aliyun.core.annotation.NameInMap("EffectRow")
        private Long effectRow;

        @com.aliyun.core.annotation.NameInMap("ExecuteStatus")
        private Integer executeStatus;

        @com.aliyun.core.annotation.NameInMap("ExecuteTime")
        private Long executeTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("InWhiteList")
        private Boolean inWhiteList;

        @com.aliyun.core.annotation.NameInMap("InstanceAuditStatus")
        private String instanceAuditStatus;

        @com.aliyun.core.annotation.NameInMap("InstanceDescription")
        private String instanceDescription;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("IpType")
        private String ipType;

        @com.aliyun.core.annotation.NameInMap("LogSource")
        private String logSource;

        @com.aliyun.core.annotation.NameInMap("LogTime")
        private Long logTime;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("OperateType")
        private String operateType;

        @com.aliyun.core.annotation.NameInMap("OssObjectKey")
        private String ossObjectKey;

        @com.aliyun.core.annotation.NameInMap("PackageName")
        private String packageName;

        @com.aliyun.core.annotation.NameInMap("ProductCode")
        private String productCode;

        @com.aliyun.core.annotation.NameInMap("ProductId")
        private Long productId;

        @com.aliyun.core.annotation.NameInMap("RuleCategory")
        private String ruleCategory;

        @com.aliyun.core.annotation.NameInMap("RuleId")
        private String ruleId;

        @com.aliyun.core.annotation.NameInMap("RuleName")
        private String ruleName;

        @com.aliyun.core.annotation.NameInMap("SqlText")
        private String sqlText;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        @com.aliyun.core.annotation.NameInMap("UserId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("UserName")
        private String userName;

        @com.aliyun.core.annotation.NameInMap("WarnLevel")
        private String warnLevel;

        @com.aliyun.core.annotation.NameInMap("WarnLevelName")
        private String warnLevelName;

        private Items(Builder builder) {
            this.clientIp = builder.clientIp;
            this.clientPort = builder.clientPort;
            this.clientUa = builder.clientUa;
            this.columnName = builder.columnName;
            this.creationTime = builder.creationTime;
            this.databaseName = builder.databaseName;
            this.effectRow = builder.effectRow;
            this.executeStatus = builder.executeStatus;
            this.executeTime = builder.executeTime;
            this.id = builder.id;
            this.inWhiteList = builder.inWhiteList;
            this.instanceAuditStatus = builder.instanceAuditStatus;
            this.instanceDescription = builder.instanceDescription;
            this.instanceName = builder.instanceName;
            this.ipType = builder.ipType;
            this.logSource = builder.logSource;
            this.logTime = builder.logTime;
            this.message = builder.message;
            this.operateType = builder.operateType;
            this.ossObjectKey = builder.ossObjectKey;
            this.packageName = builder.packageName;
            this.productCode = builder.productCode;
            this.productId = builder.productId;
            this.ruleCategory = builder.ruleCategory;
            this.ruleId = builder.ruleId;
            this.ruleName = builder.ruleName;
            this.sqlText = builder.sqlText;
            this.tableName = builder.tableName;
            this.userId = builder.userId;
            this.userName = builder.userName;
            this.warnLevel = builder.warnLevel;
            this.warnLevelName = builder.warnLevelName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return clientIp
         */
        public String getClientIp() {
            return this.clientIp;
        }

        /**
         * @return clientPort
         */
        public String getClientPort() {
            return this.clientPort;
        }

        /**
         * @return clientUa
         */
        public String getClientUa() {
            return this.clientUa;
        }

        /**
         * @return columnName
         */
        public String getColumnName() {
            return this.columnName;
        }

        /**
         * @return creationTime
         */
        public Long getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return databaseName
         */
        public String getDatabaseName() {
            return this.databaseName;
        }

        /**
         * @return effectRow
         */
        public Long getEffectRow() {
            return this.effectRow;
        }

        /**
         * @return executeStatus
         */
        public Integer getExecuteStatus() {
            return this.executeStatus;
        }

        /**
         * @return executeTime
         */
        public Long getExecuteTime() {
            return this.executeTime;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return inWhiteList
         */
        public Boolean getInWhiteList() {
            return this.inWhiteList;
        }

        /**
         * @return instanceAuditStatus
         */
        public String getInstanceAuditStatus() {
            return this.instanceAuditStatus;
        }

        /**
         * @return instanceDescription
         */
        public String getInstanceDescription() {
            return this.instanceDescription;
        }

        /**
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return ipType
         */
        public String getIpType() {
            return this.ipType;
        }

        /**
         * @return logSource
         */
        public String getLogSource() {
            return this.logSource;
        }

        /**
         * @return logTime
         */
        public Long getLogTime() {
            return this.logTime;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return operateType
         */
        public String getOperateType() {
            return this.operateType;
        }

        /**
         * @return ossObjectKey
         */
        public String getOssObjectKey() {
            return this.ossObjectKey;
        }

        /**
         * @return packageName
         */
        public String getPackageName() {
            return this.packageName;
        }

        /**
         * @return productCode
         */
        public String getProductCode() {
            return this.productCode;
        }

        /**
         * @return productId
         */
        public Long getProductId() {
            return this.productId;
        }

        /**
         * @return ruleCategory
         */
        public String getRuleCategory() {
            return this.ruleCategory;
        }

        /**
         * @return ruleId
         */
        public String getRuleId() {
            return this.ruleId;
        }

        /**
         * @return ruleName
         */
        public String getRuleName() {
            return this.ruleName;
        }

        /**
         * @return sqlText
         */
        public String getSqlText() {
            return this.sqlText;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return userName
         */
        public String getUserName() {
            return this.userName;
        }

        /**
         * @return warnLevel
         */
        public String getWarnLevel() {
            return this.warnLevel;
        }

        /**
         * @return warnLevelName
         */
        public String getWarnLevelName() {
            return this.warnLevelName;
        }

        public static final class Builder {
            private String clientIp; 
            private String clientPort; 
            private String clientUa; 
            private String columnName; 
            private Long creationTime; 
            private String databaseName; 
            private Long effectRow; 
            private Integer executeStatus; 
            private Long executeTime; 
            private Long id; 
            private Boolean inWhiteList; 
            private String instanceAuditStatus; 
            private String instanceDescription; 
            private String instanceName; 
            private String ipType; 
            private String logSource; 
            private Long logTime; 
            private String message; 
            private String operateType; 
            private String ossObjectKey; 
            private String packageName; 
            private String productCode; 
            private Long productId; 
            private String ruleCategory; 
            private String ruleId; 
            private String ruleName; 
            private String sqlText; 
            private String tableName; 
            private String userId; 
            private String userName; 
            private String warnLevel; 
            private String warnLevelName; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.clientIp = model.clientIp;
                this.clientPort = model.clientPort;
                this.clientUa = model.clientUa;
                this.columnName = model.columnName;
                this.creationTime = model.creationTime;
                this.databaseName = model.databaseName;
                this.effectRow = model.effectRow;
                this.executeStatus = model.executeStatus;
                this.executeTime = model.executeTime;
                this.id = model.id;
                this.inWhiteList = model.inWhiteList;
                this.instanceAuditStatus = model.instanceAuditStatus;
                this.instanceDescription = model.instanceDescription;
                this.instanceName = model.instanceName;
                this.ipType = model.ipType;
                this.logSource = model.logSource;
                this.logTime = model.logTime;
                this.message = model.message;
                this.operateType = model.operateType;
                this.ossObjectKey = model.ossObjectKey;
                this.packageName = model.packageName;
                this.productCode = model.productCode;
                this.productId = model.productId;
                this.ruleCategory = model.ruleCategory;
                this.ruleId = model.ruleId;
                this.ruleName = model.ruleName;
                this.sqlText = model.sqlText;
                this.tableName = model.tableName;
                this.userId = model.userId;
                this.userName = model.userName;
                this.warnLevel = model.warnLevel;
                this.warnLevelName = model.warnLevelName;
            } 

            /**
             * <p>The IP address of the client in the query.</p>
             * 
             * <strong>example:</strong>
             * <p>100.104.16.251</p>
             */
            public Builder clientIp(String clientIp) {
                this.clientIp = clientIp;
                return this;
            }

            /**
             * <p>The port number of the client in the query.</p>
             * 
             * <strong>example:</strong>
             * <p>53815</p>
             */
            public Builder clientPort(String clientPort) {
                this.clientPort = clientPort;
                return this;
            }

            /**
             * <p>The type of the client.</p>
             * 
             * <strong>example:</strong>
             * <p>mysql</p>
             */
            public Builder clientUa(String clientUa) {
                this.clientUa = clientUa;
                return this;
            }

            /**
             * <p>The column name.</p>
             * 
             * <strong>example:</strong>
             * <p>ds</p>
             */
            public Builder columnName(String columnName) {
                this.columnName = columnName;
                return this;
            }

            /**
             * <p>The alert time. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1536751124000</p>
             */
            public Builder creationTime(Long creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The database name.</p>
             * 
             * <strong>example:</strong>
             * <p>chngc_b2b_migration_sh</p>
             */
            public Builder databaseName(String databaseName) {
                this.databaseName = databaseName;
                return this;
            }

            /**
             * <p>The number of affected rows.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder effectRow(Long effectRow) {
                this.effectRow = effectRow;
                return this;
            }

            /**
             * <p>The execution status. Valid values:</p>
             * <ul>
             * <li>0: Failed.</li>
             * <li>1: Succeeded.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executeStatus(Integer executeStatus) {
                this.executeStatus = executeStatus;
                return this;
            }

            /**
             * <p>The execution duration. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1751870592000</p>
             */
            public Builder executeTime(Long executeTime) {
                this.executeTime = executeTime;
                return this;
            }

            /**
             * <p>The primary key ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Indicates whether the alert is in the whitelist.</p>
             * 
             * <strong>example:</strong>
             * <p>True</p>
             */
            public Builder inWhiteList(Boolean inWhiteList) {
                this.inWhiteList = inWhiteList;
                return this;
            }

            /**
             * <p>The audit status of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder instanceAuditStatus(String instanceAuditStatus) {
                this.instanceAuditStatus = instanceAuditStatus;
                return this;
            }

            /**
             * <p>The description of the data asset instance.</p>
             * 
             * <strong>example:</strong>
             * <p>instance dscription</p>
             */
            public Builder instanceDescription(String instanceDescription) {
                this.instanceDescription = instanceDescription;
                return this;
            }

            /**
             * <p>The alias of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>test-instance-003</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The network type. Valid values:</p>
             * <ul>
             * <li><p><strong>default</strong>: Non-Alibaba Cloud services. This is the default value.</p>
             * </li>
             * <li><p><strong>aliyun</strong>: Alibaba Cloud services.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>aliyun</p>
             */
            public Builder ipType(String ipType) {
                this.ipType = ipType;
                return this;
            }

            /**
             * <p>The data source.</p>
             * 
             * <strong>example:</strong>
             * <p>SLOW_SQL</p>
             */
            public Builder logSource(String logSource) {
                this.logSource = logSource;
                return this;
            }

            /**
             * <p>The log execution time. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1751870592000</p>
             */
            public Builder logTime(Long logTime) {
                this.logTime = logTime;
                return this;
            }

            /**
             * <p>The content of the raw log.</p>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The operation type.</p>
             * 
             * <strong>example:</strong>
             * <p>Drop</p>
             */
            public Builder operateType(String operateType) {
                this.operateType = operateType;
                return this;
            }

            /**
             * <p>The key of the OSS object.</p>
             * 
             * <strong>example:</strong>
             * <p>N.A</p>
             */
            public Builder ossObjectKey(String ossObjectKey) {
                this.ossObjectKey = ossObjectKey;
                return this;
            }

            /**
             * <p>The name of the MaxCompute package.</p>
             * 
             * <strong>example:</strong>
             * <p>test01</p>
             */
            public Builder packageName(String packageName) {
                this.packageName = packageName;
                return this;
            }

            /**
             * <p>The name of the service to which the data asset belongs, such as RDS, PolarDB, or PolarDB-X 2.0.</p>
             * 
             * <strong>example:</strong>
             * <p>RDS</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * <p>The ID of the service to which the data object belongs. Valid values:</p>
             * <ul>
             * <li>3: ADB-MYSQL</li>
             * <li>5: RDS</li>
             * <li>7: PolarDB-X</li>
             * <li>8: PolarDB</li>
             * <li>9: ADB-PG</li>
             * <li>11: MongoDB</li>
             * <li>25: Redis</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder productId(Long productId) {
                this.productId = productId;
                return this;
            }

            /**
             * <p>The rule type.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder ruleCategory(String ruleCategory) {
                this.ruleCategory = ruleCategory;
                return this;
            }

            /**
             * <p>The ID of the audit rule.</p>
             * 
             * <strong>example:</strong>
             * <p>9953411</p>
             */
            public Builder ruleId(String ruleId) {
                this.ruleId = ruleId;
                return this;
            }

            /**
             * <p>The name of the audit rule.</p>
             * 
             * <strong>example:</strong>
             * <p>name</p>
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            /**
             * <p>The SQL statement.</p>
             * 
             * <strong>example:</strong>
             * <p>select * from test03</p>
             */
            public Builder sqlText(String sqlText) {
                this.sqlText = sqlText;
                return this;
            }

            /**
             * <p>The name of the table used in the query.</p>
             * 
             * <strong>example:</strong>
             * <p>it_table</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * <p>The user UID.</p>
             * 
             * <strong>example:</strong>
             * <p>19********94</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The username.</p>
             * 
             * <strong>example:</strong>
             * <p>admin</p>
             */
            public Builder userName(String userName) {
                this.userName = userName;
                return this;
            }

            /**
             * <p>The risk level. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Low risk.</li>
             * <li><strong>2</strong>: Medium risk.</li>
             * <li><strong>3</strong>: High risk.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder warnLevel(String warnLevel) {
                this.warnLevel = warnLevel;
                return this;
            }

            /**
             * <p>The name of the risk level. Valid values:</p>
             * <ul>
             * <li>Low risk.</li>
             * <li>Medium risk.</li>
             * <li>High risk.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder warnLevelName(String warnLevelName) {
                this.warnLevelName = warnLevelName;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
