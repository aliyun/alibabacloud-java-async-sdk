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
 * {@link StartGCSIngestionRequest} extends {@link RequestModel}
 *
 * <p>StartGCSIngestionRequest</p>
 */
public class StartGCSIngestionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gcsIngestionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gcsIngestionName;

    private StartGCSIngestionRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.gcsIngestionName = builder.gcsIngestionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StartGCSIngestionRequest create() {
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
     * @return gcsIngestionName
     */
    public String getGcsIngestionName() {
        return this.gcsIngestionName;
    }

    public static final class Builder extends Request.Builder<StartGCSIngestionRequest, Builder> {
        private String project; 
        private String gcsIngestionName; 

        private Builder() {
            super();
        } 

        private Builder(StartGCSIngestionRequest request) {
            super(request);
            this.project = request.project;
            this.gcsIngestionName = request.gcsIngestionName;
        } 

        /**
         * <p>The project name.</p>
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
         * <p>The name of the GCS import job.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-gcs-123456</p>
         */
        public Builder gcsIngestionName(String gcsIngestionName) {
            this.putPathParameter("gcsIngestionName", gcsIngestionName);
            this.gcsIngestionName = gcsIngestionName;
            return this;
        }

        @Override
        public StartGCSIngestionRequest build() {
            return new StartGCSIngestionRequest(this);
        } 

    } 

}
