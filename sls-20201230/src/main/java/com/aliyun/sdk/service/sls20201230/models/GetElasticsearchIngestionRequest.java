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
 * {@link GetElasticsearchIngestionRequest} extends {@link RequestModel}
 *
 * <p>GetElasticsearchIngestionRequest</p>
 */
public class GetElasticsearchIngestionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("esIngestionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String esIngestionName;

    private GetElasticsearchIngestionRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.esIngestionName = builder.esIngestionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetElasticsearchIngestionRequest create() {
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
     * @return esIngestionName
     */
    public String getEsIngestionName() {
        return this.esIngestionName;
    }

    public static final class Builder extends Request.Builder<GetElasticsearchIngestionRequest, Builder> {
        private String project; 
        private String esIngestionName; 

        private Builder() {
            super();
        } 

        private Builder(GetElasticsearchIngestionRequest request) {
            super(request);
            this.project = request.project;
            this.esIngestionName = request.esIngestionName;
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
         * <p>The name of the ES/OpenSearch task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-elasticsearch-123456</p>
         */
        public Builder esIngestionName(String esIngestionName) {
            this.putPathParameter("esIngestionName", esIngestionName);
            this.esIngestionName = esIngestionName;
            return this;
        }

        @Override
        public GetElasticsearchIngestionRequest build() {
            return new GetElasticsearchIngestionRequest(this);
        } 

    } 

}
