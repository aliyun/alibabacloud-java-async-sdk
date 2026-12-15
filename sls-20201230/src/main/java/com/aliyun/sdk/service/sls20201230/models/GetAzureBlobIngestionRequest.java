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
 * {@link GetAzureBlobIngestionRequest} extends {@link RequestModel}
 *
 * <p>GetAzureBlobIngestionRequest</p>
 */
public class GetAzureBlobIngestionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("azureBlobIngestionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String azureBlobIngestionName;

    private GetAzureBlobIngestionRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.azureBlobIngestionName = builder.azureBlobIngestionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAzureBlobIngestionRequest create() {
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

    public static final class Builder extends Request.Builder<GetAzureBlobIngestionRequest, Builder> {
        private String project; 
        private String azureBlobIngestionName; 

        private Builder() {
            super();
        } 

        private Builder(GetAzureBlobIngestionRequest request) {
            super(request);
            this.project = request.project;
            this.azureBlobIngestionName = request.azureBlobIngestionName;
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
         * <p>The name of the Azure Blob import task.</p>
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
        public GetAzureBlobIngestionRequest build() {
            return new GetAzureBlobIngestionRequest(this);
        } 

    } 

}
