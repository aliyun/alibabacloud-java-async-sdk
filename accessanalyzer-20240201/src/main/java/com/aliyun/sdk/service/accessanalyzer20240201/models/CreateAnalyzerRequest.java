// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.accessanalyzer20240201.models;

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
 * {@link CreateAnalyzerRequest} extends {@link RequestModel}
 *
 * <p>CreateAnalyzerRequest</p>
 */
public class CreateAnalyzerRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AnalyzerName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 255, minLength = 1)
    private String analyzerName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Configuration")
    private Configuration configuration;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Scope")
    private String scope;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private CreateAnalyzerRequest(Builder builder) {
        super(builder);
        this.analyzerName = builder.analyzerName;
        this.configuration = builder.configuration;
        this.scope = builder.scope;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAnalyzerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analyzerName
     */
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    /**
     * @return configuration
     */
    public Configuration getConfiguration() {
        return this.configuration;
    }

    /**
     * @return scope
     */
    public String getScope() {
        return this.scope;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<CreateAnalyzerRequest, Builder> {
        private String analyzerName; 
        private Configuration configuration; 
        private String scope; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(CreateAnalyzerRequest request) {
            super(request);
            this.analyzerName = request.analyzerName;
            this.configuration = request.configuration;
            this.scope = request.scope;
            this.type = request.type;
        } 

        /**
         * <p>The name of the Analyzer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MyAnalyzer</p>
         */
        public Builder analyzerName(String analyzerName) {
            this.putBodyParameter("AnalyzerName", analyzerName);
            this.analyzerName = analyzerName;
            return this;
        }

        /**
         * <p>The configuration information of the Analyzer instance.</p>
         */
        public Builder configuration(Configuration configuration) {
            this.putBodyParameter("Configuration", configuration);
            this.configuration = configuration;
            return this;
        }

        /**
         * <p>The scan scope of the Analyzer. Valid values:</p>
         * <ul>
         * <li>Account: account</li>
         * <li>ResourceDirectory: resource directory</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Account</p>
         */
        public Builder scope(String scope) {
            this.putBodyParameter("Scope", scope);
            this.scope = scope;
            return this;
        }

        /**
         * <p>The type of the Analyzer. Valid values:</p>
         * <ul>
         * <li>ExternalAccess: external access</li>
         * <li>OverPrivileged: over-privileged access</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ExternalAccess</p>
         */
        public Builder type(String type) {
            this.putBodyParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public CreateAnalyzerRequest build() {
            return new CreateAnalyzerRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAnalyzerRequest} extends {@link TeaModel}
     *
     * <p>CreateAnalyzerRequest</p>
     */
    public static class OverPrivilegedConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UnusedAccessAge")
        @com.aliyun.core.annotation.Validation(maximum = 365, minimum = 1)
        private Integer unusedAccessAge;

        private OverPrivilegedConfiguration(Builder builder) {
            this.unusedAccessAge = builder.unusedAccessAge;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedConfiguration create() {
            return builder().build();
        }

        /**
         * @return unusedAccessAge
         */
        public Integer getUnusedAccessAge() {
            return this.unusedAccessAge;
        }

        public static final class Builder {
            private Integer unusedAccessAge; 

            private Builder() {
            } 

            private Builder(OverPrivilegedConfiguration model) {
                this.unusedAccessAge = model.unusedAccessAge;
            } 

            /**
             * <p>The dormant storage period. Default value: 90 days. Valid values: 1 to 365 days.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder unusedAccessAge(Integer unusedAccessAge) {
                this.unusedAccessAge = unusedAccessAge;
                return this;
            }

            public OverPrivilegedConfiguration build() {
                return new OverPrivilegedConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAnalyzerRequest} extends {@link TeaModel}
     *
     * <p>CreateAnalyzerRequest</p>
     */
    public static class Configuration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OverPrivilegedConfiguration")
        private OverPrivilegedConfiguration overPrivilegedConfiguration;

        private Configuration(Builder builder) {
            this.overPrivilegedConfiguration = builder.overPrivilegedConfiguration;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Configuration create() {
            return builder().build();
        }

        /**
         * @return overPrivilegedConfiguration
         */
        public OverPrivilegedConfiguration getOverPrivilegedConfiguration() {
            return this.overPrivilegedConfiguration;
        }

        public static final class Builder {
            private OverPrivilegedConfiguration overPrivilegedConfiguration; 

            private Builder() {
            } 

            private Builder(Configuration model) {
                this.overPrivilegedConfiguration = model.overPrivilegedConfiguration;
            } 

            /**
             * <p>The configuration information for the OverPrivileged type.</p>
             */
            public Builder overPrivilegedConfiguration(OverPrivilegedConfiguration overPrivilegedConfiguration) {
                this.overPrivilegedConfiguration = overPrivilegedConfiguration;
                return this;
            }

            public Configuration build() {
                return new Configuration(this);
            } 

        } 

    }
}
