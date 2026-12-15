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
 * {@link GetAnalyzerResponseBody} extends {@link TeaModel}
 *
 * <p>GetAnalyzerResponseBody</p>
 */
public class GetAnalyzerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Analyzer")
    private Analyzer analyzer;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetAnalyzerResponseBody(Builder builder) {
        this.analyzer = builder.analyzer;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAnalyzerResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analyzer
     */
    public Analyzer getAnalyzer() {
        return this.analyzer;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Analyzer analyzer; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAnalyzerResponseBody model) {
            this.analyzer = model.analyzer;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The Analyzer information.</p>
         */
        public Builder analyzer(Analyzer analyzer) {
            this.analyzer = analyzer;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>29DC0726-CDA5-5D68-9723-5F3A044CB8ED</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAnalyzerResponseBody build() {
            return new GetAnalyzerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAnalyzerResponseBody} extends {@link TeaModel}
     *
     * <p>GetAnalyzerResponseBody</p>
     */
    public static class AnalyzerError extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        private AnalyzerError(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AnalyzerError create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        public static final class Builder {
            private String code; 
            private String message; 

            private Builder() {
            } 

            private Builder(AnalyzerError model) {
                this.code = model.code;
                this.message = model.message;
            } 

            /**
             * <p>The error code.</p>
             * 
             * <strong>example:</strong>
             * <p>DELEGATED_ADMINISTRATOR_DEREGISTERED</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>Access denied</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            public AnalyzerError build() {
                return new AnalyzerError(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAnalyzerResponseBody} extends {@link TeaModel}
     *
     * <p>GetAnalyzerResponseBody</p>
     */
    public static class OverPrivilegedConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UnusedAccessAge")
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
             * <p>The time period used to calculate unused access.</p>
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
     * {@link GetAnalyzerResponseBody} extends {@link TeaModel}
     *
     * <p>GetAnalyzerResponseBody</p>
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
             * <p>The configuration for the OverPrivileged type.</p>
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
    /**
     * 
     * {@link GetAnalyzerResponseBody} extends {@link TeaModel}
     *
     * <p>GetAnalyzerResponseBody</p>
     */
    public static class LastAnalyzedResource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AnalyzedTime")
        private String analyzedTime;

        @com.aliyun.core.annotation.NameInMap("ResourceArn")
        private String resourceArn;

        private LastAnalyzedResource(Builder builder) {
            this.analyzedTime = builder.analyzedTime;
            this.resourceArn = builder.resourceArn;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LastAnalyzedResource create() {
            return builder().build();
        }

        /**
         * @return analyzedTime
         */
        public String getAnalyzedTime() {
            return this.analyzedTime;
        }

        /**
         * @return resourceArn
         */
        public String getResourceArn() {
            return this.resourceArn;
        }

        public static final class Builder {
            private String analyzedTime; 
            private String resourceArn; 

            private Builder() {
            } 

            private Builder(LastAnalyzedResource model) {
                this.analyzedTime = model.analyzedTime;
                this.resourceArn = model.resourceArn;
            } 

            /**
             * <p>The time when the analysis was last run. The time is in ISO 8601 format in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-18T08:07:24Z</p>
             */
            public Builder analyzedTime(String analyzedTime) {
                this.analyzedTime = analyzedTime;
                return this;
            }

            /**
             * <p>The ARN of the most recent resource analyzed by the Analyzer.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::1944809621972557:role/testrole</p>
             */
            public Builder resourceArn(String resourceArn) {
                this.resourceArn = resourceArn;
                return this;
            }

            public LastAnalyzedResource build() {
                return new LastAnalyzedResource(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAnalyzerResponseBody} extends {@link TeaModel}
     *
     * <p>GetAnalyzerResponseBody</p>
     */
    public static class Analyzer extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AnalyzerError")
        private AnalyzerError analyzerError;

        @com.aliyun.core.annotation.NameInMap("Arn")
        private String arn;

        @com.aliyun.core.annotation.NameInMap("Configuration")
        private Configuration configuration;

        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("LastAnalyzedResource")
        private LastAnalyzedResource lastAnalyzedResource;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Scope")
        private String scope;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Analyzer(Builder builder) {
            this.analyzerError = builder.analyzerError;
            this.arn = builder.arn;
            this.configuration = builder.configuration;
            this.createdTime = builder.createdTime;
            this.lastAnalyzedResource = builder.lastAnalyzedResource;
            this.name = builder.name;
            this.scope = builder.scope;
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Analyzer create() {
            return builder().build();
        }

        /**
         * @return analyzerError
         */
        public AnalyzerError getAnalyzerError() {
            return this.analyzerError;
        }

        /**
         * @return arn
         */
        public String getArn() {
            return this.arn;
        }

        /**
         * @return configuration
         */
        public Configuration getConfiguration() {
            return this.configuration;
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return lastAnalyzedResource
         */
        public LastAnalyzedResource getLastAnalyzedResource() {
            return this.lastAnalyzedResource;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return scope
         */
        public String getScope() {
            return this.scope;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private AnalyzerError analyzerError; 
            private String arn; 
            private Configuration configuration; 
            private String createdTime; 
            private LastAnalyzedResource lastAnalyzedResource; 
            private String name; 
            private String scope; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(Analyzer model) {
                this.analyzerError = model.analyzerError;
                this.arn = model.arn;
                this.configuration = model.configuration;
                this.createdTime = model.createdTime;
                this.lastAnalyzedResource = model.lastAnalyzedResource;
                this.name = model.name;
                this.scope = model.scope;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The fault error message of the Analyzer.</p>
             */
            public Builder analyzerError(AnalyzerError analyzerError) {
                this.analyzerError = analyzerError;
                return this;
            }

            /**
             * <p>The ARN of the Analyzer.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:accessanalyzer:cn-hangzhou:123456789012:analyzer/analyser1</p>
             */
            public Builder arn(String arn) {
                this.arn = arn;
                return this;
            }

            /**
             * <p>The configuration of the Analyzer instance.</p>
             */
            public Builder configuration(Configuration configuration) {
                this.configuration = configuration;
                return this;
            }

            /**
             * <p>The creation time. The time is in ISO 8601 format in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-18T08:07:24Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The most recent resource analyzed by the Analyzer.</p>
             */
            public Builder lastAnalyzedResource(LastAnalyzedResource lastAnalyzedResource) {
                this.lastAnalyzedResource = lastAnalyzedResource;
                return this;
            }

            /**
             * <p>The Analyzer name.</p>
             * 
             * <strong>example:</strong>
             * <p>analyzer1</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The scan scope of the Analyzer. Valid values:</p>
             * <ul>
             * <li>Account: account.</li>
             * <li>ResourceDirectory: resource directory.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Account</p>
             */
            public Builder scope(String scope) {
                this.scope = scope;
                return this;
            }

            /**
             * <p>The status of the Analyzer. Valid values:</p>
             * <ul>
             * <li>Active: Running.</li>
             * <li>Creating: Being created.</li>
             * <li>Failed: Failed.</li>
             * <li>Disabled: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The type of the Analyzer. Valid values:</p>
             * <ul>
             * <li>ExternalAccess: external access.</li>
             * <li>OverPrivileged: over-privileged.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ExternalAccess</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Analyzer build() {
                return new Analyzer(this);
            } 

        } 

    }
}
