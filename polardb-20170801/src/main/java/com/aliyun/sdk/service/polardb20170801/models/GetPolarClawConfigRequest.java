// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link GetPolarClawConfigRequest} extends {@link RequestModel}
 *
 * <p>GetPolarClawConfigRequest</p>
 */
public class GetPolarClawConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplicationId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String applicationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigPath")
    private String configPath;

    private GetPolarClawConfigRequest(Builder builder) {
        super(builder);
        this.applicationId = builder.applicationId;
        this.configPath = builder.configPath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPolarClawConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return applicationId
     */
    public String getApplicationId() {
        return this.applicationId;
    }

    /**
     * @return configPath
     */
    public String getConfigPath() {
        return this.configPath;
    }

    public static final class Builder extends Request.Builder<GetPolarClawConfigRequest, Builder> {
        private String applicationId; 
        private String configPath; 

        private Builder() {
            super();
        } 

        private Builder(GetPolarClawConfigRequest request) {
            super(request);
            this.applicationId = request.applicationId;
            this.configPath = request.configPath;
        } 

        /**
         * <p>The application ID. Usage notes: In the Prerequisites section, specify that the ApplicationId can be obtained by calling DescribeApplications (filtering by ApplicationType=polardb_polarclaw), and indicate the retrieval path in the ApplicationId parameter description.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pa-**************</p>
         */
        public Builder applicationId(String applicationId) {
            this.putQueryParameter("ApplicationId", applicationId);
            this.applicationId = applicationId;
            return this;
        }

        /**
         * <p>The JSONPath dot-notation path used to filter configuration sections. If this parameter is left empty, all configurations are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>models</p>
         */
        public Builder configPath(String configPath) {
            this.putQueryParameter("ConfigPath", configPath);
            this.configPath = configPath;
            return this;
        }

        @Override
        public GetPolarClawConfigRequest build() {
            return new GetPolarClawConfigRequest(this);
        } 

    } 

}
