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
 * {@link CreateApiKeyRequest} extends {@link RequestModel}
 *
 * <p>CreateApiKeyRequest</p>
 */
public class CreateApiKeyRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("allowedStores")
    private java.util.List<String> allowedStores;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("apiKeyName")
    private String apiKeyName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    private CreateApiKeyRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.allowedStores = builder.allowedStores;
        this.apiKeyName = builder.apiKeyName;
        this.description = builder.description;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateApiKeyRequest create() {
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
     * @return allowedStores
     */
    public java.util.List<String> getAllowedStores() {
        return this.allowedStores;
    }

    /**
     * @return apiKeyName
     */
    public String getApiKeyName() {
        return this.apiKeyName;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    public static final class Builder extends Request.Builder<CreateApiKeyRequest, Builder> {
        private String project; 
        private java.util.List<String> allowedStores; 
        private String apiKeyName; 
        private String description; 

        private Builder() {
            super();
        } 

        private Builder(CreateApiKeyRequest request) {
            super(request);
            this.project = request.project;
            this.allowedStores = request.allowedStores;
            this.apiKeyName = request.apiKeyName;
            this.description = request.description;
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
         * <p>The list of Logstores to which data can be written.</p>
         */
        public Builder allowedStores(java.util.List<String> allowedStores) {
            this.putBodyParameter("allowedStores", allowedStores);
            this.allowedStores = allowedStores;
            return this;
        }

        /**
         * <p>The name of the API key.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-apikey-001</p>
         */
        public Builder apiKeyName(String apiKeyName) {
            this.putBodyParameter("apiKeyName", apiKeyName);
            this.apiKeyName = apiKeyName;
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
        public CreateApiKeyRequest build() {
            return new CreateApiKeyRequest(this);
        } 

    } 

}
