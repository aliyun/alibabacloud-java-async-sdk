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
 * {@link UpdateApiKeyRequest} extends {@link RequestModel}
 *
 * <p>UpdateApiKeyRequest</p>
 */
public class UpdateApiKeyRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("apiKeyName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String apiKeyName;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("allowedStores")
    private java.util.List<String> allowedStores;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    private UpdateApiKeyRequest(Builder builder) {
        super(builder);
        this.apiKeyName = builder.apiKeyName;
        this.project = builder.project;
        this.allowedStores = builder.allowedStores;
        this.description = builder.description;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateApiKeyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return apiKeyName
     */
    public String getApiKeyName() {
        return this.apiKeyName;
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return allowedStores
     */
    public java.util.List<String> getAllowedStores() {
        return this.allowedStores;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    public static final class Builder extends Request.Builder<UpdateApiKeyRequest, Builder> {
        private String apiKeyName; 
        private String project; 
        private java.util.List<String> allowedStores; 
        private String description; 

        private Builder() {
            super();
        } 

        private Builder(UpdateApiKeyRequest request) {
            super(request);
            this.apiKeyName = request.apiKeyName;
            this.project = request.project;
            this.allowedStores = request.allowedStores;
            this.description = request.description;
        } 

        /**
         * <p>The name of the API key.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-apikey-001</p>
         */
        public Builder apiKeyName(String apiKeyName) {
            this.putPathParameter("apiKeyName", apiKeyName);
            this.apiKeyName = apiKeyName;
            return this;
        }

        /**
         * <p>The name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The list of Logstores that allow write operations.</p>
         */
        public Builder allowedStores(java.util.List<String> allowedStores) {
            this.putBodyParameter("allowedStores", allowedStores);
            this.allowedStores = allowedStores;
            return this;
        }

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        @Override
        public UpdateApiKeyRequest build() {
            return new UpdateApiKeyRequest(this);
        } 

    } 

}
