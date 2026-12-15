// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link ScheduledSQLConfiguration} extends {@link TeaModel}
 *
 * <p>ScheduledSQLConfiguration</p>
 */
public class ScheduledSQLConfiguration extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("dataFormat")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dataFormat;

    @com.aliyun.core.annotation.NameInMap("destEndpoint")
    @com.aliyun.core.annotation.Validation(required = true)
    private String destEndpoint;

    @com.aliyun.core.annotation.NameInMap("destLogstore")
    @com.aliyun.core.annotation.Validation(required = true)
    private String destLogstore;

    @com.aliyun.core.annotation.NameInMap("destProject")
    @com.aliyun.core.annotation.Validation(required = true)
    private String destProject;

    @com.aliyun.core.annotation.NameInMap("destRoleArn")
    @com.aliyun.core.annotation.Validation(required = true)
    private String destRoleArn;

    @com.aliyun.core.annotation.NameInMap("forceComplete")
    private Boolean forceComplete;

    @com.aliyun.core.annotation.NameInMap("fromTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long fromTime;

    @com.aliyun.core.annotation.NameInMap("fromTimeExpr")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fromTimeExpr;

    @com.aliyun.core.annotation.NameInMap("maxConcurrency")
    @com.aliyun.core.annotation.Validation(maximum = 3, minimum = 1)
    private Long maxConcurrency;

    @com.aliyun.core.annotation.NameInMap("maxRetries")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long maxRetries;

    @com.aliyun.core.annotation.NameInMap("maxRunTimeInSeconds")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long maxRunTimeInSeconds;

    @com.aliyun.core.annotation.NameInMap("parameters")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> parameters;

    @com.aliyun.core.annotation.NameInMap("resourcePool")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourcePool;

    @com.aliyun.core.annotation.NameInMap("roleArn")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleArn;

    @com.aliyun.core.annotation.NameInMap("script")
    @com.aliyun.core.annotation.Validation(required = true)
    private String script;

    @com.aliyun.core.annotation.NameInMap("sourceLogstore")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceLogstore;

    @com.aliyun.core.annotation.NameInMap("sqlType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sqlType;

    @com.aliyun.core.annotation.NameInMap("toTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long toTime;

    @com.aliyun.core.annotation.NameInMap("toTimeExpr")
    @com.aliyun.core.annotation.Validation(required = true)
    private String toTimeExpr;

    @com.aliyun.core.annotation.NameInMap("usingExactlyOnce")
    private Boolean usingExactlyOnce;

    private ScheduledSQLConfiguration(Builder builder) {
        this.dataFormat = builder.dataFormat;
        this.destEndpoint = builder.destEndpoint;
        this.destLogstore = builder.destLogstore;
        this.destProject = builder.destProject;
        this.destRoleArn = builder.destRoleArn;
        this.forceComplete = builder.forceComplete;
        this.fromTime = builder.fromTime;
        this.fromTimeExpr = builder.fromTimeExpr;
        this.maxConcurrency = builder.maxConcurrency;
        this.maxRetries = builder.maxRetries;
        this.maxRunTimeInSeconds = builder.maxRunTimeInSeconds;
        this.parameters = builder.parameters;
        this.resourcePool = builder.resourcePool;
        this.roleArn = builder.roleArn;
        this.script = builder.script;
        this.sourceLogstore = builder.sourceLogstore;
        this.sqlType = builder.sqlType;
        this.toTime = builder.toTime;
        this.toTimeExpr = builder.toTimeExpr;
        this.usingExactlyOnce = builder.usingExactlyOnce;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ScheduledSQLConfiguration create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataFormat
     */
    public String getDataFormat() {
        return this.dataFormat;
    }

    /**
     * @return destEndpoint
     */
    public String getDestEndpoint() {
        return this.destEndpoint;
    }

    /**
     * @return destLogstore
     */
    public String getDestLogstore() {
        return this.destLogstore;
    }

    /**
     * @return destProject
     */
    public String getDestProject() {
        return this.destProject;
    }

    /**
     * @return destRoleArn
     */
    public String getDestRoleArn() {
        return this.destRoleArn;
    }

    /**
     * @return forceComplete
     */
    public Boolean getForceComplete() {
        return this.forceComplete;
    }

    /**
     * @return fromTime
     */
    public Long getFromTime() {
        return this.fromTime;
    }

    /**
     * @return fromTimeExpr
     */
    public String getFromTimeExpr() {
        return this.fromTimeExpr;
    }

    /**
     * @return maxConcurrency
     */
    public Long getMaxConcurrency() {
        return this.maxConcurrency;
    }

    /**
     * @return maxRetries
     */
    public Long getMaxRetries() {
        return this.maxRetries;
    }

    /**
     * @return maxRunTimeInSeconds
     */
    public Long getMaxRunTimeInSeconds() {
        return this.maxRunTimeInSeconds;
    }

    /**
     * @return parameters
     */
    public java.util.Map<String, ?> getParameters() {
        return this.parameters;
    }

    /**
     * @return resourcePool
     */
    public String getResourcePool() {
        return this.resourcePool;
    }

    /**
     * @return roleArn
     */
    public String getRoleArn() {
        return this.roleArn;
    }

    /**
     * @return script
     */
    public String getScript() {
        return this.script;
    }

    /**
     * @return sourceLogstore
     */
    public String getSourceLogstore() {
        return this.sourceLogstore;
    }

    /**
     * @return sqlType
     */
    public String getSqlType() {
        return this.sqlType;
    }

    /**
     * @return toTime
     */
    public Long getToTime() {
        return this.toTime;
    }

    /**
     * @return toTimeExpr
     */
    public String getToTimeExpr() {
        return this.toTimeExpr;
    }

    /**
     * @return usingExactlyOnce
     */
    public Boolean getUsingExactlyOnce() {
        return this.usingExactlyOnce;
    }

    public static final class Builder {
        private String dataFormat; 
        private String destEndpoint; 
        private String destLogstore; 
        private String destProject; 
        private String destRoleArn; 
        private Boolean forceComplete; 
        private Long fromTime; 
        private String fromTimeExpr; 
        private Long maxConcurrency; 
        private Long maxRetries; 
        private Long maxRunTimeInSeconds; 
        private java.util.Map<String, ?> parameters; 
        private String resourcePool; 
        private String roleArn; 
        private String script; 
        private String sourceLogstore; 
        private String sqlType; 
        private Long toTime; 
        private String toTimeExpr; 
        private Boolean usingExactlyOnce; 

        private Builder() {
        } 

        private Builder(ScheduledSQLConfiguration model) {
            this.dataFormat = model.dataFormat;
            this.destEndpoint = model.destEndpoint;
            this.destLogstore = model.destLogstore;
            this.destProject = model.destProject;
            this.destRoleArn = model.destRoleArn;
            this.forceComplete = model.forceComplete;
            this.fromTime = model.fromTime;
            this.fromTimeExpr = model.fromTimeExpr;
            this.maxConcurrency = model.maxConcurrency;
            this.maxRetries = model.maxRetries;
            this.maxRunTimeInSeconds = model.maxRunTimeInSeconds;
            this.parameters = model.parameters;
            this.resourcePool = model.resourcePool;
            this.roleArn = model.roleArn;
            this.script = model.script;
            this.sourceLogstore = model.sourceLogstore;
            this.sqlType = model.sqlType;
            this.toTime = model.toTime;
            this.toTimeExpr = model.toTimeExpr;
            this.usingExactlyOnce = model.usingExactlyOnce;
        } 

        /**
         * <p>The write mode. Three configurations are supported: log2log, log2metric, and metric2metric.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>log2log</p>
         */
        public Builder dataFormat(String dataFormat) {
            this.dataFormat = dataFormat;
            return this;
        }

        /**
         * <p>The destination endpoint.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-intranet.log.aliyuncs.com</p>
         */
        public Builder destEndpoint(String destEndpoint) {
            this.destEndpoint = destEndpoint;
            return this;
        }

        /**
         * <p>The destination logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dest-logstore-demo</p>
         */
        public Builder destLogstore(String destLogstore) {
            this.destLogstore = destLogstore;
            return this;
        }

        /**
         * <p>The destination project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>project-demo</p>
         */
        public Builder destProject(String destProject) {
            this.destProject = destProject;
            return this;
        }

        /**
         * <p>The ARN of the role used to write data to the destination.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::123456789:role/aliyunlogetlrole</p>
         */
        public Builder destRoleArn(String destRoleArn) {
            this.destRoleArn = destRoleArn;
            return this;
        }

        /**
         * <p>Specifies whether to ensure accurate computation results.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder forceComplete(Boolean forceComplete) {
            this.forceComplete = forceComplete;
            return this;
        }

        /**
         * <p>The start time. For more information, see <a href="https://help.aliyun.com/document_detail/286459.html">From Logstore to MetricStore</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1712592000</p>
         */
        public Builder fromTime(Long fromTime) {
            this.fromTime = fromTime;
            return this;
        }

        /**
         * <p>The start of the SQL time window.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>@m-1m</p>
         */
        public Builder fromTimeExpr(String fromTimeExpr) {
            this.fromTimeExpr = fromTimeExpr;
            return this;
        }

        /**
         * <p>The concurrency.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxConcurrency(Long maxConcurrency) {
            this.maxConcurrency = maxConcurrency;
            return this;
        }

        /**
         * <p>The maximum number of retries upon SQL timeout. Valid values: 1 to 100.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxRetries(Long maxRetries) {
            this.maxRetries = maxRetries;
            return this;
        }

        /**
         * <p>The maximum timeout period for SQL execution. Unit: seconds. Valid values: 60 to 1800.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        public Builder maxRunTimeInSeconds(Long maxRunTimeInSeconds) {
            this.maxRunTimeInSeconds = maxRunTimeInSeconds;
            return this;
        }

        /**
         * <p>The SQL configuration. For more information, see <a href="https://help.aliyun.com/document_detail/286459.html">From Logstore to MetricStore</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   addLabels: &quot;{}&quot;,
         *   hashLabels: &quot;[]&quot;,
         *   labelKeys: &quot;[&quot;your label1&quot;,&quot;your label2&quot;]&quot;,
         *   metricKeys: &quot;[&quot;your Indicator1&quot;,&quot;your Indicator2&quot;]&quot;,
         *   metricName: &quot;&quot;,
         *   timeKey: &quot;&quot;
         * }</p>
         */
        public Builder parameters(java.util.Map<String, ?> parameters) {
            this.parameters = parameters;
            return this;
        }

        /**
         * <p>The resource pool type. A value of enhanced indicates the enhanced resource pool.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>enhanced</p>
         */
        public Builder resourcePool(String resourcePool) {
            this.resourcePool = resourcePool;
            return this;
        }

        /**
         * <p>The Alibaba Cloud Resource Name (ARN) of the role used to execute the SQL statement.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::123456789:role/aliyunlogetlrole</p>
         */
        public Builder roleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }

        /**
         * <p>The analytic statement of the scheduled query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| select *</li>
         * </ul>
         */
        public Builder script(String script) {
            this.script = script;
            return this;
        }

        /**
         * <p>The source logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>source-logstore-demo</p>
         */
        public Builder sourceLogstore(String sourceLogstore) {
            this.sourceLogstore = sourceLogstore;
            return this;
        }

        /**
         * <p>The SQL type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>searchQuery</p>
         */
        public Builder sqlType(String sqlType) {
            this.sqlType = sqlType;
            return this;
        }

        /**
         * <p>The end time. For more information, see <a href="https://help.aliyun.com/document_detail/286459.html">From Logstore to MetricStore</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder toTime(Long toTime) {
            this.toTime = toTime;
            return this;
        }

        /**
         * <p>The end of the SQL time window.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>@m</p>
         */
        public Builder toTimeExpr(String toTimeExpr) {
            this.toTimeExpr = toTimeExpr;
            return this;
        }

        /**
         * <p>Specifies whether to use the Exactly-Once write protocol.</p>
         */
        public Builder usingExactlyOnce(Boolean usingExactlyOnce) {
            this.usingExactlyOnce = usingExactlyOnce;
            return this;
        }

        public ScheduledSQLConfiguration build() {
            return new ScheduledSQLConfiguration(this);
        } 

    } 

}
