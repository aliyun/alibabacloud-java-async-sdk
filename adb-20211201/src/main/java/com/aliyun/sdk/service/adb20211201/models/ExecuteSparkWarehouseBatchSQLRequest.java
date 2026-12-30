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
 * {@link ExecuteSparkWarehouseBatchSQLRequest} extends {@link RequestModel}
 *
 * <p>ExecuteSparkWarehouseBatchSQLRequest</p>
 */
public class ExecuteSparkWarehouseBatchSQLRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Agency")
    private String agency;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExecuteResultLimit")
    private Long executeResultLimit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExecuteTimeLimitInSeconds")
    private Long executeTimeLimitInSeconds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Query")
    @com.aliyun.core.annotation.Validation(required = true)
    private String query;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResourceGroupName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceGroupName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RuntimeConfig")
    private String runtimeConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Schema")
    private String schema;

    private ExecuteSparkWarehouseBatchSQLRequest(Builder builder) {
        super(builder);
        this.agency = builder.agency;
        this.DBClusterId = builder.DBClusterId;
        this.executeResultLimit = builder.executeResultLimit;
        this.executeTimeLimitInSeconds = builder.executeTimeLimitInSeconds;
        this.query = builder.query;
        this.resourceGroupName = builder.resourceGroupName;
        this.runtimeConfig = builder.runtimeConfig;
        this.schema = builder.schema;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExecuteSparkWarehouseBatchSQLRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agency
     */
    public String getAgency() {
        return this.agency;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return executeResultLimit
     */
    public Long getExecuteResultLimit() {
        return this.executeResultLimit;
    }

    /**
     * @return executeTimeLimitInSeconds
     */
    public Long getExecuteTimeLimitInSeconds() {
        return this.executeTimeLimitInSeconds;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return resourceGroupName
     */
    public String getResourceGroupName() {
        return this.resourceGroupName;
    }

    /**
     * @return runtimeConfig
     */
    public String getRuntimeConfig() {
        return this.runtimeConfig;
    }

    /**
     * @return schema
     */
    public String getSchema() {
        return this.schema;
    }

    public static final class Builder extends Request.Builder<ExecuteSparkWarehouseBatchSQLRequest, Builder> {
        private String agency; 
        private String DBClusterId; 
        private Long executeResultLimit; 
        private Long executeTimeLimitInSeconds; 
        private String query; 
        private String resourceGroupName; 
        private String runtimeConfig; 
        private String schema; 

        private Builder() {
            super();
        } 

        private Builder(ExecuteSparkWarehouseBatchSQLRequest request) {
            super(request);
            this.agency = request.agency;
            this.DBClusterId = request.DBClusterId;
            this.executeResultLimit = request.executeResultLimit;
            this.executeTimeLimitInSeconds = request.executeTimeLimitInSeconds;
            this.query = request.query;
            this.resourceGroupName = request.resourceGroupName;
            this.runtimeConfig = request.runtimeConfig;
            this.schema = request.schema;
        } 

        /**
         * <p>The client type specified by the customer for the submission. It can be any valid English string, such as Aliyun Dataworks.</p>
         * 
         * <strong>example:</strong>
         * <p>Dataworks。</p>
         */
        public Builder agency(String agency) {
            this.putBodyParameter("Agency", agency);
            this.agency = agency;
            return this;
        }

        /**
         * <p>The cluster ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>amv-bp11q28kvl688****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putBodyParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The maximum amount of sampled data to be written to OSS. Unit: MB. Default value: 4096. Because the size of compressed files is difficult to estimate accurately, the actual amount of data written to OSS will be less than the configured value.</p>
         * 
         * <strong>example:</strong>
         * <p>4096</p>
         */
        public Builder executeResultLimit(Long executeResultLimit) {
            this.putBodyParameter("ExecuteResultLimit", executeResultLimit);
            this.executeResultLimit = executeResultLimit;
            return this;
        }

        /**
         * <p>The maximum allowed execution duration. Unit: seconds. If a batch of SQL statements fails to be executed successfully for a long time after submission, it is marked as a timeout failure. Default value: 360000, which is equivalent to 100 hours.</p>
         * 
         * <strong>example:</strong>
         * <p>3600000</p>
         */
        public Builder executeTimeLimitInSeconds(Long executeTimeLimitInSeconds) {
            this.putBodyParameter("ExecuteTimeLimitInSeconds", executeTimeLimitInSeconds);
            this.executeTimeLimitInSeconds = executeTimeLimitInSeconds;
            return this;
        }

        /**
         * <p>The SQL statements to be executed in batches. Separate multiple SQL statements with semicolons (;). The execution engine executes these SQL statements sequentially in the same session.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CREATE TABLE user(id INT, name STRING);
         * INSERT INTO t VALUE(1, &quot;Bob&quot;);
         * SELECT * FROM t;</p>
         */
        public Builder query(String query) {
            this.putBodyParameter("Query", query);
            this.query = query;
            return this;
        }

        /**
         * <p>The resource group name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder resourceGroupName(String resourceGroupName) {
            this.putBodyParameter("ResourceGroupName", resourceGroupName);
            this.resourceGroupName = resourceGroupName;
            return this;
        }

        /**
         * <p>The additional runtime parameters for SQL execution. The input must be a JSON string.</p>
         * <p>You can specify all runtime SQL configurations documented in the official Apache Spark documentation.</p>
         * <p>This parameter also includes control parameters for the current API to control the behavior of writing data to OSS. The descriptions are as follows:</p>
         * <p>‒ <code>spark.adb.sqlOutputFormat</code>: the file format of the data written to OSS. Default value: <code>CSV</code>. Valid values: <code>CSV</code> and <code>JSON</code>.</p>
         * <p>‒ <code>spark.adb.sqlOutputPartitions</code>: the number of partitions for the SQL results written to OSS. Default value: 1.</p>
         * <p>‒ <code>spark.adb.sqlOutputLocation</code>: the OSS path to which the data is written. The sampled SQL execution results are written to this path. If this parameter is left empty, the sampled SQL execution results are not written to OSS.</p>
         * <p>‒ <code>spark.adb.sqlIgnorePersistError</code>: specifies whether to ignore errors that occur when writing sampled results. Default value: <code>false</code>. If this parameter is set to <code>true</code>, the execution process is not interrupted when the SQL statement is executed successfully but the sampled results fail to be written to OSS.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *  &quot;OSSURL&quot;: &quot;oss://testBucketname/&quot;
         * }</p>
         */
        public Builder runtimeConfig(String runtimeConfig) {
            this.putBodyParameter("RuntimeConfig", runtimeConfig);
            this.runtimeConfig = runtimeConfig;
            return this;
        }

        /**
         * <p>The database name.</p>
         * 
         * <strong>example:</strong>
         * <p>adb_demo</p>
         */
        public Builder schema(String schema) {
            this.putBodyParameter("Schema", schema);
            this.schema = schema;
            return this;
        }

        @Override
        public ExecuteSparkWarehouseBatchSQLRequest build() {
            return new ExecuteSparkWarehouseBatchSQLRequest(this);
        } 

    } 

}
