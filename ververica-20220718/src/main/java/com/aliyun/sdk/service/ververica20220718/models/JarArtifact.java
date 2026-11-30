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
 * {@link JarArtifact} extends {@link TeaModel}
 *
 * <p>JarArtifact</p>
 */
public class JarArtifact extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("additionalDependencies")
    private java.util.List<String> additionalDependencies;

    @com.aliyun.core.annotation.NameInMap("entryClass")
    private String entryClass;

    @com.aliyun.core.annotation.NameInMap("jarUri")
    private String jarUri;

    @com.aliyun.core.annotation.NameInMap("mainArgs")
    private String mainArgs;

    private JarArtifact(Builder builder) {
        this.additionalDependencies = builder.additionalDependencies;
        this.entryClass = builder.entryClass;
        this.jarUri = builder.jarUri;
        this.mainArgs = builder.mainArgs;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static JarArtifact create() {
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
     * @return entryClass
     */
    public String getEntryClass() {
        return this.entryClass;
    }

    /**
     * @return jarUri
     */
    public String getJarUri() {
        return this.jarUri;
    }

    /**
     * @return mainArgs
     */
    public String getMainArgs() {
        return this.mainArgs;
    }

    public static final class Builder {
        private java.util.List<String> additionalDependencies; 
        private String entryClass; 
        private String jarUri; 
        private String mainArgs; 

        private Builder() {
        } 

        private Builder(JarArtifact model) {
            this.additionalDependencies = model.additionalDependencies;
            this.entryClass = model.entryClass;
            this.jarUri = model.jarUri;
            this.mainArgs = model.mainArgs;
        } 

        /**
         * <p>The full URL of the additional dependency file. You can enter the dependency file for the JAR deployment.</p>
         */
        public Builder additionalDependencies(java.util.List<String> additionalDependencies) {
            this.additionalDependencies = additionalDependencies;
            return this;
        }

        /**
         * <p>The entry class. You must enter the full name of the class.</p>
         * 
         * <strong>example:</strong>
         * <p>org.apapche.flink.test</p>
         */
        public Builder entryClass(String entryClass) {
            this.entryClass = entryClass;
            return this;
        }

        /**
         * <p>The full URL for the JAR deployment.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://oss/bucket/test.jar">https://oss/bucket/test.jar</a></p>
         */
        public Builder jarUri(String jarUri) {
            this.jarUri = jarUri;
            return this;
        }

        /**
         * <p>The parameters required by the entry class.</p>
         * 
         * <strong>example:</strong>
         * <p>start from main</p>
         */
        public Builder mainArgs(String mainArgs) {
            this.mainArgs = mainArgs;
            return this;
        }

        public JarArtifact build() {
            return new JarArtifact(this);
        } 

    } 

}
