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
 * {@link GetApiKeyRequest} extends {@link RequestModel}
 *
 * <p>GetApiKeyRequest</p>
 */
public class GetApiKeyRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("apiKeyName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String apiKeyName;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    private GetApiKeyRequest(Builder builder) {
        super(builder);
        this.apiKeyName = builder.apiKeyName;
        this.project = builder.project;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetApiKeyRequest create() {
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

    public static final class Builder extends Request.Builder<GetApiKeyRequest, Builder> {
        private String apiKeyName; 
        private String project; 

        private Builder() {
            super();
        } 

        private Builder(GetApiKeyRequest request) {
            super(request);
            this.apiKeyName = request.apiKeyName;
            this.project = request.project;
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

        @Override
        public GetApiKeyRequest build() {
            return new GetApiKeyRequest(this);
        } 

    } 

}
