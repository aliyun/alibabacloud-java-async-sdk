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
 * {@link StartAzureBlobIngestionRequest} extends {@link RequestModel}
 *
 * <p>StartAzureBlobIngestionRequest</p>
 */
public class StartAzureBlobIngestionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("azureBlobIngestionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String azureBlobIngestionName;

    private StartAzureBlobIngestionRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.azureBlobIngestionName = builder.azureBlobIngestionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StartAzureBlobIngestionRequest create() {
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

    public static final class Builder extends Request.Builder<StartAzureBlobIngestionRequest, Builder> {
        private String project; 
        private String azureBlobIngestionName; 

        private Builder() {
            super();
        } 

        private Builder(StartAzureBlobIngestionRequest request) {
            super(request);
            this.project = request.project;
            this.azureBlobIngestionName = request.azureBlobIngestionName;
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

        @Override
        public StartAzureBlobIngestionRequest build() {
            return new StartAzureBlobIngestionRequest(this);
        } 

    } 

}
