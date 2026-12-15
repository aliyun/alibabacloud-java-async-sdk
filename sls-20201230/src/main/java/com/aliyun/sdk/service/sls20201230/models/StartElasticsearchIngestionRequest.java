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
 * {@link StartElasticsearchIngestionRequest} extends {@link RequestModel}
 *
 * <p>StartElasticsearchIngestionRequest</p>
 */
public class StartElasticsearchIngestionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("elasticsearchIngestionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String elasticsearchIngestionName;

    private StartElasticsearchIngestionRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.elasticsearchIngestionName = builder.elasticsearchIngestionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StartElasticsearchIngestionRequest create() {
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
     * @return elasticsearchIngestionName
     */
    public String getElasticsearchIngestionName() {
        return this.elasticsearchIngestionName;
    }

    public static final class Builder extends Request.Builder<StartElasticsearchIngestionRequest, Builder> {
        private String project; 
        private String elasticsearchIngestionName; 

        private Builder() {
            super();
        } 

        private Builder(StartElasticsearchIngestionRequest request) {
            super(request);
            this.project = request.project;
            this.elasticsearchIngestionName = request.elasticsearchIngestionName;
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
         * <p>The name of the ES/OpenSearch ingestion task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-elasticsearch-123456</p>
         */
        public Builder elasticsearchIngestionName(String elasticsearchIngestionName) {
            this.putPathParameter("elasticsearchIngestionName", elasticsearchIngestionName);
            this.elasticsearchIngestionName = elasticsearchIngestionName;
            return this;
        }

        @Override
        public StartElasticsearchIngestionRequest build() {
            return new StartElasticsearchIngestionRequest(this);
        } 

    } 

}
