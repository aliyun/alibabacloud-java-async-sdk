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
 * {@link GetPatrolConfigResponseBody} extends {@link TeaModel}
 *
 * <p>GetPatrolConfigResponseBody</p>
 */
public class GetPatrolConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private GetPatrolConfigResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPatrolConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMessage; 
        private Integer httpCode; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetPatrolConfigResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The inspection configuration data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This parameter is not empty when the success parameter is false, and is empty when the success parameter is true.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message. This parameter is not empty when the success parameter is false, and is empty when the success parameter is true.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The HTTP status code. The value is fixed to 200. The success parameter indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>CBC799F0-AS7S-1D30-8A4F-882ED4DD****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetPatrolConfigResponseBody build() {
            return new GetPatrolConfigResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetPatrolConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetPatrolConfigResponseBody</p>
     */
    public static class ScopeConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deploymentIds")
        private java.util.List<String> deploymentIds;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.Map<String, java.util.List<String>> tags;

        private ScopeConfig(Builder builder) {
            this.deploymentIds = builder.deploymentIds;
            this.tags = builder.tags;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ScopeConfig create() {
            return builder().build();
        }

        /**
         * @return deploymentIds
         */
        public java.util.List<String> getDeploymentIds() {
            return this.deploymentIds;
        }

        /**
         * @return tags
         */
        public java.util.Map<String, java.util.List<String>> getTags() {
            return this.tags;
        }

        public static final class Builder {
            private java.util.List<String> deploymentIds; 
            private java.util.Map<String, java.util.List<String>> tags; 

            private Builder() {
            } 

            private Builder(ScopeConfig model) {
                this.deploymentIds = model.deploymentIds;
                this.tags = model.tags;
            } 

            /**
             * <p>The list of deployment IDs. This parameter is valid only when the scopeType parameter is set to DEPLOYMENTS.</p>
             */
            public Builder deploymentIds(java.util.List<String> deploymentIds) {
                this.deploymentIds = deploymentIds;
                return this;
            }

            /**
             * <p>The tag mapping. This parameter is valid only when the scopeType parameter is set to TAGS. The key is the tag name, and the value is a list of tag values.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;environment&quot;:[&quot;production&quot;]}</p>
             */
            public Builder tags(java.util.Map<String, java.util.List<String>> tags) {
                this.tags = tags;
                return this;
            }

            public ScopeConfig build() {
                return new ScopeConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetPatrolConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetPatrolConfigResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("configCreatedAt")
        private Long configCreatedAt;

        @com.aliyun.core.annotation.NameInMap("configUpdatedAt")
        private Long configUpdatedAt;

        @com.aliyun.core.annotation.NameInMap("cron")
        private String cron;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("namespace")
        private String namespace;

        @com.aliyun.core.annotation.NameInMap("nextPatrolAt")
        private Long nextPatrolAt;

        @com.aliyun.core.annotation.NameInMap("scopeConfig")
        private ScopeConfig scopeConfig;

        @com.aliyun.core.annotation.NameInMap("scopeType")
        private String scopeType;

        @com.aliyun.core.annotation.NameInMap("timezone")
        private String timezone;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Data(Builder builder) {
            this.configCreatedAt = builder.configCreatedAt;
            this.configUpdatedAt = builder.configUpdatedAt;
            this.cron = builder.cron;
            this.enabled = builder.enabled;
            this.namespace = builder.namespace;
            this.nextPatrolAt = builder.nextPatrolAt;
            this.scopeConfig = builder.scopeConfig;
            this.scopeType = builder.scopeType;
            this.timezone = builder.timezone;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return configCreatedAt
         */
        public Long getConfigCreatedAt() {
            return this.configCreatedAt;
        }

        /**
         * @return configUpdatedAt
         */
        public Long getConfigUpdatedAt() {
            return this.configUpdatedAt;
        }

        /**
         * @return cron
         */
        public String getCron() {
            return this.cron;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return namespace
         */
        public String getNamespace() {
            return this.namespace;
        }

        /**
         * @return nextPatrolAt
         */
        public Long getNextPatrolAt() {
            return this.nextPatrolAt;
        }

        /**
         * @return scopeConfig
         */
        public ScopeConfig getScopeConfig() {
            return this.scopeConfig;
        }

        /**
         * @return scopeType
         */
        public String getScopeType() {
            return this.scopeType;
        }

        /**
         * @return timezone
         */
        public String getTimezone() {
            return this.timezone;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private Long configCreatedAt; 
            private Long configUpdatedAt; 
            private String cron; 
            private Boolean enabled; 
            private String namespace; 
            private Long nextPatrolAt; 
            private ScopeConfig scopeConfig; 
            private String scopeType; 
            private String timezone; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.configCreatedAt = model.configCreatedAt;
                this.configUpdatedAt = model.configUpdatedAt;
                this.cron = model.cron;
                this.enabled = model.enabled;
                this.namespace = model.namespace;
                this.nextPatrolAt = model.nextPatrolAt;
                this.scopeConfig = model.scopeConfig;
                this.scopeType = model.scopeType;
                this.timezone = model.timezone;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The time when the configuration was created. The value is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1756200000000</p>
             */
            public Builder configCreatedAt(Long configCreatedAt) {
                this.configCreatedAt = configCreatedAt;
                return this;
            }

            /**
             * <p>The time when the configuration was updated. The value is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1756250000000</p>
             */
            public Builder configUpdatedAt(Long configUpdatedAt) {
                this.configUpdatedAt = configUpdatedAt;
                return this;
            }

            /**
             * <p>The cron expression that defines the inspection schedule.</p>
             * 
             * <strong>example:</strong>
             * <p>0 2 * * *</p>
             */
            public Builder cron(String cron) {
                this.cron = cron;
                return this;
            }

            /**
             * <p>Indicates whether the inspection is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The project name.</p>
             * 
             * <strong>example:</strong>
             * <p>default-namespace</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            /**
             * <p>The next inspection time. The value is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1756260000000</p>
             */
            public Builder nextPatrolAt(Long nextPatrolAt) {
                this.nextPatrolAt = nextPatrolAt;
                return this;
            }

            /**
             * <p>The inspection scope configuration.</p>
             */
            public Builder scopeConfig(ScopeConfig scopeConfig) {
                this.scopeConfig = scopeConfig;
                return this;
            }

            /**
             * <p>The inspection scope type. Valid values:</p>
             * <ul>
             * <li>ALL: Inspects all deployments.</li>
             * <li>TAGS: Filters deployments by tag.</li>
             * <li>DEPLOYMENTS: Inspects specified deployments.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ALL</p>
             */
            public Builder scopeType(String scopeType) {
                this.scopeType = scopeType;
                return this;
            }

            /**
             * <p>The time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>Asia/Shanghai</p>
             */
            public Builder timezone(String timezone) {
                this.timezone = timezone;
                return this;
            }

            /**
             * <p>The workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>edcef******b4f</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
