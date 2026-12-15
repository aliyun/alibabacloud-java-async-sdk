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
 * {@link UpdateAzureBlobIngestionRequest} extends {@link RequestModel}
 *
 * <p>UpdateAzureBlobIngestionRequest</p>
 */
public class UpdateAzureBlobIngestionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("azureBlobIngestionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String azureBlobIngestionName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("configuration")
    @com.aliyun.core.annotation.Validation(required = true)
    private AzureBlobIngestionConfiguration configuration;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("schedule")
    private Schedule schedule;

    private UpdateAzureBlobIngestionRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.azureBlobIngestionName = builder.azureBlobIngestionName;
        this.configuration = builder.configuration;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.schedule = builder.schedule;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAzureBlobIngestionRequest create() {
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
     * @return azureBlobIngestionName
     */
    public String getAzureBlobIngestionName() {
        return this.azureBlobIngestionName;
    }

    /**
     * @return configuration
     */
    public AzureBlobIngestionConfiguration getConfiguration() {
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
     * @return schedule
     */
    public Schedule getSchedule() {
        return this.schedule;
    }

    public static final class Builder extends Request.Builder<UpdateAzureBlobIngestionRequest, Builder> {
        private String project; 
        private String azureBlobIngestionName; 
        private AzureBlobIngestionConfiguration configuration; 
        private String description; 
        private String displayName; 
        private Schedule schedule; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAzureBlobIngestionRequest request) {
            super(request);
            this.project = request.project;
            this.azureBlobIngestionName = request.azureBlobIngestionName;
            this.configuration = request.configuration;
            this.description = request.description;
            this.displayName = request.displayName;
            this.schedule = request.schedule;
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
         * <p>The name of the Azure Blob ingestion task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-azureblob-111111</p>
         */
        public Builder azureBlobIngestionName(String azureBlobIngestionName) {
            this.putPathParameter("azureBlobIngestionName", azureBlobIngestionName);
            this.azureBlobIngestionName = azureBlobIngestionName;
            return this;
        }

        /**
         * <p>The Azure Blob ingestion configuration.</p>
         * <p>This parameter is required.</p>
         */
        public Builder configuration(AzureBlobIngestionConfiguration configuration) {
            this.putBodyParameter("configuration", configuration);
            this.configuration = configuration;
            return this;
        }

        /**
         * <p>The description of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The display name of the Azure Blob task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-azure-blob-job</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The scheduling type. This parameter is not required by default.</p>
         */
        public Builder schedule(Schedule schedule) {
            this.putBodyParameter("schedule", schedule);
            this.schedule = schedule;
            return this;
        }

        @Override
        public UpdateAzureBlobIngestionRequest build() {
            return new UpdateAzureBlobIngestionRequest(this);
        } 

    } 

}
