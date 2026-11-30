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
 * {@link Artifact} extends {@link TeaModel}
 *
 * <p>Artifact</p>
 */
public class Artifact extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("cdcYamlArtifact")
    private CdcYamlArtifact cdcYamlArtifact;

    @com.aliyun.core.annotation.NameInMap("jarArtifact")
    private JarArtifact jarArtifact;

    @com.aliyun.core.annotation.NameInMap("kind")
    private String kind;

    @com.aliyun.core.annotation.NameInMap("pythonArtifact")
    private PythonArtifact pythonArtifact;

    @com.aliyun.core.annotation.NameInMap("sqlArtifact")
    private SqlArtifact sqlArtifact;

    private Artifact(Builder builder) {
        this.cdcYamlArtifact = builder.cdcYamlArtifact;
        this.jarArtifact = builder.jarArtifact;
        this.kind = builder.kind;
        this.pythonArtifact = builder.pythonArtifact;
        this.sqlArtifact = builder.sqlArtifact;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Artifact create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cdcYamlArtifact
     */
    public CdcYamlArtifact getCdcYamlArtifact() {
        return this.cdcYamlArtifact;
    }

    /**
     * @return jarArtifact
     */
    public JarArtifact getJarArtifact() {
        return this.jarArtifact;
    }

    /**
     * @return kind
     */
    public String getKind() {
        return this.kind;
    }

    /**
     * @return pythonArtifact
     */
    public PythonArtifact getPythonArtifact() {
        return this.pythonArtifact;
    }

    /**
     * @return sqlArtifact
     */
    public SqlArtifact getSqlArtifact() {
        return this.sqlArtifact;
    }

    public static final class Builder {
        private CdcYamlArtifact cdcYamlArtifact; 
        private JarArtifact jarArtifact; 
        private String kind; 
        private PythonArtifact pythonArtifact; 
        private SqlArtifact sqlArtifact; 

        private Builder() {
        } 

        private Builder(Artifact model) {
            this.cdcYamlArtifact = model.cdcYamlArtifact;
            this.jarArtifact = model.jarArtifact;
            this.kind = model.kind;
            this.pythonArtifact = model.pythonArtifact;
            this.sqlArtifact = model.sqlArtifact;
        } 

        /**
         * <p>Required for a data ingestion job.</p>
         */
        public Builder cdcYamlArtifact(CdcYamlArtifact cdcYamlArtifact) {
            this.cdcYamlArtifact = cdcYamlArtifact;
            return this;
        }

        /**
         * <p>Required for a JAR job.</p>
         */
        public Builder jarArtifact(JarArtifact jarArtifact) {
            this.jarArtifact = jarArtifact;
            return this;
        }

        /**
         * <p>Specifies the kind of job. This field is required and cannot be changed after creation.</p>
         * <ul>
         * <li><p>SQLSCRIPT: An SQL job.</p>
         * </li>
         * <li><p>JAR: A JAR job.</p>
         * </li>
         * <li><p>PYTHON: A Python job.</p>
         * </li>
         * <li><p>CDCYAML: A CDC data ingestion job.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SQLSCRIPT</p>
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * <p>Required for a Python job.</p>
         */
        public Builder pythonArtifact(PythonArtifact pythonArtifact) {
            this.pythonArtifact = pythonArtifact;
            return this;
        }

        /**
         * <p>Required for an SQL job.</p>
         */
        public Builder sqlArtifact(SqlArtifact sqlArtifact) {
            this.sqlArtifact = sqlArtifact;
            return this;
        }

        public Artifact build() {
            return new Artifact(this);
        } 

    } 

}
