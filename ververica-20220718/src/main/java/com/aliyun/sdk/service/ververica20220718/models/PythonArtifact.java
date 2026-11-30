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
 * {@link PythonArtifact} extends {@link TeaModel}
 *
 * <p>PythonArtifact</p>
 */
public class PythonArtifact extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("additionalDependencies")
    private java.util.List<String> additionalDependencies;

    @com.aliyun.core.annotation.NameInMap("additionalPythonArchives")
    private java.util.List<String> additionalPythonArchives;

    @com.aliyun.core.annotation.NameInMap("additionalPythonLibraries")
    private java.util.List<String> additionalPythonLibraries;

    @com.aliyun.core.annotation.NameInMap("entryModule")
    private String entryModule;

    @com.aliyun.core.annotation.NameInMap("mainArgs")
    private String mainArgs;

    @com.aliyun.core.annotation.NameInMap("pythonArtifactUri")
    private String pythonArtifactUri;

    private PythonArtifact(Builder builder) {
        this.additionalDependencies = builder.additionalDependencies;
        this.additionalPythonArchives = builder.additionalPythonArchives;
        this.additionalPythonLibraries = builder.additionalPythonLibraries;
        this.entryModule = builder.entryModule;
        this.mainArgs = builder.mainArgs;
        this.pythonArtifactUri = builder.pythonArtifactUri;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PythonArtifact create() {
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
     * @return additionalPythonArchives
     */
    public java.util.List<String> getAdditionalPythonArchives() {
        return this.additionalPythonArchives;
    }

    /**
     * @return additionalPythonLibraries
     */
    public java.util.List<String> getAdditionalPythonLibraries() {
        return this.additionalPythonLibraries;
    }

    /**
     * @return entryModule
     */
    public String getEntryModule() {
        return this.entryModule;
    }

    /**
     * @return mainArgs
     */
    public String getMainArgs() {
        return this.mainArgs;
    }

    /**
     * @return pythonArtifactUri
     */
    public String getPythonArtifactUri() {
        return this.pythonArtifactUri;
    }

    public static final class Builder {
        private java.util.List<String> additionalDependencies; 
        private java.util.List<String> additionalPythonArchives; 
        private java.util.List<String> additionalPythonLibraries; 
        private String entryModule; 
        private String mainArgs; 
        private String pythonArtifactUri; 

        private Builder() {
        } 

        private Builder(PythonArtifact model) {
            this.additionalDependencies = model.additionalDependencies;
            this.additionalPythonArchives = model.additionalPythonArchives;
            this.additionalPythonLibraries = model.additionalPythonLibraries;
            this.entryModule = model.entryModule;
            this.mainArgs = model.mainArgs;
            this.pythonArtifactUri = model.pythonArtifactUri;
        } 

        /**
         * <p>The URL of the additional dependency file.</p>
         */
        public Builder additionalDependencies(java.util.List<String> additionalDependencies) {
            this.additionalDependencies = additionalDependencies;
            return this;
        }

        /**
         * <p>The Python archive file on which the deployment depends.</p>
         */
        public Builder additionalPythonArchives(java.util.List<String> additionalPythonArchives) {
            this.additionalPythonArchives = additionalPythonArchives;
            return this;
        }

        /**
         * <p>The Python library file on which the deployment depends.</p>
         */
        public Builder additionalPythonLibraries(java.util.List<String> additionalPythonLibraries) {
            this.additionalPythonLibraries = additionalPythonLibraries;
            return this;
        }

        /**
         * <p>The startup module for the Python deployment.</p>
         * 
         * <strong>example:</strong>
         * <p>test.py</p>
         */
        public Builder entryModule(String entryModule) {
            this.entryModule = entryModule;
            return this;
        }

        /**
         * <p>The startup parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>start from main</p>
         */
        public Builder mainArgs(String mainArgs) {
            this.mainArgs = mainArgs;
            return this;
        }

        /**
         * <p>The full URL for the Python deployment.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://oss/bucket/test.py">https://oss/bucket/test.py</a></p>
         */
        public Builder pythonArtifactUri(String pythonArtifactUri) {
            this.pythonArtifactUri = pythonArtifactUri;
            return this;
        }

        public PythonArtifact build() {
            return new PythonArtifact(this);
        } 

    } 

}
