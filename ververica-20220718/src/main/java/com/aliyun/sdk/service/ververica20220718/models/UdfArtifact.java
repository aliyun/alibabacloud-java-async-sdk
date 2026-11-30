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
 * {@link UdfArtifact} extends {@link TeaModel}
 *
 * <p>UdfArtifact</p>
 */
public class UdfArtifact extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("artifactType")
    private String artifactType;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("creator")
    private String creator;

    @com.aliyun.core.annotation.NameInMap("dependencyJarUris")
    private java.util.List<String> dependencyJarUris;

    @com.aliyun.core.annotation.NameInMap("jarUrl")
    private String jarUrl;

    @com.aliyun.core.annotation.NameInMap("modifiedAt")
    private Long modifiedAt;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("udfClasses")
    private java.util.List<UdfClass> udfClasses;

    private UdfArtifact(Builder builder) {
        this.artifactType = builder.artifactType;
        this.createdAt = builder.createdAt;
        this.creator = builder.creator;
        this.dependencyJarUris = builder.dependencyJarUris;
        this.jarUrl = builder.jarUrl;
        this.modifiedAt = builder.modifiedAt;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.udfClasses = builder.udfClasses;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UdfArtifact create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return artifactType
     */
    public String getArtifactType() {
        return this.artifactType;
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return creator
     */
    public String getCreator() {
        return this.creator;
    }

    /**
     * @return dependencyJarUris
     */
    public java.util.List<String> getDependencyJarUris() {
        return this.dependencyJarUris;
    }

    /**
     * @return jarUrl
     */
    public String getJarUrl() {
        return this.jarUrl;
    }

    /**
     * @return modifiedAt
     */
    public Long getModifiedAt() {
        return this.modifiedAt;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return udfClasses
     */
    public java.util.List<UdfClass> getUdfClasses() {
        return this.udfClasses;
    }

    public static final class Builder {
        private String artifactType; 
        private Long createdAt; 
        private String creator; 
        private java.util.List<String> dependencyJarUris; 
        private String jarUrl; 
        private Long modifiedAt; 
        private String name; 
        private String namespace; 
        private java.util.List<UdfClass> udfClasses; 

        private Builder() {
        } 

        private Builder(UdfArtifact model) {
            this.artifactType = model.artifactType;
            this.createdAt = model.createdAt;
            this.creator = model.creator;
            this.dependencyJarUris = model.dependencyJarUris;
            this.jarUrl = model.jarUrl;
            this.modifiedAt = model.modifiedAt;
            this.name = model.name;
            this.namespace = model.namespace;
            this.udfClasses = model.udfClasses;
        } 

        /**
         * <p>The type of the JAR file.</p>
         * 
         * <strong>example:</strong>
         * <p>ARTIFACT_TYPE_JAVA</p>
         */
        public Builder artifactType(String artifactType) {
            this.artifactType = artifactType;
            return this;
        }

        /**
         * <p>The time when the JAR file was created.</p>
         * 
         * <strong>example:</strong>
         * <p>1723532876</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The user that creates the JAR file.</p>
         * 
         * <strong>example:</strong>
         * <p>userA</p>
         */
        public Builder creator(String creator) {
            this.creator = creator;
            return this;
        }

        /**
         * <p>The list of paths in which the additional dependencies of the JAR file are stored.</p>
         */
        public Builder dependencyJarUris(java.util.List<String> dependencyJarUris) {
            this.dependencyJarUris = dependencyJarUris;
            return this;
        }

        /**
         * <p>The path in which the JAR file is stored.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://bucket/udfCollection.jar</p>
         */
        public Builder jarUrl(String jarUrl) {
            this.jarUrl = jarUrl;
            return this;
        }

        /**
         * <p>The time when the JAR file was modified.</p>
         * 
         * <strong>example:</strong>
         * <p>1723537876</p>
         */
        public Builder modifiedAt(Long modifiedAt) {
            this.modifiedAt = modifiedAt;
            return this;
        }

        /**
         * <p>The name of the JAR file.</p>
         * 
         * <strong>example:</strong>
         * <p>udfCollection.jar</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The list of the class name of the JAR file.</p>
         */
        public Builder udfClasses(java.util.List<UdfClass> udfClasses) {
            this.udfClasses = udfClasses;
            return this;
        }

        public UdfArtifact build() {
            return new UdfArtifact(this);
        } 

    } 

}
