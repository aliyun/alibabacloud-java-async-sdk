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
 * {@link ListAnalyzersResponseBody} extends {@link TeaModel}
 *
 * <p>ListAnalyzersResponseBody</p>
 */
public class ListAnalyzersResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Analyzers")
    private java.util.List<Analyzers> analyzers;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListAnalyzersResponseBody(Builder builder) {
        this.analyzers = builder.analyzers;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAnalyzersResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analyzers
     */
    public java.util.List<Analyzers> getAnalyzers() {
        return this.analyzers;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Analyzers> analyzers; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListAnalyzersResponseBody model) {
            this.analyzers = model.analyzers;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of analyzer summary information.</p>
         */
        public Builder analyzers(java.util.List<Analyzers> analyzers) {
            this.analyzers = analyzers;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpbmRleCI6IjIifQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAnalyzersResponseBody build() {
            return new ListAnalyzersResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAnalyzersResponseBody} extends {@link TeaModel}
     *
     * <p>ListAnalyzersResponseBody</p>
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
             * <p>RESOURCE_DIRECTORY_DELETED</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>The resource directory is not enabled.</p>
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
     * {@link ListAnalyzersResponseBody} extends {@link TeaModel}
     *
     * <p>ListAnalyzersResponseBody</p>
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
             * <p>The time when the last analysis was run. The time format is ISO 8601, and the time zone is UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-03-01T10:00:00Z</p>
             */
            public Builder analyzedTime(String analyzedTime) {
                this.analyzedTime = analyzedTime;
                return this;
            }

            /**
             * <p>The ARN of the last resource analyzed by the analyzer.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:oss:oss-cn-hangzhou:1234567890:my-bucket</p>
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
     * {@link ListAnalyzersResponseBody} extends {@link TeaModel}
     *
     * <p>ListAnalyzersResponseBody</p>
     */
    public static class Analyzers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AnalyzerError")
        private AnalyzerError analyzerError;

        @com.aliyun.core.annotation.NameInMap("Arn")
        private String arn;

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

        private Analyzers(Builder builder) {
            this.analyzerError = builder.analyzerError;
            this.arn = builder.arn;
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

        public static Analyzers create() {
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
            private String createdTime; 
            private LastAnalyzedResource lastAnalyzedResource; 
            private String name; 
            private String scope; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(Analyzers model) {
                this.analyzerError = model.analyzerError;
                this.arn = model.arn;
                this.createdTime = model.createdTime;
                this.lastAnalyzedResource = model.lastAnalyzedResource;
                this.name = model.name;
                this.scope = model.scope;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The analyzer fault message.</p>
             */
            public Builder analyzerError(AnalyzerError analyzerError) {
                this.analyzerError = analyzerError;
                return this;
            }

            /**
             * <p>The ARN of the analyzer.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:accessanalyzer:cn-hangzhou:1234567890:Analyzer/MyAnalyzer</p>
             */
            public Builder arn(String arn) {
                this.arn = arn;
                return this;
            }

            /**
             * <p>The creation time. The time format is ISO 8601, and the time zone is UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-02-01T08:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The last resource analyzed by the analyzer.</p>
             */
            public Builder lastAnalyzedResource(LastAnalyzedResource lastAnalyzedResource) {
                this.lastAnalyzedResource = lastAnalyzedResource;
                return this;
            }

            /**
             * <p>The name of the analyzer.</p>
             * 
             * <strong>example:</strong>
             * <p>MyAnalyzer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The scan scope of the analyzer.</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceDirectory</p>
             */
            public Builder scope(String scope) {
                this.scope = scope;
                return this;
            }

            /**
             * <p>The current status of the analyzer.</p>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The type of the analyzer.</p>
             * 
             * <strong>example:</strong>
             * <p>ExternalAccess</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Analyzers build() {
                return new Analyzers(this);
            } 

        } 

    }
}
