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
 * {@link UpdateGCSIngestionRequest} extends {@link RequestModel}
 *
 * <p>UpdateGCSIngestionRequest</p>
 */
public class UpdateGCSIngestionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gcsIngestionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gcsIngestionName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("configuration")
    @com.aliyun.core.annotation.Validation(required = true)
    private GCSIngestionConfiguration configuration;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String displayName;

    private UpdateGCSIngestionRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.gcsIngestionName = builder.gcsIngestionName;
        this.configuration = builder.configuration;
        this.description = builder.description;
        this.displayName = builder.displayName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateGCSIngestionRequest create() {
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

    /**
     * @return configuration
     */
    public GCSIngestionConfiguration getConfiguration() {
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

    public static final class Builder extends Request.Builder<UpdateGCSIngestionRequest, Builder> {
        private String project; 
        private String gcsIngestionName; 
        private GCSIngestionConfiguration configuration; 
        private String description; 
        private String displayName; 

        private Builder() {
            super();
        } 

        private Builder(UpdateGCSIngestionRequest request) {
            super(request);
            this.project = request.project;
            this.gcsIngestionName = request.gcsIngestionName;
            this.configuration = request.configuration;
            this.description = request.description;
            this.displayName = request.displayName;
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
         * <p>The name of the GCS ingestion job.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-gcs-123455</p>
         */
        public Builder gcsIngestionName(String gcsIngestionName) {
            this.putPathParameter("gcsIngestionName", gcsIngestionName);
            this.gcsIngestionName = gcsIngestionName;
            return this;
        }

        /**
         * <p>The GCS ingestion configuration.</p>
         * <p>This parameter is required.</p>
         */
        public Builder configuration(GCSIngestionConfiguration configuration) {
            this.putBodyParameter("configuration", configuration);
            this.configuration = configuration;
            return this;
        }

        /**
         * <p>The description of the GCS ingestion job.</p>
         * 
         * <strong>example:</strong>
         * <p>GCS ingestion</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The display name of the GCS ingestion job.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GCS ingestion</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        @Override
        public UpdateGCSIngestionRequest build() {
            return new UpdateGCSIngestionRequest(this);
        } 

    } 

}
