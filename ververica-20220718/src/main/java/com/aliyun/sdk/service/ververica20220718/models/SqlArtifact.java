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
 * {@link SqlArtifact} extends {@link TeaModel}
 *
 * <p>SqlArtifact</p>
 */
public class SqlArtifact extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("additionalDependencies")
    private java.util.List<String> additionalDependencies;

    @com.aliyun.core.annotation.NameInMap("sqlScript")
    private String sqlScript;

    private SqlArtifact(Builder builder) {
        this.additionalDependencies = builder.additionalDependencies;
        this.sqlScript = builder.sqlScript;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SqlArtifact create() {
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
     * @return sqlScript
     */
    public String getSqlScript() {
        return this.sqlScript;
    }

    public static final class Builder {
        private java.util.List<String> additionalDependencies; 
        private String sqlScript; 

        private Builder() {
        } 

        private Builder(SqlArtifact model) {
            this.additionalDependencies = model.additionalDependencies;
            this.sqlScript = model.sqlScript;
        } 

        /**
         * <p>The additional dependency files. If you want to use dependencies such as UDFs, connectors, and formats that are not registered on Ververica Platform (VVP), you need to configure this parameter. You do not need to configure this parameter for dependencies that are registered on VVP.</p>
         */
        public Builder additionalDependencies(java.util.List<String> additionalDependencies) {
            this.additionalDependencies = additionalDependencies;
            return this;
        }

        /**
         * <p>The script of the SQL deployment.</p>
         * 
         * <strong>example:</strong>
         * <p>CREATE TEMPORARY TABLE datagen_source(   name VARCHAR ) WITH (   &quot;connector&quot; = &quot;datagen&quot; ); CREATE TEMPORARY TABLE blackhole_sink(   name  VARCHAR ) with (   &quot;connector&quot; = &quot;blackhole&quot; ); INSERT INTO blackhole_sink SELECT name from datagen_source;</p>
         */
        public Builder sqlScript(String sqlScript) {
            this.sqlScript = sqlScript;
            return this;
        }

        public SqlArtifact build() {
            return new SqlArtifact(this);
        } 

    } 

}
