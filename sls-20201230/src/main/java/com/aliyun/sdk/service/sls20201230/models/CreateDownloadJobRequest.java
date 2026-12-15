// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link CreateDownloadJobRequest} extends {@link RequestModel}
 *
 * <p>CreateDownloadJobRequest</p>
 */
public class CreateDownloadJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("configuration")
    @com.aliyun.core.annotation.Validation(required = true)
    private Configuration configuration;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    private CreateDownloadJobRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.configuration = builder.configuration;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDownloadJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return configuration
     */
    public Configuration getConfiguration() {
        return this.configuration;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    public static final class Builder extends Request.Builder<CreateDownloadJobRequest, Builder> {
        private String project; 
        private Configuration configuration; 
        private String description; 
        private String displayName; 
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(CreateDownloadJobRequest request) {
            super(request);
            this.project = request.project;
            this.configuration = request.configuration;
            this.description = request.description;
            this.displayName = request.displayName;
            this.name = request.name;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-test-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The download configuration.</p>
         * <p>This parameter is required.</p>
         */
        public Builder configuration(Configuration configuration) {
            this.putBodyParameter("configuration", configuration);
            this.configuration = configuration;
            return this;
        }

        /**
         * <p>The description of the log download task.</p>
         * 
         * <strong>example:</strong>
         * <p>Log download task</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The display name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>download-123456789</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The name of the job. The naming rules are as follows:</p>
         * <p>The job name must be unique within the same project.</p>
         * <ul>
         * <li>The name can contain only lowercase letters, digits, hyphens (-), and underscores (_).</li>
         * <li>The name must start and end with a lowercase letter or a digit.</li>
         * <li>The name must be 2 to 64 characters in length.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>download-123</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        @Override
        public CreateDownloadJobRequest build() {
            return new CreateDownloadJobRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateDownloadJobRequest} extends {@link TeaModel}
     *
     * <p>CreateDownloadJobRequest</p>
     */
    public static class Sink extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bucket")
        private String bucket;

        @com.aliyun.core.annotation.NameInMap("compressionType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String compressionType;

        @com.aliyun.core.annotation.NameInMap("contentType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String contentType;

        @com.aliyun.core.annotation.NameInMap("prefix")
        private String prefix;

        @com.aliyun.core.annotation.NameInMap("roleArn")
        private String roleArn;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private Sink(Builder builder) {
            this.bucket = builder.bucket;
            this.compressionType = builder.compressionType;
            this.contentType = builder.contentType;
            this.prefix = builder.prefix;
            this.roleArn = builder.roleArn;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Sink create() {
            return builder().build();
        }

        /**
         * @return bucket
         */
        public String getBucket() {
            return this.bucket;
        }

        /**
         * @return compressionType
         */
        public String getCompressionType() {
            return this.compressionType;
        }

        /**
         * @return contentType
         */
        public String getContentType() {
            return this.contentType;
        }

        /**
         * @return prefix
         */
        public String getPrefix() {
            return this.prefix;
        }

        /**
         * @return roleArn
         */
        public String getRoleArn() {
            return this.roleArn;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String bucket; 
            private String compressionType; 
            private String contentType; 
            private String prefix; 
            private String roleArn; 
            private String type; 

            private Builder() {
            } 

            private Builder(Sink model) {
                this.bucket = model.bucket;
                this.compressionType = model.compressionType;
                this.contentType = model.contentType;
                this.prefix = model.prefix;
                this.roleArn = model.roleArn;
                this.type = model.type;
            } 

            /**
             * <p>The OSS bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>oss-test-bucket</p>
             */
            public Builder bucket(String bucket) {
                this.bucket = bucket;
                return this;
            }

            /**
             * <p>The compression format. Valid values: zstd, lz4, gzip, and none.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>none</p>
             */
            public Builder compressionType(String compressionType) {
                this.compressionType = compressionType;
                return this;
            }

            /**
             * <p>The format of the downloaded file. Valid values: csv and json.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>csv</p>
             */
            public Builder contentType(String contentType) {
                this.contentType = contentType;
                return this;
            }

            /**
             * <p>The path prefix in the OSS bucket for the downloaded data.</p>
             * 
             * <strong>example:</strong>
             * <p>download/</p>
             */
            public Builder prefix(String prefix) {
                this.prefix = prefix;
                return this;
            }

            /**
             * <p>The role ARN used for downloading.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::0123456789:role/aliyunlogdefaultrole</p>
             */
            public Builder roleArn(String roleArn) {
                this.roleArn = roleArn;
                return this;
            }

            /**
             * <p>Set the value to AliyunOSS.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>AliyunOSS</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Sink build() {
                return new Sink(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateDownloadJobRequest} extends {@link TeaModel}
     *
     * <p>CreateDownloadJobRequest</p>
     */
    public static class Configuration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("allowInComplete")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean allowInComplete;

        @com.aliyun.core.annotation.NameInMap("fromTime")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long fromTime;

        @com.aliyun.core.annotation.NameInMap("logstore")
        @com.aliyun.core.annotation.Validation(required = true)
        private String logstore;

        @com.aliyun.core.annotation.NameInMap("powerSql")
        private Boolean powerSql;

        @com.aliyun.core.annotation.NameInMap("query")
        @com.aliyun.core.annotation.Validation(required = true)
        private String query;

        @com.aliyun.core.annotation.NameInMap("sink")
        @com.aliyun.core.annotation.Validation(required = true)
        private Sink sink;

        @com.aliyun.core.annotation.NameInMap("toTime")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long toTime;

        private Configuration(Builder builder) {
            this.allowInComplete = builder.allowInComplete;
            this.fromTime = builder.fromTime;
            this.logstore = builder.logstore;
            this.powerSql = builder.powerSql;
            this.query = builder.query;
            this.sink = builder.sink;
            this.toTime = builder.toTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Configuration create() {
            return builder().build();
        }

        /**
         * @return allowInComplete
         */
        public Boolean getAllowInComplete() {
            return this.allowInComplete;
        }

        /**
         * @return fromTime
         */
        public Long getFromTime() {
            return this.fromTime;
        }

        /**
         * @return logstore
         */
        public String getLogstore() {
            return this.logstore;
        }

        /**
         * @return powerSql
         */
        public Boolean getPowerSql() {
            return this.powerSql;
        }

        /**
         * @return query
         */
        public String getQuery() {
            return this.query;
        }

        /**
         * @return sink
         */
        public Sink getSink() {
            return this.sink;
        }

        /**
         * @return toTime
         */
        public Long getToTime() {
            return this.toTime;
        }

        public static final class Builder {
            private Boolean allowInComplete; 
            private Long fromTime; 
            private String logstore; 
            private Boolean powerSql; 
            private String query; 
            private Sink sink; 
            private Long toTime; 

            private Builder() {
            } 

            private Builder(Configuration model) {
                this.allowInComplete = model.allowInComplete;
                this.fromTime = model.fromTime;
                this.logstore = model.logstore;
                this.powerSql = model.powerSql;
                this.query = model.query;
                this.sink = model.sink;
                this.toTime = model.toTime;
            } 

            /**
             * <p>Specifies whether to allow downloading incomplete results. Valid values: true and false.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder allowInComplete(Boolean allowInComplete) {
                this.allowInComplete = allowInComplete;
                return this;
            }

            /**
             * <p>The start timestamp, accurate to seconds.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1722406260</p>
             */
            public Builder fromTime(Long fromTime) {
                this.fromTime = fromTime;
                return this;
            }

            /**
             * <p>The source Logstore.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>test-logstore</p>
             */
            public Builder logstore(String logstore) {
                this.logstore = logstore;
                return this;
            }

            /**
             * <p>Specifies whether to enable PowerSQL. Valid values: true and false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder powerSql(Boolean powerSql) {
                this.powerSql = powerSql;
                return this;
            }

            /**
             * <p>The query statement.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <ul>
             * <li>| select *</li>
             * </ul>
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            /**
             * <p>The export configuration.</p>
             * <p>This parameter is required.</p>
             */
            public Builder sink(Sink sink) {
                this.sink = sink;
                return this;
            }

            /**
             * <p>The end timestamp, accurate to seconds.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1722409860</p>
             */
            public Builder toTime(Long toTime) {
                this.toTime = toTime;
                return this;
            }

            public Configuration build() {
                return new Configuration(this);
            } 

        } 

    }
}
