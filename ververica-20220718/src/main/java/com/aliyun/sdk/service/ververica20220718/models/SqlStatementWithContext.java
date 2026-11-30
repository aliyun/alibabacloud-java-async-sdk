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
 * {@link SqlStatementWithContext} extends {@link TeaModel}
 *
 * <p>SqlStatementWithContext</p>
 */
public class SqlStatementWithContext extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("additionalDependencies")
    private java.util.List<String> additionalDependencies;

    @com.aliyun.core.annotation.NameInMap("batchMode")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean batchMode;

    @com.aliyun.core.annotation.NameInMap("flinkConfiguration")
    private java.util.Map<String, ?> flinkConfiguration;

    @com.aliyun.core.annotation.NameInMap("statement")
    @com.aliyun.core.annotation.Validation(required = true)
    private String statement;

    @com.aliyun.core.annotation.NameInMap("versionName")
    private String versionName;

    private SqlStatementWithContext(Builder builder) {
        this.additionalDependencies = builder.additionalDependencies;
        this.batchMode = builder.batchMode;
        this.flinkConfiguration = builder.flinkConfiguration;
        this.statement = builder.statement;
        this.versionName = builder.versionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SqlStatementWithContext create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return additionalDependencies
     */
    public java.util.List<String> getAdditionalDependencies() {
        return this.additionalDependencies;
    }

    /**
     * @return batchMode
     */
    public Boolean getBatchMode() {
        return this.batchMode;
    }

    /**
     * @return flinkConfiguration
     */
    public java.util.Map<String, ?> getFlinkConfiguration() {
        return this.flinkConfiguration;
    }

    /**
     * @return statement
     */
    public String getStatement() {
        return this.statement;
    }

    /**
     * @return versionName
     */
    public String getVersionName() {
        return this.versionName;
    }

    public static final class Builder {
        private java.util.List<String> additionalDependencies; 
        private Boolean batchMode; 
        private java.util.Map<String, ?> flinkConfiguration; 
        private String statement; 
        private String versionName; 

        private Builder() {
        } 

        private Builder(SqlStatementWithContext model) {
            this.additionalDependencies = model.additionalDependencies;
            this.batchMode = model.batchMode;
            this.flinkConfiguration = model.flinkConfiguration;
            this.statement = model.statement;
            this.versionName = model.versionName;
        } 

        /**
         * <p>The additional dependencies.</p>
         */
        public Builder additionalDependencies(java.util.List<String> additionalDependencies) {
            this.additionalDependencies = additionalDependencies;
            return this;
        }

        /**
         * <p>Specifies whether the job is a batch job.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder batchMode(Boolean batchMode) {
            this.batchMode = batchMode;
            return this;
        }

        /**
         * <p>The Flink configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;execution.checkpointing.interval&quot;:&quot;180s&quot;}</p>
         */
        public Builder flinkConfiguration(java.util.Map<String, ?> flinkConfiguration) {
            this.flinkConfiguration = flinkConfiguration;
            return this;
        }

        /**
         * <p>The code content.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CREATE TEMPORARY TABLE datagen_source (
         *     name VARCHAR,
         *     score BIGINT
         * ) WITH (
         *    &quot;connector&quot; = &quot;datagen&quot;
         * );</p>
         */
        public Builder statement(String statement) {
            this.statement = statement;
            return this;
        }

        /**
         * <p>The DPI engine version.</p>
         * 
         * <strong>example:</strong>
         * <p>vvr-8.0.6-flink-1.17</p>
         */
        public Builder versionName(String versionName) {
            this.versionName = versionName;
            return this;
        }

        public SqlStatementWithContext build() {
            return new SqlStatementWithContext(this);
        } 

    } 

}
