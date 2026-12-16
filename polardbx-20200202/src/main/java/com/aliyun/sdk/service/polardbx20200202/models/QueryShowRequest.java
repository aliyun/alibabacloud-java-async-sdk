// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardbx20200202.models;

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
 * {@link QueryShowRequest} extends {@link RequestModel}
 *
 * <p>QueryShowRequest</p>
 */
public class QueryShowRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DatabaseName")
    private String databaseName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Full")
    private Boolean full;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Key")
    @com.aliyun.core.annotation.Validation(required = true)
    private String key;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TableName")
    private String tableName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VariableName")
    private String variableName;

    private QueryShowRequest(Builder builder) {
        super(builder);
        this.DBInstanceId = builder.DBInstanceId;
        this.databaseName = builder.databaseName;
        this.full = builder.full;
        this.key = builder.key;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.regionId = builder.regionId;
        this.tableName = builder.tableName;
        this.variableName = builder.variableName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryShowRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return databaseName
     */
    public String getDatabaseName() {
        return this.databaseName;
    }

    /**
     * @return full
     */
    public Boolean getFull() {
        return this.full;
    }

    /**
     * @return key
     */
    public String getKey() {
        return this.key;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * @return variableName
     */
    public String getVariableName() {
        return this.variableName;
    }

    public static final class Builder extends Request.Builder<QueryShowRequest, Builder> {
        private String DBInstanceId; 
        private String databaseName; 
        private Boolean full; 
        private String key; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String regionId; 
        private String tableName; 
        private String variableName; 

        private Builder() {
            super();
        } 

        private Builder(QueryShowRequest request) {
            super(request);
            this.DBInstanceId = request.DBInstanceId;
            this.databaseName = request.databaseName;
            this.full = request.full;
            this.key = request.key;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.regionId = request.regionId;
            this.tableName = request.tableName;
            this.variableName = request.variableName;
        } 

        /**
         * <p>The ID of the PolarDB-X instance to be queried.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pxc-bp1xxxxxxxxxxxxxx</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>The database name. This parameter is required when Key is set to CREATE_DATABASE, CREATE_TABLE, TABLES, BROADCASTS, TABLEGROUP, TOPOLOGY, TABLE_INFO, TRANS, COLUMNAR_TRANS, METADATA_LOCK, DDL, DDL_RESULT, DDL_STATUS, or SEQUENCES. The name must be 1 to 64 characters in length and can contain letters, digits, underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        public Builder databaseName(String databaseName) {
            this.putQueryParameter("DatabaseName", databaseName);
            this.databaseName = databaseName;
            return this;
        }

        /**
         * <p>Specifies whether to request extended results. Default value: <code>false</code>. For example, when you query <code>PROCESSLIST</code>, you can set this parameter to <code>true</code> to obtain the complete SQL text. This option must be supported by the target kernel.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder full(Boolean full) {
            this.putQueryParameter("Full", full);
            this.full = full;
            return this;
        }

        /**
         * <p>The query type. For the requirements on specifying the database name and table name, see the metric description of the DatabaseName and TableName parameters. For the SQL statement corresponding to each query type, see the operation description of QueryShow.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLES</p>
         */
        public Builder key(String key) {
            this.putQueryParameter("Key", key);
            this.key = key;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The maximum number of rows to return per page. Valid values: 1 to 100. Default value: 20. To use Alibaba Cloud CLI to automatically retrieve all paginated results, specify <code>--pager path=Data TotalCount=TotalNumber</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the region where the instance resides.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The table name. When Key is set to CREATE_TABLE, TOPOLOGY, TABLE_INFO, or METADATA_LOCK, both TableName and DatabaseName are required. Specify the original table name, which must be 1 to 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder tableName(String tableName) {
            this.putQueryParameter("TableName", tableName);
            this.tableName = tableName;
            return this;
        }

        /**
         * <p>The global variable name. This parameter is used only when Key is set to <code>VARIABLES</code>. Specify a complete variable name of 1 to 64 characters for exact match. If this parameter is not specified, all global variables are queried.</p>
         * 
         * <strong>example:</strong>
         * <p>max_connections</p>
         */
        public Builder variableName(String variableName) {
            this.putQueryParameter("VariableName", variableName);
            this.variableName = variableName;
            return this;
        }

        @Override
        public QueryShowRequest build() {
            return new QueryShowRequest(this);
        } 

    } 

}
